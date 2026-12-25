# 38 — Formalizing Embeddedness Failures in Universal Artificial Intelligence

- **Citation:** C. Wyeth & M. Hutter (2025), arXiv:2505.17882.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2505.17882>. The script `ARTICLES/download_T2_articles.ps1` saves it as `38 Formalizing Embeddedness Failures in Universal Artificial Intelligence.pdf`.
- **What I used:** Read in part on 2026-11-18 (HTML version, introduction).
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Studies 'joint AIXI': a universal agent whose model is one distribution over the joint sequence of actions and percepts, so that actions are treated like percepts.
- Since the agent's actions are not in fact drawn from its beliefs, treats the action sequence as chosen adversarially and analyses the resulting learning problem.
- Formalises failure modes that had been asserted informally, and describes the agent's beliefs as a sequential form of evidential decision theory. Reviews related variants (reflective AIXI, Self-AIXI).

## 1. Similarity

- Joint AIXI is the T2 ideal in its most general form: a complete joint model of actions and observations, used for prediction and choice.

## 2. Difference

- Model class is all computable environments with a universal prior; T2 is a count table.
- Theoretical; proves failures, proposes no planner.

## 3. What it can add

- Direct evidence that the joint construction fails even with unlimited model power, so the problem in T2 is the construction and not the limited base.
- Points to the alternative, standard AIXI (summary 59), where the model is conditional on actions.
