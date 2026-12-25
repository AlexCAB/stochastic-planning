# 44 — Dichotomy of Control

- **Citation:** M. Yang, D. Schuurmans, P. Abbeel & O. Nachum (2022), 'Dichotomy of Control: Separating What You Can Control from What You Cannot', ICLR 2023. arXiv:2210.13435.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2210.13435>. The script `ARTICLES/download_T2_articles.ps1` saves it as `44 Dichotomy of Control.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Explains the failure of return-conditioned policies as a failure to separate the agent's choices from the environment's randomness.
- Conditions the policy on a learned variable describing the future, constrained to carry no information about the environment's random outcomes.
- Shows the resulting policy achieves what it is conditioned on. Notes that joining pieces of different trajectories ('stitching') remains open.

## 1. Similarity

- States the distinction of analysis 04 section 4.1: the agent's part and the world's part of a stored trajectory.

## 2. Difference

- Enforces the separation by a constraint on a learned variable; a count-based base can separate the two directly by conditioning on actions.

## 3. What it can add

- A clear statement of the principle to build in.
- Confirms that joining pieces of samples is a separate problem (analysis 04, 7.1).
