# 96 — Loopy Belief Propagation for Approximate Inference: An Empirical Study

- **Citation:** K. Murphy, Y. Weiss, M. Jordan (1999), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1301.6725>. The script `ARTICLES/download_T3_articles.ps1` saves it as `96 Loopy Belief Propagation for Approximate Inference An Empirical Study.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 13; it bears on N6, Q4), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Runs Pearl's algorithm on networks with loops and compares the result with exact answers.
- On several networks it converges to good approximations. On a diagnosis network of the QMR type it oscillates, and the oscillation is linked to small priors and small weights.

## 1. Similarity

- The LINK graph with shared children has loops.

## 2. Difference

- An empirical study; no guarantee is given.

## 3. What it can add

- A warning and a test: if messages along LINK are iterated, check for oscillation, and compare with the exact count on small cases.
