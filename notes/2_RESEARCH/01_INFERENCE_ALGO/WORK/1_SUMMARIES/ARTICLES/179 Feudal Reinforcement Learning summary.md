# 179 — Feudal Reinforcement Learning

- **Citation:** P. Dayan, G. Hinton (1993), NeurIPS 5.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.cs.toronto.edu/~fritz/absps/dh93.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `179 Feudal Reinforcement Learning.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 58; it bears on N8, N10), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- A hierarchy of managers, each seeing the world at its own resolution. A manager gives its sub-managers a goal and rewards them for achieving it, whether or not that serves the manager's own goal.
- Lower levels learn to reach goals; upper levels learn which goals to set.

## 1. Similarity

- A goal at one level becomes the reward of the level below.

## 2. Difference

- Levels are tied to spatial resolution in the example.

## 3. What it can add

- The mechanism by which an abstract plan "guides" the concrete level: it supplies the reward for the level below.
