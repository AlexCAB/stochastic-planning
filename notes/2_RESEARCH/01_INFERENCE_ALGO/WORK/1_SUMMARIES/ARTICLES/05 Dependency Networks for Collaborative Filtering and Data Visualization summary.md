# 05 — Dependency Networks for Collaborative Filtering and Data Visualization

- **Citation:** D. Heckerman, D. M. Chickering, C. Meek, R. Rounthwaite, C. Kadie (2000), UAI-2000, pp. 264–273
- **Full text:** `ARTICLES/05 Dependency Networks for Collaborative Filtering.pdf`
- **What I read:** abstract, introduction, §2 (definition, Theorem 1), summary and future work; remaining detail from prior knowledge
- **Relevance to manuscript:** High
- **Note:** the local file is the UAI conference version. The longer journal version is "Dependency Networks for Inference, Collaborative Filtering, and Data Visualization", JMLR 1:49–75 (2000), which is the one to cite.

## What the article does

- Defines a dependency network: a directed graph, cycles allowed, in which each node's parents render it independent of all other nodes, plus one local conditional distribution per node.
- The local conditionals need not come from a single joint ("inconsistent" networks are allowed). A joint is defined procedurally as the unique stationary distribution of an ordered Gibbs sampler (Theorem 1, for discrete variables and positive conditionals).
- Learning is one independent regression/classification problem per variable (probabilistic decision trees), which is fast and simple.
- Applied to collaborative filtering, where it is nearly as accurate as Bayesian networks and cheaper, and to visualizing predictive relationships.
- States plainly that the model is not suited to encoding causal relationships.

## 1. Similarity

- A cyclic directed graphical model learned directly from data with a deliberately simple learning procedure.
- Discrete variables; emphasis on ease of construction over modelling elegance.
- Visualization of dependencies is presented as a main use, which is also the near-term use the manuscript's conclusion proposes for PRN.
- Both obtain a joint distribution indirectly: here by Gibbs sampling, in the manuscript by a factor product that is acknowledged to be a guess.

## 2. Difference

- **What is stored.** Conditionals p(x_i | parents) versus fragments of the joint (outcome graphs with counts).
- **Edges.** Variable-level predictive dependence versus value-level typed relations.
- **Joint.** Approximate, by sampling, and scalable; versus exact, by full product, and exponential.
- **Consistency.** The article analyses when the local models are consistent with one joint. The manuscript does not ask whether a set of partial outcomes is consistent with a single joint.
- **Evaluation.** Several real datasets with accuracy and timing comparisons.

## 3. What it can add to the manuscript

- **Scalable inference.** Gibbs sampling over the PRN, resampling one variable at a time from the outcomes consistent with the current state, is a direct answer to the "local joint distribution" problem in Future work.
- **A well-posedness theorem.** Theorem 1 is the kind of statement §3.3 needs: under what conditions the constructed joint exists and is unique.
- **Consistency analysis.** Introduce the consistent/inconsistent distinction for collections of partial outcomes.
- **Compact local models.** Decision-tree local distributions are one route to the memory-efficient representation listed as future work.
- **Evaluation method.** Collaborative filtering is a ready-made task with public data and standard metrics on which PRN could be compared against Bayesian and dependency networks.
