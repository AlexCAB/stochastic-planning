# 172 — HTN Planning: Complexity and Expressivity

- **Citation:** K. Erol, J. Hendler, D. Nau (1994), AAAI.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 53; it bears on N8, N10), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Formalises hierarchical task network planning, in which a task is replaced by one of its given decompositions until only primitive actions remain.
- Shows that it is strictly more expressive than classical planning and undecidable in general, and identifies restrictions that make it decidable.

## 1. Similarity

- A goal as the top of a decomposition (N10).

## 2. Difference

- Methods are written by hand.

## 3. What it can add

- A warning that unrestricted decomposition is very hard, and a list of restrictions that keep it tractable.
