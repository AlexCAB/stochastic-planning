# 40 — Offline Reinforcement Learning as One Big Sequence Modeling Problem

- **Citation:** M. Janner, Q. Li & S. Levine (2021), NeurIPS 34. arXiv:2106.02039.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2106.02039>. The script `ARTICLES/download_T2_articles.ps1` saves it as `40 Offline Reinforcement Learning as One Big Sequence Modeling Problem.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Models the joint distribution of whole trajectories (states, actions, rewards, discretised per dimension) with a transformer.
- Plans by beam search: candidate sequences are extended step by step and ranked by predicted reward and value; the first action of the best is executed.
- Used for imitation, goal reaching and offline RL.

## 1. Similarity

- A joint model over observations and actions with utilities, as in T2.
- Beam search over likely sequences is the top-N refinement of T1.

## 2. Difference

- Learned model versus stored outcomes.
- Beam search ranks single sequences, which shares the single-future problem of T1 analysis 3.1.

## 3. What it can add

- A working reference for 'find futures, keep the best N, execute the first step'.
- Evidence of where it breaks: stochastic worlds and long horizons.
