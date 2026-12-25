# Algorithms for Decision Making: summary

| | |
|---|---|
| **Source file** | `BOOKS\Algorithms for Decision Making.pdf` |
| **Book** | Mykel J. Kochenderfer, Tim A. Wheeler, Kyle H. Wray, *Algorithms for Decision Making*, MIT Press, 2022 (this PDF is the authors' build of 2026-09-20; free at algorithmsbook.com) |
| **Size** | 700 PDF pages; 27 chapters in 5 parts, 7 appendices |
| **Page numbers** | Printed page numbers are used below. PDF page = printed page + 22 |
| **Level** | Graduate textbook. Needs calculus, linear algebra and basic probability. All algorithms are given as short Julia programs |
| **Summary written** | 2026-11-29 |
| **Basis of this summary** | Contents, the summary section of every chapter, and selected passages. The book was not read in full. Check the page before citing a detail |

## 1. Overview

The book treats one problem under growing uncertainty: an agent observes, acts and receives reward. Each part adds one source of uncertainty and gives the algorithms that handle it.

| Part | Chapters | What is uncertain | Model |
|---|---|---|---|
| I Probabilistic reasoning | 2 to 6 | the outcome of one decision | Bayesian network, decision network |
| II Sequential problems | 7 to 14 | the outcomes of a sequence of actions; the model is known | MDP |
| III Model uncertainty | 15 to 18 | the model itself; it is learned by acting | reinforcement learning |
| IV State uncertainty | 19 to 23 | the present state; only observations are available | POMDP |
| V Multiagent systems | 24 to 27 | the behaviour of other agents | games, Markov games, Dec-POMDP |

For this project it is the main single reference for the agent side: it has, in one notation and with code, almost every algorithm named in `WORK\2_IDEA_ANALYSIS\06 T3 - Analysis of Improvements notes.md` (source 3 there).

## 2. Notation

| Symbol | Meaning |
|---|---|
| $s, a, r, o$ | state, action, reward, observation |
| $T(s' \mid s, a)$, $R(s, a)$, $O(o \mid a, s')$ | transition, reward and observation model |
| $\gamma$ | discount factor |
| $\pi$ | policy; $\pi(s)$ or $\pi(a \mid s)$ |
| $U(s)$ | value (the book says "utility") of a state; $U^\pi$ for a policy, $U^*$ optimal |
| $Q(s, a)$ | action value; $A(s,a) = Q(s,a) - U(s)$ advantage |
| $b$ | belief: a distribution over states |
| $\alpha$ | alpha vector: the value of a conditional plan as a vector over states |
| $\theta$ | parameters of a model, policy or value function |

Note for this project: "utility" in the book is the value of a state or policy, and "reward" is what one step pays. This is the usage adopted in the T3 notes.

## 3. Content by part

### 3.1 Introduction (chapter 1, p. 1)

Decision making as an observe-act loop. Five ways to build an agent: explicit programming, supervised learning, optimization, planning, and reinforcement learning. The book concentrates on the last two. A short history and a section on societal impact.

### 3.2 Part I: probabilistic reasoning (chapters 2 to 6)

| Ch. | Page | Content |
|---|---|---|
| 2 Representation | 19 | Degrees of belief; distributions and mixtures; joint and conditional distributions; Bayesian networks; conditional independence and d-separation |
| 3 Inference | 43 | Exact inference by summing the joint; naive Bayes; sum-product variable elimination; belief propagation; inference is NP-hard; direct sampling, likelihood weighted sampling, Gibbs sampling; Gaussian models |
| 4 Parameter learning | 71 | Maximum likelihood; Bayesian learning with beta and Dirichlet priors (counts plus pseudocounts); nonparametric estimates; missing data by imputation and expectation-maximization |
| 5 Structure learning | 97 | The Bayesian score; K2 and local search over directed graphs; Markov equivalence classes; search over partially directed graphs |
| 6 Simple decisions | 111 | Rational preferences and the existence of a utility function; maximum expected utility; decision networks (chance, action and utility nodes); value of information; ways in which people are not rational |

Key formulas:

$$EU(a \mid o) = \sum_{s'} P(s' \mid a, o)\, U(s'), \qquad a^* = \arg\max_a EU(a \mid o)$$

$$VOI(O' \mid o) = \Big(\sum_{o'} P(o' \mid o) \max_a EU(a \mid o, o')\Big) - \max_a EU(a \mid o)$$

### 3.3 Part II: sequential problems with a known model (chapters 7 to 14)

| Ch. | Page | Content |
|---|---|---|
| 7 Exact solution methods | 133 | MDP; policy evaluation (iterative and by matrix inversion); policy iteration; value iteration; asynchronous (Gauss-Seidel) value iteration; linear program; linear dynamics with quadratic reward |
| 8 Approximate value functions | 161 | Local approximations (nearest neighbour, kernel smoothing, linear and simplex interpolation); global ones (linear regression on basis functions, neural networks) |
| 9 Online planning | 181 | Receding horizon; lookahead with rollouts; forward search; branch and bound; sparse sampling; Monte Carlo tree search; heuristic search; labeled heuristic search; open-loop planning |
| 10 Policy search | 213 | Monte Carlo policy evaluation; Hooke-Jeeves local search; genetic algorithms; cross entropy method; evolution strategies |
| 11 Policy gradient estimation | 231 | Finite differences; regression gradient; likelihood ratio; reward-to-go; baseline subtraction |
| 12 Policy gradient optimization | 249 | Gradient ascent; restricted and natural gradient; trust region (TRPO); clamped surrogate objective (PPO) |
| 13 Actor-critic methods | 267 | Actor-critic; generalized advantage estimation; deterministic policy gradient; actor-critic with Monte Carlo tree search |
| 14 Policy validation | 281 | Performance metrics; rare event simulation by importance sampling; robustness analysis and robust dynamic programming; trade analysis; adversarial analysis |

Key formulas:

$$U^*(s) = \max_a \Big( R(s,a) + \gamma \sum_{s'} T(s' \mid s, a)\, U^*(s') \Big)$$

$$Q^*(s,a) = R(s,a) + \gamma \sum_{s'} T(s' \mid s, a) \max_{a'} Q^*(s', a')$$

Online planning (chapter 9) in one table:

| Method | Idea | Cost and guarantee |
|---|---|---|
| Lookahead with rollouts | one step of lookahead; the rest is estimated by simulating a rollout policy | cheap; no guarantee |
| Forward search | all actions and all next states to depth $d$ | $O((\lvert S\rvert \lvert A\rvert)^d)$; exact to depth $d$ |
| Branch and bound | forward search with a lower bound on values and an upper bound on action values, used to prune | same worst case; exact |
| Sparse sampling | $m$ sampled next states per action instead of all | $O((m \lvert A\rvert)^d)$; no dependence on $\lvert S\rvert$ |
| Monte Carlo tree search | simulations that choose actions by an exploration bonus (UCB1), keep counts $N(s,a)$ and estimates $Q(s,a)$ | anytime |
| Heuristic search | simulations of the greedy policy from the current state, with a value update at each visited state; needs an upper bound as the start value | converges to the optimum on the reachable states |
| Labeled heuristic search | the same, with states marked as solved when their value has stopped changing | less recomputation |
| Open-loop planning | optimize a fixed sequence of actions | can be efficient; ignores future observations |

### 3.4 Part III: the model is not known (chapters 15 to 18)

| Ch. | Page | Content |
|---|---|---|
| 15 Exploration and exploitation | 299 | Bandits; a beta belief per arm; undirected strategies ($\epsilon$-greedy, explore-then-commit); directed strategies (softmax, quantile, UCB1, posterior sampling); optimal exploration by dynamic programming over beliefs, Gittins index; several states |
| 16 Model-based methods | 317 | Maximum likelihood model from counts $N(s,a,s')$; update schemes (full, randomized, prioritized sweeping); exploration with R-MAX; Bayesian model with Dirichlet counts; Bayes-adaptive MDP; posterior sampling |
| 17 Model-free methods | 335 | Incremental mean; Q-learning; Sarsa; eligibility traces; reward shaping; action value approximation; experience replay |
| 18 Imitation learning | 355 | Behavioural cloning; DAgger; SMILe; maximum margin and maximum entropy inverse reinforcement learning; GAIL |

Key formulas:

$$T(s' \mid s, a) \approx \frac{N(s,a,s')}{N(s,a)}, \qquad R(s,a) \approx \frac{\rho(s,a)}{N(s,a)}$$

$$Q(s,a) \leftarrow Q(s,a) + \alpha \big( r + \gamma \max_{a'} Q(s',a') - Q(s,a) \big) \quad \text{(Q-learning)}$$

$$F(s,a,s') = \gamma \beta(s') - \beta(s) \quad \text{(potential-based shaping, section 17.5)}$$

### 3.5 Part IV: the state is not known (chapters 19 to 23)

| Ch. | Page | Content |
|---|---|---|
| 19 Beliefs | 379 | Belief initialization; discrete state filter; Kalman, extended and unscented Kalman filters; particle filter; particle injection against particle deprivation |
| 20 Exact belief state planning | 407 | The belief-state MDP; conditional plans; alpha vectors; pruning; value iteration over alpha vectors; linear policies for linear Gaussian problems |
| 21 Offline belief state planning | 427 | QMDP; fast informed bound; fast lower bounds; point-based value iteration and its randomized form; sawtooth upper bound; point selection; sawtooth heuristic search; triangulated value functions |
| 22 Online belief state planning | 453 | Lookahead with rollouts; forward search; branch and bound; sparse sampling; Monte Carlo tree search over histories; determinized sparse tree search; gap heuristic search |
| 23 Controller abstractions | 471 | Finite state controllers as policies that keep no belief; policy iteration on controllers; nonlinear programming; gradient ascent |

Key formulas:

$$b'(s') \propto O(o \mid a, s') \sum_s T(s' \mid s, a)\, b(s) \quad \text{(discrete state filter)}$$

$$U(b) = \max_{\alpha \in \Gamma} \alpha^\top b, \qquad \pi_{QMDP}(b) = \arg\max_a \sum_s b(s)\, Q_{MDP}(s, a)$$

Points to remember:

- QMDP assumes that the state becomes known after one step. Its value is an upper bound, and it never chooses an action only for the information it gives.
- A conditional plan is a tree: an action, then one subplan per observation. Its value is linear in the belief (an alpha vector).
- A controller is a graph of nodes with an action per node and a successor per observation. It needs no belief update at run time.
- Exact POMDP solutions exist in practice only for small finite-horizon discrete problems.

### 3.6 Part V: several agents (chapters 24 to 27)

| Ch. | Page | Content |
|---|---|---|
| 24 Multiagent reasoning | 493 | Simple games; best response and softmax response; dominant strategy, Nash and correlated equilibrium; iterated best response; hierarchical softmax; fictitious play; gradient ascent |
| 25 Sequential problems | 517 | Markov games; Nash equilibrium as a nonlinear program; fictitious play; Nash Q-learning |
| 26 State uncertainty | 533 | Partially observable Markov games; conditional plans and controllers as policies; dynamic programming with pruning |
| 27 Collaborative agents | 545 | Dec-POMDP and its subclasses; dynamic programming; iterated best response; heuristic search; nonlinear programming |

### 3.7 Appendices

| App. | Page | Content |
|---|---|---|
| A Mathematical concepts | 561 | Measure and probability spaces, metric spaces, convexity, entropy, cross entropy, relative entropy, gradient ascent, Monte Carlo estimation, importance sampling, contraction mappings, graphs |
| B Probability distributions | 573 | Table of common distributions |
| C Computational complexity | 575 | Asymptotic notation, time and space classes, decidability |
| D Neural representations | 581 | Feedforward, convolutional and recurrent networks, autoencoders, adversarial networks |
| E Search algorithms | 599 | Search problems and graphs; forward search; branch and bound; dynamic programming; heuristic search (A*) |
| F Problems | 609 | The test problems used in the book (list below) |
| G Julia | 627 | The parts of the language the code uses |

Test problems in appendix F: hex world, 2048, cart-pole, mountain car, simple regulator, aircraft collision avoidance, crying baby, machine replacement, catch; for several agents: prisoner's dilemma, rock-paper-scissors, traveler's dilemma, predator-prey hex world, multicaregiver crying baby, collaborative predator-prey hex world.

## 4. Where to look for the open points of this project

| Point in the T3 analysis | Chapter and section |
|---|---|
| One-step decision, decision network, value of information (N4, Q8) | 6.4 to 6.6 |
| Bellman backup; values stored and updated (N12) | 7.2 to 7.6 |
| How to find the best action under a time limit (Q7) | 9 (all sections), appendix E |
| Open-loop chains against closed-loop policies (N5) | 9.9 |
| Counts as the model; `n(s,a,s′)/n(s,a)` (Q12) | 16.1 |
| Updating stored values after a change, largest change first (Q14) | 16.2 (prioritized sweeping) |
| Untried actions and optimism (T1-8.7) | 15.3, 15.4, 16.3 |
| Uncertainty about the model as part of the state | 16.5, 16.6 |
| Spreading rewards; safe shaping (Q11) | 17.5 |
| Weights of hypotheses about the present (Q13) | 19.2 (discrete state filter), 19.6 and 19.7 (particles and injection, the counterpart of the restart share) |
| Sum over hypotheses per action (N13.5) | 21.1 (QMDP) |
| Planning over hypotheses themselves; value of looking and waiting | 20.1 to 20.3, 22.5, 22.6 |
| Bounds that order and close a search | 9.4, 21.2, 21.3, 21.6, 22.3, 22.7 |
| Policies as graphs without a belief (the planning graph as a controller) | 23 |
| Recorded behaviour as a source of a policy (habit) | 18.1, 18.2 |
| Checking a policy; rare failures | 14 |
| Small worlds for tests | appendix F: crying baby (two hidden states, an action that only informs), hex world, machine replacement |

## 5. Key takeaways

1. The same backup, a maximum over actions and an expectation over what follows, is used from the one-step decision network to the POMDP. The parts differ in what the expectation is taken over: outcomes, next states, models, or beliefs.
2. Offline methods compute a policy for all states in advance; online methods spend the time on states reachable from the present one. For large problems the book recommends combining them: an approximate value function offline and a search online.
3. A learned model is a table of counts. Exploration has to be added to it; the count-based forms (UCB1, R-MAX, Dirichlet posteriors) are the simplest.
4. With state uncertainty the belief is the state. Exact planning over beliefs does not scale; bounds (QMDP and fast informed bound above, point-based values below) and online search are the practical tools.
5. Every algorithm in the book is short enough to be read as a specification. The Julia code is a good source for test implementations.

## 6. Links

- Book site with the PDF and the code: https://algorithmsbook.com
- Related summaries in this project: `WORK\1_SUMMARIES\CS188\` (MDPs and decision networks at an introductory level); `03 Probabilistic Graphical Models summary.md` in this folder (the deeper treatment of chapters 2 to 6 of this book).
