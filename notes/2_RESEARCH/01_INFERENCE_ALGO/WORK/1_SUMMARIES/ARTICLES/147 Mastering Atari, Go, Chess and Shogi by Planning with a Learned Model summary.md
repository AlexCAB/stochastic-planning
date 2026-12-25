# 147 — Mastering Atari, Go, Chess and Shogi by Planning with a Learned Model

- **Citation:** J. Schrittwieser et al. (2020), Nature 588, 604–609; arXiv:1911.08265.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1911.08265>. The script `ARTICLES/download_T3_articles.ps1` saves it as `147 Mastering Atari, Go, Chess and Shogi by Planning with a Learned Model.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 41; it bears on N1, N8), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Learns a model whose hidden state has no obligation to reproduce observations. It is trained only to predict the reward, the value and the search policy several steps ahead.
- Tree search on this model matches the same search on the true rules in board games and performs strongly on Atari.

## 1. Similarity

- A model built from experience and used for planning.

## 2. Difference

- Neural networks and very large amounts of experience.

## 3. What it can add

- The principle that a model for planning need only preserve what the decision depends on (compare summary 77).
