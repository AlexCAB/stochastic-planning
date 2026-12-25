# 134 — Belief Propagation for Structured Decision Making

- **Citation:** Q. Liu, A. Ihler (2012), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1210.4897>. The script `ARTICLES/download_T3_articles.ps1` saves it as `134 Belief Propagation for Structured Decision Making.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 34; it bears on Q8), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Writes the maximum expected utility of an influence diagram, also with limited information, as an optimisation over distributions, in the same form as the variational view of ordinary inference.
- Derives message passing algorithms from it, including a convergent one, that work on graphs with loops.

## 1. Similarity

- Decisions computed by local messages on a graph.

## 2. Difference

- Approximate on loopy graphs.

## 3. What it can add

- A route to decision making by the same message passing as recognition, if the knowledge base is ever used as a factor graph.
