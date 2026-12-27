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
import cats.syntax.ext.*
import planning.engine.common.errors.*
import planning.engine.common.values.io.IoTime
import planning.engine.common.values.node.{HnName, MnId}
import planning.engine.common.values.plan.Depth
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.ApiBase
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.actors.node.data.Message
import planning.engine.planner.mpi.actors.node.data.parts.ActivePath
import planning.engine.planner.mpi.model.data.edge.MeRef
import planning.engine.planner.mpi.model.data.node.*
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.DumpId

private[node] abstract class ApiImpl extends ApiBase[Actor.Msg] with Node:
  import Message.*

  def actor: Actor.Ref

  override def upsertEdgeSrc[F[_]: MT](ref: MeRef, props: Map[SampleId, Sample.Props]): F[Unit] =
    actor.tellF(UpsertEdgeSrc(ref, props))

  override def upsertEdgeTrg[F[_]: MT](ref: MeRef, props: Map[SampleId, Sample.Props]): F[Unit] =
    actor.tellF(UpsertEdgeTrg(ref, props))

  override def dump[F[_]: MT](dumpId: DumpId): F[Unit] = actor.tellF(Dump(dumpId))

  override def setSampleTotalCount[F[_]: MT](totalCount: Long): F[Unit] = actor.tellF(SetSampleTotalCount(totalCount))

  override def contextMove[F[_]: MT](active: StepKey): F[Unit] = actor.tellF(ContextMove(active))

  override def contextExtend[F[_]: MT](prev: StepKey, next: StepKey, nextTime: IoTime): F[Unit] =
    actor.tellF(ContextExtend(prev, next, nextTime))

  override def contextShrink[F[_]: MT](prev: StepKey, depth: Depth): F[Unit] = actor.tellF(ContextShrink(prev, depth))

  override def pathCleanup[F[_]: MT](prev: StepKey): F[Unit] = actor.tellF(PathCleanup(prev))

  override def pathCut[F[_]: MT](prev: StepKey): F[Unit] = actor.tellF(PathCut(prev))

  override def treeCut[F[_]: MT](next: StepKey): F[Unit] = actor.tellF(TreeCut(next))

  override def inference[F[_]: MT](prev: StepKey, next: StepKey): F[Unit] = actor.tellF(Inference(prev, next))

  override def planExtend[F[_]: MT](prev: StepKey, next: StepKey): F[Unit] = actor.tellF(PlanExtend(prev, next))

  override lazy val toString: String = s"Node(id = $mnId, name = ${data.name.repr}, path = ${actor.path})"

private[node] object ApiImpl:
  final case class Con(
      mnId: MnId.Con,
      data: NodeData.Con,
      actor: Actor.Ref,
  ) extends ApiImpl with Node.Con:
    import Message.*

    def activation[F[_]: MT](time: IoTime, utility: Option[Double]): F[Unit] = actor.tellF(ActivationCon(time, utility))

  final case class Abs(
      mnId: MnId.Abs,
      data: NodeData.Abs,
      actor: Actor.Ref,
  ) extends ApiImpl with Node.Abs:
    import Message.*

    override def activation[F[_]: MT](time: IoTime, sampleIds: Set[SampleId], path: ActivePath): F[Unit] =
      actor.tellF(ActivationAbs(time, sampleIds, path))

  def apply[F[_]: MT](mnId: MnId, data: NodeData, actor: Actor.Ref): F[ApiImpl] = (mnId, data) match
    case (mnId: MnId.Con, data: NodeData.Con) => Con(mnId, data, actor).pure
    case (mnId: MnId.Abs, data: NodeData.Abs) => Abs(mnId, data, actor).pure
    case _ => "Invalid combination of MnId and NodeData for ApiImpl creation".assertionError
