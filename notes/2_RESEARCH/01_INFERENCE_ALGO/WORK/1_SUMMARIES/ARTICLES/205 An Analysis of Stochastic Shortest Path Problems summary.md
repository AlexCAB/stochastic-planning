# 205 — An Analysis of Stochastic Shortest Path Problems

- **Citation:** D. Bertsekas, J. Tsitsiklis (1991), Mathematics of Operations Research 16, 580–595.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 73; it bears on N10, N12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Studies problems with a goal state that ends the process, costs per step and no discount.
- Value iteration and policy iteration converge if at least one policy reaches the goal with certainty and every policy that does not has infinite cost.

## 1. Similarity

- A goal node with costs on the way.

## 2. Difference

- State observed.

## 3. What it can add

- The conditions under which N12 can be used with `γ = 1` for a goal task, and what goes wrong otherwise (loops without cost).
