# 133 — Representing and Solving Decision Problems with Limited Information

- **Citation:** S. Lauritzen, D. Nilsson (2001), Management Science 47(9), 1235–1251.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.stats.ox.ac.uk/~steffen/papers/limids.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `133 Representing and Solving Decision Problems with Limited Information.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 34; it bears on N4, Q8, Q6), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines limited memory influence diagrams (LIMIDs): influence diagrams without the assumption that every decision remembers all earlier observations and decisions.
- Solves them by "single policy updating": improve one decision rule at a time by local message passing in a junction tree. The result is a local optimum, and it is the global optimum for a class called soluble.

## 1. Similarity

- A decision made from a shortened context.

## 2. Difference

- The structure is given and small.

## 3. What it can add

- The formal model for acting on a truncated context (Q6), with an algorithm and a condition under which nothing is lost.
