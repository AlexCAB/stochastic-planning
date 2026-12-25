# 176 — Hierarchical Monte-Carlo Planning

- **Citation:** N. A. Vien, M. Toussaint (2015), AAAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://ojs.aaai.org/index.php/AAAI/article/download/9687/9546> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `176 Hierarchical Monte-Carlo Planning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 57; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Extends UCT and POMCP to a given hierarchy of subtasks with macro actions, so that the search tree branches over subtasks at the upper levels and over primitive actions at the bottom.
- The hierarchy shortens the effective depth of the search; the method also works in a Bayesian reinforcement learning setting.

## 1. Similarity

- Search over futures in depth and across levels.

## 2. Difference

- The hierarchy is given; needs a simulator.

## 3. What it can add

- A sampling counterpart of 166 that copes with hidden state: hierarchy plus hypotheses in one search.
