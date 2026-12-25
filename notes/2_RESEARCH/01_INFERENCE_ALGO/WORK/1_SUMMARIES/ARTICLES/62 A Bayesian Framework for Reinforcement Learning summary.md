# 62 — A Bayesian Framework for Reinforcement Learning

- **Citation:** M. Strens (2000), ICML 17, 943–950.
- **Full text:** not in `ARTICLES`. No link found.
- **What I used:** From memory. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Keeps a posterior over world models (Dirichlet counts for transitions). Periodically samples one model from the posterior, computes the best policy for it, and follows that policy until the next sample.

## 1. Similarity

- Count-based knowledge of transitions.

## 2. Difference

- Acts on one sampled world at a time.

## 3. What it can add

- The cheapest sound exploration method for a count-based base: no bonus terms to tune.
- Fits values stored on nodes: recompute them for the sampled world.
