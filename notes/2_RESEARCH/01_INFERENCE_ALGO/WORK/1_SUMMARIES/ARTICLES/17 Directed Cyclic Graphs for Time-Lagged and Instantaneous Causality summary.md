# 17 — Directed Cyclic Graphs for Simultaneous Discovery of Time-Lagged and Instantaneous Causality from Longitudinal Data Using Instrumental Variables

- **Citation:** W. Jin, Y. Ni, A. B. Spence, L. H. Rubin, Y. Xu (2025), JMLR 26, pp. 1–62
- **Full text:** `ARTICLES/17 Directed Cyclic Graphs for Simultaneous Discovery of Time-Lagged and Instantaneous Causality from Longitudinal Data Using Instrumental Variables.pdf`
- **What I read:** abstract, introduction, conclusion; remaining detail from prior knowledge of this literature
- **Relevance to manuscript:** Low–Medium

## What the article does

- Causal discovery from longitudinal observational data with two kinds of edges at once: time-lagged effects, and instantaneous effects that may form directed cycles.
- Proves the model is uniquely identifiable under standard assumptions plus instrumental information that longitudinal data usually supplies. The authors present this as the first unique-identifiability result for directed graphs with general (not only disjoint) cycles, extending Lacerda et al. (summary 11).
- Fully Bayesian structure learning with spike-and-slab priors to select a sparse set of causes while adjusting for covariates.
- Simulations and an application to the Women's Interagency HIV Study.
- Limitation stated by the authors: relies on causal sufficiency.

## 1. Similarity

- Directed cyclic graph learned from observational data.
- **Typed edges with a temporal meaning.** The model separates lagged from instantaneous edges. The manuscript's running example uses temporal relation types too ("2 after 1", "1 after 2").

## 2. Difference

- Continuous structural-equation model with Bayesian inference over structure versus discrete counting.
- Time is explicit and does real work in identification. In the manuscript temporal order is just one possible relation label.
- Provides identifiability theory and posterior uncertainty; the manuscript gives a single point estimate with no uncertainty.

## 3. What it can add to the manuscript

- **Separate lagged from simultaneous relations.** Many apparent cycles disappear when relations are indexed by time and remain only among simultaneous variables. Adopting this split as two standard relation classes would tell readers which PRN cycles are true feedback and which are sequences.
- **Bayesian smoothing.** Replacing raw frequencies (Formula 57) with a Dirichlet prior over outcome probabilities gives non-zero mass to unseen outcomes and yields posterior uncertainty with very little extra machinery.
- **Sparsity priors.** Spike-and-slab selection is a principled alternative to adding every observed relation as an edge.
- **Application style.** The HIV study shows how a cyclic model is argued for on domain grounds and then checked; the manuscript needs one application of that kind.
