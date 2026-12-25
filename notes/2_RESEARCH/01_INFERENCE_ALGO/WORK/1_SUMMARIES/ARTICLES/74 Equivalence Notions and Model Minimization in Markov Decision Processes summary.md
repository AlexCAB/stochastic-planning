# 74 — Equivalence Notions and Model Minimization in Markov Decision Processes

- **Citation:** R. Givan, T. Dean & M. Greig (2003), Artificial Intelligence 147, 163–223.
- **Full text:** not in `ARTICLES`. No link found.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Defines stochastic bisimulation: two states are equivalent when every action gives the same reward and the same probabilities of moving to each equivalence class.
- Gives a partition-refinement algorithm that finds the smallest equivalent model, including for factored representations.

## 1. Similarity

- Merging nodes that behave identically, the compression analysis 04 calls folding.

## 2. Difference

- Starts from a known model with too many states; T2 starts from samples.

## 3. What it can add

- An algorithm for the merge: start with all nodes in one block per reward, split blocks whose members move differently, repeat.
- The result is safe for planning: values computed on the small model are exact.
