# 61 — Efficient Bayes-Adaptive Reinforcement Learning using Sample-Based Search

- **Citation:** A. Guez, D. Silver & P. Dayan (2012), NeurIPS 25. arXiv:1205.3109.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1205.3109>. The script `ARTICLES/download_T2_articles.ps1` saves it as `61 Efficient Bayes-Adaptive Reinforcement Learning using Sample-Based Search.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Bayes-optimal behaviour treats the agent's uncertainty about the world as part of the state. Exact solution is intractable.
- BAMCP: Monte Carlo tree search in which each simulation first samples one complete world from the posterior and then runs in it; shown to converge to the Bayes-optimal policy.

## 1. Similarity

- Addresses T2's first restriction directly.

## 2. Difference

- Needs a posterior over worlds that can be sampled.
- Heavy computation per step.

## 3. What it can add

- A definition and a usable algorithm for 'the best with limited experience'.
- With Dirichlet counts on the folded graph, sampling a world is simple: sample each row of conditionals from its counts.
