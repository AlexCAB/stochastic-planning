# 15 — Structure Learning for Cyclic Linear Causal Models

- **Citation:** C. Améndola, P. Dettling, M. Drton, F. Onori, J. Wu (2020), arXiv:2006.05978
- **Full text:** `ARTICLES/15 Structure Learning for Cyclic Linear Causal Models.pdf`
- **What I read:** abstract, introduction, conclusion; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium

## What the article does

- Structure learning from observational data for linear Gaussian models on mixed graphs: directed edges may form cycles, and bidirected edges represent latent confounding.
- Restricts to "simple" graphs (at most one edge between any two variables), generalizing bow-free acyclic graphs.
- Proves that simple cyclic models have the expected dimension, i.e. the dimension equals the parameter count, which is what makes a likelihood-based model-selection score meaningful.
- Gives a sufficient condition for two graphs to be distributionally equivalent in the cyclic case.
- Implements score-based greedy search and reports that useful structure can be recovered.

## 1. Similarity

- Feedback loops in a directed graphical model learned from observational data.
- "Simple graph" means at most one edge per variable pair. The manuscript's networks have the same look at the variable level, although several relation types can connect the same pair of variables at the value level.

## 2. Difference

- Linear Gaussian and algebraic; the manuscript is discrete and combinatorial.
- Score-based search over candidate graphs versus construction by counting.
- Explicit latent confounders versus the unobserved value u.
- Concerned with model dimension and equivalence; the manuscript discusses neither.

## 3. What it can add to the manuscript

- **Model dimension.** The manuscript has counting formulas for the number of possible outcomes (Formulas 3, 11, 12) but does not use them. Read as the dimension of the model, they support a complexity penalty and a BIC-type score. That is the missing ingredient for comparing a PRN against a BN or MN on fit versus size.
- **Distributional equivalence.** Define when two different PRNs give the same full joint. The factor-product algorithm suggests many do.
- **Greedy search.** If PRN is extended to choose among relation structures (see summaries 11, 14), greedy score-based search is the simplest workable method.
- **Scope statement.** The paper is candid that the general problem is hard and restricts to a tractable class. The manuscript's factorized network plays that role and could be presented the same way.
