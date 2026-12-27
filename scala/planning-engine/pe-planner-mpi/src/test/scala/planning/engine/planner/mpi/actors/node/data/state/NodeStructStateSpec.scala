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
| created: 23.08.2026 |||||||||||*/

package planning.engine.planner.mpi.actors.node.data.state

import cats.effect.IO
import cats.effect.cps.*
import planning.engine.common.UnitSpecWithData
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.node.{HnIndex, MnId}
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.actors.node.data.parts.Lookup
import planning.engine.planner.mpi.actors.node.data.state.Struct.EdgeData
import planning.engine.planner.mpi.actors.node.data.state.Struct
import planning.engine.planner.mpi.model.data.edge.{Edge, MeRef}
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.test.data.{EdgeTestData, NodeTestData}

class NodeStructStateSpec extends UnitSpecWithData with NodeTestData with EdgeTestData:
  private class CaseData extends Case with WithMapNode with WithMapEdge:
    val srcMnId1: MnId.Con = MnId.Con(1L)
    val trgMnId1: MnId.Abs = MnId.Abs(2L)
    val trgMnId2: MnId.Abs = MnId.Abs(4L)

    val srcNode1: Node = makeNodeStub(srcMnId1)
    val trgNode1: Node = makeNodeStub(trgMnId1)
    val trgNode2: Node = makeNodeStub(trgMnId2)
    val trgNodeConflict: Node = makeNodeStub(trgMnId1, "Conflicting target")

    val linkKey1: MeKey = MeKey.Link(srcMnId1, trgMnId1)
    val linkKey2: MeKey = MeKey.Link(srcMnId1, trgMnId2)

    val meRef1: MeRef = MeRef(linkKey1, srcNode1, trgNode1)
    val meRef2: MeRef = MeRef(linkKey2, srcNode1, trgNode2)
    val meRefConflict: MeRef = MeRef(linkKey1, srcNode1, trgNodeConflict)

    val propsConflict: Map[SampleId, Sample.Props] = Map(props1.keySet.head -> Sample.Props(999L, 9.9))

    val thisMnId: MnId.Abs = MnId.Abs(10L)
    val inLinkMnId: MnId.Con = MnId.Con(11L)
    val outLinkMnId: MnId.Abs = MnId.Abs(12L)
    val inThenMnId: MnId.Abs = MnId.Abs(13L)
    val outThenMnId: MnId.Abs = MnId.Abs(14L)

    val thisNode: Node = makeNodeStub(thisMnId)
    val inLinkNode: Node = makeNodeStub(inLinkMnId)
    val outLinkNode: Node = makeNodeStub(outLinkMnId)
    val inThenNode: Node = makeNodeStub(inThenMnId)
    val outThenNode: Node = makeNodeStub(outThenMnId)

    val inLinkRef: MeRef = MeRef(MeKey.Link(inLinkMnId, thisMnId), inLinkNode, thisNode)
    val outLinkRef1: MeRef = MeRef(MeKey.Link(thisMnId, outLinkMnId), thisNode, outLinkNode)
    val outLinkRef2: MeRef = MeRef(MeKey.Link(thisMnId, outThenMnId), thisNode, outThenNode)
    val inThenRef: MeRef = MeRef(MeKey.Then(inThenMnId, thisMnId), inThenNode, thisNode)
    val outThenRef: MeRef = MeRef(MeKey.Then(thisMnId, outThenMnId), thisNode, outThenNode)
    val loopRef: MeRef = MeRef(MeKey.Link(thisMnId, thisMnId), thisNode, thisNode)

    val sampleIds: Set[SampleId] = props1.keySet

    def structWithIncoming(mnId: MnId, data: EdgeData): Struct = Struct.init.copy(incomingMap = Map(mnId -> data))
    def structWithOutgoing(mnId: MnId, data: EdgeData): Struct = Struct.init.copy(outgoingMap = Map(mnId -> data))

  "State.init" should:
    "have empty maps, zero total sample count and nextHnIndex starting at 1" in newCase[CaseData]: (tn, _) =>
      async[IO]:
        val state = IO.pure(Struct.init).logValue(tn).await

        state.nextHnIndex mustBe 1L
        state.incomingMap mustBe Map.empty
        state.outgoingMap mustBe Map.empty
        state.sampleMap mustBe Map.empty
        state.totalSamplesCount mustBe 0L

  "State.upsertEdgeSrc(...)" should:
    "add edge to outgoing map and sample map when empty" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val state = Struct.init.upsertEdgeSrc[IO](meRef1, props1).logValue(tn).await

        state.incomingMap mustBe Map.empty
        state.outgoingMap mustBe Map(trgMnId1 -> EdgeData(trgNode1, props1.keySet, linkKey1))
        state.sampleMap.keySet mustBe props1.keySet
        state.sampleMap.values.map(_.props).toSet mustBe props1.values.toSet
        state.sampleMap.values.map(_.index).toSet mustBe Set(1, 2, 3).map(HnIndex(_))
        state.nextHnIndex mustBe 4L

    "join sample IDs when edge to same target already exists" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val state = Struct
          .init.upsertEdgeSrc[IO](meRef1, props1)
          .flatMap(_.upsertEdgeSrc[IO](meRef1, props2))
          .await

        val allSampleIds = props1.keySet ++ props2.keySet

        state.outgoingMap mustBe Map(trgMnId1 -> EdgeData(trgNode1, allSampleIds, linkKey1))
        state.sampleMap.keySet mustBe allSampleIds
        state.sampleMap.values.map(_.props).toSet mustBe (props1.values.toSet ++ props2.values.toSet)
        state.nextHnIndex mustBe 6L

    "add edges to multiple distinct target nodes" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val state = Struct
          .init.upsertEdgeSrc[IO](meRef1, props1)
          .flatMap(_.upsertEdgeSrc[IO](meRef2, props2))
          .await

        state.outgoingMap mustBe Map(
          trgMnId1 -> EdgeData(trgNode1, props1.keySet, linkKey1),
          trgMnId2 -> EdgeData(trgNode2, props2.keySet, linkKey2),
        )
        state.sampleMap.keySet mustBe props1.keySet ++ props2.keySet
        state.nextHnIndex mustBe 6L

    "leave state unchanged when the same edge and samples are upserted again" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val state1 = Struct.init.upsertEdgeSrc[IO](meRef1, props1).await
        val state2 = Struct.init.upsertEdgeSrc[IO](meRef1, props1).await

        state1 mustBe state2

    "fail when the same target id is upserted with a conflicting node reference" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](meRef1, props1)
        .flatMap(_.upsertEdgeSrc[IO](meRefConflict, props2))
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge reference mismatch"))

    "fail when a sample id already exists with different properties" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](meRef1, props1)
        .flatMap(_.upsertEdgeSrc[IO](meRef1, propsConflict))
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("already exists with different properties"))

  "State.upsertEdgeTrg(...)" should:
    "add edge to incoming map and sample map when empty" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val state = Struct.init.upsertEdgeTrg[IO](meRef1, props1).await

        state.incomingMap mustBe Map(srcMnId1 -> EdgeData(srcNode1, props1.keySet, linkKey1))
        state.outgoingMap mustBe Map.empty
        state.sampleMap.keySet mustBe props1.keySet
        state.sampleMap.values.map(_.props).toSet mustBe props1.values.toSet
        state.sampleMap.values.map(_.index).toSet mustBe Set(1, 2, 3).map(HnIndex(_))
        state.nextHnIndex mustBe 4L

  "State.withTotalSamplesCount(...)" should:
    "update only the totalSamplesCount field" in newCase[CaseData]: (_, _) =>
      Struct.init.withTotalSamplesCount[IO](42L)
        .asserting(_ mustBe Struct.init.copy(totalSamplesCount = 42L))

  "State.verifyConsistency(...)" should:
    "succeed for the initial state" in newCase[CaseData]: (_, data) =>
      import data.*
      Struct.init.verifyConsistency[IO](thisMnId).asserting(_ mustBe ())

    "succeed for incoming and outgoing edges of both types" in newCase[CaseData]: (_, data) =>
      import data.*
      Struct.init.upsertEdgeTrg[IO](inLinkRef, props1)
        .flatMap(_.upsertEdgeSrc[IO](outLinkRef1, props1))
        .flatMap(_.upsertEdgeTrg[IO](inThenRef, props2))
        .flatMap(_.upsertEdgeSrc[IO](outThenRef, props2))
        .flatMap(_.verifyConsistency[IO](thisMnId))
        .asserting(_ mustBe ())

    "succeed for a loop edge with the same data in both maps" in newCase[CaseData]: (_, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](loopRef, props1)
        .flatMap(_.upsertEdgeTrg[IO](loopRef, props1))
        .flatMap(_.verifyConsistency[IO](thisMnId))
        .asserting(_ mustBe ())

    "fail when an incoming map key is not the neighbor MnId" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithIncoming(inThenMnId, EdgeData(inLinkNode, sampleIds, inLinkRef.key))
        .verifyConsistency[IO](thisMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Key MnId is not neighbor MnId"))

    "fail when an incoming edge source is not the neighbor" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithIncoming(inLinkMnId, EdgeData(inLinkNode, sampleIds, inThenRef.key))
        .verifyConsistency[IO](thisMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge source MnId does not match neighbor MnId"))

    "fail when an incoming edge target is not this node" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithIncoming(inLinkMnId, EdgeData(inLinkNode, sampleIds, inLinkRef.key))
        .verifyConsistency[IO](outLinkMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge target MnId does not match this node MnId"))

    "fail when an outgoing map key is not the neighbor MnId" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithOutgoing(outThenMnId, EdgeData(outLinkNode, sampleIds, outLinkRef1.key))
        .verifyConsistency[IO](thisMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Key MnId is not neighbor MnId"))

    "fail when an outgoing edge source is not this node" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithOutgoing(outLinkMnId, EdgeData(outLinkNode, sampleIds, outLinkRef1.key))
        .verifyConsistency[IO](inLinkMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge source MnId does not match this node MnId"))

    "fail when an outgoing edge target is not the neighbor" in newCase[CaseData]: (tn, data) =>
      import data.*
      structWithOutgoing(outLinkMnId, EdgeData(outLinkNode, sampleIds, outThenRef.key))
        .verifyConsistency[IO](thisMnId)
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge target MnId does not match neighbor MnId"))

    "fail when a loop edge has different data in incoming and outgoing maps" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](loopRef, props1)
        .flatMap(_.upsertEdgeTrg[IO](loopRef, props2))
        .flatMap(_.verifyConsistency[IO](thisMnId))
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Loop edge data mismatch"))

  "State.getAllEdges(...)" should:
    "be empty for the initial state" in newCase[CaseData]: (_, data) =>
      import data.*
      Struct.init.getAllEdges(thisMnId)[IO].asserting(_ mustBe Set.empty)

    "return a loop edge once" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](loopRef, props1)
        .flatMap(_.upsertEdgeTrg[IO](loopRef, props1))
        .flatMap(_.getAllEdges(thisMnId)[IO])
        .logValue(tn)
        .asserting(_ mustBe Set(Edge(loopRef.key, props1.keySet)))

    "fail when the structure is not consistent with the given node MnId" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeSrc[IO](outLinkRef1, props1)
        .flatMap(_.getAllEdges(inLinkMnId)[IO])
        .logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge source MnId does not match this node MnId"))

    "collect both incoming and outgoing edges with their sample IDs" in newCase[CaseData]: (tn, data) =>
      import data.*
      Struct.init.upsertEdgeTrg[IO](inLinkRef, props1)
        .flatMap(_.upsertEdgeSrc[IO](outLinkRef1, props1))
        .flatMap(_.upsertEdgeSrc[IO](outThenRef, props2))
        .flatMap(_.getAllEdges(thisMnId)[IO])
        .logValue(tn)
        .asserting(_ mustBe Set(
          Edge(inLinkRef.key, props1.keySet),
          Edge(outLinkRef1.key, props1.keySet),
          Edge(outThenRef.key, props2.keySet),
        ))

  "State.lookup" should:
    "group sample neighbors by edge direction and type" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val state = Struct.init.upsertEdgeTrg[IO](inLinkRef, props1)
          .flatMap(_.upsertEdgeSrc[IO](outLinkRef1, props1))
          .flatMap(_.upsertEdgeTrg[IO](inThenRef, props2))
          .flatMap(_.upsertEdgeSrc[IO](outThenRef, props2))
          .await

        val lookup = IO.pure(state.lookup).logValue(tn).await

        lookup.inLinkSampleId mustBe props1.keySet.map(_ -> Set(inLinkNode)).toMap
        lookup.outLinkSampleId mustBe props1.keySet.map(_ -> Set(outLinkNode)).toMap
        lookup.inThenSampleId mustBe props2.keySet.map(_ -> Set(inThenNode)).toMap
        lookup.outThenSampleId mustBe props2.keySet.map(_ -> Set(outThenNode)).toMap

    "collect all neighbors when a sample has multiple edges" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val lookup = Struct.init.upsertEdgeSrc[IO](outLinkRef1, props1)
          .flatMap(_.upsertEdgeSrc[IO](outLinkRef2, props1))
          .map(_.lookup.outLinkSampleId)
          .logValue(tn).await

        lookup mustBe props1.keySet.map(_ -> Set(outLinkNode, outThenNode)).toMap
