# 86 — Learning Augmented Bayesian Classifiers

- **Citation:** E. Keogh, M. Pazzani (1999), "Learning augmented Bayesian classifiers: a comparison of distribution-based and classification-based approaches", AISTATS (title from memory).
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 8; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Compares two ways of adding arcs between the features of naive Bayes: by fit to the data (as TAN does) and by the gain in classification accuracy, searched greedily.
- The arcs added form a forest, so some features keep the class as their only parent.

## 1. Similarity

- Same structure as 85.

## 2. Difference

- Selects dependencies by what they do to the result, not by a statistical measure.

## 3. What it can add

- The criterion fits the project: keep a dependency between concrete nodes only if it changes a decision.
