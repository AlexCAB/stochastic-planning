# 85 — Bayesian Network Classifiers

- **Citation:** N. Friedman, D. Geiger, M. Goldszmidt (1997), Machine Learning 29, 131–163.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1007465528199.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `85 Bayesian Network Classifiers.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 8; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Shows that a Bayesian network learned without regard to the class variable can classify worse than naive Bayes.
- Introduces tree-augmented naive Bayes (TAN): the class is a parent of every feature, and each feature may have one more parent among the features. The best tree is found in polynomial time from conditional mutual information.

## 1. Similarity

- The class with its features is an abstract node with its concrete children. TAN is the smallest step away from "children independent given the parent".

## 2. Difference

- One class variable and a fixed set of features; no hierarchy of classes and no shared children between classes.

## 3. What it can add

- A cheap test for N6: compute conditional mutual information between sibling concrete nodes given their abstract parent, and add a dependency only where it is large.
