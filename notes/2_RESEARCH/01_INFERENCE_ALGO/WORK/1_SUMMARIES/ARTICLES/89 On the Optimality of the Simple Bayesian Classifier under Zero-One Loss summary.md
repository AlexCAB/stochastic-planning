# 89 — On the Optimality of the Simple Bayesian Classifier under Zero-One Loss

- **Citation:** P. Domingos, M. Pazzani (1997), Machine Learning 29, 103–130.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1007413511361.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `89 On the Optimality of the Simple Bayesian Classifier under Zero-One Loss.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 9; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Shows that naive Bayes can be the optimal classifier even when its independence assumption is violated by a wide margin, because the class with the highest estimated probability is often still the right one.
- Its probability estimates are optimal only under independence. Good ranking and poor probabilities go together.

## 1. Similarity

- Recognition with independent concrete nodes is this classifier.

## 2. Difference

- The paper judges by the chosen class. The project multiplies values by the probabilities.

## 3. What it can add

- The precise answer to Q3: the assumption is safe for "which abstract node is most likely" and unsafe for "how likely".
