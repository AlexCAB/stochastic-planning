# 201 — Universal Value Function Approximators

- **Citation:** T. Schaul, D. Horgan, K. Gregor, D. Silver (2015), ICML, PMLR 37.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://proceedings.mlr.press/v37/schaul15.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `201 Universal Value Function Approximators.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 71; it bears on N10), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Learns `V(s, g)`: the value of state `s` when the goal is `g`, with a function approximator that generalises over both, including to goals never trained on.

## 1. Similarity

- A goal given from outside (N10).

## 2. Difference

- Neural approximation.

## 3. What it can add

- The data structure a goal-driven agent needs: values indexed by (situation, goal).
