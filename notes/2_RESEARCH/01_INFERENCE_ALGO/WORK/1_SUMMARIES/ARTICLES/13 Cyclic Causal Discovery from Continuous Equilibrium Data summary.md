# 13 — Cyclic Causal Discovery from Continuous Equilibrium Data

- **Citation:** J. M. Mooij, T. Heskes (2013), UAI-13.
- **Full text:** `ARTICLES/13 Cyclic Causal Discovery from Continuous Equilibrium Data.pdf`
- **What I read:** abstract, introduction, discussion; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium (mostly as a source of a real cyclic benchmark)

## What the article does

- Learns cyclic causal models from a mix of observational and interventional data assumed to be at equilibrium.
- Handles continuous data without assuming linearity, approximating the non-linear mechanisms by coupled local linearizations, one per experimental condition.
- Proposes modelling interventions that change the activity of a compound instead of its abundance, which the standard do-operator does not capture.
- Applied to the Sachs et al. flow-cytometry signalling data: finds evidence for feedback loops and describes the data more accurately than acyclic alternatives at comparable model complexity.
- Observes that in the cyclic case the structure may be identifiable while the parameters are not.
- Criticizes earlier analyses of the same data for working with data discretized into three levels.

## 1. Similarity

- Explicit aim of capturing feedback loops that a Bayesian network analysis missed.
- Learned from data; cycles treated as a property of the real system.

## 2. Difference

- Continuous, non-linear, causal, equilibrium-based, and dependent on interventional data. The manuscript is discrete, non-causal and observational.
- Model comparison is done by score at matched complexity. The manuscript has no score and no notion of model complexity.
- Real biological data versus synthetic toy examples.

## 3. What it can add to the manuscript

- **A real dataset with known cycles.** The Sachs data is the standard example where acyclic models are known to miss feedback. A discretized version is directly usable by PRN and would give the first evidence that PRN finds cycles that matter.
- **Complexity-aware comparison.** Adopt the practice of comparing models at comparable complexity. For PRN the natural measure is the number of stored outcomes; reporting it next to the number of BN/MN parameters would make §4 a fair comparison instead of only a consistency check.
- **Equilibrium reading of cycles.** Offers one concrete meaning for a cyclic relation in data without time stamps.
- **Caveat on discretization.** The article's criticism of discretizing continuous data applies to PRN, which is discrete only. Worth acknowledging in the limitations.
