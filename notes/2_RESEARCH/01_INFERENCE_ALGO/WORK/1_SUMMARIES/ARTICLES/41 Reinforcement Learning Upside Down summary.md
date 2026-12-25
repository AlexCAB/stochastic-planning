# 41 — Reinforcement Learning Upside Down

- **Citation:** J. Schmidhuber (2019), 'Reinforcement Learning Upside Down: Don't Predict Rewards – Just Map Them to Actions', arXiv:1912.02875.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1912.02875>. The script `ARTICLES/download_T2_articles.ps1` saves it as `41 Reinforcement Learning Upside Down.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Proposes to turn reinforcement learning into supervised learning: learn a map from (observation, command) to action, where a command is a desired return within a desired time.
- The training data are the agent's own past episodes, relabelled with the return they achieved.

## 1. Similarity

- Uses stored episodes with their utility as the only knowledge, and conditions on a desired result.

## 2. Difference

- No prediction of the future at all; T2 predicts futures.
- Concept paper; notes that stochastic environments need extra care.

## 3. What it can add

- A minimal form of 'do what was done when things went well'.
- The same limits as summary 39.
