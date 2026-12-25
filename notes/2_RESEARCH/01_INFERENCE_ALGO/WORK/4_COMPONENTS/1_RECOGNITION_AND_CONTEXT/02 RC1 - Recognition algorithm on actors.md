# Recognition algorithm on the actor model (RC1)

- **Continues:** [[01 RC1 - Initial algorithm]], notes 001 to 008 and the thoughts under "Algorithm description". Context update and history weights (note 009) are the next piece of work; only their interface is given here (section 8).
- **Read for it:** the notes in `WORK/4_COMPONENTS` ([[01 RC1 - Initial algorithm]], [[01 LW1 - Initial algorithm]], [[01 PA1 - Initial algorithm]]); `WORK/3_IDEA_ANALYSIS` (T1 to T3 with their three analyses); [[02 pe-planner-mpi Scala Pekko codebase - project context]]; also [[01 How other works weight a history]] and [[03 Sample and knowledge base - definitions and similar ideas]].
- **Written:** 2026-12-25
- **Status:** a design with a tested prototype. Nothing was changed in the Scala code.
- **How far each kind of claim was checked:**
  - The protocol was run as a Python prototype, `FILES/recognition_prototype.py` next to this note: node objects and a planner object that only exchange messages, with the messages delivered in random order. Its result was compared with a direct computation on the samples. Every number in sections 3.1, 5.6, 6, 7 and 10 is from its output, `FILES/recognition_prototype_output.txt`. The prototype uses the standard library only.
  - The planner's weighing function is shared by the prototype and the direct computation, so the comparison tests matching, raising, joining and expectation. The weighing itself is checked by the examples EX3 and EX5, which have expected values in the earlier analyses.
  - Statements about the Scala code come from the project context document (code read on 2026-11-14). I did not see the code. Section 9 has to be checked against it.
  - Pekko's delivery rules are from the Pekko documentation (section 12).
  - Not in the prototype: the cap per leaf, the list of observed values that no place explains, deadlines, the `Step` states.
  - Not tested: speed, a real knowledge base, anything on the Scala side.

How to read the references:

- **RC1 004** is note 004 of [[01 RC1 - Initial algorithm]], **RC1 Q5** its open question 5. **PA1** and **LW1** are the other two component notes.
- **T1-5.7**, **T2-4.3** and **T3-4.6** are sections of [[02 T1 - Analysis of Initial Idea]], [[04 T2 - Analysis of Ideal knowledge base]] and [[06 T3 - Analysis of Improvements notes]].
- **EX1 to EX7** are the examples of section 6. The prototype prints them under the same names.
- The terms of RC1 002 are used as they stand. New terms are defined in section 3. A "step" in this note is a step of a stored sample; the plan's step states of the code are written `Step`.

---

## 1. Summary

Recognition answers one question per event: which stored steps does this event match, and which nodes lie above them. The planner runs five phases, one after another:

1. **Match.** Every concrete node of an observed value compares each of its samples with the event. The stored step has to agree with the event on every IO variable that both have (RC1 008). Samples are filtered here and nowhere else, and it takes no message between nodes.
2. **Weigh.** The planner collects the matching steps, drops those that explain only a part of what another one explains, groups the rest by the evidence they share, and normalises the weights within each group.
3. **Raise.** The matching steps travel up the LINK edges of their own sample. An abstract node stores what it receives and passes on only what is new to it. The nodes reached, with what they hold, are the recognition DAG.
4. **Join** (optional). Samples that start at an abstract node, which is what splitting produces (RC1 005), are attached where that node is active.
5. **Expect** (optional). The unobserved part of every matching step is marked as expected (RC1 006).

What comes out:

- **In the planner:** the table of matching steps with weights that sum to 1 within each group of evidence, the groups, and the top nodes.
- **In every node reached:** the matching steps it takes part in, each with its weight, the kids that delivered it, and whether the node has evidence below it or is only expected. Its probability is a sum over distinct stored steps, so no evidence is counted twice.

Checked in the prototype:

- **Same result as the direct computation** in 1,200 random event sequences (2,000 events), each run under three random delivery orders.
- **Earlier expected values reproduced:** rule (a) of T3 appendix L in the four rows where it has an answer (EX3), and the weights 1/4, 1/3, 1/2, 1 of T2 appendix D (EX5).
- **Messages follow edges, not paths.** On the graph of T1 appendix F with 72 LINK edges and 1,024 leaf-to-top paths, 72 messages go upward.

Five decisions in the design are yours to confirm. Section 2.2 lists them as D1 to D5.

## 2. What the notes ask for, and what was decided

### 2.1 Requirements

| Source | What it asks | In this design |
|---|---|---|
| RC1 001 | A messaging algorithm that builds the recognition DAG from the concrete nodes up to the top abstract nodes | Sections 4 and 5. Extending and shrinking the context are not in this note; section 8 gives the hand-off. |
| RC1 002 | The recognition DAG is separate from the planning graph and is used to update it | Recognition writes only its own part of a node's state. It reads nothing from the plan. |
| RC1 003 | Exact filtering; all approximation at learning time | A stored step matches or it does not. No similarity. A partial match exists only where the learner stored a smaller sample. |
| RC1 004 | AND and OR colliders come from the samples; one node can be both | No node kind is needed. Kids that deliver the same stored step are an AND, kids that deliver different stored steps are an OR (EX2). |
| RC1 005 | Split samples joined locally | Phase 4 (section 7), kept apart and marked, because it is approximate by RC1 005's own account. |
| RC1 006 | Concrete nodes are dependent only where a sample connects them | Dependence is carried by the stored step itself. Phase 5 marks what a matching step implies beyond the evidence (EX4). |
| RC1 007 | State and choice nodes; no special kinds in code | The algorithm looks at one distinction only, concrete or abstract. The agent's own action is recognised as an event like an observation (section 8.4). |
| RC1 008 | Three states of an input variable: observed value, other value, unobserved | The matching rule of section 3.2. |
| RC1, thoughts | The planner orchestrates step by step; active nodes mark the next ones; unconnected samples start a new sequence tree | Phases started and closed by the planner. Continuation and new roots: section 8.2. |
| T1-5.7 | No forwarding per path, a join of the evidence, termination when pruning, stale messages, no dependence on arrival order, a deadline | Sections 5.4 and 5.6. |
| T2-4.3, T3-4.3 | The unit to activate is a place in a sample; the variables are IO variables at one place | Adopted (section 3). |
| T3-4.6 | Exact case by sample sets, taken once per step; every piece of evidence reaches a node once | Adopted. The join is done at the leaves, which removes the counting pass that T3-6.4 proposed for abstract nodes. |
| T3-4.7 | A position inside an abstract node that spans several steps; weights in place of removal | The step index gives the position. The weight function is a hook (section 8.3). |
| Project context §8 | The active sample set is never narrowed; the total is the number of samples, not the sum of counts | Narrowed at the leaves. The total has to be the sum of counts (the bug named under T1-4.2). |

### 2.2 Decisions to confirm

- **D1. A step index inside every sample.** Each node of a sample without kids in it gets a step when the sample is added, and stores which other such nodes share that step. It is derived from the sample's own THEN and LINK edges (section 3.1) and holds order only, not time. I found no way to keep the three evidence states of RC1 008 for sequence samples without it; T2-4.3 and T3-4.3 reach the same point.
- **D2. A node occurs once in a sample.** This is the clone rule of the note under T1-4.3. The manager should reject a sample that breaks it.
- **D3. Exactness is per step and on shared variables.** A stored step matches when it agrees with the event on every variable both have and holds at least one observed value. A step that says nothing about an observed variable is silent, not contradicted. A sample is never excluded as a whole: a sequence sample holds other values of the same variable at its other steps.
- **D4. A step that explains a strict part of what another explains is dropped.** This gives rule (a) of T3 appendix L and the AND reading of RC1 004. The cost: where samples differ in which variables they record, a continuing step that explains less loses to a new one that explains more. Section 11, point 1, has the soft alternative.
- **D5. The planner weighs.** Weights are computed in the planner from the leaves' reports, not by messages between nodes. All arithmetic is then one pure function, and the upward messages carry final weights. The cost: the planner sees every matching step of the event, which needs a cap per leaf for frequent values (section 11, point 5).

## 3. Definitions

### 3.1 In a stored sample

Everything in this subsection is fixed when a sample is added and never changes during a tick.

- **Bottom.** A node of sample `S` into which `S` has no LINK edge. Concrete nodes are always bottoms. An abstract node is a bottom of `S` when `S` starts at it, as in the split sample `p => q`.
- **Step.** Every bottom of `S` has a step `0, 1, 2, …`: its place in the order of events inside `S`. Bottoms with the same step were observed or done together.
- **Span.** For an abstract node of `S`, the smallest and the largest step of the bottoms below it in `S`. A node whose span is longer than one step is a chunk in time. The current step minus the first step of the span is its position inside the chunk, which rule (b) of N7 loses (T3-4.7, weak spot 3).
- **Step signature.** For a bottom `b` of `S`: the other bottoms of the same step, each with its kind and, if concrete, its IO variable. It is stored at `b` with the sample.
- **Grounded step.** A step whose bottoms are all concrete. A step with an abstract bottom is **anchored** (section 7).

How steps are derived from the edges of the sample:

```
a comes before b     if a THEN edge of S runs from a, or from a LINK ancestor of a in S,
                     to b, or to a LINK ancestor of b in S
step(b)              the length of the longest chain of "comes before" that ends in b
```

Bottoms that no THEN path orders share a step. A learner that knows the ticks can supply the steps directly, and then nothing is derived.

| Sample | Steps of its bottoms | Spans |
|---|---|---|
| `S_1` drawn tree, RC1 004 | paper, root, branches, leaves: 0 | drawn_tree 0 to 0, tree 0 to 0 |
| `S_2` living tree, RC1 004 | leaves 0, branches 1, root 2, soil 3 | living_tree 0 to 3, tree 0 to 3 |
| `o1 => o2; a1 => a2; o2 -> a2`, the sample of LW1 003 without its lower THEN edge `o1 -> a1` | o1 0, a1 1 | o2 0 to 0, a2 1 to 1 |
| `o1 => o2 <= o3; a1 => a2 <= a3; o1 -> a1; o2 -> a2; o3 -> a3`, PA1 008 | o1 and o3 0, a1 and a3 1 | o2 0 to 0, a2 1 to 1 |
| `s1 -> q1 -> s2`, each `=> S`, RC1 007 | s1 0, q1 1, s2 2 | S 0 to 2 |

- In the third row the one THEN edge on the abstract level orders the concrete nodes below its two ends. The fourth row has parallel THEN edges on both levels; its abstract edge `o2 -> a2` alone gives the same steps (checked in the prototype's kernel, not part of its saved output). For recognition the parallel edges that LW1 003 asks about are not needed.
- A step is not a time. It says where in one stored sample a node stands and carries no more than the THEN edges do. It makes "together" readable for a node that cannot see its siblings' edges.

### 3.2 In an event

An event is the observation of one tick, or the action the agent has just taken (section 8.4). It gives a value to some IO variables.

```
V     the IO variables that have a value in this event
X     the concrete nodes of those values; every clone of a value is in X
```

For a concrete node `c` with variable `var(c)`:

| State of `c` | Condition | Effect |
|---|---|---|
| seen | `c` is in `X` | a stored step that holds `c` can match |
| excluded | `var(c)` is in `V` and `c` is not in `X` | a stored step that holds `c` cannot match |
| unobserved | `var(c)` is not in `V` | none |

This is RC1 008. No message goes to an excluded or an unobserved node. The rule is applied where a signature is read.

### 3.3 Places

- **Place.** `x = (S, i)`: step `i` of sample `S`. It is the "place" of T2-4.3.
- **Alive.** A grounded place is alive in an event when none of its bottoms is excluded and at least one is seen.
- **What it explains.** `leaves(x)` are its seen bottoms and `explains(x)` their IO variables. The other bottoms of the step are unobserved.

Alive is the manuscript's Formula 16 with the IO variables at one place as the variables, as T3-4.3 asks, and with the change of T2-4.3 that a sample sharing no variable with the evidence is not a hypothesis.

### 3.4 Weights

```
dominated(x)     another alive place explains a strict superset of explains(x)
group            observed variables joined whenever one place that is not dominated explains both,
                 together with the places that explain them
exact(group)     every place of the group explains all variables of the group
w(x)             π(x) / Σ of π(y) over the places y of the group of x          default π(x) = count(S)
```

- **Dominated places are dropped.** A stored step that holds the larger observed set is the sample "that has these nodes" in the sense of RC1 008; the smaller one leaves part of the observation unexplained (D4).
- **Places of one group are alternative readings** of the same evidence, so their weights sum to 1.
- **Different groups are different parts of the observation**, things that go on at the same time. They are not weighed against each other. This is the record that T3-4.7 (weak spot 6) found missing in the active forest.
- **A group that is not exact** has no stored step that holds all of its evidence. This is the last row of T3 appendix L. Its places are the largest partial matches, and the flag goes into the result.
- **`π` is the hook for the context** (section 8.3). Without context it is the count.

### 3.5 The recognition DAG

For every place `x = (S, i)` with a weight above zero:

```
evidenced(x)     leaves(x) and every node of S above them along the LINK edges of S
implied(x)       the other bottoms of step i and the nodes of S above them, unless already evidenced   (phase 5)
edges            the LINK edges of S between these nodes
top of x         a node that holds x and has no LINK parent in S
```

The recognition DAG of an event is the union over its places. A node holds every place it is evidenced or implied for. Its two numbers:

```
P(n)            the largest, over the groups, of the sum of w(x) over the places of that group
                that n holds as evidenced
expected(n)     the same with the implied places included
```

- **Why a sum.** Places of one group are alternatives, and `n` is present under each place it holds.
- **Why the largest over groups.** Two groups support `n` independently. They are neither alternatives nor parts of one whole, so the values are not added; the per-group sums stay available.
- **A seen concrete node** is observed, so it needs no probability. The weights of its places say which occurrence it is when a value has several clone nodes (EX5).
- **AND and OR** are read off the kids: kids that delivered the same place are parts of one stored pattern; kids that delivered different places are alternative patterns. Both can occur at one node in one event.

## 4. The computation on one page

```
Given an event (V, X):

1 Match     for every seen concrete node c and every sample S of c, with i = step of c in S:
              skip if the step is anchored                                    (left to phase 4)
              skip if the signature holds a concrete node whose variable is in V and which is not in X
              otherwise x = (S, i) is alive, with count(S),
                        explains(x) = var(c) and the variables of the seen nodes of the signature,
                        size(x) = number of bottoms of the step

2 Weigh     drop the dominated places; form the groups; w(x) = π(x) / Σ π over the group of x

3 Raise     every place with w > 0 is given to its seen bottoms and then to every node above them
            along the LINK edges of its sample; a node keeps each place once

4 Join      optional, section 7

5 Expect    optional: every place is given to the unobserved bottoms of its step and to the nodes above them,
            marked as implied

Result      planner:  places with count, explains, size, weight, group, continues or new;
                      groups with their exact flag; dominated places; observed values that no place explains;
                      active nodes; tops
            node:     the places it holds, each with weight, group, evidenced or implied, delivering kids;
                      P and expected
```

Nothing is multiplied in phases 1 to 3, so no independence is assumed. The dependence between concrete nodes that RC1 006 asks about is in the stored step.

## 5. The actor protocol

### 5.1 Who knows what

| Actor | Knows | Does in recognition |
|---|---|---|
| Manager | whole samples at the moment they are added | computes steps, spans and signatures and gives each node its part. It takes no part in a tick. |
| Concrete node | per sample: count, its step, the step signature, its LINK parents in that sample | matches its samples against the event; starts raising |
| Abstract node | per sample: count, its span, its LINK parents in that sample, whether it is a bottom there | stores the places its kids deliver, forwards what is new, reports the places it is top of |
| Planner | which concrete nodes stand for each IO value; the weights of the previous event | turns the event into `V` and `X`, starts and closes every phase, weighs, keeps the result |

A node sees its own edges and samples and nothing global, which is the constraint of project context §7.

### 5.2 Messages

| Phase | Message | From, to | Content | Phase is complete when |
|---|---|---|---|---|
| 1 Match | `Match` | planner to every node of `X` | event id, `X`, `V` | every node of `X` has replied |
| | `Matched` | leaf to planner | its alive places: sample, step, count, explained variables, size | |
| 2 Weigh | none | inside the planner | | |
| 3 Raise | `Raise` | planner to a seen leaf | its places with weight and group; a completion weight | the returned completion weights add up to what was issued |
| | `Evidence` | node to a LINK parent | the places new at the sender whose sample has this edge; a share of the completion weight | |
| | `Raised` | node to planner | a share of the completion weight; first activation or not; probability changed or not; the places it is top of | |
| 4 Join | `Anchors`, `Anchored` | planner to an active abstract node, and back | the samples that start at the node, each with signature and count; the node's `P` and grounded count | every asked node has replied; then as phase 3 |
| 5 Expect | `Expect` | planner to every bottom that received a `Raise` | event id, `X`; a completion weight | as phase 3 |
| | `Implied` | bottom to an unobserved bottom of the same step; node to a LINK parent | places | |

The completion weight is the `HuangWeight` scheme of the existing activation phase.

The messages of EX1 B, phases 1 to 3 (twelve messages; the prototype's trace of this run is in section 6.1):

```mermaid
sequenceDiagram
    participant PL as planner
    participant C as leaves
    participant D as drawn_tree
    participant L as living_tree
    participant T as tree
    PL->>C: Match(seen, observed variables)
    C-->>PL: Matched(S_1 step 0, S_2 step 0)
    Note over PL: weigh, 2/5 and 3/5
    PL->>C: Raise(both places, weight 1)
    C->>D: Evidence(S_1 step 0)
    C->>L: Evidence(S_2 step 0)
    C-->>PL: Raised
    D->>T: Evidence(S_1 step 0)
    D-->>PL: Raised
    L->>T: Evidence(S_2 step 0)
    L-->>PL: Raised
    T-->>PL: Raised, top of S_1 step 0
    T-->>PL: Raised, top of S_2 step 0
    Note over PL: returned weights add up to 1, phase complete
```

### 5.3 What a node does

```
on Match(event, X, V)                                   a seen concrete node c
  for every sample S of c:                              c is a bottom of S at step i
      sig = signature of c in S                         the other bottoms of step i: node, kind, variable
      if sig holds an abstract node:                    skip        anchored step, phase 4
      if sig holds b with var(b) in V and b not in X:   skip        the step holds an excluded value
      report  (S, i), count(S), {var(c)} + {var(b) : b in sig and in X}, size of sig + 1
  send Matched(event, c, reports) to the planner

on Raise(event, places, weight, status)                 from the planner; status is "evidenced" at a seen leaf,
                                                        "anchored" at an abstract bottom (phase 4)
on Evidence(event, kid, places, weight)                 from a kid; status is "evidenced"
on Implied(event, sender, places, weight)               status is "implied"
  if event is older than the event this node is in:     ignore
  if event is newer:                                    forget the recognition state of the older event
  new = {}
  for every place x in places:
      if x is not held:                                 hold it with its weight, group and status; add x to new
      else if the weight is larger or the status higher: update; add x to new          only phases 4 and 5
      if a kid sent it:                                 remember that this kid delivered x
  for every LINK parent q:   out(q) = the places of new whose sample has the edge to q
  tops = the places of new whose sample gives this node no LINK parent
  split the completion weight into (number of non-empty out(q)) + 1 equal shares
  send Evidence or Implied (event, this node, out(q), one share) to every q with a non-empty out(q)
  send Raised(event, this node, one share, first activation?, P changed?, tops) to the planner

on Expect(event, X, weight)                             a bottom that holds places
  for every place x held here, not implied, in whose sample this node is a bottom:
      for every concrete b of the signature that is not in X:      out(b) += x
  send Implied(event, no kid, out(b), one share) to every b; return one share to the planner
```

- **A node never waits.** It needs no count of its active kids and no node kind. The first message with a place stores and forwards it; a later message with the same place only adds the delivering kid.
- **Statuses** are ordered: implied below anchored (section 7) below evidenced. A place is forwarded again only when its status or weight rises.
- **`Raise`, `Evidence` and `Implied` share one handler.** In the prototype it is the function `absorb`.

### 5.4 What the planner does

```
start(event)   build V and X; send Match to every node of X; wait for one Matched from each
weigh          table = union of the reports
               every leaf of a place reports the same count, explained variables and size; assert it
               drop the dominated places, form the groups, compute w                   one pure function
raise          to every seen leaf: its places with w > 0, completion weight 1
               add up the weights that come back in Raised; note active nodes and tops
join           optional, section 7
expect         optional: Expect to every bottom that received a Raise, completion weight 1 each
done           keep the result; keep the weights for the next event
```

- **Completion.** Phase 1 counts replies. Phases 3 and 5 use the completion weight: every message carries a share, and a node returns one share with every `Raised`, also when it had nothing new. The phase is complete when the returned shares add up to what was issued. This is the rule T1-5.7 asks for when a node does not forward.
- **Stale messages.** Every message carries the event id. A node that meets a newer id drops its older recognition state and ignores older messages. The planner ignores reports of other events.
- **Deadline.** After phase 2 the planner already holds the complete answer to "which stored steps does the event match, and how strongly". Phases 3 to 5 only distribute it. If a tick is ever allowed to end early, this is the point where it can. In the first version a phase that does not complete is fatal, as errors are now.
- **Pekko's rules.** Message sends are delivered at most once and keep their order per sender and receiver pair. The protocol does not use any order between messages, not even within a pair: the prototype delivers every message in random order. It does rely on no message being lost, as the existing activation phase does; a lost message shows as a phase that never completes.

### 5.5 Sketch of the types

Names are proposals. `EventId`, `Weight` and `GroupId` are new; I do not know what the code uses for the time of an event. The other types are named in the project context.

```scala
final case class Place(sample: SampleId, step: Int)
enum Status { case Implied, Anchored, Evidenced }
final case class Held(weight: Weight, group: GroupId, tier: Int)                 // travels in messages
final case class HeldAt(held: Held, status: Status, kids: Set[MnId])             // kept in the node

// node messages
final case class Match(event: EventId, seen: Set[MnId.Con], observed: Set[IoName])
final case class Raise(event: EventId, places: Map[Place, Held], weight: HuangWeight, status: Status)
final case class Evidence(event: EventId, from: MnId, places: Map[Place, Held], weight: HuangWeight)
final case class Implied(event: EventId, from: Option[MnId], places: Map[Place, Held], weight: HuangWeight)
final case class Expect(event: EventId, seen: Set[MnId.Con], weight: HuangWeight)
final case class Anchors(event: EventId)

// planner messages
final case class MatchedPlace(place: Place, count: Long, explains: Set[IoName], size: Int)
final case class Matched(event: EventId, leaf: MnId.Con, places: List[MatchedPlace])
final case class Raised(event: EventId, node: MnId, weight: HuangWeight,
                        activated: Boolean, changed: Boolean, tops: Set[Place])
final case class AnchoredPlace(place: Place, count: Long, signature: Set[SigItem])
final case class Anchored(event: EventId, node: MnId.Abs, p: Weight, groundedCount: Long, items: List[AnchoredPlace])

// node state: static part added to SampleData, dynamic part added to State
final case class SamplePlace(first: Int, last: Int, signature: Option[Set[SigItem]])   // signature only for a bottom
final case class SigItem(node: MnId, variable: Option[IoName])                         // None for an abstract bottom
final case class Recog(event: EventId, places: Map[Place, HeldAt])
```

### 5.6 Properties

| Property | Why it holds | In the prototype |
|---|---|---|
| The result does not depend on the order of delivery | a node's state is a set of places; merging is set union, with the larger weight and the higher status kept | 1,200 random event sequences, three random orders each, all equal to the direct computation |
| Every piece of evidence counts once | a weight is computed once, in the planner, per place; a node holds a place once, however many paths deliver it | the same comparison; T3 appendix B4 is the case this prevents |
| Messages follow edges, not paths | in phase 3 a node forwards a place once | EX6: 72 `Evidence` messages for 72 LINK edges and 1,024 paths. Over the 1,200 first events of the random sequences, phases 1 to 3 only: 4,340 `Evidence` messages for 4,271 edges that carry an alive place |
| Every phase ends | the LINK graph has no cycle, and a node forwards a place again only when its weight or status rises, which phases 4 and 5 cause a bounded number of times | the planner's completion test passed in every run |
| No independence is assumed in phases 1 to 3 | nothing is multiplied; a place is one stored step | EX3, EX4 |

- **The upper bound on messages** is one `Evidence` per place and LINK edge. Places that arrive together travel together, which is why the count stays close to the number of edges.
- **If exactly one message per edge is wanted,** the planner can run phase 3 in rounds by node height. It changes nothing in the result, so I left it out.

## 6. Worked examples

All numbers are from the prototype. In EX1 to EX4 every feature is an IO variable of its own, so a feature that is not reported is unobserved.

### 6.1 EX1: the tree of RC1 004

```text
S_1 (drawn tree, count 2), one step:       paper, root, branches, leaves => drawn_tree => tree
S_2 (living tree, count 3), four steps:    leaves -> branches -> root -> soil, each => living_tree => tree
```

**A. Paper, root, branches and leaves observed together.**

| Place | Count | Explains | Outcome |
|---|---|---|---|
| `S_1` step 0 | 2 | 4 of the 4 observed variables | kept, weight 1 |
| `S_2` steps 0, 1 and 2 | 3 | 1 of 4 each | dominated |

Result: `drawn_tree` 1, `tree` 1; `living_tree` is not in the recognition DAG. Four features at once are the drawn tree; the living tree shows them one after another.

**B. Only leaves observed.**

| Place | Count | Seen bottoms of its step | Weight |
|---|---|---|---|
| `S_1` step 0 | 2 | 1 of 4 | 2/5 |
| `S_2` step 0 | 3 | 1 of 1 | 3/5 |

```text
Recognition DAG of the event {leaves}
---------------------------------------------------------------
leaves => drawn_tree   P = 0.4  (S_1 step 0)   => |
                                                  tree   P = 1.0  (both places)
leaves => living_tree  P = 0.6  (S_2 step 0)   => |
---------------------------------------------------------------
expected, not observed:  paper, root, branches   0.4  (implied by S_1 step 0)
not in the DAG:          soil                         (step 3 of S_2)
```

At `tree` the two kids delivered different places, so this event reads the collider as an OR.

The twelve messages of phases 1 to 3, in one of the delivery orders:

```text
 1. planner -> leaves:       Match(seen = leaves, observed variables = leaves)
 2. leaves -> planner:       Matched(S_1@0 count 2, step size 4; S_2@0 count 3, step size 1)
 3. planner -> leaves:       Raise(S_1@0 w = 2/5, S_2@0 w = 3/5; weight 1)
 4. leaves -> living_tree:   Evidence(S_2@0; weight 1/3)
 5. living_tree -> planner:  Raised(weight 1/6, first activation)
 6. leaves -> planner:       Raised(weight 1/3, first activation)
 7. living_tree -> tree:     Evidence(S_2@0; weight 1/6)
 8. tree -> planner:         Raised(weight 1/6, first activation, top of S_2@0)
 9. leaves -> drawn_tree:    Evidence(S_1@0; weight 1/3)
10. drawn_tree -> tree:      Evidence(S_1@0; weight 1/6)
11. drawn_tree -> planner:   Raised(weight 1/6, first activation)
12. tree -> planner:         Raised(weight 1/6, top of S_1@0)
```

The five returned weights add up to 1.

**C. Leaves, then branches at the next event.** Alive are `S_1` step 0, a new root, and `S_2` step 1, which continues `S_2` step 0 of the event before.

| Weight function (section 8.3) | `S_2` step 1 | `S_1` step 0 | `living_tree` | `drawn_tree` |
|---|---|---|---|---|
| `ρ = 0` | 1 | 0, not raised | 1 | not in the DAG |
| `ρ = 1/10` | 24/25 | 1/25 | 0.96 | 0.04 |

`living_tree` stays current, now at position 1 of its span 0 to 3.

### 6.2 EX2: one collider that is AND and OR (RC1 004, end)

`S_1: e1 => e3` (count 4), `S_2: e2 => e3` (count 3), `S_3: e1 => e3 <= e2` (count 2).

| Event | Places kept, with weight | `e3` | `e2` | Reading |
|---|---|---|---|---|
| `e1` observed, the variable of `e2` not observed | `S_1` 2/3, `S_3` 1/3 | 1 | expected 1/3 | only `e1`, or both with `e2` not looked at |
| `e1` and `e2` observed | `S_3` 1; `S_1` and `S_2` dominated | 1 | observed | AND |
| `e1` observed, the variable of `e2` observed with another value | `S_1` 1; `S_3` is not alive | 1 | not in the DAG | OR: only `e1` |

The collider type is nowhere stored. It follows from which samples survive the event.

### 6.3 EX3: the stored steps of T3 appendix L

Stored steps: `{root, benches, leaves} => tree` (6), `{root, benches} => tree` (2), `{root, number} => equation` (3), `{number} => equation` (1).

| Observed | `tree` | `equation` | Group exact | Rule (a) of appendix L |
|---|---|---|---|---|
| root | 8/11 = 0.727 | 3/11 = 0.273 | yes | 0.727, 0.273 |
| benches, leaves | 1 | 0 | yes | 1, 0 |
| root, benches | 1 | 0 | yes | 1, 0 |
| root, number | 0 | 1 | yes | 0, 1 |
| root, benches, number | 8/11 = 0.727 | 3/11 = 0.273 | no | no stored step |

In the last row no stored step holds all three values. The largest partial matches are kept and the group is flagged; what to do with the flag is point 2 of section 11.

### 6.4 EX4: dependent concrete nodes (RC1 006)

`S_1: o1c => o1 <= o2c` (count 3), `S_3: o2c => o2 <= o3c` (count 5), and in two of the four cases `S_2`, which holds both colliders in one sample (count 1).

| Case | Places kept, with weight | `o1` | `o2` | `o2c` | `o3c` |
|---|---|---|---|---|---|
| A. `o1c` observed, `S_2` not stored | `S_1` 1 | 1 | not in the DAG | expected 1 | not in the DAG |
| B. `o1c` observed, `S_2` stored | `S_1` 3/4, `S_2` 1/4 | 1 | expected 1/4 | expected 1 | expected 1/4 |
| C. all three observed, `S_2` not stored | `S_1` 3/8, `S_3` 5/8; group not exact | 3/8 | 5/8 | observed | observed |
| D. all three observed, `S_2` stored | `S_2` 1; `S_1` and `S_3` dominated | 1 | 1 | observed | observed |

- **A and B are the statement of RC1 006.** Observing `o1c` moves `o2` only if a sample connects them. Without `S_2`, `o2` is not touched and keeps its prior.
- **C is RC1 Q5.** Both objects are recognised, each from its own sample, and no sample holds all three values. The design reports two alternatives and the flag.

### 6.5 EX5: a repeated value in one sample (T2 appendix D)

One sample, `[1,1] -> none -> [1,1] -> none -> [1,1] -> none -> [1,1] -> up -> [1,2]`, with a clone node for every occurrence (the note under T1-4.3). Events alternate between an observation and the agent's own action. `ρ = 0`.

| Event | Places with weight (step: weight) | P(the next action in the sample is `up`) |
|---|---|---|
| cell `[1,1]` | 0: 1/4, 2: 1/4, 4: 1/4, 6: 1/4 | 1/4 |
| action `none` | 1: 1/3, 3: 1/3, 5: 1/3 | |
| cell `[1,1]` | 2: 1/3, 4: 1/3, 6: 1/3 | 1/3 |
| action `none` | 3: 1/2, 5: 1/2 | |
| cell `[1,1]` | 4: 1/2, 6: 1/2 | 1/2 |
| action `none` | 5: 1 | |
| cell `[1,1]` | 6: 1 | 1 |

These are the values of T2 appendix D. The agent does not know where in the chain it is, holds every place that fits, and each event removes those that no longer do.

### 6.6 EX6: messages on the graph of T1 appendix F

One sample; `w` abstract nodes per layer, every node linked to every node of the next layer; `d` layers; one top node. Phases 1 to 3 only.

| `w` | `d` | Observed leaves | LINK edges | Leaf-to-top paths | `Evidence` messages | `Raised` reports | All messages |
|---|---|---|---|---|---|---|---|
| 2 | 3 | 1 | 12 | 8 | 12 | 13 | 28 |
| 4 | 5 | 1 | 72 | 1,024 | 72 | 73 | 148 |
| 4 | 8 | 1 | 120 | 65,536 | 120 | 121 | 244 |
| 8 | 5 | 1 | 272 | 32,768 | 272 | 273 | 548 |
| 4 | 5 | 3 | 80 | 3,072 | 80 | 83 | 172 |

## 7. Joins at shared nodes (phase 4)

RC1 005 lets the learner split samples so that the base stays small. A split sample can start at an abstract node, as `p => q` does. No leaf can match it, because its lowest node is not concrete. Phase 4 attaches such samples where the node they start at is active.

```
anchored place      a step with at least one abstract bottom
alive               every abstract bottom of the step is active (P > 0) and no concrete bottom is excluded
n(b)                the total count of the samples in which b has kids: how often b was recognised from below
w(x)                the smallest, over the abstract bottoms b of the step, of   P(b) · min(1, count(S) / n(b))
```

- **The ratio** `count(S) / n(b)` reads: of the times `b` was there, the share that went on as `S` says. It is the local ratio of RC1 005.
- **Who holds the place.** An abstract bottom holds it as anchored, which adds nothing to its own `P`; otherwise a node would raise itself. The nodes above hold it as evidenced, marked tier 2. A seen concrete bottom of the step holds it as evidenced.

The probability of a node with both tiers:

```
P(n) = the larger of   the value of section 3.5
                       min(1, sum of w over the tier-2 places that n holds as evidenced)
```

- **The sum is capped** because fragments that are alternatives add up, while fragments that occur together cannot give more than 1.
- **The two tiers are not added,** because one piece of evidence may reach `n` through a whole sample and through fragments.
- **Procedure.** After phase 3 the planner asks every active abstract node for the samples that start at it (`Anchors`), computes the alive anchored places and raises each at its bottoms. They travel upward as in phase 3. Nodes whose `P` changed are asked again, until nothing changes. A join adds support only above its anchor, so there are at most as many rounds as LINK levels.

**EX7.** `f1: a, b => p` (10), `f2: p => q` (6), `f3: p => q2` (4), `f4: q => r` (6), `f5: q2 => r` (4), `f7: c => z` (8), `f6: p, z => u` (5).

| Observed | `p` | `q` | `q2` | `r` | `z` | `u` |
|---|---|---|---|---|---|---|
| a, b | 1 | 0.6 | 0.4 | 1 | not in the DAG | not in the DAG |
| a, b, c | 1 | 0.6 | 0.4 | 1 | 1 | 0.5 |

- `q` and `q2` share the weight of `p` as 6 to 4; `r` gets both shares back.
- `u` needs `p` and `z`. With `c` unobserved `z` is not active and `f6` does not join. With `c` observed its weight is the smaller of `1 · 5/10` and `1 · 5/8`.

Limits of phase 4:

- **Abstract nodes have two states here, active or not.** An abstract bottom that is not active blocks the place, also when its own evidence was merely not observed.
- **The ratio assumes that what lies above `b` depends on `b` alone.** That is the assumption splitting makes; RC1 005 names its cost.
- **The capped sum is a convention,** chosen because a split base no longer says whether two fragments occur together.
- **Tier-2 values are marked** so that the planner can trust them less than tier 1. A joined piece is an assumption and should weigh less than an observed one (T3-4.12).

## 8. Hand-off to the context step

### 8.1 What recognition leaves behind

- **In a node:** for the current event, the places it holds, each with weight, group, tier, status and the kids that delivered it. The kids are the `bottom` links and the LINK parents of the place's sample are the `up` links, in the sense of `PlanStruct`.
- **In the planner:** every alive place with count, explained variables, size, weight, group and whether it continues; the groups with their exact flag; the dominated places; the observed values that no place explains (new to the agent, or seen only in other combinations); the active nodes; the top nodes of every place.

### 8.2 Continuation and new roots

- **A place `(S, i)` continues** when `(S, i − 1)` had a weight at the previous event. The planner knows this from the weights it kept.
- **On the node side this is the mark of the RC1 thoughts:** a node that holds a place marks the nodes that follow it along THEN in the same sample, and a marked node that holds a place of that sample at the next event continues the path. Both say the same thing.
- **A place that does not continue starts a new sequence tree** (RC1 thoughts, PA1 004).
- **A chunk node stays current** while places of one sample advance inside its span. This is rule (b) of N7, with the position `i − first` added.
- **A path ends** when its next place is not alive at the next event. That is exact filtering by history (RC1 003).

### 8.3 The weight function

The default is the predict-and-update rule of T3-4.7, applied within a group:

```
v(x)   weight of the previous place of the same sample at the previous event; 0 if there is none
V      sum of v over the places of the group
c(x)   count(x) / sum of the counts of the group

π(x) = (1 − ρ) · v(x) / V + ρ · c(x)        if some place of the group continues
π(x) = c(x)                                  otherwise
```

- **`ρ = 0`** is pure exact continuation. EX5 runs with it.
- **`ρ > 0`** leaves a share to new roots. In EX1 C, `ρ = 1/10` gives 0.96 to the continuing place and 0.04 to the new one.
- **RC1 009** wants a composition of history length and recognition probability. It replaces this one function and nothing else. Per place the planner has: count, previous weight, continues or not, explained variables, size. The length of the path comes from the context.
- **Use each weight once** ([[01 How other works weight a history]], section 7). The weights of this note already are the weights of the hypotheses; they must not be multiplied into values a second time.

### 8.4 The agent's own action as an event

After the action of a tick is chosen, the same phases run with the chosen output values as the event. The evidence is certain, and the paths advance through the action. A tick then has two events, the observation and the action, and the event id counts events. EX5 alternates in this way.

This bottom-up recognition of what the agent did is not the top-down resolution of the actions DAG in PA1 006 and 008. That one chooses the action and belongs to planning.

### 8.5 `Step` states

- **Where the existing code "activates its Next step or creates a new Active root"** is the first activation of a node in an event, the `activated` flag of `Raised`.
- **Suggestion:** do this at the start of the context phase, from the recognition state and per place. Places that continue advance their `Next` step; the others start a root. Recognition then changes nothing in the plan, as RC1 002 separates the two, and can be tested alone. Doing it inside the `Raise` handler, as now, gives the same result.

## 9. On pe-planner-mpi

The column "now" is from the project context document and has to be checked against the code.

| Element | Now | Change |
|---|---|---|
| Manager, `addSamples` | gives every node its edges and sample data | also computes step, span and signature; rejects a sample in which a node occurs twice or one step holds two values of a variable |
| `updateTotalCount` | sends the number of samples | sends the sum of `probabilityCount` |
| `SampleData(HnIndex, Props)` | index and properties | add the span and, for a bottom, the signature. `HnIndex` can stay. |
| `Lookup` | views by edge type, direction and sample | add: samples by signature member, so that the samples an excluded companion rules out come from set operations and not from a loop over all samples; the samples in which the node is a bottom; the grounded count |
| Node `State` | `Struct`, `Plan` | add `Recog` |
| `ActivationCon` | starts activation with all samples of the concrete node | becomes `Raise`: carries the places the planner kept |
| `ActivationAbs` | forwarded once per incoming path, sample set unchanged | becomes `Evidence`: carries the places new at the sender; one handler with `Raise` |
| `ActivePath` returned by roots | one report per path | `Raised`: one report per processed message, with the returned weight and the tops |
| `HuangWeight` | split among the forwarded edges | the same, with one share always going back to the planner |
| Planner `Struct` | which concrete node represents each input value | a set of nodes per value, for clones |
| `Struct.findInNodes` | asserts that every observed value is known | an unknown value goes into the result as "no place explains it"; needed while learning (T1-4.10) |
| Planner `Tick` | time, active concrete nodes, `ActiveSteps`, collected steps | add the table, groups and weights of the event and the weights of the previous one; `ActiveSteps` is filled from `Raised` |
| `SimpleSync.doTick`, phase 2 | activation | phases 1 to 5 of this note |
| `logic/math` | `PuCalculation` | add `PlaceMatch` (node), `Weighing` (planner, pure), `NodeProbability`, `JoinWeight` |
| Tests | fakes with `expectActivationAbs` and others | `expectMatch`, `expectEvidence`, `expectImplied`; the specs of section 10 |

Each new message follows the recipe of project context §4: case class, API method, `ApiImpl`, a `doXxx` handler in a module trait, the `case` in `receive`, pure methods on the state, fake and spec.

Order of work, each step with its test:

1. **Steps, spans and signatures in the manager; `PlaceMatch`; `Match` and `Matched`; `Weighing`.** This alone gives the table of weighted places. Tests: EX2, EX3, EX5. No message between nodes is needed yet.
2. **`Raise`, `Evidence`, `Raised`.** Tests: EX1 and the message counts of EX6.
3. **`Expect`, `Implied`.** Test: EX4.
4. **`Anchors` and joins.** Test: EX7.

## 10. Tests

### 10.1 What the prototype ran

400 random knowledge bases: 2 to 4 IO variables with 2 or 3 values each, three abstract layers, 3 to 8 whole samples of 1 to 3 steps with clone nodes for repeated values, and up to 4 fragments that start at abstract nodes. For each base two single events and one sequence of three events (with `ρ = 1/10`), each run under three delivery orders and compared with the direct computation: alive places, weights, joined places and the state of every node.

| | Events |
|---|---|
| all | 2,000 |
| with at least one alive place | 1,831 |
| with dominated places | 574 |
| with more than one group of evidence | 238 |
| with a group that is not exact | 42 |
| with joined places | 702 |
| with implied nodes | 1,028 |
| with a place that continues | 180 |

All comparisons passed. In every event the weights of each group summed to 1, and every phase completed by the planner's own test.

### 10.2 Tests to carry over

Each has an exact expected result in section 6 or 7.

- **Steps.** The five samples of the table in 3.1 give the steps listed there.
- **Three states (EX2).** `e2` unobserved: 2/3 and 1/3. `e2` observed: `S_3` alone. Another value of its variable: `S_1` alone.
- **Stored steps (EX3).** The five rows, the flag included.
- **Dependence (EX4).** `o2` is expected with 1/4 when `S_2` is stored and is absent from the DAG when it is not.
- **Unknown position (EX5).** 1/4, 1/3, 1/2, 1.
- **Sequence (EX1).** After leaves, then branches: `living_tree` 1 with `ρ = 0`, and 0.96 with `ρ = 1/10`.
- **Messages (EX6).** As many `Evidence` messages as LINK edges, for one observed leaf and for three.
- **Order.** Any spec that sends the same messages in another order must leave the same node state.
- **Completion.** In every run the completion weights that return add up to what was issued; a node that has nothing new still returns its share.
- **Joins (EX7).** 0.6, 0.4, 1 and, with `c` observed, 0.5.

## 11. Open points and limits

1. **Samples that record different variables (D4).** Dropping a place that explains less is exact when all samples record the same variables at a step, as in the Pacman world; there it never fires. Where they differ, a continuing place that is silent about an observed variable is dropped in favour of a new place that explains it. The soft alternative keeps it and multiplies its weight by the base rate of every observed value it does not explain (the count of that concrete node's samples over the total, which the leaf knows). That is an independence assumption inside inference, which RC1 003 wants to avoid, so I did not make it the default. It changes one function in the planner.
2. **A group that is not exact (RC1 Q5).** In EX4 C and in the last row of EX3 the design reports the largest partial matches as alternatives and sets a flag. The other reading is that both hold together, since they do not contradict each other; that is the local join of RC1 Q5. If it is added, its weight should stay below that of any observed joint sample. Which reading serves the agent better needs the test on a real model that RC1 Q4 and Q5 already ask for.
3. **The weight function (RC1 009)** is open. Section 8.3 gives a default and the inputs.
4. **Noise.** Matching is exact by RC1 003, so one wrong sensor value ends every path through it. The tolerance of T3-4.7 would enter in phase 1, as a small weight in place of the skip. Test J of the T3 analysis measures the difference.
5. **Frequent values (LW1 003).** A leaf whose value occurs in very many samples reports many places when little else is observed. Three means, none in the prototype: the lookup by signature member; a cap per leaf that keeps the heaviest places and reports the count of the rest, so that normalisation stays right; and, later, an index over stored sequences in place of a list per node.
6. **Order that the sample does not give.** Steps are derived from THEN edges. Two threads of one sample that no THEN edge relates are aligned by chain length, which may not be what happened. A learner that knows the ticks should supply the steps.
7. **A situation that lasts.** The same stored step matched at two events in a row is a new root the second time, not a continuation. Samples say what follows, not how long something lasts (durations: T3-4.7).
8. **Abstract nodes have two states in phase 4** (section 7).
9. **A seen node in a group that is not exact** holds places whose weights sum to less than 1. The rest is the share of readings that leave it unexplained, not doubt about the observation.
10. **Not in this note:** extending and shrinking the context, history weights, the choice of an action, learning.

Answers to the open questions of RC1, as far as recognition goes:

- **RC1 Q4, does computing dependent concrete nodes improve recognition.** With whole samples the dependence costs no message: the leaf reads it from the step signature, and nothing is assumed independent (EX3, EX4). The question remains for split samples, where every join multiplies a ratio. The test is the one Q4 proposes: the same base stored whole and split, compared on recognition.
- **RC1 Q5, local joining for concrete nodes.** Point 2 above.

## 12. Sources

- **Apache Pekko documentation, "Message Delivery Reliability":** <https://pekko.apache.org/docs/pekko/2.0/general/message-delivery-reliability.html>. Used for the two general rules, at-most-once delivery and message ordering per sender and receiver pair. I read the excerpt a web search returned, not the whole page.
- **Earlier work in this folder:** T1-5.7 and T1-8.4 (propagation over actors, the join); T2-4.3 (three evidence states, the place as the unit); T3-4.3, 4.6 and 4.7 with appendices B, J and L (recognition by sample sets, the filter over places); T3-6.4 (changes to the Scala module); [[01 How other works weight a history]].
- **Nearest published forms, as the T3 analysis describes them** (I did not re-read the summaries): items advanced one input symbol at a time, [[112 An Efficient Probabilistic Context-Free Parsing Algorithm that Computes Prefix Probabilities summary]]; clone nodes for one value in several contexts, [[119 Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of summary]]; exact conditioning on as many values as the support allows, [[91 Lazy Learning of Bayesian Rules summary]]; AND and OR in one graph, [[102 A Stochastic Grammar of Images summary]].
- **Prototype:** `FILES/recognition_prototype.py` and its output `FILES/recognition_prototype_output.txt`, in the folder of this note. `python recognition_prototype.py` runs all examples and the random tests in a few seconds.
