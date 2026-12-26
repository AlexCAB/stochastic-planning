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
import planning.engine.planner.mpi.model.data.samples.Samples
import planning.engine.planner.mpi.model.data.node.Nodes
import planning.engine.planner.mpi.model.data.map.Metadata
import planning.engine.planner.mpi.model.io.IoVars

final case class MapDump(
    metadata: Metadata,
    ioVars: IoVars,
    nodes: Nodes,
    graph: MapDump.Graph,
    samples: Samples,
)

object MapDump:

  // Structure of the map network graph.
  // Not need for recovery from dump, but useful for visualization and analysis.
  final case class Graph(edges: Set[MeKey])
