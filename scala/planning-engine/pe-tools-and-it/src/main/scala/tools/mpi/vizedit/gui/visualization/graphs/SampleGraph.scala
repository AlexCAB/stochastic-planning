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
| created: 2026-10-30 |||||||||||*/

package tools.mpi.vizedit.gui.visualization.graphs

import cats.effect.Async
import cats.effect.std.Dispatcher
import cats.syntax.all.*
import org.typelevel.log4cats.LoggerFactory
import planning.engine.common.errors.*
import planning.engine.planner.mpi.model.data.samples.Sample
import tools.mpi.vizedit.gui.AsyncFx.*
import scalafx.Includes.*
import scalafx.scene.Node
import tools.mpi.vizedit.gui.components.NetworkGraph
import tools.mpi.vizedit.gui.visualization.Graph
import tools.mpi.vizedit.gui.visualization.layouts.NodesView

class SampleGraph[F[_]: {Async, Dispatcher, LoggerFactory}](graph: NetworkGraph[F]) extends Graph[F]:
  private val logger = LoggerFactory[F].getLogger

  override val node: Node = graph

  override def init: F[Unit] = graph.initGraph

  def render(sample: Sample): F[Unit] =
    for
      edgeMnId <- sample.edges.flatMap(_.mnIds).pure
      _ <- sample.nodes.keySet.assertContainsAllOf(edgeMnId, s"Sample ${sample.id} has edges with unknown nodes")
      _ <- graph.render(NodesView(sample.nodes, sample.edges))
      _ <- logger.info(s"SampleGraph rendered sample ${sample.id}")
    yield ()

  override def clear: F[Unit] =
    for
      _ <- graph.clear
      _ <- logger.info("SampleGraph cleared")
    yield ()

object SampleGraph:
  def apply[F[_]: {Async, Dispatcher, LoggerFactory}](): F[SampleGraph[F]] =
    for
      graph <- NetworkGraph[F]()
      _ <- fx(graph.getStyleClass.add("sample-graph"))
    yield new SampleGraph(graph)
