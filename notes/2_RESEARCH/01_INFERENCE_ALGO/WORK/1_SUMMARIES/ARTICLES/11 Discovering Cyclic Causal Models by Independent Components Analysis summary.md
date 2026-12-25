# 11 — Discovering Cyclic Causal Models by Independent Components Analysis

- **Citation:** G. Lacerda, P. Spirtes, J. Ramsey, P. O. Hoyer (2008), UAI-08.
- **Full text:** `ARTICLES/11 Discovering Cyclic Causal Models by Independent Components Analysis.pdf`
- **What I read:** abstract, §1, discussion; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium

## What the article does

- Generalizes LiNGAM (linear, non-Gaussian, acyclic) to graphs with cycles: linear structural equations x = Bx + e with independent non-Gaussian errors.
- Uses independent component analysis to estimate the mixing matrix and then enumerates admissible row permutations; each gives a candidate model. The output is the distribution-equivalence class of models.
- Improves on earlier cyclic discovery by returning this smaller class instead of the whole d-separation equivalence class, and without assuming faithfulness.
- Shows that requiring stability (the feedback system converges) can narrow the class, sometimes to a single model.

## 1. Similarity

- Learns a directed, possibly cyclic structure from observational data.
- Rejects acyclicity as a modelling assumption for the same reason the manuscript does.

## 2. Difference

- **Where direction comes from.** This is the main contrast. Here directions are inferred from flat numeric data through a statistical property (non-Gaussianity). In the manuscript every sample already arrives as a graph with typed relations; nothing is inferred.
- Continuous linear model versus discrete outcome counts.
- Causal semantics with an equilibrium interpretation versus none.
- Output is an equivalence class of models versus a single network.

## 3. What it can add to the manuscript

- **The provenance question.** The manuscript's `outcome(t)` function is assumed. A paragraph on how relations would be obtained when data is a flat table, citing this line of work, would address an obvious reader question.
- **Equivalence classes.** The idea that data determines a set of models, not one, is a useful framing for the manuscript's own remark that observing a∩b and b∩c does not determine a∩b∩c.
- **Stability.** If PRN cycles are ever given a dynamic interpretation, stability is the natural admissibility condition.
- **Continuous variables.** A pointer for the Future-work item on continuous variables: the linear SEM is the simplest functional form linking continuous variables in a cycle.
