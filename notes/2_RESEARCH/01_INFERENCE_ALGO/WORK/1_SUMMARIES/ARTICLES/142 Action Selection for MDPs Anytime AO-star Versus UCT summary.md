# 142 — Action Selection for MDPs: Anytime AO* Versus UCT

- **Citation:** B. Bonet, H. Geffner (2012), AAAI.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 39; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Makes AO* usable under a time limit and with heuristics that are not admissible, by sometimes expanding nodes outside the current best partial solution.
- Compares it with UCT for choosing the next action and finds it competitive.

## 1. Similarity

- A deadline until the next event.

## 2. Difference

- State observed.

## 3. What it can add

- Evidence that a best-first search with a rough heuristic is a workable alternative to sampling for the planner's tick.
