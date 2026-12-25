# PRN Python research implementation: architecture, principles and patterns

**Purpose of this document.** A reference for a future Claude agent (or developer) building a new implementation of the probabilistic relation network (PRN). It records how the existing research code is built, which design rules it follows, and which weaknesses should not be carried over.

- **Code analysed:** `C:\Users\CAB\OneDrive\Data\Projects\AI\Algorithms\ProbabilisticRelationalNetwork\Python\research\scripts`
- **Describes the model in:** `ARTICLES/01 Directed Probabilistic Graphical Model.pdf` (the manuscript; its reference [15] is this code, github.com/AlexCAB/probabilistic-relational-network)
- **Written:** 2026-11-14, from the source as last modified in 2021–2022
- **What was read:** every file in `relnet/` in full; all of `examples/`; the experiments (helpers and drivers); the test suite outline plus representative tests; `demo/demo.py`. The other `demo/` files and `playaround/` were not read beyond their names and imports.

---

## 1. What is where

| Folder | Role |
|---|---|
| `relnet/` | The library. Nine modules, about 1,900 lines. Everything below refers to it. |
| `test/relnet/` | `unittest` suite, 154 tests, one file per library module. `visualization/` holds manual scripts that open a browser view; they are not automated tests. |
| `examples/` | The three coin-toss scripts cited in the manuscript's Appendix C. |
| `experiments/` | Verification scripts: comparison with pgmpy Bayesian and Markov networks (Appendix D), a brute-force check of the outcome-count formula (Formulas 11–12), a symmetry check of marginals. |
| `playaround/` | Scratch scripts for pgmpy and subgraph counting. |
| `demo/` | A Pac-Man game launcher. `demo.py` imports nothing from `relnet`; judging by file names the rest is the UC Berkeley Pac-Man teaching framework. Unrelated to the model as it stands. |

Runtime: Python 3.10 or later (uses `match`, `dict | dict`, `frozenset[...]` generics). Third-party: `pyvis` (imported by the core modules for visualization) and `pgmpy` (experiments only).

## 2. Architecture

Four layers, each depending only on those above it.

```
graph_components.py   ValueNode, RelationEdge, DirectedRelation
                      SampleGraphComponentsProvider (ABC) -> BuilderComponentsProvider
        |
sample_graph.py       SampleGraphBuilder (mutable)  ->  SampleGraph (immutable)      one outcome ω
        |
sample_set.py         Samples -> SampleSetBuilder (mutable) / SampleSet (immutable)   outcomes with counts
        |
sample_space.py       SampleSpace  (base: a SampleSet + name + optional evidence)
   |-- relation_graph.py     RelationGraphBuilder -> RelationGraph(SampleSpace)       the network Θ
   |-- conditional_graph.py  ConditionalGraph(SampleSpace)                            Θ | ω̌

variables_graph.py    VariableNode, VariableEdge, VariablesGraph                      variable-level view (base)
   |-- folded_graph.py       FoldedNode, FoldedEdge, FoldedGraph                      Θ drawn over variables
   |-- activation_graph.py   ActiveNode, ActiveEdge, ActivationGraph                  scored view of Θ | ω̌
```

Two levels of graph exist side by side and should be kept apart in any new design:

- **Value level:** outcomes, whose nodes are (variable, value) pairs. All probability lives here.
- **Variable level:** derived, read-only views (`FoldedGraph`, `ActivationGraph`) used for display and summaries.

## 3. Manuscript concept to code

| Manuscript | Code |
|---|---|
| value / event e | `ValueNode(variable, value)` |
| relation e1 ∩r e2 | `RelationEdge(endpoints: frozenset of 2 ValueNode, relation)` |
| relation type r | any hashable; a directed one is `DirectedRelation(source_variable, target_variable, relation)` |
| outcome ω | `SampleGraph` (connected; may be a single node) |
| empty outcome K0 | `SampleGraphBuilder.build_empty()`, flag `is_k_0` |
| variables V with domains, relation types R | the components provider: `variables()`, `relations()` |
| outcome set O with counts | `SampleSet` (`Dict[SampleGraph, int]`, `length` = sum of counts) |
| P(ω) (Formula 57) | `SampleSet.probability_of`, `probabilities()` |
| network Θ | `RelationGraph` |
| building Θ (Algorithm 3.1) | `RelationGraphBuilder.add_outcome(outcome, count)` |
| conditional network Θ\|ω̌ (Formula 16) | `RelationGraph.conditional_graph(evidence)` returning `ConditionalGraph` |
| factorized network test (Formulas 19–21) | `RelationGraph.is_factorized()`, `SampleSpace.factorized()` |
| full joint Θ̂ (Algorithm 3.3) | `RelationGraph.make_joined()`; check with `is_joined()` |
| P(V) with unobserved value u (Formulas 7–10) | `SampleSpace.marginal_variables_probability(unobserved=...)`; `FoldedNode.marginal_distribution()` |
| network picture (Fig. 5) | `SampleSpace.folded_graph()` |
| outcome count (Formulas 11–12) | `RelationGraphBuilder.generate_all_possible_outcomes()` checked in `experiments/outcomes_space_power.py` |

Not in the manuscript: `ConditionalGraph.activation_graph()`, which scores each value by the count-weighted similarity of the outcomes containing it to the evidence, and `SampleGraph.similarity()` (Jaccard index over nodes and edges).

## 4. How the core algorithms are implemented

**Building.** `SampleSetBuilder.add` increments an integer count keyed by the outcome. Because `SampleGraph` hashes structurally, identical outcomes merge automatically.

**Conditioning.** One comprehension: keep an outcome if `evidence.is_subgraph(outcome)` or the two share no variables. Subgraph is a subset test over nodes *and* edges, so the code follows Formula 16 (values and relations), not the looser pseudocode in §3.2. Nothing is renormalized; probabilities are always `count / length` on demand. A `ConditionalGraph` converts back with `.relation_graph()`, so conditionings chain (see `relation_graph_separation` in the Markov experiment).

**Full joint (`make_joined`).**
1. `factorized()` groups outcomes by the set of variable pairs their edges connect (single-node outcomes by their variable). It asserts there is no empty outcome and that different groups share no variable pair.
2. For each variable: take the factors containing it; for each of its values, take from each factor the outcomes with that value; form the cross product recursively; keep combinations where shared variables agree (`can_join_samples`); merge each into one outcome (`make_joined_sample`) with count equal to the product of counts.
3. Replace the used factors by the new one. At the end assert that at most one factor remains.

This is variable elimination without summing variables out. `joined_on_variables()` is an earlier variant of the same idea.

**Marginals.** A scan over outcomes accumulating counts per variable and value; with `unobserved=True` the remainder of `length` is reported as the unobserved value.

## 5. Principles and patterns to carry forward

1. **Immutable results, mutable builders.** Every domain object (`SampleGraph`, `SampleSet`, `RelationGraph`, the view graphs) is immutable. Each has a builder (`SampleGraphBuilder`, `SampleSetBuilder`, `RelationGraphBuilder`) and a `.builder()` method to get back to a mutable copy. Transformations return new instances.
2. **Copying is forbidden explicitly.** Immutable classes define `__copy__` to raise, forcing callers to share instances or use a transformation.
3. **Interned components through a provider (flyweight).** Nodes and edges are created only by `SampleGraphComponentsProvider.get_node/get_edge`, which caches them and validates that the variable, value and relation are declared. The provider is the "universe" of a model. Objects are compatible only if they hold the *same provider instance* (`id()` comparison), and every operation that combines objects asserts this.
4. **Structural identity.** A `SampleGraph`'s identity is `frozenset(nodes ∪ edges)`. Names are labels and take no part in equality. This makes subgraph, similarity and de-duplication plain set algebra.
5. **Counts, not probabilities.** State is integer counts; probabilities are derived at the point of use. Arithmetic stays exact, merging networks is addition, and conditioning needs no normalization step.
6. **One base class for "a set of outcomes".** `SampleSpace` carries all read operations (marginals, folding, factorizing, printing, visualizing). `RelationGraph` and `ConditionalGraph` add only what is specific to them.
7. **Invariants are enforced at construction.** Exactly two endpoints per edge; endpoints from different variables; outcome graph connected; at most one edge between a given pair of values; relation and values declared in the provider; outcome count ≥ 1.
8. **Fluent interfaces.** Builder methods return `self`; `build_sample(lambda b: ...)` injects a fresh sample builder.
9. **Views are separate classes.** Variable-level summaries are their own immutable types with their own `visualize()`.
10. **Verification by independent means.** Results are checked against pgmpy to near machine precision, formulas are checked against brute-force enumeration, and symmetric inputs are checked to give symmetric marginals. A new implementation should keep these three kinds of check.

## 6. Code conventions

- Full type hints; `Any` for variables, values and relations (they need only be hashable).
- `frozenset` for every exposed collection; `Dict`/`Set` only inside builders.
- Assertions carry a location prefix: `"[ClassName.method] message"`.
- Docstrings in reST style (`:param x:` / `:return:`) on every public method.
- `__repr__` gives a canonical, sorted text form: node `(V1_h1)`, edge `(V1_h1)--{r1}--(V2_h2)`, outcome `{edge; edge}`, directed relation `r[a->b]`.
- File header with ASCII banner, author, creation date.
- Library modules use relative imports; tests, examples and experiments import `scripts.relnet...`. Circular imports are avoided with `TYPE_CHECKING` and function-local imports.
- Examples use the manuscript's symbols as identifiers (`ω`, `Θ`, `Θ_hat`).

## 7. Testing approach

- `unittest`, one test module per library module, one `TestCase` per class, one `test_<method>` per public method (including `__init__`, `__repr__`, `__copy__`).
- Fixtures are small class-level objects over variables `a..d` with two values each and relations `r`, `s`.
- A hand-written `MockSampleGraphComponentsProvider` (in `test_graph_components.py`) is reused by the other test modules.
- Expected values are written out literally, including probabilities.
- Visual checks are separate runnable scripts.

## 8. Usage in brief

```python
from scripts.relnet.relation_graph import RelationGraphBuilder

b = RelationGraphBuilder(
    variables={'V1': {'h1', 't1'}, 'V2': {'h2', 't2'}, 'V3': {'h3', 't3'}},
    relations={'r1', 'r2'})
b.add_outcome(b.sample_builder().build_single_node('V1', 'h1'), count=2)
b.add_outcome(b.sample_builder().add_relation({('V1', 'h1'), ('V2', 'h2')}, 'r1').build())
theta = b.build()                                   # RelationGraph

evidence = theta.sample_builder().add_relation({('V1', 'h1'), ('V2', 'h2')}, 'r1').build()
cond = theta.conditional_graph(evidence)            # ConditionalGraph
joint = theta.make_joined()                         # requires a factorized network
marg = joint.marginal_variables_probability()       # {variable: {value: p}}
theta.folded_graph().visualize()                    # variable-level picture (pyvis HTML)
```

Directed edge: `builder.add_directed_relation(('A', 'a1'), ('B', 'b1'), 'r')`.

## 9. Weaknesses not to carry over

Found by reading the code; none were executed.

**Correctness and consistency**
- `SampleGraphBuilder.add_relation` and `build_from_edges` do not check that a variable has only one value in an outcome. Only `join_sample` does. An outcome violating the manuscript's condition (5) can be built.
- `SampleGraph.is_subgraph` does the opposite of its docstring: it returns whether *self* is contained in *other*. The callers rely on the actual behaviour.
- Direction is stored in the relation label by variable name, not on the edge; endpoints are unordered. A directed and an undirected relation of the same type are simply different labels. Nothing in conditioning, joining or marginals uses direction.
- The unobserved value is keyed `'u'` in one place and `'unobserved'` in another, and both can collide with a real value of that name.
- `make_joined` asserts a single remaining factor, so it fails on a network whose variables form two or more disconnected groups.
- Errors are raised with `assert`, which is disabled under `python -O`.
- Some messages in `BuilderComponentsProvider` name the mock class (copy-paste).

**Scalability**
- Every query is a linear scan over all outcomes; there is no index by variable or value.
- The model is stored as a list of whole outcome graphs (the manuscript's own Future-work complaint).
- `make_joined` is exponential in the number of variables and builds the entire joint.
- `SampleSetBuilder.join_sample_set` and `join_factors` recurse once per outcome or factor, so large factors risk Python's recursion limit.
- `SampleSet.items()` and `samples()` build a new set on every call, inside loops.

**Structure**
- Core modules import `pyvis`, so the library cannot be imported without a visualization package.
- No packaging or dependency file inside `scripts`; the top-level package is literally named `scripts`.
- No persistence, serialization or logging.
- Vocabulary drifts: sample / outcome, query / evidence, inference graph / conditional graph, joined / full joint, relation graph / relation network.

## 10. Guidance for a new implementation

These are my recommendations, drawn from sections 5 and 9 and from the article comparison in `WORK/ARTICLES_SUMMARY/00 Index and combined recommendations.md`.

**Keep**
- The four-layer split and the value-level / variable-level separation.
- Immutable objects with builders, structural identity, interned components, the provider as model universe.
- Integer counts as the stored state.
- The conditioning rule exactly as coded (subgraph over nodes and edges, or disjoint variables).
- The three kinds of verification, and the existing tests as a behavioural specification.

**Change**
- Enforce one value per variable in every construction path.
- Raise real exception types.
- Use one vocabulary, the manuscript's: outcome, evidence, relation network, conditional network, full joint.
- Move visualization out of the core into an optional module.
- Represent the unobserved value with a dedicated sentinel object.
- Index outcomes by variable and by value.
- Replace `make_joined` as the inference path: sum variables out during elimination to get marginals without the full joint, and support disconnected networks. Keep `make_joined` only as a reference oracle for tests.
- Use iteration in place of deep recursion.
- Decide what direction means and encode it on the edge if it is to affect results.
