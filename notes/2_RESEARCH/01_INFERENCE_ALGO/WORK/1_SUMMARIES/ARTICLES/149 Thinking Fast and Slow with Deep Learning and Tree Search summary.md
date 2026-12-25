# 149 — Thinking Fast and Slow with Deep Learning and Tree Search

- **Citation:** T. Anthony, Z. Tian, D. Barber (2017), NeurIPS.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1705.08439> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `149 Thinking Fast and Slow with Deep Learning and Tree Search.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 41; it bears on N2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Separates an "expert" (tree search) from an "apprentice" (a fast policy). The apprentice imitates the expert's choices; the expert uses the apprentice to guide its search. Repeating the two improves both.

## 1. Similarity

- As 146.

## 2. Difference

- As 146.

## 3. What it can add

- The same loop as 146, stated as a general scheme independent of games.
