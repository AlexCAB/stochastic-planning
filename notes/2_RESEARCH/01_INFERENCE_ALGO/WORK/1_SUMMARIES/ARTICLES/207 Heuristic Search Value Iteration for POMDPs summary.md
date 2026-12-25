# 207 — Heuristic Search Value Iteration for POMDPs

- **Citation:** T. Smith, R. Simmons (2004), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1207.4166> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `207 Heuristic Search Value Iteration for POMDPs.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 74; it bears on N1, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Keeps an upper and a lower bound on the value function over beliefs and runs trials from the initial belief toward the beliefs where the gap between the bounds is largest.
- Stops when the gap at the initial belief is below a tolerance. Introduces the RockSample problem, in which the agent decides when checking a rock with a noisy sensor is worth the time.

## 1. Similarity

- Bounds that order and close a search (T3 4.13).

## 2. Difference

- Needs the model.

## 3. What it can add

- A test problem for the value of looking, and the pattern "two bounds, search where they disagree" under hidden state.
