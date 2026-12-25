# CS188 — Markov Decision Processes II: summary

| | |
|---|---|
| Source | `DOCS\CS188\Markov Decision Processes II.pdf` |
| Course | CS 188: Artificial Intelligence, UC Berkeley, Fall 2026. Slides by Dan Klein and Pieter Abbeel |
| Size | 48 slides |
| Position in the course | Follows "Markov Decision Processes I"; demo labels on the slides are `L9D…`. Next lecture: reinforcement learning |
| How it was read | Full text extraction, plus viewing of the slides that carry formulas, diagrams and tables. Slides 23–35 (gridworld for k = 0…12) repeat the first deck and were not viewed again |
| Slide numbers | PDF page numbers |

## 1. Overview

The deck starts from the recursive definition of optimal value, names it the **Bellman equation**, and shows that every MDP algorithm is a variation of the same one-step lookahead:

| Task | Algorithm | What is plugged into the lookahead |
|---|---|---|
| Compute optimal values | Value iteration, or policy iteration | max over actions |
| Compute values of a given policy | Policy evaluation | the policy's action |
| Turn values into a policy | Policy extraction | argmax over actions |

It ends with the double-bandit example, which marks the border between **planning** (the MDP is known and is solved by computation) and **learning** (the MDP is unknown and the agent has to act to find out).

## 2. Notation

Same as in the first deck (`01 Markov Decision Processes I summary.md`, section 2), plus:

| Symbol | Meaning |
|---|---|
| $V^\pi(s)$ | expected total discounted reward starting in $s$ and following the fixed policy $\pi$ |
| $V^\pi_k(s)$ | $k$-th iterate of policy evaluation |
| $\pi_i$ | policy at step $i$ of policy iteration |

## 3. Content by section

### 3.1 Recap (slides 2–6)

Grid World and the MDP definition are repeated. Quantities:

- **Policy:** a map from states to actions.
- **Utility:** the sum of discounted rewards.
- **Value:** expected future utility from a state (a max node).
- **Q-value:** expected future utility from a q-state (a chance node).

Reference values for Grid World with noise 0.2, discount 0.9 and living reward 0 (rows top to bottom, `#` is the wall):

- $V^*$: 0.64, 0.74, 0.85, **+1** / 0.57, #, 0.57, **−1** / 0.49, 0.43, 0.48, 0.28
- $Q^*$: four numbers per cell; the largest one equals $V^*$ of the cell. For the cell left of the −1 exit: North 0.57, West 0.53, South 0.30, East −0.60.

### 3.2 The Bellman equations (slides 7–9)

"How to be optimal": step 1, take the correct first action; step 2, keep being optimal.

$$
V^*(s) = \max_a Q^*(s,a)
$$

$$
Q^*(s,a) = \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

$$
V^*(s) = \max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

- The Bellman equations **characterise** the optimal values: they are a condition that the values satisfy.
- Value iteration **computes** them, by turning the equation into an update:
  $$
  V_{k+1}(s) \leftarrow \max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V_k(s') \right]
  $$
- Value iteration is a fixed-point method. Its iterates $V_k$ also have a meaning of their own: they are the time-limited values.

Slide 10 repeats the convergence argument of the first deck: $V_k$ and $V_{k+1}$ differ by at most $\gamma^k \max|R|$.

### 3.3 Policy evaluation (slides 11–17)

**Fixed policies (slide 13).** An expectimax tree takes a max over all actions. If the policy $\pi$ is fixed, each state has one action, $\pi(s)$, and the tree has only chance branching. Its value depends on the chosen policy.

**Bellman equation for a fixed policy (slide 14):**

$$
V^\pi(s) = \sum_{s'} T(s,\pi(s),s') \left[ R(s,\pi(s),s') + \gamma V^\pi(s') \right]
$$

**Two ways to compute it (slide 17):**

1. Iterative updates, as in value iteration but without the max:
   $$
   V^\pi_0(s) = 0, \qquad V^\pi_{k+1}(s) \leftarrow \sum_{s'} T(s,\pi(s),s') \left[ R(s,\pi(s),s') + \gamma V^\pi_k(s') \right]
   $$
   Cost: $O(S^2)$ per iteration.
2. Without the max the equations are a **linear system** in the unknowns $V^\pi(s)$, so a linear solver gives the exact answer.

**Example (slides 15–16).** A bridge-like grid of 3 columns and 4 rows. The side columns are fire pits (terminal, −10) and the top cell of the middle column is the exit (+100). The three remaining cells of the middle column are evaluated under two policies:

| Cell of the middle column | Always go right | Always go forward |
|---|---|---|
| next to the exit | 1.09 | 70.20 |
| middle | −7.88 | 48.74 |
| farthest from the exit | −8.69 | 33.30 |

The same state has very different values under different policies. "Always go right" still gets a small positive value near the exit, because the noise sometimes moves the agent forward.

### 3.4 Policy extraction (slides 18–20)

**From values (slide 19).** Knowing $V^*$ is not enough to act; a one-step lookahead is needed, and it requires the model $T$ and $R$:

$$
\pi^*(s) = \arg\max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

**From q-values (slide 20).** With $Q^*$ the choice is trivial and needs no model:

$$
\pi^*(s) = \arg\max_a Q^*(s,a)
$$

Lesson of the slide: actions are easier to select from q-values than from values.

### 3.5 Policy iteration (slides 21–39)

**Problems with value iteration (slide 22):**

1. It is slow: $O(S^2 A)$ per iteration.
2. The max at each state rarely changes.
3. The policy often converges long before the values do. Slides 23–36 replay the Grid World iterations to show this.

**Policy iteration (slides 37–38)** alternates two steps until the policy stops changing:

1. **Evaluation.** For the current fixed policy $\pi_i$, iterate until the values converge:
   $$
   V^{\pi_i}_{k+1}(s) \leftarrow \sum_{s'} T(s,\pi_i(s),s') \left[ R(s,\pi_i(s),s') + \gamma V^{\pi_i}_k(s') \right]
   $$
2. **Improvement.** With these values fixed, take a one-step lookahead:
   $$
   \pi_{i+1}(s) = \arg\max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^{\pi_i}(s') \right]
   $$

The result is still optimal, and under some conditions it converges much faster.

**Comparison (slide 39):**

| | Value iteration | Policy iteration |
|---|---|---|
| What one iteration does | Updates the values and, implicitly, the policy (the max recomputes it) | Several cheap evaluation passes with one action per state, then one improvement pass that costs as much as a value iteration pass |
| Policy tracked explicitly | No | Yes |
| Result | All optimal values | All optimal values |

Both are dynamic programs for solving MDPs. After each improvement the new policy is better, or the algorithm is finished.

### 3.6 Summary of MDP algorithms (slide 40)

All the algorithms are Bellman updates built from the same one-step expectimax fragment. They differ only in whether a fixed policy is plugged in or a max over actions is taken.

### 3.7 Double bandits: planning and learning (slides 41–47)

**The MDP (slide 42).** States: Win (W), Lose (L). Actions: Blue, Red. No discount, 100 time steps, both states have the same value.

| Action | Outcome | Probability | Reward |
|---|---|---|---|
| Blue | stay or move to W | 1.0 | $1 |
| Red | move to W | 0.75 | $2 |
| Red | move to L | 0.25 | $0 |

**Offline planning (slide 43).** Solving an MDP is offline planning: all quantities are found by computation, the details of the MDP must be known, and the game is not actually played.

| Policy | Value over 100 steps |
|---|---|
| Play Red | 150 |
| Play Blue | 100 |

Check: Red is worth $0.75 \cdot 2 = 1.5$ per step.

**Playing (slides 44–46).** The slide shows ten outcomes of play: $2, $2, $0, $2, $2, $2, $2, $0, $0, $0. Then the rules change: Red's probabilities are unknown ("??"). A second run of ten outcomes is $0, $0, $0, $2, $0, $2, $0, $0, $0, $0.

**What just happened (slide 47).** That was learning, specifically reinforcement learning: the MDP existed, but it could not be solved by computation alone, so the agent had to act to find out. Ideas that appear:

- **Exploration:** unknown actions have to be tried to get information.
- **Exploitation:** eventually the agent has to use what it knows.
- **Regret:** even an intelligent learner makes mistakes.
- **Sampling:** because of chance, things have to be tried repeatedly.
- **Difficulty:** learning can be much harder than solving a known MDP.

## 4. Key takeaways

- The Bellman equation is a consistency condition between the value of a state and the values of its successors. Value iteration, policy evaluation, policy extraction and policy iteration are four ways of using it.
- Fixing the policy removes the max and makes the problem linear. Evaluation is therefore cheaper than optimisation and can be solved exactly.
- Values alone do not tell the agent what to do without the model; q-values do.
- The policy stabilises earlier than the values. Policy iteration exploits this.
- Planning needs $T$ and $R$. When they are unknown, they have to be estimated from samples obtained by acting, which brings in the exploration / exploitation trade-off.

## 5. Links

- Preceded by `01 Markov Decision Processes I summary.md`.
- The decision-network version of expected utility and the value of observing a variable are in `03 Decision Networks and Value of Information summary.md`.
- Related note: `WORK\ANALYSIS\05 T3 - Bellman equation.md`. Two points of contact:
  - Policy evaluation (section 3.3) is the computation with the agent's behaviour fixed; it uses only the world's response $T$ and the rewards. Value iteration replaces the fixed behaviour by a max. This matches the note's idea of keeping the agent's habit out of planning.
  - In the double-bandit example the transition probabilities are estimated from samples, as the note proposes for the probability of an action's result.
