# 166 — Angelic Hierarchical Planning: Optimal and Online Algorithms

- **Citation:** B. Marthi, S. Russell, J. Wolfe (2008), ICAPS; technical report UCB/EECS-2008-150.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www2.eecs.berkeley.edu/Pubs/TechRpts/2008/EECS-2008-150.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `166 Angelic Hierarchical Planning Optimal and Online Algorithms.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 51; it bears on N8, N13, Q7), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Extends 165 to costs: every abstract action has a lower and an upper bound on the cost of reaching each state.
- Gives a hierarchical A* that refines the most promising abstract plan and is optimal, and a real-time version that acts under a time limit and improves with repetition.

## 1. Similarity

- Search "in depth and downward" under a deadline (N8).

## 2. Difference

- No chance.

## 3. What it can add

- The single-queue search over partly refined plans proposed in the answer to Q7.
