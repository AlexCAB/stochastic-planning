# 206 — Reinforcement Learning with Long Short-Term Memory

- **Citation:** B. Bakker (2002), NeurIPS 14.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 74; it bears on N1), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Uses a recurrent network with long short-term memory as the value function of an agent in tasks with hidden state.
- Introduces the T-maze: the agent sees a signal at the start of a corridor and must remember it until the junction at the end. The corridor length sets how long the memory has to last.

## 1. Similarity

- A context that must hold one old event.

## 2. Difference

- A neural method.

## 3. What it can add

- The test problem for context (T3 4.1): easy to implement, with one parameter for difficulty.
