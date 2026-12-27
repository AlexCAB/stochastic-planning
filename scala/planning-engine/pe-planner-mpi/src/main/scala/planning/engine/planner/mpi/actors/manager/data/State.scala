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
| created: 18.06.2026 |||||||||||*/

package planning.engine.planner.mpi.actors.manager.data

import cats.Monad
import cats.syntax.all.*
import planning.engine.planner.mpi.actors.manager.data.state.{Dump, Struct}
import planning.engine.planner.mpi.repr.Representable

private[manager] final case class State(
    // Contain information related to map network structure: nodes and samples.
    struct: Struct,

    // In-progress dumps of the map network.
    dump: Dump,
) extends Representable:
  def mapStructR[F[_]: Monad, R](f: Struct => F[(R, Struct)]): F[(R, State)] =
    f(struct).map((r, ns) => (r, copy(struct = ns)))

  def mapDump(f: Dump => Dump): State = copy(dump = f(dump))
  def mapDumpR[F[_]: Monad, R](f: Dump => F[(R, Dump)]): F[(R, State)] = f(dump).map((r, nd) => (r, copy(dump = nd)))

private[manager] object State:
  def init: State = State(Struct.init, Dump.init)
