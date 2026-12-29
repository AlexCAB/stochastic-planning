**Documentation**: 
* [Learning Akka Typed from Classic](https://doc.akka.io/libraries/akka-core/current/typed/from-classic.html)
* [Introduction to Actors](https://doc.akka.io/libraries/akka-core/current/typed/actors.html)
* [#Integrating Akka with Cats-Effect 3](https://alexn.org/blog/2023/04/17/integrating-akka-with-cats-effect-3/)

## Notes
---

**SBT commands:**
* `sbt compile`
* `sbt scalafmtAll`
* `sbt scalafixAll`


## Prompts 

---

#### Actor visualization algo:
❯ Implement visualization algo: 
1. `ManagerActor` after nodes added should send `Structure.Nodes.Added` message to `VisualizerActor`
2.  `ManagerActor` after edges added should send  `Structure.Edges.Added` message to `VisualizerActor`
3. `Structure.Nodes.Added` and  `Structure.Edges.Added` should be defined in  `planning.engine.planner.mpi.actors.visualizer.Messages`
4. `Structure.Nodes.Added` should contain `ids: Map[MnId, Option[HnName]]`
5. `Structure.Edges.Added` should contain `keys: Set[MeKey]`
6.  `VisualizerActor` should receive  `Structure.Nodes.Added` and `Structure.Edges.Added`and save added nodes and edges in it's state `planning.engine.planner.mpi.actors.visualizer.data.States.State`
7. `VisualizerActor` should have field `conNodes: Map[MnId.Con, Option[HnName]]`, `absNodes: Map[MnId.Abs, Option[HnName]]`, `srcLinkMap: Map[MnId, Set[Link.End]]`, `srcThenMap: Map[MnId, Set[Then.End]]`, `trgLinkMap: Map[MnId, Set[Link.End]]`,  `trgThenMap: Map[MnId, Set[Then.End]]`

❯ Replace all akka `!` operators with `planning.engine.planner.mpi.common.actor.ActorRefEx.send` helper method

❯ In `planning.engine.planner.mpi.actors.visualizer.data.States.State` remove validation that check if edge or node already added. Just replace with new if it already exist.

❯ In `ManageEdgesSpec` remove `"notify VisualizerActor with the upserted edges"` test. Instead add validation of `VisualizerActor.Structure.Edges.Added` sent in `"upsert a single edge"` and in `"upsert multiple edges from a single UpsertEdges message"`

❯ Write tests for  `planning.engine.planner.mpi.actors.visualizer.data.States.State`

❯ Update `NodeDataSpec` regard changed implementation 

❯ Analise previous git commit and refactor `planning/engine/planner/mpi/actors/node` and `planning/engine/planner/mpi/actors/visualizer` actor so they will have same structure as `planning/engine/planner/mpi/actors/manager`. Do not fix compilation errors. 

❯ Fix compilation errors in implementation (but not in tests). Ask about each error before fix.

❯ Replace `ActorRefEx.send` with the call of actor API method form `planning/engine/planner/mpi/actors/manager/Manager.scala` or `planning/engine/planner/mpi/actors/node/Node.scala` or `planning/engine/planner/mpi/actors/visualizer/Visualizer.scala`

❯ Remove `StaticActors. apply()`, instead create `StaticActors` where it was called

❯ In the `object Node` add `type Msg = Actor.Msg` to make `Actor.Msg` publicly available. Implement `Node.spawn` so it will construct `Actor.Def` inside. 

❯ Implement method `protected def askF[F[_]: MonadThrow, R](msg: M): F[R]`

❯ Refactor and fix unit tests regard refactored implementation

❯ Similar to `planning.engine.planner.mpi.actors.manager.FakeManager` also add `FakeNode` and `FakeVisualizer`

❯ Refactor test `ManagerActor.doHandleManagerError` in `HandleErrorSpec` similar to `ManagerActor.doHandleNodeError`

❯ Refactor tests in `ManageEdgesSpec` similar to `HandleErrorSpec`

❯ Refactor tests in `ManageNodesSpec` similar to `ManageEdgesSpec`

❯ In `ManageNodesSpec` and `ManageEdgesSpec` for each `fakeVisualizer.probe.expectMessageType[Visualizer.Msg]` add result verification 

❯ Replace rest `verifyVisualizerNotified` with patter like `fakeVisualizer.expectShowNodesAdded mustBe conRes`

❯ Refactor tests in `NodeStructureSpec` similar to `ManageEdgesSpec`

❯ Similar to  `FakeVisualizer` move all `*.probe.expectMessage*` to `FakeNode`

❯ Refactor tests in `NodeStructureSpec` similar to `ManageEdgesSpec`

❯ Implement `VisualizerStructureSpec` test for `Visualizer`, similar to how it done for Node in `NodeStructureSpec` tests

❯ Analise compilation error, suggest how to fix

❯ Add `getState` method to `FakeNode` and `FakeVisualizer` as it done in `FakeManager`

❯ In test `"ManagerActorSpec.AddNodes"` after `val state = managerEmpty.manager.getState` add state validation

❯ Also in tests `ManagerNodesSpec`add state validation at the end of "upsert node by name" test

❯ Now  in tests `ManagerNodesSpec` move state validation in helpers function, so only expected values and manager will be passed to it.

❯ In `"ManagerActor.UpsertEdges"` add  state validation, similar to `ManagerNodesSpec` tests

❯ In `NodeStructureSpec` in `"add source end of the edge` and `"add target end of the edge"` tests add  state validation, similar to `ManagerNodesSpec` tests. 

❯ In `VisualizerStructureSpec` tests add  state validation, similar to `ManagerNodesSpec` tests. 

❯ Consider new API definition  in `planning.engine.planner.mpi.actors.manager.Manager` trait. Update `planning.engine.planner.mpi.actors.manager.logic.ApiImpl` and  `planning.engine.planner.mpi.actors.manager.data.Message` regard new  new API definition. Do not compile.

❯ Consider new messages in `planning.engine.planner.mpi.actors.manager.data.Message`. In `planning.engine.planner.mpi.actors.manager.logic` add new handlers of this messages without implementation (use ??? operator) . Do not remove old handlers and do not compile.

❯ Consider new messages in `planning.engine.planner.mpi.actors.manager.data.Message`. In `planning.engine.planner.mpi.actors.manager.logic.Actor` update  `receive` function. Do not compile.

❯ Refactor `FakeNode` and `NodeStateSpec` regard updated `planning.engine.planner.mpi.actors.node.data.State`

❯ Refactor `NodeStateSpec` regard updated `planning.engine.planner.mpi.actors.node.data.State`

❯ Refactor rest tests in `NodeStateSpec` so they will be similar to `"add edge to outgoing map and sample map when empty"` test

❯ Refactor tests in `NodeStateSpec` so they will be similar to `"add edge to outgoing map and sample map when empty"` test

❯ Write tests in `NodeStateSpec` for new implementation of `planning.engine.planner.mpi.actors.node.data.State`, without live actor.

❯ To implement `doAddManSamples` method, it should:
1. Validate if all `MnId` used in `msg.samples` are in `msg.nodes` also.
2. With `upsertNodesByName` to create of find nodes from `msg.samples` and get they `MnId`'s.
3. With `manager.data.State.withNewSamples` to add samples from `msg.samples` to manager state and get they `SampleId`'s.
4. For each `MeKey` in each `Sample.Man.edges` for each sample in `msg.samples` to replace `Nim` with the corresponding `MnId` got from `upsertNodesByName`.
5. Take all `MeKey` from each `Sample.Man.edges` in `msg.samples` an group them by `MeKey`, so result collection will nave type `Map[MeKey, Set[SampleId]]`.
6. For each element from collection above to add edge using `upsertEdge` method. 
7. Report to the sender with `ManSamplesAdded` message. 

❯ Refactor and add new tests in `ManagerStateSpec` regard new implementation if `planning.engine.planner.mpi.actors.manager.data.State`.

❯ Refactor tests in `ManagerStateSpec`, without using `UnitSpecWithIOAndTestKit`. Consider as example `NodeStateSpec`.

❯ In `ManagerStateSpec` refactor test so they will use `async[IO]:`/`await`. Tests to refactor:
1. `add a named node to nodeRefMap and nodeNameMap, and increment nextMnId`
2. `add nodes with duplicate data`
3. `add manual samples to sampleDataMap and increment nextSampleId`
4. `add generated samples to sampleDataMap with no info and increment nextSampleId`
5. `return sample data for known sample IDs`

❯ Also add in `claude.md` rule that complex tests (which have more then one matcher) have to be written with using  `async[IO]:`/`await`.

❯ Implement `"NodeData.apply(Option[IoValue])"` test for `planning.engine.planner.mpi.common.data.node.NodeData.apply(ioValue: Option[IoValue]): NodeData` method.

❯ In `ManagerNodesSpec` refactor tests `"Manager.addNode(...)"`  and `"Manager.upsertNodesByName(...)"` regard new definitions in `planning.engine.planner.mpi.actors.manager.Manager` and implementation in `planning.engine.planner.mpi.actors.manager.logic.Nodes`

❯ In `ManagerEdgesSpec` refactor tests `"Manager.addEdge(...)"` regard new definitions in `planning.engine.planner.mpi.actors.manager.Manager` and implementation in `planning.engine.planner.mpi.actors.manager.logic.Edges`

❯ In `ManagerSamplesSpec` write tests for methods `addManSamples` and `addGenSamples` of `planning.engine.planner.mpi.actors.manager.Manager`. Find implementation of this methods in `planning.engine.planner.mpi.actors.manager.logic.Samples`.

❯ Fix `ManagerStateSpec` and `ManagerSamplesSpec` tests regard new implementation. Also in `ManagerStateSpec` add test for `getNodes` method.

❯ Add configuration in `.scalafmt.conf` to allow in line `if` like `)(using d: Def, ctx: Ctx): F[Set[MeKey]] = if sampleMap.isEmpty then Set.empty.pure else`

❯ In `planning.engine.planner.mpi.actors` add new actor with name `planner` and structure similar to `planning.engine.planner.mpi.actors.visualizer, it should:
1. API should have first method: `def step(observation: Observation): F[Action]`. Add it definition in `Planner` send message implementation in `ApiImpl`, messages in `object Message`, and handler in `Actor`. Future implementation of `step` method should be placed in `SimpleSyncPlanner` trait.
2. API should have second method: `def conNodeAdded(node: Node): F[Unit]`
3. `Definition` should have 2 fields: `inputVariables: Map[IoName, InputNode[F]]` and `outputVariables: Map[IoName, OutputNode[F]]`
4. `State` should have 2 fields: `inputNodes: Map[IoName, Map[HnIndex, Set[Node]]]` and `outputNodes: Map[MnId.Con, (HnIndex, Node)]` 

❯ Configure `.scalafix.conf` to fold import statements, for example: `import planning.engine.common.values.text.{Description, Name}` instead of:
```
import planning.engine.common.values.text.Description  
import planning.engine.common.values.text.Name
```

❯ Also add `FakePlanner`, `TestPlanner` and `WithTestPlanner`.


❯ Draw actors parent-child graph in pseudo-graphic: On top is `root` actor. Next level connected to `root` is `manager` and `visualizer` and `planner`. Bottom level is set of `node` actors, connected to `manager`.

❯ Draw actors dependency graph in pseudo-graphic: On top is `manager` actor. Next level connected to `manager` is `visualizer` and `planner`. Bottom level is `node` actor, connected to `manager`, `planner` and `visualizer`. 
Add arrows: `planner` and `visualizer` to `manager`, `planner` and `visualizer` and  `manager` to `node`. 

❯ Run unit tests in `pe-planner-mpi` and fix that failed.

❯ In `actors.planner.data.State` implement:
1. `withNewInNodes` which add data to `inputNodes` collection
2. `withNewOutNodes` which add data to `outputNodes` collection

❯ In `actors.planner.data.State` rewrite `withNewOutNodes` similarly to `withNewInNodes`.

❯ Implement `PlannerSateSpec` for `actors.planner.data.State`

❯ Implement `PlannerDefinitionSpec` for `actors.planner.data.Definition`

❯ Implement `PlannerDefinitionSpec` add success case for `conNodesByType` 

❯ Implement `PlannerStructureSpec` for `actors.planner.logic.Structure`, similarly as it done in `VisualizerStructureSpec`

❯ Implement VariableSpec for `mpi.common.io.Variable`, for now only for `validateNode` method

❯ Implement TypeSpec for `mpi.common.io.Type`, for all types: `N`, `R`, `Bool`, `Opt`

❯ In `scala/planning/engine/planner/mpi/actors/guardian/logic/ApiImpl.scala` add implementation similar to `scala/planning/engine/planner/mpi/actors/manager/logic/ApiImpl.scala`

❯ In `scala/planning/engine/planner/mpi/actors/guardian` add `TestGuardian` and `WithTestGuardian` classes, similar as it done in `TestVisualizer` and `WithTestVisualizer` (except state related methods, since Guardian do not have state).

❯ Implement `GuardianLifecycleSpec` tests using `WithTestGuardian`, similarly to `VisualizerStructureSpec`. It should have:
1. Test for `Guardian.initialize(...)`: Check that for not initialized method return created actors. And for initialized Guardian actor terminate. 
2. Test for `Guardian.reset(...)`: Check it passes ok for initialized and not initialized. 

❯ Refactor `GuardianLifecycleSpec` instead of define new `lazy val visualization: Visualization = new Visualization` use the one defined in `WithTestVisualizer`

❯ Implement `MapMpiImplSpec`:
1. Create and use `stub`'s for `Guardian`, `Manager`, `Planner` and `Visualization`.
2. Add test for `MapMpiImpl.init(...)`: Check if `Guardian.initialize` called with proper params. 
3. Add test for `MapMpiImpl.reset(...)`: Check if `Guardian.reset` called. 
4. Add test for `MapMpiImpl.addSamples(...)`: Check if `Manager.addManSamples` called. 

❯ Refactor `MapMpiImplSpec`: Use `scalamock` `stub` like `val plannerStub: Planner = stub[Planner]` for `Guardian`, `Manager`. instead of define it as separate class.

❯ Refactor `MapMpiImplSpec`: 
1. Replace mocking library form `scalamock` to Scala `mockito` and refactor related code.
2. Use Mockito `mock` like `val plannerStub = mock[Planner]` for `Guardian`, `Manager`. instead of define it as separate class.

❯ Add to `claude.md`: do not mix `async[IO]:` and `.asserting: result =>` in test. 
Bad example:
```
async[IO]:  
  mapMpi.init(vars).logValue(tn).await  
  mapMpi.addSamples(samples, nodes).logValue(tn).await  
.asserting: result =>  
  managerStub.addManSamples[IO](samples, nodes) was called  
  result mustBe Map.empty
```
Good example:
```
async[IO]:  
  mapMpi.init(vars).logValue(tn).await  
  val result = mapMpi.addSamples(samples, nodes).logValue(tn).await  
  
  managerStub.addManSamples[IO](samples, nodes) was called  
  result mustBe Map.empty
```

Use `.asserting: result =>` only for on matcher tests.

❯ Investigate warnings, try to fix:
```
Mockito is currently self-attaching to enable the inline-mock-maker. This will no longer work in future releases of the JDK. Please add Mockito as an agent to your build as described in Mockito's documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org.mockito/org/mockito/Mockito.html#0.3  
WARNING: A Java agent has been loaded dynamically (C:\Users\cabem\AppData\Local\Coursier\Cache\v1\https\repo1.maven.org\maven2\net\bytebuddy\byte-buddy-agent\1.17.7\byte-buddy-agent-1.17.7.jar)  
WARNING: If a serviceability tool is in use, please run with -XX:+EnableDynamicAgentLoading to hide this warning  
WARNING: If a serviceability tool is not in use, please run with -Djdk.instrument.traceUsage for more information  
WARNING: Dynamic loading of agents will be disallowed by default in a future release
```

❯ Run via all tests and refactor the tests which use `scalamock` so they will use Mockito.

❯ Write test for `mpi.MainInMemConf` similarly to `gsi.MainInMemConfSpec` 

❯ Fix `MapMpiImplSpec` regard new implementation

❯ Consider `gsi.MapInitRequestEx` as example and implement `mpi.MapInitRequestEx`. Also add tests for `mpi.MapInitRequestEx`.

❯ Add test for `getIoVars` in `MapMpiImplSpec`

❯ In `HiddenNodeDefExSpec` add tests for `HiddenNodeDefEx.toNodeData(...)` method

❯ In `HiddenNodeDefExSpec` rewrite `convert ConcreteNodeDef...` to use `testConNodeBoolDef`, `testConNodeFloatDef`, `testConNodeIntDef`, `testConNodeListStrDef`

❯ In `NewSampleDataExSpec` add tests for `NewSampleDataEx.toSample(...)` method

❯ In `MapAddSamplesRequestExSpec` add tests for `MapAddSamplesRequestEx.toNodes(...)` method and `MapAddSamplesRequestEx.toSamples(...)` method``

❯ In `MapAddSamplesResponseExSpec` add tests for `MapAddSamplesResponseEx.toMapAddSamplesResponse(...)` method

❯ In `MapInMemMpiServiceSpec` add tests for `MapInMemMpiService` class. Similar to `MapInMemGsiServiceSpec` tests.

❯ Refactor `VisualizerStructureSpec`: do mock `Visualization` instead of using `vizProbe`

❯ In `VisualizationMpiService` how to correctly implement `def init` method which should call `topic.publish1` method inside, so there will no conflict in between `IORuntime` passed as `def init` implicit parameter and other `IORuntime` passed via `VisualizationMpiService` implicit parameter?

❯ In `scala/planning/engine/api/model/visualization/mpi` add tests for `MpiInit.apply`, `MpiNewEdges.formMeKeys`, `MpiNewNodes.apply`

❯ In `scala/planning/engine/api/service/visualization/mpi` add tests for `VisualizationMpiService`

❯ Refactor `VisualizationMpiServiceSpec` to use `UnitSpecWithResource` instead of `UnitSpecWithData`, similar as it done in `MaintenanceRouteSpec`

❯ Consider implementation of `gsi.map.repr.DcgSampleRepr.repr` method. Write similar method in `mpi.repr.SampleRepr.repr` to build text representation for  `mpi.model.data.samples.Sample`. Same a for `DcgSampleRepr` add unit test which will print built representation. 

❯ Now `StructureReprBase` and `GraphStructure` helpers are not bound to effect type `F`, so:
1. Update it usages overall the code for fix compilation and tests
2. Refactor `SampleRepr`

❯ Write boilerplate code for methods `linkActivation`, `thenActivation`, `inference`, `planning` of `mpi.actors.node.Node` trait. In `mpi.actors.node.logic.ApiImpl`, `mpi.actors.node.data.Message`, `mpi.actors.node.logic.Actor` and `mpi.actors.node.logic.Planning`. In `Planning` leave implementation empty.

❯ A `mpi.actors.node.Node` trait changed, updated `mpi.actors.node.logic.ApiImpl`, `mpi.actors.node.data.Message`, `mpi.actors.node.logic.Actor` and `mpi.actors.node.logic.Planning` respectively.

❯ Fix `NodeStructStateSpec` and add test for `Struct.buildLookup` method

❯ Update `NodeStructStateSpec` regard changed implementation of `Struct` (method `buildLookup` was replaced with `lazy val lookup`)

❯ A `mpi.actors.node.Node` trait changed, updated `mpi.actors.node.logic.ApiImpl`, `mpi.actors.node.data.Message`, `mpi.actors.node.logic.Actor` and `mpi.actors.node.logic.Planning` respectively. The `mpi.actors.planner.Planner` trait also changed, updated `mpi.actors.node.planner.ApiImpl`, `mpi.actors.planner.data.Message`, `mpi.actors.planner.logic.Actor` and `mpi.actors.planner.logic.SimpleSyncPlanner` respectively.

❯ In `LookupSpec` write test for `Lookup.findInLinks`, `Lookup.findOutLinks`, `Lookup.findInThen`, `Lookup.findOutThen` 

❯ Fix `PlannerStructStateSpec` and add there test for `Struct.findInNodes(...)` method

❯ In `MapMpiImplSpec` add test for `MapMpiImpl.syncPlannerTick`

❯ Fix `PlannerStructureSpec`

❯ Fallow structure and approach of `PlannerStructureSpec` and implement test for `Planner.tick(...)` method in `PlannerSimpleSyncSpec`

❯ In `HuangWeightSpec` write tests for `planning.engine.common.values.plan.HuangWeight`

❯ In `NodePlanStateSpec` write tests for `mpi.actors.node.data.state.plan.Plan`

❯ Fix `LookupSpec` and update regard new implementation of `mpi.actors.node.data.state.plan.Lookup` 

❯ In `LookupSpec` add test for `outAbsLink` method

❯ In `ActivePathSpec` write tests for `mpi.actors.node.data.parts.ActivePath`, for `init` method

❯ Consider `NodeStructureSpec` as example. In `ActiveForestSpec` write tests for `Node.Con.activation` 

❯ In `PuCalculationSpec` write tests for `mpi.actors.node.logic.math.PuCalculation`

❯ In `StructureSpec` add test for `StructureSpec.setSampleTotalCount(...)` method

❯ In `mpi.actors.manager.logic.modules.SamplesSpec` for `Manager.addManSamples(...)` and `Manager.addGenSamples(...)` add verification if `SetSampleTotalCount` message sent.

❯ Update `mpi.actors.node.data.parts.LookupSpec` regard new implementation `mpi.actors.node.data.parts.Lookup`

❯ Update `mpi.actors.node.data.parts.ActivePathSpec` regard new implementation `ActivePath`

❯ Update `mpi.actors.node.logic.modules.plan.ActiveForestSpec` regard new implementation of `ActiveForest` trait 

❯ In `mpi.actors.planner.data.parts.ActiveStepsSpec` add tests for `mpi.actors.planner.data.parts.ActiveSteps` method

❯ In `mpi.actors.planner.data.state.TickSpec` add tests for `mpi.actors.planner.data.state.Tick` methods

❯ Write boilerplate code for `Visualizer.activeStepsFound` in `visualizer.logic.ApiImpl`, `visualizer.logic.Actor`, `visualizer.data.Message`. Then under `visualizer.logic.modules` add `trait Plan` where implement `doActiveStepsFound` which will covert `ActiveSteps` to `ActiveForest` and call `Visualization.activeStepsFound`.   

❯ In `visualizer.logic.modules.PlanSpec` add tests for `"Visualizer.activeStepsFound(...)"`

❯ In `VisualizationMpiServiceSpec` add test for `"VisualizationMpiService.activeStepsFound(...)"`

❯ In `MapMpiImplSpec` add tests for new methods: `MapMpi.addNode`, `MapMpi.upsertNodesByName`, `MapMpi.addEdge`

❯ Implement `MpiMapStructureBuildSpec`:
1. In `e2e.smoke.planner.mpi.data.MapData` define 2 `Variable.Input` and 3 `Variable.Output` with different types. And `Metadata` 
2. In `e2e.smoke.planner.mpi.data.ManSamplesData` add 2 defriend sample definition (see example of sample structure in `planner.mpi.test.data.SampleTestData`). Each sample should look like: `final case class ManSample(samples: Set[Sample.Man], nodes: Map[MnId.Nim, NodeData])`, `NodeData` define in `e2e.smoke.planner.mpi.data.NodesData`.
3. In `override val resource: Resource` create mocked `planning.engine.planner.mpi.Visualization` and instance of `planning.engine.planner.mpi.MapMpi`
4. There will be one long rest case split on several step:
	* Call `MapMpi.init()`, verify `Visualization.init` called with proper data.
	* Call `MapMpi.nodesAdded()`, verify `Visualization.nodesAdded` called with proper data.
	* Call `MapMpi.upsertNodesByName()` with new name, verify `Visualization.nodesAdded` called with proper data.
	* Call `MapMpi.upsertNodesByName()` with exist name, verify `Visualization.nodesAdded` not called.
	* Call `MapMpi.addSamples()` with 2 samples defined earlier, verify `Visualization.nodesAdded` and `Visualization.edgesAdded` called with proper data.
	* Call `MapMpi.addEdge()`, verify `Visualization.edgesAdded` called with proper data.
    
❯ In `planning.engine.tools.mpi.vizedit` generate hello world ScalaFX application

❯ `Map Network Visual Edit Tool` GUI app (class `VizEditTool`):
* Have 3 window `Main`(class `planning.engine.tools.mpi.vizedit.gui.windows.Main`), `Samples`(class `planning.engine.tools.mpi.vizedit.gui.windows.Samples`), `Planning`(class `planning.engine.tools.mpi.vizedit.gui.windows.Planning`). 
* `Main` is always displayed. 
* `Samples`, `Planning` windows displayed whin corresponding buttons on `Main` window.
* Each window split on 2 areas horizontally. 
* Upper area display graph network (with SmartGraph library) resizable in both directions. 
* Bottom area is control area, it resizable only in horizontal direction. 
* Control area of Main window should have buttons: `Reset Map`, `Load Map`, `Show/Hide Samples`, `Show/Hide Planning`
* Also control area of Main should have table view `I/O variables` with columns `Name`, `Type`, `Range`
Implement this initial app.

❯ Rewrite `GraphWindow`, wrap it API in cats-effect primitives:
1. Make `graph`, `graphPanel`, `stage` are private, add access methods if need.
2. Each public method return `F[some type]`
3. Use `AsyncFx` methods to isolate javafx tread. 
4. Replace `private var graphInitialized: Boolean = false` with cats-effect primitive 
 
❯ Instead of having graph defined in `GraphWindow` move it in separate component similar to `IoVariablesTable`. Then inject this component via constructor argument into each of the windows. 

❯ Do the similar for control areas: define 3 classes `MainControl`,  `SamplesControl`,  `PlanningControl` move there definitions from corresponding classes. Then inject control areas via constructor argument.

❯ Now remove `Main`, `Planning`, `Samples` classes. Instead rename `GraphWindow` to `Window` make it not abstract and use 3 times. 

❯ Rename and "Show/Hide Samples" and "Show/Hide Planning" to just "Show Samples" and "Show Planning" and change logic so they will just show windows. 

❯ In `mpi.vizedit.gui.components.Window`, implement:
1. Set window parameters from `Window.Config`
2. On call `def getConfig` get current window parameters and return as `Window.Config`

❯ Implement:
1. `ConfigReader.readOrDefault` - it should try to read config, if JSON file not found then generate default. If JSON file found, parse it to `GuiConf` and return.  
2. `ConfigWriter.write()` - it should get current config by `gui.getConfig`, convert it to JSON and save it to application folder, so it can be read by `readOrDefault`

❯ Consider `D:\Projects\AI\Algorithms\StochasticPlanning\python\yed\parsing\yed_class.py` python class. Rewrite it in Scala in `scala/planning/engine/yed` of this project. 

❯ Implement `Arguments.parse` with using **[scopt](https://github.com/scopt/scopt)** lib: For now it have one optional argument `yedpath`

❯ On click on "Load Map" button, standard open file dialog should be opened, with expected file type `*.graphml`. 

❯ On click on "Load Map" button, before show open file dialog, check `ControlAdaptor.isMapLoaded` and if so, show message "Map network already loaded, reset the current to load new one" and not show open file dialog.

❯ Rewrite `vizedit/yed/two-way-walk.graphml`, it should have same structure and content, but:
1. Maze look like:
```
 x12345  
y#######  
1##### #  
2##### #  
3#     #  
4##### #  
5##### #  
 #######
```
2. Agent starts form (1,3) and walk to (5,1) or (5,5). 
3. There will be only 2 IO vars: cell `number: 'C'` and `action: 'A'`
4. There should be 2 samples: firs is walk to (5,1), second is  walk to (5,5)

❯ In `VisualizerAdaptor.init`, it should:
1. Update main window title with metadata.name
2. Update `MainControl.ioVariablesTable` with list of variables from `IoVars`

❯ Rewrite `IoVariablesTable` similarly to `NetworkGraph`. Construct it in `object Main` and inject in to `MainControl` as constructor argument.

❯ In `IoVariablesTable` replace `def setRows(rows: Seq[IoVariableRow]): F[Unit]` with `def update(vars: IoVars): F[Unit]` and move all conversions to `IoVariablesTable` from `VisualizerAdaptor`

❯ Remove `runF` from `withGui` method. Avoid of leakage of GUI thread out of GUI classes.    

❯ Finish saving of work directory of MainControl to JSON config

❯ Fix exist tests. Add test for: `Sample.apply[F[_]: MT](id: SampleId, raw: New, nodes: Set[Node]): F[Sample]`. Verify `ShowSamplesAdded` sent on `doAddManSamples` and `doAddGenSamples` in `mpi.actors.manager.logic.modules.SamplesSpec`

❯ In `mpi.actors.visualizer.logic.Actor` and in `mpi.actors.visualizer.logic.modules.Structure` add handling of `ShowSamplesAdded`. I should convert `Set[Sample]` to `Set[SampleViz]` and call `Visualization.samplesAdded` with it. Also add test in `mpi.actors.visualizer.logic.modules.StructureSpec`.

❯ Implement samples list:
1. Similar to `IoVarsTable` write `SamplesTable` with columns `ID`, `name`, `Params` in formats `PN($probabilityCount), U($utility)`. Then add it to `SamplesControl`.
2. `SamplesControl` should have `State` to accumulate added samples on each call of `VisualizerAdaptor.samplesAdded`. On adding new samples `SamplesTable` should be updated.
3. One reset `State` and `SamplesTable` should be cleaned. 

❯ Fix error: `Exception in thread "JavaFX Application Thread" java.lang.IllegalStateException: Dispatcher already closed` it happens when closing main window when samples windows is shown. 


❯ Find `isShown` flag in `mpi.vizedit.gui.windows.Samples.Config` and in `mpi.vizedit.gui.windows.Planning.Config`:
1. Save it in JSON config along with the window parameters.
2. On start of application apply `isShown` to samples and planning window.
3. On terminate read and save `isShown to JSON.

❯ In `SampleGraph` add `def render(sample: SampleViz)`, which will draw the graph network, use nodes and edges style similar to `resources/vizedit/yed/two-way-walk.graphml`. Call render method in `SamplesControl.samplesAdded` when first sample added. 

❯ In `SamplesTable` implement call of `control.showSample` on click in sample table row.

❯ For the `SampleGraph` write layout, which will group nodes by layers, so on bottom layer concrete nodes will be placed, on the next layers abstract nodes. Similar as it shown in `resources/vizedit/yed/two-way-walk.graphml`.    

❯ Make `SampleGraph` background white and red arrow ends filled.  

❯ In `StructureSpec` add `Visualizer.reset()` test to verify reset method called on actor stop. 

❯ In `MapGraph`, implement `def nodesAdded` and `def edgesAdded`, which will visualize added nodes and edges. Graph visualization should look similar, to `SampleGraph`. 

❯ Make `MapGraph` and `SampleGraph` re-render graph (update it layout) on window re-size. 

❯ Use `vizedit/yed/two-way-walk.graphml` as example and fallow `vizedit/yed/boolean-functions.txt` description. Generate `vizedit/yed/boolean-functions.graphml`.

❯ In `SamplesTable` add column Description, and show there sample description 

❯ In `PlanningControl` implement: 
1. It should 3 row.
2. First row have switch view buttons in row: "Context", "Active forest",  "Planning forest", "Action graph". By default first "Context" button selected and inactive. When other button clicked it become inactive and prev button become active.
3. Second row split vertically on 2 columns, contain separate tables (they should update on map loaded and cleared when map reset):
	* First table is "Input variables", with 3 column: "Name", "Type", "Value" 
	* Second table is "Output variables", with 3 column: "Name", "Type", "Value"  
4. Third row have: on left side "Tick" button, next to it label "Time = $time", next after label input field "Utility = " for insert Double value. On the right side button "Reset plan"  

❯ Update `PlanningControl`:
1. Make "Tick" twice wider
2. To Utility edit up and down buttons with +1 and -1 steps.
3. For input variables "Values" cells should be editable. Type of edit should depend on variable type: 
	* For bool: unset, "true", "false" 
	* For list: unset or options from list
	* For float: unset or float input
	* For int: unset or integer input
	By unset should be a default value. 

❯ Actually remove Utility edit up and down buttons

❯ In `PlanningControl`, on "Tick" button click `state.time` should be incremented.

❯ Implement `ControlAdaptor.tick()` it should:
1. Be called on "Tick" button click.
2. Read from `PlanningControl`: time, utility, set variable values. Then build `planning.engine.common.graph.io.Observation` of this values.
3. Log input values
4. Call `def syncPlannerTick(observation: Observation): F[Action]`
5. Log output values
6. Use values from `Action` to update `Output variables`

❯ In `PlanningControl`, on "Tick" button click if at least one input value set, and if not show pop-up with warning and not call  `ControlAdaptor.tick()`

❯ In `PlanningGraphs` put `context`, `active`, `plan`, `actions` graph  in some UI box, so at only one of them show be shown at same time. Add this box to window in `mpi.vizedit.gui.windows.Planning`. In `PlanningControl` switch graphs on "Context", "Active forest", "Planning forest" and "Action graph" buttons.   

❯ In `PlanningGraphs` implement `def activeSteps(time: IoTime, forest: ActiveForest): F[Unit]`:
1. It should render activation graph from `forest: ActiveForest`.
2. It should look and have layout same as `SampleGraph`   

❯ Write boilerplate (message, implantation in `ApiImpl`, handler in `Actor.setup`, logic method without implementation in `Structure`) code for `planning.engine.planner.mpi.actors.node.Node.dump(...)` method. 

❯ Analyze if this is ok to call `Node.dump()` method from the `actors.manager.logic.Actor.receive()` method. Will there any issue beside blocking of `receive()` method`? 

❯ Update unit test for `assertOneElement`

❯ In `Manager.nodeDumped` replace `node: Node` argument with just `mnId: MnId`    

❯ Analyze `Struct.verifyConsistency` method, propose better implementation.

❯ Write unit tests for `Struct.verifyConsistency` and `Struct.getAllEdges`.

❯ In `Manager.nodeDumped` replace `dumpId: Long` argument type with `DumpId`    

❯ Refactor `actors.manager.data.State` similar to `actors.node.data.State`: 
1. Split current implementation on `Struct` and `Dump` classes
2. Move related to dump code to `Dump` class.
3. Update `State` class so it will have only fields `struct: Struct` and `dump: Dump`.
4. Update unit tests. 

❯ Refactor `manager.logic.modules.Dumps` regard changed definition of `MapDump` class. Also update unit tests.
 
❯ Implement `MapMpiImpl.def dump: F[MapDump]` and add unit tests. It should: 
1. Check if map initialized, faile if not.
2. Call `Manager.dump`
3. Build and return `MapDump`

❯ Remove `nextDumpId` from `MapState` and related logic. Return `DumpId` in `Manager.dump()` response then use to build `MapDump`.

❯ Implement in `common.dump.MapDumpEx`:
1. `toJson` serialize `MapDump` to a json.
2. `storeAt` check if folder exist and if so pretty print `MapDump` json to a text and stores as `*.json` file.
3. Add unit tests for both methods. 

❯ Implement in `common.dump.MapDumpEx.loadFrom`:
1. Read file at `path`, fail if not exist.
2. Try to parse as `MapDump`, fail if unsuccess

❯ Implement `dump` features in `VizEditTool`:
1. In `tools.mpi.vizedit.gui.controls.MainControl` add "Dump" button under `Load Map` button. 
2. When "Dump" clicked if map not loaded it should show message "Map network is not loaded". If map loaded it should show save file system dialog which return folder path and file name, then call `ControlAdaptor.dumpMap()`. Then if `dumpMap` failed show message "Failed to dump map network $error". 
3. `ControlAdaptor.dumpMap(folder: Path, name: String)` should call `map.dump()` then store serialized dump with `MapDumpEx.storeAt` 

❯ In `common.dump.JsonSerialization.sampleJson` remove "kind" field and related code. Also in `edgesJson` change result to silpler format like:
```
{  
  "type" : "LINK",  
  "srcId" : 6,  
  "trgId" : 4  
}
```







##### TODO: 
1. Fix bug: In the code, `updateTotalCount` sends the number of stored samples, not the sum of their counts.`
2. Fix bug: In current implementation of `planning.engine.planner.mpi.actors.node.data.state.Struct` neighbor nodes can't have LINK and THEN edges at the same time, which should be possible.
3. Q: Explicitly set `false/unknown` for concrete values of observed variable?
4. Q: Evaluate only paths with higher PU?
5. Implement context move algorithm. 
6. Add `derives CanEqual` where needed
7. Replace `extends AnyVal` with `opaque type ` where have sense



## Sticky notes 

---

```
def traverse_[G[_], B](f: A => G[B])(implicit G: Applicative[G]): G[Unit] =  traverseVoid[G, B](f)
def  traverse[G[_], B](f: A => G[B])(implicit ev$1: Applicative[G]): G[F[B]] = typeClassInstance.traverse[G, A, B](self)(f)


--yedpath pe-tools-and-it/src/main/resources/vizedit/yed/two-way-walk.graphml

 
rtx 5060 ti 16gb


"During processing message:\n"

[MP Planner]


unorderedTraverse

modules

sbt "planner_mpi/testOnly *MapMpiImplSpec"

sbt "planner_mpi/test"


def withNewNodes[F[_]: MonadThrow](  
    data: NodeData.Kit,  
    spawn: Map[MnId, NodeData] => Set[Node],  
): F[(Map[Node, Definition], State)] =  
  def extractNames(newNodes: Map[Node, NodeDef]): Map[HnName, Set[MnId]] = newNodes  
    .values.collect { case d if d.data.name.isDefined => d.data.name.get -> d.id }  
    .groupBy(_._1).map((name, ids) => name -> (ids.map(_._2).toSet ++ nodeNameMap.getOrElse(name, Set.empty)))  
  
  def updateState(newNodes: Map[Node, NodeDef]): State = this.copy(  
    nodeRefMap = nodeRefMap ++ newNodes.map((r, d) => d.id -> r),  
    nodeNameMap = nodeNameMap ++ extractNames(newNodes),  
    nextId = nextId + newNodes.size,  
  )  
  
  for  
    definitions <- data.nodes.zipWithIndex.traverse((node, i) => node.toDefinition(nextId + i, actors))  
    msIds = definitions.map(_.id)  
    _ <- msIds.assertDistinct("Duplicate node IDs in new nodes")  
    _ <- nodeRefMap.values.assertContainsNoneOf(msIds, "Node IDs already exist in the current state")  
    nodeRefs = spawn(definitions)  
  yield (nodeRefs, updateState(nodeRefs))




AbsData

NodeData.Abs



// Mockito's inline mock maker self-attaches as a Java agent at runtime  
Test / fork := true  
Test / javaOptions += "-Xshare:off"  
Test / javaOptions ++= (Test / dependencyClasspath).value  
  .map(a => fileConverter.value.toPath(a.data))  
  .find(_.getFileName.toString.startsWith("mockito-core-"))  
  .map(p => s"-javaagent:${p.toAbsolutePath}")  
  .toSeq


Params for Idea ScalaTest runnner:
  --sun-misc-unsafe-memory-access=allow
  -javaagent:C:\Users\cabem\AppData\Local\Coursier\Cache\v1\https\repo1.maven.org\maven2\org\mockito\mockito-core\5.23.0\mockito-core-5.23.0.jar
  -Xshare:off

```




