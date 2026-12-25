# 25 — MissNODAG: Differentiable Cyclic Causal Graph Learning from Incomplete Data

- **Citation:** M. G. Sethuraman, R. Nabi, F. Fekri (2024), arXiv:2410.18918
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Link: <https://arxiv.org/abs/2410.18918>
- **What I used:** the arXiv abstract page only. I have no reliable memory of the paper's internals, so this summary is limited to what the abstract states.
- **Relevance to manuscript:** Medium (because of the missing-data angle)

## What the article does (per the abstract)

- Addresses causal discovery when the system has feedback loops and the data is incomplete, two conditions standard algorithms do not handle together.
- Proposes a differentiable framework that learns both the cyclic causal graph and the missingness mechanism from partially observed data, including data missing not at random.
- Uses an additive noise model and an expectation-maximization procedure that alternates between imputing missing values and optimizing the observed-data likelihood.
- Evaluated on synthetic data and real gene-perturbation data.
- Follows the same group's NODAGS-Flow (summary 16).

## 1. Similarity

- Cyclic directed model learned from data in which some variables are unobserved in some samples.
- **Partial observation is central.** The manuscript's outcomes need not include every variable, and each variable has an unobserved value u for that case.

## 2. Difference

- **Treatment of missingness.** The article models why data is missing and imputes it by EM. The manuscript records non-observation as P(u) and then normalizes it away (Formula 10), which implicitly treats missingness as unrelated to the missing value.
- Continuous, gradient-based, causal versus discrete counting.
- The article completes partial samples statistically. The manuscript's factor product joins partial outcomes by assumption and calls the result a guess.

## 3. What it can add to the manuscript

- **State the missingness assumption.** Dropping u and renormalizing is valid only if non-observation is independent of the value that would have been observed. The manuscript should say this. The coin example makes the issue visible: 25¢ is observed in 8 of 10 tosses and 50¢ in 6.
- **EM for partial outcomes.** Treat missing variables in an outcome as latent and use EM to estimate the distribution over full outcomes. This is a principled replacement for the heuristic join in §3.3 and directly addresses the admitted weakness that the constructed joint "is not the true one".
- **Informative missingness.** Where the fact of not observing a variable carries information, P(u) should be kept and modelled, not discarded. PRN is unusually well placed for this because u is already a first-class value.
- **Evaluation idea.** Delete entries from complete data, build a PRN from the incomplete outcomes, and measure recovery of the true joint.
