# 107 — Hierarchical Bayesian Inference in the Visual Cortex

- **Citation:** T. S. Lee, D. Mumford (2003), Journal of the Optical Society of America A 20, 1434–1448.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.cnbc.cmu.edu/~tai/papers/lee_mumford_josa.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `107 Hierarchical Bayesian Inference in the Visual Cortex.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 19; it bears on N3, Q2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Proposes that the visual areas form a hierarchy in which each level holds beliefs that combine bottom-up evidence with top-down priors, and that these beliefs are passed in both directions.
- Suggests particle filtering and belief propagation as the computation.

## 1. Similarity

- A hierarchy of abstraction with messages along its edges.

## 2. Difference

- A theory of the brain, without an algorithm that can be run on counts.

## 3. What it can add

- Support for two-way messages on the LINK graph: an abstract node also informs the nodes below it.
