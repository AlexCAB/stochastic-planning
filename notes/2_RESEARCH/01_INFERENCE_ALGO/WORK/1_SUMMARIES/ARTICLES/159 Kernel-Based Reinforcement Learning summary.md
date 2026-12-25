# 159 — Kernel-Based Reinforcement Learning

- **Citation:** D. Ormoneit, Ś. Sen (2002), Machine Learning 49, 161–178.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1017928328829.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `159 Kernel-Based Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 46; it bears on N9, N11, Q10), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Estimates the value function from a fixed set of stored transitions. The value at any state is a weighted average over stored transitions that started near it; the weights come from a kernel.
- The resulting approximate Bellman equation has a unique solution, found by iteration, and it converges to the true value function as the number of samples grows.

## 1. Similarity

- A sample store as the knowledge base and a Bellman backup on top of it.

## 2. Difference

- Continuous states with a distance; no hidden state.

## 3. What it can add

- The sound form of "partial inclusion": a partly matching sample gets a smaller weight in the average. Its reward is not changed.
