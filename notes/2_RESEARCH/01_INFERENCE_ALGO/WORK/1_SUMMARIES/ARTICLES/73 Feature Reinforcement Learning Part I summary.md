# 73 — Feature Reinforcement Learning Part I

- **Citation:** M. Hutter (2009), 'Feature Reinforcement Learning: Part I. Unstructured MDPs', Journal of Artificial General Intelligence 1, 3–24. arXiv:0906.1713.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/0906.1713>. The script `ARTICLES/download_T2_articles.ps1` saves it as `73 Feature Reinforcement Learning Part I.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Looks for a map Φ from histories to a finite set of states such that the resulting process is close to an MDP.
- Gives a cost for any candidate map: the code length of the state sequence and the reward sequence under it. Small cost means the states predict well and are few. A search over maps minimises the cost.

## 1. Similarity

- Folds histories into states from experience, without a given model.

## 2. Difference

- Scores a whole map by a single criterion; no explicit sample store.

## 3. What it can add

- A numeric criterion for choosing among foldings: prefer the one with the shortest description of what was observed and rewarded.
- It trades the number of nodes against prediction quality, which is the question behind 'partial but most valuable'.
