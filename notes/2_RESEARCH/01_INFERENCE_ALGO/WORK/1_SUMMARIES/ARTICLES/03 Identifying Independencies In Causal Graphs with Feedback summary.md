# 03 — Identifying Independencies in Causal Graphs with Feedback

- **Citation:** J. Pearl, R. Dechter (1996), UAI-96, pp. 420–426. arXiv:1302.3595
- **Full text:** `ARTICLES/03 Identifying Independencies In Causal Graphs with Feedback.pdf`
- **What I read:** abstract, introduction, §2, conclusion; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium–High (same setting as the manuscript: discrete variables, directed cycles)
- **Note:** arXiv:1302.3595 is the ID the manuscript wrongly gives for reference [5] (Semnani & Robeva). It belongs to this paper.

## What the article does

- Considers feedback systems where each discrete variable is a deterministic function of its parents and an independent disturbance.
- Notes that with feedback the joint distribution no longer decomposes into a product of child-given-parents conditionals.
- Claims that d-separation is nevertheless a valid test of conditional independence for such discrete systems, extending the linear-Gaussian results of Spirtes and Koster.
- Suggests applications in digital-circuit diagnosis and structure learning for feedback systems.
- Later qualified by Neal (2000), who showed by counterexample that uniqueness of the solution is not a sufficient condition (see summary 22).

## 1. Similarity

- Discrete variables with a directed, possibly cyclic graph: exactly the manuscript's stated domain.
- Both acknowledge that a cyclic model cannot be a product of locally normalized conditionals, and both look for a graphical test for independence.

## 2. Difference

- **Model.** Causal mechanisms (functions plus disturbances) versus the manuscript's frequency table of outcome graphs.
- **Criterion.** d-separation distinguishes chains/forks from colliders. Theorem B has no collider rule; every path through an unobserved vertex counts as open.
- **Direction.** Here direction is causal and changes the independence model. In the manuscript direction is a relation label and does not change the probabilistic semantics.

## 3. What it can add to the manuscript

- **A check on Theorem B's "if and only if".** The manuscript's own Student network run gives a test case. D and I are marginally independent (the reported marginal of D given I=0 is still {0.6, 0.4}), yet in the PRN built with Formula 64 the factor for G links D, G and I, so an unblocked path D–G–I exists with nothing observed. By my reading that contradicts the "only if" direction of Theorem B; the "if" direction is unaffected. d-separation's collider rule is exactly what captures this case.
- **Collider semantics for directed relations.** If the manuscript wants directed relations to mean more than a label, d-separation gives the template: define which relation patterns act as colliders and prove soundness.
- **Application domain.** Digital-circuit diagnosis is a concrete discrete feedback application the manuscript could use as a motivating or test example.
