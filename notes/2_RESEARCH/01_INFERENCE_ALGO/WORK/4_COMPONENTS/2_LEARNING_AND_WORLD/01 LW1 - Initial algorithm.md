Continue of works in:
* Initial idea: 
	* [[01 T1 - Initial Idea]]
	* [[03 T2 - Ideal knowledge base]]
	* [[05 T3 - Improvements notes]]
* Recognition and context:
	* [[01 RC1 - Initial algorithm]]

Related works:
* Planning and action:
	* [[01 PA1 - Initial algorithm]]
#### Notes:

###### 001 Goal: 
* ???  
###### 002 Terms update:
* ???
###### 003 Learn language model (initial idea):
**Thoughts**: 
* ??? Agent somehow should communicate with the people, so idea is to learn language model as part of knowledge base.
* ??? Learning data can be built in form of dialogue, where phrases that user tell to agent is a observations and phrases that agent tell to user is a actions.
* ??? There may other researches that try to represent a language model as MDP, here is summary [[02 Markov decision processes and large language models]]. To explore them.  
* ??? Should sample not have parallel THEN edges, for example in `S_1: o1 => o2; a1 => a2; o1 -> a1; o2 -> a2` edges `o1 -> a1` and `o2 -> a2` are parallel, but places on deferent levels of abstraction? 
	* From one side if we have at least one THEN edge, we can track nodes included in the sample up to concrete nodes, so adding of parallel edges is kind a excessive.  
	* From another side, parallel THEN edges can be a part of less/more abstract trajectory, like for example: `S_2: o1 => o2; a1 => a2 <= a3; o1 -> a2 | k = 0; a1 <- o2 -> a3 | k = -1`.
	* However, look like using of parallel THEN not add more useful info. In `S_2` edges `a1 <- o2 -> a3` can be removed and `a1, a3` still can be found by LINK edges `a1 => a2 <= a3`, since it is AND collider (i.e. `a1` and `a3` happens at the same time).
* ??? Frequent words issue: for example word "the", if represent it as a single node, then it will have a huge number of samples, which will require lot of memory and hard to compute. To avoid this some kind of approximation should be used. Or maybe there is some other approach? There should be researches which try to build language model as a MDP, check how this solved there.    


#### Open questions:
1. ???
