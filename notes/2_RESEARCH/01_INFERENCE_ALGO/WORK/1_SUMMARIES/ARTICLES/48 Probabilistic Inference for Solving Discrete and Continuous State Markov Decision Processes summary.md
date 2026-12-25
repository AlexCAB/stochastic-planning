# 48 — Probabilistic Inference for Solving Discrete and Continuous State Markov Decision Processes

- **Citation:** M. Toussaint & A. Storkey (2006), ICML 23, 945–952.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://argmin.lis.tu-berlin.de/papers/06-toussaint-ICML>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Writes an MDP as a mixture of finite-horizon dynamic Bayesian networks with a binary reward variable at the end, whose probability is proportional to reward.
- Shows that the likelihood of 'reward = 1' equals the expected future return, so maximising it over policy parameters by EM solves the MDP.
- The E-step is forward–backward inference; the M-step updates the policy.

## 1. Similarity

- Decision making done entirely with probabilistic inference in a graphical model.

## 2. Difference

- The policy is a parameter that is optimised, not a random variable that is inferred. This is why the method is correct with random transitions.
- Needs the model.

## 3. What it can add

- A correct pattern for using inference in planning: infer the world's variables, optimise the agent's.
- Utility as the probability of an auxiliary binary node is a way to put utilities into the PRN without a second mechanism.
