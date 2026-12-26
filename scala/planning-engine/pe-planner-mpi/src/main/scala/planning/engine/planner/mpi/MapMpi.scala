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
| created: 10.06.2026 |||||||||||*/

package planning.engine.planner.mpi

import cats.effect.std.AtomicCell
import cats.effect.{Async, Resource}
import org.typelevel.log4cats.LoggerFactory
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.graph.io.{Action, Observation}
import planning.engine.common.values.node.MnId
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.guardian.Guardian
import planning.engine.planner.mpi.map.MapMpiImpl
import planning.engine.planner.mpi.model.data.map.Metadata
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.MapDump
import planning.engine.planner.mpi.model.io.{IoVars, Variable}

// Map actor adaptor, main purpose:
// - Spawn and host actors network
// - Adapting actors network to IO API exposed to the tools
//
// Actors parent-child graph:
//                            ┌──────────┐
//                            │ Guardian │
//                            └─────┬────┘
//                 ┌────────────────┼───────────────┐
//                 │                │               │
//           ┌─────┴─────┐   ┌──────┴──────┐  ┌─────┴─────┐
//           │  manager  │   │ visualizer  │  │  planner  │
//           └─────┬─────┘   └─────────────┘  └───────────┘
//                 │
//      ┌──────────┼─────────────┐
//      │          │             │
// ┌────┴───┐ ┌────┴───┐     ┌───┴────┐
// │ node 1 │ │ node 2 │  …  │ node N │
// └────────┘ └────────┘     └────────┘
//
// Actors dependency graph (i.e. by actors which passed via constructor):
//                 ┌──────────┐
//                 │ manager  │
//                 └──▲──┬──▲─┘
//       ┌────────────┘  │  └────────────┐
//       │               │               │
// ┌─────┴──────┐        │        ┌──────┴──────┐
// │ visualizer │        │        │   planner   │
// └─────┬──────┘        │        └──────┬──────┘
//       │               │               │
//       │          ┌────▼───┐           │
//       └─────────►│  node  │◄──────────┘
//                  └────────┘
//
// Initial implementation will be as simple as possible:
// - Use a single actor for managing the graph (nodes and edges).
// - Only add and update operations for nodes and edges will be supported.
// - No error handling or recovery will be implemented in the initial version (any errors will terminate the system,
//   and experiment have to be restarted manually).
trait MapMpi[F[_]]:
  // Initialize the map network with given input and output variables, and optional visualization.
  def init(metadata: Metadata, inVars: Set[Variable.Input], outVars: Set[Variable.Output]): F[Unit]

  // Load a map network from dump. Will fail if the map network is already initialized.
  def load(dump: MapDump): F[Unit]

  // Dump the current state of the map network.
  def dump: F[MapDump]

  // Clean up the map network, stopping all actors and releasing resources.
  def reset(): F[Unit]

  // Check if the map network is initialized and ready to use.
  def isInitialized: F[Boolean]

  // Return the current input and output variables of the map network.
  def getIoVars: F[IoVars]

  // Add a new node to the map network, returning its unique identifier.
  def addNode(data: NodeData): F[MnId]

  // Add a new node to the map network, or just return ID of an existing node if one with the same name already exists.
  def upsertNodesByName(data: NodeData): F[MnId]

  // Add a new edge to the map network, associating it with the specified sample identifiers.
  def addEdge(key: MeKey, sampleIds: Set[SampleId]): F[MeKey]

  // Add manually defined samples to the map network, associating them with the specified nodes.
  // More info in `Manager.addManSamples(...)` description.
  def addSamples(samples: Set[Sample.Man], nodes: Map[MnId.Nim, NodeData]): F[Map[SampleId, Sample.Man]]

  // Synchronous planner tick (compute the next action for the given observation)
  // More info in `Planner.tick(...)` description.
  def syncPlannerTick(observation: Observation): F[Action]

object MapMpi:
  def apply[F[_]: {Async, LoggerFactory}](visualization: Option[Visualization]): Resource[F, MapMpi[F]] =
    for
      (guardian, scheduler) <- Guardian.create(visualization)
      actors <- Resource.eval(AtomicCell[F].of(Option.empty[MapMpiImpl.MapState]))
    yield new MapMpiImpl[F](guardian, scheduler, actors)
