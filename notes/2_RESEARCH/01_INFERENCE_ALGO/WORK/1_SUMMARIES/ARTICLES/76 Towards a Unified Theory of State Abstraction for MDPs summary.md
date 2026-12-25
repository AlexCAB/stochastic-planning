# 76 — Towards a Unified Theory of State Abstraction for MDPs

- **Citation:** L. Li, T. J. Walsh & M. L. Littman (2006), International Symposium on Artificial Intelligence and Mathematics (ISAIM).
- **Full text:** not in `ARTICLES`. No link found.
- **What I used:** From memory. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Orders five kinds of state abstraction from fine to coarse: states merged when they agree on the model, on the value of every action under every policy, on the optimal value of every action, on the best action and its value, or only on the best action.
- Shows which kinds keep planning and learning correct. The first three do; the coarser ones can break learning.

## 1. Similarity

- A map of how much can be merged, relevant to abstract layers.

## 2. Difference

- States of a known MDP; no histories.

## 3. What it can add

- A direct answer to 'which distinctions can a partial base drop': merging by optimal action values is safe, merging by best action alone is not.
- A check for abstract nodes: do the concrete nodes under one abstract node agree on the value of every action?
