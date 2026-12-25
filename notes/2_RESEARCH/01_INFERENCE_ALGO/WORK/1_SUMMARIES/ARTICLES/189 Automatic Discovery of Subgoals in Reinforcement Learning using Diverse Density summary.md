# 189 — Automatic Discovery of Subgoals in Reinforcement Learning using Diverse Density

- **Citation:** A. McGovern, A. Barto (2001), ICML.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 65; it bears on Q9, N10), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Looks for states that occur in many successful trajectories and in few unsuccessful ones, such as doorways, and creates an option that leads to each.

## 1. Similarity

- Subgoals found in stored samples that end with different rewards.

## 2. Difference

- Needs a notion of success.

## 3. What it can add

- A criterion for where a chunk should end: at a situation that successful samples pass through.
