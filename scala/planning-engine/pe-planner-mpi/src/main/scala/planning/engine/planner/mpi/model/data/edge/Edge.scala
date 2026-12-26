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

package planning.engine.planner.mpi.model.data.edge

import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.sample.SampleId

// Represents an edge data in the map network graph.
final case class Edge(key: MeKey, sampleIds: Set[SampleId])
