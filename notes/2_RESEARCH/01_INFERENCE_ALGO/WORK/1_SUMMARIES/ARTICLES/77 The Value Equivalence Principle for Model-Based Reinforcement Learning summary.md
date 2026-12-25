# 77 — The Value Equivalence Principle for Model-Based Reinforcement Learning

- **Citation:** C. Grimm, A. Barreto, S. Singh & D. Silver (2020), NeurIPS 33. arXiv:2011.03506.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2011.03506>. The script `ARTICLES/download_T2_articles.ps1` saves it as `77 The Value Equivalence Principle for Model-Based Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Two models are value-equivalent with respect to a set of policies and value functions if they give the same backups for them.
- With limited capacity, a model should be accurate only in this sense, not in predicting everything. The set of acceptable models shrinks as more policies and functions are included.

## 1. Similarity

- Addresses 'partial but most valuable knowledge'.

## 2. Difference

- Learned parametric models.

## 3. What it can add

- A definition of valuable knowledge: what changes the backed-up values. Predictions that no backup uses can be dropped.
