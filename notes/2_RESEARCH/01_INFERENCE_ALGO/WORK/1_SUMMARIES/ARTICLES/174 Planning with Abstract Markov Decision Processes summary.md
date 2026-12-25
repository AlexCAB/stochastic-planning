# 174 — Planning with Abstract Markov Decision Processes

- **Citation:** N. Gopalan, M. desJardins, M. Littman, J. MacGlashan, S. Squire, S. Tellex, J. Winder, L. Wong (2017), ICAPS (author list from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://ojs.aaai.org/index.php/ICAPS/article/download/13867/13716> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `174 Planning with Abstract Markov Decision Processes.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 55; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Every node of the hierarchy is a decision problem with its own abstract states, actions, transition model and reward. Its actions are the problems of the level below.
- Planning is top-down and only the branch in use is solved. It is much faster than planning bottom-up and can be suboptimal when the abstract models are inexact.

## 1. Similarity

- Almost exactly N13: plan at the top, refine the chosen step.

## 2. Difference

- The abstract models are given, not derived from samples.

## 3. What it can add

- A working system with the structure of N13, which states the price: the abstract models must be right.
