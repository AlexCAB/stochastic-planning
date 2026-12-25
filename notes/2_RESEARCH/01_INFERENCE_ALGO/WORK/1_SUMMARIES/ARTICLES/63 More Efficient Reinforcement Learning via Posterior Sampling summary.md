# 63 — More Efficient Reinforcement Learning via Posterior Sampling

- **Citation:** I. Osband, D. Russo & B. Van Roy (2013), '(More) Efficient Reinforcement Learning via Posterior Sampling', NeurIPS 26. arXiv:1306.0940 (ID from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1306.0940>. The script `ARTICLES/download_T2_articles.ps1` saves it as `63 More Efficient Reinforcement Learning via Posterior Sampling.pdf`.
- **What I used:** From memory. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Analyses the method of summary 62 (PSRL) in episodic problems: one world is sampled at the start of each episode.
- Proves a regret bound close to that of optimism-based methods, and reports better practical performance.

## 1. Similarity

- As summary 62.

## 2. Difference

- Theory for the episodic case.

## 3. What it can add

- A guarantee for sampling-based exploration in exactly the setting of rounds.
- Rounds give the natural moment to resample.
