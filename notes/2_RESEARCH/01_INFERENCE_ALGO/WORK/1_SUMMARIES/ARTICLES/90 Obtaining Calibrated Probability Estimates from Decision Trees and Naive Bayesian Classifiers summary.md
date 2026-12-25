# 90 — Obtaining Calibrated Probability Estimates from Decision Trees and Naive Bayesian Classifiers

- **Citation:** B. Zadrozny, C. Elkan (2001), ICML, 609–616.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://cseweb.ucsd.edu/~elkan/calibrated.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `90 Obtaining Calibrated Probability Estimates from Decision Trees and Naive Bayesian Classifiers.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 9; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Shows that naive Bayes scores are pushed toward 0 and 1 and are not usable as probabilities in cost-sensitive decisions.
- Proposes to calibrate: sort the scores into bins and use the observed frequency in each bin as the probability.

## 1. Similarity

- The decision setting of the paper, probability times cost, is the planner's use of recognition results.

## 2. Difference

- Calibration needs labelled cases; the project has them only where the true abstract node became known later.

## 3. What it can add

- A repair that needs no change to recognition: learn from stored samples how often a score of a given size turned out right.
