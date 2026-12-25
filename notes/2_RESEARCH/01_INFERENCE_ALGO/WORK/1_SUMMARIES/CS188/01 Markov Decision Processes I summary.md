# CS188 — Markov Decision Processes I: summary

| | |
|---|---|
| Source | `DOCS\CS188\Markov Decision Processes I.pdf` |
| Course | CS 188: Artificial Intelligence, UC Berkeley, Fall 2026. Slides by Dan Klein and Pieter Abbeel |
| Size | 57 slides |
| Position in the course | Lecture before "Markov Decision Processes II"; demo labels on the slides are `L8D…` |
| How it was read | Full text extraction, plus viewing of the slides that carry formulas, diagrams and tables. Gridworld snapshots for k = 4 and k = 6…12 were not transcribed |
| Slide numbers | PDF page numbers |

## 1. Overview

The deck defines the Markov decision process (MDP) as a search problem in which actions have random outcomes, and builds up to the first solution method, **value iteration**. The line of argument is:

1. A stochastic world needs a **policy** (an action for every state), not a plan (a fixed sequence of actions).
2. A reward sequence is scored by a **discounted sum**.
3. The optimal value of a state has a **recursive definition** (one step of expectimax).
4. Expectimax over the tree is wasteful, because states repeat and the tree is infinite. Computing **time-limited values** bottom-up, layer by layer, removes both problems. This is value iteration.

Two running examples are used: Grid World and Racing.

## 2. Notation

| Symbol | Meaning |
|---|---|
| $s \in S$ | state |
| $a \in A$ | action |
| $T(s,a,s') = P(s' \mid s,a)$ | transition function, also called the model or the dynamics |
| $R(s,a,s')$ | reward function; sometimes only $R(s)$ or $R(s')$ |
| $\gamma$ | discount |
| $\pi : S \to A$ | policy; $\pi^*$ is the optimal policy |
| $(s,a)$ | q-state: the agent is in $s$ and has committed to $a$, the outcome is not yet resolved |
| $(s,a,s')$ | transition |
| $V^*(s)$ | expected utility starting in $s$ and acting optimally |
| $Q^*(s,a)$ | expected utility after taking $a$ in $s$ and acting optimally afterwards |
| $V_k(s)$ | optimal value of $s$ if the game ends in $k$ more steps |

## 3. Content by section

### 3.1 Non-deterministic search and Grid World (slides 2–4)

Grid World is a 4 × 3 maze with one wall cell at (2,2), a terminal +1 at (4,3), a terminal −1 at (4,2) and the start at (1,1).

- **Noisy movement:** the intended direction happens with probability 0.8; with probability 0.1 each the agent moves to the left or to the right of the intended direction. If a wall is in the way, the agent stays in place.
- **Rewards:** a small "living" reward on every step (it can be negative) and a large reward at the end.
- **Goal:** maximise the sum of rewards.

Slide 4 contrasts a deterministic grid (one successor per action) with the stochastic grid (three possible successors per action).

### 3.2 Definition of an MDP (slides 5–6)

An MDP is given by a set of states, a set of actions, a transition function $T(s,a,s')$, a reward function $R(s,a,s')$, a start state and possibly a terminal state. It is a non-deterministic search problem; expectimax solves it, but a better tool follows.

"Markov" here means that the outcome of an action depends only on the current state and action:

$$
P(S_{t+1}=s' \mid S_t=s_t, A_t=a_t, S_{t-1}=s_{t-1}, A_{t-1}, \dots, S_0=s_0) = P(S_{t+1}=s' \mid S_t=s_t, A_t=a_t)
$$

This is the same assumption as in search, where the successor function depends on the current state and not on the history.

### 3.3 Policies (slides 7–8)

- In deterministic search the answer is a plan. In an MDP the answer is an optimal policy $\pi^* : S \to A$.
- An optimal policy maximises expected utility when followed. An explicit policy defines a reflex agent.
- Expectimax does not produce a whole policy; it produces the action for one state.

Slide 8 shows how the optimal policy of Grid World changes with the living reward:

| Living reward $R(s)$ | Behaviour of the optimal policy |
|---|---|
| −0.01 | Very cautious: the agent takes the long way round and, next to the −1 cell, moves away from it even at the cost of bumping into walls |
| −0.03 | Still avoids the −1 cell, but accepts a little more risk |
| −0.4 | Takes the shortest route to +1 and accepts the risk of falling into −1 |
| −2.0 | Life is so costly that the agent heads for the nearest exit, including the −1 cell |

### 3.4 Racing example (slides 9–12)

A robot car wants to travel far, quickly. States: Cool, Warm, Overheated (terminal). Actions: Slow, Fast. Going fast doubles the reward.

| $s$ | $a$ | $s'$ | $T(s,a,s')$ | $R(s,a,s')$ |
|---|---|---|---|---|
| Cool | Slow | Cool | 1.0 | +1 |
| Cool | Fast | Cool | 0.5 | +2 |
| Cool | Fast | Warm | 0.5 | +2 |
| Warm | Slow | Cool | 0.5 | +1 |
| Warm | Slow | Warm | 0.5 | +1 |
| Warm | Fast | Overheated | 1.0 | −10 |
| Overheated | (end) | Overheated | 1.0 | 0 |

Slide 12 draws the search tree for this MDP: car nodes are states, green circles are q-states.

### 3.5 MDP search trees (slide 13)

Every state of an MDP is the root of an expectimax-like tree with alternating layers: state $s$ (max node) → q-state $(s,a)$ (chance node) → next state $s'$. An edge from a q-state to $s'$ is a transition and carries $T(s,a,s')$ and $R(s,a,s')$.

### 3.6 Utilities of sequences and discounting (slides 14–20)

Two questions about preferences over reward sequences: more or less ([1,2,2] against [2,3,4]) and now or later ([0,0,1] against [1,0,0]).

- It is reasonable to maximise the sum of rewards and also to prefer earlier rewards. The solution is exponential decay: a reward is worth 1 now, $\gamma$ one step later, $\gamma^2$ two steps later.
- In the tree, the discount is multiplied in once for every level descended.
- Reasons to discount: sooner rewards probably do have higher utility, and discounting helps the algorithms converge.
- Example with $\gamma = 0.5$: $U([1,2,3]) = 1 + 0.5 \cdot 2 + 0.25 \cdot 3 = 2.75$, and $U([1,2,3]) < U([3,2,1])$.

**Stationary preferences (slide 18, starred).** If preferences are stationary,

$$
[a_1, a_2, \dots] \succ [b_1, b_2, \dots] \iff [r, a_1, a_2, \dots] \succ [r, b_1, b_2, \dots]
$$

then utilities can be defined in only two ways:

$$
\text{additive: } U([r_0, r_1, r_2, \dots]) = r_0 + r_1 + r_2 + \dots
\qquad
\text{discounted: } U([r_0, r_1, r_2, \dots]) = r_0 + \gamma r_1 + \gamma^2 r_2 + \dots
$$

**Quiz (slide 19).** A row of five cells a…e, exit reward 10 in a and 1 in e, actions East, West and Exit (Exit only in a and e), deterministic transitions. The slide gives only the questions. Worked answers (not on the slide):

- $\gamma = 1$: go West from b, c and d (10 beats 1 and distance does not matter).
- $\gamma = 0.1$: West from b and c, East from d (from d: West is worth $10\gamma^3 = 0.01$, East is worth $1\gamma = 0.1$).
- West and East are equally good in d when $10\gamma^3 = \gamma$, so $\gamma = 1/\sqrt{10} \approx 0.316$.

**Infinite utilities (slide 20).** If the game never ends, the sum of rewards may be infinite. Three remedies:

- **Finite horizon:** stop after a fixed number of steps $T$. This gives non-stationary policies ($\pi$ depends on the time left).
- **Discounting** with $0 < \gamma < 1$:
  $$
  U([r_0, \dots, r_\infty]) = \sum_{t=0}^{\infty} \gamma^t r_t \le \frac{R_{\max}}{1-\gamma}
  $$
  A smaller $\gamma$ means a shorter effective horizon.
- **Absorbing state:** guarantee that every policy eventually reaches a terminal state (like Overheated in Racing).

### 3.7 Optimal quantities (slides 21–32)

Definitions of $V^*(s)$, $Q^*(s,a)$ and $\pi^*(s)$ as in section 2. The recursive definition of value (slide 32):

$$
V^*(s) = \max_a Q^*(s,a)
$$

$$
Q^*(s,a) = \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

$$
V^*(s) = \max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V^*(s') \right]
$$

Gridworld snapshots after 100 iterations (slides 24–31). Rows are listed top to bottom, `#` is the wall:

| Noise | Discount | Living reward | V values |
|---|---|---|---|
| 0 | 1 | 0 | every non-terminal cell 1.00 |
| 0.2 | 1 | 0 | every non-terminal cell 1.00 (the policy changes: cells next to −1 move away from it) |
| 0.2 | 0.9 | 0 | 0.64, 0.74, 0.85, **+1** / 0.57, #, 0.57, **−1** / 0.49, 0.43, 0.48, 0.28 |
| 0.2 | 0.9 | −0.1 | 0.31, 0.51, 0.72, **+1** / 0.15, #, 0.36, **−1** / 0.01, 0.01, 0.15, −0.09 |

Each V snapshot is paired with a Q snapshot that shows four values per cell, one per action. The V value of a cell is the largest of its four Q values.

### 3.8 Why not expectimax (slides 33–35)

The racing tree shows two problems:

- **States repeat.** Idea: compute each needed quantity once.
- **The tree is infinite.** Idea: do a depth-limited computation with increasing depth until the change is small. Deep parts of the tree stop mattering when $\gamma < 1$.

### 3.9 Time-limited values (slides 36–51)

$V_k(s)$ is the optimal value of $s$ if the game ends in $k$ more steps; it equals the result of a depth-$k$ expectimax from $s$.

Gridworld with noise 0.2, discount 0.9, living reward 0 (rows top to bottom, `#` is the wall):

| k | V values |
|---|---|
| 0 | all 0.00 |
| 1 | 0, 0, 0, **+1** / 0, #, 0, **−1** / 0, 0, 0, 0 |
| 2 | 0, 0, 0.72, **+1** / 0, #, 0, **−1** / 0, 0, 0, 0 |
| 3 | 0, 0.52, 0.78, **+1** / 0, #, 0.43, **−1** / 0, 0, 0, 0 |
| 5 | 0.51, 0.72, 0.84, **+1** / 0.27, #, 0.55, **−1** / 0, 0.22, 0.37, 0.13 |
| 100 | 0.64, 0.74, 0.85, **+1** / 0.57, #, 0.57, **−1** / 0.49, 0.43, 0.48, 0.28 |

Value spreads outwards from the terminal cells by one cell per iteration. Check of the first non-zero value: $0.8 \cdot 0.9 \cdot 1 = 0.72$.

### 3.10 Value iteration (slides 52–56)

1. Start with $V_0(s) = 0$: with no steps left, the expected sum of rewards is zero.
2. Given the vector $V_k$, do one ply of expectimax from every state:
   $$
   V_{k+1}(s) \leftarrow \max_a \sum_{s'} T(s,a,s') \left[ R(s,a,s') + \gamma V_k(s') \right]
   $$
3. Repeat until convergence.

- **Cost of one iteration:** $O(S^2 A)$.
- **Theorem:** the values converge to the unique optimal values. The policy may converge long before the values do.

**Racing example without discount (slides 54–55):**

| | Cool | Warm | Overheated |
|---|---|---|---|
| $V_0$ | 0 | 0 | 0 |
| $V_1$ | 2 | 1 | 0 |
| $V_2$ | 3.5 | 2.5 | 0 |

Derivation of $V_2$: for Cool, Slow gives $1 + 2 = 3$ and Fast gives $0.5(2+2) + 0.5(2+1) = 3.5$. For Warm, Slow gives $0.5(1+2) + 0.5(1+1) = 2.5$ and Fast gives $-10$.

**Convergence (slide 56, starred):**

- Case 1: if the tree has maximum depth $M$, then $V_M$ holds the exact values.
- Case 2: if $\gamma < 1$. $V_k$ and $V_{k+1}$ are results of depth-$(k+1)$ expectimax on nearly identical trees; the only difference is the bottom layer, where $V_{k+1}$ has real rewards and $V_k$ has zeros. That layer is worth at most $R_{\max}$ and at least $R_{\min}$, and it is discounted by $\gamma^k$. So $V_k$ and $V_{k+1}$ differ by at most $\gamma^k \max|R|$, and the values converge as $k$ grows.

## 4. Key takeaways

- An MDP is fully specified by $(S, A, T, R, \gamma)$ plus a start state; the Markov property makes the current state sufficient for prediction.
- The solution of an MDP is a policy, and its quality is the expected discounted sum of rewards.
- The living reward and the discount shape the policy: they set the trade-off between risk and speed.
- The three levels state → q-state → next state separate the agent's choice (max) from the world's response (expectation).
- Value iteration is expectimax done bottom-up with shared sub-results: one vector of values per depth.

## 5. Links

- Continued in `02 Markov Decision Processes II summary.md` (Bellman equations, policy evaluation, policy iteration).
- The one-shot version of the same computation is in `03 Decision Networks and Value of Information summary.md`.
- Related note: `WORK\ANALYSIS\05 T3 - Bellman equation.md`. The max / expectation split of section 3.5 corresponds to the separation of agent behaviour from world behaviour discussed there.
