# 81 — Hidden Markov Model Induction by Bayesian Model Merging

- **Citation:** A. Stolcke & S. Omohundro (1993), NeurIPS 5, 11–18.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://papers.neurips.cc/paper/1992/file/5c04925674920eb58467fb52ce4ef728-Paper.pdf>. The script `ARTICLES/download_T2_articles.ps1` saves it as `81 Hidden Markov Model Induction by Bayesian Model Merging.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Learns the structure of a hidden Markov model from sample sequences. The first model has one path per sample, so it reproduces the data exactly.
- States are then merged two at a time, each time choosing the merge that most increases the posterior probability: a prior prefers small models, the likelihood penalises merges that fit the samples badly. Merging stops when no merge helps.

## 1. Similarity

- Starts from the samples as stored chains of occurrence nodes, which is how the user's note under T1-4.3 stores sequences.

## 2. Difference

- No actions.
- Greedy search.

## 3. What it can add

- A procedure for 'combine all such samples': keep each sample as its own chain, then merge occurrence nodes while a score improves.
- The score gives the stopping rule that the merge otherwise lacks.
