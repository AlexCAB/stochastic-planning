# 199 — Improving Generalization for Temporal Difference Learning: The Successor Representation

- **Citation:** P. Dayan (1993), Neural Computation 5, 613–624.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 70; it bears on N10), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Represents a state by the expected discounted number of future visits to every other state under the current behaviour.
- The value of a state is the sum of these numbers weighted by the rewards of the states. When the reward changes, values follow at once.

## 1. Similarity

- THEN edges with counts already hold one-step successors.

## 2. Difference

- The representation depends on the behaviour.

## 3. What it can add

- A way to handle a new goal (N10) without a new backup: keep long-run successor counts per node and multiply by the new reward.
