# 94 — Classification using Hierarchical Naive Bayes Models

- **Citation:** H. Langseth, T. D. Nielsen (2006), Machine Learning 63, 135–159.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1007/s10994-006-6136-2.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `94 Classification using Hierarchical Naive Bayes Models.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 11; it bears on N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Gives an algorithm that learns hierarchical naive Bayes models for classification much faster than 93, by adding one latent variable at a time for the pair of attributes with the strongest remaining dependence.

## 1. Similarity

- As 93.

## 2. Difference

- As 93.

## 3. What it can add

- An incremental procedure: one new abstract node per step, each justified by a measured dependence. It fits a knowledge base that grows with experience.
