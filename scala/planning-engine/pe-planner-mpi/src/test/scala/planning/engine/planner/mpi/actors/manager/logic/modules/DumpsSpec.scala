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

import cats.effect.IO
import cats.effect.cps.*
import planning.engine.common.graph.edges.MeKey
import planning.engine.planner.mpi.actors.UnitSpecWithIOAndTestKit
import planning.engine.planner.mpi.actors.manager.WithTestManager
import planning.engine.planner.mpi.model.dump.DumpId
import planning.engine.planner.mpi.model.dump.MapDump.{Graph, Nodes, Samples}
import planning.engine.planner.mpi.test.data.EdgeTestData

class DumpsSpec extends UnitSpecWithIOAndTestKit with WithTestManager with EdgeTestData:
  private class CaseData extends Case with WithManager with WithMapEdge:
    lazy val linkKey: MeKey = MeKey.Link(conMnId, absMnId)
    lazy val thenKey: MeKey = MeKey.Then(absMnId, conMnId)

  "Manager.dump(...)" should:
    "return an empty dump when there are no nodes" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val (dumpId, nodes, graph, samples) = manager.api.dump[IO].logValue(tn).await

        dumpId mustBe DumpId.init
        nodes mustBe Nodes(Map.empty, Map.empty)
        graph mustBe Graph(Set.empty)
        samples mustBe Samples(Map.empty)
        manager.state.dump.dumpDataMap mustBe Map.empty

    "return nodes without edges and samples" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val (_, nodes, graph, samples) = managerTwoNode.api.dump[IO].logValue(tn).await

        nodes mustBe Nodes(Map(conMnId -> conNodeData), Map(absMnId -> absNodeData))
        graph mustBe Graph(Set.empty)
        samples mustBe Samples(Map.empty)

    "return nodes, graph and samples with the edges collected from nodes" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val manSamples = manager.api
          .addManSamples[IO](Set(manSample(MeKey.Link(nim1, nim2))), Map(nim1 -> conNodeData, nim2 -> absNodeData))
          .await

        val genSamples = manager.api.addGenSamples[IO](Set(genSample(linkKey, thenKey)), Map.empty).await
        val (_, nodes, graph, samples) = manager.api.dump[IO].logValue(tn).await

        val manId = manSamples.keySet.head
        val genId = genSamples.keySet.head

        nodes mustBe Nodes(Map(conMnId -> conNodeData), Map(absMnId -> absNodeData))
        graph mustBe Graph(Set(linkKey, thenKey))
        samples mustBe Samples(Map(manId -> manSamples(manId).copy(edges = Set(linkKey)), genId -> genSamples(genId)))

    "remove the completed dump from the state and use a new ID for the next one" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        val (firstId, firstNodes, firstGraph, firstSamples) = managerTwoNode.api.dump[IO].logValue(tn).await
        val (secondId, secondNodes, secondGraph, secondSamples) = managerTwoNode.api.dump[IO].logValue(tn).await
        val state = managerTwoNode.state

        firstId mustBe DumpId.init
        secondId mustBe DumpId.init.next
        (secondNodes, secondGraph, secondSamples) mustBe (firstNodes, firstGraph, firstSamples)
        state.dump.dumpDataMap mustBe Map.empty
        state.dump.nextDumpId mustBe DumpId.init.next.next

  "Manager.nodeDumped(...)" should:
    "terminate when a node answers to an unknown dump" in newCase[CaseData]: (_, data) =>
      import data.*
      async[IO]:
        managerOneConNode.api.nodeDumped[IO](DumpId(999L), conMnId, Set.empty).await

        fakeVisualizer.probe.expectTerminated(managerOneConNode.ref)
        succeed
