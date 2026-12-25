# 06 — Markov Properties for Graphical Models with Cycles and Latent Variables

- **Citation:** P. Forré, J. M. Mooij (2017), arXiv:1710.08775 (131 pages)
- **Full text:** `ARTICLES/06 Markov Properties for Graphical.pdf`
- **What I read:** abstract, table of contents, discussion; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium (theory reference; no algorithms)

## What the article does

- Introduces directed graphs with hyperedges (HEDGes), which combine marginalized DAGs (latent variables) and directed mixed graphs (cycles).
- Defines and compares many Markov properties for such graphs: factorization properties, structural-equation properties, ordered/local/global directed Markov properties, undirected ones via moralization, and marginal versions.
- Shows these are in general not equivalent when cycles or hyperedges are present, and maps the implications between them, e.g. ancestral factorization ⟹ directed global Markov ⟹ general directed global Markov ⟸ a structural-equation property.
- Introduces σ-separation (via acyclification) as the separation notion that remains valid for general non-linear cyclic models.

## 1. Similarity

- Probabilistic graphical models on directed graphs with cycles.
- Hyperedges summarize dependence among several nodes at once, loosely as a PRN outcome or factor spans several variables.
- Both relate a factorization of the distribution to a separation statement on the graph.

## 2. Difference

- Measure-theoretic and fully general (arbitrary variable types, latent variables) versus finite and combinatorial.
- Entirely about which independencies a graph implies. No learning from data, no inference, no implementation.
- Direction carries structural-equation meaning; in the manuscript it is a label.

## 3. What it can add to the manuscript

- **Name the property.** The paper provides a vocabulary. The manuscript should identify Theorem B as one specific property (a factorization property implying an undirected global Markov property on the moral/factor graph) and stop short of claiming a general characterization.
- **σ-separation.** If PRN is to carry directed semantics in cycles, σ-separation is the criterion to adopt or compare against; plain d-separation is known to fail in the general cyclic case.
- **Marginalization.** The paper treats stability under marginalization as a central requirement. PRN's unobserved value u and partial outcomes are a marginalization device; the manuscript should state whether marginalizing a PRN gives a PRN and whether Theorem B survives it.
- **Proof standard.** The definition–lemma–theorem structure is a model for tightening Appendices A and B.
