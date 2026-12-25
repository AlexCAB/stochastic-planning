# 103 — Bayesian Flow Networks

- **Citation:** A. Graves, R. K. Srivastava, T. Atkinson, F. Gomez (2023), arXiv:2308.07037.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2308.07037>. The script `ARTICLES/download_T3_articles.ps1` saves it as `103 Bayesian Flow Networks.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 17; it bears on Q3), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- A generative model in which the parameters of a set of independent distributions, one per data dimension, are updated by Bayesian inference from noisy samples of the data.
- A neural network reads these parameters and outputs a second distribution in which the dimensions depend on each other.

## 1. Similarity

- An independent update from below followed by a stage that couples the results, as in N3 and N6.

## 2. Difference

- A model for generating data (images, text), trained by gradient descent; no graph of concepts.

## 3. What it can add

- Supports the two-stage architecture as such. It gives no rule that could be used with counts.
