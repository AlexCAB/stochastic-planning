# 178 — Hierarchical Solution of Markov Decision Processes using Macro-actions

- **Citation:** M. Hauskrecht, N. Meuleau, L. Kaelbling, T. Dean, C. Boutilier (1998), UAI.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 58; it bears on N5, N10), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Divides the state space into regions. A macro-action is a policy for one region that ends at its border. The abstract problem has the border states as its only states and the macro-actions as its actions.
- The abstract problem is much smaller, and the macro-actions can be reused when the goal changes.

## 1. Similarity

- Abstract nodes as places where concrete sequences begin and end.

## 2. Difference

- Regions are given; state observed.

## 3. What it can add

- Supports the T3 proposal for goals (4.10): macro-step models do not depend on the goal, so a new goal needs new values only on the small abstract level.
