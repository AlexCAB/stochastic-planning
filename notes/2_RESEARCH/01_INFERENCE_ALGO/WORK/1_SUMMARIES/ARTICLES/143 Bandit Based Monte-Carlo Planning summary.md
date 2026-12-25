# 143 — Bandit Based Monte-Carlo Planning

- **Citation:** L. Kocsis, C. Szepesvári (2006), ECML.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://ggp.stanford.edu/readings/uct.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `143 Bandit Based Monte-Carlo Planning.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 39; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- In a search tree built by simulation, chooses the action at each node by its average result plus a bonus that shrinks with the number of times it was tried.
- The value at the root converges to the optimum, and the search can be stopped at any time.

## 1. Similarity

- Counts per (node, action) and an optimism bonus (T1-8.7).

## 2. Difference

- Needs a simulator.

## 3. What it can add

- Where to spend planning time: on actions that look good or were tried little.
