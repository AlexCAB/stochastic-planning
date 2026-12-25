# 43 — You Cant Count on Luck

- **Citation:** K. Paster, S. McIlraith & J. Ba (2022), 'You Can't Count on Luck: Why Decision Transformers and RvS Fail in Stochastic Environments', NeurIPS 35. arXiv:2205.15967.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2205.15967>. The script `ARTICLES/download_T2_articles.ps1` saves it as `43 You Cant Count on Luck.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Shows that conditioning a trajectory model on a desired return and taking the predicted action fails in stochastic environments: a trajectory may have reached its return by luck.
- Proposes ESPER: trajectories are grouped into clusters that are made independent of the environment's randomness, and the model is conditioned on the average return of a cluster instead of the return of one trajectory.

## 1. Similarity

- Describes readings R2 and R4 of analysis 04: choosing by what once went well.

## 2. Difference

- Repairs the model by changing what is conditioned on; analysis 04 proposes the backup with the world's conditionals.
- Deep learning setting.

## 3. What it can add

- Named, published evidence for the main weak spot of T2.
- The repair idea is usable in a count-based base: value a group of outcomes that share the agent's choices by the group's average, never one outcome by its own utility.
