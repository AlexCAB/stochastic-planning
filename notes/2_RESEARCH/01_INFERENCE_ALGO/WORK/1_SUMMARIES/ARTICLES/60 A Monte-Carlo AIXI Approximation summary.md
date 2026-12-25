# 60 — A Monte-Carlo AIXI Approximation

- **Citation:** J. Veness, K. S. Ng, M. Hutter, W. Uther & D. Silver (2011), Journal of Artificial Intelligence Research 40, 95–142. arXiv:0909.0801.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/0909.0801>. The script `ARTICLES/download_T2_articles.ps1` saves it as `60 A Monte-Carlo AIXI Approximation.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read. Also cited in the T1 analysis.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- A computable approximation of AIXI. The model is a mixture over variable-order Markov models of the action–percept history (context tree weighting, conditioned on actions).
- Planning is Monte Carlo tree search over histories with sampled percepts.
- Learns several small partially observable tasks from scratch, among them a partially observable Pacman (from memory).

## 1. Similarity

- History-based, no hidden-state model, counts in contexts of variable length, learning and planning in one loop.

## 2. Difference

- Bit-level contexts and a Bayesian mixture over context depths; T2 has whole outcomes.
- Samples futures instead of listing them.

## 3. What it can add

- The nearest complete system to what analysis 04 proposes: conditionals given actions, variable context with a principled mixture, sampled look-ahead.
- A benchmark domain close to the project's maze.
