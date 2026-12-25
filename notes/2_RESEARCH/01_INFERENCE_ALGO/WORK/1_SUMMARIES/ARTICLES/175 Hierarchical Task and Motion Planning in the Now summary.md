# 175 — Hierarchical Task and Motion Planning in the Now

- **Citation:** L. Kaelbling, T. Lozano-Pérez (2011), ICRA.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://people.csail.mit.edu/lpk/papers/hpnICRAFinal.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `175 Hierarchical Task and Motion Planning in the Now.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 56; it bears on N8, N10, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Plans at an abstract level, takes the first abstract step, plans it in detail, and executes before planning the rest. Later steps are planned when their time comes.
- This keeps every planning problem short and works when actions can be undone or the abstraction is well chosen.

## 1. Similarity

- N13 step 7: the concrete plan is needed only up to the next action.

## 2. Difference

- Mostly deterministic models; a robot domain.

## 3. What it can add

- The interleaving of planning and acting that N8 needs to meet a deadline.
