# 173 — Hierarchical A-star: Searching Abstraction Hierarchies Efficiently

- **Citation:** R. Holte, M. Perez, R. Zimmer, A. MacDonald (1996), AAAI, 530–535; companion report TR-95-19, University of Ottawa.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://cdn.aaai.org/AAAI/1996/AAAI96-079.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `173 Hierarchical A-star Searching Abstraction Hierarchies Efficiently.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 54; it bears on N8, N13, Q7), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Uses the length of the solution in an abstract space as the heuristic for A* in the space below, and repeats this over a hierarchy. The solution found is always optimal.
- Naively this expands more nodes than blind search; caching of abstract results makes it faster. The companion report compares it with using the abstract steps as subgoals, which is faster and not optimal.

## 1. Similarity

- The abstract plan guiding the concrete search.

## 2. Difference

- No chance.

## 3. What it can add

- The central design choice for N13: the abstract level should supply estimates, not restrictions.
