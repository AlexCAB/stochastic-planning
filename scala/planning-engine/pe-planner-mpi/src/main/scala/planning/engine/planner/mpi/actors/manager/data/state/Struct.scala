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

package planning.engine.planner.mpi.actors.manager.data.state

import cats.syntax.all.*
import cats.syntax.ext.*
import planning.engine.common.errors.*
import planning.engine.common.values.node.MnId.Nim
import planning.engine.common.values.node.{HnName, MnId}
import planning.engine.common.values.sample.SampleId
import planning.engine.planner.mpi.actors.node.Node
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.repr.Representable

private[manager] final case class Struct(
    // Next ID to assign to a new entities (incremented for each new entity)
    // In simple implementation `nextSampleId` and `nextHnIndexies` is in Manager state.
    // But in future `nextSampleId` it can be moved to a separate actor which will handle samples adding.
    nextMnId: Long,
    nextSampleId: Long,

    // List of all node in map network
    nodeRefMap: Map[MnId, Node],

    // Mapping from node names to node IDs. Used for finding nodes by name.
    nodeNameMap: Map[HnName, Set[MnId]],

    // List of all samples in map network.
    // In simple implementation it is in Manager state, but in future there should be some separate storage for it.
    sampleDataMap: Map[SampleId, Struct.SampleData],
) extends Representable:
  import Struct.SampleData

  def withNewNodes[F[_]: MT](
      data: Map[Nim, NodeData],
      spawn: (Long, NodeData) => F[(NodeData, Node)],
  ): F[(Map[Nim, (NodeData, Node)], Struct)] =
    def spawnAllNode: F[List[(Nim, (NodeData, Node))]] =
      data.zipWithIndex.toList.traverse((e, i) => spawn(nextMnId + i, e._2).map(n => e._1 -> (n._1, n._2)))

    def extractNames(nodes: List[Node]): Map[HnName, Set[MnId]] = nodes
      .collect { case n if n.data.name.isDefined => n.data.name.get -> n.mnId }
      .groupBy(_._1).map((name, ids) => name -> (ids.map(_._2).toSet ++ nodeNameMap.getOrElse(name, Set.empty)))

    def updateStruct(nodes: List[Node]): Struct = this.copy(
      nodeRefMap = nodeRefMap ++ nodes.map(n => n.mnId -> n),
      nodeNameMap = nodeNameMap ++ extractNames(nodes),
      nextMnId = nextMnId + nodes.size,
    )

    for
      nodes <- spawnAllNode
      mnIds = nodes.map(_._2._2.mnId)
      _ <- mnIds.assertDistinct("Duplicate node IDs in new nodes")
      _ <- nodeRefMap.keySet.assertContainsNoneOf(mnIds, "Node IDs already exist in the current state")
    yield (nodes.toMap, updateStruct(nodes.map(_._2._2)))

  private def withNewSamples[F[_]: MT, S](
      samples: Set[S],
      makeData: S => SampleData,
  ): F[(Map[SampleId, S], Struct)] =
    def updateStruct(samples: Map[SampleId, SampleData]): Struct = this.copy(
      sampleDataMap = sampleDataMap ++ samples,
      nextSampleId = nextSampleId + samples.size,
    )

    for
      withIds <- samples.zipWithIndex.map((d, i) => SampleId(nextSampleId + i) -> d).toMap.pure
      _ <- sampleDataMap.keySet.assertContainsNoneOf(withIds.keySet, "Sample IDs already exist in the current state")
      withData = withIds.map((id, sample) => id -> makeData(sample))
    yield (withIds, updateStruct(withData))

  def withNewManSamples[F[_]: MT](
      samples: Set[Sample.Man],
      nodes: Set[Node],
  ): F[(Map[SampleId, Sample.Man], Struct)] =
    withNewSamples(samples, sample => SampleData(sample.props, Some(sample.info), nodes))

  def withNewGenSamples[F[_]: MT](
      samples: Set[Sample.Gen],
      nodes: Set[Node],
  ): F[(Map[SampleId, Sample.Gen], Struct)] = withNewSamples(samples, sample => SampleData(sample.props, None, nodes))

  def getNode[F[_]: MT](id: MnId): F[Node] = nodeRefMap.get(id) match
    case Some(node) => node.pure
    case None       => s"Node ID $id not found in state".assertionError

  def getNodes[F[_]: MT](ids: Set[MnId]): F[Set[Node]] =
    for
        _ <- nodeRefMap.keySet.assertContainsAllOf(ids, "Some node IDs not found in state")
    yield nodeRefMap.view.filterKeys(ids.contains).values.toSet

  def getSamples[F[_]: MT](ids: Set[SampleId]): F[Map[SampleId, SampleData]] =
    for
        _ <- sampleDataMap.keySet.assertContainsAllOf(ids, "Some sample IDs not found in state")
    yield sampleDataMap.view.filterKeys(ids.contains).toMap

  def findByName[F[_]: MT](name: HnName): F[Option[Node]] = nodeNameMap.get(name) match
    case Some(ids) if ids.size == 1 => getNode(ids.head).map(Some(_))
    case Some(ids) => s"Expected exactly one node ID for name '$name', got: ${ids.mkString(", ")}".assertionError
    case None      => None.pure

private[manager] object Struct:
  final case class SampleData(
      props: Sample.Props,
      info: Option[Sample.Info],

      // Nodes that are connected to this sample via edges.
      // This is used for getting full sample data when needed (mostly for visualization).
      nodes: Set[Node],
  )

  val init: Struct = Struct(1L, 1L, Map.empty, Map.empty, Map.empty)
