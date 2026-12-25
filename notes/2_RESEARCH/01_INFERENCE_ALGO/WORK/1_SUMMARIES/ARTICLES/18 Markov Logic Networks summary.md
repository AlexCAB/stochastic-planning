# 18 — Markov Logic Networks

- **Citation:** M. Richardson, P. Domingos (2006), Machine Learning 62, pp. 107–136
- **Full text:** `ARTICLES/18 Markov Logic Networks.pdf`
- **What I read:** abstract, introduction, conclusion, definition of the count n_i(x); remaining detail from prior knowledge
- **Relevance to manuscript:** High (the established model built from typed relations and counts)

## What the article does

- A Markov logic network (MLN) is a set of first-order logic formulas, each with a weight. With a set of constants it defines a ground Markov network with one feature per grounding of each formula.
- The distribution is log-linear: P(x) ∝ exp(Σ_i w_i n_i(x)), where n_i(x) is the number of true groundings of formula i in world x.
- Inference by MCMC (Gibbs sampling, initialized with MaxWalkSat) over the minimal part of the ground network needed for the query.
- Weights learned by optimizing pseudo-likelihood; additional clauses learned by inductive logic programming.
- Evaluated on a real university database and knowledge base; open-source implementation (Alchemy).

## 1. Similarity

- **Relations are first-class.** Predicates in an MLN are typed relations between objects; the manuscript's outcomes are sets of typed relations between values.
- **Counts drive probability.** MLN probability depends on counts of satisfied groundings; PRN probability is the count of an outcome over the total.
- An outcome graph can be read as a conjunction of ground atoms r(e1, e2). A factorized PRN is then a Markov network whose features are these conjunctions.
- Both allow arbitrary cyclic dependency structure because the underlying model is undirected and globally normalized.
- Both combine learning from relational data with probabilistic inference.

## 2. Difference

- **Templates.** MLN formulas are quantified and apply to all objects of a type, so the model generalizes to unseen objects. PRN is propositional: each outcome is a specific configuration.
- **Weights versus counts.** MLN weights are fitted; PRN uses raw frequencies, which is the maximum-likelihood solution only for a fully saturated model.
- **Direction.** MLNs are undirected. PRN labels relations as directed, without semantic effect.
- **Inference.** Query-driven approximate inference that scales, versus exhaustive product.
- **Soft constraints.** MLN worlds violating a formula become less probable, not impossible. In a PRN an unobserved outcome has probability zero.

## 3. What it can add to the manuscript

- **Log-linear formulation.** Writing the factorized PRN as P ∝ exp(Σ w_ω n_ω) makes it a standard exponential-family model. That brings weight learning, regularization, pseudo-likelihood and a large body of theory at once, and it is the natural route to the "flat, Gibbs-distribution-like" representation the Future-work section asks for.
- **Lifted outcomes.** Allow outcome templates with variables in place of specific values. This is the largest available gain in compactness and generalization.
- **Query-driven inference.** Grounding only the part of the network relevant to the query is precisely the "local joint distribution" idea in Future work, already worked out.
- **Positioning and baseline.** MLNs are the obvious comparison for any model of typed relations. The manuscript should cite them, state the differences above, and ideally compare on a shared task.
