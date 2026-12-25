#### Agent world:
For beginning it will be a simple Pacman game like world with next agent input and output:
* Input: Agent (Pacman) can observe it's position in the maze in form of coordinates `[x,y]`. And kind of object in front of it: beginning or end cell, wall (static obstacle) or ghost (dynamic obstacle, which can appear and disappear, but can't move). 
* Output: Is standard set of actions: `Up`, `Down`, `Left`, `Right`
The goal of the agent is to simply reach end cell, with minimum number of the steps and avoiding of the ghosts (so it is a variant of path finding problem). For this, agent have to analyze N it's previous observations and actions, then base on this and previous experience (collected over multiple previous rounds of the game) choose the next action. 
#### Structure of the knowledge base (also called `map` in this project):
The knowledge base build base on ideas described in `ARTICLES\01 Directed Probabilistic Graphical Model.pdf` article, with some modification. So it basically a relation network plus input and output variables. 

**Input and output variables:**
* IO variables is not the part of relation network, they righter serve for organization of IO values. Set of values joined in one variable assume that only one of this values can be active at the same time.     
* Each IO value is an observation for input variable and an action of output variable. One variable can't include both types, all values of one variable either observations or actions.
* IO values connected with the concrete nodes of relation network (representing prior probability of this value). Not necessarily all variable values connected, some or all can not have a concrete node connected.  
* If an value of input variable is observed or an action (represented by an value of output variable) is completed, then posterior probability of corresponding concrete node is set to 1, for the rest values of variable and they corresponding concrete nodes posterior probability is 0.
* For Pacman world there is 2 input variables and one output:
	* in `current_cell`: `[x,y]`
	* in `observed_object`: `{beginning, end, wall, ghost}`
	* out `move`: `{up, down, left, right, none}`

**Knowledge base relation network:**
* Each node is in fact a Boolean probability variable of 2 values `{observed, unobserved}`: `observed` - is sum of probabilities of outcomes/samples than include this variable and `unobserved = 1 - observed`. In code each variable represented by one Pekko actor. 
* There is 2 types of edges: `LINK` - connect abstract layers, `THEN` - represent time sequence. 
* Each outcome/sample beside probability `P(ω)` have also utility value `U(ω)`, learned from the world. For example, the sample that reflect situation when Pacman reached end cell successfully will have positive utility       
* The network can be imagine as two dimensional graph:
	* Vertically it composed of abstract layers (connected with `LINK` edges), where first layer at the bottom composed of concrete nodes, and the next layers are abstract (then higher then more abstract). For example for Pacman world, the concrete observation and action represented by concrete nodes. Next abstract layer can represent parts of the path, like `do 10 step forward` or `turn left at cell [3,6]`. The next abstract layer can represent full path, like `bad path`, `success but long path` so on. Vertical sub-graph is a basically DAG (or forest) and it can be treat as a Bayesian network. It used for object recognition/classification. For example if Pacman observe ghost on the path, it should recognize this path as not safe any more.           
	* Horizontally it composed of time sequences or paths (connected with `THEN` edges). Say on concrete layer it is sequences of concrete actions and observations. Horizontal sub-graph is DCG and it can be viewed as Markov decision process (MDP), where each state `S` and action `A` is an composition of network nodes,  probability `P` and reward `R` can be calculated from outcomes/samples probability and utility.     
#### Synchronous inference and planning (initial idea):
* Initially (for simplicity) assume that world and agent is a completely synchromism, which mean they integration can be clearly split on separate steps. Each step consist of 2 parts: 1. World changed, 2. Agent observe it and react and until agent reaction not complete world stay the same.  
* Goal of the planning is on each step, base on N previous observations and actions to find next action, so composition of such actions will be a optimal/best agent behavior (with in certain requirements). For example for Pacman world, the goal is to find next move in the maze, such that the compassion of this moves will be a optimal path from beginning to the end cell. 
* To find next action agent continuously build multiple possible plans (or scenarios), evaluate each of them in terms of probability `P(p)` and utility `U(p)` calculated out of `P(ω)` and `U(ω)` (Q1). Then chose best one and execute the next action it have. 
* Each plan is a sequence of events (observations and actions) and it can be split on 3 part: 1. `past` - N events that already happened (also called `context`), 2. `present` - the event that just happened (agent goal is to predict next event after this and if the next is action to choose best one). 3. `future` - chain of predicted event made for made for improve predicted `P(p)` and `U(p)` (then longer future chain then accurate `P(p)` and `U(p)`, but then more efforts it need to calculate).
* Set of the plans are organized in the forest graph (i.e. DAG composed of multiple trees without common root), which also called `plan forest` or `plan graph`. It separate from the map (relation network), but fallow it structure, except loops (they allowed in horizontally dimension) are unfolded into the chains with repeated nodes (since it fallow structure of map, from implementation point of view, the plan forest are distributed over the node Pekko actors, each actor maintain plan nodes corresponded to it map node/variable). 
* Approximate algorithm of finding next action at each step may look like:
	1. After previous step done, agent receive new observation of the world. Also he remember the action he chooses on previous step.  
	2. Those new events, sets corresponded concrete nodes probability to 1 or to 0 (i.e. activated it). There also number of concrete nodes activated from N previous steps (which is `context`). At the same time oldest events in context and they concrete nodes are inactivated, to keep context with in N steps size.    
	3. New activation/inactivation of concrete nodes trigger re-evaluation of plan forest (in practice it should be implemented as propagation of the messages in between map nodes, since they are Pekko actors). Which happens in two stages:
		1. Object/situation recognition (vertical/forward propagation):
			- Activation are propagated from concrete nodes in context, through `LINK` edges up to the higher abstract layer in the map (Q2).  
			- This way we find set of most abstract plans segments (i.e. the segments consist of the nodes which posterior probability become higher then prior (Q6)) on the higher abstract layer (Q3, Q4, Q5). 
			- It may add new paths to plan forest or remove exist if they probability dropped to the 0.  
			- For each plans segment calculate `P(p) * U(p)`. 
		2. Plans evaluation iterations (horizontal/backward propagation):
			- Starting from found most abstract plans segments propagate activation further fallowing `THEN` edges.  
			- For each step further, for the exist plan just fallow it exist step nodes. For the new one or ended exist, to add the new step node. (Q7)  
			- At the each step further calculate `P(p) * U(p)` (which will be a more precise version of segment `P(p) * U(p)`)
			- When N most abstract paths with higher `P(p) * U(p)` found (Q8), run the new iteration on 1 abstract layer below (Q9). 
			- The iterations ends when found N most concrete paths (composed only for concrete nodes).
	4. Action selection: 
		1. From the N most concrete paths select the one with higher `P(p) * U(p)`. 
		2. Pick the concrete node(s) that fallow after the last observed (observed after previous step), this will be predicted event. 
		3. If predicted event is next observation then do nothing, if it is action then find corresponded output variables and the value and set them (which in fact action execution). 
* The key idea of object recognition stage is to recognize the observed object or situation, similar as it done by neural network or Bayesian network, since input may be a composition of many variables.
* The key idea of plans evaluation iterations is search optimization. For complex models the set of concrete possible plans will be very huge, so on top of the set of concrete plans we add N layers of set of abstract plans. Each next layer is smaller then previous (then less abstract), because each more abstract plan corresponds to several less abstract. While planning we move from more abstract to less abstract plans, so excluding of one more abstract plan lead to exclude several less abstract plans from the search.     

#### Open questions: 
1. How exactly `P(p)` and `U(p)` should be calculated out of known `P(ω)` and `U(ω)`?
2. How to implement correctly activation propagation over Pekko actors in practice? 
3. How to calculate the path segment probability out of its nodes probability.
4. How to find that set of the nodes are belong to an path segment? Or does it should be all possible path segment for given set of the nodes and `THEN` edges?
5. How to use previously evaluated plans to avoid to re-evaluate all of them?
6. Is the `posterior probability become higher then prior` condition is correct define set of plans segments?  
7. Building the plan forest where to stop? Should it be a N plans with `P(p) * U(p)` higher then an threshold?  
8. How to implement comparation of `P(p) * U(p)` between paths? Probably by using another Pekko actor for aggregate `P(p) * U(p)` from all paths?
9. How to implement selection of the paths on 1 abstract layer below? As option an allowed message can be send back trough the selected path on top abstract layer, which allowed the calculation on bottom paths via `LINK` edges.      

