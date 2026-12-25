# 45 — When does return-conditioned supervised learning work for offline reinforcement learning

- **Citation:** D. Brandfonbrener, A. Bietti, J. Buckman, R. Laroche & J. Bruna (2022), NeurIPS 35. arXiv:2206.01079.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2206.01079>. The script `ARTICLES/download_T2_articles.ps1` saves it as `45 When does return-conditioned supervised learning work for offline reinforcement learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Theory for return-conditioned supervised learning. It returns the optimal policy only under assumptions stronger than those of dynamic programming: nearly deterministic dynamics and data that already contain the desired returns.
- Gives sample complexity bounds and experiments that show the limits.

## 1. Similarity

- Analyses the conditions under which the T2 cycle is correct.

## 2. Difference

- Pure analysis of an existing method.

## 3. What it can add

- A list of conditions to state if any conditioning-based reading is kept: no chance, and experience that already contains good behaviour.
- An argument for the backup: dynamic programming needs weaker assumptions.
