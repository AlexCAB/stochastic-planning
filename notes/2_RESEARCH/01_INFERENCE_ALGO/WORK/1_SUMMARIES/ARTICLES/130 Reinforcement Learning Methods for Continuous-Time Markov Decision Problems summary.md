# 130 — Reinforcement Learning Methods for Continuous-Time Markov Decision Problems

- **Citation:** S. Bradtke, M. Duff (1995), NeurIPS 7.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 33; it bears on N5, N12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Extends value iteration, Q-learning and temporal-difference learning to semi-Markov decision problems, in which the time between decisions is random.
- The reward of a step is accumulated over its duration and the discount depends on that duration.

## 1. Similarity

- Abstract steps that span several concrete steps.

## 2. Difference

- Continuous time; the durations come from the world, not from a hierarchy.

## 3. What it can add

- The correct discount for a macro-step, `γ` to the power of its duration, which removes the disagreement between levels noted in T3 4.12.
