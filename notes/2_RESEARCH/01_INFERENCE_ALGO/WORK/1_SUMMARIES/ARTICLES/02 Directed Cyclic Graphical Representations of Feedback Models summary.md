# 02 — Directed Cyclic Graphical Representations of Feedback Models

- **Citation:** P. Spirtes (1995), UAI-95, pp. 491–498. arXiv:1302.4982
- **Full text:** `ARTICLES/02 Directed Cyclic Graphical Representations of Feedback Models.pdf`
- **What I read:** abstract, introduction, §2 opening, conclusion; remaining technical detail from prior knowledge of the paper
- **Relevance to manuscript:** Medium (foundational background for anything called a "directed cyclic graphical model")

## What the article does

- Studies directed cyclic graphs (DCGs) as the natural graph of non-recursive structural equation models (feedback in economics, engineering).
- Shows that the three properties that coincide for DAGs — local directed Markov, global directed Markov (d-separation), and factorization — come apart once cycles are allowed. The local and global properties are no longer equivalent even in linear systems, and both can fail in non-linear systems.
- Proves d-separation correctly characterizes conditional independence for linear systems with independent errors, extends this to correlated errors, and gives a sufficient condition for the non-linear case.
- No learning or inference algorithm; it is a representation-theory paper.

## 1. Similarity

- Same starting observation: real dependencies are often directed and cyclic, and DAG models cannot express that directly.
- Both attach a probability distribution to a directed graph over random variables that may contain cycles.
- Both ask which conditional independencies can be read from the graph (manuscript: Theorem B).

## 2. Difference

- **Semantics of an edge.** Spirtes: an edge is a functional dependency in a structural equation with a noise term; a cycle is a system of simultaneous equations solved at equilibrium. Manuscript: an edge between variables exists because some observed outcome graph contains a typed relation between their values; a cycle is just the union of such relations over outcomes.
- **Variables.** Spirtes works with continuous (mostly linear) systems; the manuscript is discrete only.
- **Independence criterion.** Spirtes uses d-separation, with collider rules. Theorem B uses plain path blocking, which is an undirected-separation criterion.
- **Scope.** Spirtes has no learning or inference; the manuscript's core is learning by counting and inference by outcome reduction and factor product.

## 3. What it can add to the manuscript

- **State which Markov property PRN satisfies.** Spirtes's main lesson is that "the" Markov property is ambiguous once cycles exist. The manuscript should say explicitly that Theorem B is a factorization-implies-undirected-separation result on the factor structure, and that it is not d-separation.
- **Say what a directed cycle means in PRN.** Spirtes gives cycles an equilibrium meaning. The manuscript never defines what a cycle of directed relations asserts probabilistically; a short definition plus one worked cyclic example (e.g. a two-variable feedback loop) would close the gap between the title and the content.
- **Related-work anchor.** This is the standard first citation for DCG models and should be in the introduction alongside [5]–[7].
