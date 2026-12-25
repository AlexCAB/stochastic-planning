# 28 — Conditional Independence and Chain Event Graphs

- **Citation:** J. Q. Smith, P. E. Anderson (2008), Artificial Intelligence 172(1), pp. 42–68. doi:10.1016/j.artint.2007.05.004
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). The Warwick preprint (CRiSM paper 05-3) is at <https://warwick.ac.uk/fac/sci/statistics/research/crism/papers/paper05-3>
- **What I used:** abstract and preprint excerpts returned by web search, plus prior knowledge. Not read in full.
- **Relevance to manuscript:** High (the closest outcome-centred model)

## What the article does

- Starts from the observation that many problems are specified by how a process unfolds, i.e. by an event tree, and not by relationships among a fixed set of variables. Such problems are asymmetric: the sample space has no product structure.
- Introduces the chain event graph (CEG), built from the event tree together with equivalence relations that identify situations with the same conditional probabilities, which are then merged.
- The CEG is more expressive than a Bayesian network (to which it is equivalent in the symmetric case) and than a probability decision graph.
- Proves separation theorems that let conditional independencies be read from the CEG's topology, and shows how to construct random variables whose independence structure reflects the described unfolding.
- Later work by the same group adds propagation algorithms and Bayesian model selection with conjugate Dirichlet priors.

## 1. Similarity

- **Outcome first, variables second.** In both, the primitive object is an outcome with internal structure, and random variables are derived from it. The manuscript builds variables as groupings of outcome vertices; the CEG article constructs them from the tree.
- **Asymmetric sample spaces.** Both allow a variable to be simply absent in some outcomes: an event-tree path need not pass through every variable, and the manuscript uses the unobserved value u.
- Both store only what can happen, not a full product table.
- Both prove an independence-from-topology theorem.

## 2. Difference

- An event tree imposes an order in which things unfold; outcomes are root-to-leaf paths. PRN outcomes are unordered graphs with arbitrary typed relations.
- CEGs are acyclic; PRN is meant to allow cycles.
- CEGs compress by merging equivalent situations (stages and positions). PRN lists outcomes without merging.
- CEG edges carry conditional probabilities; PRN outcomes carry joint counts.

## 3. What it can add to the manuscript

- **Precedent and framing.** This is the natural citation for "structured outcomes" and shows the idea is recognized as a way to go beyond Bayesian networks. The manuscript should cite it and state the difference: graphs with typed relations instead of paths in a tree.
- **Compression by equivalence.** Merging outcomes with identical continuation behaviour is a concrete answer to the memory problem named in Future work.
- **Absent versus unobserved.** CEGs treat "this variable does not exist on this path" structurally. The manuscript's u conflates "not applicable" with "not observed"; separating the two would be cleaner (see also summary 25).
- **Bayesian learning.** Dirichlet priors on the probabilities give closed-form scores for comparing structures, a ready replacement for raw frequencies.
- **Separation theorems** as a model for a rigorous version of Theorem B on an outcome-based object.
