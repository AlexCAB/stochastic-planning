# 10 — Knowledge Representation and Inference in Similarity Networks and Bayesian Multinets

- **Citation:** D. Geiger, D. Heckerman (1996), Artificial Intelligence 82, pp. 45–74
- **Full text:** `ARTICLES/10 Knowledge representation and inference in similarity networks and Bayesian multinets.pdf`
- **What I read:** abstract, introduction, summary; remaining detail from prior knowledge
- **Relevance to manuscript:** Medium–High (closest precedent for "several small graphs make up one model")

## What the article does

- Addresses asymmetric independence: variables independent for some values of another variable and dependent for others, which a single Bayesian network cannot show.
- Bayesian multinet: a set of Bayesian networks, one per value (or group of values) of a distinguished hypothesis variable, each with its own structure. Together they define one joint distribution, with smaller storage and faster inference.
- Similarity network: a set of local networks, each built to distinguish a pair of similar hypotheses, designed for knowledge acquisition from experts. Gives an algorithm converting a similarity network to a multinet.
- Shows similarity networks are not inferentially complete (not every query is answerable) but are "diagnostically complete" (the posterior of a hypothesis given evidence always is).
- Notes that savings from asymmetric independence (equal probabilities) and from sparse zeros are distinct.

## 1. Similarity

- **Many graphs, one model.** The manuscript's core idea is that each outcome carries its own small graph and the full model is their combination. A multinet is the same idea one level up: one graph per context instead of per sample.
- Both represent structure that varies with the values taken.
- Both arose from expert-system motivation; the manuscript names expert and decision systems as the target.
- Both face incompleteness: the manuscript says a full joint cannot be obtained from an arbitrary PRN.

## 2. Difference

- A multinet component is a full Bayesian network (a DAG with distributions) for a context. A PRN outcome is a single observed configuration with a count.
- Multinets select the component by a distinguished hypothesis variable; PRN has no such variable.
- Multinets remain acyclic within each component; PRN allows cycles and typed relations.
- Multinets are elicited from experts; PRN is counted from data.

## 3. What it can add to the manuscript

- **An intermediate level.** Group outcomes that share a structure into classes, each with a distribution, giving a "multinet of outcome classes". This compresses the model and is closer to what one would want to show a user than a list of individual outcomes.
- **Completeness analysis.** Follow the article and characterize which queries a general (non-factorized) PRN can answer exactly. That would replace the current bare statement that the full joint is impossible in general with a positive result.
- **Zeros versus equalities.** The article's closing remark applies directly: PRN exploits zeros only. Saying so sharpens the comparison with CSI-based methods (summary 09).
- **Related-work citation** for the "structured outcome" idea, which the manuscript presents without precedent.
