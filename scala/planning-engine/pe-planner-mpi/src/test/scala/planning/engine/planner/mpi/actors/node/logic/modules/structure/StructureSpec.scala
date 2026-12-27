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
| created: 05.07.2026 |||||||||||*/

package planning.engine.planner.mpi.actors.node.logic.modules.structure

import cats.effect.IO
import cats.effect.cps.*
import org.scalatest.Assertion
import planning.engine.common.values.node.{HnIndex, MnId}
import planning.engine.planner.mpi.actors.UnitSpecWithIOAndTestKit
import planning.engine.planner.mpi.actors.node.data.State
import planning.engine.planner.mpi.actors.node.data.state.Struct.EdgeData
import planning.engine.planner.mpi.actors.node.data.state.Struct
import planning.engine.planner.mpi.actors.node.{Node, WithTestNode}
import planning.engine.planner.mpi.model.data.edge.{Edge, MeRef}
import planning.engine.planner.mpi.model.dump.DumpId

class StructureSpec extends UnitSpecWithIOAndTestKit with WithTestNode:
  private class CaseData extends Case with WithNodes

  "State.upsertEdgeSrc(...)" should:
    "add edge to outgoing map and sample map when empty" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        srcNode.api.upsertEdgeSrc[IO](meRefSrc, props1).await

        val State(struct, _) = srcNode.state
        struct.outgoingMap mustBe Map(trgNodeMnId -> EdgeData(trgNodeFake.api, props1.keySet, meRefSrc.key))
        struct.sampleMap.keySet mustBe props1.keySet
        struct.sampleMap.values.map(_.props).toSet mustBe props1.values.toSet
        struct.sampleMap.values.map(_.index).toSet mustBe Set(1, 2, 3).map(HnIndex(_))
        struct.nextHnIndex mustBe 4L

    "join sample IDs when edge to same target already exists" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        srcNode.api.upsertEdgeSrc[IO](meRefSrc, props1).await
        srcNode.api.upsertEdgeSrc[IO](meRefSrc, props2).await
        val allSampleIds = props1.keySet ++ props2.keySet

        val State(struct, _) = srcNode.state
        struct.outgoingMap mustBe Map(trgNodeMnId -> EdgeData(trgNodeFake.api, allSampleIds, meRefSrc.key))
        struct.sampleMap.keySet mustBe allSampleIds
        struct.sampleMap.values.map(_.props).toSet mustBe (props1.values.toSet ++ props2.values.toSet)
        struct.nextHnIndex mustBe 6L

    "report an error to the manager when edge source does not match this actor" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val badMeRef =
          MeRef(linkKey, trgNodeFake.api, trgNodeFake.api) // srcNode field should be srcNode, not trgNodeFake

        srcNode.api.upsertEdgeSrc[IO](badMeRef, props1).await

        val (source, err) = fakeManager.expectReportedError
        source mustBe srcNode.api
        err.getMessage must include("Given node does not match this node")

  "State.upsertEdgeTrg(...)" should:
    "add edge to incoming map and sample map when empty" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        trgNode.api.upsertEdgeTrg[IO](meRefTrg, props1).await

        val State(struct, _) = trgNode.state
        struct.incomingMap mustBe Map(srcNodeMnId -> EdgeData(srcNodeFake.api, props1.keySet, meRefTrg.key))
        struct.sampleMap.keySet mustBe props1.keySet
        struct.sampleMap.values.map(_.props).toSet mustBe props1.values.toSet
        struct.sampleMap.values.map(_.index).toSet mustBe Set(1, 2, 3).map(HnIndex(_))
        struct.nextHnIndex mustBe 4L

    "leave state unchanged when the same edge and samples are upserted again" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        trgNode.api.upsertEdgeTrg[IO](meRefTrg, props1).await
        val filled = trgNode.state

        trgNode.api.upsertEdgeTrg[IO](meRefTrg, props1).await
        trgNode.state mustBe filled

    "report an error to the manager when edge target does not match this actor" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val badMeRef =
          MeRef(linkKey, srcNodeFake.api, srcNodeFake.api) // trgNode field should be trgNode, not srcNodeFake

        trgNode.api.upsertEdgeTrg[IO](badMeRef, props1).await

        val (source, err) = fakeManager.expectReportedError
        source mustBe trgNode.api
        err.getMessage must include("Given node does not match this node")

  "State.dump(...)" should:
    "send incoming and outgoing edges of the node to the manager" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        val thenRef = MeRef(thenKey, trgNodeFake.api, srcNode.api)

        srcNode.api.upsertEdgeSrc[IO](meRefSrc, props1).await
        srcNode.api.upsertEdgeTrg[IO](thenRef, props2).await
        srcNode.api.dump[IO](DumpId(7L)).await

        fakeManager.expectNodeDumped mustBe (
          DumpId(7L),
          srcNode.api.mnId,
          Set(Edge(linkKey, props1.keySet), Edge(thenKey, props2.keySet)),
        )

    "send no edges when the node has none" in newCase[CaseData]: (_, data) =>
      import data.*
      srcNode.api.dump[IO](DumpId(8L)).asserting(_ =>
        fakeManager.expectNodeDumped mustBe (DumpId(8L), srcNode.api.mnId, Set.empty),
      )

  "State.setSampleTotalCount(...)" should:
    "set total samples count in the struct state" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        srcNode.api.setSampleTotalCount[IO](42L).await

        val State(struct, _) = srcNode.state
        struct.totalSamplesCount mustBe 42L

    "overwrite previous total samples count and leave other struct fields unchanged" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        srcNode.api.upsertEdgeSrc[IO](meRefSrc, props1).await
        srcNode.api.setSampleTotalCount[IO](10L).await
        val State(before, _) = srcNode.state

        srcNode.api.setSampleTotalCount[IO](20L).await
        val State(after, _) = srcNode.state

        before.totalSamplesCount mustBe 10L
        after mustBe before.copy(totalSamplesCount = 20L)
