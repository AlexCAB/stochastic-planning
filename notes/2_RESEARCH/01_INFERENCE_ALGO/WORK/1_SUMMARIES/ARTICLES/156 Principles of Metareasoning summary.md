# 156 — Principles of Metareasoning

- **Citation:** S. Russell, E. Wefald (1991), Artificial Intelligence 49, 361–395.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 45; it bears on N8, Q8), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Treats computations as actions. A computation is worth doing if the expected improvement in the eventual decision exceeds the cost of the time it takes.
- Derives practical rules for search: expand the node whose result is most likely to change the current best move, and stop when no expansion is worth its cost.

## 1. Similarity

- Planning limited by the time to the next event.

## 2. Difference

- The estimates of a computation's value are themselves approximate.

## 3. What it can add

- The third use of value of information in the answer to Q8, and a stopping rule for the planner.
