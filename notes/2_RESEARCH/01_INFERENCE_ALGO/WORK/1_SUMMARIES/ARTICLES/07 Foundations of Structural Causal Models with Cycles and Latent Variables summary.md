# 07 — Foundations of Structural Causal Models with Cycles and Latent Variables

- **Citation:** S. Bongers, P. Forré, J. Peters, J. M. Mooij (2021), Annals of Statistics 49(5). arXiv:1611.06221
- **Full text:** `ARTICLES/07 FOUNDATIONS OF STRUCTURAL CAUSAL MODELS WITH CYCLES AND.pdf`
- **What I read:** abstract, introduction, discussion; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium–Low (different formalism, but a useful checklist)

## What the article does

- Studies structural causal models (SCMs) without assuming acyclicity or absence of latent confounders.
- Shows that with cycles the convenient properties of acyclic SCMs can all fail: a solution may not exist; observational, interventional and counterfactual distributions may not be unique; marginalization may not exist or may not respect the latent projection; a Markov property may not hold; the graph may not match the causal semantics.
- Proves each property holds under suitable (unique) solvability conditions.
- Introduces "simple SCMs", a cyclic class that keeps most of the convenient properties, and defines equivalence relations between SCMs at different levels (observational, interventional, counterfactual).

## 1. Similarity

- Same ambition: extend Bayesian-network-style modelling to directed cycles.
- Both must define how a cyclic graph determines a joint distribution and when that is well defined.

## 2. Difference

- Functional causal model with exogenous noise versus a frequency table of outcome graphs.
- General (continuous, non-linear) variables versus discrete.
- Interventions and counterfactuals are central here and absent in the manuscript.
- Theory only; no learning algorithm or software.

## 3. What it can add to the manuscript

- **A properties checklist.** The introduction lists six properties of acyclic models: unique induced distribution, closure under intervention, closure under marginalization, marginalization respecting projection, Markov property, graph consistent with semantics. The manuscript could add a short section answering each for PRN. Several have easy answers (a PRN always induces a unique outcome distribution; conditioning returns a PRN) and stating them would strengthen the "does not violate the probability axioms" claim.
- **Existence of the joint.** The solvability discussion has an analogue in §3.3: the factor product can be empty (the Φ = ∅ case in Appendix B). The manuscript should state when the full joint of a factorized PRN exists.
- **Equivalence of models.** Define when two PRNs are equivalent (same outcome distribution, same full joint), in the spirit of the paper's observational equivalence.
- **Marginal models.** Ties in with the unobserved value u; see also summary 06.
