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

import cats.syntax.all.*
import planning.engine.planner.mpi.actors.node.data.Message
import planning.engine.planner.mpi.actors.node.logic.Actor

private[node] trait Structure:
  self: Actor.type =>
  import Message.*

  private[node] def doUpsertEdgeSrc[F[_]: S](msg: UpsertEdgeSrc, state: St)(using d: Def, ctx: Ctx): F[St] =
    for
      _ <- d.checkIdAndNode(msg.ref.key.src, msg.ref.srcNode)
      newState <- state.mapStruct(_.upsertEdgeSrc(msg.ref, msg.props))
      _ <- logInfo(s"[AddEdgeSrc] Added outgoing edge of ref = ${msg.ref}")
    yield newState

  private[node] def doUpsertEdgeTrg[F[_]: S](msg: UpsertEdgeTrg, state: St)(using d: Def, ctx: Ctx): F[St] =
    for
      _ <- d.checkIdAndNode(msg.ref.key.trg, msg.ref.trgNode)
      newState <- state.mapStruct(_.upsertEdgeTrg(msg.ref, msg.props))
      _ <- logInfo(s"[AddEdgeTrg] Added incoming edge from ref = ${msg.ref}")
    yield newState

  private[node] def doDump[F[_]: S](msg: Dump, state: St)(using d: Def, ctx: Ctx): F[St] =
    for
      edges <- state.struct.getAllEdges(d.id)
      _ <- d.actors.manager.nodeDumped[F](msg.dumpId, d.id, edges)
      _ <- logInfo(s"[Dump] Sent ${edges.size} edges to the manager, dumpId = ${msg.dumpId}")
    yield state

  private[node] def doSetSampleTotalCount[F[_]: S](msg: SetSampleTotalCount, state: St)(using Ctx): F[St] =
    for
      _ <- logInfo(s"[SetSampleTotalCount] Setting total sample count to ${msg.count}")
      newState <- state.mapStruct(_.withTotalSamplesCount(msg.count))
    yield newState
