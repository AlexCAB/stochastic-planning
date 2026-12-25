# 27 — Gates

- **Citation:** T. Minka, J. Winn (2008), Advances in Neural Information Processing Systems 21. Extended version: "Gates: A graphical notation for mixture models", Microsoft Research TR MSR-TR-2008-185
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Links: <https://papers.nips.cc/paper/3379-gates>, <https://microsoft.com/en-us/research/wp-content/uploads/2016/02/minka-gates-tr.pdf>
- **What I used:** abstract and excerpts returned by web search, plus prior knowledge. Not read in full.
- **Relevance to manuscript:** High (a formal device for exactly the manuscript's opening example)

## What the article does

- Introduces the gate, a notation added to factor graphs for mixture models and context-specific independence.
- A gate encloses part of a factor graph and switches it on or off according to the value of a selector variable; it is on when the selector equals the gate's key. Several gates sharing one selector represent the alternatives of a mixture.
- Makes context-specific dependencies visible in the graph, where an ordinary factor would hide them inside one large table.
- Derives general message-passing equations (expectation propagation, variational message passing) for models with gates; different variational approximations correspond to different ways of drawing the gates.
- Underlies the Infer.NET modelling framework.

## 1. Similarity

- **The coin example is a gate.** The manuscript says a Markov network would need an extra variable with values "25¢ then 50¢" and "50¢ then 25¢" to model landing order. That extra variable is a gate selector: the relation type chooses which factor between the two coins is active. PRN folds the selector into the edge label.
- Both make value-dependent structure explicit in the picture.
- Both extend factor graphs.

## 2. Difference

- Gates keep the selector as an ordinary random variable with its own distribution, so it can be observed, inferred or marginalized. PRN's relation type is not a variable and cannot be queried on its own.
- Gates come with inference equations. PRN has outcome reduction and the factor product.
- Gates are a notation for hand-specified models; PRN is built from data.
- Gates do not address directed cycles.

## 3. What it can add to the manuscript

- **A formal translation.** Define the mapping: a pair of variables linked by k relation types equals k gated factors sharing one selector. This expresses PRN in established terms, shows precisely what is new (learning the gated structure from structured samples), and answers the reviewer question "how is this different from adding a variable?".
- **Relation type as a random variable.** Following gates, treat the relation between two values as something with a distribution. Then "which relation holds, given these values?" becomes an ordinary query. The manuscript's Formula 39 already conditions on a relation type by hand; with a selector variable that becomes ordinary evidence.
- **Inference for free.** Once PRN is written as a gated factor graph, expectation propagation and variational message passing apply directly.
- **Implementation baseline.** Infer.NET can express the coin model in a few lines; comparing against it would be an inexpensive external check.
