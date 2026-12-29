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
import io.circe.{Decoder, DecodingFailure, HCursor, Json}
import io.circe.syntax.*
import planning.engine.common.enums.EdgeType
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

trait JsonSerialization:
  // Edges hold only IDs of nodes, the kind of a node is defined by the list (`con` or `abs`) it is dumped in.
  protected def edgesJson(edges: Set[MeKey]): Json = edges
    .toList.sortBy(k => (k.asEdgeType.toString, k.src.value, k.trg.value))
    .map(k =>
      Json.obj("type" -> k.asEdgeType.toString.asJson, "srcId" -> k.src.value.asJson, "trgId" -> k.trg.value.asJson),
    )
    .asJson

  protected def metadataJson(metadata: Metadata): Json = Json.obj(
    "name" -> metadata.name.value.asJson,
    "description" -> metadata.description.map(_.value).asJson,
  )

  protected def typeJson(varType: Type[?]): Json = varType match
    case Type.N(min, max)      => Json.obj("kind" -> "N".asJson, "min" -> min.asJson, "max" -> max.asJson)
    case Type.R(min, max)      => Json.obj("kind" -> "R".asJson, "min" -> min.asJson, "max" -> max.asJson)
    case Type.Bool(acceptable) => Json.obj("kind" -> "Bool".asJson, "acceptable" -> acceptable.toList.sorted.asJson)
    case Type.Opt(options)     => Json.obj("kind" -> "Opt".asJson, "options" -> options.asJson)

  protected def variablesJson(variables: Iterable[Variable]): Json = variables
    .toList.sortBy(_.name.value)
    .map(v => Json.obj("name" -> v.name.value.asJson, "type" -> typeJson(v.varType)))
    .asJson

  protected def ioVarsJson(ioVars: IoVars): Json = Json.obj(
    "in" -> variablesJson(ioVars.in.values),
    "out" -> variablesJson(ioVars.out.values),
  )

  protected def conNodeJson(id: MnId.Con, data: NodeData.Con): Json = Json.obj(
    "id" -> id.value.asJson,
    "name" -> data.name.map(_.value).asJson,
    "description" -> data.description.map(_.value).asJson,
    "ioName" -> data.ioName.value.asJson,
    "valueIndex" -> data.valueIndex.value.asJson,
  )

  protected def absNodeJson(id: MnId.Abs, data: NodeData.Abs): Json = Json.obj(
    "id" -> id.value.asJson,
    "name" -> data.name.map(_.value).asJson,
    "description" -> data.description.map(_.value).asJson,
  )

  protected def nodesJson(nodes: MapDump.Nodes): Json = Json.obj(
    "con" -> nodes.con.toList.sortBy(_._1.value).map(conNodeJson).asJson,
    "abs" -> nodes.abs.toList.sortBy(_._1.value).map(absNodeJson).asJson,
  )

  // Manually defined sample is the one with a name, generated samples have no name and description.
  protected def sampleJson(id: SampleId, data: Sample.Data): Json = Json.obj(
    "id" -> id.value.asJson,
    "probabilityCount" -> data.props.probabilityCount.asJson,
    "utility" -> data.props.utility.asJson,
    "name" -> data.getInfo.map(_.name.value).asJson,
    "description" -> data.getInfo.flatMap(_.description).map(_.value).asJson,
    "edges" -> edgesJson(data.edges),
  )

  protected def samplesJson(samples: MapDump.Samples): Json = samples
    .data.toList.sortBy(_._1.value)
    .map(sampleJson)
    .asJson

  protected def decodeFailure[A](msg: String, c: HCursor): Decoder.Result[A] = DecodingFailure(msg, c.history).asLeft

  // Reads an array of entries as a map, an entry key (ID or name) must be unique within the array.
  protected def getMap[K, V](c: HCursor, field: String)(entry: Decoder[(K, V)]): Decoder.Result[Map[K, V]] = c
    .get(field)(using Decoder.decodeList(using entry))
    .flatMap: items =>
      val map = items.toMap
      if map.size == items.size then map.asRight else decodeFailure(s"Duplicate keys in '$field'", c)

  // Node IDs of the edges are resolved to `MnId` with the dumped nodes, given as `mnIds`.
  protected def edgesDecoder(mnIds: Map[Long, MnId]): Decoder[Set[MeKey]] =
    val edgeDecoder: Decoder[MeKey] = Decoder.instance: c =>
      def getMnId(field: String): Decoder.Result[MnId] = c.get[Long](field).flatMap: id =>
        mnIds.get(id) match
          case Some(mnId) => mnId.asRight
          case None       => decodeFailure(s"Edge '$field' = $id not found in dumped nodes", c)

      for
        label <- c.get[String]("type")
        edgeType <- EdgeType.fromLabel(label).leftMap(DecodingFailure(_, c.history))
        src <- getMnId("srcId")
        trg <- getMnId("trgId")
      yield MeKey(edgeType, src, trg)

    Decoder.decodeSet(using edgeDecoder)

  protected given metadataDecoder: Decoder[Metadata] = Decoder.instance: c =>
    for
      name <- c.get[String]("name")
      description <- c.get[Option[String]]("description")
    yield Metadata(Name(name), description.map(Description(_)))

  protected given typeDecoder: Decoder[Type[?]] = Decoder.instance[Type[?]]: c =>
    c.get[String]("kind").flatMap:
      case "N"    => (c.get[Long]("min"), c.get[Long]("max")).mapN(Type.N(_, _))
      case "R"    => (c.get[Double]("min"), c.get[Double]("max")).mapN(Type.R(_, _))
      case "Bool" => c.get[Set[Boolean]]("acceptable").map(Type.Bool(_))
      case "Opt"  => c.get[List[String]]("options").map(Type.Opt(_))
      case kind   => decodeFailure(s"Unknown variable type kind: $kind", c)

  protected def variableDecoder[V](make: (IoName, Type[?]) => V): Decoder[(IoName, V)] = Decoder.instance: c =>
    for
      name <- c.get[String]("name")
      varType <- c.get[Type[?]]("type")
    yield IoName(name) -> make(IoName(name), varType)

  protected given ioVarsDecoder: Decoder[IoVars] = Decoder.instance: c =>
    for
      in <- getMap(c, "in")(variableDecoder(Variable.Input.apply))
      out <- getMap(c, "out")(variableDecoder(Variable.Output.apply))
      ioVars <- IoVars[[A] =>> Either[Throwable, A]](in, out).leftMap(e => DecodingFailure(e.getMessage, c.history))
    yield ioVars

  protected val conNodeDecoder: Decoder[(MnId.Con, NodeData.Con)] = Decoder.instance: c =>
    for
      id <- c.get[Long]("id")
      name <- c.get[Option[String]]("name")
      description <- c.get[Option[String]]("description")
      ioName <- c.get[String]("ioName")
      valueIndex <- c.get[Long]("valueIndex")
      data = NodeData.Con(name.map(HnName(_)), description.map(Description(_)), IoName(ioName), IoIndex(valueIndex))
    yield MnId.Con(id) -> data

  protected val absNodeDecoder: Decoder[(MnId.Abs, NodeData.Abs)] = Decoder.instance: c =>
    for
      id <- c.get[Long]("id")
      name <- c.get[Option[String]]("name")
      description <- c.get[Option[String]]("description")
    yield MnId.Abs(id) -> NodeData.Abs(name.map(HnName(_)), description.map(Description(_)))

  protected given nodesDecoder: Decoder[MapDump.Nodes] = Decoder.instance: c =>
    for
      con <- getMap(c, "con")(conNodeDecoder)
      abs <- getMap(c, "abs")(absNodeDecoder)
    yield MapDump.Nodes(con, abs)

  // Sample with a name is read as manually defined one, sample without a name as generated one.
  protected def sampleDecoder(mnIds: Map[Long, MnId]): Decoder[(SampleId, Sample.Data)] = Decoder.instance: c =>
    def makeData(
        props: Sample.Props,
        name: Option[String],
        description: Option[String],
        edges: Set[MeKey],
    ): Decoder.Result[Sample.Data] = (name, description) match
      case (Some(n), _)    => Sample.Man(props, Sample.Info(Name(n), description.map(Description(_))), edges).asRight
      case (None, None)    => Sample.Gen(props, edges).asRight
      case (None, Some(_)) => decodeFailure("Sample with a description must have a name", c)

    for
      id <- c.get[Long]("id")
      probabilityCount <- c.get[Long]("probabilityCount")
      utility <- c.get[Double]("utility")
      name <- c.get[Option[String]]("name")
      description <- c.get[Option[String]]("description")
      edges <- c.get("edges")(using edgesDecoder(mnIds))
      data <- makeData(Sample.Props(probabilityCount, utility), name, description, edges)
    yield SampleId(id) -> data

  // Node IDs must be unique across concrete and abstract nodes, since edges refer to nodes by ID only.
  protected def getMnIds(nodes: MapDump.Nodes, c: HCursor): Decoder.Result[Map[Long, MnId]] =
    val ids: List[MnId] = nodes.con.keys.toList ++ nodes.abs.keys.toList
    val mnIds = ids.map(id => id.value -> id).toMap
    if mnIds.size == ids.size then mnIds.asRight else decodeFailure("Concrete and abstract nodes share an ID", c)

  protected given mapDumpDecoder: Decoder[MapDump] = Decoder.instance: c =>
    for
      id <- c.get[Long]("id")
      metadata <- c.get[Metadata]("metadata")
      ioVars <- c.get[IoVars]("ioVars")
      nodes <- c.get[MapDump.Nodes]("nodes")
      mnIds <- getMnIds(nodes, c)
      edges <- c.downField("graph").get("edges")(using edgesDecoder(mnIds))
      samples <- getMap(c, "samples")(sampleDecoder(mnIds))
    yield MapDump(DumpId(id), metadata, ioVars, nodes, MapDump.Graph(edges), MapDump.Samples(samples))
