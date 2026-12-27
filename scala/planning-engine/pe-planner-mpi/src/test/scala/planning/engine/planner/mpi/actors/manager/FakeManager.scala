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

package planning.engine.planner.mpi.actors.manager

import org.apache.pekko.actor.testkit.typed.scaladsl.{ActorTestKit, TestProbe}
import planning.engine.common.values.node.MnId
import planning.engine.planner.mpi.actors.manager.data.Message.{NodeActorError, NodeDumped}
import planning.engine.planner.mpi.actors.manager.logic.ApiImpl
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.edge.Edge
import planning.engine.planner.mpi.model.dump.DumpId

final case class FakeManager(api: Manager, probe: TestProbe[Manager.Msg]):
  def expectReportedError: (Node, Throwable) =
    val msg = probe.expectMessageType[NodeActorError]
    (msg.nodeRef, msg.err)

  def expectNodeDumped: (DumpId, MnId, Set[Edge]) =
    val msg = probe.expectMessageType[NodeDumped]
    (msg.dumpId, msg.mnId, msg.edges)

object FakeManager:
  def apply()(using testKit: ActorTestKit): FakeManager =
    val probe = testKit.createTestProbe[Manager.Msg]("FakeManagerProbe")
    FakeManager(ApiImpl(probe.ref), probe)
