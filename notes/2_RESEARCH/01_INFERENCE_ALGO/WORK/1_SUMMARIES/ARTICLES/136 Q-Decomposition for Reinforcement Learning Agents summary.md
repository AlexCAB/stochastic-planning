# 136 — Q-Decomposition for Reinforcement Learning Agents

- **Citation:** S. Russell, A. Zimdars (2003), ICML, 656–663.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://aima.eecs.berkeley.edu/~russell/papers/ml03-qdecomp.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `136 Q-Decomposition for Reinforcement Learning Agents.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 36; it bears on N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- An agent's reward is a sum of components, each handled by a subagent. Every subagent reports its action values for the current state to an arbitrator, which takes the action with the highest sum.
- The subagents must learn the value of the arbitrator's behaviour, not of their own preferred behaviour; otherwise their values are too optimistic.

## 1. Similarity

- Several active trees that hold at the same time, each with its own values.

## 2. Difference

- Components are given by the reward function.

## 3. What it can add

- The rule for active nodes that are simultaneous and not alternatives: add their values per action. And the condition that makes the sum correct.
