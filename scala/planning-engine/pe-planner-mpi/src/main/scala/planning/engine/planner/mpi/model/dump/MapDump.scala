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

package planning.engine.planner.mpi.model.dump

import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.map.Metadata
import planning.engine.planner.mpi.model.io.IoVars

final case class MapDump(
    id: DumpId,
    metadata: Metadata,
    ioVars: IoVars,
    nodes: MapDump.Nodes,
    graph: MapDump.Graph,
    samples: MapDump.Samples,
)

object MapDump:
  final case class Nodes(
      con: Map[MnId.Con, NodeData.Con],
      abs: Map[MnId.Abs, NodeData.Abs],
  )

  // Structure of the map network graph.
  // Not need for recovery from dump, but useful for visualization and analysis.
  final case class Graph(edges: Set[MeKey])

  final case class Samples(data: Map[SampleId, Sample.Data])
