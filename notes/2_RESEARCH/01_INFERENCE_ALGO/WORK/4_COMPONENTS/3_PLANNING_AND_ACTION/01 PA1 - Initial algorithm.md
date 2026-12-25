Continue of works in:
* Initial idea: 
	* [[01 T1 - Initial Idea]]
	* [[03 T2 - Ideal knowledge base]]
	* [[05 T3 - Improvements notes]]
* Recognition and context:
	* [[01 RC1 - Initial algorithm]]
* Learning and worlds:
	* [[01 LW1 - Initial algorithm]]

#### Notes:

###### 001 Goal: 
* ???  
###### 002 Terms update:
* ???
###### 003 Common idea of futures unfold (concretization), taxi example:
* Common idea:
	* Each abstract trajectory at level `k` have set of underlying trajectories at level `k=-1`, connected to upper trajectory by `LINK` edges (underlying trajectories in some cases can be missed from the knowledge base, but in this case agent have to restore them by exploring of the world). This structure should be build during model learning.    
	* Unfolding starts from the higher abstract futures:
		* For each `k=0` future run expected utility evaluation. Order futures base on utility, so the futures with higher utility will be explored/unfolded first. 
		* For each `k=0` trajectories (starting from best utility) find it underlying trajectories set `k=-1`, i.e. trajectories in which each event have outgoing LINK edge to `k=0` trajectory event with the same order (multiple `k=-1` event can connect one `k=0` event but it should be continuous chain of events). The found trajectories should have it history parts in the context, otherwise they considered not related and not explored.  
		* Run utility evaluation for each `k=-1` trajectories of the set, and for each set on `k=-1` level. So each possible (or known by agent) will get it expected utility value.
		* Calculate underlying trajectories set expected utility (Q1). This values will become a new expected utilities for upper `k=0` trajectories and will impact which next set of trajectories (i.e. `k=-2`) will be explored/unfolded first. 
	* The unfolding process continue recursively until concrete level will be reached.  
* Taxi example to illustrate idea above: 
	* Self-driven taxi, get command from user "drive to home", this can be represented as higher abstract trajectory `current_location -> drive -> home_location`. `current_location` is history in the context. 
	* Unfolding of `current_location -> drive -> home_location` may look like:
		* `street_1 -> drive_along_highway -> home_street`, `street_1` is in history an linked to `current_location`, unfolding:
			* ...continue to the concrete level...
		* `street_1 -> drive_through_the_city -> home_street`, unfolding next:
			* `street_1 -> street_3 -> street_5 -> home_street`, unfolding next:
				* ...continue to the concrete level...
			* `street_1 -> street_2 -> park_road -> home_street`, unfolding next:
				* ...continue to the concrete level...
	* In reality unfolded trajectories will be way more complex and will include observation like day time (say if it is morning or evening then drive through the city may not be good idea), weather, information about traffic jams, so on.
###### 004 Road cross case (taxi world):
Imagine simple taxi grid world 3x3 cell:
```text
 X  1  2  3
Y ###########
1 ##   E2  ##
2 # E1 C S1 # 
3 ##   S2  ##
  ###########
```
Where `S1` and `S2` is start cells at `[3,2]` and `[2,3]` and `E1` and `E2` is end cells at `[2,1]` and `[1,2]` and cross cell `C` at `[3,3]`. 
Assume there is only on level of abstraction in knowledge base and agent learned next 2 samples:
* `S_1: S1 -> Left -> C -> Left -> E1 | R = 20`
* `S_2: S2 -> Up -> C -> Up -> E2 | R = 10`
Let agent started from `S2` and step in to a cross `C`. At this point agent can go `Up` and get it `R = 10` or go `Left` and possibly get `R = 20`. 
Explore 2 cases:
* Turn `Left` is legitimate action and in this case agent should memorize always go there.
* Turn `Left` is illegal action and agent should avoid this in future. 
First of agent should be able to discover this option. Since `S1 -> Left -> C` is not in the history the sample `S_1` will be filtered out. But `C -> Left -> E1` will be added (Q1) as new trajectory when agent observe cell `C`. Then sequence DAG will look like (two sequence tree):
```text
S2 ~> Up ~> C ~> Up ~> E2   | U = (R = 10) * (W = 0.6) = 6
            C ~> Left ~> E1 | U = (R = 20) * (W = 0.4) = 8
    history | future 
         present
```
Where: `U` - is expected utility of the future, `R` - reward from sample, `W` - weight of the history, `P = 1` for all outcomes
Reward of `S_1` should be big enough to overcome longer history of `S_1`, otherwise agent will ignore new trajectory built from `S_2`. 
After agent reach `E1` and get it reward (positive if turn `Left` is legitimate or negative otherwise), the new sample will be added to knowledge base, and it will look like:
* `S_1: S1 -> Left -> C -> Left -> E1 | R = 20`
* `S_2: S2 -> Up -> C -> Up -> E2 | R = 10`
* `S_3: S2 -> Up -> C -> Left -> E1 | R = 20 (or -20)`
Next when agent started from `S2` and step in to a cross `C`, sequence DAG will look like (one sequence tree):
```text
S2 ~> Up ~> C ~> Up ~> E2   | U = (R = 10) = 10                                | calulated of S_2
            | ~> Left ~> E1 | U = Avg((R = 20), (R = 20 (or -20))) = 20 (or 0) | calulated of S_1 and S_3 (Q2)
```
Where `W = 1` since only one history.
The new sample `S_3` will cover `Left -> E1` future for given `S2 -> Up -> C` history (Q4), so no new trajectory will be added. And base on it agent can chose better next action. 
###### 005 Lookup futures by reduce history (initial idea):
Consider one abstraction level knowledge base and agent learned next 2 samples:
* `S_1: e1 -> e2 -> e3`
* `S_2:       e2 -> e3 -> e4 -> ...`
At the active/preset event `e3` when the history will look like `e1 -> e2 -> e3` there will be no samples to build future from, since `S_1` is ended and `S_2` is filtered out form the history. 
Here reduce history heuristic can be applied: it drop one event at the beginning of the history and try query samples with the sorter one, if still no samples fount then repeat until one event in the history left (Q4). 
For example above history will be reduces to `e2 -> e3` and `S_2` will be found. 
###### 006 Vertical knowledge base structure (actions DAG):
Vertical actions DAG is similar to observations DAG described in [[01 RC1 - Initial algorithm]], except it include only actions nodes and resolved on opposite order: from higher abstract nodes (`k=0`) to bottom concrete nodes. 
Actions DAG example(here and next same name of the node mean same node, used to avoid of edges crossing, also all edges have LINK type):
```test
Denote tree action DAG:
--------------------------------------

                            | <== pointer_X=111
          | <== point_to_tree <== pointer_Y=222
denote_tree 
          | <==     name_tree <== "this"
                            | <== "is"
                            | <== "a"
                            | <== "tree"

--------------------------------------
 k = 0         k = -1            concrete 
```
This actions DAG can be result of union of 2 samples:
```
S_1 (point to tree):
----------------------------------------------------------------------------
                           | <= pointer_X=111
denote_tree <= point_to_tree <= pointer_Y=222
----------------------------------------------------------------------------                                                   
S_2 (name tree):
----------------------------------------------------------------------------                             
denote_tree <= point_to_tree <=|_________________________
                               |        |       |       |
                             "this" -> "is" -> "a" -> "tree"         
----------------------------------------------------------------------------
```
Same as observations DAG, actions DAG can be seen as a set of collider patterns like `e1 -> e3 <- e2`, of two types:
* AND: Define set of cations that applied at same time (example is `S_1: point_to_tree <- (pointer_X=111, pointer_Y=222)`) or in sequence (example is `S_2: name_tree <- ("this" -THEN-> "is" -THEN-> "a" -THEN-> "tree")`).    
* OR: Define choice between two actions (example is `denote_tree <- (point_to_tree, name_tree)` in denote tree action DAG).
Same as observations DAG, type of the pattern is not property of the node, it fully defined by underlying node samples. 
###### 007 Samples similarity weights:
What if samples not match full (in example they are), say only five node are match, for example: `S_1: e1 -> e2 -> e3 -> e4` and `S_1: e5 -> e2 -> e3 -> e6` where only `e2 -> e3` part match. How in this case they should be merged in one trajectory. 
There is 2 option to try:
* Approximate answer here can be: Each sample is a piece of experience, so the question is "what the sample of experience can add to trajectory?". Which depend in how sample intersect, consider trajectory `e1 -> e2 -> e3 -> e4`:
	* Sample `e5 -> e2 -> e6` intersect in one event `e2`, so this add nothing to trajectory.
	* Sample `e5 -> e2 -> e3 -> e6` intersect in sub-chain `e2 -> e3`, so this add it add probability of `e3` fallowing after `e2`. Same for all other configurations where of sub-chain intersection.
	* Sample `e2 -> e3` fully in trajectory, so it add probability of `e2` to `e3` transition and also reward of this transition. 
* Another way to use partially intersected samples is to weight them on similarity to the current trajectory (which is similarity weights, as proposed by Claude in [[06 T3 - Analysis of Improvements notes]] in chapter  4.11). In simple case it may be: `similarity weights = num intersected nodes / num nodes in sample`.  

###### 008 Actions resolution  algorithm common description:
**Thoughts**: 
* Resolution start from higher abstract nodes. It goal is to eliminate all OR colliders from actions DAG, by make a chose for each of them.   
* Futures unfold the same way as it described above (in note 003), but all underlying futures should be connected to abstract future by LINK edges that form only OR colliders. Underlying node connected by AND colliders assumed to belong to one future. 
* The question here is that to do if 2 or more futures still connected by AND colliders? This mean there is one sample cover this 2 futures which look like: `S_1: o1 => o2 <= o3; a1 => a2 <= a3; o1 -> a1; o2 -> a2; o3 -> a3`, which we can treat as incorrect and not allow to add to knowledge base, since `o1 -> a1` and `o3 -> a3` edges is excessive.    
* From another side there can be 2 other samples, like:  `S_2: o1 => o2; a1 => a2; o2 -> a2` and  `S_2: o2 <= o3; a2 <= a3; o2 -> a2`, so it make `o1 ==> o2 <== o3` and `a1 ==> a2 <== a3` collides AND and OR type at the same time. Semantic of this is: at some time agent observed only `o1` or `o3` and made actions `a1` or `a3`, at some other time observations `o1` and `o3` come together and actions `a1` or `a3` was made also together. To reflect this correctly a planning graph should represent all this 3 cases as 3 separate futures. 
* The question here is how to represent underlying node connected by AND colliders in planning graph? Should it be a some special node? How to implement this in Pekko actors framework? 
???



#### Open questions:
1. How to expected utility should be calculated for underlying trajectories set? Should it be `avg`, `max` or `sum`?
2. Is this ok to use `avg` for compose multiple rewards? May be there is better solution.  
3. When to add new trajectory and when to not? Initial ideas id to do as in example, i.e. add new trajectories for outgoing node THEN edges which samples are not in the history. But this require more research for differed kind of samples intersection.   
4. What to do in case history reduced down to one event and samples still not found? As option: if there other trajectories then drop this one, if there only one, choose some random action as next event.
