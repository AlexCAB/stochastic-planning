#### The idea
We can imagine ideal knowledge base (map) as a huge probabilistic relation network that have full joint probability distribution (i.e. it have outcome/sample for each possible combination of variables/nodes values and edge types, each sample have it probability and utility). So it basically covers all possible combinations of observations and actions (Q1).   
In this case having an currently observed events by the agent, plus (possibly) some history of previously observed events (context) (Q2), we can find all possible variants of the future/plan events after currently observed events, with the probability and utility. Then select best possible future/plan (Q3) to agent will fallow this.     
So the agent cycle looks some thing like this:
1. Observe current events and add them into a history to previous events.
2. Activate concrete nodes (set it value probability to 1 (all outcomes which include this node saved/active) or to 0 (which mean `unknown` value of variable get 1 probability)) 
3. Infer a possible futures/plans from saved/active outcomes.
4. Select the best future.
5. For next event in best future if this action then execute, if this observation then wait for it.
6. Back to 1.
#### Practical restrictions: 
* Agent always have very limited experience (compared to ideal full joint probability distribution). So it should do the best with what he have.
* Ideal full distribution super huge it impossible to build for practical cases. So it should be a partial and include most valuable knowledge.  
* Computation resources also limit, agent have limited time to response. So optimization should be used, like speed up best future through abstract layers, caching of previously computed options so on.    
#### Open questions: 
1. Does full joint probability distribution really cover all possible combinations of observations and actions? There can be infinite loops that will make number of variables/nodes also infinite (unless they will folded in the cycles). 
2. Does currently observed events and history is really enough to fend all possible futures/plans?
3. How does exactly selecting of best future/plan should look? What is the 'best'? 