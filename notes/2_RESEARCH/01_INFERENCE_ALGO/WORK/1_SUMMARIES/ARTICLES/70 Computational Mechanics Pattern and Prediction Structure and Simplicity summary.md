# 70 — Computational Mechanics Pattern and Prediction Structure and Simplicity

- **Citation:** C. R. Shalizi & J. P. Crutchfield (2001), Journal of Statistical Physics 104, 817–879. arXiv:cond-mat/9907176.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cond-mat/9907176>. The script `ARTICLES/download_T2_articles.ps1` saves it as `70 Computational Mechanics Pattern and Prediction Structure and Simplicity.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines causal states: two histories are equivalent when they give the same conditional distribution over all futures.
- Proves that the causal states with their transitions (the ε-machine) predict as well as the full history, are the smallest representation that does, and are unique.

## 1. Similarity

- The folding asked about in Q1: infinite histories collapse into a graph with cycles.

## 2. Difference

- Processes without inputs (no actions).
- Assumes the true distributions are known; estimation is a separate step (summary 82).

## 3. What it can add

- The criterion for when two occurrences may share a node: the same distribution of what follows.
- A guarantee that this folding loses nothing and is the smallest possible.
