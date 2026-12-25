# 72 — Planning and Acting in Partially Observable Stochastic Domains

- **Citation:** L. P. Kaelbling, M. L. Littman & A. R. Cassandra (1998), Artificial Intelligence 101, 99–134.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://people.smp.uq.edu.au/YoniNazarathy/Control4406_2014/resources/KaelblingLittmanCassandra1998.pdf>. The script `ARTICLES/download_T2_articles.ps1` saves it as `72 Planning and Acting in Partially Observable Stochastic Domains.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- The standard introduction to partially observable decision problems. The agent keeps a belief state, a probability distribution over hidden states, updated after each action and observation; it is a sufficient summary of the history.
- The agent is split into a state estimator and a policy. Gives exact solution methods and the form of the value function.

## 1. Similarity

- The T2 cycle has the same two parts: activate (estimate), then choose.

## 2. Difference

- Hidden states with a given model.
- Exact methods scale poorly.

## 3. What it can add

- The structure of the cycle and the notion of a sufficient summary (Q2).
- The belief update is the model for tracking 'place in a sample' hypotheses (analysis 04, 4.3).
