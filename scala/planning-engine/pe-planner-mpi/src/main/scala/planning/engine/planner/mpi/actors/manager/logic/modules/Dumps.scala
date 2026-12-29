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
| created: 2026-12-26 |||||||||||*/

package planning.engine.planner.mpi.actors.manager.logic.modules

import cats.syntax.all.*
import planning.engine.common.errors.*
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.manager.data.Message
import planning.engine.planner.mpi.actors.manager.data.state.Dump.DumpData
import planning.engine.planner.mpi.actors.manager.data.state.Struct.SampleData
import planning.engine.planner.mpi.actors.manager.logic.Actor
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.DumpId
import planning.engine.planner.mpi.model.dump.MapDump

// The dump is collected with messages, without blocking the manager: on `Dump` the manager snapshots its nodes
// and samples and sends `Node.dump(...)` to each node, then each node answers with `NodeDumped`, and when
// the last node answered the result is built and sent to the requester.
// Each node gets `Node.dump(...)` after all edge upserts the manager sent to it before, so the collected edges
// correspond to the snapshot, even if the manager handles other commands while the dump is in progress.
private[manager] trait Dumps:
  self: Actor.type =>
  import Message.*

  private def buildNodes(nodes: Set[Node]): MapDump.Nodes = MapDump.Nodes(
    con = nodes.collect { case n: Node.Con => n.mnId -> n.data }.toMap,
    abs = nodes.collect { case n: Node.Abs => n.mnId -> n.data }.toMap,
  )

  private def buildSamples[F[_]: S](dump: DumpData): F[MapDump.Samples] =
    def build(id: SampleId, data: SampleData): Sample.Data =
      val keys = dump.edges.collect { case e if e.sampleIds.contains(id) => e.key }
      data.info match
        case Some(info) => Sample.Man(data.props, info, keys)
        case None       => Sample.Gen(data.props, keys)

    for
      samples <- dump.samples.map((id, data) => id -> build(id, data)).pure
      mnIds = samples.values.flatMap(_.mnIds).toSet
      _ <- dump.nodes.map(_.mnId).assertContainsAllOf(mnIds, "Samples have edges with MnIds not found in dumped nodes")
    yield MapDump.Samples(samples)

  // Each edge is dumped by both its source and target nodes, equal edges collapse in the set,
  // so more than one edge per key means that the nodes hold different sample IDs for it.
  private def completeDump[F[_]: S](dumpId: DumpId, dump: DumpData, state: St)(using Ctx): F[St] =
    for
      _ <- dump.edges.toList.map(_.key).assertDistinct("Source and target nodes dumped different data for an edge")
      samples <- buildSamples(dump)
      graph = MapDump.Graph(dump.edges.map(_.key))
      _ <- delay(dump.sender ! Dumped(dumpId, buildNodes(dump.nodes), graph, samples))
      _ <- logInfo(s"[Dump] Completed dump $dumpId: ${dump.nodes.size} nodes, ${graph.edges.size} edges")
    yield state.mapDump(_.withoutDump(dumpId))

  private[manager] def doDump[F[_]: S](msg: Dump, state: St)(using Ctx): F[St] =
    for
      nodes <- state.struct.nodeRefMap.values.toSet.pure
      (dumpId, dump, newDump) = state.dump.withNewDump(msg.sender, nodes, state.struct.sampleDataMap)
      newState = state.mapDump(_ => newDump)
      _ <- logInfo(s"[Dump] Started dump $dumpId, waiting for edges from ${dump.pending.size} nodes")
      _ <- dump.nodes.toList.traverse_(_.dump[F](dumpId))
      resState <- if dump.pending.isEmpty then completeDump(dumpId, dump, newState) else newState.pure
    yield resState

  private[manager] def doNodeDumped[F[_]: S](msg: NodeDumped, state: St)(using Ctx): F[St] =
    for
      (dump, newState) <- state.mapDumpR(_.withNodeDumped(msg.dumpId, msg.mnId, msg.edges))
      resState <- if dump.pending.isEmpty then completeDump(msg.dumpId, dump, newState) else newState.pure
    yield resState
