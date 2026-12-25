# 152 — Probabilistic Planning via Determinization in Hindsight

- **Citation:** S. Yoon, A. Fern, R. Givan, S. Kambhampati (2008), AAAI.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 42; it bears on N5, Q7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Applies hindsight optimisation to probabilistic planning problems: sample the outcomes of all chance events, solve each resulting deterministic problem with a fast planner, average.
- Performs well on many benchmark problems and fails on those in which the agent must act before the uncertainty is resolved.

## 1. Similarity

- As 151.

## 2. Difference

- As 151.

## 3. What it can add

- A description of the failure case: problems like the junction worlds of the T2 analysis, where the decision has to be made before looking.
