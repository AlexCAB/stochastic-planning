# Summary report: "Cyclic Directed Probabilistic Graphical Model: A Proposal Based on Structured Outcomes"

- **Source:** `ARTICLES/Manuscript_composed_01_20230831.pdf` (41 pages, manuscript dated 2023-08-31, PDF produced 2023-10-25)
- **Author:** Oleksii Sirotkin, G.E. Pukhov Institute for Modeling in Energy Engineering
- **Code:** <https://github.com/AlexCAB/probabilistic-relational-network> (Python; reference [15])
- **Report date:** 2026-11-13

---

## 1. One-paragraph summary

The manuscript proposes a new probabilistic graphical model, the **probabilistic relation network (PRN)**, intended to capture directed and cyclic dependencies between random variables directly, without the workarounds that Bayesian networks (DAG only) and Markov networks (undirected only) need. The central idea is that each observed sample is not a point in sample space but a small connected graph, a **structured outcome**, whose vertices are variable values and whose edges are typed relations. The model is simply the set of all outcomes with nonzero probability; merging them gives a graph over variables that may be directed and cyclic. The paper defines the model formally, derives full joint and conditional distributions, gives three basic algorithms (learning, conditioning, joint computation), and shows numerically that a PRN reproduces the results of pgmpy on a standard Bayesian network and a standard Markov network.

## 2. Problem and motivation

- Bayesian networks model directed but not cyclic relations; Markov networks model cyclic but not directed relations.
- Real-world dependencies, especially those found during structure learning, are often both directed and cyclic.
- Existing fixes complicate the model: extra variables encoding relation type (Markov), splitting a cyclic graph into several DAGs (Bayesian), Markov-process interpretations of Bayesian networks (Kłopotek), or extended causal-inference algorithms (Semnani & Robeva).
- The paper's stance: define a new model rather than patch algorithms of existing ones. The resulting relation concept is more general than direction; any typed relation is allowed.

## 3. The model

### 3.1 Building blocks

| Concept                      | Definition in the paper                                                                                                                                                                                                                                                                     |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Outcome** ω = ⟨e, r⟩       | A connected graph. Vertices are events/values; edges are typed relations `e1 ∩r e2` with r from a set of relation types **R**. No restriction on value or relation types.                                                                                                                   |
| **Outcome probability**      | Frequentist: limiting share of experiments that produced exactly ω (Formula 1).                                                                                                                                                                                                             |
| **Event probability**        | P(e) = sum of P(ω) over all outcomes containing e (Formula 2).                                                                                                                                                                                                                              |
| **Random variable** V: Ω → E | A domain E of values such that no outcome contains two values of the same variable, and each value belongs to exactly one variable. Only discrete variables are treated.                                                                                                                    |
| **Unobserved value** u       | Every variable has a value u that never appears in any outcome; P(u) = 1 − Σ P(e) is "the probability the variable was not observed". This makes each variable's distribution sum to 1 (Theorem A, Appendix A). Dropping u and renormalising gives the practical distribution (Formula 10). |
| **PRN** Θ = ⟨V, R, O⟩        | Variables, relation types, and the set O of outcomes with nonzero probability. Two variables are linked iff some outcome relates their values. Variables with no connecting path are independent.                                                                                           |

The paper also gives counting formulas for the size of the sample space (Formula 3) and the maximum number of outcomes in a network (Formulas 11–12).

### 3.2 Distributions

- **Outcome distribution** P(Θ): the probabilities of all outcomes in O.
- **Full joint network** Θ̂: the subset of outcomes that include one value from every variable. Only nonzero-probability combinations need be stored.
- **Conditional network** Θ|ω̌: given evidence outcome ω̌, keep an outcome if it shares no variables with the evidence, or if the evidence is a subgraph of it (values and relations); then renormalise (Formulas 16–17).

### 3.3 Factorized relation network

A special case in which outcomes fall into groups (factors) where every outcome in a group covers the same variable set, with no empty outcome and no shared edges between outcomes. Each factor then holds a full joint distribution over its variables, P(u) = 0, and the network is essentially a **factor graph**. Conditional independence holds when all paths between two variables are blocked by observed variables and no outcome spans the neighbours of a blocking vertex (Theorem B, Appendix B).

### 3.4 Worked example

Two coins (25¢, 50¢) tossed 10 times, recording face and landing order via relations r1 = "2 after 1" and r2 = "1 after 2". From the ten outcomes the paper computes:

- 12 possible outcomes, 8 observed with nonzero probability
- P(V1) = {h: 6/10, t: 2/10, u: 2/10}; P(V2) = {h: 3/10, t: 3/10, u: 4/10}
- Normalised: V1 = {3/4, 1/4}, V2 = {1/2, 1/2}
- Relation-aware conditional: P(h1 | h2 occurred after it) = 2/3

A third coin is then added to illustrate a factorized network with two factors.

## 4. Algorithms (Section 3, Appendix C)

1. **Building Θ from data (online learning).** Keep a map outcome → count; for each sample build its outcome graph and increment its count. P(ω) = count / total. Variables and relation types are the unions over stored outcomes.
2. **Conditional network Θ|ω̌ (outcome reduction).** Scan outcomes; delete those that share a variable with the evidence but do not contain it.
3. **Full joint network Θ̂ (factor product).** Possible only for factorized networks. For each variable, take all factors containing it, combine outcomes that agree on shared values into joined outcomes, multiply counts, replace the old factors with the new one.

The author states these are deliberately the simplest versions, meant to build intuition, and that the joint obtained by algorithm 3 is a guess: observing `a∩b` and `b∩c` only lets one assume `a∩b∩c` exists.

**Three-coin demonstration** (1¢, 5¢, 25¢; 10 tosses): 7 distinct outcomes learned; conditioning on `h1 ∩r1 h2` leaves two outcomes at 0.5 each; the full joint has two outcomes with probabilities 6/7 ≈ 0.857 and 1/7 ≈ 0.143. Manual calculation and the Python implementation agree.

## 5. Comparison with Bayesian and Markov networks (Section 4, Appendix D)

**Mapping.** Both model types are first viewed as factor graphs, then each factor becomes a group of outcomes:

- Markov: integer potential values become outcome counts directly (Formula 63).
- Bayesian: CPT entries are scaled by a constant η to integers and become counts of outcomes carrying a relation typed by the parent set (Formula 64).

Inference is then conditioning followed by the joint computation.

**Results against pgmpy.**

| Test | Model | Outcome |
|---|---|---|
| Full joint, 48 assignments | Student Bayesian network (D, I, G, S, L) | Match up to floating-point noise |
| Marginals given I=0, and given I=0, G=0 | same | Match (e.g. G = {0.2, 0.34, 0.46}; L = {0.1, 0.9}) |
| Full joint, 16 assignments | Friends Markov network (A–B–C–D loop) | Identical |
| Joint given A=0 | same | Identical |

## 6. Conclusions and future work stated by the author

- PRN is consistent with the probability axioms, learnable from data, and supports inference.
- Intended eventual use: kernel of large expert and decision-making systems. For now it is positioned as a tool for visualising and understanding joint distributions and as a base for better algorithms.
- Open directions:
  - **Memory-efficient representation.** The current array of outcome graphs is awkward; a flat, Gibbs-distribution-like structure would save memory and allow parallelism.
  - **Local joint distributions.** The full joint is infeasible for real models; an efficient algorithm that builds joints only over variables of interest is needed.
  - **Continuous variables.** Replace the edge sets between values with continuous bijective functions.

## 7. Reviewer observations

These are my own notes from reading, not claims made in the manuscript.

**Substantive**

- **The headline case is not tested numerically.** The title and motivation concern directed cyclic dependencies, but both numerical comparisons use models that existing tools already handle, each with a single untyped relation `"r"`. They show PRN can reproduce Bayesian and Markov results, not that it handles a directed cycle that they cannot. A worked directed-cyclic example with inference would be the most valuable addition.
- **Full joint only for factorized networks.** General PRNs with partial outcomes (the case learned from raw data) have no joint-inference procedure, and the factor-product algorithm is exponential, as the author acknowledges.
- **Theorem B.** Section 2.5 states the independence condition as "if"; Appendix B states "if and only if", but the proof argues only sufficiency.
- **Algorithm 3.2 vs Formula 16.** The definition requires both values and relations of the evidence to be contained in a kept outcome; the pseudocode checks values only.
- **Size formulas.** Section 2.6 says it computes |Ω| but applies Formulas 11–12 (for |O|) and gets 12; Formula 3 for |Ω| would give a different number for the same setup. The relationship between the two counts needs clarifying.
- **Bayesian mapping needs integer counts.** The η scaling works for tidy CPTs (η = 100 in the code, with an assert) but not for arbitrary real probabilities.

**Editorial**

- Formula 40–41: signs read `10/10 − 6/10 + 2/10`; should be `1 − (6/10 + 2/10)`.
- Equation number (45) is used twice.
- Appendix C.1: the count sum is written with eight terms (`1+2+2+1+1+1+1+1`) for seven outcomes; should be `2+3+1+1+1+1+1`.
- Appendix C.3 cites Formula 14 for the factorized condition; should be Formulas 19–20. The per-variable loops are all labelled "V1 domain".
- Table 1 is captioned "Two-coin-toss experiment" but shows three coins.
- Section 3.3 heading uses the factorized symbol where the full-joint symbol is meant; the same slip appears in Future work ("calculation of Θ⏞ ... will require huge computational resources").
- Typos: "relхation" (Cyrillic х) in the Section 2 heading; "design-making" in the abstract; "Latter" for "Letter" in the code comment; "wil=l" in Appendix A.
- Reference [5]: arXiv ID 1302.3595 is a 2013-format identifier paired with a May 2023 date; worth verifying. Several references have incomplete or garbled bibliographic details ([2], [3], [4]).
- The 48-line raw console dump in Section 4.2 would read better as a compact table or a maximum-absolute-difference figure.
