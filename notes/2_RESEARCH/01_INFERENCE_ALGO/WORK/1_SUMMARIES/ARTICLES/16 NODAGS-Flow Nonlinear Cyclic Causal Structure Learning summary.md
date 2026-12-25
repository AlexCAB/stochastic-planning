# 16 — NODAGS-Flow: Nonlinear Cyclic Causal Structure Learning

- **Citation:** M. G. Sethuraman, R. Lopez, R. Mohan, F. Fekri, T. Biancalani, J.-C. Hütter (2023), arXiv:2301.01849
- **Full text:** `ARTICLES/16 NODAGS-Flow Nonlinear Cyclic Causal Structure Learning.pdf`
- **What I read:** abstract, introduction, discussion; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium (useful mainly for the continuous-variable future work)

## What the article does

- Learns non-linear cyclic causal graphical models from interventional data.
- Defines an explicit probabilistic model for the cyclic system and fits it by direct likelihood maximization, using contractive residual normalizing flows so that the map from noise to observations is invertible and its likelihood is computable.
- Needs no acyclicity constraint, so it avoids the constrained optimization of NOTEARS-style methods.
- On synthetic data it matches the linear state of the art (LLC, summary 12) on linear problems and beats it on non-linear ones; on Perturb-CITE-seq gene-expression data it predicts held-out interventions better.

## 1. Similarity

- Both drop the acyclicity assumption and argue that feedback is common in real systems.
- Both stress having a clear underlying probabilistic model, which the article notes several cyclic methods lack.

## 2. Difference

- Continuous variables, neural parametrization, gradient-based fitting versus discrete outcomes and counting.
- Requires interventional data.
- Evaluated by held-out likelihood and prediction of unseen interventions. The manuscript has no predictive evaluation.
- Edges are causal mechanisms; no relation types.

## 3. What it can add to the manuscript

- **Continuous variables.** The Future-work section proposes replacing the edges between values with "a continuous bijective function". A contractive residual flow is exactly a learnable bijection with a tractable Jacobian, and this paper shows how to use one in a cyclic graph. It is the most direct technical pointer for that item.
- **Likelihood-based evaluation.** A PRN defines P(ω) for every outcome, so held-out log-likelihood is immediately computable. Reporting it against BN and MN baselines would be a real test, unlike re-deriving the same numbers from the same tables.
- **Predicting unseen cases.** The article's main metric is prediction under conditions absent from training. PRN assigns probability zero to any unseen outcome, which this style of evaluation would expose, motivating smoothing or a parametric form.
- **Dataset.** Perturbation screens are large, public and cyclic by nature; a discretized subset could serve as a PRN benchmark.
