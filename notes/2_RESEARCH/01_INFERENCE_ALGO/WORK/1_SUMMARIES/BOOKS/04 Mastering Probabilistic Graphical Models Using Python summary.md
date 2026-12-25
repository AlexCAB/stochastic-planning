# Mastering Probabilistic Graphical Models Using Python: summary

| | |
|---|---|
| **Source file** | `BOOKS\Mastering Probabilistic Graphical Models using Python.pdf` |
| **Book** | Ankur Ankan, Abinash Panda, *Mastering Probabilistic Graphical Models Using Python*, Packt Publishing, 2015 |
| **Size** | 284 PDF pages; 7 chapters |
| **Page numbers** | Printed page numbers are used below. PDF page = printed page + 21 |
| **Level** | Practical introduction for readers who know basic machine learning. Little proof; every concept is followed by code in the `pgmpy` library (the authors are its main developers) |
| **Summary written** | 2026-11-29 |
| **Basis of this summary** | Contents, preface, the list of `pgmpy` classes and methods that occur in the code, and general knowledge of the subject. It was not read in full |

## 1. Overview

The book follows the order and the examples of Koller and Friedman (`03 Probabilistic Graphical Models summary.md`) in about a fifth of the length: representation, exact inference, approximate inference, learning, special models. The "student" network (difficulty, intelligence, grade, SAT, letter) is the running example. Its value for this project is practical: it shows how to build a reference model in a few lines and query it, which gives known correct answers to test another inference method against.

## 2. Content by chapter

| Ch. | Page | Content |
|---|---|---|
| 1 Bayesian network fundamentals | 1 | Random variables, independence and conditional independence; joint distributions and CPDs in code; graph terms; Bayesian model, factorisation; reasoning patterns (causal, evidential, intercausal); d-separation; I-maps; deterministic, tree and rule CPDs |
| 2 Markov network fundamentals | 31 | Factors and factor operations (product, marginalisation, reduction); Gibbs distributions; factor graphs; independencies in Markov networks; conversion between Bayesian and Markov models, moralisation, triangulation, chordal graphs |
| 3 Inference | 57 | Complexity of inference; variable elimination and its cost; elimination orderings (minimum fill, size, weight); clique trees, message passing, calibration, messages with division; MAP by variable elimination and by belief propagation; prediction from a model |
| 4 Approximate inference | 103 | Inference as optimization, the energy function; cluster graph belief propagation, Bethe cluster graph; propagation with approximate messages, expectation propagation; forward sampling; likelihood weighting and importance sampling; Markov chain Monte Carlo, Gibbs sampling; collapsed particles |
| 5 Learning in Bayesian networks | 159 | Goals of learning; overfitting; maximum likelihood estimation; Bayesian estimation with priors; structure learning: constraint-based, score-based (likelihood score, Bayesian score) |
| 6 Learning in Markov networks | 197 | The likelihood and the log-linear model; gradient ascent; learning with approximate inference, pseudo-moment matching; structure learning |
| 7 Specialized models | 217 | Naive Bayes (Bernoulli and multinomial) with scikit-learn; dynamic Bayesian networks and their assumptions; hidden Markov models: generating a sequence, forward-backward algorithm, Viterbi; application to speech recognition |

## 3. The `pgmpy` interface as used in the book

The book was written for the 2015 version of the library. Names have changed since then; the right column is from memory of later versions and must be checked against the installed one.

| Task | Book (2015) | Later versions (from memory) |
|---|---|---|
| Directed model | `pgmpy.models.BayesianModel([('D','G'), ('I','G'), ...])` | `BayesianNetwork`, later `DiscreteBayesianNetwork` |
| CPD | `pgmpy.factors.TabularCPD(variable, variable_card, values, evidence, evidence_card)`; `model.add_cpds(...)` | `pgmpy.factors.discrete.TabularCPD` |
| Structured CPD | `TreeCPD`, `RuleCPD` | removed |
| Undirected model | `pgmpy.models.MarkovModel`; `model.add_factors(...)` | `MarkovNetwork` |
| Factor | `pgmpy.factors.Factor(variables, cardinality, values)`; `.marginalize()`, `.reduce()`, product, division | `pgmpy.factors.discrete.DiscreteFactor` |
| Other structures | `FactorGraph`, `JunctionTree`, `JointProbabilityDistribution`, `Independencies`, `IndependenceAssertion` | mostly kept |
| Conversions | `to_markov_model()`, `to_bayesian_model()`, `to_factor_graph()`, `to_junction_tree()`, `triangulate()` | mostly kept |
| Independence | `model.is_active_trail(a, b, observed=...)`, `get_independencies()` | `is_dconnected` in newer versions |
| Exact inference | `pgmpy.inference.VariableElimination(model)`, `BeliefPropagation(model)`; `.query(variables, evidence)`, `.map_query(...)`, `.max_marginal(...)`, `.calibrate()` | kept |
| Learning | `model.fit(data, estimator=...)` with `MaximumLikelihoodEstimator` or `BayesianEstimator`; `PseudoMomentMatchingEstimator` for Markov models | estimators kept; more structure learners added |
| Prediction | `model.predict(data)` | kept |

A minimal use, in the book's notation:

```python
from pgmpy.models import BayesianModel
from pgmpy.factors import TabularCPD
from pgmpy.inference import VariableElimination

model = BayesianModel([('Forecast', 'Weather')])
model.add_cpds(cpd_forecast, cpd_weather)
VariableElimination(model).query(variables=['Weather'], evidence={'Forecast': 1})
```

## 4. Use for this project

- **Reference answers.** Small networks such as the recognition examples in appendix B of `WORK\2_IDEA_ANALYSIS\06 T3 - Analysis of Improvements notes.md` can be built in `pgmpy` and queried exactly. The numbers are then a test for the relation network's own recognition.
- **Counting against inference.** `fit` with the maximum likelihood estimator turns a table of samples into CPDs by counting. Comparing its query results with the direct count over the samples shows what the independence assumptions of a graph change.
- **Limits.** The library version in the book has no decision nodes and no utilities, the treatment of dynamic networks is short, and several code listings no longer run unchanged.

## 5. Key takeaways

1. The book is a guide to the vocabulary and to a tool, not a source of theory. For definitions and proofs use Koller and Friedman.
2. Its order of topics is the same as in Koller and Friedman, so a section here points to the matching chapter there.
3. Before using the code, check the class names against the installed `pgmpy` version.

## 6. Links

- `03 Probabilistic Graphical Models summary.md` in this folder.
- `WORK\1_SUMMARIES\CODE\01 PRN Python research implementation - architecture and patterns.md` for the project's own Python code.
