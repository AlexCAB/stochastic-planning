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

import cats.effect.IO
import cats.effect.cps.*
import org.apache.pekko.actor.typed.ActorRef
import planning.engine.common.UnitSpecWithData
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.manager.data.Message
import planning.engine.planner.mpi.actors.manager.data.state.Dump.DumpData
import planning.engine.planner.mpi.actors.manager.data.state.Struct.SampleData
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.edge.Edge
import planning.engine.planner.mpi.model.dump.DumpId
import planning.engine.planner.mpi.test.data.{EdgeTestData, NodeTestData}

class ManagerDumpStateSpec extends UnitSpecWithData with NodeTestData with EdgeTestData:
  private class CaseData extends Case with WithMapNode with WithMapEdge:
    lazy val conNode: Node = makeNodeStub(conMnId)
    lazy val absNode: Node = makeNodeStub(absMnId)
    lazy val nodes: Set[Node] = Set(conNode, absNode)
    lazy val allMnIds: Set[MnId] = Set(conMnId, absMnId)

    lazy val samples: Map[SampleId, SampleData] = Map(SampleId(1L) -> SampleData(makePropVals(3), None, Set(conNode)))
    lazy val dumpSender: ActorRef[Message.Dumped] = mock[ActorRef[Message.Dumped]]
    lazy val edge1: Edge = Edge(MeKey.Link(conMnId, absMnId), Set(SampleId(1L)))

    lazy val dumpId1: DumpId = DumpId.init
    lazy val stateWithDump: Dump = Dump.init.withNewDump(dumpSender, nodes, Map.empty)._3

  "State.init" should:
    "have no dumps and the initial next dump ID" in newCase[CaseData]: (_, _) =>
      IO.pure(Dump.init).asserting(_ mustBe Dump(DumpId.init, Map.empty))

  "State.withNewDump(...)" should:
    "snapshot nodes and samples, mark all nodes as pending and increment nextDumpId" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val (dumpId, dump, state) = IO.pure(Dump.init.withNewDump(dumpSender, nodes, samples)).await

        dumpId mustBe dumpId1
        dump mustBe DumpData(dumpSender, nodes, samples, allMnIds, Set.empty)
        state mustBe Dump(dumpId1.next, Map(dumpId1 -> dump))

    "use the next ID and keep the previous dump for a second dump" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val (dumpId, dump, state) = IO.pure(stateWithDump.withNewDump(dumpSender, Set(conNode), Map.empty)).await

        dumpId mustBe dumpId1.next
        dump.pending mustBe Set(conMnId)
        state.nextDumpId mustBe dumpId1.next.next
        state.dumpDataMap.keySet mustBe Set(dumpId1, dumpId1.next)

  "State.withNodeDumped(...)" should:
    "remove the node from pending and collect its edges" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val (dump, state) = stateWithDump.withNodeDumped[IO](dumpId1, conMnId, Set(edge1)).await

        dump mustBe DumpData(dumpSender, nodes, Map.empty, Set(absMnId), Set(edge1))
        state mustBe stateWithDump.copy(dumpDataMap = Map(dumpId1 -> dump))

    "collapse equal edges dumped by the source and target nodes" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val (_, state) = stateWithDump.withNodeDumped[IO](dumpId1, conMnId, Set(edge1)).await
        val (dump, _) = state.withNodeDumped[IO](dumpId1, absMnId, Set(edge1)).await

        dump.pending mustBe Set.empty
        dump.edges mustBe Set(edge1)

    "raise an error for an unknown dump ID" in newCase[CaseData]: (_, data) =>
      import data.*
      stateWithDump.withNodeDumped[IO](DumpId(999L), conMnId, Set.empty)
        .assertThrowsError[AssertionError](_.getMessage must include("Dump ID 999 not found in state"))

    "raise an error when the node is not pending in the dump" in newCase[CaseData]: (_, data) =>
      import data.*
      stateWithDump.withNodeDumped[IO](dumpId1, MnId.Abs(999L), Set.empty)
        .assertThrowsError[AssertionError](_.getMessage must include(s"Node is not pending in dump $dumpId1"))

  "State.withoutDump(...)" should:
    "remove the dump and keep nextDumpId" in newCase[CaseData]: (_, data) =>
      import data.*
      IO.pure(stateWithDump.withoutDump(dumpId1)).asserting(_ mustBe Dump(dumpId1.next, Map.empty))
