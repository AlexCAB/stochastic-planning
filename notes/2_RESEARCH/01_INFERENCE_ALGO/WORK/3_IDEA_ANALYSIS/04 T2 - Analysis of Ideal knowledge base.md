# Analysis of the ideal knowledge base idea (T2)

- **Analysed:** `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` (the idea, the agent cycle, the practical restrictions, open questions Q1 to Q3)
- **Read against:** `01 T1 - Initial Idea.md`; `02 T1 - Analysis of Initial Idea.md` including the notes marked `(!)`; the manuscript summary (`WORK/ARTICLES_SUMMARY/01 Directed Probabilistic Graphical Model summary.md`); the article comparison (`WORK/ARTICLES_SUMMARY/00 Index and combined recommendations.md`); the Scala project context (`WORK/CODE_SUMMARY/02 pe-planner-mpi Scala Pekko codebase - project context.md`)
- **Written:** 2026-11-18
- **How far each kind of claim was checked:**
  - Appendix A to D were computed with a script using exact fractions. Appendix E is a simulation in Python on the toy maze of the T1 analysis; it does not use the Scala code. The scripts are not in this folder.
  - Literature (sections 3 and 11): the links were found by web search on 2026-11-18. I read abstracts and the excerpts the search returned, not the full texts. Entries marked "from memory" were not looked up.
  - Statements about the Scala code come from the project context document (code read on 2026-11-14). Nothing was re-read or run.
  - Section 8 is a proposal. It has not been implemented.

References of the form T1-3.1 point to sections of `02 T1 - Analysis of Initial Idea.md`. "The note under T1-4.3" is the `(!)` note in that section. Numbers in square brackets point to section 11.

Symbols: `h` is the history, everything the agent has observed and done so far, in order. `o` is the observation of one tick (all input values of that tick), `a` an action, `r` the reward of one tick, `U` the total utility of an outcome. `k`, `H` and `B` are used as in the T1 analysis.

---

## 1. Summary

T2 describes the same agent as T1 from the other end. T1 started from the mechanism (activation, plan forest, layers) and asked what to compute. T2 starts from the complete object, a knowledge base that already contains everything, and derives the practical agent by restricting it. This is a good way to work: once the ideal is defined exactly, every shortcut is a named approximation whose cost can be measured against the level above it. T2 also drops the fixed score `P(p)·U(p)` and asks what "best" should mean (Q3). Both changes should be kept.

The problems are in how the ideal is defined:

1. **A joint distribution over observations and actions is not knowledge about the world.** It is the world's behaviour multiplied by the agent's own past behaviour. There is a different joint for every way the agent has acted, it says nothing about actions the agent never took, and it changes as soon as the agent uses it to act differently. It cannot be "the" ideal base and it does not cover all combinations of actions. The object that does is conditional: the probability of the next observation given the history and the action (4.1).
2. **Finding all futures with their probability and utility and selecting the best one has no correct reading when the world has chance in it,** as long as what is compared are stored futures or averages over them. Selecting a single future is the problem of T1-3. The two natural repairs also fail: the average utility by first action is the value of what the agent used to do next, and the average utility by chain of actions counts only the lucky cases (4.2, appendix A and E).
3. **The activation rule has two states where three are needed.** "Not observed" is treated as "observed to be absent". Applied to nodes of events that have not happened yet, the rule removes the futures the agent is looking for (4.3).
4. **Q1.** A table with one outcome per combination cannot cover sequences of unbounded length. What exists is a tree of histories with a distribution at every branch point. It folds into a finite graph with cycles exactly when different histories have the same future, and the nodes of that graph are classes of histories, not IO values. The rule that decides when two histories may share a node is the missing piece (5.1).
5. **Q2.** The complete history, actions included, is always enough, because the agent has nothing else. A shortened history is enough only for worlds with a short memory. "All possible futures" is limited by something else: a base learned from experience contains only what has already happened (5.2).
6. **Q3.** "Best" cannot be a property of a future, because a future contains the world's responses. It is a property of a way of acting: the highest expected utility, with a maximum at the agent's steps and a probability-weighted sum at the world's steps. With limited experience it also has to count what an action teaches (5.3).
7. **"Partial" cannot mean "a subset of the outcomes".** Removing outcomes changes what the remaining ones say, and the usual meanings of "most valuable" remove the evidence of risk first (7.2, appendix B). The cycle also has no step in which the base is updated and no step in which anything new is tried (6).

In a toy simulation on the maze of the T1 analysis (appendix E), two readings of "select the best future" were run on three sets of stored rounds. Choosing the best future ever seen met a ghost in 5 to 8% of rounds. Choosing the first action with the highest average utility scored −1.10, 0.00 and 3.56 depending on how the stored rounds had been produced; with rounds from random behaviour it walked into a ghost every time it saw one. Backed-up values computed from the same rounds scored 3.58 in all three cases, against 3.57 for the best possible behaviour.

**Main recommendation.** Keep the method of T2 and change the definition of the ideal. Level 0: for every history and action, the distribution of the next observation and reward, together with the value of every action computed from it. Level 1: the same after merging histories that have the same future, which is the THEN graph with cycles. Level 2: level 1 estimated from limited experience. Level 3: level 2 computed within a time limit. Each restriction in T2 is then the step from one level to the next, with a stated loss. The computation that results is the one of T1-8; what T2 adds is its derivation from the ideal, the criterion for folding, and a way to keep long samples and the folded graph together (section 8).

## 2. What is sound and should be kept

- Defining the ideal first and deriving the practical agent from it by restriction.
- Keeping experience as stored outcomes and inferring by restricting to the outcomes consistent with what has been seen. This is the manuscript's conditioning, applied to sequences.
- No time index; only the order of events (the note under T1-4.1). This fits folding (5.1).
- Treating abstract layers as a means of saving effort, not as part of what is known about the world.
- Leaving "best" open instead of fixing a formula.
- The three open questions. They are the right ones, and each has a definite answer (section 5).
- The shape of the cycle: find out where the agent is, then decide. It is the standard division into an estimator and a planner [29].

## 3. The idea in standard terms, and similar ideas

In the terms used below, the idea is:

```
ω            a complete outcome: one sequence of observations and actions, stored as a graph of nodes and typed edges
P(ω), U(ω)   its probability and its utility
h            the history: what the agent has observed and done so far
active(h)    the outcomes that contain h
future       what follows h in an active outcome, with probability P(ω) / P(active(h)) and utility U(ω)
choice       the best future; its next event is executed if it is an action and awaited if it is an observation
```

Three statements are made about this construction: it covers all combinations of observations and actions (Q1), the current observation and some history are enough to find the possible futures (Q2), and a best future can be selected (Q3).

Each part has been studied under its own name. The table groups published work by the part of the idea it matches.

| Part of the idea                                                                                                                                            | Published counterpart                                                                                                                     | What it shows                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| One distribution over everything, the agent's own acts included, with a probability and a desirability for each outcome; the choice is made by conditioning | Jeffrey, *The Logic of Decision* [1]: evidential decision theory                                                                          | The closest match in decision theory. Its known weakness is that an act counts as evidence about the world. Savage's theory [3] and causal decision theory [2] keep acts out of the probability distribution for that reason. Spohn and Levi argue that an agent should hold no probabilities for the acts it is choosing between [4].                                                                         |
| The same construction for a learning agent                                                                                                                  | "Joint AIXI", Wyeth & Hutter [6]                                                                                                          | A universal agent that models the joint sequence of actions and percepts. The authors prove failure modes for it and describe its beliefs as a sequential form of evidential decision theory.                                                                                                                                                                                                                  |
| Learn the joint distribution of whole trajectories, condition on a good result, read off the action                                                         | Decision Transformer [7], Trajectory Transformer [8], upside-down RL [9]                                                                  | The current implementation of the T2 cycle. [8] plans by beam search over likely sequences, which is the top-N refinement of T1. It works when the world is close to deterministic and the data are good [12]. With chance, good results in the data may be luck, and the agent chooses the actions that preceded them [10]. The repair is to separate what the agent controls from what it does not [11, 13]. |
| Planning as inference in a model that contains the actions                                                                                                  | Attias; Toussaint & Storkey; Botvinick & Toussaint [14]; Levine [15]; active inference [16]                                               | Exact for deterministic worlds. With chance, the inferred future is optimistic unless the world's probabilities are held fixed (T1-3.1).                                                                                                                                                                                                                                                                       |
| A decision computed from a joint distribution, done correctly                                                                                               | Influence diagrams solved by belief-network inference: Cooper; Shachter & Peot [17]; textbook treatment in [41]                           | Decision variables get a flat distribution, not one learned from past behaviour. Chance variables are summed and decisions are maximised, in the order in which they occur.                                                                                                                                                                                                                                    |
| The ideal agent with a complete model                                                                                                                       | Hutter's AIμ and AIXI [22]; a computable approximation [23]                                                                               | The model is conditional: the probability of percepts given actions, over complete histories, with no Markov assumption. The best action is found by expectimax. When the model is unknown, a weighted mixture of models takes its place. This is the corrected form of the T2 ideal (8.1).                                                                                                                    |
| Deciding everything in advance                                                                                                                              | Savage's small and large worlds [3]                                                                                                       | "Look before you leap" is possible only in a small world. An early statement that the complete base is an ideal and not a design.                                                                                                                                                                                                                                                                              |
| The complete table of histories and futures                                                                                                                 | System-dynamics matrix and predictive state representations [27]                                                                          | An infinite table with a row per history and a column per possible future test. The table is the system itself; a finite model exists when the table has finite rank. Bears on Q1.                                                                                                                                                                                                                             |
| Folding histories into states                                                                                                                               | Causal states, also for processes with inputs [28]; belief states [29]; feature RL [30]; bisimulation [31]; value equivalence [32]        | Histories are merged when they predict the same future [28, 29] or, more coarsely, when the differences between them do not matter for reward and value [30, 31, 32].                                                                                                                                                                                                                                          |
| A tree of outcomes folded into a graph                                                                                                                      | Chain event graphs (summary 28 of the article comparison), their dynamic form for trees without end, and their use for decisions [33, 34] | The nearest model to the PRN. Vertices of an event tree are merged when what follows them has the same distribution. The decision version marks some vertices as decisions, adds utilities and solves by local backup.                                                                                                                                                                                         |
| Building the folded graph from sample sequences                                                                                                             | State merging and state splitting [35]                                                                                                    | Start from the samples as they are and merge states while the data allow, or start from one state and split when the data demand it.                                                                                                                                                                                                                                                                           |
| Acting from a store of cases                                                                                                                                | Case-based decision theory [5]; nearest sequence memory [36]; episodic control [37]                                                       | Decisions from remembered cases and their results. [36] matches the recent history against stored sequences, which is T2's activation. [5] and [37] have no model of chance and share the limits described in 4.2.                                                                                                                                                                                             |
| What recorded experience says about actions                                                                                                                 | Evaluation of plans from recorded data [18]; actions as interventions [19, 13]; causal conditioning [20]; importance weights [21]         | When the effect of a plan can be computed from a recorded joint distribution, and how a joint splits into the agent's part and the world's part.                                                                                                                                                                                                                                                               |
| The best with limited experience                                                                                                                            | Bayes-adaptive decision process [24]                                                                                                      | An exact definition of doing the best with what the agent has (5.3, 7.1).                                                                                                                                                                                                                                                                                                                                      |
| The best with limited computation                                                                                                                           | Bounded optimality, computational rationality [25]                                                                                        | The same for the third restriction.                                                                                                                                                                                                                                                                                                                                                                            |
| The cost of selecting with a perfect model                                                                                                                  | Complexity of planning under partial observation [26]                                                                                     | See 4.6.                                                                                                                                                                                                                                                                                                                                                                                                       |
| A distribution over sequences of unbounded length                                                                                                           | Extension theorems for processes built from one-step conditionals [38]                                                                    | See 5.1.                                                                                                                                                                                                                                                                                                                                                                                                       |

What these lines of work agree on:

- The agent's own actions are kept out of the probability model, or are treated as interventions and not as observations [2, 13, 18, 19, 22].
- The complete object is a table of histories against futures. The usable model is its folded form [27, 28, 33].
- Selecting an action by conditioning on a good result works without chance and fails with it [10, 11, 12, 15].

None of these uses the PRN's form of storage: outcomes as graphs with typed relations, kept as they were observed, and queried by local message passing. The nearest are chain event graphs for the structure and nearest sequence memory for the use of raw sequences. A base that keeps the samples and a folded index over them (8.3) would sit between the two.

Books among the sources: [1], [2], [3], [5] (the 2001 volume), [18] (Pearl), [22], [33] (the 2018 volume) and [39] to [42].

## 4. Weak spots in the definition of the ideal

### 4.1 The joint contains the agent's own behaviour

Every outcome is a sequence in which the agent's actions and the world's responses alternate, so its probability is a product of two parts. The notation is that of T1-3.1; the factorisation is the chain rule used for systems with feedback [20].

```
P(ω) = A(ω) · W(ω)
A(ω) = Π over steps t :  P(a_t | h_t)          how often the agent took these actions in these histories
W(ω) = Π over steps t :  P(o_t | h_t, a_t)     how the world responded
```

`W` belongs to the world. `A` is a record of how the agent behaved while the experience was collected. Four consequences:

- **There is no single ideal joint.** The same world gives a different joint for every way of behaving. In appendix A one world is recorded under a careful and under a careless habit. Asked how good the chain `up, forward` is, the two records of world W1 answer 6.75 and 3.00, and the first action chosen from them differs. The world's conditionals are the same in both records and give one answer.
- **It does not cover all combinations of actions.** An action never taken in some history has `A = 0` there. The joint contains no outcome with it, and conditioning on it is undefined. A base built from experience covers the combinations of actions the agent happened to produce. "All possible combinations" would require that every action was tried in every history.
- **The ideal changes when it is used.** The agent selects actions with the base, the selected actions are recorded in the base, and `A` changes. A quantity that learning is supposed to approach should not move because the learner acts on it.
- **Conditioning on an action is not the same as doing it.** In the joint, an action is evidence about whatever made the agent choose it in the past. This is the weakness of the decision theory that the idea most resembles [1, 2] and the documented failure of the sequence models that implement it [10, 11, 13].

One thing in the idea is correct and important: the agent's own experience does determine `W`. The agent chose its actions itself, and chose them from what it had seen. Within one history, which action was taken therefore tells nothing more about the world, and

```
P(o | h, a) = n(h, a, o) / n(h, a)        count of "h, then a, then o" over count of "h, then a"
```

is the effect of doing `a` after `h`. It is the simplest case of the conditions under which the effect of a plan can be computed from recorded data [18]. This answers the note under T1-3.2, which asks whether habit has to be penalised by a heuristic. No heuristic is needed. The habit is removed exactly by dividing by `n(h, a)` in place of the total count, which means reading every probability as conditional on the action. Dividing the probability of a whole outcome by `A(ω)` is the same correction for complete outcomes; it is the weighting used to evaluate one behaviour from data produced by another [21]. Two conditions go with it:

- The context `h` used for counting must contain what the past choice depended on. With the complete history it does. With a shortened context it may not, and then the ratio of counts is biased toward the cases in which the agent used to choose `a` (T1-3.2, last paragraph). Actions taken at random do not have this problem, which is one more reason to explore.
- `n(h, a)` must not be zero. An untried action is unknown, not impossible (7.1).

In the code, the written design note for inference (the TODO in `Struct.scala`) computes the probability from the active samples on an edge and `totalSamplesCount`. If the total is the divisor, the result is the joint probability of the context together with the edge. The conditional needs the count of active samples at the source node as the divisor, and only at steps where the world responds.

### 4.2 Selecting the best future: five readings

The idea leaves "best" open (Q3). Every reading that selects among stored futures, or among averages of them, can be stated and checked. "Active futures" are the stored outcomes that match the current history.

| Reading | What is selected | What the number is | Correct when |
|---|---|---|---|
| R1 | the future with the highest `P·U` | one term of a sum, multiplied by habit | T1-3: no chance, even habit, positive utilities, equal lengths |
| R2 | the future with the highest `U` | the luckiest case seen | the world has no chance |
| R3 | the first action whose active futures have the highest average `U` | the value of taking that action and then behaving as in the past | the past behaviour after the first step was already the best |
| R4 | the chain of actions whose active futures have the highest average `U` | an average over the cases in which the past agent chose to continue that way | past actions did not depend on what was observed, or the world has no chance |
| R5 | the first action with the highest backed-up value: maximum at the agent's steps, probability-weighted sum over the world's conditionals at the world's steps | the value of the best way of acting | always, given the world's conditionals |

**R2** is the rule of episodic control [37], which was proposed for worlds that are close to deterministic. With chance it prefers whatever once went well. In the toy maze it turns away from a visible ghost and then steps into the ghost cell without looking, because the best outcome ever seen after turning aside is as good as the best ever seen after waiting (appendix E).

**R3** deserves attention because it looks like the sum that T1-3.1 asks for. Summing `P·U` over all active futures that begin with action `a`, with probabilities conditional on `h` and `a`, gives the average utility of the stored outcomes in which `a` was taken after `h`. This is the result of T1-3.5 and of appendix G there, and the subject of the note under T1-3.5. The average is a meaningful quantity. It is the value of doing `a` now and then acting as the agent acted when the outcomes were stored. Choosing the action with the highest average is one step of improvement over the past behaviour. When the context holds everything that matters for what follows and the counts are large, it is never worse than the past behaviour [39]. It is not the best action, because the futures being averaged contain the past behaviour's later choices.

The measured effect is large (appendix E). The same rule scores −1.10, 0.00 and 3.56 on three sets of experience on which the backed-up values score 3.58 each time. With experience from random behaviour it walks into a ghost whenever it sees one: in the stored rounds, ending the round at once (−11) was better on average than what random behaviour went on to do (between −24 and −28).

Repeating R3 over time does not repair it by itself. Each repetition would have to average only outcomes produced by the latest behaviour. A base that accumulates counts averages over all past behaviours.

**R4** is the natural attempt to evaluate a plan: fix the agent's actions, let the world's responses vary, and average. With the joint it fails for a specific reason. The agent's later actions were chosen after it saw the world's earlier responses, so the outcomes that contain the whole chain are the ones in which the responses were favourable. In appendix A the stored outcomes with `up, forward` are almost all cases without a ghost, because with a ghost the agent usually turned back. Under the careful habit the joint gives `P(no ghost | up, forward) = 15/16`, where the world's value is `3/5`, and an average utility of 6.75 for a chain whose value, when it is executed whatever is seen, is 0. This is the "luck" problem of the sequence models that condition on results [10]. The repair proposed for those models is to separate what can be controlled from what cannot [11].

**What is selected cannot be a future.** The idea writes "future/plan" as one thing. They are different. A future contains the world's responses, and the agent cannot select those. A chain of actions has no entry for the responses that were not assumed. What can be selected is a rule that gives an action for each history that can occur, and at each tick only its first action is needed (T1-3.1, T1-5.4). Step 5 of the cycle shows the gap: if the next event of the selected future is an observation, the agent waits for it. When a different observation arrives, the selected future has nothing to say, and the value that made it the best was computed as if this could not happen.

### 4.3 Activation: observed, absent, not yet known

Step 2 sets the probability of a concrete node to 1 or to 0, where 0 is said to mean that the `unknown` value of the variable gets probability 1. At a given tick a variable can be in three states, and they need different treatment:

| State of a variable at a tick | Example | Effect on the stored outcomes |
|---|---|---|
| observed with a value | `current_cell = [1,2]` now | keep the outcomes that have this value at this place in the sequence |
| known to have another value, or none | every other cell now | drop the outcomes that have one of those at this place |
| not known yet | everything at later ticks; inputs not read at this tick | no effect; this is what is being predicted |

The rule has the first two states. Setting a node to 0 says "this was not observed", which in the manuscript is the value `u` of the variable. Used as evidence, `u` removes every outcome that contains the node. If this is applied to every concrete node that is not observed at the current tick, the outcomes that remain are the ones that contain nothing else, and those have no future. The rule is safe only for the other values of a variable that is observed at the same tick. Because nodes have no time by design (the note under T1-4.1), the rule as written cannot tell "not now" from "not yet".

The article comparison raised the same point for the manuscript: `u` mixes "not applicable" with "not recorded" (recommendation 6; summaries 25 and 28). In a base used for prediction, that difference is the difference between the past and the future.

Four more points on activation:

- **The unit to activate is a place in a sample, not a node.** With several concrete nodes per IO value (the note under T1-4.3), an observed value matches many nodes, in many samples and at several places of one sample. Each match is a hypothesis: "I am at this place of this sample". The next event keeps the hypotheses whose next event agrees and drops the others. The weights of the hypotheses that remain, taken from the sample counts, form a probability distribution over where the agent is. Appendix D works this out for the chain of repeated `[1,1]` from that note. After the first observation the agent holds all four places with equal weight, and each further step removes one. Nothing has to be assumed about which place is right; the uncertainty is carried along and shrinks by itself. The same mechanism handles an agent dropped into a random cell (the note under T1-4.1). It needs no time index, only the order inside each sample. In the literature this is filtering, or localisation when the samples serve as a map [29, 42].
- **It should advance, not restart.** The cycle activates from the whole history at every tick. The hypotheses of the previous tick already contain the history, so each tick needs one step per hypothesis. The step states in the code (Occurred, Active, Next) fit this.
- **Actions in the history are matched like observations.** That is correct for locating the agent in a sample, since the sample must agree with what the agent did. It is subject to the condition of 4.1: if the stored choice depended on something outside the matched context, matching the action brings that something in as if it had been observed.
- **Outcomes that share nothing with the evidence.** Formula 16 of the manuscript also keeps an outcome that has no variable in common with the evidence. T2 keeps only the outcomes that include the observed node. For sequences T2's rule is the right one, since a sample that does not mention the present is not about the present. It is a change to the manuscript's conditioning and should be stated as one.

### 4.4 What an outcome is

The description of the base, one outcome for each possible combination of node values and edge types, leaves open what one outcome stands for. `P(ω) = count / total` needs outcomes that are alternatives of the same kind: exactly one of them happens each time the total grows by one (T1-4.2).

- **Most combinations are not outcomes.** A combination of node values and edge types is any graph over the nodes. Almost all such graphs are not sequences of events: two cells at one tick, an action that follows nothing. They have probability zero and need no entry, as in the manuscript, which stores only outcomes with nonzero probability. "All combinations" should read "all sequences of events that can occur".
- **"Full joint" is used in a different sense from the manuscript.** There the full joint network is the set of outcomes that contain one value of every variable, and it can be computed only for factorized networks. Outcomes that are sequences of different lengths do not contain the same variables. What T2 describes is the manuscript's outcome distribution: all outcomes with their probabilities.
- **Whole sequences.** With the definition in the note under T1-4.2 (a sample is the sequence of events up to a reward), outcomes are alternatives if every sample starts where the previous one ended and ends at the next reward. Their probabilities then sum to 1. But the first situation of a sample is part of the outcome, so `P(ω)` contains the probability of starting there, and that again depends on how the agent behaved.
- **Fragments are not outcomes.** A stored fragment (a short chain, a hand-written sample) stands for all whole sequences that contain it. Its count is the count of an event. Counts of fragments and counts of whole sequences cannot be divided by one total (T1-3.4).
- **A reward at every tick.** The goal "minimum number of steps" is naturally a cost per tick. Then every tick ends with a reward and, by the definition above, every sample is one tick long. If samples are to be long, either the cost per tick is folded into the reward at the end of the sample, or a sample may carry several rewards. In both cases the utility of a sample is a sum of step rewards, and the rule for a future that runs through several samples is addition (T1-4.6).
- **Unbounded length.** For a world that never stops, or a round with no time limit, there is no set of whole sequences with positive probabilities (5.1).
- **Pooling over time.** Counting samples from different rounds together assumes that the world responds in the same way at any time. In the maze this holds if the maze, the start and the ghost rules stay fixed (T1-6).

### 4.5 Utility stored in the outcomes

- `U(ω)` is what was collected in that outcome. If the outcome stops before the consequences of its actions are over, the rest is missing (T1-3.4, T1-4.6).
- A utility stored per outcome ties the base to one goal. The world's conditionals stay valid when the goal changes (another end cell, another penalty). The stored utilities, and everything computed from them, do not. Keeping reward as an annotation of single steps and values as derived quantities separates what the agent knows about the world from what it wants.

### 4.6 A complete base does not make the choice easy

The idea treats selection as the simple part once the base is complete: all variants of the future are found, and then the best is selected. The two problems are separate, and the second remains with a perfect base.

- The number of futures grows with every step by a factor of at least the number of actions. In the toy maze there are 1.6·10⁷ different histories of 10 steps from the start cell and 1.4·10⁴³ of 60 steps, the length of a round (appendix C).
- Finding the best way of acting from a perfect model, when the agent does not see everything, is PSPACE-complete for a bounded number of steps and undecidable without a bound [26].
- An ideal base for acting therefore has to contain the result of the computation: for every history, the value of every action. With that table, acting is a lookup. This changes the status of the "caching" named under the third restriction. Stored values are part of the knowledge, the part that makes it usable, and not an optimisation added later (T1-8.3).

## 5. Answers to the open questions

### 5.1 Q1: does the full joint cover all combinations of observations and actions?

**Short answer.** Not as stated. It does after two changes: the base holds conditionals given actions (4.1), and its nodes are classes of histories.

**Why a table of outcomes cannot do it.** In PRN terms an outcome is a graph over the nodes of the network. A sequence in which a value occurs twice is either a graph with a cycle, which no longer says in what order things happened (T1 appendix E), or a chain over separate occurrence nodes (`up_1`, `up_2`, the note under T1-4.3). In the second case sequences of unbounded length need an unbounded number of nodes. Probabilities have the same problem. If every tick has some chance in it, the probability of one particular sequence falls geometrically with its length (T1-3.4), and a sequence that never ends has probability 0. Only sequences that end, such as rounds, form a set of alternatives whose probabilities sum to 1.

**What exists instead.** A distribution over sequences of any length is fully defined by its one-step conditionals: for every finite history and every action, the distribution of the next observation. Any such set of conditionals defines the whole process, for any way of acting [38]. So the ideal base is a tree: one node per history, one branch per action, and under each branch a distribution over the next observation. Nothing has to be stored for infinite sequences.

**When the tree folds into a graph with cycles.** Two histories can share one node if everything that can follow them, under every way of acting, has the same distribution. Merging all such histories gives the smallest graph that predicts exactly what the tree predicts [28]. The classes are called causal states, predictive states or, in models with hidden variables, belief states [27, 28, 29]. For a world in which the next event depends only on the present situation, the classes are the situations and the folded graph is the THEN graph with its loops. In the toy maze it has 55 nodes and 292 transitions, against 1.4·10⁴³ histories of round length (appendix C). Loops do not make the base infinite. They are what a finite base consists of.

Three qualifications:

- The number of classes is finite for worlds with a bounded memory. With hidden state it can be infinite: what the agent believes about a ghost it saw 3, 4, 5 ... ticks ago is a different class each time. A finite description can still exist [27], but not as a finite graph of nodes. Folding is then approximate: histories with nearly the same future are merged.
- For acting, a coarser merge is enough: histories in which every action has the same reward and the same distribution over the merged nodes [31] or, coarser still, the same values [30, 32]. Distinctions that change no decision can be dropped.
- LINK edges and abstract nodes add no combinations that need covering. A class of histories is an abstract node, defined by the concrete sequences that lead to it. In the ideal base the abstract level is derived from the concrete one (8.3).

**Where the current design is on this scale.**

```
one node per history            classes of histories              one node per IO value
(the unfolded tree)             with the same future              (the present concrete nodes)

exact; unbounded;               exact; the smallest exact         too coarse: histories that end in the
no two experiences              graph; has cycles                 same value are merged, whatever came
ever meet                                                         before (T1 appendix E)
```

The note under T1-4.3 moves from the right end toward the middle by allowing several nodes per value. The missing rule is when two occurrences may share a node. The answer above gives it: when what follows them is the same, which in practice means that the counts of what followed them do not differ by more than chance explains. Methods that build a graph in this way from sample sequences work in both directions. One starts with every sample as its own chain and merges nodes; the other starts with one node per situation and splits a node when the histories that reach it continue differently [35; also U-Tree, T1-10].

### 5.2 Q2: are the current observation and the history enough to find all possible futures?

**Short answer.** The complete history is enough by definition. A shortened history is enough only if it is a sufficient summary, which means that nothing older than it changes what can follow. Finding "all possible futures" is limited by experience, not by history.

- **The complete history.** The agent has nothing but what it has observed and done. The distribution of what follows, given all of it and given the next actions, is the best prediction available, and the best way of acting can always be written as a function of the history [29, 40]. The history must include the agent's own actions and the rewards. The idea's text mentions observed events only.
- **Some history.** A context of the last `k` steps is enough exactly when the world, as the agent sees it, has a memory of at most `k` steps. In worlds 1 and 2 of T1-6 the current situation alone is enough. Where it is not, no fixed `k` works in general. Examples are a ghost seen long ago, and the chain of repeated `[1,1]` from the note under T1-4.3, where the agent has to know how many times it has waited. The summary that is always enough is the class of the history (5.1) or, when the class is not determined, the distribution over places described in 4.3.
- **All possible futures.** Three limits, none of them about history:
  - Futures are not a list with probabilities. They form a tree in which some branches are the agent's own decisions. Those are chosen, not predicted, and get no probability (4.1).
  - A base built from experience contains the futures that happened. A future that never followed this history is absent, and absent is not impossible (T1-4.10). New futures appear only by joining pieces of different samples, which assumes that what follows a piece depends on a limited context. That assumption is the folding of 5.1. It is knowledge the agent adds, not something read off the samples.
  - The more history is required to match, the fewer samples match. In the toy maze 3,000 random rounds contain about 139,000 ticks, and there are 16 million different histories of 10 steps. Past a few steps of exact matching the active set is empty or holds one sample (T1-3.5, T1-5.1). The usable context is the longest one that still has enough samples, with shorter ones as fallback (T1-8.5).

### 5.3 Q3: what is "the best"?

**Short answer.** The first action of the best way of acting, where a way of acting is valued by its expected utility.

```
Q(h, a) = Σ over o :  P(o | h, a) · ( r(h, a, o) + V(h a o) )      the world's step: weighted sum
V(h)    = max over a :  Q(h, a)                                     the agent's step: maximum
```

This is T1-3.1, with the sources given there. Four additions for T2:

- **What has to be fixed first.** Utilities must be numbers whose averages mean something, rewards must add along a sequence, and there must be a rule for where the sum ends: the end of the round, a discount, or a depth limit with a stored value at the cut.
- **Other meanings of "best" exist** and can be chosen deliberately: the best worst case, the highest probability of reaching the end cell, the first action that is good enough. Each of them is a property of a way of acting and of the distribution of outcomes it produces under the world's conditionals. None is a property of a single future.
- **With limited experience** the conditionals are not known, and "best" has to include what an action teaches. The exact definition treats the agent's uncertainty about the world as part of the situation and maximises expected utility over both [24]. It can be computed only in very small cases. The practical forms are an optimistic value for whatever has been tried little (T1-8.7), or acting on one plausible version of the world at a time [24]. Without one of them, doing the best with what the agent has means repeating what was tried first.
- **With limited computation** "best" means the best that can be computed before the deadline [25]: a look-ahead of limited depth that ends in stored values (T1-8.3).

## 6. The agent cycle

| Step | Problem | Change |
|---|---|---|
| 1. Observe and add to the history | The agent's last action and the reward are not mentioned. Several input values arrive in one tick. | One event per tick: the set of all input values (the note under T1-4.4), then the action taken and the reward received. |
| 2. Activate concrete nodes | Two states where three are needed; the node as unit; a restart at every tick (4.3). | Hypotheses "place in a sample" with weights; one step forward per tick; no evidence on what has not happened yet. |
| 3. Infer the possible futures | All futures cannot be listed (4.6). Only futures stored after this exact history are found (5.2). | Predict the next event from the weighted hypotheses, separately for each action. Expand further steps only as far as the look-ahead needs, with stored values at the cut. |
| 4. Select the best future | A future cannot be selected (4.2). | Compare the first actions by backed-up value. |
| 5. Execute, or wait for an observation | In the synchronous protocol every tick ends with one action. A future has no entry for an observation it did not contain. | Always output one value of `move`, `none` included (T1-5.5). The next tick starts from whatever was observed. |
| 6. Back to 1 | Nothing is stored and nothing new is tried. | Add the finished step to the base (counts, reward), update the values that depend on it, and give actions that were tried little a bonus (T1-8.3, T1-8.7). |

Steps 1 and 2 estimate where the agent is and steps 3 and 4 plan from there. That structure is sound [29]. The third component, learning, is missing: in T2 it is assumed to have happened already.

## 7. The practical restrictions

### 7.1 Limited experience

Doing the best with limited experience covers three different things.

- **Small counts.** A probability estimated from one sample is 1. Estimates need a prior or smoothing so that one experience does not become a certainty (T1-8.2, the term with α), and a decision should not rest on a difference that is within the noise.
- **Missing parts.** An action never tried after some history is not in the base. Under the cycle as written it can never be selected, so it is never tried (T1-5.5). The base stays where the first experiences put it.
- **Joining pieces.** A plan better than anything the agent has done exists in the base only as pieces of different samples. Using it requires the folding assumption of 5.1. The sequence models built on whole trajectories have the same difficulty, where it is called stitching [11].

Three meanings of "ideal" are involved and should be kept apart:

| The agent ... | Its best behaviour is ... | Name |
|---|---|---|
| knows the world's conditionals | the backup of 5.3 on them | optimal [22, 40] |
| has only its experience and a prior | the same backup, over the world and over its own uncertainty about the world | Bayes-optimal [24] |
| also has limited time | the best that its computation can reach | bounded-optimal [25] |

The idea's "ideal knowledge base" is the first row. The first restriction leads to the second row and the third restriction to the third. No row is obtained from the one above it by deleting entries.

### 7.2 A partial base that holds the most valuable knowledge

- **Removing outcomes changes what the others say.** Probabilities in the base are ratios of counts, and removing an outcome changes every ratio it took part in. Appendix B removes outcomes from the record of appendix A by four plausible rules: keep those with positive utility, keep the two most probable, keep the two with the largest `|P·U|`, keep the single most probable. Every rule removes the outcome in which the agent walked into the ghost. Afterwards `forward` has utility 8 with certainty, where its value is 0.
- **What "valuable" can mean.** Knowledge is valuable to the extent that it can change a decision. By that measure the rare bad outcome is among the most valuable entries, because it is what keeps the agent from a tempting action. Probability, utility and their product all rank it low.
- **Three ways to be partial without that bias:**

| Way | What is given up | Loss |
|---|---|---|
| Fold: merge histories with the same future (5.1) | nothing, if the classes are right | none; a wrong merge mixes different situations |
| Factor: store short pieces and assume that what follows a piece depends only on the piece (T1-8.1, T1-8.5) | dependence on anything older than the piece | set by the length of the piece; can be tested |
| Coarsen by value: keep a distinction only if the value of some action depends on it [30, 31, 32] | predictions that no decision uses | none for acting; the base no longer predicts everything |

All three change how outcomes are described. None removes some outcomes of a kind and keeps others. The manuscript has the first two in its own terms, as partial outcomes and as the factorized network, with the warning that a joint built from partial outcomes is an assumption (manuscript summary, section 4).

- **Forgetting.** If memory has to be freed, the safer candidates are whole regions the agent no longer reaches and old samples of contexts that have many newer ones. Thinning by utility or by probability is the unsafe kind.

### 7.3 Limited computation

- Stored values are the main saving, and they belong to the base (4.6).
- Abstract layers save time when an abstract step spans several concrete steps and carries a stored summary of where it ends and what it collects. Pruning by an abstract score is safe only with a bound (T1-5.3, T1-8.6).
- When the tree is too wide to expand, futures can be sampled and their values averaged, in place of listing them [23]. This is the workable form of step 3 of the cycle. Each sampled future has to be built step by step from the world's conditionals; the weighted hypotheses of 4.3 give the distribution of the next event for each action. A stored outcome cannot serve as a sampled future directly. It records what happened along the path that was taken, not what would have happened in the same round on another path, and the methods that solve sampled futures one by one need the latter (hindsight optimisation, T1-3.1).
- A result should be available at any moment: look ahead one step, then two, and use the last completed depth at the deadline (T1-8.3).
- Only the distribution of the next event, given where the agent is, is ever computed. This is the "local joint distribution" that the manuscript lists as future work (recommendation 5 of the article comparison). The full joint is never needed.

## 8. Proposed reformulation

### 8.1 Four levels

```
Level 0   the ideal      for every history h and action a:   P(o, r | h, a)      the world's conditionals
                         computed from it and stored:        Q(h, a), V(h)       by the backup of 5.3

Level 1   folded         nodes σ = classes of histories with the same future
                         P(σ′, r | σ, a),  Q(σ, a),  V(σ)                        the THEN graph, with cycles

Level 2   learned        counts n(σ, a, σ′) and reward sums taken from the samples; classes estimated from the samples;
                         a prior; an optimistic value where n(σ, a) is small

Level 3   bounded        values kept up to date between ticks; a look-ahead of limited depth at each tick; macro-steps
```

Level 0 has the properties that the original definition lacks. It covers every combination of actions by construction, because actions are inputs and have no probabilities. It is the same whatever the agent did in the past, and using it does not change it. It is defined for sequences of any length. "Best" is defined on it.

Each step down corresponds to one restriction in the idea:

| Step | Restriction in the idea | What is assumed | What is lost | How to measure the loss |
|---|---|---|---|---|
| 0 → 1 | Q1: unbounded sequences | histories in one class have the same future | nothing, if the assumption holds | compare predictions from the folded graph with predictions from matching the complete history, where there are data for the latter |
| 1 → 2 | limited experience; a partial base | the samples are representative; classes can be told apart from counts | accuracy, improving with the counts; untried actions are unknown | against the exact answer in worlds 1 to 3 (T1-9) |
| 2 → 3 | limited computation | values change little between ticks | depth of look-ahead | reward per round against level 2 run without a time limit |

### 8.2 The cycle on levels 2 and 3

```
1. Record     the tick's event: the set of input values, the action just taken, the reward
2. Locate     advance every hypothesis (a place in a sample, or a node of the folded graph) by one step;
              drop those that disagree with the event; if none is left, start again from everything that matches the event
3. Learn      add the finished step to the counts and reward sums; update the stored values that depend on it
4. Evaluate   for every action available now:  Q = Σ P(next | where the agent is, action) · ( reward + stored V(next) ),
              with a deeper look-ahead if time allows and a bonus where the counts are small
5. Act        output the action with the highest Q
```

### 8.3 Long samples and the folded graph together

The note under T1-4.2 keeps samples as long sequences and names the task: to combine all such samples. T1-8.1 proposed one transition per sample. With folding these are two views of the same data, and both can be kept.

- **Samples stay as recorded:** chains of occurrence nodes joined by THEN edges. This is the unfolded store. Nothing is lost, and any length of context can be counted later.
- **The folded graph is an index over them.** Every place in every sample is assigned to a node of the folded graph. Two consecutive places give one transition between their nodes, and the counts `n(σ, a, σ′)` are sums over the samples, weighted by the sample counts. Assigning a place to a node is a LINK from the occurrence to its class. The folded level is then an abstract layer in the existing sense, and its nodes are defined by what they summarise.
- **A utility given once per sample** becomes the reward of the sample's last step, and the backup carries it to the earlier steps. A cost per tick is a reward on every step.
- **Samples that follow each other are connected through the index.** The last place of one sample and the first place of the next are the same situation and get the same node, so a future can run from one sample into another.
- **Merging and splitting change only the index.** A wrong merge can be undone because the samples are still there.

This is close to what the Scala module already stores (edges indexed by sample IDs), with two additions: the place within the sample for each edge occurrence (T1-4.3), and the class of each place.

### 8.4 Changes to the order of work in T1-8.8

1. For worlds 1 and 2, write level 0 down by hand. It is small: the table of conditionals and the values computed from it. This is the exact answer that T1-8.8 asks for in step 1, and it makes "ideal knowledge base" a concrete file to test against.
2. Use one node per situation as the first folding. It is correct for worlds 1 and 2.
3. Add location by hypotheses (4.3) and test it by dropping the agent into a random cell.
4. Add the rule for splitting a node, and test it in world 3, where a ghost that was seen matters later, and in world 4.
5. Exploration and macro-steps as in T1-8.8.

## 9. Consistency with T1, its analysis and the notes

| Topic | T1, its analysis and the notes | T2 | Comment |
|---|---|---|---|
| Score of a plan | T1: `P(p)·U(p)`. Analysis: backed-up value. Notes: the problems are real. | Open (Q3), but still "select the best future". | T2 removes the formula and keeps the object it was applied to. 4.2, 5.3. |
| Habit in the probabilities | Note under T1-3.2: a real issue; perhaps a heuristic penalty. | The joint includes the actions. | Removed exactly by conditioning on the action. No heuristic. 4.1. |
| Sum over futures equals an average | Note under T1-3.5: needs thought. | Steps 3 and 4 compute it under reading R3. | It is the value of past behaviour. Measured in appendix E. 4.2. |
| Time | Note under T1-4.1: no time, only order. | No time. | Consistent, and compatible with folding. Activation still needs the place within a sample. 4.3. |
| Unit of a sample | Note under T1-4.2: the sequence up to a reward. | One outcome for each combination. | Needs outcomes that are alternatives; conflicts with a cost per tick. 4.4, 8.3. |
| Full joint | Manuscript: the outcomes that contain one value of every variable; computable only for factorized networks. | All outcomes with their probabilities. | A different object: the manuscript's outcome distribution. 4.4. |
| Repeated values | Note under T1-4.3: several nodes per value; the place in a repeated chain is unknown. | Q1: loops make the set of nodes infinite unless they are folded. | The same question from two sides. Answer in 5.1; the unknown place is a distribution, 4.3. |
| Events of one tick | Note under T1-4.4: one set of values per tick. | "Observed events". | Consistent. Make the set the unit of an event. Section 6. |
| Abstract layers | T1: part of the map, used for recognition and pruning. | A means of speeding up. | T2's view fits T1-4.8 and T1-8.6: the abstract level is derived from the concrete one. Folding gives it a definition. 5.1, 8.3. |
| Plan forest | T1: a separate structure kept in the nodes. | Futures are read from the active outcomes. | T2 is simpler. The hypotheses of 4.3 take the place of the past part of the forest. |
| Learning | Not described. | Not described; the base is given. | Add it to the cycle. Section 6. |
| Conditioning | Manuscript Formula 16 keeps outcomes unrelated to the evidence. | Keeps only outcomes that include the observed node. | A deliberate change to the manuscript; say so. 4.3. |

## 10. How to check

- **Habit test.** Record one world under two different habits, as in appendix A. The first action chosen must be the same for both records.
- **Coverage test.** Remove all samples in which some action was taken in some situation. The agent must treat that action as unknown there and try it, not avoid it for ever.
- **Selection test.** Remove outcomes by any rule and compare the conditional predictions before and after, as in appendix B. They should not move, or the change should be reported.
- **Folding test.** In worlds where the classes are known, predictions from the folded graph must equal predictions from matching the complete history, wherever the latter has data.
- **Location test.** Drop the agent into a random cell. The number of hypotheses should fall as it moves, and its choices should reach those of an agent that knows its position.
- The ladder of worlds, the baselines and the sensitivity checks of T1-9 apply unchanged.

## 11. Sources

Links were found by web search on 2026-11-18. For these I read the abstract or the excerpt the search returned; [6] was read in part. Entries and details marked "from memory" were not looked up. Check before citing.

**Decision theory**

1. Jeffrey (1965; 2nd ed. 1983), *The Logic of Decision*, University of Chicago Press. Record: <https://dc2.philarchive.org/rec/JEFTLO-7>
2. Joyce (1999), *The Foundations of Causal Decision Theory*, Cambridge University Press; chapter 4 on evidential decision theory: <https://www.cambridge.org/core/books/foundations-of-causal-decision-theory/evidential-decision-theory/3054CEE78727340EDDE1E981D874E6F2>. Joyce (2000), "Why we still need the logic of decision", *Philosophy of Science* 67: <https://www.cambridge.org/core/product/EE1652DD6C94DC277FA70E2D0DA1A899>. Gibbard & Harper (1978) and Lewis (1981) are the original papers on causal decision theory (from memory).
3. Savage (1954), *The Foundations of Statistics* (from memory). On small and large worlds: Binmore (2007), "Rational decisions in large worlds", <https://econpapers.repec.org/RePEc:adr:anecst:y:2007:i:86:p:25-41>; Binmore (2009), *Rational Decisions*, Princeton University Press, <https://press.princeton.edu/node/19888>
4. Spohn (1977), "Where Luce and Krantz do really generalize Savage's decision model", *Erkenntnis* (from memory). The debate: Rabinowicz (2002), "Does practical deliberation crowd out self-prediction?", <https://researchonline.lse.ac.uk/id/eprint/54490>; Levi's reply, <https://www.fil.lu.se/hommageawlodek/site/papper/LeviIsaac.pdf>
5. Gilboa & Schmeidler (1995), "Case-based decision theory", *Quarterly Journal of Economics* 110: <https://econpapers.repec.org/RePEc:oup:qjecon:v:110:y:1995:i:3:p:605-639.>; the book *A Theory of Case-Based Decisions* (2001) is from memory.

**Agents built on a joint model of actions and observations**

6. Wyeth & Hutter (2025), "Formalizing embeddedness failures in universal artificial intelligence": <https://arxiv.org/html/2505.17882v1>
7. Chen et al. (2021), "Decision Transformer: reinforcement learning via sequence modeling", NeurIPS: <https://proceedings.neurips.cc/paper/2021/hash/7f489f642a0ddb10272b5c31057f0663-Abstract.html>
8. Janner, Li & Levine (2021), "Offline reinforcement learning as one big sequence modeling problem": <https://arxiv.org/abs/2106.02039>
9. Schmidhuber (2019), "Reinforcement learning upside down: don't predict rewards, just map them to actions": <https://arxiv.org/abs/1912.02875>; Srivastava et al. (2019): <https://arxiv.org/abs/1912.02877>
10. Paster, McIlraith & Ba (2022), "You can't count on luck: why decision transformers and RvS fail in stochastic environments", NeurIPS: <https://arxiv.org/abs/2205.15967>
11. Yang, Schuurmans, Abbeel & Nachum (2022), "Dichotomy of control: separating what you can control from what you cannot": <https://arxiv.org/abs/2210.13435>
12. Brandfonbrener, Bietti, Buckman, Laroche & Bruna (2022), "When does return-conditioned supervised learning work for offline reinforcement learning?", NeurIPS: <https://arxiv.org/abs/2206.01079>
13. Ortega et al. (2021), "Shaking the foundations: delusions in sequence models for interaction and control": <https://arxiv.org/abs/2110.10819>

**Planning as inference; decisions by probabilistic inference**

14. Attias (2003), "Planning by probabilistic inference": <https://proceedings.mlr.press/r4/attias03a.html>. Toussaint & Storkey (2006), "Probabilistic inference for solving discrete and continuous state Markov decision processes": <https://argmin.lis.tu-berlin.de/papers/06-toussaint-ICML>. Botvinick & Toussaint (2012), "Planning as inference", *Trends in Cognitive Sciences*: <https://argmin.lis.tu-berlin.de/papers/12-botvinick-TICS.pdf>
15. Levine (2018), "Reinforcement learning and control as probabilistic inference: tutorial and review": <https://arxiv.org/abs/1805.00909>
16. Friston, FitzGerald, Rigoli, Schwartenbeck & Pezzulo (2017), "Active inference: a process theory", *Neural Computation* 29: <https://ueaeprints.uea.ac.uk/id/eprint/61907/>. That its model contains the agent's own policies and preferred outcomes is from memory.
17. Cooper (1988), "A method for using belief networks as influence diagrams": <https://mlanthology.org/uai/1988/cooper1988uai-method/>. Shachter & Peot (1992), "Decision making using probabilistic inference methods": <https://arxiv.org/abs/1303.5428>. The details of how decision variables are treated are from memory.

**What recorded experience says about actions**

18. Pearl & Robins (1995), "Probabilistic evaluation of sequential plans from causal models with hidden variables", UAI: <https://arxiv.org/abs/1302.4977>. Pearl (2009), *Causality*, 2nd ed., chapter 4, "Actions, plans, and direct effects": <https://www.cambridge.org/core/product/identifier/9780511803161%23C4/type/BOOK_PART>
19. Ortega & Braun (2010), "A minimum relative entropy principle for learning and acting", *Journal of Artificial Intelligence Research* 38: <https://jair.org/index.php/jair/article/view/10659>
20. Kramer (1998), "Directed information for channels with feedback" (thesis), and Massey (1990), "Causality, feedback and directed information", both from memory. The definitions and the chain rule are restated in "Interpretations of directed information in portfolio theory, data compression, and hypothesis testing" (Permuter, Kim & Weissman; authors from memory): <https://arxiv.org/abs/0912.4872>
21. Precup, Sutton & Singh (2000), "Eligibility traces for off-policy policy evaluation", ICML: <https://mlanthology.org/icml/2000/precup2000icml-eligibility/>

**The ideal agent; limited experience; limited computation**

22. Hutter (2005), *Universal Artificial Intelligence*, Springer (from memory). Short version: Hutter, "Universal sequential decisions in unknown environments": <https://arxiv.org/abs/cs/0306091>
23. Veness, Ng, Hutter, Uther & Silver (2011), "A Monte-Carlo AIXI approximation", *Journal of Artificial Intelligence Research* 40: <https://arxiv.org/abs/0909.0801>
24. Guez, Silver & Dayan (2012), "Efficient Bayes-adaptive reinforcement learning using sample-based search", NeurIPS: <https://arxiv.org/abs/1205.3109>. Duff (2002), thesis on Bayes-adaptive Markov decision processes; Strens (2000) and Osband, Russo & Van Roy (2013) on acting on one sampled version of the world (all three from memory).
25. Russell & Subramanian (1995), "Provably bounded-optimal agents", *Journal of Artificial Intelligence Research* 2: <https://arxiv.org/abs/cs/9505103>. Gershman, Horvitz & Tenenbaum (2015), "Computational rationality", *Science* 349: <https://erichorvitz.com/computational_rationality_science_349_6245.htm>
26. Papadimitriou & Tsitsiklis (1987), "The complexity of Markov decision processes", *Mathematics of Operations Research* 12: <https://cir.nii.ac.jp/crid/1360574095180323840>. Madani, Hanks & Condon (1999), "On the undecidability of probabilistic planning and infinite-horizon partially observable Markov decision problems", AAAI: <https://mlanthology.org/aaai/1999/madani1999aaai-undecidability>

**Histories, futures and folding**

27. Singh, James & Rudary (2004), "Predictive state representations: a new theory for modeling dynamical systems", UAI: <https://web.eecs.umich.edu/~baveja/Papers/uai2004psr.pdf>. Littman, Sutton & Singh (2001), "Predictive representations of state" (from memory).
28. Shalizi & Crutchfield (2001), "Computational mechanics: pattern and prediction, structure and simplicity", *Journal of Statistical Physics* 104: <https://arxiv.org/abs/cond-mat/9907176>. Barnett & Crutchfield (2015), "Computational mechanics of input-output processes: structured transformations and the ε-transducer": <https://arxiv.org/abs/1412.2690>
29. Kaelbling, Littman & Cassandra (1998), "Planning and acting in partially observable stochastic domains", *Artificial Intelligence* 101; technical report version: <https://cs.brown.edu/research/pubs/techreports/reports/CS-96-08.html>
30. Hutter (2009), "Feature reinforcement learning: Part I. Unstructured MDPs": <https://arxiv.org/abs/0906.1713>
31. Givan, Dean & Greig (2003), "Equivalence notions and model minimization in Markov decision processes", *Artificial Intelligence* 147, doi:10.1016/S0004-3702(02)00376-4; earlier version, Dean & Givan (1997): <https://mlanthology.org/aaai/1997/dean1997aaai-model/>. Li, Walsh & Littman (2006), "Towards a unified theory of state abstraction for MDPs" (from memory).
32. Grimm, Barreto, Singh & Silver (2020), "The value equivalence principle for model-based reinforcement learning", NeurIPS: <https://arxiv.org/abs/2011.03506>
33. Smith & Anderson (2008), "Conditional independence and chain event graphs" (summary 28 of the article comparison). Barclay, Collazo, Smith, Thwaites & Nicholson (2015), "The dynamic chain event graph", *Electronic Journal of Statistics* 9: <https://projecteuclid.org/euclid.ejs/1442840119>. Collazo & Smith (2018), "An N time-slice dynamic chain event graph": <https://arxiv.org/abs/1808.05726>. Collazo, Görgen & Smith (2018), *Chain Event Graphs*, CRC Press (from memory).
34. Thwaites & Smith (2017), "A new method for tackling asymmetric decision problems", *International Journal of Approximate Reasoning* 88: <https://arxiv.org/abs/1510.00186>
35. Merging: Stolcke & Omohundro (1993), "Hidden Markov model induction by Bayesian model merging", NeurIPS: <https://papers.neurips.cc/paper/1992/hash/5c04925674920eb58467fb52ce4ef728-Abstract.html>. Splitting: Shalizi, Shalizi & Crutchfield (2002), "An algorithm for pattern discovery in time series": <https://arxiv.org/abs/cs/0210025>
36. McCallum (1995), "Instance-based state identification for reinforcement learning", NeurIPS 7: <https://papers.neurips.cc/paper/1994/hash/d2ed45a52bc0edfa11c2064e9edee8bf-Abstract.html>
37. Blundell et al. (2016), "Model-free episodic control" (from memory).
38. The Ionescu-Tulcea extension theorem: <https://en.wikipedia.org/wiki/Ionescu-Tulcea_theorem>; lecture notes by Shalizi, "Building processes by conditioning": <https://www.stat.cmu.edu/~cshalizi/754/notes/lecture-03.pdf>

**Textbooks**

39. Sutton & Barto (2018), *Reinforcement Learning: An Introduction*, 2nd ed.; policy improvement (chapter 4) and Monte Carlo methods (chapter 5): <https://mitpressbookstore.mit.edu/book/9780262039246>
40. Puterman (1994), *Markov Decision Processes*; Bertsekas & Shreve (1978), *Stochastic Optimal Control: The Discrete-Time Case* (both from memory).
41. Russell & Norvig, *Artificial Intelligence: A Modern Approach*, chapters on utilities and decision networks; Koller & Friedman (2009), *Probabilistic Graphical Models*, chapters on decisions and influence diagrams (both from memory).
42. Thrun, Burgard & Fox (2005), *Probabilistic Robotics*; Bayes filters and Markov localisation (from memory).

---

## Appendix: worked examples

A to D were computed with exact fractions. E is a simulation.

**A. One world recorded under two habits.** Utility is +10 at the end cell, −10 for meeting a ghost, −1 per step. At a junction, `right` is a safe corridor of 6 steps. `up` leads to a cell from which the ghost cell is visible; there the agent sees a ghost (probability 0.4) or none and chooses `forward` or `back`. In world W1 that cell is 1 step from the junction, in W2 it is 3 steps.

```
junction (agent chooses)
├─ right ............................................... U = 4
└─ up, then the agent sees
    ├─ no ghost (0.6) and chooses
    │   ├─ forward ..................................... W1: U = 8       W2: U = 6
    │   └─ back, then right ............................ W1: U = 2       W2: U = −2
    └─ ghost (0.4) and chooses
        ├─ forward ..................................... W1: U = −12     W2: U = −14
        └─ back, then right ............................ W1: U = 2       W2: U = −2
```

The stored outcomes were produced by a habit: without a ghost always `forward`; with a ghost `forward` in 10% of the cases (careful) or in 50% (careless). For W1 under the careful habit the stored outcomes after `up` are: no ghost and forward 0.60, ghost and forward 0.04, ghost and back 0.36.

| World | Habit | Average `U` of the stored outcomes with `up, forward` (R4) | Average `U` of the stored outcomes with `up` (R3) | Value of `up` with the best choice after it (R5) | `right` | Correct first action | R4 chooses | R3 chooses |
|---|---|---|---|---|---|---|---|---|
| W1 | careful | 6.75 | 5.04 | 5.6 | 4 | up | up | up |
| W1 | careless | 3.00 | 2.80 | 5.6 | 4 | up | right | right |
| W2 | careful | 4.75 | 2.32 | 2.8 | 4 | right | up | right |
| W2 | careless | 1.00 | 0.40 | 2.8 | 4 | right | right | right |

- R5 does not depend on the habit and is right in all four rows.
- R4 is wrong in two rows and R3 in one. For the same world both change their choice with the habit (W1).
- From the stored outcomes, `P(no ghost | up, forward)` is 15/16 under the careful habit and 3/4 under the careless one. In the world it is 3/5.
- Executing `up, forward` whatever is seen is worth 0 in W1 and −2 in W2.

**B. Removing outcomes.** The record of W1 under the careful habit, reduced by different rules.

| Outcomes kept | `P(ghost given up)` | Average `U` of the kept outcomes with `up, forward` |
|---|---|---|
| all three | 0.400 | 6.75 |
| those with positive utility | 0.375 | 8 |
| the two most probable | 0.375 | 8 |
| the two with the largest absolute `P·U` | 0.375 | 8 |
| the single most probable | 0 | 8 |

In the world, `P(ghost given up)` is 0.4 and `up, forward` is worth 0. All four rules drop the same outcome first: ghost and forward.

**C. The tree of histories and the folded graph.** The toy maze of T1 appendix H. A situation is the cell, the direction of the last move and the object in front. Histories are counted from the start cell; a history is a sequence of actions and observations that can occur.

| | Without ghosts | With ghosts |
|---|---|---|
| Folded graph: situations | 53 | 55 |
| Folded graph: transitions | 265 | 292 |
| Histories of exactly 3 steps | 125 | 138 |
| Histories of exactly 5 steps | 3,125 | 3,918 |
| Histories of exactly 10 steps | 9.75·10⁶ | 1.62·10⁷ |
| Histories of exactly 20 steps | 9.24·10¹³ | 2.57·10¹⁴ |
| Histories of exactly 60 steps (one round) | 6.43·10⁴¹ | 1.36·10⁴³ |

The stored experience of appendix E, 3,000 random rounds, has about 139,000 ticks.

**D. The place in a repeated chain as a distribution.** One stored sample, the chain from the note under T1-4.3 continued by one step: `[1,1] → none → [1,1] → none → [1,1] → none → [1,1] → up → [1,2]`. The agent is put somewhere into it and does not know where.

| What the agent has observed | Places still possible, with weights | Probability that the next action in the sample is `up` |
|---|---|---|
| `[1,1]` | 1, 2, 3, 4, each 1/4 | 1/4 |
| then `none`, `[1,1]` | 2, 3, 4, each 1/3 | 1/3 |
| then `none`, `[1,1]` again | 3, 4, each 1/2 | 1/2 |
| then `none`, `[1,1]` again | 4 | 1 |

**E. Toy simulation of two readings.** Python, written for this analysis; it reuses the world of T1 appendix H and does not use the Scala code.

Setup:

- The maze, the rewards and the rules of T1 appendix H: −1 per tick, +10 on reaching the end, −10 for moving into the ghost cell while a ghost is there; a ghost is present with probability 0.3 at each tick, independently; a round is cut after 60 ticks.
- Stored outcomes: 3,000 complete rounds from one of three behaviours. *Random:* uniformly random moves. *Habit:* follow the detour, with 30% random moves. *Careful:* the best move, with 30% random moves.
- The situation (cell, direction of the last move, object in front) is a sufficient summary of the history in this world, apart from the time left in the round. The active outcomes at a tick are therefore all stored places with the same situation. This is the most favourable case for R2 and R3: the most data per context and no shortened history.
- *R2:* for each action, the highest utility collected from that place to the end of the round among the active outcomes; the action with the highest is taken, ties at random. *R3:* the same with the average in place of the highest. *Backed-up values:* T1-8.2 on the transition counts of the same rounds.
- Behaviour is then fixed and measured over 2,000 rounds. Each row was repeated with ten independent sets of stored rounds.

Mean reward per round. The best possible behaviour scores 3.57.

| Stored rounds from | That behaviour itself scores | R2: best future seen | R3: best average by first action | Backed-up values |
|---|---|---|---|---|
| random behaviour | −47.86 | 2.22; meets a ghost in 7.6% of rounds | −1.10; meets a ghost in 30.0% of rounds | 3.58 |
| habit | −4.96 | 1.43; meets a ghost in 5.0% of rounds | 0.00; takes the detour in 10 of 10 repetitions | 3.58 |
| careful behaviour | −0.85 | 2.66; meets a ghost in 5.8% of rounds | 3.56 | 3.58 |

What happens:

- **R3, random rounds.** Facing a visible ghost, the stored averages in one set of rounds are −11.0 for moving into it and between −24 and −28 for every other action, because random behaviour usually wandered until the round was cut. The rule moves into the ghost every time it sees one, which is 30% of rounds. Backed-up values on the same counts give 4.5 for waiting and −11 for moving in.
- **R3, habit rounds.** From the start cell the detour has the highest average (−3.9, against −14.2 for the corridor), because after entering the corridor the past behaviour moved at random. The rule keeps the habit.
- **R3, careful rounds.** The past behaviour was close to the best, so "this action, then as before" is close to the best.
- **R3 overall.** It improved on the behaviour that produced its rounds in all three rows, and it came close to the best only where that behaviour was already near it.
- **R2.** Facing a visible ghost, the best outcome ever seen after turning aside is as good as after waiting, since in both cases some stored round got through. After turning aside the agent no longer sees the ghost cell, and from there the best future seen is to step in. The rate of ghost contacts is about that of the highest `P·U` chain in T1 appendix H (7.2%).

Limits of this check: a toy world; one implementation of each reading; a world in which the situation is a sufficient summary, except for the 60-tick limit, which the situation does not contain (R3 on random rounds gave the same result with a limit of 600 ticks, in a smaller run); stored rounds that covered every situation; behaviour fixed after the rounds were stored. A third reading, the best average by chain of the next `L` actions (R4), was also run. Its results changed strongly with `L` and with the number of samples required per chain (between −49 and 2 for the same random rounds, in a smaller run), so it is not in the table. What R4 does exactly is shown in appendix A.
