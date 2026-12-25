# 92 — Not So Naive Bayes: Aggregating One-Dependence Estimators

- **Citation:** G. Webb, J. Boughton, Z. Wang (2005), Machine Learning 58, 5–24.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1007/s10994-005-4258-6.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `92 Not So Naive Bayes Aggregating One-Dependence Estimators.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 10; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Builds one model per attribute, in which that attribute joins the class as a parent of all others, and averages their predictions. No structure search is needed.
- Reaches the accuracy of TAN and LBR at lower cost, and all quantities are counts of pairs and triples.

## 1. Similarity

- Everything is computed from co-occurrence counts, as in a sample store.

## 2. Difference

- No selection; all features are treated alike.

## 3. What it can add

- A fallback estimate that weakens the independence assumption with counts the knowledge base can supply: pairs of concrete nodes together with an abstract node.
