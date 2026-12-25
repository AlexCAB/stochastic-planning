# 139 — Labeled RTDP: Improving the Convergence of Real-Time Dynamic Programming

- **Citation:** B. Bonet, H. Geffner (2003), ICAPS.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 38; it bears on Q7, Q14), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Adds a labelling procedure to real-time dynamic programming: a state is marked solved when its value and the values of all states reachable from it under the greedy policy have converged.
- Trials stop at solved states, which gives a stopping rule and faster convergence.

## 1. Similarity

- The convergence test of N13 step 4.

## 2. Difference

- As 138.

## 3. What it can add

- A precise meaning for "the root values converged", and a way not to recompute parts of the planning graph that are finished.
