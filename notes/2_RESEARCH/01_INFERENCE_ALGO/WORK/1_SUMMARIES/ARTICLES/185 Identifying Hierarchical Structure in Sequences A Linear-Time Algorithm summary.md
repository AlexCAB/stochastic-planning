# 185 — Identifying Hierarchical Structure in Sequences: A Linear-Time Algorithm

- **Citation:** C. Nevill-Manning, I. Witten (1997), Journal of Artificial Intelligence Research 7, 67–82.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cs/9709102>. The script `ARTICLES/download_T3_articles.ps1` saves it as `185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 62; it bears on N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Builds a grammar from a sequence in one pass under two constraints: no pair of adjacent symbols appears more than once (a repeated pair becomes a rule), and every rule is used more than once (a rule used once is removed).
- The rules form a hierarchy of repeated phrases. The algorithm runs in linear time and works incrementally.

## 1. Similarity

- Abstract nodes for repeated subsequences, built from the stream itself.

## 2. Difference

- Exact repetition only; no noise, no probabilities.

## 3. What it can add

- A complete, incremental procedure for the kind "chunk in time" in Q9.
