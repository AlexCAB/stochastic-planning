# 53 — Decision Making Using Probabilistic Inference Methods

- **Citation:** R. D. Shachter & M. A. Peot (1992), UAI-92, 276–283. arXiv:1303.5428.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1303.5428>. The script `ARTICLES/download_T2_articles.ps1` saves it as `53 Decision Making Using Probabilistic Inference Methods.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read. Details from memory.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Extends Cooper's method (summary 52). Decision nodes become chance nodes with uniform distributions and the value node a binary chance node; then the posterior of a decision given 'value = true' is proportional to its expected utility.
- Uses standard clustering inference, solving decisions in reverse order of time, with the earlier decisions and observations as evidence.

## 1. Similarity

- Same as summary 52: decisions by inference in one network.

## 2. Difference

- Uniform distribution on decisions, by construction.
- Requires the order of decisions and what is known at each.

## 3. What it can add

- A message-passing procedure that yields the best action at each decision, compatible with a factor graph.
- Makes explicit what each decision may depend on: only what has been observed before it.
