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

package planning.engine.planner.mpi.model.dump

opaque type DumpId = Long

object DumpId:
  def apply(id: Long): DumpId = id
  def init: DumpId = 0L

  extension (id: DumpId)
    def value: Long = id
    def next: DumpId = id + 1
