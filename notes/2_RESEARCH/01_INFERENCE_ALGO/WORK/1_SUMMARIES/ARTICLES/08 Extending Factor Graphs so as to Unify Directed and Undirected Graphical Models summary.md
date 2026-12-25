# 08 — Extending Factor Graphs so as to Unify Directed and Undirected Graphical Models

- **Citation:** B. J. Frey (2003), UAI-03, pp. 257–264.
- **Full text:** `ARTICLES/08 Extending Factor Graphs so as to Unify Directed and Undirected Graphical Models.pdf`
- **What I read:** abstract, introduction; remaining detail from prior knowledge
- **Relevance to manuscript:** High — same goal as §4 of the manuscript, with a cleaner treatment of direction

## What the article does

- Extends factor graphs with directed edges ("directed factor graphs"). A directed edge from a factor to a variable marks that factor as a conditional distribution of that variable, i.e. locally normalized.
- Shows every Bayesian network and every Markov random field converts to such a factor graph expressing the same factorization and the same conditional independencies, and that one message-passing algorithm (sum-product) serves all of them.
- Gives a modified Bayes-ball algorithm for reading conditional independence from a directed factor graph.
- Shows directed factor graphs are a strict superset of BNs and MRFs by exhibiting a model fragment neither can represent, and extends the notation to cover chain graphs.

## 1. Similarity

- The manuscript's factorized PRN "is essentially a factor graph" (§2.5), and §4.1 converts both Bayesian and Markov networks to it, the same construction as here.
- Both add directional annotation to a factor structure in order to unify directed and undirected models.
- Both want the conditional-independence structure to remain readable from the graph.

## 2. Difference

- **Meaning of direction.** Frey: direction is a normalization constraint on a factor, and this has probabilistic consequences (parents of a normalized factor are marginally independent). Manuscript: direction is a relation type attached to an outcome edge and has no effect on the distribution.
- **Cycles.** Frey's directed part stays acyclic. The manuscript permits directed cycles.
- **Independence test.** Bayes-ball with collider handling versus simple path blocking.
- **Inference.** Local message passing versus global factor product.
- **Learning.** Not addressed by Frey; central in the manuscript.

## 3. What it can add to the manuscript

- **Recover the lost independencies.** With Formula 64 a CPT becomes an ordinary factor, so the PRN graph is the moral graph and v-structure independencies (D ⫫ I in the Student network) are no longer visible. Marking factors that came from conditionals, as Frey does, restores them.
- **A sound independence algorithm.** The modified Bayes-ball procedure can replace or correct Theorem B.
- **Efficient inference.** Sum-product on the factor structure avoids building the full joint.
- **An expressiveness proof.** Frey proves "strict superset" with a single explicit example. The manuscript claims PRN captures what BNs and MNs cannot but shows no such example; one would make the claim concrete.
- **Citation.** The manuscript cites only Loeliger [13] for factor graphs; this paper is the direct precedent for unifying BN and MN through them.
