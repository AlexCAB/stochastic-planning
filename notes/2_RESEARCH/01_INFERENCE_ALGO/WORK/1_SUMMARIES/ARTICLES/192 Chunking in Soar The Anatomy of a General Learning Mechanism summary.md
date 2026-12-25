# 192 — Chunking in Soar: The Anatomy of a General Learning Mechanism

- **Citation:** J. Laird, P. Rosenbloom, A. Newell (1986), Machine Learning 1, 11–46.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 65; it bears on Q9, N2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- When the Soar architecture cannot proceed, it sets up a subgoal and searches. When the subgoal is solved, a new rule (chunk) is stored that maps the relevant parts of the situation directly to the result.
- One mechanism accounts for practice effects and for transfer between tasks.

## 1. Similarity

- Planning results kept for reuse.

## 2. Difference

- Rules and symbols, no probabilities.

## 3. What it can add

- The idea behind "the habit as a cache of planning" (T3 4.2) and behind stored macro-step models: what was computed once is stored at the abstract node.
