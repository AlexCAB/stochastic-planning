# 188 — Constructing Abstraction Hierarchies Using a Skill-Symbol Loop

- **Citation:** G. Konidaris (2016), IJCAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1509.07582>. The script `ARTICLES/download_T3_articles.ps1` saves it as `188 Constructing Abstraction Hierarchies Using a Skill-Symbol Loop.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 64; it bears on Q9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Builds a hierarchy by repeating two steps: construct the symbols needed to plan with the current skills (187), then define more abstract skills in terms of those symbols.
- Each level is a decision problem that is smaller than the one below.

## 1. Similarity

- Levels built on top of each other by an algorithm.

## 2. Difference

- How the skills at each level are found is left open.

## 3. What it can add

- A recipe for more than two levels that keeps every level grounded in the one below.
