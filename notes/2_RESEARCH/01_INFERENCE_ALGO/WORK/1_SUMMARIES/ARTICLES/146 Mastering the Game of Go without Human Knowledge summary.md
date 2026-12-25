# 146 — Mastering the Game of Go without Human Knowledge

- **Citation:** D. Silver et al. (2017), Nature 550, 354–359.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 41; it bears on N2, N8), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- A tree search is guided by a network that gives a prior over moves and a value for the position. The network is then trained to predict the search's choice of move and the game's result.
- Repeating this from random play reaches play above the earlier versions that learned from human games.

## 1. Similarity

- A fast habit and a slow planner that improve each other.

## 2. Difference

- A game with known rules and no chance.

## 3. What it can add

- The loop behind T3 4.2: store what the planner chose, and the habit becomes a cache of planning.
