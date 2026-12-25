# 160 — Offline Reinforcement Learning: Tutorial, Review, and Perspectives on Open Problems

- **Citation:** S. Levine, A. Kumar, G. Tucker, J. Fu (2020), arXiv:2005.01643.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2005.01643>. The script `ARTICLES/download_T3_articles.ps1` saves it as `160 Offline Reinforcement Learning Tutorial, Review, and Perspectives on Open Problems.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 47; it bears on N2, N9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Reviews learning a policy from previously collected data without further interaction.
- The central difficulty: a learned policy chooses actions the data rarely or never contain, and their values are then extrapolated, usually too high. Remedies keep the policy near the data or make the values pessimistic where data are thin.

## 1. Similarity

- The agent between two learning steps has exactly a fixed store.

## 2. Difference

- Mostly about neural function approximation.

## 3. What it can add

- The opposite of the exploration bonus: when errors are costly, penalise small counts. The project needs to say which of the two it wants in which phase.
