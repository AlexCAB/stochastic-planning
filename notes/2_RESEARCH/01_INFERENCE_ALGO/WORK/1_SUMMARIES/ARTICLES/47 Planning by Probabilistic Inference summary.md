# 47 — Planning by Probabilistic Inference

- **Citation:** H. Attias (2003), AISTATS 9, PMLR R4, 9–16.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://proceedings.mlr.press/r4/attias03a/attias03a.pdf>. The script `ARTICLES/download_T2_articles.ps1` saves it as `47 Planning by Probabilistic Inference.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Formulates planning as inference in a dynamic Bayesian network over states and actions: fix the start state and the goal state as evidence and compute the posterior over the action sequence.
- Uses the forward–backward algorithm; the plan is the most probable action sequence.

## 1. Similarity

- Planning by conditioning a probabilistic model on what is observed and what is wanted, as in T2.

## 2. Difference

- Goal as evidence, no utilities.
- Actions have a prior in the network, and the most probable sequence is taken: optimistic when transitions are random.
- Model given, not learned from samples.

## 3. What it can add

- Shows how message passing on a graph can carry a plan, which suits the actor design.
- Also the first example of the optimism that summary 50 explains.
