# 138 — Learning to Act Using Real-Time Dynamic Programming

- **Citation:** A. Barto, S. Bradtke, S. Singh (1995), Artificial Intelligence 72, 81–138.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 38; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Unifies heuristic search and dynamic programming. Real-time dynamic programming repeats trials from the start state, acting greedily on current values and backing up the value of each state it visits.
- With optimistic initial values it converges to the optimal policy on the states that matter without visiting the others. A version learns the model while acting.

## 1. Similarity

- Forward step, backward step, repeat until time is out (N13).

## 2. Difference

- State observed.

## 3. What it can add

- The algorithm for N13 steps 2 to 4 with stored values, including the proof of what it converges to.
