  # Analysis of the initial inference and planning idea

- **Analysed:** `WORK/ANALYSIS/01 - Initial Idea.md` (agent world, knowledge base structure, synchronous inference and planning, open questions Q1 to Q9)
- **Read against:** the manuscript (`ARTICLES/01 Directed Probabilistic Graphical Model.pdf`), the article comparison (`WORK/ARTICLES_SUMMARY/00 Index and combined recommendations.md`) and the Scala module as described in `WORK/CODE_SUMMARY/02 pe-planner-mpi Scala Pekko codebase - project context.md`
- **Written:** 2026-11-16
- **How far each kind of claim was checked:**
  - The numeric examples in the appendix were computed with a script using exact fractions.
  - Statements about the Scala code come from reading the source on 2026-11-14. Nothing was compiled or run.
  - Section 8 is a proposal built from standard methods. It has not been implemented in the Scala code. Its core computation (8.2) was tried in a small Python simulation of a toy maze, together with one reading of the initial idea's rule (appendix H).
  - The references in section 10 are from memory.
  - The sources listed at the end of section 3.1 were looked up on 2026-11-17: the links come from a web search, chapter numbers and the entries marked so are from memory.

Symbols: the idea uses N for three different things. Here `k` is the number of past steps used as context, `H` is how many steps ahead the agent looks, and `B` is how many candidates a search keeps.

---

## 1. Summary

The overall shape of the idea is reasonable: learn from stored experience, recognise the current situation, look ahead, act, repeat every step. The two-dimensional map (LINK for abstraction, THEN for time) and the tick phases already in the code fit it. The architecture can stay. What has to change is the quantity that is computed and the definitions underneath it.

The five most important problems:

1. **The score `P(p)·U(p)` of a single plan does not measure how good an action is.** Choosing the plan with the highest product picks the wrong action in simple cases (appendix A, B, D), and the choice changes when a constant is added to all utilities (appendix C).
2. **`P(p)` mixes what the world does with what the agent used to do.** Past habits enter as probabilities, so the agent prefers what it did most often, not what works best, and each repetition strengthens the habit.
3. **Probabilities of sequences are not yet well defined.** Node semantics has no time, there is no fixed rule for what one sample is, and a sample stored as a set of edges forgets the order of events (appendix E).
4. **The hierarchy is used to prune, but nothing makes the pruning safe.** Keeping the best abstract plans and refining only those can discard the best concrete plan, and the algorithm has no way back.
5. **"Posterior higher than prior" does not select the plans worth evaluating.** It keeps unlikely plans, drops the most likely one, and never proposes an action the agent has not habitually taken.

In a toy simulation of the maze (appendix H), the rule "take the plan with the highest `P·U`" stepped into ghosts in 8 of 10 repetitions, never reached the end cell once the same constant was subtracted from the result of every round, and stayed on a detour when past experience favoured it. The computation proposed below matched the best possible behaviour, within sampling noise, in every one of those settings.

Main recommendation: keep samples, counts, the map and actor message passing. Replace the plan score by expected utility, computed by backups in which the agent's own steps take a maximum and the world's steps take a probability-weighted sum. Estimate the probabilities as conditional counts over a fixed sample unit (one transition per sample to start with). Keep the resulting values on the map and update them when counts change, so that a tick needs only recognition and a shallow look-ahead. Section 8 gives the details and an order of work; section 7 answers Q1 to Q9.

## 2. What is sound and should be kept

- Stored samples with counts as the only source of knowledge, and inference by restricting to the samples consistent with the evidence. This is the manuscript's conditioning; it is simple and local.
- Replanning at every step, which limits the damage of any single wrong prediction.
- Dividing a plan into past (context), present and future, and holding plan steps inside the node actors.
- Using a hierarchy to keep the search short. The motivation is right; the weak point is how it is applied (5.3).
- Starting with a synchronous world.
- The step states already in the code (Occurred, Active, Next, Planned). They match incremental recognition of a sequence in progress, which is what the context needs (8.5).

## 3. The decision rule

These are the critical points: with perfect data and unlimited computation the rule would still choose wrong actions.

### 3.1 The product for one plan is one term of a sum

**The definition.** The value of an action is defined over everything that can follow it:

```
Q(h, a) = Σ over responses o :  P(o | h, a) · ( r(h, a, o) + V(h, a, o) )     world responds: weighted sum
V(h)    = max over actions a :  Q(h, a)                                        agent chooses: maximum
```

Here `h` is the history so far, `r` the utility received on that step and `V(h, a, o)` the value of continuing from the history extended by `a` and `o`. At the last step looked at, `V` is 0 (or an estimate).

These two lines are the standard definition of the best action under uncertainty, and they appear under several names (sources at the end of this section):

- *Maximum expected utility.* An agent with consistent preferences behaves as if it maximised the probability-weighted average of utility [1, 2].
- *Decision tree, expectimax.* The future is drawn as a tree with two kinds of nodes. At a decision node the agent picks a branch, so the node takes the maximum of its children. At a chance node the world picks a branch, so the node takes the probability-weighted average of its children. The tree is evaluated from the leaves back to the root [2, 3, 4].
- *Bellman optimality equation.* The same two lines written for states of a Markov decision process instead of histories [5, 6]. Written over histories of actions and observations, as here, they are what the planners in section 10 approximate (Silver & Veness; Veness et al.).

The two kinds of nodes are different for one reason: the agent controls `a` and does not control `o`.

**Written out for several steps.** Substituting the second line into the first, for two steps ahead and with the future written as `p = (a1, o1, a2, o2)`:

```
V(h) = max a1 · Σ o1 · P(o1 | h, a1) · max a2 · Σ o2 · P(o2 | h a1 o1, a2) · ( r1 + r2 )
```

Maximum and sum alternate. The second action is chosen after `o1` is known, so it can be different for each `o1`. What is chosen is therefore not a chain of actions but a rule `π` that gives an action for every history that can occur (a policy, or contingent plan; in the tree it is a subtree with one branch at each decision node and all branches at each chance node). Its value is

```
V_π(h) = Σ over all futures p that π can produce :  W(p) · U(p)        V(h) = max over π :  V_π(h)

W(p) = Π over steps t :  P(o_t | h_t, a_t)     product of the world's response probabilities only
U(p) = Σ over steps t :  r_t                   total utility of the future
```

**Where `P(p)·U(p)` sits in this.** The idea computes the probability of a plan from all stored transitions, the agent's own included, so

```
P(p) = A(p) · W(p)        A(p) = Π over steps t :  P(a_t | h_t)     how often the agent took these actions
P(p) · U(p) = A(p) · W(p) · U(p)
```

Compared with `V_π(h)` the rule differs in three ways:

1. *One term.* `W(p)·U(p)` is one term of the sum for the policies that can produce `p`. The other terms, which are the other responses of the world to the same actions, are left out.
2. *Maximum where a sum belongs.* Taking the best `p` over all plans replaces every `Σ o` in the tree by `max o`. The tree becomes max over `a`, max over `o`, max over `a`, and so on: the rule selects the world's responses together with the agent's actions. A chain of actions has no answer for the responses it did not select.
3. *The factor `A(p)`.* It does not occur in the definition at all. Section 3.2 is about it.

The rule and the definition agree when every sum has a single term, which means the world is deterministic, and `A(p)` is the same for all plans. With chance in the world they differ in both directions:

- **Optimism.** The largest term can be larger than the sum, because the bad outcomes of the same action are ignored. In the toy maze this makes "wait for the ghost to leave" and "step in without looking" score the same (appendix H).
- **Fragmentation.** The largest term can be smaller than the sum. An action whose good outcomes are spread over many futures loses to an action with one concentrated good future. In appendix D the best single terms `W·U` are 0.09 for A and 0.5 for B, and the sums are 0.9 for A and −4.5 for B.

**Example** (appendix B). At a junction, `up` is a 2-step corridor where a ghost appears with probability 0.4, and `right` is a safe 6-step corridor. Utility is +10 at the end cell, −10 for meeting a ghost, −1 per step. In the stored experience the agent went up 80% of the time.

As a tree:

```
junction (agent chooses: max) ............................ V = max(0.4, 4) = 4, action right
├─ up (world responds: weighted sum) ..................... Q = 0.6·8 + 0.4·(−11) = 4.8 − 4.4 = 0.4
│   ├─ no ghost, probability 0.6 ......................... U = 8
│   └─ ghost,    probability 0.4 ......................... U = −11
└─ right (one response) .................................. Q = 1·4 = 4
    └─ safe,     probability 1 ........................... U = 4
```

The same futures, scored one by one:

| Plan p | A(p) habit | W(p) world | U(p) | W·U term of the sum | P(p)·U(p) = A·W·U |
|---|---|---|---|---|---|
| up, no ghost | 0.8 | 0.6 | 8 | 4.8 | 3.84 |
| up, ghost | 0.8 | 0.4 | −11 | −4.4 | −3.52 |
| right | 0.2 | 1 | 4 | 4 | 0.80 |

The highest product belongs to "up, no ghost", so the agent goes up. Expected utility says `right`, by 4 against 0.4. Removing the habit factor is not enough: the largest single term `W·U` is still "up, no ghost" (4.8 against 4). Only adding the two `up` terms (4.8 − 4.4 = 0.4) gives the right comparison.

**The same mistake in the literature.** Three lines of work describe it, each from a different side:

- *Planning for one assumed outcome (determinization).* FF-Replan turns a probabilistic planning problem into a deterministic one, either by keeping only the most likely outcome of each action or by letting the planner pick any outcome, plans a single chain, and plans again when the world does something else [8]. It is fast and did well in competitions, and it fails in a known class of problems: Little & Thiébaux call a problem "probabilistically interesting" when a planner that fixes the outcomes loses information it needs, typically when a short risky route competes with a longer safe one and some outcomes cannot be undone [9, 10, 11]. The junction above and the maze with ghosts are of this kind. `P(p)·U(p)` is a determinization in which outcomes are picked by the planner and weighted by their probability.
- *Actions inferred as variables (control as inference).* If "the result was good" is treated as evidence and the most probable or the posterior trajectory is inferred, the inference is exact for deterministic dynamics. With chance, the posterior also changes the world's response probabilities toward the lucky ones, and the resulting behaviour is risk-seeking; the fix is to hold the world's probabilities fixed and infer only the actions [7]. This is the closest published description of the idea's rule, because the rule is an inference over a joint of actions and responses.
- *Most probable single assignment against a sum.* In graphical-model terms, choosing the best single future is a max-product (most probable explanation) query, where the decision problem needs a sum over the chance variables inside a maximum over the decision variables (the maximum expected utility query in influence diagrams, related to marginal MAP) [12]. The answers of the two queries can differ for the same reason the most probable full assignment can differ from the most probable value of one variable.

A middle way also exists: sample several complete futures, solve each as a deterministic problem and average the results per first action (hindsight optimization) [13]. It averages over the world's responses, so it removes fragmentation and most of the optimism, but each sampled future is still solved as if it were known in advance, so it does not value waiting or looking.

**Sources for this section.** Links were found by web search on 2026-11-17. Chapter and section numbers are from memory and differ between editions; check before citing.

1. von Neumann & Morgenstern (1944), *Theory of Games and Economic Behavior*. The expected utility theorem: consistent preferences over uncertain outcomes can be represented by the expectation of a utility. From memory, no link.
2. Russell & Norvig, *Artificial Intelligence: A Modern Approach*. The maximum expected utility principle and decision networks (chapter "Making Simple Decisions"), chance nodes in game trees (chapter on adversarial search), the Bellman equation (chapter "Making Complex Decisions"). From memory, no link.
3. Raiffa (1968), *Decision Analysis: Introductory Lectures on Choices under Uncertainty*. Evaluating a decision tree from the leaves ("averaging out and folding back"). From memory, no link.
4. Lecture slides on expectimax search and maximum expected utility, based on Russell & Norvig and the Berkeley CS188 course. They use Pacman with randomly moving ghosts as the example. University of Washington CSE 473: <https://courses.cs.washington.edu/courses/cse473/18sp/slides/07-expectimax.pdf>; University of Texas CS 343: <https://rpl.cs.utexas.edu/cs343_spring2022/slides/lecture_8_utilities.pdf>
5. Bellman (1957), *Dynamic Programming*. The principle of optimality and the recursive equation. From memory, no link.
6. Sutton & Barto (2018), *Reinforcement Learning: An Introduction*, 2nd edition, chapter 3 (finite Markov decision processes; optimal value functions and the Bellman optimality equations). Publisher page: <https://mitpressbookstore.mit.edu/book/9780262039246>; a PDF copy: <https://people.engr.tamu.edu/guni/csce421/files/RLbook2018.pdf>
7. Levine (2018), "Reinforcement Learning and Control as Probabilistic Inference: Tutorial and Review". <https://arxiv.org/abs/1805.00909>. The abstract states the exact / variational split between deterministic and stochastic dynamics; the risk-seeking discussion is in the part on variational inference and stochastic dynamics (from memory).
8. Yoon, Fern & Givan (2007), "FF-Replan: A Baseline for Probabilistic Planning", ICAPS. No link found.
9. Little & Thiébaux (2007), "Probabilistic Planning vs Replanning", ICAPS workshop. <https://digitalcollections.anu.edu.au/handle/1885/49520>
10. An informal explanation of [9] with small examples: <https://treszkai.github.io/2018/05/28/probabilistically-interesting>
11. Pineda & Zilberstein (2017), "Generalizing the Role of Determinization in Probabilistic Planning". <https://arxiv.org/abs/1705.07381>. Describes FF-Replan, why it fails when it ignores uncertainty, and when a well-chosen determinization is still enough.
12. Koller & Friedman (2009), *Probabilistic Graphical Models*, the chapters on MAP inference and on utilities, decisions and influence diagrams. From memory, no link.
13. Yoon, Fern, Givan & Kambhampati (2008), "Probabilistic Planning via Determinization in Hindsight", AAAI. A copy: <https://typeset.io/pdf/probabilistic-planning-via-determinization-in-hindsight-w44zlsaxnp.pdf>

_(!) Interesting idea, worth to try_

### 3.2 `P(p)` includes the agent's own past choices

`P(ω)` counts how often a sample occurred, and a sample contains the agent's actions. So `P(p)` is (how often I chose these actions) × (how the world responded). The first factor is habit, not knowledge about the world.

Example without any chance (appendix A). The long route (6 steps, U = 4) was taken 99 times of 100, the short route (2 steps, U = 8) once. The products are 3.96 and 0.08, so the agent takes the long route. Each time it does, `P` of the long route grows.

Summing by first action does not remove the factor: the sum of `P·U` over all stored plans that start with action `a` equals `P(a | h)` times the average utility that followed `a`. The habit term `P(a | h)` has to be divided out. In appendix B, with a 95/5 habit, the sum still prefers `up` (0.38 against 0.20).

One caution for later: conditioning on an action equals doing it only if the context used for conditioning includes what drove the past choice. When the context is shortened (8.5), the past choice may have depended on something no longer in it. This is the seeing-versus-doing distinction from summary 04 of the article comparison.

_(!) This is a real issue. As workaround an heuristic to penalize habit can be used? But this question need to be researched further._

### 3.3 The score depends on where zero utility is

Ranking by expected utility does not change when a constant is added to all utilities. Ranking by `P·U` does. In appendix C, 20 is subtracted from every utility. The preferences are the same, but the best single product moves from `up` to `right`. With negative utilities the product is closest to zero when the probability is smallest, so a plan almost never taken with U = −100 and P = 0.001 scores −0.1 and beats everything. A cost per step, which is the natural way to say "minimum number of steps", makes utilities negative.

_(!) Also is a real issue._
### 3.4 Chains of different length cannot be compared

The probability of one specific chain shrinks with every step, so longer plans score lower for that reason alone. The statement in the idea that a longer future gives a more accurate `P(p)` and `U(p)` holds for a backed-up value (a deeper tree of sums and maxima). It does not hold for one chain. The points below give the details.

**How fast the product shrinks.** `P(p)` is a product of one factor per step, and every factor is at most 1. If a step has probability `q` on average, a chain of `n` steps has probability about `qⁿ`:

| Steps n | q = 0.9 | q = 0.8 | q = 0.5 |
|---|---|---|---|
| 2 | 0.81 | 0.64 | 0.25 |
| 6 | 0.53 | 0.26 | 0.016 |
| 10 | 0.35 | 0.11 | 0.001 |
| 20 | 0.12 | 0.012 | 0.000001 |

`U(p)` is a sum of rewards, so it grows at most in proportion to `n`. A quantity that grows like `n` multiplied by one that falls like `qⁿ` goes to zero. For long enough chains the score is decided by the length and not by where the chain leads.

**The direction of the bias depends on the sign of utility.** With positive utilities a product near zero is bad, so short chains win. With negative utilities (a cost per step, 3.3) a product near zero is the best available, so long and rarely seen chains win. Neither says anything about the route.

**Example.** A world without chance. At every cell the agent has two moves and took each equally often. A small reward (+3) is 2 steps away, a large one (+10) is 6 steps away, each step costs 1.

| Plan | Steps | P(p) | U(p) | P(p)·U(p) | Value if chosen |
|---|---|---|---|---|---|
| to the small reward | 2 | 0.5² = 0.25 | 1 | 0.25 | 1 |
| to the large reward | 6 | 0.5⁶ ≈ 0.016 | 4 | 0.0625 | 4 |

The rule goes to the small reward. Nothing is uncertain here and the habit is even; the only difference between the two rows that the product reacts to is four extra steps. Appendix A shows the opposite case, where a strong habit makes the long route win. The two effects, habit and length, are both carried by `P(p)` and cannot be told apart in the score.

**A short chain is a set of futures; a long chain is one of its members.** The probability of a chain of 3 steps equals the sum of the probabilities of all chains of 6 steps that begin with it. Chains of the same length divide the possible futures into separate parts, and their probabilities add up to 1. Chains of different length overlap or contain each other, so their probabilities do not refer to the same division, and "which is larger" has no meaning. This matters in three places in the idea:

- *Plans that end at different times.* A plan that reaches the end cell in 4 steps and one that reaches it in 9.
- *Unfinished against finished plans.* When the search stops at a fixed number of steps, some chains have reached the end and others have not. An unfinished chain has a larger `P` (it has not been split further yet) and a `U` that lacks whatever comes later.
- *The same route at different levels of detail.* Described with 2 abstract steps a route gets one probability, described with 6 concrete steps a smaller one. In the layer-by-layer refinement the score of a plan therefore drops each time it is refined, and a candidate that is still abstract looks better than one already expanded. A top-N list that mixes the two is ordered by how far each was expanded.

**`U` of an unfinished chain is incomplete.** For a chain that stops before the end of the round, `U(p)` is the utility collected so far. Two chains that stop one step before and one step after a reward differ by the whole reward. To compare them, each has to be completed with an estimate of what follows: collected utility plus the value `V` of the situation where the chain stops. That estimate is exactly what the stored values of section 8.3 provide.

**Dividing by length does not repair it.** The usual corrections are the per-step average `U/n`, the geometric mean `P^(1/n)`, or a bonus per step. The same problem is known from beam search in text generation, where the most probable sequences are too short and the score is corrected by a length normalisation that is tuned by hand (from memory: Wu et al. 2016, Google's neural translation system; Koehn & Knowles 2017; Murray & Chiang 2018). Each correction changes the preferences: `U/n` prefers a quick small reward to a larger one a few steps further, and `P^(1/n)` still carries habit. They are tuning parameters for a score that had no defined meaning to begin with.

**Why "longer is more accurate" fails for one chain.**

- *Coverage.* The best chain of `n` steps stands for a share of about `qⁿ` of what can happen. At q = 0.8 and n = 10 that is 11%; the other 89% of the futures are not looked at. A longer chain describes less of the future.
- *Counts.* Under the idea's definition the probability of a chain comes from the samples that contain the whole chain. Their number falls with every added step, so the estimate is built from fewer and fewer samples, and for many long chains from one sample or none (see also 3.5 and 8.5).

**Why it holds for a backed-up value.** In the tree of 3.1 the probabilities at each chance node add up to 1, and all branches are kept. Adding a level adds no shrinking factor: the value of the root stays on the scale of utility whatever the depth. A deeper tree replaces the estimate at the leaves by one more level of actual sums and maxima, so an error in the leaf estimates counts less. This is the sense in which looking further ahead is more accurate.

**What to do instead.**

- Compare actions at the current history, not chains. Every candidate is one of the available first actions, each valued by `Q` (8.2) with the same rule for where to stop, so the things compared always refer to the same division of the futures.
- Let branches have different lengths inside the tree. A branch that reaches the end of the round stops with value 0; a branch cut by the depth limit stops with the stored `V` of its last situation (8.3).
- Express a preference for short routes in the utility, as a cost per step or a discount γ (8.2). Then "shorter" is a preference the agent has, stated once, and not a side effect of multiplying probabilities.
- In the hierarchy, order candidates for refinement by their value or by bounds on it, not by a product that changes with the level of detail (8.6).

_(!) Also is a real issue._
### 3.5 What looking ahead has to add

If probabilities come from restricting the samples to those that contain the whole path (context plus future), then summing `P·U` over all futures of an action gives exactly the average utility of the stored samples that match the context and the action (appendix G). Enumerating futures adds nothing to that average. Looking ahead is useful only when it does one of two things:

- combines pieces of different samples, by assuming the next event depends on a limited recent context and not on the whole path;
- takes the maximum over the agent's future choices, where the average only reflects what it did in the past.

Section 8 is built on these two.

_(!) Need to think about it._

## 4. The knowledge base description

**4.1 Node semantics has no time.** "Observed = sum of probabilities of the samples that include the node" is the probability that the node appears somewhere in a sample. Planning needs "this value at the next step, given the context". The manuscript also requires that an outcome holds at most one value per variable, while a sequence sample holds many values of `current_cell`. *Change:* treat a sample as a window with numbered time slots and treat (IO variable, slot) as the variable. One value per variable then holds again and the manuscript's formulas apply unchanged. Node actors can be shared between slots.

_(!) There is no time parameter by design. Time encoded by sequence of events, so if agent observing one event he should predict the next one. For example in more complex game, Pacman can be dropped in random cell of the maze and still should find path to the end cell. However this need to be researched further._

**4.2 The unit of a sample is undefined.** `P(ω) = count / total` means something only if every sample is the same kind of thing. Whole rounds, hand-written fragments and generated fragments give different probabilities for the same path. Whole rounds also rarely repeat exactly, so every count stays at 1 and the store grows with every round. *Change:* one sample per tick, holding the last `k` steps and what followed. Identical windows merge into a count, and the total is the number of ticks. (In the code, `updateTotalCount` sends the number of stored samples, not the sum of their counts.)

_(!) In common case, the sample reflect an sequence of events (observations and actions) tant happened before getting reward. It can be short (Pacman do one step and hit ghost), it can be very long (Pacman spend maximum allowed steps on rounding around). The tricky part of the work is to combine all such samples to infer agent optimal behavior. The "`updateTotalCount` sends the number of stored samples, not the sum of their counts" is the bug._

**4.3 A set of edges forgets order** (appendix E). The sample `[1,1] → up → [1,2] → up → [1,3]`, stored as four edges, supports "up from [1,1] leads to [1,3]" and "up from [1,2] leaves me at [1,2]", because the action node is shared by both moves. Intersecting sample IDs separates different samples, but not two steps inside one sample. Any loop has the same effect. *Change:* for the first version, make one sample exactly one transition (situation, action, next situation), where no ambiguity can arise. For longer windows, store the slot with each edge occurrence. An alternative closer to the manuscript is to make the action the type of the THEN relation between two situations.

_(!) This have to be resolved with another approach: Each value of IO variable is allowed to have multiple concrete nodes attached, so the sample will look like `[1,1] → up_1 → [1,2] → up_2 → [1,3]`. However this set of concrete nodes is unordered, so the next node have to be found by previous happened, say if prev is `[1,1] → up_1` then next will be `[1,2]`. The weak side of this approach is if we have chain of repeated events like `[1,1] → none_1 → [1,1] → none_2 → [1,1] → none_3` and agent observe one of them `[1,1]`, he do not know where exactly it is in chain so should assume all possible options, i.e. `{[1,1] → none_1, [1,1] → none_2, [1,1] → none_3}`. However this need to be researched further, may be there is other way to resolve it._ 

**4.4 Simultaneous values have no representation.** One step has several observed values (cell and object). The decision depends on their combination, and THEN edges between single concrete nodes cannot express "at [3,4] with a ghost in front". *Change:* one situation node per observed combination, linked from its values, with all of them required. THEN edges run between situations and actions.

_(!) This is how it should be, all observed values are grouped in one set, say `up -THEN→ ([1,2], ghost) -THEN→ right` means after action `up` made on the previous tick, at the current tick observed values is `[1,2]` and `ghost`. Also it important for object recognition, i.e. is set of values not match then it something else._

**4.5 Choices and responses use the same edge.** "After this observation I did `a`" and "after `a` the world showed `o`" are both THEN edges with probabilities. The first is a decision and the second is chance (3.1). *Change:* no new edge type is needed; the kind follows from whether the node belongs to an input or an output variable. This also gives direction an operational meaning, which the article comparison found missing.

**4.6 Utility per sample.** Three gaps. How utilities of overlapping samples combine along a plan is undefined. If only samples containing the end cell carry utility, every plan shorter than the distance to the end scores zero, so far from the goal nothing guides the choice. And a utility stored for a whole sample reflects what the agent went on to do in the past, not the best it could do. The code already delivers a utility with every observation (`Observation.utility`). *Change:* treat that as a reward for the step, store it with the transition, and compute values by backup.

**4.7 The vertical graph "as a Bayesian network".**
- *Direction.* LINK points from concrete to abstract. A Bayesian network used for recognition usually points from class to features and computes the posterior against the arrows. Activation flowing upward along the edges is a feed-forward computation, not a posterior.
- *Joining evidence.* Take an abstract node "ghost ahead at [3,4]" linked from `cell = [3,4]` and `object = ghost`. If each child activates it separately, it becomes active at [3,4] with no ghost. The correct support is the share of samples containing both values that also contain the node. The current code forwards each incoming path separately and passes the active sample set on unchanged.
- *Meaning of LINK.* Are all children required (parts of a whole) or is any one enough (kinds of a class)? The two need different combination rules.

*Change:* no Bayesian-network machinery is needed. Condition on samples, join the evidence of one step once at the situation node (4.4), and declare for each abstract node whether its children are parts or alternatives.

**4.8 Three different things are called abstract.** The examples in the idea are of three kinds, which need different inference:

| Kind | Example in the idea | What it is | Consequence |
|---|---|---|---|
| Composition in time | "do 10 steps forward" | a chunk of consecutive steps | spans many ticks, so "next step expected at time + 1" does not hold at this level |
| Generalisation | recognising a ghost wherever it is | a description with fewer features fixed | useful when the specific case has too few samples |
| Evaluation | "bad path", "success but long path" | a statement about utility | not a node: before the outcome is known it is a prediction of value, which is what the backup computes |

**4.9 The horizontal graph "as an MDP".** An MDP needs a state such that the future depends only on the state and the action. With partial observation that state is the recent history, so the horizontal model is a Markov model of order `k` over situations and actions, and "N previous observations" is its order. `P` and `R` must be conditional on context and action; they are not the sample probabilities themselves.

**4.10 Smaller points.**
- Mutual exclusion of IO values lives outside the network. Predictions for the next step must sum to one per variable; they do if they are computed as a distribution over next situations.
- The idea says some values may have no concrete node. In the code an observed value without a node stops the planner (its `Struct.findInNodes` asserts that all observed values are known). New values will be normal while learning.
- A zero count means "not seen", not "impossible".

## 5. The algorithm steps

**5.1 Context as a set of activated nodes.**
- An activation flag holds neither order nor time, and the same node can occur several times in the context (`up` three times, a revisited cell). Plan steps keyed by path and depth can hold this; node activation cannot.
- A fixed context length fails in both directions. Too short, and different situations look alike. Too long, and almost no stored sample matches exactly.
- Exact matching is brittle. One unexpected observation invalidates the path (as the comment in `SimpleSync` says) and recognition restarts from a new root with no context.

*Change:* match the longest recent context that has enough support, fall back to shorter ones, and smooth the counts (8.5).

**5.2 "Posterior higher than prior" (Q6).** The test says only that the evidence and the node are positively associated.
- It ignores size. A node that moves from 0.001 to 0.002 passes; a node that moves from 0.70 to 0.65 fails although it is still the most likely continuation.
- It prunes little. Any node positively associated with the evidence passes, however weakly, and whenever one value of a variable loses probability another value gains it.
- With small counts it is noise: one matching sample out of one gives a posterior of 1.
- Future actions are choices. Their probability says what the agent used to do, so a good action it rarely took never passes.

*Change:* at a decision step every action is a candidate. At a chance step candidates are ranked by conditional probability. A test of association is at most a filter for recognition, with a minimum support.

**5.3 Refining layer by layer and keeping the best `B`.**
- Pruning by an abstract score is safe only if that score is an upper bound on its best refinement. An average is not. "North corridor" may have a low average because many stored rounds met a ghost there, while the best plan right now is the north corridor with no ghost in sight.
- The opposite failure also occurs: a selected abstract plan may have no concrete refinement that fits the current context. The algorithm has no step for going back to the next candidate.
- "Each more abstract plan corresponds to several less abstract" assumes a tree. The LINK graph is a DAG (in the test data `c11` links to both `a21` and `a22`), so a concrete plan can belong to several abstract plans. Excluding one parent does not exclude it, and it can be evaluated more than once.
- The saving comes from abstract steps that span several concrete steps, which shortens the plan. If abstract nodes only group states, the plan is as long as before.

**5.4 A chain is not a plan when chance is involved.** With ghosts the future branches on what will be observed. A plan has to say what to do in each case, and its value has to weigh the cases. Choosing the best single chain and replanning each tick amounts to planning for one assumed outcome. That works when chance hardly matters and fails when the risk of a bad outcome should change the choice, which is the ghost case.

**5.5 Action selection.**
- "If the predicted event is an observation, do nothing" conflicts with the synchronous protocol, where the world waits for the agent's reaction. Every tick should end with exactly one value of `move`, `none` included, and plans should alternate situation and action.
- An action never tried in the current context appears in no sample, so it appears in no plan. All values of the output variable must be candidates at every decision step.
- There is no exploration. Together with 3.2 the agent locks into its first habits.

**5.6 Reuse and growth (Q5).** A tree keyed by path grows exponentially with depth. Different paths that arrive at the same recent context have the same future and should share one step. Values stored on the map (8.3) remove most of the repeated work.

**5.7 Propagation over actors (Q2), from the code as read.**
- *Per-path forwarding.* Each incoming activation is forwarded separately and each leaf-to-root path is reported to the planner. The number of messages follows the number of paths, not edges. With 4 nodes per layer and 5 abstract layers, one observed value produces 1,024 paths in a graph of 72 edges (appendix F).
- *No join* of evidence arriving from several children (4.7).
- *Termination when pruning.* The weight scheme completes only if every message's weight returns to the planner. A node that decides not to forward must return it too, otherwise the planner waits until the timeout.
- *Stale messages.* Messages carry a time but nothing rejects those from an abandoned tick.
- *Order.* Results should not depend on arrival order. Either the merge at each node is commutative, or the planner drives the computation in rounds.
- *Deadline.* The tick is an ask with a 5-second timeout. The planner needs its own earlier deadline and a best answer so far.
- *Cost.* Handlers log several lines per message, which will dominate once a tick sends thousands of messages.

## 6. The agent world example

| Point in the description | Problem | Suggested change |
|---|---|---|
| Goal: reach the end, few steps, avoid ghosts | Two aims and no numbers, so no plan can be scored | One reward per tick: −1 for each step, a bonus at the end cell, a penalty for meeting a ghost |
| `observed_object`: beginning, end, wall, ghost | No value for an empty cell | Add `empty` |
| Object "in front" | Moves are absolute (up, down, left, right), so "front" is undefined | Front is the direction of the last move; say what is seen before the first move |
| Output list and variable | `none` is in the variable but not in the list of actions | One list; exactly one value per tick |
| Ghosts appear and disappear | No probabilities; not stated whether a ghost seen now is still there next tick | Each ghost cell switches on and off with fixed probabilities per tick |
| Wall and ghost contact | Not stated what happens | Moving into a wall leaves the position unchanged; meeting a ghost ends the round |
| Rounds | Not stated whether maze, start and end stay the same | Fix them; otherwise stored experience does not transfer |
| Position `[x,y]` is observed | The best move then depends only on the current cell and what is in front. Context of several steps and the hierarchy are not exercised | Keep it as the first world because the exact answer is computable, and add harder worlds |
| `[x,y]` as one variable | The IO types are integer range, real range, boolean and option list; a pair needs an encoding | One index per cell, or two variables x and y. The second generalises along rows and columns and needs situation nodes |

A ladder of worlds, each adding one difficulty:

1. **No ghosts.** A shortest-path problem; the exact answer is known.
2. **Ghosts independent each tick.** Chance matters (3.1).
3. **Ghosts that persist.** Memory of what was seen matters.
4. **No coordinates.** The agent sees only what is around it, so different cells look alike and the context matters.

## 7. Answers to the open questions

| Q                                              | Short answer                                                                                                                                                                                                                                                                 | Where      |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------- |
| 1. `P(p)`, `U(p)` from `P(ω)`, `U(ω)`          | Do not form a product per plan. Estimate conditional probabilities as ratios of counts, for the world's steps only. Add rewards along the way. Combine with backups: sum at the world's steps, maximum at the agent's.                                                       | 3, 8.2     |
| 2. Activation over actors                      | Tag every message with the tick. Join the evidence of a step once, at its situation node. For value computation let each step wait for the replies of the children it asked. Give the planner a deadline. Return weights when pruning.                                       | 5.7, 8.4   |
| 3. Segment probability from node probabilities | Not possible from node probabilities alone. They only bound it: `max(0, ΣPᵢ − (m − 1)) ≤ P(segment) ≤ min Pᵢ` for m nodes. It needs joint counts: samples containing the segment in order, divided by samples containing its context. The upper bound can serve for pruning. | 4.1 to 4.3 |
| 4. Which nodes form a segment                  | Not every walk in the THEN graph. A segment is a sequence that occurred in order in enough samples, or, under a context of length k, one whose every window of k + 1 steps occurred. Enumerate on demand, never all.                                                         | 4.3, 8.5   |
| 5. Reusing earlier evaluation                  | Keep values on the map and update them only where counts change. Key steps by context so equal contexts share one step. Advance sequences in progress with each new event; do not re-recognise the whole context.                                                            | 5.6, 8.3   |
| 6. Posterior above prior                       | No.                                                                                                                                                                                                                                                                          | 5.2        |
| 7. Where to stop                               | At a terminal node, at a depth limit, when the probability of reaching a branch falls below a threshold, or at the deadline. A threshold on `P·U` is not sound (3.3); a threshold on reach probability is, because it bounds the effect on the result.                       | 8.3        |
| 8. Comparing plans                             | With backups the comparison is local: each decision step compares its own actions. Only the root result goes to the planner, which already aggregates per tick. No extra actor is needed.                                                                                    | 8.4        |
| 9. Selecting on the layer below                | The proposed permission message down the LINK edges works. It should carry a bound and a budget, the result should return to the abstract step and update its value, and the planner should then re-rank. With macro-steps (8.6) the question does not arise.                | 5.3, 8.6   |

## 8. Proposed approach

### 8.1 Definitions to fix first

- **Objective.** Maximise the expected sum of rewards until the end of the round (optionally discounted by γ).
- **Tick record.** Situation σₜ (the combination of input values observed at tick t), action aₜ, reward rₜ₊₁ and next situation σₜ₊₁.
- **Sample.** In the first version, one transition (σ, a, r, σ′). Later, a window of the last k transitions (8.5).
- **Step kinds.** A step at a situation is a decision step. A step at an action is a chance step.

### 8.2 The computation

```
n(σ, a)       total count of samples with situation σ and action a
n(σ, a, σ′)   total count of those that continued to σ′
p(σ′ | σ, a)  = ( n(σ, a, σ′) + α·p₀(σ′) ) / ( n(σ, a) + α )         ratio of counts; α = 0 at first, see 8.5
r(σ, a, σ′)   = mean reward recorded for that transition

Q(σ, a) = Σ over σ′ :  p(σ′ | σ, a) · ( r(σ, a, σ′) + γ·V(σ′) )      chance step
V(σ)    = max over a :  Q(σ, a)                                       decision step
V(σ)    = 0 for a situation that ends the round
Q(σ, a) = an optimistic value when n(σ, a) = 0                        action not yet tried here
```

The agent's action at a tick is the action with the highest `Q` at the recognised situation, plus an exploration term (8.7). Compared with the initial idea:

- the world's responses are summed with probabilities, and the agent's choices are maximised;
- the agent's past action frequencies do not enter;
- rewards add up along the way, and the choice does not change when all rewards are multiplied by a positive constant or when the same constant is added to the total of every round (a constant added to every step is different: it is a preference about the length of a round and belongs in the reward);
- no path is ever scored on its own.

### 8.3 When the computation runs

The same backups can be scheduled in two ways, and both are useful.

- **Stored values (recommended base).** Each situation keeps `V` and each (situation, action) keeps `Q`. When a new sample changes a count, or a successor's `V` changes by more than a tolerance, the affected values are recomputed and their predecessors are notified. Values settle between ticks. At a tick the agent only reads `Q` at the current situation. To keep values bounded when the learned map contains loops with no way out, use γ slightly below 1 or include the round's time limit in the model. In the first world the values settle to "reward at the end minus distance", and a ghost seen in front changes the current situation to one whose `Q` for moving forward is low.
- **Look-ahead per tick.** From the current context, expand `H` steps and back up, using stored values at the leaves. This is needed when the evidence of the moment or a longer context (8.5) is not captured by a stored situation. Rules: repeat with H = 1, 2, 3 … until the deadline and use the last completed depth; drop a chance branch when the probability of reaching it is below δ (the total probability dropped, times the range of values, bounds the effect on any result); share steps between equal contexts.

Without stored values a look-ahead shorter than the distance to the goal sees no difference between actions. This is the same weakness as 4.6 and the reason the stored values come first.

### 8.4 On the existing actors

| Element | Now | Proposed |
|---|---|---|
| Sample | set of edges, count, utility | first version: LINK edges from the observed values to the situation, `THEN(situation, action)`, `THEN(action, next situation)`; utility is the reward of that step |
| Situation | none | abstract node per observed combination; the planner resolves it by lookup, next to its existing map from values to concrete nodes, and has the manager create it when new |
| Counts | sample IDs on each edge | `n(σ, a)` is the total count of samples on `THEN(σ, a)`; `n(σ, a, σ′)` is the total count of samples on both `THEN(σ, a)` and `THEN(a, σ′)`. The action node has both edge maps and the sample properties, so it can compute `p` and `r` locally, and `Q(σ, a)` once it knows the successors' `V`. This is the TODO in `Struct.scala` with the two step kinds added |
| `PU(p, u)` | placeholder values | `p` is the probability of reaching the step, counting chance steps only; `u` is the backed-up value. The product is not used as a score |
| `Inference` message | stub | carries a changed value from a step to its predecessors |
| `PlanExtend` message | stub | expands one step: a decision step asks every action, a chance step asks each successor with its probability |
| Action set | only actions seen in samples | every situation is told all values of the output variables, so untried actions are candidates |
| Repeated transitions | every added sample gets a new ID; a known sample with a changed count is rejected | an operation that increments the count and updates the mean reward of an existing transition. Without it the sample sets grow with every tick |
| Tick result | fixed action | the current situation returns `Q` per action; the planner chooses and replies before its own deadline. Phase 5 of the tick then produces `Q` per action, not a distribution of `P·U` |
| Evidence join | none | one join per tick at the situation. If joins above that level are needed: a counting pass in which each abstract node learns how many active children it has, then an evaluation pass in which it waits for that many messages and sends one message upward. Each edge then carries two messages per tick and the result does not depend on arrival order |

### 8.5 Contexts longer than one step

When the current situation alone does not determine what happens next (worlds 3 and 4), condition on the last `k` steps:

- A context is a node: an abstract node whose parts are its steps in order. It keeps the same counts as a situation does in 8.2.
- Recognition finds the longest context that matches recent history and has at least a minimum number of samples. It advances incrementally: a context in progress has matched its earlier parts and waits for the next one, which is what the Next and Active step states already do.
- If the longest context has too little support, fall back to a shorter one, or blend them by using the shorter context's estimate as `p₀` in 8.2, with α as the number of samples that estimate is worth.
- Do not intersect sample sets along a whole plan. That conditions on everything and reduces to the plain average of 3.5.

### 8.6 What the hierarchy is for

Following 4.8, the LINK dimension has three separate uses:

- **Context (composition in time).** Longer matched chunks give sharper predictions (8.5).
- **Fallback (generalisation).** When `{cell = [3,4], object = ghost}` has never been seen, use what is known about `{object = ghost}` alone. A ghost met in one corridor then teaches the agent about ghosts elsewhere.
- **Macro-steps.** An abstract step with a stored summary of where it ends, how long it takes and what reward it collects. Planning over macro-steps reaches further in fewer steps. The agent executes the first concrete action of the chosen macro-step and decides again at the next tick, so it can abandon it. This gives the saving the idea is after without pruning by averages.

Layer-by-layer pruning (5.3) is needed only when an abstract node stands for alternatives. Then prune with an upper bound, such as the best value among the alternatives, and keep the remaining candidates so the search can return to them.

### 8.7 Exploration

Give untried actions an optimistic value, and add to `Q(σ, a)` a bonus that shrinks as `n(σ, a)` grows. Without it the agent only repeats what it has already done.

### 8.8 Order of work

1. Write down the world and the objective (section 6) and compute the exact answer for the first world.
2. One transition per sample, situations, stored values (8.2 to 8.4). Compare with the exact answer.
3. Exploration and new observed values.
4. Ghost worlds 2 and 3.
5. Longer contexts with fallback; world 4.
6. Macro-steps. Measure what they save and what they cost in result quality.

## 9. How to validate

Appendix H is a first, small version of this comparison. The points below describe the full one.

- **Reference.** For worlds 1 to 3 the best possible behaviour can be computed exactly from the true rules of the world.
- **Baselines.** A random agent; a plain table-based learner (tabular Q-learning); the rule of the initial idea as written, so the difference is measured and not argued.
- **Measures.** Average reward per round against the reference; steps to the end; ghost contacts; rounds needed to get close to the reference; messages and time per tick.
- **Sensitivity checks.** Multiply all rewards by a positive constant, and separately add the same constant to every way a round can end: the behaviour must not change in either case. Bias the early experience toward a poor route: the agent must recover.

## 10. Related work worth reading

From memory; check details before citing.

- **Planning over histories of actions and observations:** Silver & Veness (2010), "Monte-Carlo Planning in Large POMDPs"; Kearns, Mansour & Ng (2002), sparse sampling; Kocsis & Szepesvári (2006), UCT.
- **Variable-length context plus planning:** Veness, Ng, Hutter, Uther & Silver (2011), "A Monte-Carlo AIXI Approximation", which includes a partially observable Pacman among its test worlds; McCallum (1995, 1996), utile suffix memory and U-Tree; Ron, Singer & Tishby (1996), prediction suffix trees.
- **Values kept on a learned model:** Sutton (1990), Dyna; Moore & Atkeson (1993), prioritized sweeping; Bertsekas & Tsitsiklis (1989) on asynchronous computation of values.
- **Steps that span time:** Sutton, Precup & Singh (1999), options; Dietterich (2000), MAXQ.
- **When hierarchical pruning is safe:** Bacchus & Yang (1994), downward refinement; Marthi, Russell & Wolfe (2007, 2008), angelic hierarchical planning.
- **Planning for one assumed outcome:** Yoon, Fern & Givan (2007), FF-Replan; Little & Thiébaux (2007), "Probabilistic Planning vs. Replanning".
- **Treating actions as inferred variables:** Levine (2018), "Reinforcement Learning and Control as Probabilistic Inference", including the optimism that appears with chance.
- **Recognising hierarchical sequences:** Fine, Singer & Tishby (1998), hierarchical hidden Markov model; Bui, Venkatesh & West (2002), abstract hidden Markov model.
- **Acting from stored episodes:** Blundell et al. (2016), "Model-Free Episodic Control".
- **Message passing on graphs and detecting completion:** Malewicz et al. (2010), Pregel; Dijkstra & Scholten (1980).

---

## Appendix: worked examples

Examples A to G were computed with exact fractions. H is a simulation.

**A. Two routes, no chance.** Reward +10 at the end, −1 per step. Long route: 6 steps, U = 4, taken 99 of 100 times. Short route: 2 steps, U = 8, taken once.

| Route | P | U | P·U | Value if chosen |
|---|---|---|---|---|
| long | 0.99 | 4 | 3.96 | 4 |
| short | 0.01 | 8 | 0.08 | 8 |

Highest product: long. Best action: short.

**B. Junction with a ghost.** World: `up` meets no ghost with probability 0.6 (U = 8) and a ghost with 0.4 (U = −11); `right` is safe (U = 4). Expected utility: up 0.4, right 4.

| Habit (up / right) | Highest single P·U | Sum of P·U by action | Sum divided by P(action) |
|---|---|---|---|
| 0.80 / 0.20 | up, no ghost (3.84) | up 0.32, right 0.80 → right | up 0.4, right 4 → right |
| 0.95 / 0.05 | up, no ghost (4.56) | up 0.38, right 0.20 → up | up 0.4, right 4 → right |

Only the last column is right in both rows.

**C. Same world, 20 subtracted from every utility.** Utilities become −12, −31 and −16; preferences are unchanged. Products: up/no ghost −5.76, up/ghost −9.92, right −3.20. The highest single product is now `right`, where in B it was `up`. Add a plan almost never taken, P = 0.001 and U = −100: its product is −0.10 and it becomes the highest.

**D. Fragmentation.** Action A has ten good futures, each with probability 0.09 and U = 1, and one neutral future. Action B has one good future (0.5, U = 1) and one bad (0.5, U = −10). Both actions were taken equally often. Best single product: A 0.045, B 0.25, so B is chosen. Expected utility: A 0.9, B −4.5.

**E. A set of edges forgets order.** One stored sample: `[1,1] → up → [1,2] → up → [1,3]`.

| Queried sequence | Supported by the edge set | Occurred in the sample |
|---|---|---|
| `[1,1] → up → [1,2]` | yes | yes |
| `[1,1] → up → [1,3]` | yes | no |
| `[1,2] → up → [1,2]` | yes | no |
| `[1,2] → up → [1,3]` | yes | yes |

From the edge set, "next cell after `up` from [1,1]" is [1,2] or [1,3] with equal weight. In the sample it is always [1,2].

**F. Messages when activation is forwarded per path.** One observed value, `w` abstract nodes per layer fully linked to the next layer, `d` layers, one root.

| w | d | Leaf-to-root paths | Edges in the graph |
|---|---|---|---|
| 2 | 3 | 8 | 12 |
| 4 | 5 | 1,024 | 72 |
| 4 | 8 | 65,536 | 120 |
| 8 | 5 | 32,768 | 272 |

In the LINK graph of `SampleTestData`, `c11` has 3 paths to the top node and `c13` has 2.

**G. Summing over futures equals a plain average.** 400 random samples, two actions, 27 distinct futures per action, utility depending on action and future. For each action, the sum over futures of `P(future | action) · U` equals the average utility of the samples with that action exactly (2.1429 and −0.1789). The best single future's product (0.195 and 0.100) says little about either.

**H. Toy simulation.** Written in Python for this analysis (about 150 lines); it does not use the Scala code.

Setup:

```
#########
#S..G..E#      S start, E end, G cell where a ghost can be
#.#####.#      corridor S to E: 6 moves, through G
#.......#      detour: 10 moves, avoids G
#########
```

- Reward −1 per tick, +10 on reaching the end, −10 for moving into G while a ghost is there (the round ends). A round is cut after 60 ticks.
- A ghost is present at G with probability q at each tick, independently. The agent observes its cell, the direction of its last move and the object in front of it. Moves: up, down, left, right, none.
- Experience: 3,000 rounds, either uniformly random moves or a habit (follow the detour, with 30% random moves). Behaviour is then fixed and measured over 2,000 rounds. Each setting was repeated with ten independent sets of experience.
- *Values from counts:* section 8.2 with one transition per sample; the situation is cell, last move and object in front.
- *Highest `P·U` chain:* every chain of up to 14 stored transitions from the current situation. `P` is the product, along the chain, of the share of times the action was taken in that situation and the share of times that response followed. `U` is the sum of rewards. The agent executes the first action of the chain with the highest product, found exactly. This is one reading of the rule; the idea leaves the formulas open (Q1).
- *Reference:* the best behaviour, computed from the true rules.

Mean reward per round, averaged over the ten repetitions. The reference is 4.00 without ghosts and 3.56 with q = 0.3. Rows with a larger end reward are shown after subtracting the extra 10.

| Setting | Values from counts | Highest `P·U` chain |
|---|---|---|
| No ghosts, uniform experience | 4.00 | 4.00 |
| No ghosts, every way a round ends shifted by −10 | 4.00 | −60: never reaches the end |
| No ghosts, habit experience, end reward 20 | 4.00 | 0.00: takes the detour in 10 of 10 repetitions |
| Ghosts (q = 0.3), uniform experience | 3.58 | 2.45: meets a ghost in 7.2% of rounds on average; this happens in 8 of 10 repetitions |
| Ghosts, every way a round ends shifted by −10 | 3.58 | −60: never reaches the end |
| Ghosts, habit experience, end reward 20 | 3.58 | 0.00: takes the detour in 10 of 10 repetitions |

What happens in the failing rows:

- **Ghosts.** Facing a ghost, "wait one tick, then go" and "bump into the side wall, which turns the agent away, then go" are chains of the same length and the same utility, and the lucky branch has the same probability in both. The rule cannot see that the unlucky branch costs one more tick of waiting in the first case and a ghost in the second. Small differences in how often each move was made in the past decide which one it takes.
- **Shifted rewards.** All utilities are negative, so the least probable chains score best. These are long chains that avoid every way of ending the round, the end cell included.
- **Habit.** With an end reward of 20 the detour has positive utility and a high probability, so its product dominates. With an end reward of 10 the detour's utility is exactly 0, its product is 0, and the corridor wins by that accident.

Limits of this check: a toy world; one reading of the rule; behaviour fixed after the experience phase, which covered every situation, so exploration was not tested; values from counts used the same information as the reference, so agreement shows the computation is right when the counts are good, not how fast it learns.
