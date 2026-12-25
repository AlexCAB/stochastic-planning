# 167 — Downward Refinement and the Efficiency of Hierarchical Problem Solving

- **Citation:** F. Bacchus, Q. Yang (1994), Artificial Intelligence 71, 43–100; earlier version IJCAI 1991.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.ijcai.org/Proceedings/91-1/Papers/043.pdf> (link from memory, not tested). This is the earlier conference version (IJCAI 1991). The script `ARTICLES/download_T3_articles.ps1` saves it as `167 Downward Refinement and the Efficiency of Hierarchical Problem Solving.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 52; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines the downward refinement property: if a concrete solution exists, every abstract solution can be refined into one without returning to the abstract level.
- With the property, hierarchical planning gives an exponential saving. Without it, the saving depends on the probability that a refinement succeeds, and can vanish. Gives conditions on the abstraction that ensure the property.

## 1. Similarity

- N13 never returns to the abstract level.

## 2. Difference

- No chance, no costs.

## 3. What it can add

- The assumption N13 makes silently. Either test it for the hierarchy at hand or provide a way back.
