# CS188 slides: index of the summaries

This folder holds summaries of the three CS188 slide decks stored in `DOCS\CS188` (CS 188: Artificial Intelligence, UC Berkeley, Fall 2026; slides by Dan Klein and Pieter Abbeel). Together they cover decision making under uncertainty when the model is known: sequential decisions (MDPs) and one-shot decisions with evidence (decision networks).

## 1. Files

| Summary | Source PDF | Slides | Content in one line |
|---|---|---|---|
| `01 Markov Decision Processes I summary.md` | `Markov Decision Processes I.pdf` | 57 | MDP definition, policies, discounting, optimal values $V^*$ and $Q^*$, time-limited values, value iteration and its convergence |
| `02 Markov Decision Processes II summary.md` | `Markov Decision Processes II.pdf` | 48 | Bellman equations, policy evaluation, policy extraction, policy iteration, comparison of the algorithms, planning against learning (double bandit) |
| `03 Decision Networks and Value of Information summary.md` | `Decision Networks and Value of Information.pdf` | 24 | Decision networks, expected utility and MEU given evidence, outcome trees, value of perfect information and its properties |

The files are numbered in reading order. The two MDP decks are consecutive lectures (demo labels `L8` and `L9`); the decision-network deck is a later lecture that refers back to expectimax and MDPs.

Each summary has the same structure: header table, overview, notation, content by section with slide numbers, key takeaways, links. Formulas are in LaTeX. Slide numbers are PDF page numbers.

## 2. Where to find what

| Topic | File | Section |
|---|---|---|
| Definition of an MDP, Markov property | 01 | 3.2 |
| Policy against plan; effect of the living reward | 01 | 3.3 |
| State, q-state, transition (search tree) | 01 | 3.5 |
| Discounting, stationary preferences, infinite horizon | 01 | 3.6 |
| Recursive definition of $V^*$ and $Q^*$ | 01 | 3.7 |
| Time-limited values $V_k$ | 01 | 3.9 |
| Value iteration, complexity, convergence proof sketch | 01 | 3.10 |
| Bellman equations | 02 | 3.2 |
| Policy evaluation (iterative and as a linear system) | 02 | 3.3 |
| Policy extraction from values and from q-values | 02 | 3.4 |
| Policy iteration; comparison with value iteration | 02 | 3.5 |
| Offline planning against reinforcement learning | 02 | 3.7 |
| Node types of a decision network | 03 | 3.1 |
| Action selection procedure | 03 | 3.2 |
| EU and MEU with and without evidence | 03 | 3.3 |
| Outcome trees | 03 | 3.4 |
| VPI: definition, workflow, properties | 03 | 4.3, 4.4 |
| When VPI is zero | 03 | 4.5, 4.7 |
| Noisy observations | 03 | 4.6 |

## 3. Formulas in one place

Optimal values (Bellman equations):

$$
V^*(s) = \max_a Q^*(s,a), \qquad Q^*(s,a) = \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

Value iteration:

$$
V_{k+1}(s) \leftarrow \max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V_k(s') \right]
$$

Policy evaluation:

$$
V^\pi(s) = \sum_{s'} T(s,\pi(s),s') \left[ R(s,\pi(s),s') + \gamma V^\pi(s') \right]
$$

Policy extraction:

$$
\pi^*(s) = \arg\max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right] = \arg\max_a Q^*(s,a)
$$

Decision network:

$$
\mathrm{EU}(a \mid e) = \sum_s P(s \mid e)\, U(s,a), \qquad \mathrm{MEU}(e) = \max_a \mathrm{EU}(a \mid e)
$$

Value of perfect information:

$$
\mathrm{VPI}(E' \mid e) = \left( \sum_{e'} P(e' \mid e)\, \mathrm{MEU}(e, e') \right) - \mathrm{MEU}(e)
$$

## 4. Examples and their numbers

| Example | File | Numbers worth remembering |
|---|---|---|
| Grid World 4 × 3, noise 0.2, discount 0.9, living reward 0 | 01 (3.7, 3.9), 02 (3.1) | $V^*$ of the start cell 0.49; cell next to +1 is 0.85 |
| Racing (Cool, Warm, Overheated), no discount | 01 (3.4, 3.10) | $V_1 = (2, 1, 0)$, $V_2 = (3.5, 2.5, 0)$ |
| Discounting quiz (row a…e, exits 10 and 1) | 01 (3.6) | West and East tie in d at $\gamma = 1/\sqrt{10}$ (worked out, not on the slide) |
| Bridge grid, two fixed policies | 02 (3.3) | Next to the exit: 1.09 for "always right", 70.20 for "always forward" |
| Double bandit, 100 steps | 02 (3.7) | Play Red 150, play Blue 100 |
| Umbrella and forecast | 03 (3.3, 4.2) | MEU: 70 with no evidence, 53 for a bad forecast, 95 for a good one; VPI(Forecast) = 7.8 |
| Oil drilling | 03 (4.1, 4.7) | VPI(OilLoc) = k/2 |

## 5. How the decks fit together

All three decks compute the same pattern, a max over the agent's choices of an expectation over the world's response:

| | Decision network | MDP |
|---|---|---|
| Number of decisions | one | a sequence |
| What the expectation is over | the parents of U, given the evidence: $P(s \mid e)$ | the next state: $T(s,a,s')$ |
| What is averaged | the utility $U(s,a)$ | reward plus discounted value of the next state |
| Where the probabilities come from | inference in the Bayes net | the transition model |
| Role of observations | explicit: evidence nodes, VPI | none: the state is fully observed |

Value of information adds one more layer on top: an expectation over the outcomes of an observation, taken before the max.

## 6. Links to the project notes

- `WORK\ANALYSIS\05 T3 - Bellman equation.md` cites the decision-network deck (slide 9) as a toy example.
- `WORK\ANALYSIS\FILES\Desigion network example.md` describes slide 9 of the decision-network deck in detail.
- Each summary ends with a short list of points of contact with that note. They are suggestions, not conclusions of the slides.

## 7. Notes on the summaries

- Answers marked "worked out, not on the slide" were added during summarising. The slides give only the questions.
- The table $P(F \mid W)$ and the joint $P(F, W)$ in file 03 are derived from the numbers on the slides; the slides themselves show only $P(W)$, $P(F)$ and $P(W \mid F=\text{bad})$.
- Gridworld snapshots for k = 4 and k = 6…12 were not transcribed.
