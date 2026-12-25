# 19 — Relational Dependency Networks

- **Citation:** J. Neville, D. Jensen (2007), JMLR 8, pp. 653–692
- **Full text:** `ARTICLES/19 Relational Dependency Networks.pdf`
- **What I read:** abstract, introduction, discussion, the passage on the three graphs; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium–High

## What the article does

- Extends dependency networks (summary 05) to relational data: relational dependency networks (RDNs).
- Main strengths claimed: can represent cyclic dependencies, simple parameter estimation, efficient structure learning. All three follow from pseudo-likelihood learning, which fits each conditional distribution independently.
- Motivated by autocorrelation: the value of an attribute on one object depends on the same attribute on related objects, which is inherently cyclic.
- Distinguishes three graphs: the data graph (objects and links), the model graph (dependencies among attribute types) and the inference graph (the model rolled out over the data).
- Inference by Gibbs sampling (collective inference). Evaluated on several real relational datasets and on synthetic data with controlled characteristics; comparable or superior to relational Markov networks.

## 1. Similarity

- Relational setting with typed links, cyclic dependencies accepted as normal, and a deliberately simple learning procedure.
- Both contrast themselves with relational Bayesian models that must stay acyclic and relational Markov models that are costly to learn.
- Both build the model graph from structure found in the data.

## 2. Difference

- RDNs store conditional models (relational probability trees or Bayesian classifiers) per attribute type; PRN stores joint outcome fragments.
- RDN relations link distinct objects in a database. PRN relations link values of variables within one sample.
- RDNs are template-level and generalize across objects.
- The joint is approximate (pseudo-likelihood, Gibbs) and scalable; PRN's is exact and exponential.
- Extensive empirical evaluation.

## 3. What it can add to the manuscript

- **Three-graph terminology.** The manuscript uses "graph" for the outcome (data), for the network Θ (model) and for the full joint Θ̂ (inference). Adopting data graph / model graph / inference graph would remove a recurring ambiguity in §2.1–§2.4.
- **Pseudo-likelihood.** A principled, well-studied approximation that explains why learning each local piece separately is acceptable, and what is lost. It would give PRN's counting procedure a statistical justification.
- **Collective inference by Gibbs sampling** as the scalable replacement for the factor product.
- **Autocorrelation** as a concrete, measurable reason why relational data needs cycles; a stronger motivation than the manuscript's general appeal to practice.
- **Experimental design.** The synthetic study varying data characteristics is a good template for testing where PRN works and where it breaks.
