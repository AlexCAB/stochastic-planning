Continue of works started in:
* [[01 T1 - Initial Idea]]
* [[03 T2 - Ideal knowledge base]]
* [[05 T3 - Improvements notes]]

Related works:
* Learning and worlds:
	* [[01 LW1 - Initial algorithm]]
* Planning and action:
	* [[01 PA1 - Initial algorithm]]
#### Notes:
###### 001 Goal: 
Goal of this part of work is to develop messaging based (will be implemented using Pekko) algorithms, which: 
* On world input will build recognition DAG starting from concrete nodes, ending with top abstract nodes.
* Extent context by adding next active nodes to planning graph and by adding new sequence trees. 
* Shrank context to keep it size manageable.  
###### 002 Terms update:
* **Forest -> DAG**: forest is correct name of structures since all of them are directed, next use DAG.
* **Planning graph**: whole network build during the planning process, composition of abstraction DAG and sequence DAG.
* **Abstraction forest -> Abstraction DAG**: figuratively vertical sub-network of planning graph, a DAG which include only LINK edges. 
* **Sequence forest -> Sequence DAG**: figuratively horizontal  sub-network of planning graph, a DAG which include only THEN edges. In fact is a set of non-overlapping directed trees.  
* **Sequence tree**: one tree from the sequence DAG.
* **Activation forest -> Recognition DAG**: a network built on agent input/observation. Not a part of planning graph, but used to update/extend it.
* **Observations DAG**: sub-graph of abstraction DAG consist only of abstraction nodes.
* **Actions DAG**: sub-graph of abstraction DAG consist only of action nodes.
* **Plan -> future**: future is part of trajectory after history nodes. 
* **Plan**: now it will be only set of actions of the future part of trajectory.
* **History**: if chain of the nodes before future. 
* **Context**: sub-graph of planning graph which include all histories chains and past and present recognition DAGs.
* **Trajectory**: a single path in sequence DAG denoted as `τ`. Consist of history and future. 
* **Active events/nodes**: the last node(s) in the history part of trajectory.
* **Next events/nodes**: the first node(s) in the future part of trajectory.
* `k`: will index level of abstraction in planning graph, `k=0` is a higher level of abstraction. 
* `p`: will be a index future step, `p=0` is next event or node in future chain.  
* `=>` and `->`: Short notation for LINK and THEN edges in sample. 
* `==>` and `-->`: Short notation for THEN and THEN edges in knowledge base. 
* `≈>` and `~>`: Short notation for THEN and THEN edges in planning graph. 
* `++>` and `+>`: Short notation for IO variable and value connection to concrete node (which represent node). 
* **observation node -> state node** - note 007, denote `s`.
* **action node -> choice node** - note 007, denote `q`.
###### 003 Samples filtering base on history:
Each sample in knowledge base is a piece of agent experience, in form of sequence of events (observations and actions). So the task of planning is to find experience relevant to the current situation (context) where agent is, build possible futures base one relevant experience, then find action plan from better future.
For the finding of relevant experience samples from knowledge base have to be filtered base on history trajectories from the agent context. 
For example if single level knowledge base have next samples:
* `S_1: e1 -> e2 -> e3 -> ...`
* `S_2: e1 -> e2 -> e4 -> ...`
For context `e1` and `e1 -> e2` both samples `S_1` and `S_2` will be used to build futures (Q1).
For context: 
```
e1 -> e2 -> e3
       | -> e4
```
Which have 2 trajectories `e1 -> e2 -> e3` and `e1 -> e2 -> e4`,  `S_1` will be used for build future of the first trajectory and `S_2` for the second.
Note: Filtering should not do any approximations (i.e. should not include any samples that not match exactly the history), all approximations should be done at learning phase, so the samples in knowledge base will be already an average of agent experience (it need for reduce size of knowledge base compared to set of exact samples) (Q2). 
###### 004 Vertical knowledge base structure (observations DAG):
Vertical knowledge base structure is a DAG, created by union of sample DAGs. Where nodes is a Boolean random variables representing a agent world events (for example if knowledge base is language model, then nodes will be a words and concepts), with type observation (reflect something agent can observe) or type action (reflect action which agent can apply against world, subject of [[01 PA1 - Initial algorithm]] part of research). All nodes are connected with LINK edges and split by abstract levels, starting from concrete nodes. Actions always connect with the actions and observations whit other observations (i.e. an action never connect with an observation by LINK edge).
Observations DAG example (here and next same name of the node mean same node, used to avoid of edges crossing):
```test
Tree observations DAG:
--------------------------------------
paper    ==> | 
root     ==> |
branches ==> |
leaves   ==> drawn_tree  ==> |
                             tree
leaves   ==> living_tree ==> |
branches ==> |
root     ==> |
soil     ==> |
--------------------------------------
concrete      k = -1           k = 0
```
This observations DAG can be result of union of 2 samples:
```test
S_1 (drawn tree):
----------------------------------------------------------------------------
paper    => drawn_tree  => tree 
root     => |
branches => |
leaves   => |
----------------------------------------------------------------------------   
concrete    k = -1         k = 0                                                       
S_2 (living tree):
----------------------------------------------------------------------------                             
  _____________________________| => living_tree => tree
  |          |         |       |
leaves -> branches -> root -> soil         

----------------------------------------------------------------------------
concrete                            k = -1         k = 0
```
Observations DAG can be seen as a set of collider patterns like `e1 -> e3 <- e2`. Two types of such patterns exist: 
* AND: Mean set of object features, by which object can be recognized. Features can be observed by agent at the same time (in one world tick, example `S_1: (paper, root, branches, leaves) => drawn_tree`) or observed one-by-one in neighboring tick, it this case features nodes have to be connected with THEN edges (example `S_2 : (soil, root, branches, leaves) => living_tree`). 
* OR: Mean set of objects of one kind, observed separately by the agent, in example above it is `(drawn_tree, living_tree) => tree`.
Type of the pattern is not property of the node, it fully defined by underlying node samples. For example, in observations DAG `e1 => e3 <= e2`, composed from:
* `S_1: e1 => e3`
* `S_2: e2 => e3`
* `S_3: e1 => e3 <= e2`
collider at `e3` have both AND and OR types. The same can be done in the tree example above if we add sample `S_3` which contain `living_tree => tree <= drawn_tree`. The semantics of this is: at some time agent only observed drawn tree (`S_1`) or living tree (`S_2`), and at some time agent observed both drawn and living tree (`S_3`).    
###### 005 Knowledge approximation:
Consider "H" graph in single abstraction level knowledge base:
```text
e1 --> |       | --> e5
       e3 --> e4 
e2 --> |       | --> e6
```
For example to represent probability dependency `P(e5 | e1 or e2)` and `P(e6 | e1 or e2)` need 4 samples (`P^c` is probability count):
* `S_1: e1 -> e3 -> e4 -> e5 | P^c = 5, P = .05`
* `S_2: e1 -> e3 -> e4 -> e6 | P^c = 10, P = .1`
* `S_3: e2 -> e3 -> e4 -> e5 | P^c = 25, P = .25`
* `S_4: e2 -> e3 -> e4 -> e6 | P^c = 50, P = .5`
And more samples to represent full probability distribution and even more to cover any nodes connected to `e1`, `e2`, `e3`, `e4`.  
To reduce number of samples we can split long samples to the smaller parts (Q3), then join this parts. Then use locally joined probability to recover full length sample probability.  
Example above can be represented as set of single edge samples (`S^s` is split sample):
- `S^s_1: e1 -> e3 | P^c = 15, P = 15/280 = 0.0536`
- `S^s_2: e2 -> e3 | P^c = 75, P = 75/280 = 0.2679`
- `S^s_3: e3 -> e4 | P^c = 100, P = 100/280 = 0.3571`
- `S^s_4: e4 -> e5 | P^c = 30, P = 30/280 = 0.1071`
- `S^s_5: e4 -> e6 | P^c = 60, P = 60/280 = 0.2143`
Then we can restore probabilities:  
- `S_1: P = 0.0536 * 0.3571 * 0.1071 ≈ 0.00205/0.0369 ≈ 0.056`
- `S_2: P = 0.0536 * 0.3571 * 0.2143 ≈ 0.00410/0.0369 ≈ 0.111`
- `S_3: P = 0.2679 * 0.3571 * 0.1071 ≈ 0.01025/0.0369 ≈ 0.278`
- `S_4: P = 0.2679 * 0.3571 * 0.2143 ≈ 0.02050/0.0369 ≈ 0.556`
Cost of approximation is:
* Less precise probabilities (as it shown on in example).
* Lost of causal sequence. I.e. sample `S_1` clearly define that after `e1` fallow `e5`. The set of `S^s_*` lost this knowledge, no way to find if after `e1` fallow `e5` or `e6`. 
This approximation approach is flexible, since only part samples can be approximated, i.e. in range from no samples spited to all samples spited (when all samples spited there will be just one sample per knowledge base edge). 
Minimal samples are:
* Single edge, like `e1 -> e2` which represent probability `P(e2|e1)`. In collides they represent OR pattern like: `e1 --> e2 <-- e3` consist of 2 samples: `e1 -> e2` and `e3 -> e2`
* Multi edge, like like `e1 -> e2 <- e3` or `(e1, e2, e3) -> e4`. In collides they represent AND pattern.
###### 006 Concrete nodes are dependent assumption:
Consider abstraction DAG:
```text
o^c_1 ==> |
          o_1 
    | ==> |
o^c_2     
    | ==> |
          o_2  
o^c_3 ==> |

```
Where `o^c` is concrete nodes.
If `o^c_1` and `o^c_2` is depended (i.e. there is sample `S_1: o^c_1 => o_1 <= o^c_2`), then when `o^c_1` is observed, it impact probability distribution of `o^c_2` which then can impact distribution of `o_2` since it connected to `o^c_2`.
But only if there exist sample like `S_2: o^c_1 => o_1 <= o^c_2 => o_2 <= o^c_3`, which denote probability dependency between `o^c_1` and `o_2` (which can happens for example when all `{o^c_1, o^c_2, o^c_3}` are observed at the same time). 
If there is no such sample (i.e. `{o^c_1, o^c_2}` (`S_1`) and `{o^c_2, o^c_3}` (`S_3: o^c_2 => o_3 <= o^c_3`) always observed in different times), then observation of `o^c_1` not impacting probability of `o_2`, i.e. we can tell `o^c_1 ⊥ o_2`.  
This all means, to calculate probability more precise, samples such a `S_2` have to be tracked (Q4, Q5).
###### 007 Generalization of observation and action (state and choice nodes):
The idea is to generalize observations and actions nodes, so now:
* State node - now may represent concrete or abstract observation, or an situation or sequence of events, examples: 
	* State as observations (as it was defined previously): 
		* Concrete nodes linked with input variables values.
		* Hierarchy of state nodes connected with only LINK edges (complex observation, as in tree example in note 004).  
		* Sequence of state nodes connected with THEN edges in between and LINK edges to state node (chain of observations).
	* State as situation - sequence of mix of state and choice nodes connected with THEN edges in between and LINK edges to state node. Represent an situation agent experienced in past.
* Choice node - represent choice agent have to make (or made in past), examples:
	* Choice as action (as it was defined previously):
		* Concrete nodes linked with output variables values.
		* Hierarchy of choice nodes connected with only LINK edges and bottom of which is concrete cation (complex action, note 006 in [[01 PA1 - Initial algorithm]]).
		* Sequence of choice nodes connected with THEN edges in between and LINK edges to state node (chain of actions).
	* Choice of situation - allow agent to choice a situation or set of situation (as mix of choices and states) which fallow after choice node, the situation which have better expected utility.
Note: In the code implementation there will no special kinds of nodes (like "complex observation" or "chain of actions") beside state and choice nodes, the kind of the node depends on what edges it have. For example state node becomes a "complex observation" when have multiple LINK edges to underlying nodes. 
Example of choosing of situation (same name means same node):
```text
-----------------------------------------------
              | --> s`^k=0_1 --> ...
      | --> q_1
      |       | --> s`^k=0_2 --> ...
s^k=0_1  
      |       | --> s`^k=0_3 --> ...
      | --> q_2
              | --> s`^k=0_4 --> ...
-----------------------------------------------
       | --> s`^k=-1_1 --> q`^k=-1_2 --> ...
s^k=-1_1          
       | --> s`^k=-1_3 --> q`^k=-1_4 --> ...    
-----------------------------------------------            
s^k=0_1 <== s^k=-1_1
-----------------------------------------------
       | ==> s`^k=-1_1
s`^k=0_1 ==> q`^k=-1_2
       | ==> ...
-----------------------------------------------
       | ==> s`^k=-1_3
s`^k=0_2 ==> q`^k=-1_4   
       | ==> ...       
-----------------------------------------------
```
Here if `q_1` will be selected on `k=0` level, then `s^k=-1_1 --> s'^k=-1_1 --> q'^k=-1_2 --> ...` will be selected on level `k=-1`, since it connected to situation state node `s'^k=0_1` by LINK edges.
Note: `q_1` and `q_2` have no underlying choice nodes at level `k=-1` which is now legitimate case.  
###### 008 Recognition algorithm common description:
**Thoughts**: 
* Assume that input variables can have special "unobserved" state, which means probability of all concrete nodes connected to such variables are not impacted. When an variable observed, then probability of concrete nodes which represent observed value of variable are set to 1 (means include samples that have this node), for the nodes connected to rest of variables values (beside observed) probability set to 0 (means exclude samples that have this node).   
**Algorithm (synchronous version)**: 
1. At each tick agent receives input set of observed values of input variables. Some input variables can be not observed, so they values are not input set, such variable do not inpact probability destribution. 
2. ???




###### 009 History importance problem (history weights):
**Thoughts**: 
* Weights should reflect how well history predict next observation   
* Other works: [[01 How other works weight a history]]
* How to correctly formulate problem
* Attention have nothing to do to this, attention managed by the future evaluation. I.e. agent will put attention to observation and act regard the better future.
* Agree in action, percept and reward
* The agent behaves as if its heaviest hypothesis were certain: `x* = argmax over x of w(x)`, then `argmax over a of Q(x*, a)`.
* Weights should be composition of history length and node probability calculated on recognition step. 
* Several observations and actions can fallow one-by-one in samples and knowledge base (this important for LLM implementation). 
* Sum of histories probabilities in the group (first group is `k=0` trajectories) should be 1, since they are not the exact histories, they are hypostasis. 


#### Algorithm description:
**Thoughts**: 
* Two steps managed by planner actor: Build recognition DAG, update context
* In this synchronous version planner actor will act as orchestrator, and run algorithm step by step. So it will be easier to explore and debug.    
* At the first activation step all nodes becomes a roots of sequence trees. Next steps will add to initially created trees.
* Active nodes push to the next nodes message, to mark them as the next. So when next activated, they will no need to search for previous.  
* For not connected samples, like: `S_1: e1 -> e2 -> e3` and `S_1: e2 -> e4`, at `e2` new sequence tree should be created. Because in this case agent have no direct experience that path ` e1 -> e2 -> e4` is possible, so should just assume this and verify. 


#### Open questions:
1. How to deal with not fully matched samples, for example: `S_1: e1 -> e2 -> e3 -> ...` and `S_2: e2 -> e4 -> ...` and `S_3: e0 -> e1`? Should `S_2` and `S_3` be discounted in some way because it not fully match history `e1 -> e2`? What other researchers suggested in this case? 
2. Does it ok to not use approximate filtering? Can some valuable experience be filtered out when exact filtering used? What other researchers suggested in this case?  
3. How to deal with reward when sample split? Should it also be split and if so in which proportions?  
4. Does calculating of depended concrete nodes are really improve object recognition (compared to just assume that all concrete nodes are independent and save computation resources)? Probably need to be tested on the real model. 
5. Is there sense to apply local joining for concrete nodes? It will be used with abstract nodes to recover knowledge approximation (note 005), but also can be used with concrete nodes to improve recognition. For example by local joining a `S_1: o^c_1 => o_1 <= o^c_2` and `S_3: o^c_2 => o_3 <= o^c_3` and get `S_2: o^c_1 => o_1 <= o^c_2 => o_2 <= o^c_3` even if this was never observed. The semantics of this is: if objects `o_1` and `o_2` share the same feature `o^c_2`. Then, when is chance that `o_1` is observed, then it slightly possible that `o_2` is also observed.
