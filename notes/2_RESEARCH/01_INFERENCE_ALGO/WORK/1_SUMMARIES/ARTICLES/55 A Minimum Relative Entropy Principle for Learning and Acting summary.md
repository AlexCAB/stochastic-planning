# 55 — A Minimum Relative Entropy Principle for Learning and Acting

- **Citation:** P. A. Ortega & D. A. Braun (2010), Journal of Artificial Intelligence Research 38, 475–511. arXiv:0810.3605 (ID from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/0810.3605>. The script `ARTICLES/download_T2_articles.ps1` saves it as `55 A Minimum Relative Entropy Principle for Learning and Acting.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Derives the Bayesian control rule. The agent is a mixture over possible worlds, each with its own best behaviour; it acts by sampling from the mixture and updates the mixture weights from experience.
- The key step: when updating, the agent's own past actions are treated as causal interventions on the input–output stream, and only observations change the weights.
- The result behaves like posterior (Thompson) sampling.

## 1. Similarity

- Models the whole stream of actions and observations with one distribution, as T2 does.

## 2. Difference

- Treats actions in that stream as interventions.
- Acts by sampling, not by maximising.

## 3. What it can add

- A complete agent built on a joint stream model that avoids the T2 problem, by one change in the update rule.
- A simple exploration scheme with a derivation.
