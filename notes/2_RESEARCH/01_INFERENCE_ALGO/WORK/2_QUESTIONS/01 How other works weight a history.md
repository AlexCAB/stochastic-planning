# How other works weight a history

- **Question:** regarding point 1 of the weak spots in section 4.13 of `06 T3 - Analysis of Improvements notes.md` ("Step 5: weighting by the probability of the active node"): how do other works solve this problem, that is, how do they weight a history?
- **Refers to:** `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` (note N13, step 5, and open question 13); `WORK/2_IDEA_ANALYSIS/06 T3 - Analysis of Improvements notes.md` (sections 4.7, 4.11, 4.12, 4.13 and 6.2, appendix E); `01 RC1 - Initial algorithm.md` (note 003, history weights)
- **Written:** 2026-11-30
- **How far each kind of claim was checked:**
  - Web sources: queried on 2026-11-30 through a tool that answers questions about a page, or seen as excerpts in search results. I did not read the full texts. Section 8 lists every page that was used.
  - The heuristics of Cassandra, Kaelbling and Kurien (1996) are taken from a survey that describes them [W2], not from the paper itself.
  - Book pages are printed page numbers, checked in the text of the PDFs in `BOOKS`.
  - Statements that carry only a summary number rest on that summary, which was written from an abstract or from memory.
  - The numbers in section 5 were computed with a script using exact fractions. The arithmetic is written out under the tables. The script is not in this folder.
  - Section 7 is a proposal. Nothing in it has been implemented or tested.

How to read the references:

- **N13.5** is step 5 of note N13 of the T3 file and **Q13** its open question 13. Section numbers such as **4.13** and the letter **E** point to `06 T3 - Analysis of Improvements notes.md`.
- Numbers in square brackets, such as **[35]**, point to section 9 of that report. **Summary 83** is the file with that number in `WORK/1_SUMMARIES/ARTICLES/`.
- **[W1]** to **[W6]** are sources that are new to this folder. Section 8 lists them.
- In the terms of `01 RC1 - Initial algorithm.md` (note 002): a hypothesis with its weight stands for one history path of the sequence DAG together with its active node, and what the T3 notes call the active forest is the recognition DAG.

Symbols: `x` is a hypothesis about the present, "the agent is now at `x`", where `x` is a place in a stored sample or a node of the folded graph. `w(x)` is its weight; the weights of alternative hypotheses sum to 1. `o` is the observation of one step and `a` an action. `match(o, x)` says how well the values stored at `x` agree with `o` (4.7). `Q(x, a)` is the stored value of the action `a` if `x` is the case. `ρ` is the restart share of 4.7.

---

## 1. Summary

In the works I checked, a history never multiplies or divides a value. It gives each hypothesis about the present a normalised weight, updated at every event from what the world did, and the weights enter the choice once per action. The division in N13.5 has no counterpart. Its multiplied form chooses, in both cases of example E, what two old robot-navigation heuristics choose, and it fails where they fail.

- **Three different weights go under the name "weight of a history"** (section 2): a belief weight on hypotheses, a trust weight on contexts and stored cases, and a correction weight on stored episodes. Q13 asks for the first.
- **The belief weight follows one recursion in every source** (section 3). It is a sum over paths and not the best path, it never contains the agent's own action frequencies, and it is used once.
- **The trust weight belongs inside the estimates** of what follows a context (section 4), not on the values at the root.
- **For the choice of the action there are six published rules besides the exact one** (section 5). On example E only the sum per action is right in both cases. The sum has a known limit, which a third example shows.

## 2. Three weights that a history gives

| Weight | What carries it | How it is computed | Where it is used |
|---|---|---|---|
| A. Belief | a hypothesis about the present: a place, an open parse, a world model | weight before × probability of the new observation under the hypothesis, given the action taken; then normalised | across hypotheses, once per action |
| B. Trust | a context of some length, or a stored case | counts, earlier prediction success, or similarity to the present history | inside the estimate of what follows a context |
| C. Correction | a stored episode | probability of its actions under the behaviour being valued ÷ their probability under the habit that produced it | where stored returns are averaged |

- Q13 asks for weight A. The partial inclusion of N11 is weight B.
- Weight C is the only place where these works divide by a probability along a path, and what they divide out is the habit (summary 58), not the probability of a reading.
- A fourth group uses no weights and replaces the history by a learned summary: the predictions of a set of tests (summary 68), an approximate information state (summary 127), the memory of a network (summary 39). It bears on Q6 more than on Q13.

Where these works divide by a probability:

- **To normalise.** Every hypothesis is divided by the same number, the probability of what was observed. No comparison changes.
- **To avoid counting a prior twice.** A posterior that is to be combined with a prediction from the context is divided by its base rate first (4.3, appendix C).
- **To undo a selection.** Weight C divides a stored return by the probability with which the habit produced its actions. The factor 2 of N4 is a case of it (appendix A). What is divided out is a frequency with which the data were produced, never the belief in a reading.

## 3. Weight A: the probability of the whole history path

- **One recursion in every source:** `w′(x′) ∝ match(o, x′) · Σ over x of P(x′ | x, a) · w(x)`.
  - It is the forward variable of hidden Markov models [22], the belief update of partially observable decision problems (summary 72; Kochenderfer eq. 19.7, p. 383; Koller & Friedman 15.2.1, pp. 652–653) and the message over clones in [27].
  - The product along a single path is never formed, because paths that reach the same place are added. This is the recursion of 4.7.
- **A sum over paths, not the best path.**
  - In Stolcke's parser [23] the number carried by an open item collects every way of reaching that item that agrees with the input so far. The same paper turns to a maximum for a different question, the single best parse (its sections 4.3 and 5.1).
  - Koller & Friedman make the general point (pp. 26–27): the most probable joint assignment does not answer a question about some of the variables. The best pair of a reading and an action is a question of the first kind; the choice of an action is of the second.
- **Own actions are conditions, not factors.**
  - At each step of the Bayesian control rule (summary 55), the weight of a world hypothesis changes by the probability it gave to the observation, and by nothing else. Its authors count the agent's own past actions as interventions, which carry no evidence (its equation 13 and sections 3.1 to 3.3).
  - MC-AIXI (summary 60) weights its context trees in the same way: prior times the probability a tree gave to the percepts, with the action sequence as a given (section 5 of the conference version).
  - This is the second point of the answer to Q13 in 4.13.
- **A weight is used once.**
  - In a filter that copies heavy paths and drops light ones, the weight shows in the number of copies and is not multiplied in again; doing both counts it twice (Koller & Friedman, p. 668).
  - POMCP [40] carries no weights at all: K sampled states stand for the belief, and its update is a rejection test against the real observation (its section 3.2). Kochenderfer gives both forms, with weights and with rejection (19.6, pp. 390–392).
- **Recovery from a wrong belief.**
  - Filters add random hypotheses, and more of them when the recent average match with the observations falls below its long-run average (Kochenderfer 19.7, pp. 394–395, eqs. 19.27 to 19.29). POMCP has the same device under the name particle reinvigoration.
  - My transfer to the restart share of 4.7: `ρ = max(0, 1 − ν · m_fast / m_slow)`. Here `m` is the match of the observation with the predicted weights, `Σ v(x′) · match(o, x′)`, which is the divisor of the update; `m_fast` and `m_slow` are its running averages over a short and a long window. The book quotes rates of 0.1 and 0.001 for the two averages and `ν = 2`. The transfer is untested.
- **A bounded number of histories.**
  - Multiple hypothesis tracking (Reid 1979) [W5] is the engineering form of weighted histories: every feasible assignment of the measurements so far is a hypothesis with a posterior probability.
  - Three reductions are standard there: dropping light hypotheses, merging similar ones, and N-scan pruning, which lets the currently best hypothesis settle every choice that lies more than N steps back. The first two are in the answer to Q6 in 4.7; the third is new.
- **Hierarchy.**
  - In an earlier plan-recognition paper by the authors of [26] [W6], three kinds of choice have probabilities (taking up a goal, choosing a method, picking the next action among those pending), and multiplying them along an explanation gives its weight under the abduction scheme the paper adopts.
  - A goal's probability then comes from adding up the explanations that contain it and normalising; the paper reports such numbers without writing the formula out. An abstract node therefore gets the summed weight of the hypotheses that contain it, as in 4.7.
  - The model keeps apart two cases that the active forest of N7 mixes (4.7, weak spot 6): several plans at once inside one explanation, and several explanations of which one is true.

## 4. Weight B: how much of the history to trust

- **By counts.** Back-off and interpolation between context lengths (summaries 126, 128). With a Dirichlet prior this is the formula of 4.12, where `α` is a number of imaginary samples and can be estimated (summary 129).
- **By earlier prediction success.** Context tree weighting averages over all context depths, each weighted by how well it has predicted so far, so no `α` is set by hand (summary 125). It is the predictor inside MC-AIXI (summary 60).
- **By a test.** A longer context is kept only where it changes the prediction (summary 124) or the value (summary 123).
- **By similarity.**
  - Nearest sequence memory (summary 83) scores a stored step by walking back from it and from the present in parallel and counting the steps that agree in action, percept and reward. The k best-scoring steps for an action then share equally in that action's value. Its failures trace back, by McCallum's own account, to treating noise and structure alike.
  - Kernels (summary 159) and case-based decision theory (summary 37) use a similarity function in the same role.

None of these is applied to the root values. They change `P(o′ | context, a)` and the stored values inside the backup, which is where 4.11 and 4.12 put them.

## 5. Using the weights to choose an action

### 5.1 The published rules

With weights `w(x)` and stored values `Q(x, a)`, the published rules are these. Rules 1, 2, 3 and 5 are among the heuristics of Cassandra, Kaelbling and Kurien (1996) [W1], as a later survey describes them [W2].

1. **Most likely reading.** The agent behaves as if its heaviest hypothesis were certain: `x* = argmax over x of w(x)`, then `argmax over a of Q(x*, a)`.
2. **Voting.** Every hypothesis backs its own best action with its weight, and the largest total wins: `vote(a) = Σ of w(x) over the x whose best action is a`.
3. **Sum per action,** the Q-MDP rule [35]: the stored action values of each hypothesis, averaged with the weights: `Q(a) = Σ over x of w(x) · Q(x, a)`. This is the rule proposed in 4.13.
4. **One drawn reading.** A single hypothesis, drawn with probability equal to its weight, dictates the action [W3]. This is posterior sampling (summaries 55, 62, 63; Kochenderfer 16.6, p. 330). In those sources the drawn hypothesis is a world model, and it is kept for some time, for instance for one round (summary 63).
5. **Dual mode.** A threshold on an entropy switches between two behaviours. Above it, the agent takes the action expected to leave the least entropy of the weights after the next observation. Below it, it uses one of the rules above.
   - In the variant the survey gives, the entropy that is tested is that of the votes of rule 2, that is, how much the hypotheses disagree about the action, and the rule below the threshold is voting [W2].
   - The review describes the switch as depending on how uncertain the belief is [W3].
6. **Search over histories.** POMCP [40] attaches counts and values to histories, not to states. Drawing the start state of every simulation from the belief makes the root's action values weighted averages without any multiplication. The levels below branch on observations, so an action that informs gets its value from what is done after the observation (Kochenderfer 22.5, pp. 457–458).
7. **Exact.** `U*(b) = max over plans π of Σ over s of b(s) · U_π(s)` (Kochenderfer eq. 20.12, p. 411).
   - The sum over hypotheses is inside and the maximum outside, and the maximum runs over plans that react to observations (20.2, p. 408).
   - Rule 3 is what remains of it when the reading is assumed to be known after the first step (p. 428). With exact stored values its result is an upper bound on what the agent can achieve (pp. 427–429), so it can serve as the optimistic estimate by which the best-first search of 6.2 orders its work.

### 5.2 The rules on example E

Example E has two readings `H1`, `H2` of the present and two actions `a`, `b`.

| Case | `w(H1)`, `w(H2)` | `Q(H1, a)`, `Q(H1, b)` | `Q(H2, a)`, `Q(H2, b)` |
|---|---|---|---|
| 1 | 0.9, 0.1 | −2, 3 | 8, 0 |
| 2 | 0.6, 0.4 | 10, 5 | −20, 5 |

What each rule chooses:

| Rule | Case 1 | Case 2 |
|---|---|---|
| Sum per action | `b`, worth 2.7 | `b`, worth 5.0 |
| Most likely reading | `b` | `a`, worth −2.0 |
| Voting | `b` | `a` |
| One drawn reading | `b` in 90% of draws; 2.33 on average | `b` in 40% of draws; 0.8 on average |
| N13.5 multiplied | `b` | `a` |
| N13.5 as written (divided) | `a`, worth −1.0 | `a` |
| Highest single `Q` | `a` | `a` |

The arithmetic:

- **What an action is worth,** whichever rule chose it, is its sum over the readings.
  - Case 1: `a` 0.9 · (−2) + 0.1 · 8 = −1.0; `b` 0.9 · 3 + 0.1 · 0 = 2.7.
  - Case 2: `a` 0.6 · 10 + 0.4 · (−20) = −2.0; `b` 0.6 · 5 + 0.4 · 5 = 5.0.
- **Most likely reading.** `H1` in both cases. Its best action is `b` in case 1 (3 against −2) and `a` in case 2 (10 against 5).
- **Voting.** Case 1: `H1` gives 0.9 to `b`, `H2` gives 0.1 to `a`. Case 2: `H1` gives 0.6 to `a`, `H2` gives 0.4 to `b`.
- **One drawn reading.** The action is drawn with the vote shares. Case 1: 0.9 · 2.7 + 0.1 · (−1.0) = 2.33. Case 2: 0.6 · (−2.0) + 0.4 · 5.0 = 0.8.
- **N13.5 multiplied.** The best pair is (`H1`, `b`) with 0.9 · 3 = 2.7 in case 1 and (`H1`, `a`) with 0.6 · 10 = 6.0 in case 2.
- **N13.5 as written.** The best pair is (`H2`, `a`) with 8 / 0.1 = 80 in case 1 and (`H1`, `a`) with 10 / 0.6 = 16.7 in case 2.
- **Highest single `Q`.** (`H2`, `a`) with 8 in case 1 and (`H1`, `a`) with 10 in case 2.

Rules 1 and 2 and the multiplied N13.5 ignore how much is lost under the lighter reading. In case 2 they take `a`, which loses 20 under a reading that has the weight 0.4.

### 5.3 The limit of the sum per action

A case I built for it. There are two readings with the weight 0.5 each. `left` pays +10 under the first and −10 under the second, `right` the reverse. `look` costs 1 and shows which reading holds. `wait` costs 0.5 and shows nothing. After `left` or `right` the round is over. There is no discount.

| Action | Stored value under the first, the second reading | Sum per action | With the readings branched in the look-ahead |
|---|---|---|---|
| `left` | 10, −10 | 0 | 0 |
| `right` | −10, 10 | 0 | 0 |
| `look` | 9, 9 | 9.0 | 9.0 |
| `wait` | 9.5, 9.5 | 9.5 | 8.5 |

- **The stored values** are computed for a known reading. With the reading known, the best next action pays 10, so `look` is worth −1 + 10 = 9 and `wait` is worth −0.5 + 10 = 9.5 under either reading.
- **The sum** therefore rates `wait` above `look`. After `wait` the weights are what they were, the same numbers come out again, and the agent waits for ever.
- **With the readings branched in the look-ahead,** `look` is followed by the right action and is worth −1 + 10 = 9.0. After `wait` nothing is known that was not known before, the best continuation is `look`, and `wait` is worth −0.5 + 9.0 = 8.5.
- **The cause in general terms** (Kochenderfer, p. 429): since the rule takes the reading to be known after one step, it has no good estimate for an action whose purpose is to find out. The sum cannot tell `look` from `wait`.

### 5.4 What published comparisons say

- For the sum, the survey reports loops in place at some beliefs [W2].
- The robot tests it recounts do not favour the sum: robustness was best for the most-likely-reading rule, and a uniform start hurt both the sum and voting [W2].
- A recent review of search under uncertainty judges the cheap rules alike: little computation, and no credit for an action whose only use is to reduce doubt. None of them reached a near-optimal solver in the comparison it cites [W3].
- The same review warns of back-and-forth behaviour when two readings are about equally heavy, and names keeping the chosen action for some time as a remedy [W3].

## 6. Readings that hold at the same time

- Humphrys' thesis on arbitration between parallel behaviours [W4] has the best-pair rule under the name "Maximize the Best Happiness": the single highest Q among all behaviours decides. His objection is that one behaviour alone is then in charge.
- Russell and Zimdars [36] reject arbitration between recommended actions for lack of a compromise and add the Q values instead. Their condition: each component has to learn the value of what the whole agent will do, since values learned for its own preferred behaviour come out too high. This is the last point of weak spot 1 in 4.13.

## 7. What this adds to 4.13

1. Q13 needs no new formula. Use the filter of 4.7, and set its restart share from the data with the injection rule of section 3.
2. Keep the three weights apart: A on hypotheses, B inside the estimates, and C nowhere as long as one-step conditionals are used.
3. Use each weight once. If the planner expands hypotheses in proportion to their weight, the values under them are averaged and not multiplied by the weight again.
4. Under a tight deadline, the most likely reading is a legitimate first answer. Replace it by the sum as soon as the values under the other readings are available.
5. For actions that only inform, add the entropy switch first, because it is cheap. Then branch the first steps of the look-ahead over the readings.
6. Bound the context by N-scan pruning, in addition to dropping by weight and merging.

## 8. Sources

**New to this folder**

- **[W1]** Cassandra, Kaelbling & Kurien (1996), "Acting under uncertainty: discrete Bayesian models for mobile-robot navigation", IROS 1996, vol. 2, 963–972: <https://doi.org/10.1109/iros.1996.571080>. Technical report CS-96-17, Brown University: <https://cs.brown.edu/research/pubs/techreports/reports/CS-96-17.html>. Only the abstract page was queried. It names no heuristics; they are taken from [W2].
- **[W2]** "Approximation methods for partially observed Markov decision processes (POMDPs)", a survey, arXiv:2108.13965: <https://arxiv.org/pdf/2108.13965> (author not checked). Used for the definitions of the most likely state, voting, Q-MDP and action entropy rules and for the test results it recounts.
- **[W3]** "Olfactory search", a review, arXiv:2405.03374: <https://arxiv.org/pdf/2405.03374> (authors not checked). Used for the drawn reading (Thompson sampling on a belief), the judgement of the cheap rules, the comparison with a near-optimal solver, the back-and-forth behaviour and dual mode control.
- **[W4]** Humphrys (1997), "Action selection methods using reinforcement learning", PhD thesis, University of Cambridge, technical report UCAM-CL-TR-426: <https://www.cl.cam.ac.uk/techreports/UCAM-CL-TR-426.html>. Chapter 9 (search excerpt): <https://humphryscomputing.com/PhD/ch9.html>. Chapter 14 (queried): <https://humphryscomputing.com/PhD/ch14.html>.
- **[W5]** Reid (1979), "An algorithm for tracking multiple targets", *IEEE Transactions on Automatic Control* 24(6), 843–854: <http://dx.doi.org/10.1109/TAC.1979.1102177>. Not read. Described from search excerpts of lecture notes and of one article: <https://users.metu.edu.tr/home405/umut/wwwhome/ee793/files/METULecture6.pdf>, <https://www.vision.rwth-aachen.de/media/course/SS/2016/computer-vision-2/cv2_16-part09-multiobject-tracking2.pdf>, <https://arl.nus.edu.sg/wp-content/publications/Brekke2018_FiniteSetStatistics.pdf>.
- **[W6]** Goldman, Geib & Miller, "A new model of plan recognition", arXiv:1301.6700: <https://arxiv.org/pdf/1301.6700> (authors and the year 1999 from memory). Queried. The paper gives no formula for the probability of an explanation; the product follows from the abduction scheme it adopts.

**Already in this folder, queried again on 2026-11-30**

- [23] Stolcke (1995), summary 112: <https://aclanthology.org/J95-2002.pdf>
- [36] Russell & Zimdars (2003), summary 136: <https://aima.eecs.berkeley.edu/~russell/papers/ml03-qdecomp.pdf>
- [40] Silver & Veness (2010), summary 144: record <https://dspace.mit.edu/handle/1721.1/100395>; the copy that was queried: <https://www.gwern.net/doc/reinforcement-learning/model/2010-silver.pdf>
- Ortega & Braun (2010), summary 55: <https://arxiv.org/pdf/0810.3605>
- Veness, Ng, Hutter & Silver, "Reinforcement learning via AIXI approximation", arXiv:1007.2049, the conference version of summary 60 (search excerpt of its section 5): <https://arxiv.org/pdf/1007.2049>
- McCallum (1995), summary 83: <https://papers.neurips.cc/paper_files/paper/1994/file/d2ed45a52bc0edfa11c2064e9edee8bf-Paper.pdf>

**Books in `BOOKS`**

- Kochenderfer, Wheeler & Wray (2022), *Algorithms for Decision Making* ([3]; summary 05 in `WORK/1_SUMMARIES/BOOKS/`). Used: 16.6 posterior sampling, p. 330; eq. 19.7 belief update, p. 383; 19.6 particle filter, pp. 390–392; 19.7 particle injection, pp. 394–395; 20.2 and 20.3 conditional plans and alpha vectors, pp. 408–411; 21.1 QMDP, pp. 427–429; 22.5 tree search over histories, pp. 457–458. PDF page = printed page + 22.
- Koller & Friedman (2009), *Probabilistic Graphical Models* ([5]; summary 03 in `WORK/1_SUMMARIES/BOOKS/`). Used: 2.1.5 kinds of query, pp. 26–27; 15.2.1 filtering, pp. 652–653; 15.3.3 particle filtering, pp. 667–669. PDF page = printed page + 37.

**Sources of the T3 report referred to by number**

- [22] Rabiner 1989 (summary 110); [23] Earley 1970 and Stolcke 1995 (summaries 111, 112); [26] Pynadath & Wellman 2000 and Geib & Goldman 2009 (summaries 117, 118); [27] George et al. 2021 and Dedieu et al. 2019 (summaries 119, 120); [35] Littman, Cassandra & Kaelbling 1995 (summary 135); [36] Russell & Zimdars 2003 (summary 136); [40] Silver & Veness 2010 (summary 144).

**Summaries referred to by number**

- 37 case-based decision theory; 39 Decision Transformer; 55 the Bayesian control rule; 58 off-policy evaluation with importance ratios; 60 MC-AIXI; 62 and 63 posterior sampling of a world model; 68 predictive state representations; 72 planning and acting under partial observation; 83 nearest sequence memory; 123 U-Tree; 124 prediction suffix trees; 125 context tree weighting; 126 prediction by partial matching; 127 approximate information state; 128 smoothing of language models; 129 hierarchical Dirichlet language model; 159 kernel-based reinforcement learning.
 