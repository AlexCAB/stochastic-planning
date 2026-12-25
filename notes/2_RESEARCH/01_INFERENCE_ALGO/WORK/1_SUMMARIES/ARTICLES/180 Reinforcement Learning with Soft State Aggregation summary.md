# 180 — Reinforcement Learning with Soft State Aggregation

- **Citation:** S. Singh, T. Jaakkola, M. Jordan (1995), NeurIPS 7.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 59; it bears on N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Lets every state belong to several clusters with probabilities and learns values for the clusters.
- Shows convergence, and that what is converged to depends on the distribution with which states are visited, that is on the behaviour that produced the data.

## 1. Similarity

- Values attached to abstract nodes that stand for many concrete situations.

## 2. Difference

- Clusters are given.

## 3. What it can add

- The formal reason behind T3 4.13, point 2: the value of an abstract node computed from samples carries the habit.
