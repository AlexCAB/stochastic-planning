# 123 — Reinforcement Learning with Selective Perception and Hidden State

- **Citation:** A. McCallum (1996), PhD thesis, University of Rochester.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 29; it bears on N7, Q6), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Develops learners for tasks in which the present observation does not determine the state. The final one, U-Tree, stores raw experience and builds a tree whose branches test features of recent observations and actions.
- A leaf is a state. A leaf is split on a further test only if a statistical test shows that the split separates experiences with different future reward.

## 1. Similarity

- Raw experience store plus an index built over it.

## 2. Difference

- The tests are on a fixed window of recent steps.

## 3. What it can add

- The "utile distinction" criterion for Q6: keep a past event in the context only if it changes a value.
