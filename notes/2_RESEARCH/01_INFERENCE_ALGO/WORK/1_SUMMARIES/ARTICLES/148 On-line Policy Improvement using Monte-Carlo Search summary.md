# 148 — On-line Policy Improvement using Monte-Carlo Search

- **Citation:** G. Tesauro, G. Galperin (1996), NeurIPS 9.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 41; it bears on N2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- At each decision, evaluates every candidate action by many simulated games in which a given base policy plays to the end, and takes the action with the best average.
- The result is clearly better than the base policy at a cost of much computation.

## 1. Similarity

- "This action now, then as before": reading R3 of the T2 analysis used on purpose.

## 2. Difference

- Needs a simulator and a base policy.

## 3. What it can add

- Shows what the habit is worth as a continuation: one step of improvement, guaranteed not to be worse than the habit when estimates are accurate.
