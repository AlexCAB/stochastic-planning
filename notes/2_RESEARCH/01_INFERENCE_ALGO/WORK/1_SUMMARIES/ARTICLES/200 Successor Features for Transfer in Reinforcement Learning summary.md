# 200 — Successor Features for Transfer in Reinforcement Learning

- **Citation:** A. Barreto, W. Dabney, R. Munos, J. Hunt, T. Schaul, H. van Hasselt, D. Silver (2017), NeurIPS.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1606.05312>. The script `ARTICLES/download_T3_articles.ps1` saves it as `200 Successor Features for Transfer in Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 70; it bears on N10), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Generalises 199 from states to features, so that it works with function approximation.
- Adds generalised policy improvement: given the successor features of several earlier policies, act in each state by the one that is best for the new reward. The result is at least as good as each of them.

## 1. Similarity

- Reuse of what was learned for earlier goals.

## 2. Difference

- Rewards must be linear in the features.

## 3. What it can add

- A rule for combining experience gathered under different goals when a new goal arrives.
