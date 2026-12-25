# 164 — Reinforcement Learning with Hierarchies of Machines

- **Citation:** R. Parr, S. Russell (1998), NeurIPS 10.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 50; it bears on N5, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Constrains the agent's behaviour by a hierarchy of finite state machines that call each other and contain choice states. Learning takes place only at the choice states.
- The combination of machine and environment is again a decision problem, much smaller than the original.

## 1. Similarity

- Abstract plans that leave some choices open for the level below.

## 2. Difference

- The machines are written by the designer.

## 3. What it can add

- A middle form between a fixed chain (N5) and a free policy: a chunk that fixes the order and leaves marked choices.
