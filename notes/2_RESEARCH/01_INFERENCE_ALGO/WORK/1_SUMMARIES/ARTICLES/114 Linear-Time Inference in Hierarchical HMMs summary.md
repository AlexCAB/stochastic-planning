# 114 — Linear-Time Inference in Hierarchical HMMs

- **Citation:** K. Murphy, M. Paskin (2001), NeurIPS 14.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 24; it bears on N7, Q6), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Rewrites the hierarchical hidden Markov model as a dynamic Bayesian network: one state variable per level and one binary variable per level that says whether that level has just finished.
- Standard filtering then runs in time linear in the length of the sequence.

## 1. Similarity

- A context made of one current item per level.

## 2. Difference

- Fixed number of levels.

## 3. What it can add

- A compact form of the context: per level, the current node and a flag "ended at this step". A level can change only when the level below has ended.
