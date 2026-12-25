# 71 — Computational Mechanics of Input-Output Processes

- **Citation:** N. Barnett & J. P. Crutchfield (2015), 'Computational Mechanics of Input–Output Processes: Structured Transformations and the ε-Transducer', Journal of Statistical Physics 161, 404–451. arXiv:1412.2690.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1412.2690>. The script `ARTICLES/download_T2_articles.ps1` saves it as `71 Computational Mechanics of Input-Output Processes.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Extends causal states to systems with an input: histories of inputs and outputs are equivalent when they give the same distribution over future outputs for every future input sequence.
- The resulting ε-transducer is the smallest optimal predictor of such a system.

## 1. Similarity

- Input is the agent's action, output the observation: this is the folded base of analysis 04, level 1.

## 2. Difference

- Theory of the representation; no learning algorithm for the general case and no utilities.

## 3. What it can add

- The precise definition of a node in the folded graph for a world with actions.
- Transitions labelled by (action, observation) with probabilities conditional on the action.
