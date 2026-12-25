# Analysis of the improvement notes (T3)

- **Analysed:** `WORK/ANALYSIS/05 T3 - Improvements notes.md` (13 notes, open questions Q1 to Q14)
- **Read against:** `01 T1 - Initial Idea.md`; `02 T1 - Analysis of Initial Idea.md` including the notes marked `(!)`; `03 T2 - Ideal knowledge base.md`; `04 T2 - Analysis of Ideal knowledge base.md`; the manuscript (`ARTICLES/01 Directed Probabilistic Graphical Model.pdf`, pages 1 to 10) and its summary; the article comparison (`WORK/SUMMARIES/ARTICLES/00 Index and combined recommendations.md`); the summaries of the old notes (`WORK/SUMMARIES/DOCS/OLD_NOTES/`, files 03, 04 and 05); the Scala project context (`WORK/SUMMARIES/CODE/02 pe-planner-mpi Scala Pekko codebase - project context.md`); the CS188 summaries (`WORK/SUMMARIES/CS188/`)
- **Written:** 2026-11-28
- **How far each kind of claim was checked:**
  - The examples in the appendix (A to L) were computed with scripts using exact fractions. They are small constructed cases, not runs of the agent. No new simulation was made; where a measured effect is quoted, it comes from T2 appendix E. The scripts are not in this folder.
  - Literature (sections 4 and 9): the links were found by web search on 2026-11-27. I read abstracts and the excerpts the search returned, not the full texts. Entries marked "from memory" were not looked up.
  - Statements about the manuscript's formulas were checked against the text of pages 1 to 10.
  - Statements about the Scala code come from the project context document (code read on 2026-11-14). Nothing was re-read or run.
  - Section 6 is a proposal. It has not been implemented.

How to read the references:

- **N1 to N13** are the thirteen notes of the T3 file in the order in which they appear: N1 general purpose algorithm, N2 world and agent probability, N3 recognition ignores THEN edges, N4 the umbrella example, N5 abstract sequences as nodes, N6 independent concrete nodes, N7 time representation, N8 planning in general, N9 what a sample is, N10 goal, N11 rewards, N12 action selection, N13 the overall algorithm. N13.5 is step 5 of N13.
- **Q1 to Q14** are the open questions of the T3 file.
- **T1-3.1** points to a section of `02 T1 - Analysis of Initial Idea.md`, **T2-4.3** to a section of `04 T2 - Analysis of Ideal knowledge base.md`. "The note under T1-4.3" is the `(!)` note in that section.
- **Old notes 05: 2.14** points to section 2.14 of `05 - Stochastic planning - summary.md` in `WORK/SUMMARIES/DOCS/OLD_NOTES/`; 04 is `04 - PRN - summary.md`.
- **Summary 28** is the file with that number in `WORK/SUMMARIES/ARTICLES/`.
- Numbers in square brackets point to section 9. Letters A to L point to the appendix.

Symbols: `o` is the observation of one step (all input values of that step), `a` an action, `r` the reward received at one step. `x` is a place: one step of one stored sample, or a node of the folded graph of T2-8.1. `w(x)` is the weight of the hypothesis "the agent is now at `x`", given everything observed so far. `Q` and `V` are used as in T1-8.2. `k` and `p` are used as in N13: the level of abstraction counted from the top and the depth of the plan.

---

## 1. Summary

T3 takes over the main results of the two earlier analyses. The world's probabilities are separated from the agent's own habits (N2), the reward of an outcome is separated from the value of a future (N11), and the Bellman backup is the rule that turns the first into the second (N12). It then adds what T1 and T2 left open: one cycle in which recognition, context, hierarchy and planning work together (N3, N6, N7, N8, N13), a definition of a goal (N10), and a second example with numbers (N4). The fourteen open questions are the right ones, and most of them have a definite answer.

The problems, most important first:

1. **The maximum, or a product, takes the place of a probability-weighted sum in three new places.** Observations that may follow are treated as separate "do nothing" options, so the agent picks the observation it would like (N12, N13.3). The values of the active nodes are weighted one by one and compared, so the agent acts on one reading of the present and ignores the others (N13.5). Rewards of samples that continue in different directions are added along one plan (N11). Each is the error of T1-3.1 in a new position.
2. **The abstract levels have no defined probabilities, rewards and values.** If they are read from stored samples with abstract nodes on top (N9), they are averages over the ways an abstract step was carried out in the past, which is the habit again, one level up. N13.6 then prunes the concrete level by such averages (T1-5.3). The abstract observation node of N5 has a second problem: it contains observations that arrive after the first actions, so a choice made "after `O`" is made with knowledge of the future. Its value is an upper bound, not a value.
3. **Recognition as specified computes, for each abstract node, the support from its own children only.** This is correct for the topmost node of a tree, if likelihoods are combined. It is wrong when two abstract nodes share a child (the example of N6 itself), when the same evidence arrives by two paths, and for every node below the top. In the relation network the exact computation is simpler than message passing: intersect the sample sets of the observed values, once per step (Q1, Q4). Formula 16 of the manuscript can do this only if the variables are the IO variables at one place of a sample, not the single nodes.
4. **The context is kept by removing paths at the first mismatch, and paths have no weights** (N7). The probability of the whole history path asked for in Q13 is the weight of a hypothesis. It is updated by one multiplication per event, from the world's conditionals only. Recognition and context combine as predict, then update (Q2); multiplying a vertical posterior by a context posterior counts the prior twice.
5. **The two proposed treatments of reward change which behaviour is best.** A discount for partially included samples depends on where zero reward is (Q10). Spreading a final reward evenly over the steps pays for walking in circles (Q11). Neither is needed.
6. **Nothing is stored between events and all levels are planned inside one tick, top level first.** There is no answer before the last level is finished, and the stopping rule of the forward step, to trace until a node with a reward, does not work with a cost per step or with loops (N13, Q14).
7. **The examples do not exercise what T3 adds.** Pacman with observed coordinates needs neither context nor hierarchy, and the umbrella is a single decision (N1).

Numbers from the appendix:

- Umbrella (A). The rule of N4 multiplies by 2 to undo a 50/50 habit. With outcomes stored under a 90/10 habit the same rule gives 61.5 for `leave` and 10.6 for `take`, and chooses `leave`. The count ratio gives 34.1 and 52.9 under every habit.
- Observations as options (D). Waiting for the hoped-for observation is valued at 10. One `wait` action with both observations is worth −8, and the other action, worth 1, is better.
- Weighting by the probability of the active node (E). In two small cases, dividing as in N13.5 chooses the wrong action in both and multiplying in one. The sum over hypotheses per action is right in both.
- Junction worlds of T2 appendix A (K). The best pair of an observation chain and an action chain chooses `up` in both worlds. Fixed action chains choose `right` in both. The backup chooses `up` in W1 and `right` in W2, which is correct.
- Recognition (B, L). After `{root, benches}` the exact probability of `equation` is 0.24 and the upward pass of N6 gives 0.55. A feature counted three times moves 0.67 to 0.89.
- Context (C). In the office context the exact probability of `plant` is 0.29. The product of the two posteriors gives 0.75.
- Reward (F, G). The rule of N11 credits 80 to a plan that can collect at most 70. After spreading a final reward evenly, the best behaviour never reaches the goal.

**Main recommendation.** Keep the cycle of N13 and its parts, and change four definitions.

1. One rule for uncertainty everywhere: a weighted sum over what the world may do or may be, a maximum over what the agent may do. Alternative readings of the present are the world's part, so the value of an action is `Σ w(x)·Q(x, a)` over the hypotheses `x`.
2. Abstract nodes get a declared kind (alternatives, parts, chunk in time) and their values are derived from the level below as bounds. Bounds order the search and close it early; they do not restrict it. An abstract action is a macro-step that reacts to what it sees, not a fixed chain.
3. Recognition and context are one filter over places in the stored samples: advance along THEN, compare with the evidence of the step by sample sets, fall back to shorter contexts and to products when the support is too small.
4. Rewards stay on the events where they were received. Values are stored on the map and kept up to date between events, so a tick starts with an answer and improves it until its deadline.

Section 5 gives the short answers to Q1 to Q14. Section 6 gives the resulting cycle, the changes in the Scala module and an order of work.

## 2. What is sound and should be kept

- **N2.** Marking every node as observation or action, estimating the result of an action from the samples, and keeping the frequency of the agent's own actions out of the values. This is the main correction asked for in T1-3.2 and T2-4.1.
- **N4.** A second example that is small enough to compute by hand and has a published answer. With the count ratio it reproduces the lecture's numbers (appendix A).
- **N7.** Order only in the knowledge base, time only in the planning graph. Advancing the existing paths at each event instead of recognising the whole context again (T1-7, Q5 there). Rule (b), which says that one abstract node stays current over several concrete events.
- **N8.** Planning limited by time and not by depth, an acceptable action quickly when the system needs it, and the abstract plan as a guide where concrete knowledge is missing.
- **N10.** The goal as a node the agent can recognise, given from outside or found by the agent.
- **N11, N12.** Reward for what happened, utility for what a future is worth, and the Bellman equations with a maximum at the agent's steps and a weighted sum at the world's steps.
- **N12.** "Do nothing" as an action. It agrees with T1-5.5 (one output value per tick, `none` included), provided it is one action.
- **N13.6.1.** Ordering the candidates by value and working on the best first, instead of cutting the list to the best few (T1-5.3). The others remain available.
- **N3, N6.** Asking the vertical question (what is this) apart from the horizontal one (what comes next), and seeing that the vertical answer has to be corrected by the context.
- **N9.** Samples with counts as the only source of structure.
- **The open questions.** Q2, Q12, Q13 and Q14 name exactly the points where the design is not yet defined.

## 3. The notes as one algorithm

### 3.1 As the notes describe it

```
Data
  knowledge base    a directed graph. Nodes: concrete and abstract; each is an observation node or an action node (N2).
                    Edges: LINK from concrete to abstract (N3), THEN for the order of events, cycles allowed (N7).
  sample ω          a sequence of events that ends with a reward R(ω); count(ω); P(ω) = count(ω) / number of samples.
                    Abstract nodes are added on top of it. The knowledge base is the union of the sample graphs (N9).
  planning graph    past and active part (the context), future part (the plans).
                    Per event an active forest along LINK; from every active node sequence paths along THEN (N7).
  goal              an abstract observation node with a high reward, given from outside or found by the agent (N10).
  R, U              R: reward of a sample. U (also V, Q): value of a future (N11, N12).

One cycle, started by an event
  1 Recognise       Activate the concrete nodes of the observed values. Send messages up the LINK edges to the roots.
                    THEN edges are not used. Concrete nodes count as independent. Active nodes get a probability (N3, N6).
  2 Update the      For every active node: if it is the expected next node of a path, the path advances; if it is the current
    context         node of a path, nothing changes; otherwise it starts a new path.
                    Paths whose expected node did not come are removed. The oldest part of the context is dropped
                    or approximated (N7).
  3 Plan at the     Forward: from the most abstract active nodes follow THEN edges until nodes with a reward.
    top level       Backward:  Q(o, a) = Σ over o′ of P(o′ | o, a) · ( R(o, a, o′) + γ·V(o′) ),   V(o) = max over a of Q(o, a).
                    An observation that follows directly counts as an action "do nothing" with value V(o′).
                    Repeat until the root values settle or the time is over (N12, N13.2 to N13.4).
  4 Weight          U(next node) = its Q or V, divided by the probability of the active node it starts from (N13.5).
  5 Refine          Order the next nodes by U. On the level below, plan in the same way, but only through nodes that have
                    a LINK edge to the chosen node of the level above, step by step in parallel with it.
                    Repeat down to the concrete level (N13.6, N13.7).
  6 Act             Execute the concrete action with the highest U, or do nothing if the best next event is an observation.
  7 Next event      A new active forest extends the context; the plans are recalculated (N13.8).

Throughout          The probability of what follows an action comes from the samples. The frequency of the agent's own
                    actions is not used in the values, only by a heuristic (N2).
```

### 3.2 The same in standard terms

| Part of the notes                                                        | Standard name                                                                                              | Section   |
| ------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------- | --------- |
| Nodes marked as observation or action; habit kept out of the values (N2) | chance nodes and decision nodes; a model of the world kept apart from the behaviour that produced the data | 4.2       |
| Recognition along LINK with independent concrete nodes (N3, N6)          | a hierarchy of naive Bayes classifiers; the upward half of belief propagation; a sum-product network       | 4.3, 4.6  |
| Correction of recognition by the context (N3)                            | filtering: predict from the past, update with the evidence                                                 | 4.3       |
| The umbrella example (N4)                                                | a decision network with one decision                                                                       | 4.4       |
| Abstract nodes for a chain of observations and a chain of actions (N5)   | temporal abstraction; macro-actions without feedback; a decision made with information from the future     | 4.5       |
| Active forest, sequence paths and their three rules (N7)                 | parsing an event stream step by step with a hierarchical grammar; hierarchical hidden Markov model         | 4.7       |
| Planning from abstract to concrete under a time limit (N8, N13)          | hierarchical planning by refinement; anytime heuristic search                                              | 4.8, 4.13 |
| Samples, counts, union of sample graphs (N9)                             | a memory of episodes                                                                                       | 4.9       |
| Goal as an abstract observation node (N10)                               | goal-directed decision problem; task hierarchy                                                             | 4.10      |
| Reward, utility, discount for partial inclusion (N11)                    | reward and value; the discount has no standard counterpart                                                 | 4.11      |
| Bellman equations; observations as "do nothing" (N12)                    | expectimax, value iteration on a learned model                                                             | 4.12      |
| Weighting by the probability of the active node (N13.5)                  | acting when the present state is uncertain (belief)                                                        | 4.13      |

### 3.3 Where the description is open or contradicts itself

1. **Forest or DAG.** The LINK edges are called a forest, and the examples share children: `root`, `benches` and `leaves` are under both `living_tree` and `graph_tree`, and `root` is under `tree` and `equation`. With shared children the graph has loops when direction is ignored, and one upward pass is not exact (4.6).
2. **Independent or siblings.** Concrete nodes are assumed independent (N6), and they are children of a common abstract node, which makes them dependent (4.6).
3. **Level `k`.** The top level is defined by having no outgoing LINK edges, and the next by having a LINK edge to a node of the level above. In a DAG a node can be reached from the top by paths of different length, so its level is not unique (4.13).
4. **Observations as the agent's options.** Each observation that may follow is a "do nothing" action with its own value (N12, N13.3). The agent does not choose which observation comes (4.12).
5. **Divide or multiply.** N13.5 divides by the probability of the active node. The stated purpose, a lower value for less likely observations, would need a multiplication. Neither is correct (4.13).
6. **In step or not.** N13.6.2 requires the node at depth `p` on one level to have a LINK edge to the node at the same depth `p` on the level above. Rule (b) of N7 says that an abstract node covers several concrete events (4.13).
7. **Abstract quantities.** `P`, `R` and `V` of abstract nodes are used and not defined (4.5, 4.13).
8. **Reward of a sample or of a step.** A reward belongs to a sample (N9, N11); the Bellman equation needs a reward for each transition (N12). The discount of N11 and the spreading of Q11 are two different attempts to close this gap (4.11, 4.12).
9. **Sample probability or conditional.** `P(ω)` is defined (N9); the algorithm needs `P(o′ | o, a)` (N12). How the second follows from the first is Q12 (4.12).
10. **Stopping rule.** The forward step runs until a node with a reward. With a cost per step every node has one; in a loop without rewards the step does not end (4.13).
11. **Habit.** N2 leaves the habit out of planning. If the abstract quantities are count ratios of samples with abstract nodes on top, the habit is in them (4.5, 4.13).
12. **Goal and reward.** N10 and N11 are two ways of saying what the agent wants. N13 uses only the reward (4.10).
13. **Learning.** The cycle has no step in which the event just experienced is added to the knowledge base, and no value survives from one event to the next. T2-6 said the same of the T2 cycle.

## 4. The notes one by one

Each note is given in abstract form first. Then follow similar published work, the weak spots, a proposal, and the answers to the open questions that belong to the note.

### 4.1 N1: a general purpose algorithm

**In abstract form.** The algorithm is meant as one method for deciding in sequence, under chance and with partial observation, from the agent's own stored experience. A robot, a car and a planner of development work differ in their IO variables and in the content of the knowledge base, not in the method. Toy problems test parts of it.

**Similar work.**

- Agents built from a learned model and a search over it: the Monte-Carlo approximation of AIXI (summary 60), which predicts from a context of variable length and searches by sampling; MuZero [41], which uses its learned model only inside a tree search guided by a learned value and a learned prior over actions; the proposal of LeCun [61] for an agent around a hierarchical predictive model of the world.
- Architectures built on sequence memory: hierarchical temporal memory [28] and clone-structured cognitive graphs [27].
- Layered control of real machines: three-layer robot architectures [60], with a reactive controller, a sequencer and a deliberative planner that run at different rates; the decision hierarchy of self-driving cars [60], which separates route, behaviour, motion and control.
- Deciding from a fixed store of experience, which is the agent's position between two learning steps: offline reinforcement learning [47].
- Books that cover the whole range: [1], [3], [6].

**Weak spots.**

- "General purpose" names no class of problems. The class that N2 to N13 address is: discrete events, partial observation, chance, a model that is not given, a reward. This is the general reinforcement learning problem over histories (T2-3). It is known to be intractable in the general case (T2-4.6), so every general method is a set of approximations, and how general it is can only be measured on a set of problems.
- The two families of target systems ask for different things. Control (robots, cars) has continuous quantities, reaction times of milliseconds and safety limits. Deep planning (development, management) has long horizons, rare feedback and goals given in words. Existing systems cover both with layers [60]: fast feedback controllers at the bottom and discrete planning above them. The relation network is discrete; continuous variables are future work in the manuscript, and the Scala module turns the IO type `R` into integers.
- The examples in use do not exercise what T3 adds. Pacman with observed coordinates needs neither a context nor a hierarchy (T1-6). The umbrella is one decision without a sequence.

**Proposal.**

- State the class in one paragraph at the head of the design: events, partial observation, chance, reward, experience as the only source.
- Treat the agent as the discrete, deliberating layer. Its concrete actions are commands to controllers. A controller is the lowest macro-step: it reacts to what it senses and it ends by itself (4.5). The different variants that N1 expects for different systems are then different lowest layers under the same upper part.
- Use a ladder of test problems in which each mechanism is needed for a better score. Without such problems a mechanism cannot be shown to work or to pay for its cost.

| Mechanism | Problem in which it pays | Source |
|---|---|---|
| Chance in the backup | ghost worlds 2 and 3 of T1-6; the junction worlds of T2 appendix A | |
| Context | world 4 of T1-6 (no coordinates); the T-maze, where a signal seen at the start decides the turn at the end | [74] |
| Value of looking or waiting | Tiger; RockSample | [74] |
| Macro-steps and hierarchy | Taxi; four rooms | [49], [48] |
| A goal given from outside | Taxi with a changing destination; MiniGrid tasks | [49], [74] |
| A deadline | any of the above with a fixed number of expansions per tick | |
| All together | partially observable Pacman | summary 60 |

### 4.2 N2: world and agent behaviour kept apart

**In abstract form.** Every node is an observation node or an action node. The probability of what follows an action in a context is estimated from the samples. The probability of the action itself in that context, the habit, is also in the samples. Planning does not use it; a heuristic may.

**Similar work.**

- The separation itself was covered in T2-3: decision theories that give acts no probability, influence diagrams, and the evaluation of plans from recorded data (T2 sources 1 to 4 and 17 to 21; summaries 30 to 36 and 52 to 58).
- Old notes 05: 2.9 make the same separation under the names "probability of observation" and "confidence of action", with the remark that exploration concerns actions only.
- Uses of the recorded behaviour that do not put it into the values:
  - as a prior that decides which actions a search expands first [41]. The prior loses influence as the search collects its own results;
  - as the policy that continues a future beyond the look-ahead (rollout). Choosing by "this action now, then as before" is one step of improvement over the habit [41], [2];
  - as the target that is itself improved by the search, so that the next search starts from a better prior [41];
  - as the region in which the stored data can be trusted [47].

**Weak spots.**

1. **Conditioning on the action removes the habit only if the context contains everything the past choice was based on.** In the umbrella example it does: the choice depended on the forecast, and the forecast is conditioned on. With a shortened context it does not. In T2 appendix A the stored outcomes give `P(no ghost | up, forward)` as 15/16 or 3/4, depending on the habit, where the world has 3/5. The reason is that `forward` was chosen after seeing whether a ghost was there, and the chain `up, forward` does not contain that observation. The same leak appears when a chain of actions becomes one node (4.5) and when the context is cut (Q6 in 4.7).
2. **Some abstract nodes are neither kind.** A chunk such as "go to the door" contains observations and actions. It needs a third mark (4.5).
3. **The use by a heuristic is left open.** Some uses are safe and some are not.

**Proposal.** Let `habit(a | context) = n(context, a) / n(context)`.

| Use of the habit                                               | Safe                     | Reason                                                                                                                                                                       |
| -------------------------------------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| A factor in the value of a plan                                | no                       | T1-3.2                                                                                                                                                                       |
| A filter: only actions seen before are candidates              | no                       | T1-5.5: an action never taken is never tried                                                                                                                                 |
| The order in which actions are expanded; a prior in the search | yes                      | it decides where time is spent, not what a result is worth                                                                                                                   |
| Continuing a future beyond the look-ahead                      | yes, as a lower estimate | the result is the value of "then as before" (reading R3 of T2-4.2). It is safe below a backup, not in place of one: T2 appendix E measured how far it can stay from the best |
| The immediate answer when there is no time                     | yes                      | a reflex, replaced as soon as the backup has a result                                                                                                                        |
| Recognising which of its own macro-steps the agent is in       | yes                      | a question of recognition, not of value (4.7)                                                                                                                                |
| Caution where data are thin                                    | yes                      | a bonus on small `n(context, a)` while the agent may explore (T1-8.7); a penalty when errors are expensive [47]                                                              |

When the actions chosen by the planner are stored as new samples, the habit moves toward the planner's choices. It becomes a cache of earlier planning, without any additional mechanism.

### 4.3 N3: recognition ignores THEN edges (Q1, Q2)

**In abstract form.** Recognition is a function from the set of values observed at one step to probabilities of abstract nodes. It is computed on the LINK edges only. The result is corrected afterwards by the context.

**Similar work.**

- Hierarchies with two kinds of inner node: sum-product networks [15], where a sum node stands for alternatives and a product node for parts, and one upward pass is exact under two conditions (4.6); the And-Or graph of image grammars [16], whose "vertical" edges decompose an object and whose "horizontal" edges are relations between the parts. The latter is the nearest published structure to LINK edges plus relations.
- Context correcting recognition: contextual priming in vision, where the scene gives a prior for the objects before the local evidence is used [19]; hierarchical Bayesian inference as a model of the visual cortex [19].
- Combining a classifier's posterior with a sequence model: hybrid speech recognisers divide the network's posterior by the class prior before the sequence model uses it [20].
- The predict and update cycle of filtering [22], [7].
- Old notes 05: 2.10 (recognition of input: activating input nodes discards the outcomes without those values) and 2.14 (links of composition and of abstraction).

**Weak spots.**

1. The graph is not a forest (3.3, point 1).
2. In the note's example `living_tree` and `graph_tree` have the same three children. The evidence cannot separate them: the ratio of their posteriors is the ratio of their priors. Here recognition decides nothing and the context decides everything, so the rule for combining the two (Q2) carries the whole result.
3. Under the manuscript's definitions the recognition step is not yet expressible (Q1 below).
4. The correction is placed in the planning stage. That is too late: planning needs the corrected probabilities as weights from its first step (4.13).

**Answer to Q1: recognition in the rules of the relation network.**

Formula 16 keeps an outcome if it shares no variable with the evidence, or if it contains all values and all relations of the evidence. Three consequences:

- **The variables have to be the IO variables.** N4 describes "6 concrete nodes/variables one for each value". If every concrete node is its own variable, observing `bad` removes nothing: an outcome with `good` shares no variable with the evidence and is kept. The step of N4 that drops the outcomes of `Forecast = good` is valid only when `Forecast` is the variable and `good` and `bad` are its values. With several nodes observed at once, the rule keeps the outcomes that contain all of them or none of them. In example L, after `{benches, leaves}` this gives `equation` a probability of 0.40, above its prior of 0.33, because a tree sample without leaves is removed and the equation samples are untouched.
- **The variables have to be IO variables at one place of a sample.** A sequence sample contains several values of the same IO variable (the cells of a path; `e1 -> e2 -> e2` in N11). Formula 5 does not allow that in one outcome. The unit that satisfies it is one step of the sample. This is the "place" of T2-4.3, not a time index: it says where in a stored sample a step is, and nothing about a clock. With several concrete nodes for one IO value (the note under T1-4.3), a variable is the set of concrete nodes that are alternatives for the same place. Old notes 05: 2.9 left open how such instance nodes are ordered into variables; it is the same question.
- **Leaving THEN out of the evidence is already allowed.** The evidence of one step is a small outcome: the observed values and no relations. An empty set of relations is contained in every set, so Formula 16 does not ask for any. What has to change is the stored side: the evidence must be compared with one step of a sample, so the sample has to be addressable by step.

The answer to the alternative in Q1, to split the sample or to ignore the THEN edges, is therefore: both. THEN is left out of the evidence, and the stored sample is divided into step components (the values of one step with their LINK ancestors) and transition components (step, action, next step). Two ways to hold this, which are the two stores of T2-8.3:

| | Unfolded: whole samples, indexed by place | Split: step components and transition components |
|---|---|---|
| In manuscript terms | outcomes with (IO variable, place) as variables | a factorized network (manuscript 2.5): every factor has one set of variables, so the first clause of Formula 16 (no shared variable) never applies inside a factor |
| Recognition | Formula 16 on one step of each sample | Formula 16 inside the step factor |
| Assumption | none | a step depends on the rest of the sequence only through the nodes that the THEN edges connect; the joint of the factors is assumed, not observed (manuscript summary, section 4) |
| Limit | answers only where a stored sample matches the whole context | generalises; wrong where the assumption fails |

**Answer to Q2: combining vertical and horizontal inference.**

- **On stored samples the exact combination is one conditioning.** The hypotheses are the places that agree with the context. The evidence of the new step removes or down-weights those that disagree with it. No product of two results is formed.
- **In two stages, the context comes first.** Let `c` be the context, `e` the evidence of the step and `X` the node in question. If `e` depends on `c` only through `X`:

```
P(X | e, c)  ∝  P(X | c) · P(e | X)                    prediction from the context, times the likelihood of the evidence
             ∝  P(X | c) · P(X | e) / P(X)             the same, if the vertical stage delivers a posterior P(X | e)
```

- **The idea in Q2 works in one of its two forms.** Using the vertical posterior as a prior is correct if the horizontal stage then contributes a likelihood `P(c | X)`. Count ratios along THEN give the predictive probability `P(X | c)` instead, and a product of two posteriors counts the base rate `P(X)` twice. It has to be divided out once. Example C: in the context `office` the exact probability of `plant` is 0.294; the vertical result alone is 0.921; the product of the two posteriors is 0.745, on the wrong side of one half; the product divided by the prior is 0.294.
- **Why the context first.** The prediction is available before the observation arrives, it tells recognition which abstract nodes to test, and the vertical stage without any context is the special case in which every place is equally likely apart from its count. That case is needed anyway, as the restart when no hypothesis fits (4.7).
- **Where the product is not valid.** When the evidence and the context are related beyond `X`, for example because `X` is too coarse, the product is wrong, and the joint count over both has to be used as far as the samples allow.
- In the note's example the likelihoods of the two readings are equal, so `P(X | e, c) = P(X | c)`: in the forest the answer is `plant` because the context says so.

**Proposal.** Recognition is the update half of one filter over places (6.2). The vertical stage delivers likelihoods, or posteriors together with the base rate they contain.

### 4.4 N4: the umbrella example

**In abstract form.** A problem with one decision is written as eight stored outcomes `forecast -> action -> weather`, each with a probability and a reward. The decision is made by keeping the outcomes that agree with the observed forecast and comparing the expected reward of the two actions.

**Similar work.** Decision networks and the value of information ([1]; `WORK/SUMMARIES/CS188/03 Decision Networks and Value of Information summary.md`); influence diagrams solved by inference, where a decision variable has no prior (summaries 52 and 53); the chapter on simple decisions in [3].

**Weak spots.**

1. **The factor 2 is the habit, put in and taken out by hand.** `P(ω) = joint / 2` assumes that both actions were taken equally often, and `* 2` in the two lines for `EU` removes that assumption again. Appendix A stores the same world under three habits:

| Habit behind the stored outcomes | Rule of the note: `leave`, `take` | It chooses | Count ratio: `leave`, `take` |
|---|---|---|---|
| 50/50 | 34.1, 52.9 | take | 34.1, 52.9 |
| 90% leave | 61.5, 10.6 | leave | 34.1, 52.9 |
| 90% take after a bad forecast | 6.8, 95.3 | take | 34.1, 52.9 |

2. **The general rule conditions on the action as well.** `EU(a | bad) = Σ over w of n(bad, a, w) · R(a, w) / n(bad, a)`. In the network's terms the evidence is `{bad, leave}`: the outcomes 5 and 6 remain, with 0.07/0.205 and 0.135/0.205, and the expected reward is 34.1. For `{bad, take}` it is 52.9. No factor is needed and no habit can enter. This is the "as if the action had been executed" query of old notes 04: 2.12.
3. **`Forecast` has to be the variable** if dropping the outcomes of `Forecast = good` is to follow from Formula 16 (4.3).
4. **All eight outcomes are assumed to exist.** An agent that always took the umbrella after a bad forecast has no outcome 5 or 6. Then `n(bad, leave) = 0`, and the value of `leave` is unknown, not zero (T1-8.7).
5. **The example tests one step.** It has no sequence, no context and no hierarchy.

**Proposal.** Keep the example as the first unit test, stored under the three habits (section 8). The second half of the same lecture gives the smallest test with two steps: first decide whether to look at the forecast, then decide about the umbrella. Deciding without the forecast is worth 70.0, deciding after it 77.7 (appendix A; the lecture rounds the difference to 7.8).

### 4.5 N5: sequences of observations and of actions as abstract nodes

**In abstract form.** A stretch of experience `C_O_1 → C_A_1 → C_O_2 → C_A_2` is represented one level up by two nodes: `O`, which stands for all its observations in order, and `A`, which stands for all its actions, with `O -THEN-> A`. One `O` can be followed by several `A_i` with different utility. Choosing among them is the abstract decision.

**Similar work.**

- Abstract actions as units with their own inner control: macro-operators [53], options [48], hierarchies of machines [50], MAXQ subtasks [49], macro-actions for decision processes [58]. In all of them the abstract action reacts to what is observed while it runs and has a condition for ending. What is stored about it is where it ends, how long it takes and what reward it collects.
- Abstraction of observed sequences: the hierarchical hidden Markov model [24], the abstract hidden Markov model [25], sequence memory in hierarchical temporal memory [28].
- Deciding with information from the future: information relaxation [42] shows that a decision maker who is given such information obtains an upper bound on the achievable value; hindsight optimisation [42] uses that bound as an estimate (T1-3.1).
- Plans without and with feedback (open and closed loop): [2], [3].

**Weak spots.**

1. **`O -THEN-> A` is not an order of events.** `C_O_2` is observed after `C_A_1` and depends on it. A choice of `A` "after `O`" is a choice of all actions of the stretch by an agent that already knows all its observations. In the junction worlds of T2 appendix A (appendix K here) that agent obtains 6.4 in W1 and 5.2 in W2, where the best achievable values are 5.6 and 4. It gets there by going `up, forward` when there will be no ghost and `right` when there will be one, which the agent at the junction cannot do.
2. **`O` has no probability of its own.** Which observations occur depends on the actions: after `right` nothing is learned about the ghost. N13.5 needs the probability of the active abstract node.
3. **`A` as a fixed chain cannot react.** In W1 the chains `up, forward` and `up, back` are worth 0 and 2, and `right` is worth 4. `up` followed by a choice after looking is worth 5.6. An agent that compares chains takes `right` in W1.
4. **The stored probability of `O` given a chain `A` contains the habit** (4.2, point 1): 15/16 where the world has 3/5.
5. **One node per distinct chain.** Two stretches that differ in one observation are different `O` nodes. The number of abstract nodes grows with the number of distinct sequences, and nothing is shared between similar ones.
6. A slip in the note: the edge `C_A_1 =LINK=> A` is listed twice; the second should start at `C_A_2`.

**Proposal.**

- **An abstract action is a macro-step.** It has a set of situations in which it can start, an inner rule that selects the next concrete step from what is observed, and a condition for ending. All events of the stretch are its children under LINK, the observations included. It is a chunk in time, the first kind of T1-4.8. What the map stores about it is its model:

```
P(σ′, τ | σ, m)     where the macro-step m ends and after how many concrete steps τ, when it starts in σ
R(σ, m)             the reward it collects on the way
```

- **An abstract observation is a class of situations**: what holds at one moment, described more coarsely. It is not a chain.
- **The abstract sequence** is then `Σ -THEN-> M -THEN-> Σ′`: a class of situations, a macro-step, the class of situations at its end. This is the semi-Markov form [48], [33], and the Bellman equations of N12 apply to it with `γ` raised to the power `τ`.
- **What remains of the note.** The case of one `O` followed by several `A_i` with different utility stays: in a class of situations several macro-steps are available, each with its own value. A chunk of observations is valid when no decision lies between them. A chunk of actions without feedback is valid as a declared restriction, for stretches in which nothing can be observed or reacting is not worth its cost.
- **The value with knowledge of the future is kept for what it is**: an optimistic bound that orders the search (4.13).

### 4.6 N6: concrete nodes are independent (Q3, Q4)

**In abstract form.** Every active concrete node sends a message up each of its LINK edges. An abstract node computes its probability from the messages of its own children. A node without active children keeps its probability.

**Similar work.**

- **Naive Bayes** treats the features as independent given the class. The class it ranks first is often right even when the assumption fails, while its probabilities are pushed toward 0 and 1 [9].
- **TAN and FAN** [8], named in Q3, keep the class as a parent of every feature and add edges between features: a tree in TAN, a forest in FAN, so that each feature has at most one other feature as a parent. The cost of inference stays close to naive Bayes.
- **AODE and LBR** [10]. AODE averages over models in which each feature in turn is a parent of all others. LBR chooses at the time of the query a few features to condition on exactly and treats the rest as naive Bayes. LBR is the nearest to the proposal below.
- **Hierarchical naive Bayes** [11] puts a hidden node between the class and a group of features that depend on each other. In this project that node is an intermediate abstract node for a recurring set of features (old notes 05: 2.14).
- **Bayesian neural networks** [18], named in Q3, hold a distribution over the weights of a network. The independence assumed in their usual approximation is between weights, not between inputs. They do not bear on Q3 unless a neural network does the lowest recognition and its confidence has to be trusted.
- **Bayesian flow networks** [17], named in Q3, keep one distribution per data dimension and update each independently by Bayes' rule from noisy samples; a network then reads all of them and returns a distribution in which the dimensions depend on each other. This is the division of N3 and N6: an independent update from below, then a correction that couples the results.
- **Message passing.** In a tree, or a graph without loops when direction is ignored, belief propagation is exact [12]. The messages that travel toward the root are likelihoods of the evidence below. A node's posterior is its prior times those likelihoods, and nodes below the root also need a message from above. With loops the same procedure often gives a good approximation and sometimes does not converge [13]. A child with two possible causes creates "explaining away" [14]. The QMR-DT network for medical diagnosis [14] has the form of the note's example, with independent causes above and shared findings below. Its authors report that exact answers can be computed only for a small part of the cases, and approximate them.
- **Sum-product networks** [15] state when one upward pass is exact (answer to Q4 below).

**Weak spots.**

1. **"Independent" can only mean "independent given the abstract parent".** Without that condition `benches` and `leaves` are strongly dependent, because both come with trees. This dependence is what lets one of them predict the other.
2. **A shared child couples its parents.** There are two readings of the note's example, and the simple pass is wrong in both.
   - `tree` and `equation` may both be present. Then evidence for one explains the shared child. In example B1, `root` alone gives both 0.553. `{root, benches}` gives `tree` 0.989 and `equation` 0.239, close to its prior of 0.2. The pass that uses only a node's own children leaves `equation` at 0.553. The note's first statement, that `{benches, leaves}` does not change `equation`, is correct in this reading.
   - `tree` and `equation` are alternatives for the same object. Then more of one is less of the other. In example L the stored steps give `tree` 1.0 and `equation` 0.0 after `{benches, leaves}`; the own-children pass leaves `equation` at its prior of 0.333.
3. **One upward pass is exact only for a node that has all the evidence below it.** In example B3, `petals` are observed. `plant` at the top gets 0.722, which is exact. `living_tree`, below `plant` and beside the evidence, stays at its prior of 0.215; the exact value is 0.447.
4. **The same evidence can arrive by two paths.** In example B4 the exact posterior of the top node is 0.555. Using one path gives 0.391, multiplying both gives 0.623. The Scala module forwards every path separately (T1-5.7).
5. **Absence cannot be sent.** A pass that starts from the active nodes cannot use "looked for and not there", which is different from "not yet looked at" (T2-4.3). In B1, `root` with `number` absent gives `equation` 0.110.
6. **Dependent features counted as independent move the result toward certainty.** In example B2 the true probability is 0.667; the same feature counted twice, three times and five times gives 0.800, 0.889 and 0.970. The planner multiplies values by these probabilities: an act worth −0.33 appears to be worth +0.20.
7. **The content of a message is not stated.** Posteriors cannot be multiplied, because each already contains the prior.

**Answer to Q3.** As independence given the parent, the assumption is the naive Bayes assumption: a usable approximation whose first choice is usually right and whose probabilities are too extreme. Because the planner uses the probabilities as weights, the second property matters here more than in classification. As independence without that condition it is false, and it is not needed.

**Answer to Q4.** The simple upward pass computes correct probabilities when all of the following hold:

1. a message is the likelihood of the evidence below the sender, and the prior is applied once, at the node that is asked;
2. the children of a node of kind "parts" concern different variables and are independent given the node;
3. the children of a node of kind "alternatives" concern the same variables, and the alternatives are normalised against each other at that node;
4. every piece of evidence reaches a node once;
5. the node that is asked has all the evidence below it; other nodes need a second pass downward.

Points 2 and 3 are known as decomposability and completeness; a sum-product network that has both computes exact probabilities in one upward pass [15]. Points 1 and 5 are Pearl's two passes [12]. An unobserved variable sends 1 for each of its values, which gives the third evidence state of T2-4.3 without extra machinery. The note's graph violates point 3 if `tree` and `equation` are alternatives, because no node is declared as such. If they are not alternatives it violates point 5: the evidence for one parent of a shared child lies beside the other parent, not below it. Wherever a node can be reached from a concrete node by two paths, point 4 is violated as well.

Old notes 05: 2.14 say that the split into AND and OR links is a convention: AND when the concrete nodes occur in one outcome, OR when they occur in different outcomes. That rule is exactly the difference between a product node and a sum node, and it can be applied to the samples to find the kind of each abstract node. The kind has to be known, because it selects the combination rule.

**Proposal: two regimes.**

- **Exact regime.** Every LINK edge already carries the IDs of the samples it occurs in. The support of an abstract node at one step is the total count of the stored steps that lie on the edges from all active children of that step: an intersection, taken once per step at the node (the join of T1-4.7 and the counting pass of T1-8.4). Its posterior is that count divided by the count of all stored steps that match the evidence. Nothing is multiplied, so shared children, two paths and dependent features cause no error (example L, rule (a)).
- **Fallback regime.** When no stored step contains the whole observed set, or too few do, use a product over the observed values with smoothed ratios, and normalise alternatives against each other (example L, rule (d)). Interpolate each ratio with the ratio of the parent class along LINK [21]. Following LBR [10], intersect on as many values as the support allows and use the product for the rest.
- Declare, or derive from the samples, the kind of each abstract node: parts, alternatives, or chunk in time.
- Report to the planner which regime produced a probability and from how many stored steps.

### 4.7 N7: time representation (Q5, Q6)

**In abstract form.** The knowledge base holds only the order of events. Time exists in the planning graph. Each event produces an active forest. Paths along THEN are kept from event to event by three rules: (a) an active node that a path expected next extends that path; (b) an active node that is the current node of a path changes nothing; (c) any other active node starts a new path. A path whose expected node did not come is removed. The oldest part of the context is cut or approximated.

**Similar work.**

- **Chart parsing.** Earley's parser [23] keeps items of the form "this rule, this far along, started there" and advances them with three operations as each input symbol arrives. Rule (a) is its scanning step, rule (c) the start of a new item, and rule (b) describes an item of the level above that stays open while the sequence below it is still running. Stolcke's probabilistic version [23] computes the probability of the input seen so far, with one update per symbol. If the knowledge base is read as a grammar, this is the algorithm asked for in Q13.
- **Hierarchical sequence models.** The hierarchical hidden Markov model [24] and the abstract hidden Markov model [25] track at every level which unit is running and whether it has ended. Plan recognition treats the observed actions of an agent as a sentence to be parsed [26].
- **Sequence memories.** Hierarchical temporal memory [28]. Clone-structured cognitive graphs and the cloned hidden Markov model [27] give every observation value several hidden nodes ("clones"), each standing for that value in a different sequence context; the graph is learned from sequences and then used for planning by message passing. This is the note under T1-4.3, several concrete nodes for one IO value, as a published and tested model.
- **Weights over where the agent is:** the forward recursion of hidden Markov models [22]; Bayes filters in robotics [7].
- **Contexts of bounded size:** matching the longest stored suffix, and trees that split a context only where the split matters for reward [29]; contexts of variable length in prediction and compression [30]; the approximate information state [31], which gives a condition under which a compressed history is good enough and a bound on the loss when the condition holds only approximately.
- **Durations:** semi-Markov decision processes, temporal constraint networks, continuous time Bayesian networks [33]. Old notes 05: 2.11 propose tick nodes or a delay stored on the sequence relation.

**Weak spots.**

1. **Removal at the first mismatch.** One unexpected or wrongly sensed event removes the context, and rule (c) restarts from every place that contains the new node, without the past (T1-5.1). In example J two stored sequences share their middle part. After the events `a b q d`, with `q` in the place of the expected `c`, the rules of the note predict the two continuations with 0.5 each. Weighted hypotheses predict the continuation of the sequence that started with `a` with 0.99.
2. **Paths have no weights.** Rule (a) advances every path that expected the node, and all of them count the same, whatever the amount of history behind them. This is Q13 (4.13).
3. **Rule (b) loses the position inside the abstract node.** After three of five concrete steps the abstract node is "current" exactly as after one. Without the position the agent cannot predict when the node ends, and cannot tell one abstract node that continues from a second occurrence of the same node. T2 appendix D shows the same situation for a repeated concrete step.
4. **A node that is expected later is not contradicted now.** The removal of a path whose next node was not activated must apply only to a node expected at this step, and only when an incompatible value of the same variable was observed (T2-4.3).
5. **Every active node of every event starts a path.** The number of paths grows with the number of events times the number of active nodes, unless equal continuations are shared (T1-5.6).
6. **Alternative and simultaneous readings are in one forest.** Two trees of the active forest can be two candidate readings of the same event, or two things that are both happening. The planner has to treat these differently (4.13), and the forest does not record which is the case.
7. **Order only.** For the knowledge base this is a sound choice (the note under T1-4.1). The systems named in N1 also have durations and deadlines: "no answer for five seconds" is an event in such a system, and order alone cannot express it.

**Answer to Q5.** The scheme is sound in outline. It is the stepwise recognition of a sequence under a hierarchy, for which exact and approximate algorithms exist [23], [24], [25]. Three changes make it one of them: weights in the place of removal, a position inside every abstract node that spans several steps, and a record of which active nodes are alternatives. Durations, if needed, enter as events (a clock value among the observations) or as a delay on THEN edges, as in old notes 05: 2.11.

The update of the weights, for places `x` in stored samples:

```
predict    v(x′)  =  Σ of w(x) over the places x with x -THEN-> x′ whose stored action is the action just taken
update     w′(x′) ∝  (1 − ρ) · v(x′) · match(o, x′)  +  ρ · start(x′)
match      1 − ε if the values stored at x′ agree with o on every variable that both contain; ε if they differ
start      for a place whose values agree with o: the count of its sample, as a share of all such places; otherwise 0
```

`ε` is the probability that an event is not what the sample says; with `ε = 0` and `ρ = 0` this is rule (a) with removal. `ρ` is the share given to starting again; with `ρ = 1` it is rule (c) alone. The stored action is used as a condition, not as a factor: a sample in which another action was taken says nothing about what follows this one. On a folded graph the first line becomes `v(σ′) = Σ w(σ) · P(σ′ | σ, a)`. The weight of an abstract active node is the sum of the weights of the places linked to it.

**Answer to Q6: keeping the context small.**

- **A hypothesis stands for the past that led to it.** Once an old event has been used to weight the hypotheses, it does not have to be kept. What has to be bounded is the number of hypotheses: keep the heaviest ones, as the beam of the old notes did, and merge those that have reached the same place.
- **An old event has to stay only while it separates hypotheses with different futures.** The test is whether a split on it changes a prediction or a value; U-Tree applies this test to rewards [29], and the approximate information state states it in general [31].
- **Replace finished chunks by their abstract node.** When a chunk in time ends, its abstract node stays in the context and its concrete children are dropped. With a few recent items per level the context covers a long past: four levels of five items, each item spanning five of the level below, cover 625 concrete steps with 20 items. This is the "approximated in some way" of the note, and the hierarchy already provides it.
- **Use the longest context that has enough support and fall back to shorter ones** [30], [32] (T1-8.5).
- **Check the habit when the context is shortened** (4.2, point 1). The habit test of section 8 detects the leak.

**Proposal.** Hypotheses with weights replace the three rules (6.2).

### 4.8 N8: planning, the general idea (Q7, Q8)

**In abstract form.** Finding the next action is a search over futures in two directions: in depth, by adding events, and downward, from abstract to concrete. It starts at the most abstract level. An abstract plan limits the concrete plans that are examined and stands in for concrete knowledge that is missing. Seen from the side, the plans form a pyramid: few abstract plans at the top, and under each of them several less abstract ones. The search is limited by the time until the next event, not by depth. When speed matters, an acceptable action is enough.

**Similar work.**

- **Planning in abstraction hierarchies:** ABSTRIPS and hierarchical task networks [53]; hierarchies generated automatically [53]. The gain depends on the downward refinement property [52]: a hierarchy has it when every abstract solution can be turned into a concrete one without returning to the abstract level. Without it, abstraction can make planning exponentially slower and plans exponentially longer [53].
- **An abstract solution as an estimate or as a skeleton.** Hierarchical A* [54] uses the cost of the abstract solution as the heuristic of a search on the level below; the result is optimal. Using the steps of the abstract solution as subgoals is faster and loses that guarantee [54].
- **Bounds for abstract actions:** angelic hierarchical planning [51] gives every abstract action an optimistic and a pessimistic description, so that an abstract plan can be accepted or rejected before it is refined, and includes a variant that acts under a time limit.
- **Refining only the next step:** hierarchical planning in the now [56] plans at the abstract level, commits to the first abstract step and refines only that one.
- **Hierarchies of decision processes:** abstract Markov decision processes [55]; online planning with a MAXQ hierarchy and hierarchical tree search under partial observation [57].
- **Search when the world has chance:** AO* and its extension to graphs with loops, LAO* [37]; real-time dynamic programming and its labelled form [38]; sparse sampling and UCT [39]; POMCP for partial observation [40]; a survey of all of these in [4].
- **Acting under a deadline:** real-time heuristic search [38]; anytime algorithms and the control of computation [45]; repairing a plan after a change instead of rebuilding it [44].
- Old notes 05: 2.8 (top-down planning over classes and instances) and 2.10 (planner and executor as two parallel tasks).

**Weak spots.**

1. **A* returns a path.** With chance the result of planning is a rule that says what to do after each possible observation (T1-5.4). A search over "futures" compares chains again.
2. **Being "limited by known abstract plans" is safe only with the downward refinement property or with bounds.** N13.6 restricts without either (4.13).
3. **A guide without concrete knowledge.** If the concrete level is missing, the abstract knowledge must have another source: other tasks, earlier experience that has been compressed, or instruction. Each needs its own way of learning, and the note does not say which is meant.
4. **A time limit needs values at the point where the search stops.** Otherwise the actions cannot be told apart when the reward is further away than the search reaches (T1-8.3).
5. **A quick action that is good enough needs an answer at every moment.** N13 produces its first concrete action after all levels are finished.
6. **The pyramid assumes that every concrete plan lies under one abstract plan.** The LINK graph is a DAG, so a concrete plan can be a refinement of several abstract plans (T1-5.3). Setting one abstract plan aside does not set its concrete plans aside, and the same concrete plan can be evaluated more than once.

**Answer to Q7: how to find the best action.**

- **Keep the idea of a guided search and change the kind of search.** The graph has two kinds of node: at the agent's steps one branch is chosen (maximum), at the world's steps all branches count (weighted sum). Best-first search on such a graph is AO*, and LAO* when the graph has loops, as the THEN graph does [37]. For an agent that has to act while it computes, the trial-based form fits better: run simulated trials from the present situation, back up along each trial, repeat [38]. When a world's step has too many branches to list, sample them [39], [40].
- **The heuristic is an optimistic estimate of the value from a node.** Possible sources: values stored on the map from earlier backups (T1-8.3); the value of the best abstract continuation, if abstract values are bounds (4.13) [54]; the value with knowledge of the future (4.5) [42]; the largest reward that can still be collected.
- **Both directions in one queue.** Going deeper is the expansion of a step. Going down a level is the refinement of a macro-step into its concrete steps. Angelic search [51] keeps both kinds of work in one ordered list: each entry is a partly refined plan with an optimistic and a pessimistic value.
- **Under a deadline** keep the best first action found so far at every moment. Stop at the deadline, or earlier when no remaining expansion can change the choice: the pessimistic value of the best action is at least the optimistic value of every other [45].
- **The habit orders the expansion** (4.2).

**Answer to Q8: the decision network approach, or a better alternative.**

The method of the lecture is the Bellman backup of N12 for one step: the chance node is summed, the decision is maximised, and the decision has no probability. It is not a second mechanism to choose between. Three things are worth taking from it:

1. **A decision node has no distribution.** This is the correction to N4 (4.4).
2. **Several decisions in sequence.** A decision network with several decisions is solved backward, each decision knowing everything observed before it. This is the Bellman backup over histories. The variant with limited memory, in which a decision sees only a stated part of the past, is the LIMID [34]. It is solved by improving one decision rule at a time through local messages and reaches a local optimum. It is the formal model of deciding from a shortened context (Q6).
3. **The value of information is a difference of two backed-up values**: with and without an observation. For the forecast it is 77.7 − 70.0 = 7.7. Three uses in the agent:
   - the worth of an action that only informs, or of waiting. This needs no formula of its own. When the observation is in the tree, the backup values it;
   - the worth of more computation: expand where the result can change the choice [45];
   - the worth of trying an action that was rarely tried (T2-5.3).

For one decision there is no better alternative. For sequences the alternative is the same computation unrolled in time, under the names dynamic decision network and partially observable Markov decision process [1], [3].

### 4.9 N9: what a sample is (Q9)

**In abstract form.** A sample is a recorded sequence of events up to a reward. It has a count. Its probability is its count divided by the number of samples. A learning algorithm adds abstract nodes on top of it. The knowledge base is the union of the sample graphs.

**Similar work.**

- Acting from stored sequences: nearest sequence memory (summary 83), episodic control (summary 84), case-based decision theory (summary 37).
- Values computed directly from a store of transitions: kernel-based reinforcement learning [46] solves the Bellman equation on the stored transitions themselves, each weighted by its similarity to the situation in question, and converges to a unique solution.
- Learning from a fixed store without new experience: offline reinforcement learning [47].
- Merging stored chains into a graph (summaries 81 and 82); the cloned hidden Markov model [27].
- For Q9 see the table below.

**Weak spots.**

1. **The unit.** Sequences that end with a reward have different lengths. With a reward at every step, such as a cost per move, every sample is one step. With rare rewards the samples are long, each occurs once, and `P(ω) = 1/N` for all of them (T1-4.2). N12 uses only conditional ratios; `P(ω)` is not needed for anything.
2. **The total.** `total_number_of_the_samples` should be the sum of the counts (the bug named in the note under T1-4.2).
3. **The union of sample graphs forgets which edges occurred together and in which order**, unless every edge occurrence carries the sample ID and the place (T1-4.3). The Scala module stores the ID.
4. **No reward, no sample.** If no reward arrives, the sample has no end. Old notes 05: 2.10 leave open when the current stretch is cut into an outcome.
5. **Abstract nodes stored inside the sample.** They reflect the hierarchy at the moment of storing. When the hierarchy changes, the old samples carry abstract nodes that no longer fit.

**Proposal.** As in T2-8.3. Samples are chains of places, kept as recorded. A reward is stored on the event at which it was received. Abstract nodes, the folded graph included, are an index over the stored places and can be rebuilt. A stretch without reward is simply a longer chain.

**Answer to Q9: building the hierarchy.** The three kinds of abstract node (4.6) are found by three different criteria.

| Kind | Create a node when | Published methods |
|---|---|---|
| Parts: values that belong together within a step | a set of values occurs together far more often than independence predicts | hidden nodes in hierarchical naive Bayes [11]; the product and sum splits of LearnSPN [15]; learning of And-Or graphs [16]; formal concept analysis, which gives the lattice of all feature sets that define a class [66] |
| Alternatives: a class | several nodes are followed by the same things: the same distribution of the next event, the same values | merging and splitting of states (summaries 70, 81, 82); bisimulation (summaries 74, 75); incremental conceptual clustering, COBWEB [63] |
| Chunk in time | a sequence recurs, or it ends in a situation from which many different continuations start | grammar induction from one sequence, SEQUITUR [62]; chunking and the discovery of options [65]; building symbols from the start and end conditions of skills [64] |

Rules that hold for all three:

1. **A node has to earn its place.** It is kept if it improves the prediction of the next event, changes some value, or makes the store smaller.
2. **A node is an index entry.** Adding or removing it never changes the stored samples (T2-8.3), so a wrong node can be undone.
3. **A node has to be grounded.** An abstract observation must be recognisable from concrete observations through LINK, and a macro-step must be executable from its start situations [64].
4. **Learning the hierarchy comes last in the order of work** (6.5). The cycle can be developed and tested with a hierarchy made by hand.

### 4.10 N10: the goal

**In abstract form.** A goal is an abstract observation node whose occurrence brings a high reward. It is given from outside, as the last node of an abstract plan, or found by the agent as the end of an abstract plan with high value. Planning is the search for a concrete sequence whose last node has a LINK edge to the goal node, found level by level.

**Similar work.**

- Goal-directed decision problems: stochastic shortest path [73], [4].
- The goal as evidence in a probabilistic model (summaries 47 to 49).
- Tasks decomposed into subtasks: hierarchical task networks [53]; planning in the now [56].
- Values that take the goal as an argument [71]; learning from stored episodes by labelling each with what it actually reached [71].
- The successor representation [70]: stored predictions of which situations will be visited, from which the value under any reward is obtained by one weighted sum.
- Reward machines [72]: a task given from outside as a small automaton over abstract events, with a reward in each of its states.
- The decision hierarchy of self-driving cars [60], which is the three-level example of the note.
- Symbols grounded in the agent's skills [64].

**Weak spots.**

1. **Two notions of what is wanted.** N10 has a goal and N11 a reward, and N13 uses only the reward. A goal without costs and risks cannot be weighed against anything: "home at any price" is not what is meant.
2. **Stored values belong to one reward.** When a new goal arrives from outside, the values computed for the old one are wrong for it.
3. **A goal found by the agent is a node with a high value.** This needs no concept beyond value.
4. **The trading example.** `money_saved` is not an observation. It compares what happened with what would have happened without the sale, which is the difference `Q(sell) − Q(hold)`: computed, never observed. `sell_company_X_actions -> company_price_dropped` is an order of events and not an effect. In the agent's own records the price will often have dropped after a sale, because the agent sold when it expected a drop (4.2, point 1).
5. **Only the last node is tied to the goal.** The steps before it also have to correspond to steps of the abstract plan, and the two plans do not have the same number of steps (4.13).
6. **A goal has to be recognisable.** If `home_location` cannot be reached by LINK edges from concrete observations, the agent cannot know that it has arrived.

**Proposal.**

- **A goal from outside is a reward placed on the goal node for the duration of the task**, added to the costs and risks that are already in the samples. N12 then applies unchanged, and "reach the goal" is a shortest path problem with chance [73].
- **Three ways to avoid recomputing every value for every goal:**
  - a backward sweep from the goal node along the THEN edges, in the order of the size of the change [43]. Its cost follows the region between the agent and the goal;
  - macro-steps whose stored model does not depend on the goal: where it ends and what it costs (4.5). Only the values on the macro level have to be recomputed, and that level is small. This is where a hierarchy pays most when goals change;
  - if the goal changes every episode: successor-type summaries [70] or values with the goal as an argument [71], learned from the stored samples by relabelling.
- **Subgoals** are nodes with a high stored value, or the ends of macro-steps.
- **A task with several goals in order** is a small automaton above the agent [72].

### 4.11 N11: rewards (Q10)

**In abstract form.** A reward `R` is a number attached to a sample. The utility of a plan is computed from the rewards of the samples the plan passes through. A sample that lies completely inside context and plan contributes its full reward. A sample that is only partly inside contributes a discounted reward. The rewards are collected at the events where a sample ends or leaves the plan.

**Similar work.** Reward and value as two quantities, and rewards that add along a trajectory [2], [4]. Similarity weights on stored transitions, applied to the evidence and not to the reward [46]. Changing the reward without changing the best behaviour [67]; moving a late reward to the steps that caused it [69]. Earlier in this project: T1-4.6 and T2-4.5.

**Weak spots.**

1. **A factor on a reward depends on where zero is.** Example F: plan A fully includes a sample with reward −10; plan B partly includes one with −16, discounted to −8. The rule prefers B, although the sample behind B has the lower reward. Add 20 to every reward: A has 10, B has 4, discounted to 2, and the rule prefers A. Nothing about the world has changed (the argument of T1-3.3).
2. **The plan collects from continuations it does not take.** In the note's example the reward of S3, 30, was received at `e11`, after `e3 → e4 → e11`. The plan continues `e4 → e5`. Crediting 15 at `e4` and later 40 at `e6` adds the rewards of two different continuations of `e4`. The rule gives the plan 5 + 20 + 15 + 40 = 80. With every reward on the event where it was received, no future collects more than 10 + 20 + 40 = 70.
3. **S1 is halved because `e10` is not in the plan.** If the reward is for arriving at `e1`, the plan collects all of it. If it depends on having come from `e10`, the plan collects none of it, or collects it with some probability. Half the reward is none of these.
4. **"You will get exactly this reward"** holds only without chance. A sample is one experience; the same events may end differently next time.
5. **The event at which the reward was received is not stored**; the reward belongs to the sample as a whole.
6. A slip in the note: S2 is written `e1 -> e2 -> e2`; the plan uses `e3` as its last node.

**Answer to Q10.** A discount for partial inclusion is not needed and should not be used. What partial inclusion expresses is doubt whether the sample applies to the present case. Doubt belongs in the estimate and in its confidence:

- **In the estimate.** The probability and the mean reward of a transition are estimated with a fallback: samples that match the whole context count fully, and samples that match only its recent part enter through the estimate for the shorter context, with a weight `α` (T1-8.2, 4.12). Similarity weights on transitions are the continuous form of the same thing [46].
- **In the confidence.** A small count gives a bonus while the agent may explore and a penalty when it has to be safe (4.2).

The reward itself stays the number that was received. A weighted reward is correct in one place: as a term `P(o′ | c, a) · r` of the backup. There the weight is the probability of the event at which the reward is received, and every other event that may follow has its own term.

**Proposal.** Store the reward with the transition at which it was received. A reward given once per sample is the reward of its last transition (T2-8.3). Keep the mean and the count for each (context, action, next event).

### 4.12 N12: action selection (Q11, Q12)

**In abstract form.** After an observation the next event can be an action or an observation, and both are options with a value. A run of events of one kind counts as one event. Values follow the Bellman equations: `Q(o, a)` sums over the next observations, `V(o)` takes the maximum over the actions, with `R(o, a, o′)`, `P(o′ | o, a)` and a discount `γ`.

**Similar work.** The equations themselves: [1] to [4] and T1-8.2. Their form for steps of different duration [48], [33]. Backup by local messages on a folded graph of outcomes (summary 80), the nearest published form to this design. The same backup on stored transitions [46]. Fallback between contexts of different length [30], [32]. Shaping and redistribution of reward [67], [68], [69]. Earlier in this project: local joint distributions in old notes 04: 2.17 and 05: 2.10, 2.14; the crossing problem in 05: 2.19.

**Weak spots.**

1. **Each observation that may follow becomes an option.** In example D, `o1` is followed by `o2` in one sample and by `o3` in nine. `V(o2) = +10`, `V(o3) = −10`, and the action `a1` is worth +1. As separate options the best is "do nothing and get `o2`", worth 10. As one action `wait` with two possible observations, `Q(wait) = 0.1·10 + 0.9·(−10) = −8`, and `a1` is better.
2. **`o` as a state.** A single observation determines the future only in simple worlds. In general the equations hold for a hypothesis `x` (a place or a folded node), and the result is weighted over the hypotheses (4.13).
3. **Runs as one event.** A run of observations is one event when no decision lies between them. With `none` among the actions there is a decision at every tick, so a run of observations means that the agent chose to wait several times. That is a macro-step "wait until something of interest, or too long" (4.5). A run of actions is a chain without feedback (4.5, point 3).
4. **`γ` per event.** An abstract step that spans five concrete steps is discounted once on its own level and five times on the level below, so the two levels give different values to the same behaviour. The value also changes with how finely the events are cut. The form for steps of different length discounts by the number of concrete steps, `γ` to the power `τ` [48], [33].
5. **Actions never taken in `o`** have no value in these equations (T1-8.7).
6. A slip in the note: `V(o) = max over a [Q(σ, a)]` should have `o` in both places.

**Answer to Q11: spreading a reward over the steps.** It should not be spread.

- **The backup already does what the spreading is meant to do.** It carries a late reward to every earlier step, as the value `V` of that step, and the choice of action uses `V`.
- **Spreading changes the rewards and with them the problem.** Example G: three steps lead to a goal that pays 9, and one action leads a step back. With the reward at the goal the best behaviour walks forward. With 3 paid at each forward step the best behaviour is to step forward and back for ever: in the cell where the step back is possible, stepping back is worth 14.2 and going on is worth 5.7.
- **If a signal at every step is wanted,** for instance so that a short look-ahead can tell the actions apart before values are available, there is one form that never changes the best behaviour: add `γ·Φ(next) − Φ(current)` to each reward, for any function `Φ` of the situation [67]. A good `Φ` is an estimate of the value. The value of the abstract solution is such an estimate [68]. In example G, with the true values as `Φ`, the forward steps get 0 and the step back gets −1.54.
- **Redistribution by contribution** [69] moves a late reward to the steps at which the predicted final result changed. It has the form of a potential difference, with a learned prediction of the final result as the potential. It is not an even split.

This gives the safe form of the idea in N8: the abstract plan guides the concrete level by supplying `Φ`, not by removing alternatives.

**Answer to Q12: `P(o′ | o, a)` when the outcomes are split.**

- **The object that is needed.**

```
P(o′ | c, a)  =  n(c, a, o′) / n(c, a)        c: the context;  counted over the places of all stored samples at which
                                              c matches, a was taken and something followed
```

  A sample that ends at the context is silent about what follows. It is not evidence for any continuation.
- **This is one factor, normalised locally.** It is the "local joint distribution" of the manuscript's future work, reduced to what planning uses: the distribution of the next event given its immediate past. When the context is observed, no product over several factors is formed. When the context is uncertain, the result is summed over the hypotheses.
- **When the longest context has few or no continuations**, interpolate with the estimate for a shorter context:

```
P(o′ | c, a)  =  ( n(c, a, o′) + α · P(o′ | shorter c, a) ) / ( n(c, a) + α )
```

  `α` is the number of samples the shorter estimate is worth. This is the standard treatment of unseen continuations in sequence prediction [30], [32]. The same formula along LINK, with the estimate of the parent class in the place of the shorter context, is the fallback use of the hierarchy (T1-8.6) [21].
- **The product rule of the old notes** (05: 2.10 and table 22 in 2.14) closes a break by multiplying the pieces on both sides and normalising. For table 22 it gives `P(M3 | M1, M2) = 0.80`. Appendix I shows two properties that speak against it:
  - it depends on samples that have nothing to do with the node. When all listed probabilities are halved, because the store has grown elsewhere, the result becomes 0.87; at one tenth it is 0.96;
  - it reacts to silent samples. When the count of `M1 → M2` without a stored continuation grows by a factor of 10 and 100, the result moves from 0.81 to 0.69 and 0.67. The one direct observation of what follows `M1 → M2` has not changed. (The starting value is 0.81 and not 0.80 because the listed probabilities, which sum to 1.1, were first scaled to sum to 1. That is the first property again.)

  The interpolated estimate gives 0.83 in all these cases. The old notes already say that a joined piece "is an assumption" and must weigh less than an observed one; `α` is that weight, stated as a number.
- **The crossing problem** (old notes 05: 2.19) is solved by the same fallback. The better continuation belongs to another stored path and is filtered out by the context of the last two cells. The shorter context, the current cell alone, contains it, and a value stored on the situation decides between the two continuations. The question left open there, how a combined branch gets its probability and utility, has the answer: the probability from the fallback, the utility from the backup.

### 4.13 N13: the overall algorithm (Q13, Q14)

**In abstract form.** Steps 3 to 7 of the cycle in 3.1: plan on the top level by a forward and a backward pass, weight the root values by the probability of the active node, refine level by level inside the chosen node of the level above, act, and recalculate after the next event.

**Similar work.**

- Acting under uncertainty about the present state: the QMDP rule [35], which weights the action values of each possible state by the probability of that state and sums; planning over hypotheses by sampling [40].
- Several simultaneous sources of value: Q-decomposition [36], where every component reports its value for each action and the action with the highest sum is taken.
- Bounds for abstract actions, and when an abstract plan may be discarded [51], [52], [54].
- What is lost by solving each subtask for itself: recursive and hierarchical optimality [49]; passing the value at the exit of a subtask down from its parent [50].
- Values of classes of states, and their dependence on how the class was visited [59].
- Keeping results after an event: reuse of the search tree [40]; updating stored values in the order of the size of the change [43]; repairing a search after a change [44].
- Levels that run at different rates [60].

**Weak spots.**

1. **Step 5: weighting by the probability of the active node.**
   - As written, the value is divided by the probability, which raises the value of the less likely reading. In example E, case 1, an action that is good only under a reading with probability 0.1 gets the score 80 and wins.
   - With a multiplication, which is what the stated purpose asks for, every value shrinks toward zero. A large loss under a less likely reading then looks harmless. In case 2, action `a` is worth 10 under a reading with probability 0.6 and −20 under the other. Its best pair scores 6 and wins, although `a` is worth −2 overall and `b` is worth 5.
   - Both variants compare pairs of a reading and an action. The agent chooses the action only. In the junction worlds (appendix K) the best pair says `up` in W1 and in W2; `up` is right in W1 and wrong in W2.
   - The correct form for alternative readings is one number per action: `Q(a) = Σ w(x)·Q(x, a)`.
   - Readings that hold at the same time (two things that are both going on) are not weighted against each other. Their values for an action add, on the conditions that their rewards add and that each component's value is computed for the behaviour the whole agent follows [36].
2. **The abstract quantities are averages over past behaviour.** If `P`, `R` and `V` of an abstract node are count ratios and mean rewards of the samples under it, they describe how the abstract step was carried out in the past. For the abstract action `up` in W1, the stored average is 5.04 under one habit and 2.80 under another (T2 appendix A); its value is 5.6 and the alternative `right` is worth 4. In the toy maze of T2 appendix E the stored average was −3.9 for the detour and −14.2 for the corridor, and the agent that chose by these averages took the detour in every repetition.
3. **Step 6 restricts by such a number.** The lower level is searched only inside the abstract node chosen above. If that choice rests on an average, the best concrete plan can lie outside it (T1-5.3). The order "best first" of step 6.1 would allow a return to the second candidate, and the note has no rule for when to return and when to stop.
4. **The levels advance in step.** Step 6.2 ties the node at depth `p` to the node at the same depth one level up. An abstract node that spans several concrete events (N7, rule b) needs "the same abstract node or its successor".
5. **The level of a node is not unique in a DAG** (3.3, point 3). What the algorithm needs is not a level but the relation "this concrete plan is a refinement of that abstract step".
6. **Each abstract step is refined for itself.** A lower level that optimises one abstract step at a time ignores what happens after the step ends. It may end "reach the door" on the side of the door that is worst for the next step. The result is called recursively optimal; it can be worse than the best behaviour that the hierarchy permits [49]. The repair is to pass the value at the end of the step down from the level above [50].
7. **Step 2 runs until a node with a reward** (3.3, point 10).
8. **The order of the work under a deadline.** The levels are processed one after the other and the concrete action comes last. If time runs out on an upper level, there is no action.
9. **Nothing is stored and nothing is learned** (3.3, point 13). Every event starts the planning from the beginning.

**Answer to Q13: the probability of the whole history path.**

Q13 is right: the weight has to come from the whole path and not from the active node alone. For a path of places `x₀ → x₁ → … → xₙ` and the events `o₀, a₀, o₁, …, oₙ`:

```
W(path)  =  start(x₀) · Π over t of  P(xₜ | xₜ₋₁, aₜ₋₁) · match(oₜ, xₜ)
w(x)     =  Σ of W over the paths that end in x,  divided by the same sum over all paths
```

- **It is never computed from the start.** The recursion of 4.7 gives `w` after each event from `w` before it, with one multiplication per hypothesis, and adds the restart share. The paths are not listed.
- **The agent's own action frequencies are not in it.** The agent chose its actions from what it had observed, so their probability is the same factor for every hypothesis and cancels. A stored sample in which another action was taken at that place does not continue the path; its weight returns through the shorter context (4.12).
- **On the unfolded store** `P(xₜ | xₜ₋₁, aₜ₋₁)` is 1 for the next place of the same sample. On the folded graph it is the ratio of counts.
- **The weight of an abstract node** is the sum of the weights of the places linked to it. It is not computed separately.
- **Its use** is the sum per action of point 1, not a division.

One limit remains. The sum `Σ w(x)·Q(x, a)` values every action as if the uncertainty about the present were gone after one step [35]. Actions whose only use is to find out, such as looking or waiting, are undervalued by it. Where that matters, the first steps of the look-ahead have to branch over the hypotheses themselves [40].

**Answer to Q14: recalculating after a new event.**

1. **Separate what depends on the weights from what does not.** The value `Q(x, a)` below a root hypothesis does not depend on the weight of that hypothesis. When only the weights change, the sum at the root is formed again and nothing below it is touched.
2. **Keep the branch that happened.** After the action `a` and the observation `o′`, the subtree under that branch becomes the new tree, and its siblings are dropped [40].
3. **A removed hypothesis** takes its subtree with it. **A new hypothesis** starts from the values stored on the map and needs no tree at first.
4. **A changed count** (the event was added to the knowledge base) changes stored values. Update the value at the changed transition, then its predecessors, in the order of the size of the change, and stop below a tolerance [43] (T1-8.3). This runs between events.
5. **Parts without chance** can use the repair methods of incremental search [44].
6. **Test:** the result of the incremental update must equal the result of a computation from the start (section 8).

**Proposal.** What replaces each step:

| Step of N13 | Replaced by |
|---|---|
| 1. A context exists and recognition is done | hypotheses with weights (4.7), with recognition as their update (4.3, 4.6) |
| 2 to 4. Forward and backward pass on the top level | one best-first expansion with backup over concrete steps and macro-steps together; values from the map where the expansion stops (4.8) |
| 5. Divide by the probability of the active node | one sum per action over the alternative hypotheses; for components that hold at the same time, the sum of their values per action |
| 6 and 7. Restrict the level below to the chosen node | order by the optimistic value; refine a macro-step only while its bounds do not decide; finish when the pessimistic value of the best action is at least the optimistic value of every other |
| 7. Act | the best first action found so far is available at every moment |
| 8. Recalculate | keep the branch that happened, form the root sum again, update stored values where counts changed |

The two bounds of an abstract action: the pessimistic one is the value of a known way to carry it out, for instance the stored average under the habit; the optimistic one is a value that no way of carrying it out can exceed. With chance inside the abstract action the best fixed chain is not an optimistic bound (in W1 it is 2, and the action is worth 5.6); the value with knowledge of the future is one (6.4). When the model of a macro-step has been computed by the backup on the level below and stored (4.5), both bounds are equal to its value and no refinement is needed at the time of the decision.

## 5. Answers to the open questions

| Q                                                                                     | Short answer                                                                                                                                                                                                                                                                                                                                                         | Where        |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------ |
| 1. Recognition in the rules of the relation network: split the sample, or ignore THEN | Both. Leave THEN out of the evidence, which Formula 16 already allows, and make the stored sample addressable by step. The variables are the IO variables at one place of a sample, not the single nodes.                                                                                                                                                            | 4.3          |
| 2. Combining vertical and horizontal inference                                        | On stored samples: one conditioning on context and evidence together. In two stages: the prediction from the context times the likelihood of the evidence. If the vertical stage delivers a posterior, divide by its base rate once.                                                                                                                                 | 4.3, C       |
| 3. Is "concrete nodes are independent" correct                                        | Only as independence given the abstract parent, which is naive Bayes: the first choice is usually right, the probabilities are too extreme, and the planner uses the probabilities. FAN and its relatives add dependencies between features. Bayesian neural networks do not bear on the question. Bayesian flow networks have the two-stage structure of the notes. | 4.6          |
| 4. Does simple message propagation give correct probabilities                         | Only under five conditions; the graph of the note breaks three of them. Intersecting the sample sets once per step is exact and simpler, with a product as fallback.                                                                                                                                                                                                 | 4.6, B, L    |
| 5. The time representation                                                            | Sound in outline: it is the stepwise parsing of an event stream. Three changes: weights in the place of removal, a position inside abstract nodes, a record of which active nodes are alternatives.                                                                                                                                                                  | 4.7, J       |
| 6. Keeping the context small                                                          | Bound the number of hypotheses, not the length of the history. Keep an old event only while it separates hypotheses with different futures. Replace finished chunks by their abstract node. Fall back to shorter contexts.                                                                                                                                           | 4.7          |
| 7. How to find the best action                                                        | Best-first search on a graph with decision steps and world steps (AO*, LAO*, or trials with backup), guided by an optimistic estimate. Refinement of macro-steps in the same queue. The best first action so far is available at any time.                                                                                                                           | 4.8          |
| 8. The decision network approach, or a better one                                     | Use it: it is the Bellman backup for one step, with no distribution for the decision. The value of information is a difference of two backed-up values (7.7 for the forecast).                                                                                                                                                                                       | 4.8, 4.4     |
| 9. Building the abstraction hierarchy                                                 | Three criteria for three kinds of node: occurring together (parts), same continuation (alternatives), recurrence or a bottleneck (chunks). Nodes are index entries and have to be grounded. Do it last.                                                                                                                                                              | 4.9          |
| 10. Discount for partially included samples                                           | None. A partial match belongs in the estimate (fallback with a weight) and in its confidence, not in the reward.                                                                                                                                                                                                                                                     | 4.11, F      |
| 11. Spreading a reward over the steps                                                 | Do not spread. The backup carries a late reward to earlier steps as value. If a signal per step is wanted, add a potential difference, with the abstract values as potential.                                                                                                                                                                                        | 4.12, G      |
| 12. The probability of `o′` given `o` and `a` when outcomes are split                 | The ratio of counts over the places where the context matches and the action was taken, interpolated with the estimate for a shorter context. Not a product of pieces.                                                                                                                                                                                               | 4.12, I      |
| 13. Probability of the whole history path                                             | Yes, the whole path. It is the weight of a hypothesis, updated by one multiplication per event and free of the agent's own action frequencies. It is used in a sum per action.                                                                                                                                                                                       | 4.13, 4.7, E |
| 14. Recalculating the planning graph                                                  | Form the root sum again when only weights change. Keep the branch that happened. Update stored values where counts changed, largest change first.                                                                                                                                                                                                                    | 4.13         |

## 6. The algorithm with the changes applied

### 6.1 Definitions

```
store          samples as chains of places. A place holds the values of one step, the action taken there
               and the reward received on arriving. Kept as recorded (T2-8.3).

index          derived from the store, and rebuildable:
                 folded graph   situations σ with counts n(σ, a) and n(σ, a, σ′), mean rewards, stored Q(σ, a) and V(σ)
                 abstract nodes of three kinds
                   alternatives   a class of nodes with the same continuation
                   parts          values that occur together within one step
                   chunk          a macro-step m with a stored model P(σ′, τ | σ, m), R(σ, m), and two bounds

hypotheses     places x (or situations σ) with weights w(x). They are the context of N7.
               Q(x, a) of a place is the stored Q of the situation the place belongs to.

objective      the expected sum of rewards, discounted by γ per concrete step.
               A goal is a reward on a node for as long as the task lasts.
```

### 6.2 The cycle

```
On an event: observation o and reward r, after the action a just taken
  1 Record     append the event to the current chain in the store
  2 Locate     predict   move every hypothesis along THEN under a
               update    weight it by its match with o: sample sets intersected once per step,
                         a smoothed product when the support is small
               restart   give a small share to every place that matches o; normalise; keep the heaviest hypotheses
               abstract nodes get the sum of the weights of the places linked to them
  3 Learn      add the step to the counts and to the mean rewards; mark the stored values that depend on it

Between events, as a background task
  4 Maintain   update the marked Q and V, then their predecessors, largest change first;
               update the models of the macro-steps that contain them

Within the tick, until its deadline
  5 Answer     at once, for every action a (concrete actions, none, macro-steps that can start here):
                   Q(a) = Σ over x of w(x) · Q(x, a)         from stored values; an optimistic value where n = 0
  6 Improve    expand best-first from the hypotheses:
                   at a decision step every action; at a world step the next events with P(o′ | context, a),
                   a ratio of counts with fallback; values from the map where the expansion stops
                   order by optimistic value, the habit breaking ties
                   refine a macro-step only while its bounds do not decide
                   back up after each expansion and form the root sum again
  7 Act        at the deadline, or when no expansion can change the choice:
                   output the action with the highest Q(a) plus the exploration bonus;
                   for a macro-step, its first concrete action
```

This is the cycle of T2-8.2 (record, locate, learn, evaluate, act) with what T3 adds: weights for the context, node kinds for recognition, macro-steps with bounds for the hierarchy, a goal as a reward, the habit as an ordering, and a deadline.

The order is: a concrete answer first, improvement through the hierarchy after it. Step 5 needs no search. It gives an action at any deadline, and its quality is that of the stored values. Step 6 uses the hierarchy to look further than the stored values see. The hierarchy then speeds the agent up and cannot leave it without an answer.

### 6.3 What happens to each note

| Note | Kept | Changed |
|---|---|---|
| N1 | the aim; toy problems for checking | a stated class of problems; a ladder of problems in which each mechanism pays; the agent as the deliberating layer above controllers |
| N2 | the marks; the habit kept out of the values | the safe uses of the habit are listed; shortened contexts are checked for leaks |
| N3 | the vertical question asked apart; correction by the context | one filter: the context predicts, the evidence updates; variables are IO variables at a place |
| N4 | the example | the ratio of counts conditioned on the action; stored under three habits |
| N5 | several abstract actions with different utility after one abstract situation | a macro-step with feedback and a stored model; an abstract observation is a class of situations; the value with knowledge of the future serves as a bound |
| N6 | a cheap local computation along LINK | sample sets for the exact case, a smoothed product as fallback, node kinds |
| N7 | order only; the planning graph; stepwise update; rule (b) | weights; a position inside chunks; alternatives recorded |
| N8 | guidance from above; a time limit; a quick acceptable action | bounds in the place of restriction; a search with two kinds of node; an answer at every moment |
| N9 | samples and counts as the only source | chains of places; rewards on events; abstract nodes as an index |
| N10 | the goal as a recognisable node | a reward on that node while the task lasts; a backward sweep; macro-step models that do not depend on the goal |
| N11 | reward and utility as two quantities | no discount for partial inclusion |
| N12 | the Bellman equations; doing nothing as an action | one `wait` action; discount per concrete step; an interpolated estimate of the probabilities; no spreading of rewards |
| N13 | the cycle; best-first order | a sum over hypotheses; bounds; alignment by "same abstract node or its successor"; stored values; an answer at every moment |

### 6.4 On the Scala module

The left column and the column "now" are taken from the project context document. They have to be checked against the code before work starts.

| Element | Now | With the changes |
|---|---|---|
| Phase 2, activation (`ActivationCon`, `ActivationAbs`, completion by returned weights) | each incoming path is forwarded separately; the set of active samples is passed on unchanged | one join per step: an abstract node waits for the messages of its active children (the counting pass of T1-8.4), intersects their sample sets and sends one message up, with the count and the regime used |
| `HnIndex` in `SampleData` | a running index per node and sample | has to identify the place of the node within the sample. A node that occurs twice in one sample needs two entries (T1-4.3) |
| Phase 3, context update (`ContextMove`, `ContextExtend`, `ContextShrink`) | the messages exist; the node handlers return the state unchanged and the planner handlers are not written | Move: advance the hypotheses along THEN under the executed action. Extend: the restart share for places that match the new event. Shrink: drop hypotheses below a weight, merge those at the same place, cap their number |
| Phase 4, cleanup (`PathCleanup`, `PathCut`, `TreeCut`) | stubs; meant to remove paths that were not activated | remove by weight, not at the first mismatch; drop the subtrees of the branch that did not happen |
| `Step` states and `StepKey(mnId, pathId, depth)`, `PlanStruct(up, bottom, prev, next)` | `Occurred`, `Active`, `Next`, `Planned` | they fit. An abstract step needs its position inside the chunk, and `up`/`bottom` have to allow one abstract step above several consecutive concrete steps, so `depth` cannot be shared between levels |
| Phase 5, `doInference`, message `Inference(prev, next)` | stub | the backward step: a changed value travels from a step to its predecessors (T1-8.4) |
| Phase 6, `doPlanExtend`, message `PlanExtend(prev, next)` | stub | the forward step: a decision step asks every action, `none` and the macro-steps included; a world step asks its successors with their conditional probabilities; ordered by optimistic value |
| `PuCalculation`, `PU(p, u)` | placeholders | `p`: the weight of the hypothesis at a root, and below it the probability of reaching the step, counting world steps only. `u`: the backed-up value. They are never combined into a score of one plan; the planner forms `Σ p·u` per action over the roots |
| Phase 7, action selection | not present | the planner sums per action over the roots and replies at its own deadline with the best so far; before any search result it uses the stored `Q`, and without those the most frequent action |
| The note in `Struct.scala` (forward where probability × utility exceeds a threshold) | a TODO | a threshold on the probability of reaching the step (T1-7, Q7 there), not on the product |
| Samples | a set of edges, a count, a utility | the reward on the transition at which it was received; the place with every edge occurrence; a count that is incremented for a repeated transition (T1-8.4) |
| Tick as an `ask` with a 5-second timeout | | the planner's own earlier deadline; value updates continue between ticks |

### 6.5 Order of work

This continues T1-8.8 and T2-8.4. Each step has a test in section 8.

1. **The umbrella under three habits.** Conditional counts with the action as a condition. No sequence and no hierarchy.
2. **One `wait` action.** What may be observed next is a world step under `wait` or `none`.
3. **Hypotheses with weights**, and the sum over hypotheses per action. This is step 3 of T2-8.4 (the agent dropped into a random cell), extended by one wrong observation.
4. **Recognition by sample sets**, with the fallback product. Node kinds set by hand.
5. **Stored values updated between ticks; a tick that answers at any deadline.**
6. **Macro-steps made by hand** in a problem where they pay (four rooms or Taxi): stored models, the two bounds, refinement in the search. Compare with the flat backup for the value reached and for the time used.
7. **A goal as a temporary reward**, with the backward sweep.
8. **Learning the hierarchy** (Q9), with the hand-made one as the reference.

## 7. Consistency with T1, T2 and the earlier notes

| Topic | Earlier documents | T3 | Comment |
|---|---|---|---|
| Decision rule | T1: `P(p)·U(p)`. Analyses: backed-up value. Notes under T1-3: the problems are real. | Bellman equations (N12). | Adopted. The maximum and the product return in N11, N12 and N13.5 (4.11 to 4.13). |
| Habit in the probabilities | Note under T1-3.2: perhaps a heuristic that penalises habit. T2-4.1: removed exactly by conditioning on the action. | Ignored in planning, used by a heuristic (N2). | Consistent. The habit comes back through abstract averages and shortened contexts (4.2, 4.13). |
| Hindsight optimisation | Note under T1-3.1: "Interesting idea, worth to try". | The abstract observation node of N5 leads to it without naming it. | Use it as the optimistic bound of a macro-step (4.5, 4.13). |
| A sum over stored futures is an average | Note under T1-3.5: "Need to think about it". Measured in T2 appendix E. | The values of abstract nodes, if taken from the samples. | The same average, one level up (4.13). |
| Time | Note under T1-4.1: no time parameter, only order. | The same (N7). | Consistent. A place in a sample is not a time index (4.3). Durations: old notes 05: 2.11. |
| Unit of a sample | Note under T1-4.2: the sequence up to a reward. T2-8.3: keep the chains and index them. | The sequence up to a reward (N9). | Consistent with T2-8.3. With a cost per step the unit becomes one transition. |
| Repeated values | Note under T1-4.3: several concrete nodes for one IO value; the place in a repeated chain is unknown. | Not taken up; rule (b) of N7 is the same situation one level up. | Published form: cloned hidden Markov model [27]. The unknown place is a weight over places (T2 appendix D, 4.7). |
| Values of one tick | Note under T1-4.4: one set of values per tick; a set that does not match is something else. | N12: `o` can be a group of nodes. N6 treats the values one by one. | Join the values once per step (4.6). The second half of the note under T1-4.4 is the intersection of sample sets. |
| Abstract layers | T1: for recognition and pruning. T2: a means of saving effort. | Planning from the top with restriction (N13.6). | A return to T1-5.3. Use bounds (4.13). |
| Kinds of abstract node | T1-4.8: composition in time, generalisation, evaluation. | `tree` (parts), `plant` (class), `O` and `A` (chunks), all handled alike. Evaluation nodes no longer appear. | Three kinds with three combination rules (4.6). Old notes 05: 2.14 give the rule that tells parts from alternatives. |
| Evidence states | T2-4.3: observed, known to be absent, not yet known. | Active or not; unmatched paths are removed. | Still two states (4.6, 4.7). |
| Stored values | T1-8.3: the recommended base. T2-8.1: part of every level. | None. | Needed for the stopping rule and for the deadline (4.8, 4.13). |
| Learning step | Missing in T1 and T2. | Missing. | Steps 1 and 3 of 6.2. |
| Exploration | T1-8.7. Old notes 05: 2.10: follow the change of expected utility over time. | Not mentioned. | A bonus on small counts (4.2). |
| Local joint distribution | Old notes 04: 2.17, 05: 2.10 and 2.14: product of pieces. Manuscript: future work. | Open (Q12). | The conditional ratio of counts with fallback (4.12). |
| Crossing of two stored paths | Old notes 05: 2.19: the planner cannot leave its path. | Not mentioned. | Solved by the shorter context and a value stored on the situation (4.12). |
| Planner and executor | Old notes 05: 2.10: two parallel tasks; attention switches to the plan with the highest expected utility. | One sequential procedure per event. | The parallel form fits the deadline: values are maintained in the background and the tick reads them (6.2). Switching between plans is the sum per action over the roots. |
| Conditioning | Manuscript Formula 16 keeps outcomes that share no variable with the evidence. T2 keeps only outcomes that include the observed node, a deliberate change (T2-9). | Outcomes of the other forecast are dropped (N4). | Valid with IO variables at one place as the variables (4.3). |

## 8. How to check

The tests marked with a letter have an exact expected result in the appendix.

- **Habit test (A).** Store the umbrella outcomes under the three habits. After a bad forecast the values must be 34.1 for `leave` and 52.9 for `take` in all three.
- **Wait test (D).** One observation followed by `o2` once and `o3` nine times: `Q(wait)` must be −8, and `a1` must be chosen.
- **Hypothesis test (E).** In both cases the chosen action must be `b`.
- **Junction test (K).** `up` in W1 and `right` in W2, from outcomes stored under the careful and under the careless habit of T2 appendix A.
- **Recognition tests (B, L).** After `{root, benches}` the probability of `equation` must fall back toward its prior. A feature reported twice must not change the result. A node beside the evidence must move (0.447 for `living_tree` in B3).
- **Context test (C).** In the context `office` the probability of `plant` must be below one half.
- **Noise test (J).** After `a b q d` the prediction must still favour the sequence that began with `a`.
- **Fallback test (I).** The estimate of what follows a context must not change when samples that end at the context are added, or when samples elsewhere in the store are added.
- **Reward tests (F, G).** No plan may be valued above what any single future can collect. Adding the same constant to every way a round can end must not change the behaviour (T1-9). In the chain of example G the agent must reach the goal.
- **Bound test.** In small problems the action chosen with macro-steps and bounds must be the action chosen by the flat backup. Count the expansions that were saved.
- **Deadline test.** Cut the tick after 1, 10, 100 and 1,000 expansions. There must be an action each time, and the reward per round must not fall as the number grows.
- **Incremental test.** After every event, the values from the incremental update must equal the values of a computation from the start.
- **The ladder of 4.1,** with the baselines and measures of T1-9.

## 9. Sources

Links were found by web search on 2026-11-27. For these I read the abstract or the excerpt the search returned. Entries and details marked "from memory" were not looked up. Entries that have neither a link nor that mark were confirmed by the search, but no link was kept. Check before citing. Sources of the T2 analysis are referred to by their summary number in `WORK/SUMMARIES/ARTICLES/` and are not repeated here.

Books among the sources: [1] to [7], [18] (Neal), [20] (Bourlard & Morgan) and [66]; [29] includes a thesis.

**Textbooks and surveys**

1. Russell & Norvig, *Artificial Intelligence: A Modern Approach*; the chapters on decision networks and the value of information, on sequential decisions under partial observation, and on hierarchical planning (from memory).
2. Sutton & Barto (2018), *Reinforcement Learning: An Introduction*, 2nd ed.: <https://mitpressbookstore.mit.edu/book/9780262039246>. Chapter 8 on planning with a learned model (prioritized sweeping, rollout, tree search) and section 17.2 on options; chapter numbers from memory.
3. Kochenderfer, Wheeler & Wray (2022), *Algorithms for Decision Making*, MIT Press; free online: <https://algorithmsbook.com>. Chapters on simple decisions, online planning, beliefs and online belief state planning.
4. Mausam & Kolobov (2012), *Planning with Markov Decision Processes: An AI Perspective*, Morgan & Claypool: <https://link.springer.com/10.1007/978-3-031-01559-5>
5. Pearl (1988), *Probabilistic Reasoning in Intelligent Systems*; Koller & Friedman (2009), *Probabilistic Graphical Models* (both from memory).
6. Ghallab, Nau & Traverso (2004), *Automated Planning: Theory and Practice*; the same authors (2016), *Automated Planning and Acting* (both from memory).
7. Thrun, Burgard & Fox (2005), *Probabilistic Robotics* (from memory).

**Recognition: independence, message passing, context (N3, N6)**

8. Friedman, Geiger & Goldszmidt (1997), "Bayesian network classifiers", *Machine Learning* 29 (TAN). Keogh & Pazzani (1999), on adding arcs between the features of naive Bayes, as described in Hamine & Helman: <https://arxiv.org/abs/cs/0509055>. Ziebart, Dey & Bagnell (2007), "Learning selectively conditioned forest structures with applications to DBNs and classification", UAI: <https://arxiv.org/abs/1206.5281>. Lucas (2004), "Restricted Bayesian network structure learning", which introduced the name FAN (from memory).
9. Domingos & Pazzani (1997), "On the optimality of the simple Bayesian classifier under zero-one loss", *Machine Learning* 29: <https://doi.org/10.1023/A:1007413511361>. Zadrozny & Elkan (2001), "Obtaining calibrated probability estimates from decision trees and naive Bayesian classifiers", ICML: <https://cseweb.ucsd.edu/~elkan/calibrated.pdf>
10. Zheng & Webb (2000), "Lazy learning of Bayesian rules", *Machine Learning* 41: <https://mlanthology.org/mlj/2000/zheng2000mlj-lazy/>. Webb, Boughton & Wang (2005), "Not so naive Bayes: aggregating one-dependence estimators", *Machine Learning* 58: <https://doi.org/10.1007/s10994-005-4258-6>
11. Zhang, Nielsen & Jensen (2004), "Latent variable discovery in classification models", *Artificial Intelligence in Medicine* 30, doi:10.1016/j.artmed.2003.11.004. Langseth & Nielsen (2006), "Classification using hierarchical naïve Bayes models", *Machine Learning* 63: <https://link.springer.com/doi/10.1007/s10994-006-6136-2>
12. Belief propagation in trees and polytrees: Pearl (1988) in [5]; Kim & Pearl (1983), "A computational model for combined causal and diagnostic reasoning in inference systems", IJCAI (from memory). The sum-product algorithm on factor graphs is summary 26.
13. Murphy, Weiss & Jordan (1999), "Loopy belief propagation for approximate inference: an empirical study", UAI: <https://arxiv.org/abs/1301.6725>
14. Wellman & Henrion (1993), "Explaining 'explaining away'", *IEEE Transactions on Pattern Analysis and Machine Intelligence* 15 (from memory). Jaakkola & Jordan (1999), "Variational probabilistic inference and the QMR-DT network", *Journal of Artificial Intelligence Research* 10: <https://jair.org/index.php/jair/article/view/10229>
15. Poon & Domingos (2011), "Sum-product networks: a new deep architecture", UAI: <https://arxiv.org/abs/1202.3732>. Gens & Domingos (2013), "Learning the structure of sum-product networks", ICML: <https://proceedings.mlr.press/v28/gens13.html>. Darwiche (2003), "A differential approach to inference in Bayesian networks", *Journal of the ACM* 50 (from memory).
16. Zhu & Mumford (2006), "A stochastic grammar of images", *Foundations and Trends in Computer Graphics and Vision* 2(4): <https://doi.org/10.1561/0600000018>
17. Graves, Srivastava, Atkinson & Gomez (2023), "Bayesian flow networks": <https://arxiv.org/abs/2308.07037>
18. MacKay (1992), "A practical Bayesian framework for backpropagation networks", *Neural Computation* 4; Neal (1996), *Bayesian Learning for Neural Networks*, Springer; Blundell, Cornebise, Kavukcuoglu & Wierstra (2015), "Weight uncertainty in neural networks", ICML (all from memory).
19. Torralba (2003), "Contextual priming for object detection", *International Journal of Computer Vision* 53(2): <https://doi.org/10.1023/A:1023052124951>. Lee & Mumford (2003), "Hierarchical Bayesian inference in the visual cortex", *Journal of the Optical Society of America A* 20 (from memory).
20. Bourlard & Morgan (1994), *Connectionist Speech Recognition: A Hybrid Approach*, Kluwer. Renals, Morgan, Bourlard, Cohen & Franco (1994), "Connectionist probability estimators in HMM speech recognition", *IEEE Transactions on Speech and Audio Processing* 2(1).
21. McCallum, Rosenfeld, Mitchell & Ng (1998), "Improving text classification by shrinkage in a hierarchy of classes", ICML.

**Sequences, context and time (N7)**

22. Rabiner (1989), "A tutorial on hidden Markov models and selected applications in speech recognition", *Proceedings of the IEEE* 77 (from memory).
23. Earley (1970), "An efficient context-free parsing algorithm", *Communications of the ACM* 13 (from memory). Stolcke (1995), "An efficient probabilistic context-free parsing algorithm that computes prefix probabilities", *Computational Linguistics* 21(2): <https://aclanthology.org/J95-2002/>
24. Fine, Singer & Tishby (1998), "The hierarchical hidden Markov model: analysis and applications", *Machine Learning* 32. Murphy & Paskin (2001), "Linear-time inference in hierarchical HMMs", NeurIPS.
25. Bui, Venkatesh & West (2002), "Policy recognition in the abstract hidden Markov model", *Journal of Artificial Intelligence Research* 17: <https://arxiv.org/abs/1106.0672>. Bui (2003), "A general model for online probabilistic plan recognition", IJCAI: <https://ijcai.org/proceedings/2003/186>
26. Pynadath & Wellman (2000), "Probabilistic state-dependent grammars for plan recognition", UAI: <https://arxiv.org/abs/1301.3888>. Geib & Goldman (2009), "A probabilistic plan recognition algorithm based on plan tree grammars", *Artificial Intelligence* 173(11).
27. George et al. (2021), "Clone-structured graph representations enable flexible learning and vicarious evaluation of cognitive maps", *Nature Communications* 12:2392: <https://doi.org/10.1038/s41467-021-22559-5>. Dedieu et al. (2019), "Learning higher-order sequential structure with cloned HMMs": <https://arxiv.org/abs/1905.00507>
28. George & Hawkins (2009), "Towards a mathematical theory of cortical micro-circuits", *PLoS Computational Biology* 5(10): <https://doi.org/10.1371/journal.pcbi.1000532>. Hawkins, George & Niemasik (2009), "Sequence memory for prediction, inference and behaviour", *Philosophical Transactions of the Royal Society B* 364 (PubMed Central PMC2666719).
29. McCallum (1995), "Instance-based state identification for reinforcement learning", NeurIPS 7 (summary 83). McCallum (1996), *Reinforcement Learning with Selective Perception and Hidden State*, PhD thesis, University of Rochester (U-Tree).
30. Ron, Singer & Tishby (1996), "The power of amnesia: learning probabilistic automata with variable memory length", *Machine Learning* 25; Willems, Shtarkov & Tjalkens (1995), "The context-tree weighting method: basic properties", *IEEE Transactions on Information Theory* 41; Cleary & Witten (1984), "Data compression using adaptive coding and partial string matching", *IEEE Transactions on Communications* 32 (all from memory).
31. Subramanian, Sinha, Seraj & Mahajan (2022), "Approximate information state for approximate planning and reinforcement learning in partially observed systems", *Journal of Machine Learning Research* 23(12): <https://jmlr.org/papers/v23/20-1165.html>
32. Chen & Goodman (1999), "An empirical study of smoothing techniques for language modeling", *Computer Speech & Language* 13; conference version (1996): <https://aclanthology.org/P96-1041/>. MacKay & Peto (1995), "A hierarchical Dirichlet language model", *Natural Language Engineering* 1 (from memory).
33. Bradtke & Duff (1995), "Reinforcement learning methods for continuous-time Markov decision problems", NeurIPS 7; Dechter, Meiri & Pearl (1991), "Temporal constraint networks", *Artificial Intelligence* 49; Nodelman, Shelton & Koller (2002), "Continuous time Bayesian networks", UAI (all from memory).

**Decisions, backup and search (N4, N8, N12, N13)**

34. Lauritzen & Nilsson (2001), "Representing and solving decision problems with limited information", *Management Science* 47(9): <https://www.stats.ox.ac.uk/~steffen/papers/limids.pdf>. Liu & Ihler (2012), "Belief propagation for structured decision making", UAI: <https://arxiv.org/abs/1210.4897>
35. Littman, Cassandra & Kaelbling (1995), "Learning policies for partially observable environments: scaling up", ICML: <https://mlanthology.org/icml/1995/littman1995icml-learning/>
36. Russell & Zimdars (2003), "Q-decomposition for reinforcement learning agents", ICML: <https://aima.eecs.berkeley.edu/~russell/papers/ml03-qdecomp.pdf>
37. Hansen & Zilberstein (2001), "LAO*: a heuristic search algorithm that finds solutions with loops", *Artificial Intelligence* 129, doi:10.1016/S0004-3702(01)00106-0
38. Barto, Bradtke & Singh (1995), "Learning to act using real-time dynamic programming", *Artificial Intelligence* 72. Bonet & Geffner (2003), "Labeled RTDP: improving the convergence of real-time dynamic programming", ICAPS. Korf (1990), "Real-time heuristic search", *Artificial Intelligence* 42 (from memory).
39. Kearns, Mansour & Ng (2002), "A sparse sampling algorithm for near-optimal planning in large Markov decision processes", *Machine Learning* 49: <https://doi.org/10.1023/A:1017932429737>. Bonet & Geffner (2012), "Action selection for MDPs: anytime AO* versus UCT", AAAI. Kocsis & Szepesvári (2006), "Bandit based Monte-Carlo planning", ECML (from memory).
40. Silver & Veness (2010), "Monte-Carlo planning in large POMDPs", NeurIPS 23.
41. Rosin (2011), "Multi-armed bandits with episode context", *Annals of Mathematics and Artificial Intelligence* (journal from memory); conference version: <https://chrisrosin.com/isaim2010final.pdf>. Silver et al. (2017), "Mastering the game of Go without human knowledge", *Nature* 550. Schrittwieser et al. (2020), "Mastering Atari, Go, chess and shogi by planning with a learned model": <https://arxiv.org/abs/1911.08265>. Tesauro & Galperin (1996), "On-line policy improvement using Monte-Carlo search", NeurIPS 9; Anthony, Tian & Barber (2017), "Thinking fast and slow with deep learning and tree search", NeurIPS (both from memory).
42. Brown, Smith & Sun (2010), "Information relaxations and duality in stochastic dynamic programs", *Operations Research* 58(4): <https://doi.org/10.1287/opre.1090.0796>. Chong, Givan & Chang (2000), "A framework for simulation-based network control via hindsight optimization", IEEE Conference on Decision and Control; Yoon, Fern, Givan & Kambhampati (2008), "Probabilistic planning via determinization in hindsight", AAAI (both from memory).
43. Moore & Atkeson (1993), "Prioritized sweeping: reinforcement learning with less data and less time", *Machine Learning* 13: <https://link.springer.com/article/10.1007/BF00993104>
44. Koenig & Likhachev (2002), "D* Lite", AAAI. Likhachev, Ferguson, Gordon, Stentz & Thrun (2005), "Anytime Dynamic A*: an anytime, replanning algorithm", ICAPS.
45. Russell & Wefald (1991), "Principles of metareasoning", *Artificial Intelligence* 49. Dean & Boddy (1988), "An analysis of time-dependent planning", AAAI; Zilberstein (1996), "Using anytime algorithms in intelligent systems", *AI Magazine* 17 (both from memory).
46. Ormoneit & Sen (2002), "Kernel-based reinforcement learning", *Machine Learning* 49: <https://doi.org/10.1023/A:1017928328829>
47. Levine, Kumar, Tucker & Fu (2020), "Offline reinforcement learning: tutorial, review, and perspectives on open problems": <https://arxiv.org/abs/2005.01643>

**Hierarchy: macro-steps, abstract plans, safe pruning (N5, N8, N13)**

48. Sutton, Precup & Singh (1999), "Between MDPs and semi-MDPs: a framework for temporal abstraction in reinforcement learning", *Artificial Intelligence* 112.
49. Dietterich (2000), "Hierarchical reinforcement learning with the MAXQ value function decomposition", *Journal of Artificial Intelligence Research* 13: <https://arxiv.org/abs/cs/9905014>
50. Marthi, Russell & Andre (2006), "A compact, hierarchical Q-function decomposition", UAI (venue from memory): <https://arxiv.org/abs/1206.6851>. Parr & Russell (1998), "Reinforcement learning with hierarchies of machines", NeurIPS 10 (from memory).
51. Marthi, Russell & Wolfe (2007), "Angelic semantics for high-level actions", ICAPS. The same authors (2008), "Angelic hierarchical planning: optimal and online algorithms", ICAPS; technical report: <https://www2.eecs.berkeley.edu/Pubs/TechRpts/2008/EECS-2008-150.html>
52. Bacchus & Yang (1994), "Downward refinement and the efficiency of hierarchical problem solving", *Artificial Intelligence* 71(1), doi:10.1016/0004-3702(94)90062-0; earlier version (1991): <https://ijcai.org/proceedings/1991/43>
53. Korf (1987), "Planning as search: a quantitative approach", *Artificial Intelligence* 33(1), doi:10.1016/0004-3702(87)90051-8. Knoblock (1994), "Automatically generating abstractions for planning", *Artificial Intelligence* 68. Bäckström & Jonsson (1995), "Planning with abstraction hierarchies can be exponentially less efficient", IJCAI: <https://ijcai.org/proceedings/1995/206>. Sacerdoti (1974), "Planning in a hierarchy of abstraction spaces", *Artificial Intelligence* 5; Erol, Hendler & Nau (1994), "HTN planning: complexity and expressivity", AAAI (both from memory).
54. Holte, Perez, Zimmer & MacDonald (1996), "Hierarchical A*: searching abstraction hierarchies efficiently", AAAI: <https://mlanthology.org/aaai/1996/holte1996aaai-hierarchical/>. The same authors, "The tradeoff between speed and optimality in hierarchical search", technical report TR-95-19, University of Ottawa: <https://webdocs.cs.ualberta.ca/~holte/Publications/tr-95-19.abstract.pdf>
55. Gopalan et al. (2017), "Planning with abstract Markov decision processes", ICAPS: <https://doi.org/10.1609/icaps.v27i1.13867>
56. Kaelbling & Lozano-Pérez (2011), "Hierarchical task and motion planning in the now", ICRA; record in the MIT repository: <https://dspace.mit.edu/handle/1721.1/54780>
57. Vien & Toussaint (2015), "Hierarchical Monte-Carlo planning", AAAI: <https://doi.org/10.1609/aaai.v29i1.9687>. Bai, Wu & Chen (2015), "Online planning for large Markov decision processes with hierarchical decomposition", *ACM Transactions on Intelligent Systems and Technology* 6(4).
58. Hauskrecht, Meuleau, Kaelbling, Dean & Boutilier (1998), "Hierarchical solution of Markov decision processes using macro-actions", UAI; Dayan & Hinton (1993), "Feudal reinforcement learning", NeurIPS 5 (both from memory).
59. Singh, Jaakkola & Jordan (1995), "Reinforcement learning with soft state aggregation", NeurIPS 7; Abel, Hershkowitz & Littman (2016), "Near optimal behavior via approximate state abstraction", ICML (both from memory). Li, Walsh & Littman (2006) is summary 76.
60. Gat (1998), "On three-layer architectures", in *Artificial Intelligence and Mobile Robots*, MIT Press. Paden, Čáp, Yong, Yershov & Frazzoli (2016), "A survey of motion planning and control techniques for self-driving urban vehicles", *IEEE Transactions on Intelligent Vehicles* 1: <https://arxiv.org/abs/1604.07446>
61. LeCun (2022), "A path towards autonomous machine intelligence", position paper, version 0.9.2, on OpenReview (id BZ5a1r-kVsf).

**Building the hierarchy (N9)**

62. Nevill-Manning & Witten (1997), "Identifying hierarchical structure in sequences: a linear-time algorithm", *Journal of Artificial Intelligence Research* 7: <https://arxiv.org/abs/cs/9709102>
63. Fisher (1987), "Knowledge acquisition via incremental conceptual clustering", *Machine Learning* 2: <https://doi.org/10.1023/A:1022852608280>
64. Konidaris, Kaelbling & Lozano-Pérez (2018), "From skills to symbols: learning symbolic representations for abstract high-level planning", *Journal of Artificial Intelligence Research* 61: <https://jair.org/index.php/jair/article/view/11175>. Konidaris (2016), "Constructing abstraction hierarchies using a skill-symbol loop", IJCAI: <https://arxiv.org/abs/1509.07582>
65. McGovern & Barto (2001), "Automatic discovery of subgoals in reinforcement learning using diverse density", ICML; Hengst (2002), "Discovering hierarchy in reinforcement learning with HEXQ", ICML; Bacon, Harb & Precup (2017), "The option-critic architecture", AAAI; Laird, Rosenbloom & Newell (1986), "Chunking in Soar: the anatomy of a general learning mechanism", *Machine Learning* 1 (all from memory).
66. Ganter & Wille (1999), *Formal Concept Analysis: Mathematical Foundations*, Springer (from memory).

**Rewards and goals (N10, N11)**

67. Ng, Harada & Russell (1999), "Policy invariance under reward transformations: theory and application to reward shaping", ICML. Randløv & Alstrøm (1998), "Learning to drive a bicycle using reinforcement learning and shaping", ICML.
68. Marthi (2007), "Automatic shaping and decomposition of reward functions", ICML: <https://mlanthology.org/icml/2007/marthi2007icml-automatic>
69. Arjona-Medina et al. (2019), "RUDDER: return decomposition for delayed rewards", NeurIPS: <https://arxiv.org/abs/1806.07857>. The problem itself: Minsky (1961), "Steps toward artificial intelligence"; Sutton (1988), "Learning to predict by the methods of temporal differences" (both from memory).
70. Dayan (1993), "Improving generalization for temporal difference learning: the successor representation", *Neural Computation* 5(4). Barreto et al. (2017), "Successor features for transfer in reinforcement learning", NeurIPS: <https://arxiv.org/abs/1606.05312>
71. Schaul, Horgan, Gregor & Silver (2015), "Universal value function approximators", ICML: <https://proceedings.mlr.press/v37/schaul15.html>. Andrychowicz et al. (2017), "Hindsight experience replay", NeurIPS: <https://arxiv.org/abs/1707.01495>. Kaelbling (1993), "Learning to achieve goals", IJCAI (from memory).
72. Toro Icarte, Klassen, Valenzano & McIlraith (2018), "Using reward machines for high-level task specification and decomposition in reinforcement learning", ICML, PMLR 80.
73. Bertsekas & Tsitsiklis (1991), "An analysis of stochastic shortest path problems", *Mathematics of Operations Research* 16 (from memory).

**Test problems (N1)**

74. T-maze: Bakker (2002), "Reinforcement learning with long short-term memory", NeurIPS 14. RockSample: Smith & Simmons (2004), "Heuristic search value iteration for POMDPs", UAI. MiniGrid: Chevalier-Boisvert et al. (2018), "Minimalistic gridworld environment", software. Tiger: Kaelbling, Littman & Cassandra (1998), summary 72. All from memory.

---

## Appendix: worked examples

All examples were computed with exact fractions and are shown rounded. Each is built to isolate one effect. They show that a rule can fail, not how often it fails in the agent's worlds; that needs the tests of section 8.

**A. The umbrella under three habits (N4, Q8).** The world: forecast and weather occur together with probability 0.56 (good, sun), 0.03 (good, rain), 0.14 (bad, sun), 0.27 (bad, rain). Rewards: `leave` with sun 100, `leave` with rain 0, `take` with sun 20, `take` with rain 70. A stored outcome `forecast -> action -> weather` has the probability of forecast and weather times the share with which the action was taken after that forecast.

| Habit | `P(ω)` after `bad`: leave/sun, leave/rain, take/sun, take/rain | Rule of N4 (`P(ω given bad) · 2 · R`): `leave`, `take` | The same without the factor 2 | Ratio of counts: `leave`, `take` |
|---|---|---|---|---|
| 50/50 (the note) | 0.070, 0.135, 0.070, 0.135 | 34.1, 52.9 | 17.1, 26.5 | 34.1, 52.9 |
| 90% leave | 0.126, 0.243, 0.014, 0.027 | 61.5, 10.6 | 30.7, 5.3 | 34.1, 52.9 |
| 90% take after a bad forecast | 0.014, 0.027, 0.126, 0.243 | 6.8, 95.3 | 3.4, 47.6 | 34.1, 52.9 |

- The exact values are 1400/41 and 2170/41. The note rounds the probabilities to 0.17 and 0.33 and obtains 34 and 53.
- Conditioning on the forecast and on the action, and then normalising, gives 34.1 and 52.9 under all three habits.
- Value of looking at the forecast. After a good forecast: `leave` 94.9, `take` 22.5. After a bad one: 34.1 and 52.9. Deciding after the forecast is worth 0.59 · 94.9 + 0.41 · 52.9 = 77.7. Deciding without it is worth 70.0 (`leave`). The difference is 7.7.

**B. Recognition: four small models (N6).**

*B1. A shared feature.* `tree` and `equation` are present independently, each with prior 0.2. A feature is produced by each present cause with the strength of its link, and it appears without any cause with probability 0.01. Strengths: `root` from `tree` 0.8 and from `equation` 0.8; `benches` and `leaves` from `tree` 0.7 each; `number` from `equation` 0.9. Each cell gives `tree`, `equation`.

| Observed | Exact | Each node from its own children only |
|---|---|---|
| nothing | 0.200, 0.200 | 0.200, 0.200 |
| `benches`, `leaves` | 0.999, 0.200 | 0.999, 0.200 |
| `root` | 0.553, 0.553 | 0.553, 0.553 |
| `root`, `benches` | 0.989, 0.239 | 0.989, 0.553 |
| `root`, `benches`, `leaves` | 1.000, 0.231 | 1.000, 0.553 |
| `root`; `number` looked for and absent | 0.873, 0.110 | absence is not sent |
| `root`, `benches`; `number` looked for and absent | 0.998, 0.030 | absence is not sent |

*B2. One feature counted several times.* Two classes with prior 1/2; the feature is present with 0.8 in the first class and 0.4 in the second. The feature is reported `k` times and treated as `k` independent features. An act pays +1 in the first class and −3 in the second.

| `k` | Probability of the first class | Expected value of the act |
|---|---|---|
| 1 (correct) | 0.667 | −0.33 |
| 2 | 0.800 | +0.20 |
| 3 | 0.889 | +0.56 |
| 5 | 0.970 | +0.88 |

*B3. A node beside the evidence.* `plant` is above `living_tree` and `flower`; `bark` belongs to `living_tree`, `petals` to `flower`. `P(plant) = 0.3`; a child is present with 0.6 when its parent is present and 0.05 otherwise; a feature with 0.9 and 0.05. `petals` are observed.

| Node | Prior | Exact | Upward pass only |
|---|---|---|---|
| `plant` | 0.300 | 0.722 | 0.722 |
| `flower` | 0.215 | 0.831 | 0.831 |
| `living_tree` | 0.215 | 0.447 | 0.215 |

*B4. Two paths.* `G` is above `M1` and `M2`, and both are above the feature `X`. `P(G) = 0.2`; each `M` is present with 0.7 when `G` is present and 0.1 otherwise; `X` is produced by each present `M` with 0.8, and appears without any cause with 0.01. `X` is observed. Exact `P(G)`: 0.555. With the evidence passed along one path: 0.391. Along both paths and multiplied: 0.623.

**C. The vertical posterior and the context (Q2).** `X` is `plant` or `diagram`. The context is `forest` (0.9) or `office` (0.1), with `P(plant)` 0.95 in the forest and 0.2 in the office. The evidence `e` (root, benches, leaves) has probability 0.5 for `plant` and 0.3 for `diagram`, whatever the context. Base rate of `plant`: 0.875. Vertical posterior of `plant` given `e`: 0.921.

| Context | Exact | Vertical result alone | Product of the two posteriors | Product divided by the base rate |
|---|---|---|---|---|
| `forest` | 0.969 | 0.921 | 0.996 | 0.969 |
| `office` | 0.294 | 0.921 | 0.745 | 0.294 |

**D. Observations that follow, as options (N12).** After `o1` the samples continue with `o2` (count 1, `V = +10`), with `o3` (count 9, `V = −10`) or with the action `a1` (`Q = +1`). Each as its own option: the best is "do nothing, `o2`" with 10. One action `wait`: `Q(wait) = 0.1 · 10 + 0.9 · (−10) = −8`; the choice is `a1`.

**E. Weighting by the probability of the active node (N13.5).** Two readings `H1`, `H2` of the present, two actions.

| Case | Weights of `H1`, `H2` | `Q` of `a`, `b` under `H1` | under `H2` | Divided by the weight (N13.5): best pair | Multiplied by the weight: best pair | Sum over the readings: `a`, `b` |
|---|---|---|---|---|---|---|
| 1 | 0.9, 0.1 | −2, 3 | 8, 0 | (`H2`, `a`) with 80 | (`H1`, `b`) with 2.7 | −1.0, 2.7 |
| 2 | 0.6, 0.4 | 10, 5 | −20, 5 | (`H1`, `a`) with 16.7 | (`H1`, `a`) with 6.0 | −2.0, 5.0 |

The correct action is `b` in both cases. Division gives `a` in both, multiplication gives `a` in case 2.

**F. Rewards of partly included samples (N11).**

- The example of the note. Samples: S1 `e10 → e1`, reward 10; S2 `e1 → e2 → e3`, reward 20; S3 `e3 → e4 → e11`, reward 30; S4 `e4 → e5 → e6`, reward 40. Plan: `e1 → e2 → e3 → e4 → e5 → e6`. Rule of the note: 5 + 20 + 15 + 40 = 80. With each reward on the last event of its sample, the plan passes `e1`, `e3` and `e6` and does not pass `e11`: at most 10 + 20 + 40 = 70. If `e4` is followed by `e11` or `e5` by chance, with equal counts, the value from the start is 10 + 20 + 35 = 65.
- Dependence on zero. Plan A fully includes a sample with reward −10. Plan B partly includes a sample with reward −16, discounted by one half as in the note.

| Constant added to all rewards | A | B before and after the discount | The rule prefers | The rewards favour |
|---|---|---|---|---|
| 0 | −10 | −16, −8 | B | A |
| +20 | 10 | 4, 2 | A | A |

**G. Spreading a reward evenly (Q11).** Cells `s0 → s1 → s2 → goal`. Reaching the goal pays 9. In `s1` there is a second action, back to `s0`. `γ = 0.9`.

| Rewards | `V(s0)`, `V(s1)`, `V(s2)` | Best action in `s1` |
|---|---|---|
| 9 at the goal | 7.29, 8.10, 9.00 | forward |
| 3 at each of the three forward steps | 15.79, 14.21, 3.00 | back (forward is worth 5.70 there) |
| 9 at the goal, plus `γ·Φ(next) − Φ(current)` with `Φ` equal to the values of the first row | 0, 0, 0 | forward; the added rewards make every forward step 0 and the step back −1.54 |

**H. An abstract action valued from stored samples (N13).** The abstract action `A1` has two ways of being carried out, worth 10 and 0. In the past the second was used in 90% of the cases. `A2` has one way, worth 3. Stored averages: `A1` 1, `A2` 3. Ordering by averages and refining the best gives 3. Ordering by the highest value below gives 10. With chance inside the abstract action the highest fixed chain is not enough either (K: the best chain of `up` is 2, the value of `up` is 5.6).

**I. The next event where stored outcomes break (Q12).** Table 22 of old notes 05: 2.14. Outcomes through `M2`: O1 `M1 → M2 → M3` 0.1; O2 `M1 → M2` 0.2; O3 `M2 → M3` 0.3; O4 `M4 → M2` 0.3; O5 `M6 → M2 → M5`, listed as 0.1 and used as 0.2 (used as 0.2 here).

| Estimate | `P(M3)` after `M1 → M2` | `P(M3)` after `M4 → M2` |
|---|---|---|
| Product of pieces: (O1 + O2·O3) against O2·O5; O4·O3 against O4·O5 | 0.800 | 0.600 |
| After `M2` alone, from all stored continuations (O1, O3, O5) | 0.667 | 0.667 |
| Interpolated, `α` worth one sample | 0.833 | 0.667 |
| Interpolated, `α` worth three samples | 0.750 | 0.667 |

How the estimate after `M1 → M2` reacts to changes that carry no information about that continuation, and to one that does:

| Change | Product of pieces | Interpolated, `α` one sample |
|---|---|---|
| probabilities as listed (they sum to 1.1) | 0.800 | 0.833 |
| scaled to sum to 1 | 0.810 | 0.833 |
| all halved, because the store has doubled elsewhere | 0.867 | 0.833 |
| all divided by 10 | 0.964 | 0.833 |
| count of O2 (no continuation stored) × 10 | 0.690 | 0.833 |
| count of O2 × 100 | 0.669 | 0.833 |
| count of O1 (the direct observation) × 10 | 0.981 | 0.988 |

**J. One unexpected event (N7).** Two stored sequences with count 9 each: `a b c d e` and `f b c d g`. "Rules of the note": a path advances when its next node is observed and is removed otherwise; a node that no path expected starts new paths at every place that contains it. "Weighted": the update of 4.7 with `ε = 0.05` and `ρ = 0.01`. The table gives the predicted next event.

| Events so far | Rules of the note | Weighted |
|---|---|---|
| `a b c d` | `e` 1.00 | `e` 0.984 |
| `a b q d` | `e` 0.50, `g` 0.50 | `e` 0.990 |
| `f b q d` | `e` 0.50, `g` 0.50 | `g` 0.990 |

The small share of the other sequence in the weighted column comes from the restart term. With `ρ = 0.05` the three values are 0.925, 0.949 and 0.949.

**K. The junction worlds (N5, N13).** The worlds W1 and W2 of T2 appendix A: `right` is worth 4; `up` leads to a cell from which the agent sees a ghost (0.4) or none (0.6) and then chooses `forward` or `back`. Utilities in W1: forward without ghost 8, forward with ghost −12, back 2. In W2: 6, −14, −2.

| Way of choosing at the junction | W1 | W2 |
|---|---|---|
| Best pair of an observation chain and an action chain, value times probability | no ghost with `up, forward`: 4.8, so `up` | no ghost with `up, forward`: 3.6, so `up` |
| The same with division, as N13.5 is written | 13.3, so `up` | 10.0, a tie with `right` under "ghost" |
| Fixed action chains, summed over the observation chains: `up, forward`; `up, back`; `right` | 0; 2; 4, so `right` | −2; −2; 4, so `right` |
| Backup: `up` and the choice after looking, against `right` | 5.6 against 4, so `up` | 2.8 against 4, so `right` |
| Choosing the chain with knowledge of the future (upper bound) | 6.4 | 5.2 |
| Stored average of `up` under the careful and the careless habit (T2 appendix A) | 5.04, 2.80 | 2.32, 0.40 |

Only the backup is right in both worlds.

**L. Recognition from counted step samples (Q1, Q3, Q4).** Stored steps: `{root, benches, leaves}` with `tree`, count 6; `{root, benches}` with `tree`, count 2; `{root, number}` with `equation`, count 3; `{number}` with `equation`, count 1. Priors: `tree` 0.667, `equation` 0.333. Four rules; each cell gives `tree`, `equation`.

- (a) Count the stored steps that contain every observed value.
- (b) Each abstract node counts the stored steps that contain its own observed children; a node with no observed child keeps its prior.
- (c) Formula 16 with one variable per node: keep a stored step that contains all observed nodes or none of them.
- (d) Prior times a smoothed ratio for each observed value (one added to the count, two to the total), normalised over the two alternatives.

| Observed | (a) | (b) | (c) | (d) |
|---|---|---|---|---|
| `root` | 0.727, 0.273 | 0.727, 0.273 | 0.667, 0.333 | 0.730, 0.270 |
| `benches`, `leaves` | 1.000, 0.000 | 1.000, 0.333 | 0.600, 0.400 | 0.978, 0.022 |
| `root`, `benches` | 1.000, 0.000 | 1.000, 0.273 | 0.889, 0.111 | 0.936, 0.064 |
| `root`, `number` | 0.000, 1.000 | 0.727, 1.000 | 0.000, 1.000 | 0.245, 0.755 |
| `root`, `benches`, `number` | no stored step | 1.000, 1.000 | no stored step | 0.636, 0.364 |

- (a) is exact for the store and has no answer for a combination that was never stored.
- (b), the rule of N6, gives numbers that do not belong to one distribution; in the last row both nodes are certain.
- (c) changes nothing when one node is observed, and raises `equation` above its prior after `{benches, leaves}`.
- (d) answers in every row. It is the fallback for the rows where (a) has too little support.
