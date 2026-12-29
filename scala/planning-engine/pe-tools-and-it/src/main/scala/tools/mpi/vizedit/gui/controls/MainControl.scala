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
| created: 2026-10-23 |||||||||||*/

package tools.mpi.vizedit.gui.controls

import cats.effect.Async
import cats.effect.std.{AtomicCell, Dispatcher}
import cats.syntax.all.*
import common.dump.MapDumpEx
import org.typelevel.log4cats.LoggerFactory
import tools.mpi.vizedit.gui.AsyncFx.*
import scalafx.Includes.*
import scalafx.geometry.Insets
import scalafx.scene.control.Alert.AlertType
import scalafx.scene.control.{Alert, Button, Label}
import scalafx.scene.layout.{HBox, Priority, VBox}
import scalafx.stage.FileChooser

import java.nio.file.{Files, Path}
import MainControl.State
import tools.mpi.vizedit.adaptors.{ControlAdaptor, VisualizerAdaptor}
import tools.mpi.vizedit.gui.components.IoVarsTable
import tools.mpi.vizedit.gui.visualization.graphs.MapGraph
import tools.mpi.vizedit.gui.windows.{Planning, Samples}

// Control area of the Main window. Must be constructed on the FX thread (see `MainControl.apply`).
class MainControl[F[_]: {Async, Dispatcher, LoggerFactory}](
    mapGraph: MapGraph[F],
    ioVariablesTable: IoVarsTable[F],
    control: ControlAdaptor[F],
    visualization: VisualizerAdaptor[F],
    samples: Samples[F],
    planning: Planning[F],
    state: AtomicCell[F, State],
) extends HBox:
  private val logger = LoggerFactory[F].getLogger

  ioVariablesTable.vgrow = Priority.Always

  padding = Insets(10)
  spacing = 10
  children = Seq(
    new VBox:
      spacing = 10
      children = Seq(
        button("Reset Map")(resetMap),
        button("Load Map")(loadMap),
        button("Dump")(dumpMap),
        button("Show Samples")(samples.window.show),
        button("Show Planning")(planning.window.show),
      )
    ,
    new VBox:
      spacing = 5
      hgrow = Priority.Always
      children = Seq(Label("I/O variables"), ioVariablesTable),
  )

  private def resetMap: F[Unit] =
    for
      _ <- control.reset()
      _ <- logger.info("Run map network reset")
    yield ()

  // Standard open file dialog, modal to the Main window; `None` if the user cancels it.
  private def chooseYedFile(workDir: Path): F[Option[Path]] = fx:
    val chooser = new FileChooser:
      title = "Load Map"
      if Files.isDirectory(workDir) then initialDirectory = workDir.toFile // Dialog fails on a non-existing one
      extensionFilters += FileChooser.ExtensionFilter("yEd graph (*.graphml)", "*.graphml")

    Option(chooser.showOpenDialog(scene.value.getWindow)).map(_.toPath)

  // Modal to the Main window, blocks until the user closes it.
  private def showMessage(caption: String, message: String): F[Unit] = fx:
    new Alert(AlertType.Information):
      initOwner(scene.value.getWindow)
      title = caption
      headerText = None
      contentText = message
    .showAndWait()
    ()

  def getWorkDir: F[Path] = state.get.map(_.workDir)

  // Work directory is updated to the directory of the loaded file, only if the map was loaded successfully.
  private def chooseAndLoad: F[Unit] = state.evalUpdate: st =>
    chooseYedFile(st.workDir).flatMap:
      case Some(path) => control.loadMap(path).as(st.copy(workDir = path.getParent))
      case None       => logger.info("Load map cancelled by user").as(st)

  private def loadMap: F[Unit] = control.isMapLoaded.ifM(
    showMessage("Load Map", "Map network already loaded, reset the current to load new one"),
    chooseAndLoad,
  )

  // Standard save file dialog, modal to the Main window; `None` if the user cancels it.
  private def chooseDumpFile(workDir: Path): F[Option[Path]] = fx:
    val chooser = new FileChooser:
      title = "Dump Map"
      if Files.isDirectory(workDir) then initialDirectory = workDir.toFile // Dialog fails on a non-existing one
      initialFileName = "map-dump" + MapDumpEx.jsonExt
      extensionFilters += FileChooser.ExtensionFilter("Map dump (*.json)", "*" + MapDumpEx.jsonExt)

    Option(chooser.showSaveDialog(scene.value.getWindow)).map(_.toPath)

  private def chooseAndDump: F[Unit] =
    def showError(err: Throwable): F[Unit] =
      for
        _ <- logger.error(err)("Failed to dump map network")
        _ <- showMessage("Dump Map", s"Failed to dump map network $err")
      yield ()

    getWorkDir.flatMap(chooseDumpFile).flatMap:
      case Some(path) => control.dumpMap(path.getParent, path.getFileName.toString).handleErrorWith(showError)
      case None       => logger.info("Dump map cancelled by user")

  private def dumpMap: F[Unit] = control.isMapLoaded.ifM(
    chooseAndDump,
    showMessage("Dump Map", "Map network is not loaded"),
  )

  private def button(label: String)(action: => F[Unit]): Button = new Button(label):
    maxWidth = Double.MaxValue
    onAction = _ => runF(action)

object MainControl:
  final case class State(workDir: Path)

  def apply[F[_]: {Async, Dispatcher, LoggerFactory}](
      workDir: Path,
      mapGraph: MapGraph[F],
      ioVariablesTable: IoVarsTable[F],
      control: ControlAdaptor[F],
      visualization: VisualizerAdaptor[F],
      samples: Samples[F],
      planning: Planning[F],
  ): F[MainControl[F]] =
    for
      state <- AtomicCell[F].of(State(workDir))
      control <- fx(new MainControl(mapGraph, ioVariablesTable, control, visualization, samples, planning, state))
    yield control
