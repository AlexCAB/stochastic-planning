# 190 — Discovering Hierarchy in Reinforcement Learning with HEXQ

- **Citation:** B. Hengst (2002), ICML.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 65; it bears on Q9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Orders the state variables by their frequency of change. The fastest variable defines the lowest level; regions in which it changes without affecting the others become abstract states, and the exits from these regions become abstract actions of the next level.

## 1. Similarity

- Abstract nodes that stay current while lower nodes change (N7, rule b).

## 2. Difference

- Needs a state made of separate variables.

## 3. What it can add

- A simple signal for the hierarchy: things that change slowly belong to higher levels.
