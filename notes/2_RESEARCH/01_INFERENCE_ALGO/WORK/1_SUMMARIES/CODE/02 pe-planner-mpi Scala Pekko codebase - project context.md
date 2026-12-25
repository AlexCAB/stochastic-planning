# pe-planner-mpi (Scala / Pekko): project context for an agent

**Purpose of this document.** Context for a Claude agent (or developer) who will implement the inference algorithm in this codebase. It describes what the module is, how it is built, how it relates to the PRN manuscript, what already works, and exactly where inference is meant to go.

- **Code analysed:** `D:\Projects\AI\Algorithms\StochasticPlanning\scala\planning-engine\pe-planner-mpi\src`
- **Related documents:** the manuscript `ARTICLES/01 Directed Probabilistic Graphical Model.pdf`; the Python prototype summary `WORK/CODE_SUMMARY/01 PRN Python research implementation - architecture and patterns.md`; the literature comparison `WORK/ARTICLES_SUMMARY/00 Index and combined recommendations.md`
- **Written:** 2026-11-14
- **What was read:** all of `src/main` except the `ApiImpl` files of the guardian, manager and visualizer and the visualizer's `Definition` (64 of 73 files, the rest follow the same pattern). From `src/test`: the shared test bases, the node test helpers, `SimpleSyncSpec`, part of `ActiveForestSpec`, part of `SampleTestData`, and the names of everything else.
- **Not read:** anything outside `src`. Build files, library versions, the sibling modules and the `.claude` folder at the repository root were not available. Types imported from `planning.engine.common` are described from how they are used here, not from their source.

---

## 1. What the module is

`pe-planner-mpi` is one module of the `planning-engine` repository (siblings by folder name: `pe-common`, `pe-map`, `pe-planner-gsi`, `pe-rest-api`, `pe-tools-and-it`). It implements an agent's **map network** as a system of actors and a **planner** that, at each time step, takes an observation and must return an action.

The map network is a graph whose nodes are actors. Knowledge is stored as **samples**: small graphs of edges between nodes, each with a count and a utility. This is the manuscript's central idea (a model made of structured outcomes with counts) recast as a distributed, hierarchical, decision-making system.

Stack, as seen from imports: Scala 3 (indentation syntax, `given`/`using`, union types, enums), Apache Pekko typed actors, cats-effect, log4cats, pprint/fansi. Tests use ScalaTest style, `cats.effect.cps` (`async`/`await`) and the Pekko `ActorTestKit`.

## 2. Relation to the manuscript

| Manuscript (PRN) | This codebase |
|---|---|
| value / event e of a variable | **Concrete node** (`MnId.Con`, `NodeData.Con`): bound to one value of an IO variable (`IoName` + `IoIndex`) |
| (no counterpart) | **Abstract node** (`MnId.Abs`, `NodeData.Abs`): hidden node with no IO value, forming a hierarchy above concrete nodes |
| relation type r | Two fixed edge types on `MeKey`: **LINK** (abstraction: lower node to higher node) and **THEN** (temporal succession) |
| relation e1 ∩r e2 | `MeKey` (`Link(src, trg)` or `Then(src, trg)`), always directed |
| outcome ω | `Sample`: a set of edges plus the nodes they touch |
| outcome count | `Sample.Props.probabilityCount` |
| (no counterpart) | `Sample.Props.utility`, and the `PU(p, u)` pair computed per node |
| outcome set O / network Θ | Not stored as a list. Each node actor keeps its incoming and outgoing edges, and for every edge the set of `SampleId`s that contain it |
| total number of outcomes N | `Struct.totalSamplesCount`, pushed to every node by the manager |
| conditioning by outcome reduction (Formula 16) | Planned as intersection of an edge's `sampleIds` with a travelling set of active sample IDs (see section 7) |
| full joint by factor product | Not present and not intended. Inference is to be local message passing between node actors |

So the Scala design already adopts two things the manuscript lists as future work: a folded representation (edges indexed by sample, no list of outcome graphs) and local computation in place of a global joint. It adds hierarchy, time, utility and action selection, which the manuscript does not have.

## 3. Actor system

Parent-child tree (from the comment in `MapMpi.scala`):

```
Guardian
 ├── manager ── node 1 … node N
 ├── visualizer   (optional)
 └── planner
```

Dependencies passed at construction: visualizer and planner know nothing of each other's internals; the manager receives visualizer and planner; every node receives manager, visualizer and planner.

| Actor | Kind | Responsibility |
|---|---|---|
| **Guardian** | stateless | Root of the `ActorSystem`. `Initialize` spawns visualizer, planner, manager (in that order) and replies with their APIs. `Reset` stops and awaits all children. |
| **Manager** | stateful | Owns the structure. Generates `MnId` and `SampleId`, spawns node actors, keeps `nodeRefMap`, `nodeNameMap`, `sampleDataMap`. Adds nodes, edges and samples; tells every node the total sample count; notifies planner of new concrete nodes and the visualizer of structure changes. Receives node errors. |
| **Node** | stateful | One per map node, concrete or abstract. Holds its local structure (`Struct`) and its part of the plan (`Plan`). All activation, context, cleanup, inference and planning messages are handled here. |
| **Planner** | stateful | Drives a tick. Maps observed IO values to concrete nodes, starts activation, collects results, and replies with an action. |
| **Visualizer** | stateless | Forwards events to an external `Visualization` implementation supplied by the host. |

**Public entry point.** `MapMpi[F]` (created as a cats-effect `Resource`) is the only API seen from outside: `init`, `reset`, `isInitialized`, `getIoVars`, `addNode`, `upsertNodesByName`, `addEdge`, `addSamples`, `syncPlannerTick(observation): F[Action]`. Per its own comment it adapts the actor network to the REST API used by Python tools. `MapMpiImpl` holds the manager, planner and visualizer APIs in an `AtomicCell`.

## 4. Source layout and the per-actor pattern

```
mpi/
  MapMpi.scala, Visualization.scala          public traits
  map/MapMpiImpl.scala
  actors/Base.scala, Stateful.scala, Stateless.scala, ApiBase.scala
  actors/<actor>/
      <Actor>.scala          API trait with documented methods; companion with spawn(...)
      data/Definition.scala  immutable constructor dependencies
      data/Message.scala     sealed message protocol
      data/State.scala       state root (stateful actors); data/state/*, data/parts/* hold its pieces
      logic/Actor.scala      object extending Stateful or Stateless plus module traits; receive = dispatch
      logic/ApiImpl.scala    wraps the ActorRef; implements the API with tellF / askF
      logic/modules/*.scala  handler traits (self: Actor.type =>), one concern each
      logic/math/*.scala     calculations (node only)
  model/data/...             MeRef, Metadata, MnRef, NodeData, NodeType, StepKey, Sample, ActiveForest
  model/io/...               IoVars, Variable (Input/Output), Type (N, R, Bool, Opt)
  model/error/FatalException.scala
  repr/                      Representable (pprint rendering), SampleRepr
```

Every actor is written the same way, and new work should follow it:

- **Callers never see `ActorRef`.** They hold the API trait (`Node`, `Planner`, `Manager`, `Visualizer`), whose methods return `F[Unit]` (tell) or `F[R]` (ask, 5-second timeout in `ApiBase`).
- **Handlers are pure-style functions**: `doXxx[F[_]: S](msg, state)(using Def, Ctx): F[St]` for stateful actors, returning the new immutable state; `F[Behavior]` for stateless ones.
- **State is an immutable case class tree** with small transformation methods that validate and return a new value (`Plan.withActiveSteps`, `Struct.upsertEdgeSrc`, `State.mapPlanR`).
- **Effects are tagless-final.** Context bounds: `MT` (MonadThrow), `S` (Sync), `Async`. Inside an actor the effect is run as `IO` synchronously on the actor's own thread through a private `IORuntime` (`Base`). `IO` is used for composition and error handling, not for concurrency; concurrency comes only from actors. That runtime must not leave the actor.
- **Validation** uses assertion extensions from `planning.engine.common.errors` that fail inside `F`: `"msg".assertionError`, `assertEquals`, `assertNonEmpty`, `assertContainsAllOf`, `assertNotContain`, `assertDistinct`.
- **Errors are fatal by design** in this first version. A node reports to the manager (`reportError`), which raises `FatalException` and stops; planner, guardian and visualizer raise it directly.
- **Everything logged is `Representable`** (messages, states); log lines are prefixed with the handler name in brackets.
- **Visibility is tight**: `private[mpi]`, `private[actors]`, `private[node]` and so on.
- **`GetState` / `SetState` messages** exist on stateful actors for tests.

Recipe for adding a message to an actor:
1. Add the case class to `data/Message.scala`.
2. Add a documented method to the API trait.
3. Implement it in `logic/ApiImpl.scala` with `tellF` or `askF`.
4. Write `doXxx` in a module trait under `logic/modules/`.
5. Add the `case` to `receive` in `logic/Actor.scala`.
6. Put state changes in pure methods on the state classes.
7. Extend the actor's `Fake…` test double and add a spec.

## 5. Data model

**Identifiers** (from `pe-common`): `MnId.Con`, `MnId.Abs`, and `MnId.Nim`, a placeholder ID used in incoming samples for nodes not yet in the map, which the manager resolves to real IDs. `SampleId`. `HnIndex`, a per-node running index assigned to each sample the node takes part in.

**IO variables.** `Variable.Input` / `Variable.Output`, each with a `Type` that maps values to an integer `IoIndex`: `N` (integer range), `R` (real range, stored as value × 10000), `Bool`, `Opt` (list of strings). Continuous inputs are therefore discretized. An `Observation` carries a time, a set of `IoValue`s and an optional utility; an `Action` carries a set of `IoValue`s.

**Samples.** `Sample.Man` (manually defined, with name and description, loaded from a seed map by a Python script) and `Sample.Gen` (to be produced by a learning loop). Both carry `Props(probabilityCount, utility)` and a set of edges. The stored form `Sample` adds its ID and node data.

**Node structure state** (`node/data/state/Struct.scala`):
- `incomingMap`, `outgoingMap`: `Map[MnId, EdgeData(neighbor, sampleIds, edgeType)]`, keyed by the neighbouring node.
- `sampleMap`: `SampleId -> SampleData(HnIndex, Props)` for samples that include this node.
- `totalSamplesCount`.
- `lookup` (`Lookup`): derived views by edge type and direction (`inLink`, `outLink`, `inThen`, `outThen`), the same grouped by sample, and `findOutAbsLink(sampleIds)` etc. for edges that carry at least one active sample.

**Node plan state** (`node/data/state/Plan.scala`): `steps: Map[StepKey, Step]`, `nextPathId`, `pu: Option[PU]`.
- `StepKey(mnId, pathId, depth)` identifies a step in the plan.
- `Step` is `Occurred`, `Active`, `Next` or `Planned`, each with a time and a `PlanStruct(up, bottom, prev, next)`: `up`/`bottom` link steps along the abstraction tree, `prev`/`next` along the sequence tree.

**Planner state**: `Struct` (which concrete node represents each input value; output nodes) and `Tick` (current time, reply address, previous Next steps, active concrete nodes, `ActiveSteps`, collected Next and Root steps).

## 6. What a tick does, and what is implemented

`Planner.tick` documents seven phases. Status in the code:

| Phase | Intended behaviour | Status |
|---|---|---|
| 1. Find concrete nodes | Map observed `IoValue`s to concrete nodes | **Implemented** (`SimpleSync.doTick`) |
| 2. Activation | Planner sends `ActivationCon` to each; each node activates its Next step for this time or creates a new Active root, then sends `ActivationAbs` up every outgoing LINK edge that carries an active sample; a node with no such edge is a root and returns the collected `ActivePath` to the planner | **Implemented** (`node/.../plan/ActiveForest.scala`, `Plan.withActiveSteps`, `planner/.../ActiveSteps`) |
| 3. Context update | `ContextMove`, `ContextExtend`, `ContextShrink` along THEN edges; nodes report `NextSteps` and `RootSteps` | Messages and API exist; node handlers return the state unchanged; planner handlers are `???` |
| 4. Cleanup | `PathCleanup`, `PathCut`, `TreeCut` remove plan paths that were not activated | Stubs |
| 5. Inference | Compute the P(N)·U(N) distribution over actions | Stub (`doInference`); documented only as TODO |
| 6. Planning | Extend the plan forest | Stub (`doPlanExtend`) |
| 7. Action selection | Choose the action | Not present |

Details of the implemented part that matter for what comes next:

- **Completion detection.** Each activation carries a `HuangWeight`. A node splits its weight equally among the LINK edges it forwards to; the planner sums returned weights per starting concrete node and treats the activation as complete when every sum is full. By its name and behaviour this is weight-throwing termination detection.
- **Active samples.** A concrete node starts with all of its own sample IDs as active. Abstract nodes use the set to choose which LINK edges to follow but pass it on unchanged.
- **PU values are placeholders.** `PuCalculation.calcInitPu` returns p = 1.0, u = 0.0; `calcNextPu` returns zero.
- **The tick reply is hard-coded.** When the active forest is complete the planner notifies the visualizer and replies with a fixed action (`IoName("R")`, index 1), marked "TODO Remove".
- **Structure building is complete**: adding nodes (also by name), edges and manual or generated samples, propagating edge ends to both nodes, and updating total counts.

## 7. Where the inference algorithm goes

Prepared hooks:

- `actors/node/logic/modules/plan/InferenceAndPlanning.scala`: `doInference(msg: Inference, state)` and `doPlanExtend`.
- `actors/node/data/Message.scala`: `Inference(prev: StepKey, next: StepKey)`, `PlanExtend(prev, next)`; matching API methods `Node.inference`, `Node.planExtend`.
- `actors/node/logic/math/PuCalculation.scala`: the two PU calculations.
- `actors/planner`: phases 5 to 7 of `tick`, plus the `Tick` state where per-tick results would be collected.

The only written design note is a TODO in `Struct.scala`, titled approximate inference:

1. For each outgoing edge, take the edge's sample IDs intersected with the active sample IDs carried by the inference message.
2. Compute (probability, utility) from those samples' props and `totalSamplesCount`.
3. Forward the inference message along edges where probability × utility exceeds a threshold.

In manuscript terms this is conditioning by outcome reduction performed locally at each node, with pruning.

Constraints an implementation must respect:

- Work only through messages between node actors and the planner; a node sees its own edges and samples, nothing global.
- Keep handlers as state-in, state-out functions and put arithmetic in `logic/math`.
- A tick is an `ask` with a 5-second timeout, so one tick's message cascade must finish within that or the timeout must change.
- Completion of a distributed pass needs an explicit mechanism; the activation phase's weight scheme is the existing example.

## 8. Things to check before building on it

Observations from reading; none were run.

- **Normalizer.** `updateTotalCount` sends the number of stored samples, while each sample also has a `probabilityCount`. If P is meant to be count over total count as in the manuscript, the total should probably be the sum of `probabilityCount`. Worth confirming the intent.
- **One edge per neighbour and direction.** Edge maps are keyed by neighbour ID, and upserting a different edge type for the same neighbour fails. A LINK and a THEN between the same ordered pair of nodes cannot coexist.
- **LINK hierarchy must be acyclic.** `ActivePath.append` rejects a node already on the path. THEN edges may form loops (the test data includes one).
- **Active sample set is never narrowed** during activation, so evidence from several observed values is not yet combined.
- **`doNextSteps` and `doRootSteps` throw** if those messages are ever sent.
- **Direction and probability.** Edges are directed, but nothing yet defines how direction enters a probability. The literature comparison recommends settling this explicitly (interventions, local normalization, or relation type as a selector variable).
- **Missing data.** Samples may cover only part of the node set, as in the manuscript; the same question about what non-observation means applies.

## 9. Tests

- 27 spec files mirror the main tree (model, manager, node, planner, visualizer, guardian, `MapMpiImpl`, `SampleRepr`).
- Shared bases: `UnitSpecWithIOAndTestKit` (extends `UnitSpecWithData`, defined outside this module; provides an `ActorTestKit`, system and scheduler) and `TestActorBase` (`getActorState`, `setActorState`, logging).
- For each actor there are three helpers: `Test<Actor>` (the real actor wired to fakes, with state access), `Fake<Actor>` (the API backed by a test probe, with `expect…` methods such as `expectActivationAbs`), and `WithTest<Actor>` (fixture trait).
- Shared data in `test/data`: `NodeTestData`, `EdgeTestData`, `SampleTestData` (a four-level example with concrete nodes c11–c14, abstract nodes a21–a42, LINK levels and several THEN paths including a loop).
- Spec style: `"Subject" should:` / `"behaviour" in newCase[CaseData]: (tn, data) =>` with an `async[IO]:` body; a private `CaseData` class per spec holds lazy fixtures.
- Typical node test: build a real node, attach fake neighbours, send one API call, assert on the messages the fakes received and on the node's state afterwards.

## 10. Vocabulary

| Term | Meaning here |
|---|---|
| map network | the graph of node actors holding learned structure |
| Mn / MnId | map node and its ID; `Con` concrete, `Abs` abstract, `Nim` placeholder for a node not yet in the map |
| Me / MeKey / MeRef | map edge; its key (type, source, target); the key with both node APIs |
| LINK / THEN | abstraction edge / temporal edge |
| sample | a stored outcome: edges, count, utility |
| HnIndex | a node's local index for a sample |
| PU | probability and utility pair for a node |
| step, path, plan forest | a node's occurrence at a time; a timeline of steps; all current timelines across the abstraction hierarchy |
| active forest | the trees of nodes reached by activation from the observed concrete nodes |
| tick | one observation-to-action cycle |
