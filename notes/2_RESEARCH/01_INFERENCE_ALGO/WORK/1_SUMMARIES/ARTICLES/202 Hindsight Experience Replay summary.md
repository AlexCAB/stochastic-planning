# 202 — Hindsight Experience Replay

- **Citation:** M. Andrychowicz et al. (2017), NeurIPS.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1707.01495>. The script `ARTICLES/download_T3_articles.ps1` saves it as `202 Hindsight Experience Replay.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 71; it bears on N10, N9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- With sparse rewards most episodes fail and teach nothing. The method replays each stored episode with the goal replaced by a state that the episode did reach, for which it is a success.
- This makes learning possible in tasks where the reward is only "goal reached or not".

## 1. Similarity

- A store of samples and goals as nodes.

## 2. Difference

- Needs goal-conditioned values (201).

## 3. What it can add

- Every stored sample tells how to reach its own end node. The knowledge base can answer "how do I get to node X" from samples that were collected for other purposes.
