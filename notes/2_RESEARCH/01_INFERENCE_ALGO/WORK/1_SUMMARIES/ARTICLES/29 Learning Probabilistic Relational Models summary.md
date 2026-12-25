# 29 — Learning Probabilistic Relational Models

- **Citation:** N. Friedman, L. Getoor, D. Koller, A. Pfeffer (1999), IJCAI-99, pp. 1300–1308
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Links: <https://ijcai.org/proceedings/1999/185>, <https://w3.cs.huji.ac.il/~nir/Papers/FGKP1.pdf>
- **What I used:** abstract and excerpts returned by web search, plus prior knowledge. Not read in full.
- **Relevance to manuscript:** Medium–High (mainly because of the name)

## What the article does

- Probabilistic relational models (PRMs) extend Bayesian networks to relational databases. The schema has classes of objects, descriptive attributes and reference slots (relations); an attribute may depend on other attributes of the same object and, through chains of slots, on attributes of related objects.
- A PRM is a template: applied to a particular set of objects and relations it yields a ground Bayesian network.
- Shows how to carry over Bayesian-network learning: parameter estimation from sufficient statistics and structure learning by scored search, including the likelihood function suited to relational data.
- Because the ground network must be acyclic, the search is restricted to dependency structures that are guaranteed coherent.
- Sufficient statistics are obtained with standard database queries, so learning scales to large databases. Experiments on real and synthetic data.

## 1. Similarity

- **Name.** The manuscript's model is the "probabilistic relation network", its repository "probabilistic-relational-network". PRMs are the established model with nearly the same name.
- Relations between entities are part of the probabilistic model.
- Learning is based on counting configurations in data.
- Both motivated by not flattening relational structure away.

## 2. Difference

- **Acyclicity.** A PRM must ground to a DAG, and the paper spends effort ensuring that. Allowing cycles is the manuscript's central claim.
- **Level.** PRMs are class-level templates; PRN is instance-level.
- **What a relation connects.** PRM relations link objects of a database. PRN relations link values of variables within a single sample.
- **Semantics of dependence.** Locally normalized conditionals versus global outcome frequencies.
- PRMs assume the relational skeleton is given and model attributes; PRN models the co-occurrence of values and relation types together.

## 3. What it can add to the manuscript

- **Disambiguation.** The manuscript must distinguish itself from PRMs explicitly, or reviewers will assume it is a variant. One paragraph on the four differences above would do, and the cyclic-versus-acyclic contrast is a point in PRN's favour.
- **Database-backed counting.** Computing outcome counts with queries instead of holding outcome graphs in memory addresses the implementation drawback raised in Future work.
- **Class-level generalization.** Lifting outcomes to templates over classes of variables (compare summary 18) would let a PRN learned on some entities apply to others.
- **Scored structure search.** The Bayesian score and search procedure are a model for choosing among alternative relation structures.
- **The cyclic gap.** The follow-on literature (relational dependency networks, summary 19; cyclic relational causal models, summary 20) exists because PRMs cannot have cycles. Citing that lineage places PRN in a recognized open problem.
