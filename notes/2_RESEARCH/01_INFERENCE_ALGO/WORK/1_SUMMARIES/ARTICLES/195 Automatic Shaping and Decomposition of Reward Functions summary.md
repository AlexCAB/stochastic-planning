# 195 — Automatic Shaping and Decomposition of Reward Functions

- **Citation:** B. Marthi (2007), ICML.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 68; it bears on N8, Q11), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Given a decomposition of the state or a set of options, learns an abstract decision problem from experience, solves it, and uses its value function as the potential of a shaping reward for the original problem.
- The shaped problem is learned faster and its best behaviour is unchanged.

## 1. Similarity

- The abstract plan guiding the concrete level.

## 2. Difference

- State observed.

## 3. What it can add

- The safe form of N8's guidance, as recommended in T3 4.12: the abstract level supplies a potential.
