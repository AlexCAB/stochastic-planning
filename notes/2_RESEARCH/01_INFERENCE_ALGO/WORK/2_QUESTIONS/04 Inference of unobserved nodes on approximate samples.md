# Inference of unobserved nodes on approximate samples

- **Question:** the knowledge base holds approximate samples, that is samples split as in RC1 005. How can the probabilities of the unobserved nodes be inferred from the observed ones?
- **Refers to:** the manuscript `LIBRARY/ARTICLES/01 Directed Probabilistic Graphical Model.pdf` (the text of all 41 pages was read for this file; the figures were not viewed); [[01 RC1 - Initial algorithm]], note 005 with notes 003, 004, 006 and 008; [[02 RC1 - Recognition algorithm on actors]], for whose phase 4 this file proposes changes.
- **Written:** 2026-12-29
- **Answer in one line:** read every stored count as the count of a piece, glue pieces at a shared node by dividing out the count of that node, and compute in two steps: connect the observed nodes by the smallest joins of fragments, then spread from these joins outward with count ratios. Where the fragments around the evidence form a tree, this is two sweeps of messages.
- **Status:** a proposal with a tested prototype. Nothing in the notes or in the Scala code was changed.
- **How far each kind of claim was checked:**
  - Every number in sections 4, 6, 7 and 8 is from `FILES/split_samples_inference_output.txt`, the output of `FILES/split_samples_inference.py` in the folder of this file (standard library only, a few seconds). It was run on 2026-12-29 with Python 3.12 on `cab-ws`.
  - The algorithm was compared, as exact fractions, with the long way: build every join of fragments, weigh it, add up.
  - "Whole samples" in the tables is the answer of the unsplit base: Formulas 16 and 17 of the manuscript, in the reading of section 3.3 of the recognition note (a sample is a hypothesis only if it holds the observed nodes).
  - Not tested: speed, a real knowledge base, actors, the Scala side, evidence with weights, a base that keeps a long fragment beside its own pieces (section 11, point 1).
  - The published works of section 10 were not opened for this file. Section 10 says how each is used.

How to read the references:

- **RC1 005** is note 005 of [[01 RC1 - Initial algorithm]], **RC1 Q5** its open question 5. **Formula 16** and **section 3.3** without a file name are the manuscript's.
- **EX1 to EX8** and **T1 to T4** are the examples and tests of sections 6 and 7. The prototype prints them under the same names.
- `->` is a THEN edge and `=>` a LINK edge, as in RC1 002. `c(...)` is a stored count, `N` the number of experiences.
- A **ring** is a closed path in a graph when the direction of the edges is ignored. The word is used to keep it apart from the directed cycles of THEN edges.

---

## 1. Summary

1. **What is missing in the sources.** The manuscript computes a conditional distribution by removing outcomes (Formulas 16, 17) and a joint one by multiplying the counts of outcomes that share a value (section 3.3). On split samples the product is wrong in general, because the count of a fragment is the count of a piece and not a factor; and neither source stores which fragments are alternatives and which hold together (section 2).
2. **What the split base has to store.** A count per node, a count per fragment, the number of experiences, and three rules for cutting: only at a node and between two of its sides; never inside a ring of the sample; every node in the same way in all samples (section 3). Then the fragments on one side of a node are alternatives, which is the OR of RC1 005, and a fragment with several edges on one side is its AND.
3. **The join rule.** A join of fragments has the count `product of c(f) / product of c(n)` over the nodes where two of its fragments meet (section 4). It is the rule of RC1 005 with one division added. In the H graph of RC1 005 the division cancels; in EX4 it changes the answer from 0.1 to the correct 0.5.
4. **The algorithm** (section 5). Connect: find the smallest joins that hold all observed nodes. Weigh them by the join rule. Spread: from each join, go outward through the free sides and give every fragment its share `c(f) / c(n)`; add the shares that reach a node. Excluded nodes (the other values of an observed variable, RC1 008) remove the alternatives that hold them. No joined sample is stored.
5. **On the H graph** with the counts as written, observing `e1` gives `e3` 1, `e4` 1, `e5` 0.3, `e6` 0.6 and `e2` 0. The whole samples give 1/3 and 2/3 for `e5` and `e6`. The difference comes from the ten experiences that the count 100 of `e3 -> e4` implies; with 90 the split base returns the whole-sample values exactly (EX1, EX2).
6. **Checked.** On 600 random tree-shaped bases, each cut in three ways, the two sweeps gave the same fractions as building all joins, with several observed nodes and with excluded nodes. A base that is not cut returned the whole-sample values in all 600 (T1).
7. **What splitting costs.** It removes every dependence that passes through a cut node (EX3: 1/3 where the whole samples say 14/15). It also adds something: an answer for combinations never seen whole (EX6), and half the estimation error where the two sides of the cut really are independent (T3).
8. **To confirm:** four decisions, D1 to D4 in section 3.4. The main one is D1, that fragments on one side of a node exclude each other.

## 2. What the two sources give

### 2.1 The manuscript

| Step | Where | What it does | On split samples |
|---|---|---|---|
| Probability of an event | Formula 2 | sum of the probabilities of the outcomes that include the event | needs whole outcomes |
| Conditional distribution | Formulas 16 and 17, algorithm of section 3.2 | removes the outcomes that contradict the evidence, then normalises | needs whole outcomes |
| Joint distribution of a factorized network | algorithm of section 3.3 | for every value, combines the outcomes of the factors that hold it; the count of the result is the product of their counts | this is the local join of RC1 005; see gaps 1 and 2 |
| Inference | section 4.1 | reduce by the evidence, build the joint network, read the marginals | the joint network is too large |

- Section 3.3 states its own limit: the distribution obtained is "only a guess", and an outcome `a - b - c` built from `a - b` and `b - c` is unknown until it is observed.
- Section 6 names the missing piece as future work: build a local joint distribution for the variables of interest from a small part of the model. This file is a proposal for that algorithm.

### 2.2 Note 005

- Four samples over the H graph, `e1` or `e2`, then `e3 -> e4`, then `e5` or `e6`, with counts 5, 10, 25 and 50.
- Split into five single-edge samples with counts 15, 75, 100, 30 and 60.
- A whole sample is restored by multiplying the probabilities of its three edges and normalising over the four samples.
- Two costs are named: less precise probabilities, and the loss of which start led to which end.
- Minimal samples: a single edge, which at a collider is one branch of an OR, and a multi-edge sample such as `(e1, e2, e3) -> e4`, which is an AND.

One number needs a reading. The four samples sum to 90, and `e3 -> e4` has 100. I read it as written: 100 experiences, ten of which hold `e3 -> e4` and are not among the four (decision D3). Section 6.1 also gives the result for 90.

### 2.3 Three gaps

1. **A fragment count is the count of a piece, not a factor.** Multiplying counts is right when the outcomes are rows of a factor, as in section 4 of the manuscript, where they come from conditional tables. The counts of split samples are frequencies of overlapping pieces. Their product counts a shared node once per fragment that holds it. In the H graph every candidate holds the same shared nodes, so the error cancels in the normalisation. With two middle nodes it does not (EX4). For the same reason, products of `count / 280` can be compared only between joins with the same number of fragments.
2. **Nothing says which fragments are alternatives.** With whole samples, `e2` has probability 0 once `e1` is observed. With every node a Boolean variable of its own, as RC1 004 has it, the product of section 3.3 would combine `e1 -> e3` and `e2 -> e3` into one outcome that holds both, because they are in different factors and share the value `e3`. Note 005 gives the rule in words (single edges at a collider are an OR). The base has to carry it.
3. **Size.** The joint network of section 3.3 holds every combination. Inference has to stay near the evidence.

## 3. What the split base has to store

### 3.1 Terms

- **Experience.** One whole sample as it was observed. `N` is their number, counts included.
- **Side.** A node has up to four sides: *before* (THEN edges that end in it), *after* (THEN edges that leave it), *below* (LINK edges from its kids) and *above* (LINK edges to its parents). The prototype prints them as `Tin`, `Tout`, `Lin` and `Lout`.
- **Fragment.** A piece of a sample: the split sample `S^s` of RC1 005. A whole sample is the largest fragment.
- **Alternatives.** The fragments that meet a node on the same side. In one experience at most one of them holds.
- **Open end.** `open(n, side) = c(n)` minus the counts of the fragments on that side: the experiences in which `n` has nothing there, for example a chain that starts at `n`.
- **Join.** Fragments glued at shared nodes, each pair at one node. The "locally joined" samples of RC1 005.

### 3.2 Rules for cutting

These are rules for the learner. Inference relies on them.

- **C1. Cut only at a node, between two of its sides.** The edges that meet a node on one side stay in one fragment. A chain then falls into single edges. A collider keeps each observed set of parents as one fragment: `e1 => e3` and `e2 => e3` as alternatives, `e1 => e3 <= e2` as a third one. These are the minimal samples of RC1 005, and the AND or OR of a collider is stored without a node kind, as RC1 004 wants.
- **C2. Do not cut a ring of the sample.** A sample whose own graph has a ring keeps that ring in one fragment. The living tree of RC1 004 has rings (`leaves -> branches`, both `=> living_tree`), so its four features stay together and the sample is cut only at `living_tree`. EX8 shows what goes wrong otherwise.
- **C3. Cut a node in the same way in every sample.** Then the counts on one side of a node add up to at most its own count.
- **C4. Store** `c(n)` for every node, `c(f)` for every fragment, and `N`. The count of a fragment is the number of experiences that hold exactly this piece on the sides it occupies.

What the rules give:

- **On one side of a node the stored fragments exclude each other,** and `c(f) / c(n)` is the share of the occurrences of `n` that went on as `f` says.
- **Every whole sample is a tree of its fragments.** The join rule of section 4 is a formula for a tree of pieces. For pieces that form a ring there is no such product (section 10).
- **How far to cut stays free,** as RC1 005 asks. A node that is not cut is inside its fragments; with no node cut the base is the set of whole samples.

### 3.3 The H graph under these rules

```text
e1 --> |       | --> e5
       e3 --> e4
e2 --> |       | --> e6
```

| Stored | Value |
|---|---|
| Nodes | `e1` 15, `e2` 75, `e3` 100, `e4` 100, `e5` 30, `e6` 60; `N` = 100 |
| Fragments | `e1 -> e3` 15, `e2 -> e3` 75, `e3 -> e4` 100, `e4 -> e5` 30, `e4 -> e6` 60 |
| Alternatives | before `e3`: `e1 -> e3` or `e2 -> e3`; after `e4`: `e4 -> e5` or `e4 -> e6` |
| Open ends | before `e3`: 10; after `e4`: 10 |

The two open ends are the ten unlisted experiences seen from each side. The base no longer knows that they are the same ten.

### 3.4 Decisions to confirm

- **D1. Fragments on one side of a node are alternatives.** This follows RC1 005 (single edges at a collider are an OR) and the recognition note, where the readings of one piece of evidence have weights that sum to 1. It needs rule C1. The other reading is that fragments on one side may hold together unless told otherwise. That is what the product of section 3.3 does and what RC1 Q5 asks about; sections 6.6 and 11 (points 2 and 5) show the difference.
- **D2. Node counts and `N` are stored.** RC1 005 lists only sample counts. Without `c(n)` the shared node cannot be divided out.
- **D3. The count 100 of `e3 -> e4`** is read as ten unlisted experiences.
- **D4. The result is a share of experiences:** of the experiences that hold the observed nodes, the share that also holds the node. A node that no join connects to the evidence is reported as not reached. Whether it then keeps its prior `c(n) / N`, as the recognition note says for such nodes, is left to the caller.

## 4. The join rule

```
count(join) = product of c(f) over the fragments of the join
              / product, over the nodes n of the join, of c(n) ^ (fragments of the join at n - 1)

exactly this sample and nothing more:   the same, times open(n, side) / c(n) for every side left empty
```

- **Why.** Cutting at `n` says that what holds on one side of `n` does not depend on what holds on another side. Two fragments `f` and `g` that meet at `n` then hold together in `c(n) · c(f)/c(n) · c(g)/c(n) = c(f) · c(g) / c(n)` experiences.
- **Inside one fragment nothing is assumed.** A single node has its own count and a single fragment its own count.
- **Compared with RC1 005.** The note multiplies `c(f) / 280` over the edges and normalises. Divided by the shared nodes instead of by 280, the products are already counts out of `N`, and joins of different length can be compared.

The estimate behind every answer of this file:

```
S(A)            = sum of count(J) over the smallest ring-free joins J that hold every node of A
P(n given E)    = S(E with n) / S(E)
```

`S(A)` estimates the number of experiences that hold all nodes of `A`. It is Formula 2 with joins in the place of stored outcomes. Excluded nodes take out the joins that hold them (section 5.4).

**EX1, the samples of RC1 005 rebuilt** (counts out of 100):

| Sample | Stored | Join rule |
|---|---|---|
| `e1 -> e3 -> e4 -> e5` | 5 | 4.5 |
| `e1 -> e3 -> e4 -> e6` | 10 | 9 |
| `e2 -> e3 -> e4 -> e5` | 25 | 22.5 |
| `e2 -> e3 -> e4 -> e6` | 50 | 45 |
| `e3 -> e4` alone (assumed for the ten) | 10 | 1 |
| `e1 -> e3 -> e4`, nothing after | 0 | 1.5 |
| `e2 -> e3 -> e4`, nothing after | 0 | 7.5 |
| `e3 -> e4 -> e5`, nothing before | 0 | 3 |
| `e3 -> e4 -> e6`, nothing before | 0 | 6 |

- The nine rows sum to 100 in both columns.
- The split base puts 18 of 100 on four combinations that were never stored. It cannot know that a missing start and a missing end went together.
- **With 90 for `e3 -> e4`** the join rule returns 5, 10, 25 and 50 exactly (EX2). In the four samples of the note the end does not depend on the start (5 to 10 as 25 to 50), so splitting loses nothing there. The restored values of the note, 0.056, 0.111, 0.278 and 0.556, are the stored counts over 90; they differ from 0.05, 0.1, 0.25 and 0.5 only because those are over 100.

## 5. The algorithm

### 5.1 Input and output

| | |
|---|---|
| Base | `c(n)`, `c(f)`, `N`; for every node and side the fragments that meet it there |
| Evidence | observed nodes `E+`; excluded nodes `E-`, the other values of an observed variable (RC1 008). Everything else is unobserved. |
| Result | for every node reached, the share of the experiences holding the evidence that also hold it; the joins that connect the evidence, with their weights; the weight of the evidence `S(E+) / N`; or the report that no join holds the evidence |

### 5.2 Three phases

```
1 Connect   find the smallest ring-free joins J that hold every node of E+ and no node of E-
              search from one observed node through the fragments, alternative by alternative
              drop a join if one of its fragments could be removed without losing an observed node
              none found: report that no join holds the evidence

2 Weigh     w(J) = count(J) by the join rule,
                   times, for every free side of J, the share that leads to no excluded node   (5.4)
            weight of the evidence = sum of w(J) / N
            posterior of J         = w(J) / sum of w

3 Spread    under J every node of J has probability 1
            from every node x of J, through every free side of x, for every alternative f on that side
            that brings no node the branch already holds:
                q(f) = q(x) · c(f) / c(x)                      corrected for excluded nodes (5.4)
                every other node y of f:  add q(f) to P(y under J)
                                          go on from y through its other sides
            end a branch at the depth limit, or when q falls below a threshold

Result      P(n) = sum over J of posterior(J) · P(n under J), at most 1
```

- **Connect is exact filtering by history (RC1 003) for a split base.** With whole samples a connecting join is one stored sample, and phases 1 and 2 correspond to the table of matching places of the recognition note.
- **A join larger than needed is not built in phase 1.** What lies beyond the evidence is handled in phase 3 by sums, without listing combinations.
- **Shares add where a node is reached by several routes.** Two routes to one node would form a ring together, and by C2 no experience holds a ring that is not inside one fragment, so the routes exclude each other.
- **The same phases serve LINK and THEN, upward and downward, past and future.** A side is a side.

### 5.3 The message form on a tree

When the graph around the evidence has no ring, phases 1 to 3 are two sweeps of messages. Each side of a node sends one number in each sweep.

```
r(f, n)      = c(f) / c(n)
behind(n, s)   the nodes that can be reached through side s of n
behind f       the other nodes of f and what can be reached through their other sides

collect, towards one observed node o:
A(f, n) = 0   if f holds an excluded node, or if an observed node behind (n, s) is not behind f
        = product of B(x, t) over the other nodes x of f and the sides t of x that f does not occupy
B(n, s) = sum of r(f, n) · A(f, n) over the fragments f on side s
          + open(n, s) / c(n)   if no observed node is behind (n, s)

weight of the evidence = c(o) / N · product of B(o, s) over the sides of o

distribute, away from o, starting with mass 1 at o:
q(f)    = mass at x · r(f, x) · A(f, x) / B(x, s)      f on side s of x; x was not reached through s
P(y)   += q(f)                                         every other node y of f; q(f) is the mass at y
```

- **`B` is the support of a side:** the share of the occurrences of the node in which this side agrees with the evidence behind it. A side with no evidence behind it has `B = 1` and needs no message, so the collect sweep runs only between the observed and excluded nodes.
- **A support of 0 at a side of the observed node `o`** means that no join holds the evidence. Following the zeros back along the collect sweep leads to the side where two alternatives would both be needed; in EX7 it is the side above `o2c`. The prototype reports only that no join was found.
- **Distribute is the spreading of phase 3.** With one observed node and nothing excluded it is the only sweep, and `P(y)` is the product of the ratios on the way to `y`, added over the alternatives that bring `y`.

### 5.4 Excluded nodes

An alternative that holds an excluded node is dropped. That changes more than its own side: a route that would mostly lead to the excluded node becomes less likely as a whole. The collect sweep carries this back. In the two-route base of EX4 with `e1` observed and `e6` excluded, `m2` always leads to `e6`, so its support is 0 and `m1` gets the whole mass. A purely local renormalisation at `m2` would leave `m1` at 0.5.

### 5.5 Rings

| Kind of ring | Example | What is done | Checked |
|---|---|---|---|
| Made of alternatives | `leaves` to `drawn_tree` or `living_tree`, both to `tree` | nothing special: the routes are alternatives and their shares add | EX6: the two sweeps equal the long way |
| Inside one sample | `a => b, c; b, c => d` | not cut (C2) | EX8 |
| Formed by fragments of different samples | random bases of T2 | every branch carries its trail, the nodes it holds, and takes no fragment that brings one of them again | T2 |

- **A trail** makes a message a set of nodes plus a number. It is needed only where the graph around the evidence has rings, and its length is bounded by the depth limit.
- **Without trails,** numbers only, the spreading counts some mass twice where routes form rings. In T2 the two were close on average; in EX8 with the ring cut, numbers only gave 1.0 where 0.6 is right.
- **Directed cycles of THEN edges in the base** are rings for this purpose. The trail and the depth limit end them.

### 5.6 Cost

- **Spread and the two sweeps** handle each fragment within the horizon once per sweep. The work grows with the number of fragments near the evidence, not with the number of joins.
- **Connect** is a search. It is short when the observed nodes are the concrete nodes of one event, which one fragment or a few hold. It grows when observed nodes are far apart with many routes between them; on a tree the collect sweep replaces the search.
- **Anytime.** After phase 2 the weighted joins are known. Phase 3 can stop at any depth; what it has not reached is reported as not reached.

### 5.7 Against the three steps of the manuscript

| Manuscript | Here |
|---|---|
| remove the outcomes that contradict the evidence (section 3.2) | drop the alternatives that hold an excluded node; keep the joins that hold the observed nodes |
| multiply the outcomes that share a value (section 3.3) | multiply ratios `c(f) / c(n)` along a join; fragments on one side of a node are never multiplied with each other |
| read the marginals from the joint network (section 4.1) | add the shares that reach a node |
| the joint network is stored | no joined outcome is stored |

## 6. Worked examples

All numbers are from the prototype. "Split" is the proposed algorithm on the base cut at every node that the rules allow. In every example the two sweeps, the version with trails and the long way gave the same fractions, except in EX8 with the ring cut.

### 6.1 EX1 and EX2: the H graph of RC1 005

| Observed | Node | Whole samples | Split, `e3 -> e4` = 100 | Split, `e3 -> e4` = 90 |
|---|---|---|---|---|
| `e1` | `e3`, `e4` | 1 | 1 | 1 |
| | `e5` | 1/3 | 0.3 | 1/3 |
| | `e6` | 2/3 | 0.6 | 2/3 |
| | `e2` | 0 | 0 | 0 |
| `e5` | `e1` | 1/6 | 0.15 | 1/6 |
| | `e2` | 5/6 | 0.75 | 5/6 |
| | `e6` | 0 | 0 | 0 |
| `e1`, `e5` | `e3`, `e4` | 1 | 1 | |
| `e4` | `e1`, `e2`, `e5`, `e6` | 0.15, 0.75, 0.3, 0.6 | 0.15, 0.75, 0.3, 0.6 | |

- **With 100,** a tenth of the mass goes to "nothing after `e4`" and to "nothing before `e3`".
- **`e2` is 0 after `e1`** because both edges are alternatives before `e3`.
- **Observing `e4`** returns the stored ratios. Nothing is joined, so nothing is assumed.
- **Weight of the evidence:** 15/100 for `e1`, 30/100 for `e5`, 4.5/100 for both together.

### 6.2 EX3: the same fragment counts, but the end depends on the start

Samples: `e1 … e5` 14, `e1 … e6` 1, `e2 … e5` 16, `e2 … e6` 59. The five single edges have the counts of EX2.

| Base | Fragments | `e5` given `e1` | `e6` given `e1` |
|---|---|---|---|
| Whole samples | 4 | 14/15 = 0.933 | 1/15 |
| Cut at every node | 5 | 1/3 | 2/3 |
| Cut at `e3` only | 4 | 1/3 | 2/3 |
| Not cut | 4 | 14/15 | 1/15 |

- **This is the second cost of RC1 005,** the lost sequence, as a number.
- **Cutting at `e3` alone already loses it.** A dependence survives only inside a fragment that holds both of its ends.
- **The join rule rebuilds** the four samples as 5, 10, 25 and 50 where 14, 1, 16 and 59 are stored. The ratio of stored to rebuilt count (2.8 for the first) is the sign that the cut is wrong here (section 8).

### 6.3 EX4: two routes

Samples: `e1 -> m1 -> e5` 10, `e1 -> m2 -> e6` 10, `e2 -> m2 -> e6` 80.

| Observed `e1` | Whole samples | Split, join rule | Product of counts, normalised |
|---|---|---|---|
| `e5` | 0.5 | 0.5 | 0.1 |
| `e6` | 0.5 | 0.5 | 0.9 |

The edge `m2 -> e6` has count 90 because of the traffic from `e2`. Divided by `c(m2)` = 90 it becomes the ratio 1, and both routes get 10/20.

### 6.4 EX5: one collider that is AND and OR (RC1 004)

`S_1: e1 => e3` (4), `S_2: e2 => e3` (3), `S_3: e1 => e3 <= e2` (2). By C1 these three are the fragments.

| Evidence | `e3` | `e2` | `e1` |
|---|---|---|---|
| `e1` observed | 1 | 1/3 | |
| `e1` and `e2` observed | 1 | | |
| `e1` observed, `e2` excluded | 1 | | |
| `e3` observed | | 5/9 | 2/3 |

These are the whole-sample values, and the first three rows are those of EX2 of the recognition note.

### 6.5 EX6: the tree of RC1 004 with a level above it

Samples: a drawn tree in a book (2), a living tree in a forest (3), a living tree in a garden (1), a drawn tree in a garden plan (2). Each has `drawn_tree` or `living_tree`, then `=> tree`, then `=> book`, `forest` or `garden`. The base is cut at `drawn_tree`, `living_tree` and `tree`; `leaves`, `branches`, `root` and `soil` are not cut, by C2. Seven fragments replace four samples.

| Evidence | Node | Whole samples | Split |
|---|---|---|---|
| `leaves` | `drawn_tree`, `living_tree` | 1/2, 1/2 | 1/2, 1/2 |
| | `tree` | 1 | 1 |
| | `book`, `forest`, `garden` | 1/4, 3/8, 3/8 | 1/4, 3/8, 3/8 |
| `leaves`, `garden` | `drawn_tree` | 2/3 | 1/2 |
| `leaves`, without `paper` | `living_tree` | 1 | 1 |
| | `book`, `forest`, `garden` | 0, 3/4, 1/4 | 1/4, 3/8, 3/8 |
| `soil`, `book` | `living_tree`, `leaves`, `tree` | no sample holds both | 1 |

- **`leaves` alone.** With one observed node the split base gives the whole-sample values. `tree` gets both alternatives back, 1/2 + 1/2.
- **`leaves` with `garden`, and `leaves` without `paper`.** The base was cut at `tree`, so what is above `tree` no longer depends on which tree it was.
- **`soil` with `book`.** A living tree in a book was never stored. The whole samples have no answer. The split base joins the living-tree fragment with `tree => book` and gives the join the count 1 of 8.

### 6.6 EX7: a shared feature (RC1 006, RC1 Q5)

`S_1: o1c, o2c => o1` (3), `S_3: o2c, o3c => o2` (5), and in the second case `S_2`, which holds both (1). By C1 the sample `S_2` is one fragment, because `o2c` has both of its upward edges on one side.

| Case | Evidence | Result |
|---|---|---|
| without `S_2` | `o1c` | `o1` 1, `o2c` 1, `o2` 0, `o3c` 0 |
| without `S_2` | `o1c`, `o2c`, `o3c` | no join holds this evidence |
| with `S_2` | `o1c` | `o2` 1/4, `o3c` 1/4 |
| with `S_2` | `o1c`, `o2c`, `o3c` | `o1` 1, `o2` 1 |

- **This is RC1 006 as stated:** observing `o1c` moves `o2` only if a sample connects them.
- **In the second row** the conflict is above `o2c`, where `S_1` and `S_3` are alternatives. Under D1 the base has never seen the three together, and the algorithm says so. Section 11, point 2, lists what can be done then.

### 6.7 EX8: a ring that is cut

Samples: `a => b, c; b, c => d` (6) and `a => b => d2` (4). `a` is observed.

| Node | Whole samples | Ring kept (C2) | Ring cut, all joins built | Ring cut, trails | Ring cut, numbers only |
|---|---|---|---|---|---|
| `c` | 0.6 | 0.6 | 0.27 | 0.84 | 1.0 |
| `d` | 0.6 | 0.6 | 0.27 | 0.24 | 1.0 |
| `d2` | 0.4 | 0.4 | 0.73 | 0.4 | 0.4 |

When the ring is cut, the two fragments of the first sample meet at two nodes, and no version of the computation recovers the count. With C2 the first sample stays whole and all values are exact.

## 7. Tests on random bases

Random bases with 5 to 8 nodes and 4 to 7 samples; every sample is a random connected piece of a random graph with THEN and LINK edges and has a random count from 1 to 9. Each query takes 1 to 3 observed nodes from one sample and 0 to 2 excluded nodes from outside it. Distances are absolute differences of probability, per unobserved node.

| Test | Bases | What was compared | Result |
|---|---|---|---|
| T1 | 600 tree-shaped, each cut at every node, at half of the nodes, and not at all; 415 queries with several observed nodes, 375 with excluded nodes | two sweeps, the version with trails, and all joins built | equal as exact fractions in all 1,800 |
| T1 | the same, not cut | the base against the whole samples | equal in all 600 |
| T2 | 600 whose graph has rings (every sample still a tree), cut at every node; 391 queries with several observed nodes, 370 with excluded nodes; in 287 some join closes a ring | distance from the whole samples | trails: mean 0.181, median 0.103. All ring-free joins built: mean 0.189, median 0.114 |
| T2 | the 80 queries of T2 with one observed node and nothing excluded | distance from the whole samples | numbers only: mean 0.118. Trails: mean 0.108 |
| T4 | the bases of T1 | distance of the split base from the whole samples | cut at every node: mean 0.130, median 0, 90th percentile 0.42. Cut at half of the nodes: mean 0.073, 90th percentile 0.29. Not cut: 0 |

- **T1** says that the messages compute the join model exactly on trees, and that the model contains the whole-sample base as its uncut case.
- **T2** says that on graphs with rings the local version with trails is as close to the whole samples as building every join.
- **T4 and the distances of T2 are large because of the bases, not the algorithm.** A random piece with a random count has no regularity that a join could use, so these bases are a hard case for splitting. The numbers show what the cut loses when samples are unrelated: about half of the node probabilities do not move, one in ten moves by more than 0.4.

**T3, whole or split when the base is learned from `N` random experiences.** World: a start `a1`, `a2` or `a3` (probabilities 0.6, 0.3, 0.1), then `m`, then an end `b1`, `b2` or `b3`. Error is the mean absolute difference between the estimate and the true probability of the end given the start, over 400 repetitions.

| `N` | End independent of start: whole | split at `m` | End depends on start: whole | split at `m` |
|---|---|---|---|---|
| 30 | 0.152 | 0.064 | 0.104 | 0.311 |
| 100 | 0.078 | 0.035 | 0.057 | 0.311 |
| 300 | 0.044 | 0.020 | 0.032 | 0.311 |
| 1,000 | 0.024 | 0.012 | 0.018 | 0.311 |
| 3,000 | 0.014 | 0.007 | 0.011 | 0.311 |

- **Where the sides are independent,** the split base has about half the error at every `N`, because every start contributes to the estimate of every end.
- **Where they are not,** its error does not shrink with more experience.
- **At `N` = 30** a start had not occurred at all in 15 and 14 of the 1,200 cases. The whole samples then have no answer, and the split base has one.

## 8. What splitting costs, and where to cut

- **The cost is one assumption per cut:** the sides of the cut node are independent given the node. EX3 and the right half of T3 are worlds where it is false.
- **The gain is twofold.** The base is smaller (RC1 005). And where the assumption holds, estimates are better and unseen combinations get an answer (T3; EX6, `soil` with `book`). RC1 Q2 asks whether exact filtering can lose valuable experience. On whole samples it can: a history never seen whole gets no answer. A cut at a node whose sides are independent is the remedy.
- **A test the learner can run before cutting at a node:** rebuild each sample by the join rule and compare with its stored count. Ratios near 1 for all samples through the node mean the cut loses nothing (EX2: exactly 1). Ratios far from 1 mean a dependence passes through the node (EX3: 2.8 and 0.1), and the node should stay inside its fragments (for some of the samples only: section 11, point 1). A chi-squared or mutual-information test on the same two numbers can give the threshold. Published forms of this decision are the dependence trees of [Chow 1968](https://doi.org/10.1109/TIT.1968.1054142) (not read in full) and the dependence test of the hierarchical chunking model, both described in sections 2.4 and 3.2 of [[03 Sample and knowledge base - definitions and similar ideas]].
- **All approximation stays at learning time,** as RC1 003 asks. The inference above adds none on a tree.

## 9. Fit with the notes

| Point | What this file gives |
|---|---|
| RC1 003, exact filtering by history | Phase 1: only joins that hold every node of the history count. A fragment that merely continues from the last node is used with its ratio. |
| RC1 005, local joins | The join rule of section 4. |
| RC1 006, dependent concrete nodes | Dependence exists where a fragment holds both nodes, or a join connects them (EX7). |
| RC1 008, three states of a variable | observed, excluded, unobserved; section 5.4. |
| RC1 Q1, samples that match the history only in part | In a split base the ratio `c(f) / c(n)` at the node where a fragment is attached is the discount. No further weight is needed. |
| RC1 Q2 | Section 8. |
| RC1 Q3, reward of a split sample | Not treated here. |
| RC1 Q4, RC1 Q5 | EX7 and section 11, point 2. T4 compares the same base stored whole and split, which is the test Q4 asks for, on random bases and not on a real model. |

**Phase 4 of the recognition note.** That phase attaches split samples with the weight `P(b) · min(1, count(S) / n(b))`, takes the smallest weight over the abstract bottoms, and caps a sum at 1. Proposed changes:

- **The ratio** becomes `c(f) / c(b)` with `c(b)` the count of all occurrences of `b`.
- **The cap is not needed** when C1 holds, because the shares on one side sum to at most 1. EX7 of that note has `p => q` 6, `p => q2` 4 and `p, z => u` 5 above a node `p` with count 10. That is more than 10, so some experiences hold two of them, and under C1 they would be stored as one fragment each.
- **An unobserved co-parent no longer blocks.** A fragment `p, z => u` reached from `p` brings `z` as expected. It is dropped only if `z` is excluded.
- **The tier mark stays useful.** Every value that comes from a join of two or more fragments rests on the assumption of the cut and should be marked as such.

**Actors.** A node needs its own count and, per side, its fragments with counts; it already holds per-sample data. The collect sweep is one message per side between the observed nodes, and the spread is the `Raise` and `Expect` pattern of the recognition note with a number, and where needed a trail, in each message. I did not design the protocol further.

**One experience or several things at once.** The algorithm answers for one experience. The weight of the evidence allows the other reading to be compared: if `S(E) / N` for the whole evidence is smaller than the product of the weights of its parts, the parts are better read as separate groups in the sense of the recognition note. Untested.

## 10. Where the parts come from

Coverage: none of the published works below was opened for this file; each is marked and is described from prior knowledge. Their DOIs were resolved and the titles compared. The pages of the book were checked in the PDF of the library. The summaries of the library are named by title and were not re-read. I did not search the literature for this file, so closer published counterparts may exist.

| Part | Published form | Source |
|---|---|---|
| Join rule: product of the pieces over the product of the shared parts | the distribution of a calibrated clique tree; decomposable models | [[03 Probabilistic Graphical Models summary]]: Koller and Friedman, p. 347 (running intersection), p. 362 and 363 (clique tree invariant, Definition 10.6). [Lauritzen 1988](https://doi.org/10.1111/j.2517-6161.1988.tb01721.x) (not read in full). [Darroch 1980](https://doi.org/10.1214/aos/1176345006) (not read in full) |
| Why a ring that is cut cannot be rebuilt by a product | maximum-likelihood parameters have a closed form only for chordal Markov networks; otherwise an iterative fit is needed | Koller and Friedman, p. 943 and p. 998. [Deming 1940](https://doi.org/10.1214/aoms/1177731829) (not read in full) |
| Two sweeps of messages on a tree | belief propagation, the sum-product algorithm | [[95 A Computational Model for Combined Causal and Diagnostic Reasoning in Inference Systems summary]], [[26 Factor Graphs and the Sum-Product Algorithm summary]] |
| Sum over alternatives, product over the sides of a node | AND/OR search spaces; sum and product nodes; And-Or graphs | [Dechter 2007](https://doi.org/10.1016/j.artint.2006.11.003) (not read in full); [[99 Sum-Product Networks A New Deep Architecture summary]]; [[102 A Stochastic Grammar of Images summary]] |
| Numbers-only spreading on a graph with rings | loopy belief propagation | [[96 Loopy Belief Propagation for Approximate Inference An Empirical Study summary]] |
| Probability of a conjunction from the counts of stored pieces | query answering from frequent itemsets; families of itemsets that form a junction tree | [Pavlov 2003](https://doi.org/10.1109/TKDE.2003.1245281) (not read in full); [Tatti 2008](https://doi.org/10.1007/978-3-540-87481-2_31) (not read in full) |
| Where to cut | dependence trees; positions of a chain event graph; contexts of variable length | [Chow 1968](https://doi.org/10.1109/TIT.1968.1054142) (not read in full); [[28 Conditional Independence and Chain Event Graphs summary]]; [[124 The Power of Amnesia Learning Probabilistic Automata with Variable Memory Length summary]] |
| Fragments of every size in one store | data-oriented parsing; features on growing subgraphs | [Bod 1992](https://doi.org/10.3115/992383.992386) (not read in full) and [Della Pietra 1997](https://doi.org/10.1109/34.588021) (not read in full), both in [[03 Sample and knowledge base - definitions and similar ideas]] |

Two of these are closest to the question. [Pavlov 2003](https://doi.org/10.1109/TKDE.2003.1245281) (not read in full), as I recall it, estimates the probability of a conjunction of binary attributes from stored itemset counts and compares an independence model, a tree model and a maximum-entropy model built only on the attributes of the query. [Tatti 2008](https://doi.org/10.1007/978-3-540-87481-2_31) (not read in full), as I recall it, selects itemsets so that they form a junction tree, for which the product formula is exact. Both should be read before this file is relied on for a claim of novelty.

## 11. Open points and limits

1. **A long fragment kept beside its own pieces.** C3 cuts a node in one way for all samples. RC1 005 also wants part of the samples kept whole while others are split at the same node, for example to keep `e1 … e5` of EX3 as an exception. That needs a rule for which piece to use, most likely the longest stored fragment that fits, as in models with contexts of variable length, and counts that do not double. It is not in the prototype.
2. **Evidence that no join holds** (EX7, second row). Three options, none tested: report it and let the planner read the evidence as separate groups, as the recognition note does for a group that is not exact; drop the observed node with the weakest support and report it; or allow one join between two alternatives at the conflict side, with a weight below any stored fragment there. The third is the local join of RC1 Q5.
3. **Positions and repeated values.** A node is in an experience once. Steps, clone nodes and the position inside a chunk are the subject of the recognition note; this file works on nodes.
4. **Rings formed by fragments of different samples.** The trail version is tested on small random bases only (T2), and its distance from the whole samples there is dominated by the cut itself. A base with many such rings near the evidence may need the joins of that part built explicitly.
5. **The other reading of D1.** If fragments on one side may hold together, the sum at a side turns into a combination of independent parts, the counts have to be inclusion counts, and the algorithm becomes belief propagation on a network with independent causes. The numbers of this file do not carry over.
6. **Small counts.** A ratio from three observations is used like one from three thousand. Smoothing ([[128 An Empirical Study of Smoothing Techniques for Language Modeling summary]]) or a count carried with each result would address it.
7. **Uncertain evidence.** Observed nodes are certain here. Recognition weights can be used by running the phases per reading and mixing the results, since everything after phase 2 is linear in the weights. Untested.
8. **Unreached nodes** (D4) and **reward** (RC1 Q3) are left open.
9. **Not tested:** speed, a real knowledge base, actors, the Scala side.

## 12. Sources

- **Manuscript:** `LIBRARY/ARTICLES/01 Directed Probabilistic Graphical Model.pdf`, sections 2.1 to 2.5, 3.1 to 3.4, 4.1, 6 and appendix B. Summary: [[01 Directed Probabilistic Graphical Model summary]] (not re-read).
- **Notes:** [[01 RC1 - Initial algorithm]] (version of 2026-12-29, 17,180 bytes), [[02 RC1 - Recognition algorithm on actors]], [[03 Sample and knowledge base - definitions and similar ideas]].
- **Prototype:** `FILES/split_samples_inference.py` and its output `FILES/split_samples_inference_output.txt`, in the folder of this file. `python split_samples_inference.py` reruns everything. In the code the two sweeps are `post_collect_distribute`, the version with trails is `post_general`, the long way is `post_enum`, and the whole-sample answer is `post_true`.
- **Book:** Koller and Friedman, Probabilistic Graphical Models, `LIBRARY/BOOKS/probabilistic graphical models.pdf`; printed pages 347, 362, 363, 943 and 998 (add 37 for the page of the PDF).
- **Published works:** listed with their links in section 10.
