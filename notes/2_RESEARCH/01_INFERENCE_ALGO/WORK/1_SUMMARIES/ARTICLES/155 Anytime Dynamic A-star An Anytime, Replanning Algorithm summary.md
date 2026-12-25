# 155 — Anytime Dynamic A*: An Anytime, Replanning Algorithm

- **Citation:** M. Likhachev, D. Ferguson, G. Gordon, A. Stentz, S. Thrun (2005), ICAPS, 262–271.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 44; it bears on Q14, N8), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Combines two ideas: return a path with a known bound on its excess cost quickly and tighten the bound as time allows; and repair the search when costs change.

## 1. Similarity

- A deadline and a changing situation together.

## 2. Difference

- No chance.

## 3. What it can add

- A model for the behaviour N8 wants: an answer at every moment with a stated quality.
