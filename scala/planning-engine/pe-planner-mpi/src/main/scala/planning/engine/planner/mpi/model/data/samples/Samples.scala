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

package planning.engine.planner.mpi.model.data.samples

import cats.syntax.all.*
import cats.syntax.ext.*
import planning.engine.common.errors.*
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.node.NodeData

final case class Samples(
    data: Map[SampleId, Sample.Data],
    nodes: Map[MnId, NodeData],
)

object Samples:
  val empty: Samples = Samples(Map.empty, Map.empty)

  def apply[F[_]: MT](data: Map[SampleId, Sample.Data], nodes: Set[Node]): F[Samples] =
    for
      nodeMap <- nodes.map(n => n.mnId -> n.data).toMap.pure
      allMnIds = data.values.flatMap(_.mnIds).toSet
      _ <- nodeMap.keySet.assertContainsAllOf(allMnIds, s"Samples have edges with MnIds not found in given nodes")
    yield Samples(
      data = data,
      nodes = nodeMap,
    )
