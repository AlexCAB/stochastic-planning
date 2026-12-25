# 169 — Automatically Generating Abstractions for Planning

- **Citation:** C. Knoblock (1994), Artificial Intelligence 68, 243–302.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 53; it bears on Q9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Builds a hierarchy of abstraction levels automatically by analysing which conditions can be affected while achieving which others.
- A level is formed so that work at lower levels never changes what was settled above ("ordered monotonicity").

## 1. Similarity

- Building the hierarchy by an algorithm.

## 2. Difference

- Needs the action descriptions; no learning from samples.

## 3. What it can add

- A criterion for a good level: what the level below does must not disturb the level above.
