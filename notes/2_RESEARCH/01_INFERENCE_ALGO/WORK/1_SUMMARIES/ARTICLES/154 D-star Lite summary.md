# 154 — D* Lite

- **Citation:** S. Koenig, M. Likhachev (2002), AAAI, 476–483.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://cdn.aaai.org/AAAI/2002/AAAI02-072.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `154 D-star Lite.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 44; it bears on Q14), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Plans a shortest path to a goal and, when edge costs change as the agent learns about the terrain, updates only the part of the earlier search that the change affects.

## 1. Similarity

- Recalculating a plan after new information.

## 2. Difference

- No chance.

## 3. What it can add

- For the deterministic parts of the planning graph: a repair method that is much cheaper than replanning.
