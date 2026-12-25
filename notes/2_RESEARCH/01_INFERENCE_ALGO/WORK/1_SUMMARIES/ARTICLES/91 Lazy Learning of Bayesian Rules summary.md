# 91 — Lazy Learning of Bayesian Rules

- **Citation:** Z. Zheng, G. Webb (2000), Machine Learning 41, 53–84.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1007613203719.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `91 Lazy Learning of Bayesian Rules.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 10; it bears on N6, Q4), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- For each case to be classified, selects a subset of its attribute values as a condition, keeps the training cases that satisfy it, and applies naive Bayes to the remaining attributes within those cases.
- The selection is made at the time of the query, by estimated error.

## 1. Similarity

- "Keep the samples that contain these values" is conditioning by reduction of the outcome set.

## 2. Difference

- Selection by classification error, one class variable.

## 3. What it can add

- The two-regime proposal of the T3 analysis (4.6) in published form: intersect sample sets as far as the support allows, use a product beyond that.
