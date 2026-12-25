# 153 — Prioritized Sweeping: Reinforcement Learning with Less Data and Less Time

- **Citation:** A. Moore, C. Atkeson (1993), Machine Learning 13, 103–130.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1007/BF00993104.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `153 Prioritized Sweeping Reinforcement Learning with Less Data and Less Time.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 43; it bears on Q14, N10), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Keeps a model learned from experience and a priority queue of states. When the value of a state changes, its predecessors enter the queue with a priority equal to the size of the expected change.
- Between real steps, as many updates as time allows are taken from the top of the queue.

## 1. Similarity

- Stored values on the map and limited time per tick.

## 2. Difference

- State observed.

## 3. What it can add

- The update scheme for Q14 and for a new goal: work backward from where something changed, largest change first, and stop when changes are small.
