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
| created: 2026-12-27 |||||||||||*/

package planning.engine.planner.mpi.actors.manager.data.state

import cats.syntax.all.*
import cats.syntax.ext.*
import org.apache.pekko.actor.typed.ActorRef
import planning.engine.common.errors.*
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.manager.data.Message
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.edge.Edge
import planning.engine.planner.mpi.model.dump.DumpId
import planning.engine.planner.mpi.repr.Representable

private[manager] final case class Dump(
    // Next ID to assign to a new dump request.
    nextDumpId: DumpId,

    // Dumps that still wait for answers from nodes.
    dumpDataMap: Map[DumpId, Dump.DumpData],
) extends Representable:
  import Dump.DumpData

  // Start a new dump: snapshot the given nodes and samples, all nodes of the snapshot are pending.
  def withNewDump(
      sender: ActorRef[Message.Dumped],
      nodes: Set[Node],
      samples: Map[SampleId, Struct.SampleData],
  ): (DumpId, DumpData, Dump) =
    val dump = DumpData(sender, nodes, samples, nodes.map(_.mnId), Set.empty)
    (nextDumpId, dump, this.copy(nextDumpId = nextDumpId.next, dumpDataMap = dumpDataMap + (nextDumpId -> dump)))

  // Add edges dumped by the given node to the dump, returns updated dump data.
  def withNodeDumped[F[_]: MT](dumpId: DumpId, mnId: MnId, edges: Set[Edge]): F[(DumpData, Dump)] =
    for
      dump <- dumpDataMap.get(dumpId).map(_.pure).getOrElse(s"Dump ID $dumpId not found in state".assertionError)
      _ <- dump.pending.assertContainsAllOf(Set(mnId), s"Node is not pending in dump $dumpId")
      newDump = dump.copy(pending = dump.pending - mnId, edges = dump.edges ++ edges)
    yield (newDump, this.copy(dumpDataMap = dumpDataMap + (dumpId -> newDump)))

  def withoutDump(dumpId: DumpId): Dump = this.copy(dumpDataMap = dumpDataMap - dumpId)

private[manager] object Dump:
  // In-progress dump: snapshot of the manager structure taken at the moment of the dump request
  // and edges collected from nodes so far.
  final case class DumpData(
      sender: ActorRef[Message.Dumped],
      nodes: Set[Node],
      samples: Map[SampleId, Struct.SampleData],

      // Nodes that have not sent their edges yet.
      pending: Set[MnId],
      edges: Set[Edge],
  )

  val init: Dump = Dump(DumpId.init, Map.empty)
