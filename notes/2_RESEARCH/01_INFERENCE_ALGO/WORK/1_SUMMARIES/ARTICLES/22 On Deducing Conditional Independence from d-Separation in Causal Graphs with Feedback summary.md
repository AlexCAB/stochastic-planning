# 22 — On Deducing Conditional Independence from d-Separation in Causal Graphs with Feedback (Research Note)

- **Citation:** R. M. Neal (2000), Journal of Artificial Intelligence Research 12, pp. 87–91. arXiv:1106.0237
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Link: <https://arxiv.org/pdf/1106.0237>
- **What I used:** abstract and opening text returned by web search, plus prior knowledge. Not read in full (the note is five pages).
- **Relevance to manuscript:** Medium (a direct caution for Theorem B)

## What the article does

- Responds to Pearl and Dechter (summary 03), who claimed d-separation implies conditional independence in discrete networks with feedback provided the variables are uniquely determined by the random disturbances.
- Gives an explicit small counterexample: a discrete cyclic system satisfying the uniqueness condition in which a d-separation holds in the graph but the corresponding conditional independence fails.
- Concludes that some stronger condition than uniqueness is required, for example the existence of a causal dynamics guaranteed to lead to the unique solution.

## 1. Similarity

- Same setting as the manuscript: discrete variables, directed cycles, and the question of whether a graphical separation criterion guarantees independence.

## 2. Difference

- A purely negative, corrective result about a causal-mechanism model. No model proposal, learning or inference.
- Concerns d-separation; the manuscript uses undirected path blocking.

## 3. What it can add to the manuscript

- **A warning about proof by plausibility.** A published independence theorem for exactly this setting, by leading authors, was wrong in general. Theorem B's proof is an informal argument over a three-variable chain extended by "similarly"; it needs the same scrutiny. The counter-case in summary 03 suggests the "only if" direction does not hold.
- **Method.** Neal's approach is the cheapest rigorous check available: enumerate small discrete examples and test the claim numerically. The manuscript's Python implementation could do this automatically for all small PRNs and either support Theorem B or find its exact boundary.
- **Dynamics as a condition.** The suggestion that a well-defined dynamic process is what makes cyclic independence claims valid connects to the Gibbs-sampler and equilibrium interpretations in summaries 04, 05 and 24.
- **Citation hygiene.** If the manuscript cites Pearl and Dechter, it should cite this note with it.
