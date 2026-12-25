# 50 — Reinforcement Learning and Control as Probabilistic Inference

- **Citation:** S. Levine (2018), 'Reinforcement Learning and Control as Probabilistic Inference: Tutorial and Review', arXiv:1805.00909.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1805.00909>. The script `ARTICLES/download_T2_articles.ps1` saves it as `50 Reinforcement Learning and Control as Probabilistic Inference.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read. Also cited in the T1 analysis.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Tutorial. Adds a binary 'optimality' variable to each step of a graphical model, with probability exp(reward), and infers actions given that all steps are optimal.
- Shows this equals maximum-entropy reinforcement learning: exact inference when dynamics are deterministic, variational inference when they are stochastic.
- Explains that plain inference with stochastic dynamics also changes the dynamics toward lucky outcomes and gives risk-seeking behaviour; the fix is to hold the dynamics fixed and infer only the policy (from memory).

## 1. Similarity

- The closest worked-out version of inferring the future given that it is good.

## 2. Difference

- Utilities enter as exponentials, giving a soft maximum.
- Derives the correction that T2 lacks.

## 3. What it can add

- The derivation behind 'maximum at the agent's steps, weighted sum at the world's steps' in inference terms.
- Message-passing form of the backup (backward messages are values).
