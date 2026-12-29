/*|||||||||||||||||||||||||||||||||
|| 0 * * * * * * * * * ▲ * * * * ||
|| * ||||||||||| * ||||||||||| * ||
|| * ||  * * * * * ||       || 0 ||
|| * ||||||||||| * ||||||||||| * ||
|| * * ▲ * * 0|| * ||   (< * * * ||
|| * ||||||||||| * ||  ||||||||||||
|| * * * * * * * * *   ||||||||||||
| author: CAB |||||||||||||||||||||
| website: github.com/alexcab |||||
| created: 2026-09-14 |||||||||||*/

package planning.engine.planner.mpi.map

import cats.effect.Async
import cats.effect.kernel.Async
import cats.effect.std.AtomicCell
import cats.syntax.all.*
import org.apache.pekko.actor.typed.Scheduler
import org.typelevel.log4cats.LoggerFactory
import planning.engine.common.errors.*
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.graph.io.{Action, Observation}
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.MapMpi
import planning.engine.planner.mpi.actors.guardian.Guardian
import planning.engine.planner.mpi.actors.manager.Manager
import planning.engine.planner.mpi.actors.planner.Planner
import planning.engine.planner.mpi.actors.visualizer.Visualizer
import planning.engine.planner.mpi.model.data.map.Metadata
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.MapDump
import planning.engine.planner.mpi.model.io.{IoVars, Variable}

private[mpi] class MapMpiImpl[F[_]: {Async, LoggerFactory}](
    guardian: Guardian,
    scheduler: Scheduler,
    mapState: AtomicCell[F, Option[MapMpiImpl.MapState]],
) extends MapMpi[F]:
  import MapMpiImpl.MapState

  private val logger = LoggerFactory[F].getLogger
  private given Scheduler = scheduler

  private def runAt[R](block: MapState => F[R]): F[R] = mapState.get.flatMap:
    case Some(map) => block(map)
    case None      => "Map network not initialized".assertionError

  override def init(metadata: Metadata, inVars: Set[Variable.Input], outVars: Set[Variable.Output]): F[Unit] =

    def initMap: F[Option[MapState]] =
      for
        _ <- logger.info(s"Init: md = $metadata, in = $inVars, out = $outVars")
        ioVars <- IoVars(inVars, outVars)
        (manager, planner, visualizer) <- guardian.initialize(metadata, ioVars)
        map = MapState(metadata, ioVars, manager, planner, visualizer)
        _ <- logger.info(s"Initialized: $map")
      yield Some(map)

    mapState.evalUpdate:
      case Some(map) => s"Map network already initialized, $map".assertionError
      case None      => initMap

  override def load(dump: MapDump): F[Unit] = ???

  override def dump: F[MapDump] = runAt: map =>
    for
      (dumpId, nodes, graph, samples) <- map.manager.dump
      _ <- logger.info(s"Dump $dumpId completed: ${nodes.con.size + nodes.abs.size} nodes, ${graph.edges.size} edges")
    yield MapDump(dumpId, map.metadata, map.ioVars, nodes, graph, samples)

  override def reset(): F[Unit] =
    def cleanup(map: MapState): F[Option[MapState]] =
      for
        _ <- guardian.reset()
        _ <- logger.info(s"Map cleaned: $map")
      yield None

    mapState.evalUpdate:
      case None      => logger.info("Map network not initialized, nothing to do").as(None)
      case Some(map) => cleanup(map)

  override def isInitialized: F[Boolean] = mapState.get.map(_.isDefined)

  override def getIoVars: F[IoVars] = runAt: state =>
    for
        _ <- logger.info(s"Current IO variables: ${state.ioVars}")
    yield state.ioVars

  override def addNode(data: NodeData): F[MnId] = runAt(_.manager.addNode(data))

  override def upsertNodesByName(data: NodeData): F[MnId] = runAt(_.manager.upsertNodesByName(data))

  override def addEdge(key: MeKey, sampleIds: Set[SampleId]): F[MeKey] = runAt(_.manager.addEdge(key, sampleIds))

  override def addSamples(samples: Set[Sample.Man], nodes: Map[MnId.Nim, NodeData]): F[Map[SampleId, Sample.Man]] =
    runAt(_.manager.addManSamples(samples, nodes))

  override def syncPlannerTick(observation: Observation): F[Action] =
    for
      _ <- logger.info(s"Sync planner tick with observation: $observation")
      _ <- observation.values.assertNonEmpty("Observation values cannot be empty for planner tick")
      action <- runAt(_.planner.tick(observation))
      _ <- logger.info(s"Sync planner tick ${observation.time} result: $action")
    yield action

private[mpi] object MapMpiImpl:
  final case class MapState(
      metadata: Metadata,
      ioVars: IoVars,
      manager: Manager,
      planner: Planner,
      visualizer: Option[Visualizer],
  ):
    override def toString: String =
      s"""MPI(
         |  ${metadata.name.value},
         |  $ioVars,
         |  $manager,
         |  $planner,
         |  ${visualizer.map(_.toString).getOrElse("no visualizer")}
         |)""".stripMargin
