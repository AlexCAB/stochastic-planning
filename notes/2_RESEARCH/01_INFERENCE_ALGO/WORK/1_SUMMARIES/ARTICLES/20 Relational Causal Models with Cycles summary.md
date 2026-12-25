# 20 — Relational Causal Models with Cycles: Representation and Reasoning

- **Citation:** R. Ahsan, D. Arbour, E. Zheleva (2022), CLeaR 2022, PMLR 140, pp. 1–18. arXiv:2202.10706
- **Full text:** `ARTICLES/20 Relational Causal Models with Cycles.pdf`
- **What I read:** abstract, introduction, conclusion; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium

## What the article does

- Relational causal models describe entities, relationships and attributes, with dependencies between attributes of related entities. Earlier lifted representations required the model to be acyclic.
- Introduces relational σ-separation, a criterion for reading independence in relational models with feedback loops, and the σ-abstract ground graph (σ-AGG), a lifted representation that summarizes the independencies of all possible instantiations of a cyclic relational model.
- Gives necessary and sufficient conditions for completeness of the σ-AGG and proves relational σ-separation sound and complete with one or more cycles of arbitrary length.
- Presented as the first work on representing and reasoning with cyclic relational causal models. Structure learning is left to future work.

## 1. Similarity

- The exact combination in the manuscript's name: relational structure plus directed cycles.
- Both separate the instance level (specific entities or values and their links) from a summarizing model graph.
- Both give an independence criterion for the cyclic case.

## 2. Difference

- Causal and lifted (template-level) versus non-causal and propositional.
- Relations link entities in a relational schema; in the manuscript they link values of variables in one sample.
- Reasoning only: no learning and no numerical inference. The manuscript does both.
- Independence results are proved sound and complete; Theorem B is argued informally.

## 3. What it can add to the manuscript

- **Ground versus lifted model.** The distinction between a ground graph (one instantiation) and an abstract graph covering all instantiations is the clean way to describe the relation between outcome graphs and Θ.
- **σ-separation for relational cycles.** If the manuscript wants a sound criterion for directed relations in cycles, this is the most closely matched existing result.
- **Soundness and completeness as separate theorems.** Theorem B bundles both directions into one "if and only if". Splitting them, as here, would isolate the direction that holds (see summary 03).
- **Complementarity.** The article lacks learning; the manuscript lacks rigorous reasoning. Citing it positions PRN as addressing the open learning side of the same problem.
- **Motivating examples.** Social influence and contagion among connected units are convincing relational feedback examples, better than coin tosses.
