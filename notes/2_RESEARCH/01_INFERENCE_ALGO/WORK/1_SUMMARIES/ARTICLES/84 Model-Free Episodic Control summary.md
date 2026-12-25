# 84 — Model-Free Episodic Control

- **Citation:** C. Blundell, B. Uria, A. Pritzel, Y. Li, A. Ruderman, J. Z. Leibo, J. Rae, D. Wierstra & D. Hassabis (2016), arXiv:1606.04460 (ID from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1606.04460>. The script `ARTICLES/download_T2_articles.ps1` saves it as `84 Model-Free Episodic Control.pdf`.
- **What I used:** From memory. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Stores, for each state and action, the highest return ever obtained after it. Acts by choosing the action with the highest stored value; for a new state, averages the values of the nearest stored states.
- Learns much faster than deep reinforcement learning at the start of training on Atari games. States that it relies on near-deterministic environments.

## 1. Similarity

- Reading R2 of analysis 04: the best future ever seen.

## 2. Difference

- Makes no attempt to handle chance.

## 3. What it can add

- Shows the appeal (very fast early learning) and the stated limit (determinism) of that reading. In the toy check of analysis 04 it met a ghost in 5 to 8% of rounds.
