# 14 — Identifiability Assumptions and Algorithm for Directed Graphical Models with Feedback

- **Citation:** G. Park, G. Raskutti (2016), arXiv:1602.04418
- **Full text:** `ARTICLES/14 Identifiability Assumptions and Algorithm for Directed Graphical Models with Feedback.pdf`
- **What I read:** abstract, start of introduction; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium

## What the article does

- Studies identifiability of directed cyclic graphical (DCG) models that satisfy the Markov assumption.
- Besides faithfulness, introduces two alternative identifiability assumptions adapted from the DAG literature: choose the Markov model with the fewest edges (sparsest Markov representation), or the one entailing the most d-separation statements.
- Proves that maximizing d-separations is strictly weaker than faithfulness, and that, unlike for DAGs, minimizing edges is not necessarily weaker than faithfulness.
- Relates both principles to minimality assumptions and builds search algorithms for small DCGs; simulations show better skeleton recovery than faithfulness-based search.

## 1. Similarity

- Directed cyclic graphical models and the question of recovering their structure from a distribution.
- Preference for simpler structure when several are compatible with the data.

## 2. Difference

- The graph here is inferred from conditional-independence information under explicit identifiability assumptions. In the manuscript the graph is the union of observed relations; there is no selection among candidate graphs.
- d-separation-based Markov property versus Theorem B.
- Theoretical comparison of assumptions with small-scale algorithms; no inference procedure.

## 3. What it can add to the manuscript

- **Markov and faithfulness vocabulary.** The manuscript never says whether the PRN graph is meant to be faithful (every graph connection reflects a dependence) or only Markov. The Student-network case (summary 03) shows it is not faithful after Formula 64. Stating the intended assumption would prevent over-claims.
- **A pruning principle.** The building algorithm adds an edge the first time any outcome contains a relation, with no statistical test, so noise produces spurious edges. A sparsity or frugality criterion of the kind studied here is a principled basis for pruning.
- **Identifiability as a section.** The manuscript could ask the same question of PRN: given the outcome distribution, is the network unique? For PRN the answer is yes by construction, which is worth stating as an advantage.
