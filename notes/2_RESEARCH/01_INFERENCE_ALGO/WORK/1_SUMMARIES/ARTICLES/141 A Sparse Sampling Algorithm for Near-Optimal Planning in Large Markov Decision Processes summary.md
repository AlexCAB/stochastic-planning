# 141 — A Sparse Sampling Algorithm for Near-Optimal Planning in Large Markov Decision Processes

- **Citation:** M. Kearns, Y. Mansour, A. Ng (2002), Machine Learning 49, 193–208.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1017932429737.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `141 A Sparse Sampling Algorithm for Near-Optimal Planning in Large Markov Decision Processes.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 39; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Plans from the current state by building a lookahead tree in which each action is tried a fixed number of times on a simulator.
- The result is near-optimal with a running time that does not depend on the size of the state space, but is exponential in the horizon.

## 1. Similarity

- Planning from the present with a model that can be sampled.

## 2. Difference

- Needs a generative model; cost grows fast with depth.

## 3. What it can add

- Sampling stored continuations instead of enumerating all of them, with a guarantee.
