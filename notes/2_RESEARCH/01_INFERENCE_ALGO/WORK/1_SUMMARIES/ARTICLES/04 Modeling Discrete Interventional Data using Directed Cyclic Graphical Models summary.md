# 04 — Modeling Discrete Interventional Data using Directed Cyclic Graphical Models

- **Citation:** M. Schmidt, K. Murphy (2009), UAI-09, pp. 487–495. arXiv:1205.2617
- **Full text:** `ARTICLES/04 Modeling Discrete Interventional Data using.pdf`
- **What I read:** abstract, introduction, related work, §3–§6 (representation, Markov properties, interventions, data-generating process), discussion
- **Relevance to manuscript:** High — the closest prior model to the factorized PRN

## What the article does

- Represents a discrete joint distribution as a globally normalized product of non-negative "interventional potentials", one per node: p(x) = (1/Z) ∏ φ(x_i | x_parents(i)).
- Because normalization is global, the parent graph can be any directed graph, cycles included. A DAG model is recovered when the graph is acyclic and each potential is locally normalized (or sums to a constant per node).
- Independence is read by moralization (undirected separation); the Markov blanket is parents, children and co-parents.
- Gives direction an operational meaning through interventions: intervening on a node removes its potential, i.e. deletes incoming edges and keeps outgoing ones. A directed 2-cycle becomes a single edge out of the target.
- Interprets the model as the stationary distribution of a Gibbs-sampling process with feedback; covers inference and sampling; gives an exponential-family parametrization making parameter estimation convex; relaxes structure learning with group ℓ1 regularization.
- Evaluated on simulated data and the Sachs et al. flow-cytometry data, outperforming both DAG and undirected models.

## 1. Similarity

- **Same model family for the factorized case.** A factorized PRN is a globally normalized product of non-negative tables (outcome counts). Formula 64 with its constant η is the same observation as the article's footnote that a DAG model is recovered when each potential sums to a constant.
- Discrete variables only; directed graph with cycles allowed.
- **Same independence semantics.** Theorem B (path blocking) corresponds to the article's separation in the moralized graph.
- The article says outright that, before interventions are considered, the directed cyclic model is a re-parametrization of an undirected model. That is also true of the factorized PRN.

## 2. Difference

- **Unit of representation.** One potential per node over child and parents, versus arbitrary outcome graphs of any size, with any relation types, and with partial observation (the unobserved value u).
- **Meaning of direction.** The article defines it through interventions. The manuscript's directed relations are labels with no testable consequence.
- **Learning.** Regularized maximum likelihood (convex) versus raw frequency counting.
- **Inference.** Standard undirected-model inference and Gibbs sampling versus outcome reduction plus an exhaustive factor product.
- **Evidence.** Real interventional data versus toy coin examples and re-computation of two textbook networks.

## 3. What it can add to the manuscript

- **Positioning.** The manuscript must cite this paper and state what PRN adds beyond it: structured partial outcomes, multiple typed relations per variable pair, and learning with no parametric step. Without that, a reviewer can fairly say the factorized PRN is already known.
- **Interventional semantics.** Defining do() on a PRN as removing the outcomes or factor that carry relations into the target would give directed relations a meaning distinct from undirected ones, which the manuscript currently lacks.
- **Rigour for Theorem B.** The Markov-blanket derivation and moralization argument in §4 are a ready template for a complete proof.
- **Parametrization.** A log-linear form with regularization would let PRN generalize beyond observed outcomes instead of assigning zero probability to everything unseen.
- **Benchmark.** The Sachs data is a real dataset with known feedback loops and discrete (discretized) values, well suited to a first real PRN experiment with a cyclic model.
