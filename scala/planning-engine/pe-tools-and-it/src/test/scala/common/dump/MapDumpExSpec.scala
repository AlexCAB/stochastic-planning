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

import cats.effect.IO
import cats.effect.cps.*
import common.dump.MapDumpEx.*
import io.circe.Json
import io.circe.literal.*
import io.circe.parser.parse
import planning.engine.common.UnitSpecWithData
import planning.engine.common.graph.edges.MeKey
import planning.engine.common.values.io.{IoIndex, IoName}
import planning.engine.common.values.node.{HnName, MnId}
import planning.engine.common.values.sample.SampleId
import planning.engine.common.values.text.{Description, Name}
import planning.engine.planner.mpi.model.data.map.Metadata
import planning.engine.planner.mpi.model.data.node.NodeData
import planning.engine.planner.mpi.model.data.samples.Sample
import planning.engine.planner.mpi.model.dump.{DumpId, MapDump}
import planning.engine.planner.mpi.model.io.{IoVars, Type, Variable}

import java.nio.charset.StandardCharsets
import java.nio.file.{Files, Path}

class MapDumpExSpec extends UnitSpecWithData:

  private class CaseData extends Case:
    val inVar: Variable.Input = Variable.Input(IoName("inVar"), Type.Bool(Set(true, false)))
    val outVar: Variable.Output = Variable.Output(IoName("outVar"), Type.N(0L, 5L))

    val conId: MnId.Con = MnId.Con(1L)
    val absId: MnId.Abs = MnId.Abs(2L)
    val linkKey: MeKey = MeKey.Link(conId, absId)
    val thenKey: MeKey = MeKey.Then(absId, conId)

    val manSample: Sample.Man =
      Sample.Man(Sample.Props(3L, 0.5), Sample.Info(Name("man-sample"), Some(Description("Manual"))), Set(linkKey))

    val genSample: Sample.Gen = Sample.Gen(Sample.Props(1L, -1.0), Set(linkKey, thenKey))

    val dump: MapDump = MapDump(
      id = DumpId(7L),
      metadata = Metadata(Name("test-map"), Some(Description("Test map"))),
      ioVars = new IoVars(Map(inVar.name -> inVar), Map(outVar.name -> outVar)),
      nodes = MapDump.Nodes(
        con = Map(conId -> NodeData.Con(Some(HnName("con-node")), None, inVar.name, IoIndex(1L))),
        abs = Map(absId -> NodeData.Abs(None, Some(Description("Abstract node")))),
      ),
      graph = MapDump.Graph(Set(thenKey, linkKey)),
      samples = MapDump.Samples(Map(SampleId(11L) -> genSample, SampleId(10L) -> manSample)),
    )

    val emptyDump: MapDump = MapDump(
      id = DumpId.init,
      metadata = Metadata(Name("empty-map"), None),
      ioVars = new IoVars(Map.empty, Map.empty),
      nodes = MapDump.Nodes(Map.empty, Map.empty),
      graph = MapDump.Graph(Set.empty),
      samples = MapDump.Samples(Map.empty),
    )

    val linkJson: Json = json"""{"type": "LINK", "srcId": 1, "trgId": 2}"""
    val thenJson: Json = json"""{"type": "THEN", "srcId": 2, "trgId": 1}"""

    val dumpJson: Json =
      json"""
      {
        "id": 7,
        "metadata": {"name": "test-map", "description": "Test map"},
        "ioVars": {
          "in": [{"name": "inVar", "type": {"kind": "Bool", "acceptable": [false, true]}}],
          "out": [{"name": "outVar", "type": {"kind": "N", "min": 0, "max": 5}}]
        },
        "nodes": {
          "con": [{"id": 1, "name": "con-node", "description": null, "ioName": "inVar", "valueIndex": 1}],
          "abs": [{"id": 2, "name": null, "description": "Abstract node"}]
        },
        "graph": {"edges": [$linkJson, $thenJson]},
        "samples": [
          {
            "id": 10,
            "probabilityCount": 3,
            "utility": 0.5,
            "name": "man-sample",
            "description": "Manual",
            "edges": [$linkJson]
          },
          {
            "id": 11,
            "probabilityCount": 1,
            "utility": -1.0,
            "name": null,
            "description": null,
            "edges": [$linkJson, $thenJson]
          }
        ]
      }"""

    val tempDir: Path = Files.createTempDirectory("map-dump-ex-spec")

    def readFile(name: String): IO[String] =
      IO.blocking(Files.readString(tempDir.resolve(name), StandardCharsets.UTF_8))

    def writeFile(name: String, text: String): IO[Path] =
      IO.blocking(Files.writeString(tempDir.resolve(name), text, StandardCharsets.UTF_8))

  "MapDumpEx.toJson" should:
    "serialize all parts of the map dump, with collections sorted by ID" in newCase[CaseData]: (tn, data) =>
      import data.*
      dump.toJson[IO].logValue(tn).asserting(_ mustBe dumpJson)

    "serialize an empty map dump" in newCase[CaseData]: (tn, data) =>
      import data.*
      emptyDump.toJson[IO].logValue(tn).asserting(_ mustBe json"""
        {
          "id": 0,
          "metadata": {"name": "empty-map", "description": null},
          "ioVars": {"in": [], "out": []},
          "nodes": {"con": [], "abs": []},
          "graph": {"edges": []},
          "samples": []
        }""")

  "MapDumpEx.storeAt(...)" should:
    "store pretty printed JSON of the map dump to the *.json file" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        dump.storeAt[IO](tempDir, "test-dump").logValue(tn).await
        val text = readFile("test-dump.json").await

        text mustBe dumpJson.spaces2
        parse(text) mustBe Right(dumpJson)

    "not add the extension when the name already has it" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        dump.storeAt[IO](tempDir, "test-dump.json").logValue(tn).await
        val files = IO.blocking(tempDir.toFile.list().toList).await

        files mustBe List("test-dump.json")

    "overwrite an existing file" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        emptyDump.storeAt[IO](tempDir, "test-dump").logValue(tn).await
        dump.storeAt[IO](tempDir, "test-dump").logValue(tn).await
        val text = readFile("test-dump.json").await

        text mustBe dumpJson.spaces2

    "raise an error when the folder does not exist" in newCase[CaseData]: (tn, data) =>
      import data.*
      dump.storeAt[IO](tempDir.resolve("not-exists"), "test-dump").logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("not exists or is not a directory"))

    "raise an error when the name is empty" in newCase[CaseData]: (tn, data) =>
      import data.*
      dump.storeAt[IO](tempDir, " ").logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Dump file name cannot be empty"))

  "MapDumpEx.loadFrom(...)" should:
    "load the map dump stored with storeAt" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        dump.storeAt[IO](tempDir, "test-dump").await
        val result = MapDumpEx.loadFrom[IO](tempDir.resolve("test-dump.json")).logValue(tn).await

        result mustBe dump

    "load an empty map dump" in newCase[CaseData]: (tn, data) =>
      import data.*
      async[IO]:
        emptyDump.storeAt[IO](tempDir, "empty-dump").await
        val result = MapDumpEx.loadFrom[IO](tempDir.resolve("empty-dump.json")).logValue(tn).await

        result mustBe emptyDump

    "raise an error when the file does not exist" in newCase[CaseData]: (tn, data) =>
      import data.*
      MapDumpEx.loadFrom[IO](tempDir.resolve("not-exists.json")).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Dump file not exists"))

    "raise an error when the file is not a JSON" in newCase[CaseData]: (tn, data) =>
      import data.*
      writeFile("broken.json", "{ not a json").flatMap(MapDumpEx.loadFrom[IO]).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Failed to parse map dump"))

    "raise an error when the JSON is not a map dump" in newCase[CaseData]: (tn, data) =>
      import data.*
      writeFile("other.json", json"""{"id": 1, "metadata": {"name": "test-map"}}""".spaces2)
        .flatMap(MapDumpEx.loadFrom[IO]).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Failed to parse map dump"))

    "raise an error when the JSON has duplicate node IDs" in newCase[CaseData]: (tn, data) =>
      import data.*
      val absNodes =
        json"""[{"id": 2, "name": "a", "description": null}, {"id": 2, "name": "b", "description": null}]"""
      val duplicateJson = dumpJson.hcursor.downField("nodes").downField("abs").set(absNodes).top.get

      writeFile("duplicate.json", duplicateJson.spaces2).flatMap(MapDumpEx.loadFrom[IO]).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Duplicate keys in 'abs'"))

    "raise an error when an edge refers to a node which is not in the dump" in newCase[CaseData]: (tn, data) =>
      import data.*
      val edges = json"""[{"type": "LINK", "srcId": 1, "trgId": 999}]"""
      val unknownNodeJson = dumpJson.hcursor.downField("graph").downField("edges").set(edges).top.get

      writeFile("unknown-node.json", unknownNodeJson.spaces2).flatMap(MapDumpEx.loadFrom[IO]).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Edge 'trgId' = 999 not found in dumped nodes"))

    "raise an error when concrete and abstract nodes share an ID" in newCase[CaseData]: (tn, data) =>
      import data.*
      val absNodes = json"""[{"id": 1, "name": null, "description": null}]"""
      val sharedIdJson = dumpJson.hcursor.downField("nodes").downField("abs").set(absNodes).top.get

      writeFile("shared-id.json", sharedIdJson.spaces2).flatMap(MapDumpEx.loadFrom[IO]).logValue(tn)
        .assertThrowsError[AssertionError](_.getMessage must include("Concrete and abstract nodes share an ID"))
