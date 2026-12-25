# Probabilistic Graphical Models: summary

| | |
|---|---|
| **Source file** | `BOOKS\probabilistic graphical models.pdf` |
| **Book** | Daphne Koller, Nir Friedman, *Probabilistic Graphical Models: Principles and Techniques*, MIT Press, 2009 |
| **Size** | 1,270 PDF pages; 24 chapters in 4 parts, appendix A |
| **Page numbers** | Printed page numbers are used below. PDF page = printed page + 37 |
| **Level** | Graduate reference. Definitions, theorems with proofs, algorithms in pseudocode, case-study boxes. Sections marked with a star in the book are advanced |
| **Summary written** | 2026-11-29 |
| **Basis of this summary** | Contents down to subsections, the summary sections of chapters 3, 5, 6, 9, 10, 12, 15, 19, 21 and 23, and general knowledge of the book. It was not read in full. Check the page before citing a detail |

## 1. Overview

The book is the standard reference for representing a joint distribution over many variables by a graph, for answering queries on it, and for learning it from data. It is organised by three questions and adds decisions at the end.

| Part | Chapters | Question |
|---|---|---|
| I Representation | 3 to 8 | Which independencies does a graph state, and which distributions can it encode |
| II Inference | 9 to 15 | How to compute a conditional probability or a most probable assignment |
| III Learning | 16 to 20 | How to obtain parameters and structure from data |
| IV Actions and decisions | 21 to 23 | What changes when the agent intervenes and chooses |

For this project it is the reference against which the probabilistic relation network of the manuscript has to be compared. Almost every structure the manuscript and the notes introduce has a named counterpart here (section 4).

## 2. Notation and central terms

| Term | Meaning |
|---|---|
| $P \models (X \perp Y \mid Z)$ | in $P$, $X$ is independent of $Y$ given $Z$ |
| $\mathcal{I}(P)$, $\mathcal{I}(\mathcal{G})$ | the independencies that hold in $P$; those stated by graph $\mathcal{G}$ |
| I-map | $\mathcal{G}$ is an I-map of $P$ if $\mathcal{I}(\mathcal{G}) \subseteq \mathcal{I}(P)$. A minimal I-map loses the property when any edge is removed. A perfect map has equality |
| CPD | conditional probability distribution $P(X \mid \mathrm{Pa}_X)$ of one node |
| Factor $\phi(D)$ | a nonnegative function of the variables $D$ (its scope). Operations: product, marginalisation, reduction by evidence |
| Gibbs distribution | $P(X) = \frac{1}{Z}\prod_i \phi_i(D_i)$; $Z$ is the partition function |
| d-separation | the graph test for independence in a directed graph; an active trail is a path along which influence can flow given the evidence |
| I-equivalence | two graphs state the same independencies: same skeleton and same v-structures |
| Moral graph | the undirected graph obtained by connecting the parents of every node |
| Clique tree | a tree of clusters with the running intersection property; "calibrated" when neighbouring cliques agree on their shared variables |
| Induced width | the size of the largest factor created by an elimination ordering, minus one; it governs the cost of exact inference |
| 2-TBN | the transition model of a dynamic Bayesian network, over two consecutive time slices |

## 3. Content by part

### 3.1 Foundations (chapters 1 and 2)

Chapter 2 (p. 15) fixes probability theory (events, conditioning, chain rule, Bayes' rule, random variables, independence, queries, continuous spaces, expectation) and graph terms (2.2, p. 34). The three kinds of query are defined here: a conditional probability query, a MAP query (the most probable joint assignment) and a marginal MAP query.

### 3.2 Part I: representation (chapters 3 to 8)

| Ch. | Page | Content |
|---|---|---|
| 3 Bayesian networks | 45 | Naive Bayes (3.1.3); local independencies; factorisation $P(X_1..X_n) = \prod_i P(X_i \mid \mathrm{Pa}_{X_i})$; d-separation, soundness and completeness (3.3); I-equivalence (3.3.4); minimal I-maps and perfect maps (3.4) |
| 4 Undirected models | 103 | Factors and Gibbs distributions (4.2); pairwise, local and global Markov independencies and the Hammersley-Clifford theorem (4.3); factor graphs, log-linear models and features (4.4); conversion between directed and undirected models, chordal graphs (4.5); conditional random fields and chain graphs (4.6) |
| 5 Local probabilistic models | 157 | Tabular CPDs; deterministic CPDs (5.2); context-specific independence, tree-CPDs and rule CPDs, multiplexers (5.3); independence of causal influence, noisy-or, generalised linear models (5.4); continuous and hybrid CPDs (5.5); conditional Bayesian networks and encapsulated CPDs (5.6) |
| 6 Template-based representations | 199 | Temporal models: Markov assumption, stationarity, dynamic Bayesian networks, hidden Markov models, linear dynamical systems (6.2); template variables and factors (6.3); plate models and probabilistic relational models (6.4); undirected templates, Markov logic networks (6.5); uncertainty about relations and about which objects exist (6.6) |
| 7 Gaussian networks | 247 | Multivariate Gaussians in covariance and information form; linear Gaussian Bayesian networks; Gaussian Markov random fields |
| 8 Exponential family | 261 | Sufficient statistics; entropy and relative entropy of a network; I-projection and M-projection |

Results to remember:

- For a Bayesian network three statements are equivalent: $P$ factorises over $\mathcal{G}$; $P$ satisfies the local independencies; $P$ satisfies the independencies given by d-separation (3.2.3, 3.3).
- For a Markov network the same equivalence holds only for positive distributions (4.3).
- The two families encode different sets of independencies. A v-structure has no undirected equivalent, and a loop of four nodes has no directed one. Converting loses independencies unless the graph is chordal (4.5).
- A graph hides part of the structure. Independencies that hold only for some values of a variable need structured CPDs (5.3).

### 3.3 Part II: inference (chapters 9 to 15)

| Ch. | Page | Content |
|---|---|---|
| 9 Variable elimination | 287 | Exact and approximate inference are NP-hard (9.1); sum-product variable elimination (9.3); cost in terms of the induced graph and elimination orderings (9.4); conditioning as a trade of time for space (9.5); use of noisy-or and context-specific structure (9.6) |
| 10 Clique trees | 345 | Cluster graphs and clique trees; sum-product message passing and calibration in two passes (10.2); belief-update messages with division (10.3); building a clique tree (10.4) |
| 11 Inference as optimization | 381 | The energy functional; loopy belief propagation on cluster graphs, Bethe approximation, convergence (11.3); expectation propagation (11.4); mean field and structured variational methods (11.5) |
| 12 Particle-based inference | 487 | Forward sampling; likelihood weighting and importance sampling (12.2); Gibbs sampling, Metropolis-Hastings, mixing (12.3); collapsed particles (12.4) |
| 13 MAP inference | 551 | Max-product elimination and message passing; marginal MAP; linear programming relaxations; graph cuts; local search |
| 14 Hybrid networks | 605 | Gaussian elimination in canonical form; conditional linear Gaussian networks; linearisation; particle methods |
| 15 Temporal models | 651 | Filtering, prediction, smoothing (15.1); the forward pass as clique-tree propagation, entanglement of the belief state (15.2); factored belief states, particle filtering (15.3); Kalman filter and its extensions (15.4) |

Results to remember:

- Variable elimination is dynamic programming on the sum: sum out one variable at a time and keep the intermediate factors. Its cost is exponential in the induced width, not in the number of variables.
- A clique tree does the same work once and then answers all single-clique queries. Variable elimination and clique-tree inference have the same complexity; the tree pays off when many queries are asked.
- Loopy belief propagation has no general guarantee of convergence or accuracy. It is exact on trees.
- Likelihood weighting needs a directed model. Its samples are weighted by the probability of the evidence given the sampled parents.
- In a dynamic network the belief state over a time slice is in general fully correlated, even when the transition model is sparse (15.2.4). Exact tracking is then feasible only for small state spaces.

### 3.4 Part III: learning (chapters 16 to 20)

| Ch. | Page | Content |
|---|---|---|
| 16 Overview | 697 | Goals: density estimation, prediction, knowledge discovery; overfitting; generative and discriminative training |
| 17 Parameter estimation | 717 | Maximum likelihood and sufficient statistics; decomposition of the likelihood by node (17.2); Bayesian estimation with Dirichlet priors (17.3, 17.4); shared parameters and hierarchical priors (17.5); sample complexity (17.6) |
| 18 Structure learning | 783 | Constraint-based learning by independence tests (18.2); likelihood, BIC and Bayesian (BDe) scores (18.3); trees, known order, local search over graphs (18.4); Bayesian model averaging (18.5); learning tree-CPDs and template models (18.6) |
| 19 Partially observed data | 849 | Missing at random; loss of decomposition and identifiability (19.1); gradient ascent and expectation-maximization (19.2); Bayesian learning by sampling and variational methods (19.3); structural EM (19.4); hidden variables and their cardinality (19.5) |
| 20 Undirected models | 943 | The likelihood needs the partition function; gradient is "empirical minus expected feature counts"; conditional likelihood; pseudolikelihood and contrastive objectives; structure learning with $L_1$ |

Results to remember:

- With complete data the likelihood of a Bayesian network splits into one term per node, and for table-CPDs the estimate is a ratio of counts, $\hat\theta_{x \mid u} = M[u, x] / M[u]$.
- A Dirichlet prior adds imaginary counts: $P(x \mid u, D) = (M[u,x] + \alpha_{x \mid u}) / (M[u] + \alpha_u)$.
- The maximum likelihood score always prefers more edges. The Bayesian score and BIC trade fit against the number of parameters.
- With missing data or hidden variables the likelihood no longer decomposes and has many local optima. EM alternates inference of the missing values (expected counts) with estimation from those counts.
- An undirected model has no local estimates: every parameter depends on all others through $Z$.

### 3.5 Part IV: actions and decisions (chapters 21 to 23)

| Ch. | Page | Content |
|---|---|---|
| 21 Causality | 1009 | Conditioning against intervention (21.1); causal models and the mutilated network (21.2); identifiability and the rules of the do-calculus (21.3); functional models and counterfactuals, twinned networks (21.4 to 21.6); learning causal models, also from interventional data (21.7) |
| 22 Utilities and decisions | 1059 | Maximum expected utility and its axiomatic justification; utility of money and risk attitudes; elicitation; utilities of outcomes with several attributes, additive independence |
| 23 Structured decision problems | 1085 | Decision trees and backward induction (23.1); influence diagrams, decision rules, perfect recall (23.2); backward induction and the sum-max-sum rule (23.3); expected utility by variable elimination (23.4); optimising one decision rule at a time, strategic relevance (23.5); value of perfect information (23.7) |

Results to remember:

- An intervention $do(X = x)$ is computed in the mutilated network: the edges into $X$ are removed and $X$ is fixed. $P(Y \mid do(x))$ differs from $P(Y \mid x)$ whenever $X$ and $Y$ share a cause.
- A decision variable has no CPD; it has a decision rule that maps its observed parents to an action. The optimal rules of an influence diagram with perfect recall are found backward, alternating sums over chance variables with maxima over decisions (23.3.2).
- Without perfect recall the problem is a limited memory influence diagram; iterated optimisation of single decision rules reaches a local optimum (23.5).
- The value of perfect information is the gain in maximum expected utility from adding one information edge. It is never negative, and it is zero when the observation cannot change the decision (23.7).

### 3.6 Appendix A (p. 1137)

Information theory (entropy, relative entropy), convergence bounds (Chernoff, Hoeffding), graph algorithms, complexity classes, combinatorial search (local search, branch and bound), continuous optimisation (gradient methods, Lagrange multipliers, convex duality).

## 4. Counterparts of this project's structures

| In the manuscript, the notes or the analyses | In the book | Section |
|---|---|---|
| Outcome with values and relations; reduction of the outcome set by evidence | joint distribution as a table over assignments; factor reduction | 2.1, 4.2.3 |
| A dependency that holds only for some values | context-specific independence, tree-CPD, rule CPD | 5.3 |
| Abstract node with several concrete children treated as independent | naive Bayes model | 3.1.3 |
| Shared child of two abstract nodes; explaining away | v-structure, intercausal reasoning | 3.2, 3.3.1 |
| Several causes of one effect, each sufficient with some probability | noisy-or | 5.4.1 |
| Factorized network; "local joint distribution" | factorisation over a graph; factor; calibrated clique beliefs | 3.2.3, 4.2, 10.2.3 |
| Messages along LINK edges | sum-product message passing; exact on trees, approximate with loops | 10.2, 11.3 |
| Counting samples that contain the evidence | forward sampling with rejection; likelihood weighting | 12.1, 12.2 |
| The same pattern of nodes repeated at every step; THEN edges | template model, 2-TBN, unrolled dynamic Bayesian network | 6.2, 6.3 |
| Classes and instances | plate models, probabilistic relational models | 6.4 |
| Weights of hypotheses about the present, updated at each event | filtering, belief state, particle filtering | 15.1 to 15.3 |
| Probabilities from counts; pseudo-counts for unseen cases | maximum likelihood and Dirichlet estimates | 17.2, 17.3 |
| Fallback from a child class to its parent class | shared parameters, hierarchical priors | 17.5 |
| Abstract nodes built by an algorithm | hidden variables, structural EM | 19.4, 19.5 |
| The agent's action as a condition, not as a random event; habit in the data | intervention against conditioning; confounding | 21.1, 21.2 |
| Umbrella example; decision network; value of the forecast | influence diagram; value of perfect information | 23.2, 23.7 |
| A decision made from a shortened context | limited memory influence diagram | 23.2.3, 23.5 |
| Cycles in the graph | not covered for directed models (the book assumes acyclic graphs); undirected models and chain graphs allow them in another sense | 4.6.2 |

## 5. Key takeaways

1. A graph is two things at once: a list of independence statements and a recipe for writing the joint distribution as a product of small factors. The central theorems say when the two views agree.
2. The cost of exact inference is set by the structure of the graph (induced width), and it is NP-hard in general. Every practical system chooses between an exact method on a restricted structure and an approximate method.
3. Structure exists below the level of the graph, inside the CPDs. Context-specific and noisy-or structure can be used both for a compact model and for faster inference.
4. Learning with complete data is counting. Learning with hidden variables is inference plus counting, repeated.
5. Observing an action and performing it are different queries. A model learned from an agent's own behaviour answers the first; planning needs the second.

## 6. Links

- Related summaries in this project: `WORK\1_SUMMARIES\ARTICLES\` numbers 09 (context-specific independence), 18 (Markov logic networks), 26 (factor graphs), 27 (gates), 29 (probabilistic relational models), 52 and 53 (influence diagrams solved by inference).
- A short practical companion with code: `04 Mastering Probabilistic Graphical Models Using Python summary.md` in this folder.
- The decision chapters at an introductory level: `WORK\1_SUMMARIES\CS188\03 Decision Networks and Value of Information summary.md`.
