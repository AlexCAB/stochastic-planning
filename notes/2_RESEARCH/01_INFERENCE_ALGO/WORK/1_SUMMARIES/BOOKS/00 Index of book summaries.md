# Books: index of the summaries

This folder holds summaries of the five books stored in `BOOKS`. Two are about probability itself, two about probabilistic graphical models, and one about decision making. Together they cover the ground under the project: what a probability and a conditional distribution are, how a joint distribution is represented and queried, and how an agent chooses actions.

## 1. Files

| Summary | Source PDF | Authors, year | Pages | Content in one line |
|---|---|---|---|---|
| `01 A First Course in Probability summary.md` | `A First Course in Probability 9th Edition.pdf` | Ross, 2014 | 475 | Elementary probability: counting, conditioning, random variables, expectation, limit theorems, Markov chains, entropy, simulation |
| `02 A Modern Approach to Probability Theory summary.md` | `a-modern-approach-to-probability-theory.pdf` | Fristedt, Gray, 1997 | 775 | Measure-theoretic probability: random variables with values in general spaces, conditioning on information, construction of sequences, martingales, Markov and exchangeable sequences, processes |
| `03 Probabilistic Graphical Models summary.md` | `probabilistic graphical models.pdf` | Koller, Friedman, 2009 | 1,270 | Bayesian and Markov networks: representation, exact and approximate inference, learning, causality, influence diagrams |
| `04 Mastering Probabilistic Graphical Models Using Python summary.md` | `Mastering Probabilistic Graphical Models using Python.pdf` | Ankan, Panda, 2015 | 284 | The same topics in short form with code in the `pgmpy` library |
| `05 Algorithms for Decision Making summary.md` | `Algorithms for Decision Making.pdf` | Kochenderfer, Wheeler, Wray, 2022 | 700 | Decisions under uncertainty: decision networks, MDPs, online planning, reinforcement learning, POMDPs, several agents; all algorithms in Julia |

The files are numbered from foundations to application. Each summary has the same structure: header table, overview, notation or terms, content by chapter with page numbers, formulas or results to remember, use for this project, key takeaways, links.

**How the summaries were made.** For each book I read the contents, the preface and, where the book has them, the chapter summaries, plus selected passages. No book was read in full. Details beyond that come from general knowledge of these well-known texts. Each summary states its own basis in the header. Check the page in the book before citing a detail.

**Page numbers.** The summaries use printed page numbers. To open the page in the PDF add: Ross 9, Fristedt and Gray 21, Koller and Friedman 37, Ankan and Panda 21, Kochenderfer et al. 22.

## 2. Which book for which purpose

| Purpose | First choice | Then |
|---|---|---|
| Look up a formula or a standard distribution | 01 | 02 (tables on p. 60, 61) |
| An exact definition (conditional distribution, conditional independence, Markov sequence, stopping time) | 02 | 03, chapter 2 |
| Compare the relation network with existing graphical models | 03 | `WORK\1_SUMMARIES\ARTICLES\` |
| Build a small reference model and get exact answers for a test | 04 | 03 for the theory |
| An algorithm for planning, learning from experience or tracking the state | 05 | `WORK\1_SUMMARIES\CS188\` for an introduction |
| A small test world | 05, appendix F | |

## 3. Where to find what

| Topic | Book | Chapter or section |
|---|---|---|
| Counting, permutations, combinations | 01 | 1 |
| Axioms of probability; probability as belief | 01 | 2 |
| Probability spaces, σ-fields, measure | 02 | 1, 6 to 8 |
| Random variables with values in general spaces | 02 | 2 |
| Conditional probability, Bayes's formula, odds form | 01 | 3.2, 3.3 |
| Conditional probability as a probability; conditional independence of events | 01 | 3.5 |
| Conditioning on information (σ-fields); existence of conditional distributions | 02 | 21 |
| Conditional independence in a graph; d-separation | 03 | 3.3 |
| Standard discrete and continuous distributions | 01 | 4, 5 |
| Joint distributions, sums of independent variables | 01 | 6 |
| Exchangeable variables (elementary) | 01 | 6.8 |
| Exchangeable sequences, De Finetti theorem, posterior from counts | 02 | 27 |
| Expectation, covariance, conditional expectation, best predictor | 01 | 7 |
| Conditional expectation (rigorous) | 02 | 23 |
| Inequalities, laws of large numbers, central limit theorem | 01 | 8 |
| The same with proofs; characteristic functions; convergence in distribution | 02 | 12 to 15 |
| Construction of a sequence from "next given past" distributions | 02 | 22 |
| Markov chains (elementary) | 01 | 9.2 |
| Markov sequences, hitting times, equilibrium | 02 | 26 |
| Filtrations, stopping times | 02 | 11.3 |
| Martingales, optional sampling, optimal gambling strategy | 02 | 24 |
| Renewal theory; ergodic theorem | 02 | 25, 28 |
| Entropy, relative entropy | 01 | 9.3 |
| | 03 | 8.4, appendix A.1 |
| | 05 | appendix A.7 to A.10 |
| Simulation, rejection sampling, variance reduction | 01 | 10 |
| Bayesian networks: factorisation, I-maps | 03 | 3 |
| | 04 | 1 |
| | 05 | 2 |
| Markov networks, factors, factor graphs | 03 | 4 |
| | 04 | 2 |
| Context-specific independence, tree-CPDs, noisy-or | 03 | 5.3, 5.4 |
| Naive Bayes | 03 | 3.1.3 |
| | 04 | 7 |
| | 05 | 3.2 |
| Dynamic Bayesian networks, hidden Markov models | 03 | 6.2 |
| | 04 | 7 |
| Plate models, probabilistic relational models | 03 | 6.4 |
| Variable elimination | 03 | 9 |
| | 04 | 3 |
| | 05 | 3.3 |
| Clique trees, belief propagation | 03 | 10 |
| | 04 | 3 |
| Loopy belief propagation, variational methods | 03 | 11 |
| | 04 | 4 |
| Sampling: likelihood weighting, Gibbs | 03 | 12 |
| | 04 | 4 |
| | 05 | 3.6 to 3.8 |
| MAP queries | 03 | 13 |
| Filtering in temporal models | 03 | 15 |
| | 05 | 19 |
| Parameter learning from counts; Dirichlet priors | 03 | 17 |
| | 04 | 5 |
| | 05 | 4 |
| Structure learning | 03 | 18 |
| | 04 | 5 |
| | 05 | 5 |
| Missing data, hidden variables, EM | 03 | 19 |
| | 05 | 4.4 |
| Intervention against conditioning; causal models | 03 | 21 |
| Utility theory, maximum expected utility | 03 | 22 |
| | 05 | 6.1 to 6.4 |
| Decision networks (influence diagrams), value of information | 03 | 23 |
| | 05 | 6.5, 6.6 |
| MDPs: policy evaluation, value iteration, policy iteration | 05 | 7 |
| Online planning: forward search, branch and bound, sparse sampling, tree search, heuristic search | 05 | 9 |
| Search algorithms without chance (A*) | 05 | appendix E |
| Exploration and exploitation, bandits | 05 | 15 |
| Model from counts, prioritized sweeping, Bayes-adaptive MDP | 05 | 16 |
| Q-learning, Sarsa, reward shaping | 05 | 17 |
| Learning from recorded behaviour | 05 | 18 |
| Beliefs: discrete filter, Kalman filters, particle filter | 05 | 19 |
| POMDP planning: alpha vectors, QMDP, point-based methods, online search | 05 | 20 to 22 |
| Policies as finite state controllers | 05 | 23 |
| Games, Markov games, Dec-POMDP | 05 | 24 to 27 |
| `pgmpy` classes and methods | 04 | summary section 3 |

## 4. Relation to the other summaries of the project

| Folder | Relation |
|---|---|
| `WORK\1_SUMMARIES\ARTICLES\` | The articles go beyond the books in three directions: cyclic and other non-standard graphical models (02 to 29), decision theory and sequence models of behaviour (30 to 58), and state construction from histories (59 to 84). Book 03 is the background for the first group, book 05 for the other two |
| `WORK\1_SUMMARIES\CS188\` | Introductory slides on MDPs and decision networks. Book 05, chapters 6 and 7, covers the same material with algorithms; book 03, chapter 23, with theory |
| `WORK\2_IDEA_ANALYSIS\` | The T3 analysis cites book 05 and book 03 among its sources. Section 4 of summary 05 and section 4 of summary 03 map the open points of those analyses to chapters |
