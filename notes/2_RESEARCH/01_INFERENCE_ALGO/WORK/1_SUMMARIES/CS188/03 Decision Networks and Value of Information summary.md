# CS188 — Decision Networks and Value of Information: summary

| | |
|---|---|
| Source | `DOCS\CS188\Decision Networks and Value of Information.pdf` |
| Course | CS 188: Artificial Intelligence, UC Berkeley, Fall 2026. Slides by Dan Klein and Pieter Abbeel |
| Size | 24 slides |
| Position in the course | Lecture 17 according to `WORK\ANALYSIS\05 T3 - Bellman equation.md`; the slides refer back to Bayes nets, expectimax and MDPs. Next lecture: dynamic models |
| How it was read | Full text extraction, plus viewing of all 24 slides |
| Slide numbers | PDF page numbers |
| Related file | Slide 9 is saved and described in `WORK\ANALYSIS\FILES\Desigion network example.md` |

## 1. Overview

The deck has two parts:

1. **Decision networks** (slides 2–13): a Bayes net extended with action nodes and a utility node, used to choose the action with the maximum expected utility (MEU) given the evidence.
2. **Value of perfect information, VPI** (slides 14–23): how much the MEU is expected to rise if a variable is observed before acting. This is the fair price of an observation.

One example runs through the whole deck: take or leave an umbrella, given a weather forecast.

## 2. Notation

| Symbol | Meaning |
|---|---|
| $\mathrm{EU}(a \mid e)$ | expected utility of action $a$ given evidence $e$. Left of the bar: the action. Right of the bar: the variables whose values are known |
| $\mathrm{MEU}(e)$ | maximum expected utility given evidence $e$; a max over one EU per action |
| $\mathrm{MEU}(\varnothing)$ | MEU with no evidence |
| $\mathrm{VPI}(E' \mid e)$ | expected gain in MEU from learning the value of $E'$, given that $e$ is already known. Left of the bar: the variable to be revealed. Right of the bar: what is already known |

## 3. Decision networks

### 3.1 Definition (slides 3–4)

A decision network is a Bayes net with nodes for actions and utility. It makes the MEU principle operational: it gives the expected utility of each action.

| Node type | Shape | Properties |
|---|---|---|
| Chance node | oval | as in a Bayes net |
| Action node | rectangle | cannot have parents; acts as observed evidence |
| Utility node | diamond | depends on action nodes and chance nodes |

The umbrella network has four nodes and three edges: `Umbrella → U`, `Weather → U`, `Weather → Forecast`.

### 3.2 Action selection (slide 5)

1. Instantiate all evidence.
2. Set the action node(s) each possible way.
3. Calculate the posterior for all parents of the utility node, given the evidence.
4. Calculate the expected utility for each action.
5. Choose the maximising action.

### 3.3 Umbrella example (slides 6–7, 9–10)

Utility table and prior:

| A | W | U(A,W) |
|---|---|---|
| leave | sun | 100 |
| leave | rain | 0 |
| take | sun | 20 |
| take | rain | 70 |

| W | P(W) | P(W \| F=bad) |
|---|---|---|
| sun | 0.7 | 0.34 |
| rain | 0.3 | 0.66 |

**No evidence (slide 6):**

$$
\mathrm{EU}(\text{leave}) = \sum_w P(w)\,U(\text{leave},w) = 0.7 \cdot 100 + 0.3 \cdot 0 = 70
$$

$$
\mathrm{EU}(\text{take}) = \sum_w P(w)\,U(\text{take},w) = 0.7 \cdot 20 + 0.3 \cdot 70 = 35
$$

$$
\mathrm{MEU}(\varnothing) = \max_a \mathrm{EU}(a) = 70 \quad \text{(optimal decision: leave)}
$$

**Forecast = bad (slide 9):**

$$
\mathrm{EU}(\text{leave} \mid \text{bad}) = 0.34 \cdot 100 + 0.66 \cdot 0 = 34
$$

$$
\mathrm{EU}(\text{take} \mid \text{bad}) = 0.34 \cdot 20 + 0.66 \cdot 70 = 53
$$

$$
\mathrm{MEU}(F = \text{bad}) = \max_a \mathrm{EU}(a \mid \text{bad}) = 53 \quad \text{(optimal decision: take)}
$$

The evidence changes the optimal decision.

### 3.4 Decisions as outcome trees (slides 8, 11)

The same computation drawn as a tree:

- root: the evidence set, `{}` or `{b}` (a max node over actions);
- below each action: a chance node `Weather | {}` or `W | {b}`, with branches sun and rain;
- leaves: utilities U(t,s), U(t,r), U(l,s), U(l,r).

The slide notes that this is almost exactly expectimax / an MDP and asks what has changed. The difference shown is that the chance nodes are now conditioned on evidence: their probabilities come from inference in the Bayes net, and the tree has a single decision level.

### 3.5 Ghostbusters decision network (slides 12–13)

Action node `Bust`, hidden chance node `Ghost Location`, utility `U` with parents `Bust` and `Ghost Location`, and a grid of observed chance nodes `Sensor (1,1)` … `Sensor (m,n)`, each a child of `Ghost Location`. It has the same shape as the umbrella network with many evidence nodes. Slide 13 is a video placeholder.

## 4. Value of information

### 4.1 Idea and the oil example (slide 15)

The value of acquiring evidence can be computed directly from the decision network.

- Two blocks, A and B. Exactly one has oil, worth $k$. Prior 1/2 each. One location can be drilled.
- Network: `DrillLoc → U`, `OilLoc → U`. Utility: $k$ if the drilling location equals the oil location, 0 otherwise.
- Without information, drilling either block has EU $= k/2$, so MEU $= k/2$.
- If `OilLoc` is known, MEU $= k$ either way. A survey would say "oil in a" or "oil in b" with probability 0.5 each.
- $\mathrm{VPI}(\text{OilLoc}) = k - k/2 = k/2$. This is the fair price of the information.

### 4.2 Weather example (slide 16)

| Quantity | Value |
|---|---|
| $\mathrm{MEU}(\varnothing)$ | 70 |
| $\mathrm{MEU}(F=\text{bad})$ | 53 |
| $\mathrm{MEU}(F=\text{good})$ | 95 |
| $P(F=\text{good})$, $P(F=\text{bad})$ | 0.59, 0.41 |

$$
\mathrm{VPI}(F) = 0.59 \cdot 95 + 0.41 \cdot 53 - 70 = 77.8 - 70 = 7.8
$$

Seeing the forecast before deciding is worth 7.8 units of utility. Note that $\mathrm{MEU}(F=\text{bad}) = 53$ is lower than $\mathrm{MEU}(\varnothing) = 70$: a particular outcome of an observation can be bad news, but the average over outcomes never falls below the MEU without the observation.

Values that are not on the slides but follow from them (derived in this project):

| Quantity | Value |
|---|---|
| $P(F \mid W)$ | good given sun 0.8, bad given sun 0.2, good given rain 0.1, bad given rain 0.9 |
| $P(W \mid F=\text{good})$ | sun ≈ 0.949, rain ≈ 0.051 |
| Joint $P(F, W)$ | good, sun 0.56; good, rain 0.03; bad, sun 0.14; bad, rain 0.27 |

These reproduce $P(F)$, $P(W \mid F=\text{bad})$ and $\mathrm{MEU}(F=\text{good}) = 0.949 \cdot 100 \approx 95$ (decision: leave).

### 4.3 General definition (slides 17–19)

Value of acting now, with evidence $e$:

$$
\mathrm{MEU}(e) = \max_a \sum_s P(s \mid e)\, U(s,a)
$$

Value of acting after also seeing $E' = e'$:

$$
\mathrm{MEU}(e, e') = \max_a \sum_s P(s \mid e, e')\, U(s,a)
$$

$E'$ is a random variable whose value is not yet known, so the expectation over its outcomes is taken:

$$
\mathrm{MEU}(e, E') = \sum_{e'} P(e' \mid e)\, \mathrm{MEU}(e, e')
$$

Value of information: how much the MEU goes up by revealing $E'$ first and then acting, compared with acting now:

$$
\mathrm{VPI}(E' \mid e) = \mathrm{MEU}(e, E') - \mathrm{MEU}(e) = \left( \sum_{e'} P(e' \mid e)\, \mathrm{MEU}(e, e') \right) - \mathrm{MEU}(e)
$$

As a tree, this adds a chance node over the outcomes of $E'$ **above** the decision node: chance (observation) → max (action) → chance (state) → utility.

**Computation workflow (slide 19):**

1. Compute $\mathrm{MEU}(e) = \max_a \mathrm{EU}(a \mid e)$.
2. For each possible outcome $e'$, compute $\mathrm{MEU}(e, e') = \max_a \mathrm{EU}(a \mid e, e')$.
3. Average them with weights $P(e' \mid e)$ to get $\mathrm{MEU}(e, E')$.
4. Subtract $\mathrm{MEU}(e)$.

### 4.4 Properties (slide 20)

- **Non-negative:**
  $$
  \forall E', e: \ \mathrm{VPI}(E' \mid e) \ge 0
  $$
- **Non-additive** (think of observing $E_j$ twice):
  $$
  \mathrm{VPI}(E_j, E_k \mid e) \ne \mathrm{VPI}(E_j \mid e) + \mathrm{VPI}(E_k \mid e)
  $$
- **Order-independent:**
  $$
  \mathrm{VPI}(E_j, E_k \mid e) = \mathrm{VPI}(E_j \mid e) + \mathrm{VPI}(E_k \mid e, E_j) = \mathrm{VPI}(E_k \mid e) + \mathrm{VPI}(E_j \mid e, E_k)
  $$

### 4.5 Quick questions (slide 21)

The slide gives only the questions. Worked answers (not on the slide):

| Question | Answer | Reason |
|---|---|---|
| The soup of the day is clam chowder or split pea, and you would order neither. Value of knowing which? | 0 | The decision is the same for both outcomes |
| Two kinds of plastic forks, one slightly sturdier. Value of knowing which? | small | The decision can change, but the utilities differ only slightly |
| Lottery with a prize of $0 or $100 and a 1% chance of winning. Value of knowing the winning number? | large, about $99 | Expected winnings rise from $1 to $100 |

Information has value only to the extent that it can change the decision, and in proportion to how much the outcomes differ in utility.

### 4.6 Imperfect information (slide 22)

There is no separate "value of imperfect information" in this formulation. Information always means the observation of a node of the decision network. Noisy data means that the node observed is not the original variable but another variable that is a noisy version of it (as `Forecast` is for `Weather`).

### 4.7 VPI question and the independence rule (slide 23)

Network: `DrillLoc → U`, `OilLoc → U`, `OilLoc → ScoutingReport`, and a `Weather` node drawn with no edges.

General rule from the slide:

$$
\text{If } \mathrm{Parents}(U) \perp\!\!\!\perp Z \mid \text{CurrentEvidence}, \text{ then } \mathrm{VPI}(Z \mid \text{CurrentEvidence}) = 0
$$

The slide gives only the questions. Worked answers (not on the slide), for the network as drawn:

| Question | Answer |
|---|---|
| $\mathrm{VPI}(\text{OilLoc})$ | $k/2$ |
| $\mathrm{VPI}(\text{ScoutingReport})$ | between 0 and $k/2$; depends on how reliable the report is |
| $\mathrm{VPI}(\text{Weather})$ | 0: Weather is independent of the parents of U |
| $\mathrm{VPI}(\text{Weather} \mid \text{ScoutingReport})$ | 0: still independent given the report |

## 5. Key takeaways

- A decision network separates three things: what the agent sets (action nodes), what the world does (chance nodes with conditional probability tables) and what the agent wants (utility table).
- Action nodes have no parents and no distribution. They are treated as evidence, and the evidence the agent has seen enters the decision through conditioning, not through an edge into the action node.
- Choosing an action is inference followed by one expectation and one max: posterior over the parents of U, then EU per action, then argmax.
- VPI is an expectation over MEUs. It is never negative, it is zero when the observation cannot change the decision or is independent of the parents of U given the evidence, and the values of several observations do not add up.
- A decision network is a one-step decision problem. An MDP chains such steps: the utility of a step becomes reward plus the discounted value of the next state.

## 6. Links

- MDP background: `01 Markov Decision Processes I summary.md`, `02 Markov Decision Processes II summary.md`.
- Slide 9 in detail: `WORK\ANALYSIS\FILES\Desigion network example.md`.
- Related note: `WORK\ANALYSIS\05 T3 - Bellman equation.md`, which uses this network as a toy example. Points of contact:
  - The action node without parents and without a distribution is the decision-network form of "agent behaviour is not part of the world model used for planning".
  - The step "posterior for the parents of the utility node given the evidence" is a recognition step followed by a planning step, in that order.
