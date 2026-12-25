# 140 — Real-Time Heuristic Search

- **Citation:** R. Korf (1990), Artificial Intelligence 42, 189–211.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 38; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Studies search when the agent must commit to a move within a time limit. Looks ahead to a fixed depth, moves to the best neighbour, and (in LRTA*) stores the backed-up value of the state it leaves.
- With repeated trials the stored values converge to the true distances.

## 1. Similarity

- A time limit until the next event, and a good-enough action.

## 2. Difference

- No chance.

## 3. What it can add

- The basic pattern for N8: bounded lookahead, act, keep the result on the map.
