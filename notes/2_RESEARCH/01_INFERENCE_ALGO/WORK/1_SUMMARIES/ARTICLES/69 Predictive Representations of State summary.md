# 69 — Predictive Representations of State

- **Citation:** M. L. Littman, R. S. Sutton & S. Singh (2001), NeurIPS 14, 1555–1561.
- **Full text:** not in `ARTICLES`. No link found.
- **What I used:** From memory. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Introduces predictive state representations: the state of a system is a vector of predictions for tests, with no reference to hidden variables.
- Shows that every hidden-state model with n states has a linear predictive representation with at most n tests.

## 1. Similarity

- State built only from observable quantities, as in the PRN, which has no hidden variables.

## 2. Difference

- Parametric update of the prediction vector; no sample store.

## 3. What it can add

- Support for a base with only observable events: nothing is lost in principle by having no hidden variables.
- See summary 68 for the fuller theory.
