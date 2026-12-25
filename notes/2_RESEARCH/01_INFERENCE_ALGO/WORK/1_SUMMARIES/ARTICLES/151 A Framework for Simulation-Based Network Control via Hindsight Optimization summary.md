# 151 — A Framework for Simulation-Based Network Control via Hindsight Optimization

- **Citation:** E. Chong, R. Givan, H. Chang (2000), IEEE Conference on Decision and Control.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 42; it bears on N5), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- For each action, samples several complete futures, finds the best plan for each future as if it were known, and averages the results.
- The estimate is optimistic, but cheap, and the actions it ranks first are often good.

## 1. Similarity

- The procedure the note under T1-3.1 calls worth trying.

## 2. Difference

- Requires sampling futures independently of the agent's actions.

## 3. What it can add

- A cheap optimistic value per action. Use it as a bound or as a tie-break, not as the value.
