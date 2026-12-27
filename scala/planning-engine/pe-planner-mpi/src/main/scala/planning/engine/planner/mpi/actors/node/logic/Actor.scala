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
| created: 09.08.2026 |||||||||||*/

package planning.engine.planner.mpi.actors.node.logic

import cats.syntax.all.*
import org.apache.pekko.actor.typed.Behavior
import planning.engine.planner.mpi.actors.Stateful
import planning.engine.planner.mpi.actors.node.data.*
import planning.engine.planner.mpi.actors.node.logic.modules.plan.*
import planning.engine.planner.mpi.actors.node.logic.modules.structure.*

private[node] object Actor extends Stateful with Structure
    with ActiveForest with Context with InferenceAndPlanning with Cleanup:
  import Message.*, Stateful.GetState

  override type Def = Definition
  override type Msg = Message | GetState[St]

  override protected type St = State

  override protected def setup(s: St)(using d: Def, ctx: Ctx): Unit = ctx.setLoggerName(s"map-node-actor-${d.id}")

  override protected def receive[F[_]: S](msg: Msg, state: St)(using Def, Ctx): F[St] = msg match
    case msg: UpsertEdgeSrc       => doUpsertEdgeSrc(msg, state)
    case msg: UpsertEdgeTrg       => doUpsertEdgeTrg(msg, state)
    case msg: Dump                => doDump(msg, state)
    case msg: SetSampleTotalCount => doSetSampleTotalCount(msg, state)
    case msg: ActivationCon       => doActivationCon(msg, state)
    case msg: ActivationAbs       => doActivationAbs(msg, state)
    case msg: ContextMove         => doContextMove(msg, state)
    case msg: ContextExtend       => doContextExtend(msg, state)
    case msg: ContextShrink       => doContextShrink(msg, state)
    case msg: PathCleanup         => doPathCleanup(msg, state)
    case msg: PathCut             => doPathCut(msg, state)
    case msg: TreeCut             => doTreeCut(msg, state)
    case msg: Inference           => doInference(msg, state)
    case msg: PlanExtend          => doPlanExtend(msg, state)
    case msg: GetState[St]        => doGetState(msg, state)

  override protected def error[F[_]: S](msg: Msg, state: St, err: Throwable)(using d: Def, c: Ctx): F[St] =
    for
      self <- d.self
      _ <- d.actors.manager.reportError[F](self, Some(msg), err).as(state)
    yield state

  def spawn(definition: Def, make: (Behavior[Msg], String) => Ref): Ref =
    make(apply(definition, State.init), definition.id.value.toString)
