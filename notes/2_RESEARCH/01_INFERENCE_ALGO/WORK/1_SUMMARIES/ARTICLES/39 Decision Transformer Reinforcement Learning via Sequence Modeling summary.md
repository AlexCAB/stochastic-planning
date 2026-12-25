# 39 — Decision Transformer Reinforcement Learning via Sequence Modeling

- **Citation:** L. Chen, K. Lu, A. Rajeswaran, K. Lee, A. Grover, M. Laskin, P. Abbeel, A. Srinivas & I. Mordatch (2021), NeurIPS 34. arXiv:2106.01345 (ID from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2106.01345>. The script `ARTICLES/download_T2_articles.ps1` saves it as `39 Decision Transformer Reinforcement Learning via Sequence Modeling.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Treats offline reinforcement learning as sequence modelling. A transformer is trained on stored trajectories written as (return-to-go, state, action) triples.
- At decision time a desired return is given as input and the model outputs the action that, in the data, went with that return.
- No value function and no dynamic programming. Matches offline RL baselines on Atari, OpenAI Gym and a key-to-door task.

## 1. Similarity

- The T2 cycle: store whole outcomes with their utility, condition on the history and on a good result, read off the next action.

## 2. Difference

- A neural network generalises across histories; T2 matches stored outcomes.
- The desired return must be supplied; T2 searches for the best.
- Does not separate the agent's actions from the world's responses (see summaries 43 to 46).

## 3. What it can add

- Shows the approach is workable at scale when the world is close to deterministic.
- Its documented failures with chance are the failures to expect from T2.
