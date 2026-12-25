# 184 — A Path Towards Autonomous Machine Intelligence

- **Citation:** Y. LeCun (2022), position paper, version 0.9.2, OpenReview.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://openreview.net/pdf?id=BZ5a1r-kVsf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `184 A Path Towards Autonomous Machine Intelligence.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 61; it bears on N1, N8), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Proposes an architecture with a perception module, a world model that predicts in an abstract representation, a cost module, an actor that plans by minimising predicted cost, and short-term memory.
- The world model is hierarchical, so that planning can take place at several levels of abstraction and time scale.

## 1. Similarity

- The same overall aim as N1 and N8.

## 2. Difference

- A proposal without an implementation; continuous representations learned by gradient descent.

## 3. What it can add

- A comparison point for the architecture. It contains no algorithm that could be reused with counts.
