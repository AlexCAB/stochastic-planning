#### Notes
* **This is the general purpose algorithm**:
	* This is important to keep in meant that goal is to develop general purpose agentic algorithm. Different variant of which potentially should be capable to control complex system (like robots and self driven cars) and solve the problems that require deep planning (like development and management).     
	* The toy examples are just for checking and illustration of ideas. 
	
* **The idea to separate world and agent behavior probability looks reasonable**: 
	* It require explicitly mark knowledge base hidden nodes with observation or action state. 
	* The probability of action result (of an observation will appear after action executed) can be calculated from set of samples. 
	* The probability of chosen action after observation (agent habit) also can be calculated from set of samples, but ignored in planning. It however can be used by an heuristic to optimize agent behavior. 
	
* **The recognition (vertical activity propagation) stage ignores THEN edges (Q1)**:
	* The LINK edges in the knowledge base looks like forest (DAG of trees), where leaves are concrete nodes and roots are higher abstract nodes.
	* Example of those trees: 
		* `(root, benches, leaves) -> living_tree -> plant`
		* `(root, benches, leaves) -> graph_tree -> diagram`
	* When agent observe `(root, benches, leaves)` the `plant` and `diagram` nodes get some posterior probabilities.
	* Then on panning stage probabilities of `plant` and `diagram` nodes have to be corrected, depend on current context (Q2). Say if agent walking through the real forest then the `plant` node get the higher probability.    

* **Another toy example form CS188 course ([lection 17, Decision Networks and VPI](https://inst.eecs.berkeley.edu/~cs188/fa26/assets/lectures/cs188-fa26-lec17.pdf), slide 9, [[Decision network example]])**: 
	* In form of relation network this example can be represented:
		* As 2 input nodes: `Forecast` and `Weather` and one output node `Umbrella`
		* As 6 concrete nodes/variables one for each value: 
			* `Forecast -> {good, bad}`
			* `Umbrella -> {leave, take}`
			* `Weather -> {sun, rain}`
		* As 8 outcomes learned by agent during observation and action (all edges are THEN):
			1. `good -> leave -> sun  | P(ω) = 0.56 / 2 = 0.28, R(ω) = 100`
			2. `good -> leave -> rain | P(ω) = 0.03 / 2 = 0.015, R(ω) = 0`
			3. `good -> take -> sun   | P(ω) = 0.56 / 2 = 0.28, R(ω) = 20`
			4. `good -> take -> rain  | P(ω) = 0.03 / 2 = 0.015, R(ω) = 70`
			5. `bad -> leave -> sun   | P(ω) = 0.14 / 2 = 0.07, R(ω) = 100`
			6. `bad -> leave -> rain  | P(ω) = 0.27 / 2 = 0.135, R(ω) = 0`
			7. `bad -> take -> sun    | P(ω) = 0.14 / 2 = 0.07, R(ω) = 20`
			8. `bad -> take -> rain   | P(ω) = 0.27 / 2 = 0.135, R(ω) = 70`
	* Decision can be made same way as in lecture proposed:
		* Assume agent observed `Forecast = bad`.
		* This drop outcomes of `Forecast = good`, i.e. 1,2,3,4 and left with:
			* `bad -> leave -> sun   | P(ω) = 0.14 / 0.82 = 0.17, R(ω) = 100`
			- `bad -> leave -> rain  | P(ω) = 0.27 / 0.82 = 0.33, R(ω) = 0`
			- `bad -> take -> sun    | P(ω) = 0.14 / 0.82 = 0.17, R(ω) = 20`
			- `bad -> take -> rain   | P(ω) = 0.27 / 0.82 = 0.33, R(ω) = 70`
		* Then:
			* `EU(leave|bad) = 0.17 * 2 * 100 + 0.33 * 2 * 0 = 34`
			* `EU(take|bad)  = 0.17 * 2 * 20 + 0.33 * 2 * 70 = 53`
	
* **The sequences of observation and action on abstract level can be also represented as separate nodes**:
	* Say on concrete level we have seq: `C_O_1 -THEN-> C_A_1 -THEN-> C_O_2 -THEN-> C_A_2`
	* Then on abstract level it can be represented as `O -THEN-> A`
	* With abstract edges: `C_O_1 =LINK=> O`, `C_O_2 =LINK=> O`, `C_A_1 =LINK=> A`, `C_A_1 =LINK=> A`
	* In this case different `O` will represent different chains of observation and different `A` will represent different chains of actions. 
	* Typical case may look like one abstract `O` can be linked multiple abstract `A` Like `O -THEN-> (A_1, A_2, ... ,A_N)` each of which can have deferent utility. 
	
* **Assume on recognition stage all concrete nodes are independent (Q3)**: 
	* For example we 2 graph in the knowledge base: 
		* `(root, benches, leaves) -> tree`
		* `(root, number) -> equation`
	* When agent observe `{benches, leaves}` this impact probability of the `tree`, but not probability of the `equation`.
	* When agent observe `{root, benches}` this impact probability of both `tree` and `equation`.
	* In practice this mean that for the recognition stage calculation can be used simple message propagation algorithm: messages starts from active concrete nodes and propagated to the roots of the forest via LINK edges (Q4).
	
* **Time representation, general idea (Q5)**:
	* The knowledge base itself do not contain explicit time knowledge, it encode only the order of the events (observations and actions) via connecting of them by `THEN` edges.   
	* The time come into play in the planning graph, which split into past/history, current/active, future/plan parts (the history and active parts called `context`). 
	* How approximate it should work: 
		* Assume initially planning graph is empty.
		* At the first observation, during recognition phase a number of nodes/hidden variables are activated. Starting from bottom concrete nodes, ending most higher root abstract nodes. This structure will be a initial current/active forest (vertical DAG of many trees).   
		* Each node in active forest becomes a root of initial sequence forest (horizontal DAG of many trees). By outcoming THEN edges of the roots next nodes can be found. 
		* Having initial sequence forest (its roots) the planning process (horizontal propagation) can be started. I.e. walking over next outcoming THEN edges, building set of possible futures, evaluating expected utility of the next action, selecting and applying if there one. 
		* When the next action executed or observation observed, new active forest will be build and: 
			* If the node of next active forest is also the next expected node in sequence forest, it added into a exist paths of sequence forest (replacing the future node, which means that this predicted version of future vas correct).
			* If the node is also a previous current node in sequence forest (this happens for abstract nodes which reflect sequence of event, so several concrete node connected with THEN edges, can have LINK edges to the same abstract node), then do nothin. 
			* In any other cases active nodes starts its own sequence tree in sequence forest.
		* Paths of sequence forest that next nodes was not activated, are removed from sequence forest (it futures that proven incorrect).
		* To keep context (history and active nodes in planning graph) a reasonable size, the oldest nodes in the histories have to be removed or approximated in some way (Q6).  
		
* **Planning, general idea**:
	* Planning (or searching for best future) starts from most abstract level and go to the concrete level. The idea here is to start from common/abstract plan and then step by step concretize until concrete plan found. For example, for Pacman world may look like: 
		1. Upper abstract: `start from the beginning cell -> reach the end cell` 
		2. Intermediate abstract: `move forward -> turn left -> move forward again`
		3. Concrete: `right -> right -> right -> left -> left -> down -> down -> down`
	* This help to speedup of the planning, as number of evaluated concrete plans can be limited by known abstract plans. 
	* Also in mode complex system, the knowledge base can have a gaps, especially for low abstract and concrete level. So the higher abstract plan will act as a guide for filling those gaps. For example, of the Pacman world (above) if concrete level is missed some how, the agent will still know that it need to reach `end cell` and approximate path to it. So agent will need only recover concrete level but not the whole knowledge base. 
	* If we allow agent to calculate/build all futures for a given non empty context on some fixed depth D and look at the planning graph form the side, it will have form of the pyramid. On top small number of most abstract futures/plans, each of this plans expend in several less abstract plan on previous abstract level. And so on until concrete level which have the biggest numbers of the plans. 
	* Having all futures for a given context calculated agent can find best next action by calculate expected utility of calculated futures (or do this in some other way Q8). 
	* But calculation of all futures is expensive process. So it need to be optimized in some way. An idea is to represent searching of best action as a search problem and use an known search algorithm to resolve it. For example A* search algorithm with an heuristic. The search starts from higher abstract plan and moves in both direction (in depth incising number of events in each future and to bottom to reach concrete level), and heuristic is advice the vector of the search (Q7).   
	* In some cases is more important to find action fast, even if this is not the best (but good enough). For example when agent control some real system (like self-driven car) where reaction time is critical.   
	* In general case there is no plan/future depth limitation, but is limitation of time to agent decide next action. This mean agent planning as deep as it can, until next event (i.e. observation come or time to do action). At the next event panning graph refreshed and cut in depth. How deep planning can be in practice it mostly depend on amount of computational resources.
	
* **What the sample (or outcome) is**:
	* In general general sample (denoted with `ω` symbol) is as sequence of events (observations observed by agent and actions executed by agent) that ends with some reward (previously called utility). Some examples:
		* Pacman: `agent reach end cell and get +10 reward`, `agent meet ghost  and get -1 reward`
		* Trading bot (broker): `the broker made a profit from trading +1000 USD`, `the broker lost -100 USD`
	* The sample have probability count, in fact it count how many times the same sequence of events happened. From it probability of the sample can be calculates as `P(ω) = count / total_number_of_the_samples`
	* Initially the sample include only concrete nodes, but there should be an algorithm that properly build abstract levels on top of it, for example if agent observed `(root, benches, leaves)` concrete nods then also `tree` abstract node should be added, so the all top abstract levels will be impacted by added sample (Q9).   
	* The samples is the only source of knowledge base structure, in general a knowledge base graph is union of sample graphs. For example samples: `(root, benches, leaves) -> living_tree` and `(root, benches, leaves) -> graph_tree` will produce knowledge base graph `(root, benches, leaves) -> (living_tree, graph_tree)`, or in edges list representation: `{root -> living_tree, benches -> living_tree, leaves -> living_tree, root -> graph_tree, benches -> graph_tree, leaves -> graph_tree}`.

* **Understanding of agent goal**:
	* From the agent point of view the "goal" is an observed state of the world, reaching of which will give higher reward. 
	* Goal can be set outside or find by agent itself during searching of maximum expected utility. Examples:
		* Self-driving car: Here used set the distention for the cat. For example command "drive to home" can be encoded as abstract plan (all edges are THEN): `curren_location -> drive_action -> home_location`
		* Trading bot (broker): Here agent need to just maximize profit, so have to set goal itself. For example if it observe an event `Y` which likely will drop the price of company `X` agent should sell it actions. It can be represented as abstract plan (all edges are THEN) `event_Y_observed -> sell_company_X_actions -> company_price_dropped -> money_saved`
	* Technically goal can be seen as end observation node in the higher abstract plan, i.e. `home_location` and `money_saved` from examples.  
	* Agent task is to find optimal concrete plan of how to reach goal (means plan that end node is connected with goal node by outgoing LINK edge, i.e. node which is more concrete observation of goal node). Which can be seen as filling of gap on underlying abstract levels or as concretization of abstract plan. For example for self-driving car may look like:
		1. `curren_location -> drive_action -> home_location`
		2. `start at the street 1 -> pass the street 2 -> dirve untill home building -> park around home building`
		3. `start moving -> 100 meters forward -> turn left -> ... -> 30 meters forward -> park on road side`

* **Understanding of rewards**:
	* From now `utility` is value of the future/plan, not the value of outcome (which now is `reward`).
	* The plan is the sequence of events, or path in sequence forest of planning graph after context. 
	* A plan can include (or build base one) multiple samples. The utility is calculated of reward of included sample. Each sample can be included in sequence of events (context and plan):
		* Fully (from first to the end sample node): In this case reward can have full impact. Since it strictly tell the agent "if you fallow exactly plan, you will get exactly this reward" 
		* Partially: In this case reward should be discounted (Q10). Such samples sample can just advice, like "there is change that this plan will end up at this reward, or may be not".
	* Since plan can include multiple samples, it also can include multiple rewards, at the events when simple ends or leave the plan. For example (all edges is THEN): 
		* Samples: 
			* S1: `e10 -> e1 | R(ω) = 10` - `e10` is not in the plan so reward discounted 
			* S2: `e1 -> e2 -> e2 | R(ω) = 20` - full reward   
			* S3: `e3 -> e4 -> e11 | R(ω) = 30` - at `e4` it leave the plan so reward discounted 
			* S4: `e4 -> e5 -> e6 | R(ω) = 40` - not yet fully covered by plan (it will cover as calculation progressing) 
		* Plan: `some_context -> e1(of S1, R = 5) -> e2(R = none) -> e3(of S2, R = 20) -> e4(of S3, R = 15) -> e5(R = none)`
 
* **Action selection**:
	* In case after an observation there is actions and observations (like `o1 -THEN-> (o2, o3, a1, a2)`), we treat them as "do nothing" actions and calculate expected utility for them also.  
	* Sequence of action or observation falloweв one after another (like `o1 -> o2 -> o3` or `a1 -> a2 -> a3`), considered as one observation or action. 
	* Bellman equation can be used to calculate expected utility of the actions, as it proposed in `8. Proposed approach` of [[02 T1 - Analysis of Initial Idea]]. Definition:
		* `o` - is an observation (state in terms of MDP), it can be one or group or the nodes in panning graph. 
		* `a` - is an action, it also can be one or group or the nodes in panning graph.
		* `Q(o, a) = Σ over o′ [P(o′ | o, a) * (R(o, a, o′) + γ * V(o′))]` - value of the action node (chance in terms of MDP).
		* `V(o) = max over a [Q(σ, a)]` - value of observation (of observed world state).
		* `R(o, a, o′)` - reward of the transition from `o` to `o′` (Q11).
		* `P(o′ | o, a)` - probability of o′ be observed if `o` observed and `a` executed (Q12).  
		* `γ` - discount value in range `(0,1)` 
		
* **Overall planning and action selection algorithm**: 
	1. Assume the there in panning graph already is some context and recognition of observation is done, so active nodes are get they probabilities.   
	2. First/forward step: Starting from the most higher (that have no outgoing LINK edges) abstract active nodes (call them `o_k=0^active`, where `k` is level of abstraction from the top), run the build if future/plan forest of planning graph. So we start from the active node, then in knowable base tracing its outgoing THEN edges to the next higher abstract nodes (call them `o_k=0^p=0` or `a_k=0^p=0` or `e_k=0^p=0` if no matter if this action or observation, where `p` depth of the plan starting from the context, 0 is next node after active in context). Found nodes added to planning graph. Tracing each of the branch until node that have attached reward. This way we get future most abstract (have only nodes that not have outgoing LINK edges or `k=0` nodes) forest where each path ends with the node (leaf) with attached reward.
	3. Second/backward step: Starting from leafs with reward, using Bellman equation, calculate `V(o)` and `Q(o, a)` along the forest until beginning active nodes (`o_k=0^active`). This give root value `Q(o_k=0^active, a_k=0^p=0)` for each action fallowed after active node or `V(o_k=0^p=0)` for observation. Fallowed observations after active nodes, considered as "do nothing" actions and `V(o)` instead of `Q(o, a)` used in further calculations. 
	4. This two steps can be repeated to grow higher abstract plans further to the next rewards, until timeout (in this case paths with higher values calculated on previous iteration can be prioritized) or until root `V(o_k=0^p=0)` and `Q(o_k=0^active, a_k=0^p=0)` will converge.      
	5. Got values of next nodes (`Q(o_k=0^active, a_k=0^p=0)` or `V(o_k=0^p=0)`) discounted on active node (Q13) probability (which got on recognition stage), like `U(e_k=0^p=0) = Q(o_k=0^active, a_k=0^p=0) or V(o_k=0^p=0) / P(o_k=0^active)`. The idea here is reduce value of the futures/plans which related to less likely observations. 
	6. We calculated higher abstract level of the planning graph. Next calculate underlying abstract level (`k=-1`) using the same approach with forward and backward step, but with the next limitations:
		1. Order `e_k=0^p=0` on utility `U(e_k=0^p=0)`, so for the nodes with higher utility, the calculation will be performed first. 
		2. The space of planning is restricted by `k=-1` nodes that have outgoing LINK edges to`k=0` nodes. Say we take first node `e_k=0^p=0` with higher utility, then trace it incoming LINK edges and find set of `e_k=-1^p=0` nodes (i.e. connected by THEN edges with `o_k=-1^active` and by LINK edges with selected `e_k=0^p=0`). This set will be a start nodes for forward step (2). Then with in forward step on the tracing we check that each next `e_k=-1^p` have LINK connection with `e_k=0^p`. The idea here is only to check less abstract (`k=-1`) futures/plans that is a concretized versions of found and selected more abstract (`k=0`) future/plan.  
	7. Repeat this calculations for further for each underling abstract level, until concrete level reached. Which give us utilities `U(e_con^p=0)` for concrete next events that can be used to and execute concrete actions (or "do nothing" if better choice is to just wait for next observation). 
	8. Once action executed or next observation received it generate new activation forest, which extend context and plans/futures are recalculated (Q14).  
	

#### Open questions: 
1. How to correctly express separate recognition inference in relation network rules? Should the sample be split on vertical and horizontal subgraphs or just ignore of THEN edges will be enough (to check against relation network definition)?    
2. How to combine vertical and horizontal inference? One idea is to run vertical first and calculate vertical posterior probabilities, then for horizontal inference vertical result will be a prior probabilities. But how in this case it should be implemented in terms of relation network definition?
3. Does assumption "concrete nodes are independent" is correct, i.e. does this not impact a quality of object recognition? To check how it works in `Forest Augmented Naive Bayes (FAN) Bayesian networks`, `Bayesian Neural Networks (BNNs)`, `Bayesian Flow Networks (BFNs)`.   
4. Is the simple message propagation algorithm will correctly calculate probabilities? Check how the message propagation algorithm works in general in probabilistic graphical models, then see if simplified  version can be applied.
5. Still not sure about this idea and approach, it need to be re-worked and verified again. 
6. How exactly to keep  keep context with in a reasonable size, still not clear. Just removing older nodes may lead to incorrect planning. Check how this problem solved in the other researches (if there is some).
7. The question of how to find best action is still open. The idea of using of A* search is very raw and need further investigation. 
8. Do use approach from `Decision Networks and VPI` lecture ([[Decision network example]])? Or there is better alternative? 
9. Building of abstraction hierarchy is not trivial task. Check how this problem solved in the other researches (if there is some).  
10. How to discount reward for partially included samples? And does it need at all?
11. Not each observation have assigned reward, it can be at the end of the chain of several steps. How to spread it over all steps? Should id be spread evenly? 
12. The `P(o′ | o, a)` can be extracted for the underlying outcomes. But the algorithm need more work, since outcomes can be split and it will require to calculate local joint distribution (see `6. Conclusions and future work stated by the author` of [[01 Directed Probabilistic Graphical Model summary]]). 
13. This probably should be not the active node probability itself, but the probability of whole history path in context. The question here is to how to calculate it. 
14. How to re-calculate planning graph on new event is also open question. No need to rebuild all plans/futures, only remove incorrect and add new (if there is incorrect or new) and recalculate the plans which context part probability `P(o_k^active)` has changed.   

