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
| created: 11.08.2026 |||||||||||*/

package planning.engine.planner.mpi.actors.manager.logic

import cats.effect.Async
import cats.syntax.all.*
import cats.syntax.ext.*
import org.apache.pekko.actor.typed.Scheduler
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.io.IoValue
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.ApiBase
import planning.engine.planner.mpi.actors.manager.Manager
import planning.engine.planner.mpi.actors.manager.data.Message
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.edge.Edge
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.DumpId
import planning.engine.planner.mpi.model.dump.MapDump.{Graph, Nodes, Samples}
import planning.engine.planner.mpi.repr.Representable

private[manager] final case class ApiImpl(actor: Actor.Ref) extends ApiBase[Actor.Msg] with Manager:
  import Message.*

  override def addNode[F[_]: Async](data: NodeData)(using Scheduler): F[MnId] =
    actor.askF[F, NodeAdded](ref => AddNode(data, ref)).map(_.id)

  override def upsertNodesByName[F[_]: Async](data: NodeData)(using Scheduler): F[MnId] =
    actor.askF[F, NodesByNameUpserted](ref => UpsertNodesByName(data, ref)).map(_.id)

  override def addEdge[F[_]: Async](key: MeKey, sampleIds: Set[SampleId])(using Scheduler): F[MeKey] =
    actor.askF[F, EdgeAdded](ref => AddEdge(key, sampleIds, ref)).map(_.key)

  override def addManSamples[F[_]: Async](
      samples: Set[Sample.Man],
      nodes: Map[MnId.Nim, NodeData],
  )(using Scheduler): F[Map[SampleId, Sample.Man]] =
    if samples.nonEmpty || nodes.nonEmpty then
      actor.askF[F, ManSamplesAdded](ref => AddManSamples(samples, nodes, ref)).map(_.samples)
    else
      Map.empty.pure

  override def addGenSamples[F[_]: Async](
      samples: Set[Sample.Gen],
      newNodes: Map[MnId.Nim, Option[IoValue]],
  )(using Scheduler): F[Map[SampleId, Sample.Gen]] =
    if samples.nonEmpty || newNodes.nonEmpty then
      actor.askF[F, GenSamplesAdded](ref => AddGenSamples(samples, newNodes, ref)).map(_.samples)
    else
      Map.empty.pure

  override def dump[F[_]: Async](using Scheduler): F[(DumpId, Nodes, Graph, Samples)] =
    actor.askF[F, Dumped](ref => Dump(ref)).map(d => (d.dumpId, d.nodes, d.graph, d.samples))

  override def nodeDumped[F[_]: MT](dumpId: DumpId, mnId: MnId, edges: Set[Edge]): F[Unit] =
    actor.tellF(NodeDumped(dumpId, mnId, edges))

  override def reportError[F[_]: MT](source: Node, msg: Option[Representable], err: Throwable): F[Unit] =
    actor.tellF(NodeActorError(source, msg, err))

  override lazy val toString: String = s"Manager(path = ${actor.path})"
