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
| created: 2026-12-29 |||||||||||*/

package common.dump

import cats.syntax.all.*
import cats.syntax.ext.MT
import io.circe.parser.decode
import io.circe.Json
import io.circe.syntax.*
import planning.engine.common.errors.*
import planning.engine.planner.mpi.model.dump.{DumpId, MapDump}

import java.nio.charset.StandardCharsets
import java.nio.file.{Files, Path}

// JSON format of the map dump: all collections are written as arrays sorted by ID (or name),
// so the same map state always gives the same JSON text.
object MapDumpEx extends JsonSerialization:
  val jsonExt: String = ".json"

  extension (dump: MapDump)
    def toJson[F[_]: MT]: F[Json] = MT:
      Json.obj(
        "id" -> dump.id.value.asJson,
        "metadata" -> metadataJson(dump.metadata),
        "ioVars" -> ioVarsJson(dump.ioVars),
        "nodes" -> nodesJson(dump.nodes),
        "graph" -> Json.obj("edges" -> edgesJson(dump.graph.edges)),
        "samples" -> samplesJson(dump.samples),
      )

    // Stores the dump as pretty printed JSON to the `<folder>/<name>.json` file, an existing file is overwritten.
    // The effect is built with `flatMap`, so for lazy `F` (like `IO`) nothing is written until it is run.
    def storeAt[F[_]: MT](folder: Path, name: String): F[Unit] =
      def fileName(name: String): String = if name.endsWith(jsonExt) then name else name + jsonExt
      
      for
        _ <- name.trim.nonEmpty.assertTrue("Dump file name cannot be empty")
        isFolder <- MT.void.flatMap(_ => MT(Files.isDirectory(folder)))
        _ <- isFolder.assertTrue(s"Folder to store dump at not exists or is not a directory: $folder")
        json <- dump.toJson
        _ <- MT(Files.writeString(folder.resolve(fileName(name)), json.spaces2, StandardCharsets.UTF_8))
      yield ()

  // Loads the dump from the JSON file written by `storeAt`.
  def loadFrom[F[_]: MT](path: Path): F[MapDump] =
    def parse(text: String): F[MapDump] = decode[MapDump](text) match
      case Right(dump) => dump.pure
      case Left(err)   => s"Failed to parse map dump from $path: ${err.getMessage}".assertionError

    for
      isFile <- MT.void.flatMap(_ => MT(Files.isRegularFile(path)))
      _ <- isFile.assertTrue(s"Dump file not exists: $path")
      text <- MT(Files.readString(path, StandardCharsets.UTF_8))
      dump <- parse(text)
    yield dump

