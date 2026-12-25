# 116 — A General Model for Online Probabilistic Plan Recognition

- **Citation:** H. Bui (2003), IJCAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.ijcai.org/Proceedings/03/Papers/186.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `116 A General Model for Online Probabilistic Plan Recognition.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 25; it bears on N7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Extends 115 to policies that remember which stage of their own execution they are in, so that a plan can consist of steps in a fixed order.
- Keeps the efficient filter of 115.

## 1. Similarity

- An abstract node that is a sequence of lower nodes and knows its position in it.

## 2. Difference

- As 115.

## 3. What it can add

- Position inside the abstract node as part of the hypothesis, which the T3 analysis asks for in 4.7.
