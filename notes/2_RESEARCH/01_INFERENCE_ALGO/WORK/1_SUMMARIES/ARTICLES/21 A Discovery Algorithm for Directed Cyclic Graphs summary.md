# 21 — A Discovery Algorithm for Directed Cyclic Graphs

- **Citation:** T. S. Richardson (1996), UAI-96, pp. 454–461. arXiv:1302.3599
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Link: <https://arxiv.org/abs/1302.3599>
- **What I used:** abstract and secondary descriptions found by web search, plus prior knowledge of the paper. Not read in full.
- **Relevance to manuscript:** Low–Medium

## What the article does

- Presents the Cyclic Causal Discovery (CCD) algorithm, a constraint-based method for directed graphs that may contain cycles.
- Assumes the distribution satisfies the global directed Markov condition and faithfulness with respect to some directed (cyclic or acyclic) graph and that there are no hidden variables. Input is a conditional-independence oracle.
- Outputs a partial ancestral graph (PAG) representing features common to every graph in the Markov equivalence class, including whether a causal pathway from one variable to another exists.
- Correct in the large-sample limit; polynomial time on sparse graphs.
- Builds on Spirtes (summary 02) and on Richardson's characterization of Markov equivalence for cyclic graphs.

## 1. Similarity

- Structure learning for directed graphs with cycles, the task named in the manuscript's abstract ("structural learning").
- Both produce a graph over the observed variables from data alone.

## 2. Difference

- **Input.** Flat data and independence tests versus samples that already contain typed relations.
- **Output.** An equivalence class with explicit uncertainty about edge orientation versus one definite network.
- **Semantics.** Causal, d-separation-based versus frequency-based with no causal claim.
- **No parameters or inference.** CCD stops at structure; the manuscript also estimates probabilities and answers queries.

## 3. What it can add to the manuscript

- **Honest scope of "structural learning".** In this literature the phrase means inferring the graph from independence patterns. The manuscript's procedure records relations that are given. The text should say so, or add a step that proposes relations from flat data, for which CCD is the classic method.
- **Representing orientation uncertainty.** A PAG distinguishes "definitely directed", "definitely not" and "unknown". PRN could carry an "undetermined direction" relation type in the same spirit.
- **Baseline.** CCD is implemented in the Tetrad package and would be a natural comparison in any experiment where PRN is claimed to recover cyclic structure.
- **Related-work citation**, alongside Spirtes, for the origin of cyclic structure learning.
