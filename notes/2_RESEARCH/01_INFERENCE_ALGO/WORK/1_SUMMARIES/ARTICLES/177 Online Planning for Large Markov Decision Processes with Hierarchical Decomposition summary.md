# 177 — Online Planning for Large Markov Decision Processes with Hierarchical Decomposition

- **Citation:** A. Bai, F. Wu, X. Chen (2015), ACM Transactions on Intelligent Systems and Technology 6(4), article 45.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 57; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Plans online at each step by searching the MAXQ hierarchy (162) from the current state. The completion value of a subtask, which would need a full recursive search, is approximated by sampling likely end states of the subtask.
- Tested on Taxi and in a robot soccer team.

## 1. Similarity

- A deadline per step and a hierarchy.

## 2. Difference

- Hierarchy by hand; state observed.

## 3. What it can add

- A way to make N13 fit into a tick: approximate where an abstract step will end, do not search it.
