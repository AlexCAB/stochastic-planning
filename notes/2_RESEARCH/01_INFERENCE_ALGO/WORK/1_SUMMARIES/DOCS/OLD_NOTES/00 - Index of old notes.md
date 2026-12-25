# Old notes (OneNote exports): index of the summaries

This folder holds English summaries of the five OneNote pages exported to `DOCS\OLD_NOTES`. The notes are in Russian and cover the period from November 2014 to 2023 (the last page refers to material from May 2023). Read in order, they show how a spiking "map" for a learning agent became the probabilistic relation network of the manuscript and then the first planning algorithm on top of it.

## 1. Files

| Summary | Source PDF | Period | Pages | Content in one line |
|---|---|---|---|---|
| `01 - Log 1 - summary.md` | `01- Log 1.pdf` ("Глава 1") | Nov 2014 – mid 2015 | 20 | A map of spiking nodes and trainable "reflections"; reinforcement, coincidence, contexts; the long search for a learning rule ("boiling of the context") |
| `02 - Log 2 - summary.md` | `02 - Log 2.pdf` ("Глава 2") | Jul 2015 – Mar 2016 | 30 | Path laying and local search; knots; the map restated as a Bayesian network; time in nodes; constant construction of memory nodes; first account of planning; study notes and reading list |
| `03 - Log 3 - summary.md` | `03 - Log 3.pdf` ("Глава 3") | Apr 2016 | 6 | Events on a plane of time; deterministic and probabilistic representation; the programme: fold the infinite acyclic graph into a finite cyclic one |
| `04 - PRN - summary.md` | `04 - PRN.pdf` ("Сеть вероятностных отношений (завершено)") | Nov 2016 – 2022 or later | 27 | From probability basics to outcome graphs, relation types, evidence and inference; comparison with Markov and Bayesian networks; article notes; first agent and planning ideas |
| `05 - Stochastic planning - summary.md` | `05 - Stochastic planning.pdf` ("Стохастическое планирование (в работе)") | Jun 2022 – 2023 | 15 | Reflex agent and utility-based planner on the relation network; structure of the map for planning; exploration; local joint distributions; survey of reinforcement learning |

Each summary has the same layout: a header table, an overview with a glossary, the content in the order of the notes with PDF page numbers, the questions left open, and pointers to the later work.

## 2. Conventions and limits

- **"Rejected"** means that the author struck the text through. About 12% of the words in Log 1 and 6% in Log 2 are struck through, usually with the reason written beside; the reasons are kept because they save repeating the same attempts.
- Page numbers are those of the PDF files. Figure, table and formula numbers are the author's.
- The text was extracted from the PDFs in full. Hand-drawn figures and lecture screenshots were sampled, not all viewed, so a figure is described only as far as the text explains it. In `04 - PRN.pdf` and on page 2 of `05 - Stochastic planning.pdf` the mathematical symbols are absent from the text layer; those places were read from rendered page images.
- Statements under "Points of contact" at the end of each summary are added by the summariser and are not in the notes.
- Two lines in the notes (page 20 of `04 - PRN.pdf`, page 11 of `05 - Stochastic planning.pdf`) hold login details for online services. They are not reproduced in the summaries.

## 3. Line of development, 2014 → 2023

1. **Spiking map (Log 1, 2.1–2.6).** Nodes stand for objects, not neurons. Spikes have a height in [0, 1]. A *reflection* is a small perceptron that links a set of property nodes to an object node.
2. **Reinforcement and coincidence (Log 1, 2.7–2.13).** Reward and penalty spread backward over recently active elements; Hebbian coincidence is the base and reinforcement steers it; the *context* is the set of data nodes active in one iteration.
3. **Probabilities appear and are set aside (Log 1, 2.11).** Spikes and weights as probabilities; supporting and excluding evidence combined as P(R)·(1 − P(N)). Verdict at the time: good for computing, poor for learning.
4. **Search instead of gradient (Log 1, 2.14–2.18; Log 2, 2.1–2.5).** Boiling of the context, temporary offsets, Gaussian search, path laying, differential reinforcement, local search. The unsolved obstacle is credit assignment between overlapping patterns.
5. **The turn to Bayesian networks (Log 2, 2.6–2.8).** A *knot* (one activating and several inhibiting reflections) is read as a structured CPD; the map becomes "a modified Bayesian network" computed by inference; context is held by loops.
6. **Time and memory (Log 2, 2.9–2.13).** Indicator nodes and timers; every change of input creates a memory node; old nodes suggest actions; similar nodes are merged.
7. **Planning named (Log 2, 2.14–2.15).** Planning is modelling with actions inhibited; work and planning share one context; emotions as a heuristic.
8. **The cyclic question (Log 2, 2.16–2.17; Log 3).** The world needs cycles; Bayesian mathematics does not allow them; the infinite event graph must be folded by abstraction into a finite cyclic graph that can be unfolded for checking.
9. **Structured outcomes (PRN, 2.2–2.9).** Back to sample spaces: arrows of a Bayesian network are directions of conditioning, not of events; an outcome can be a *graph* of events with typed relations; the model is the collection of such outcomes and inference is selection by an evidence graph.
10. **Formal model and article (PRN, 2.11–2.18).** Relation graph, outcome graph, evidence, inference graph, unobservable value, size of the outcome space; factor product as a join; separation; limits (no guaranteed v-structure, no full joint for an arbitrary network).
11. **Agent and planner on the model (PRN, 2.12, 2.14, 2.17; Stochastic planning).** Utility-weighted choice of actions by "as if" queries; activation of values as context; local joints as predictions; beam-search planner over sequence links; probability of observation kept apart from confidence in action.

## 4. Where to find a topic

| Topic | Summary and section |
|---|---|
| Node, spike, reflection, activity conveyor | 01: 2.1, 2.2, 2.4 |
| Abstraction as loss of links; merging of similar nodes | 01: 2.3; 02: 2.10, 2.14; 05: 2.3, 2.6, 2.9, 2.14 |
| Reinforcement: floating, kinds, backward spread, activation table | 01: 2.7, 2.8, 2.13 |
| Hebbian coincidence combined with reinforcement | 01: 2.9, 2.12, 2.13 |
| Context (definition and later forms) | 01: 2.12; 02: 2.8, 2.14, 2.15; 04: 2.14; 05: 2.2, 2.4, 2.10 |
| Boiling, offsets, consolidation and rollback, Gaussian search | 01: 2.14–2.18 |
| Path laying, differential reinforcement, vectors, local search | 02: 2.1, 2.3–2.5 |
| Inhibition, excluding patterns, XOR, knots | 01: 2.11, 2.12, 2.16; 02: 2.2 |
| Knot or reflection as a CPD; link function | 02: 2.6, 2.7, 2.12, 2.13 |
| Comparison with Bayesian networks | 02: 2.6, 2.7, 2.16; 04: 2.5, 2.9, 2.15 |
| Comparison with Markov networks, factors, Gibbs distribution | 04: 2.8, 2.9, 2.11, 2.15 |
| Comparison with Markov chains, HMM, MDP, decision networks | 01: 2.10; 02: 2.16; 05: 2.4 |
| Why cycles are needed; cyclic probability | 02: 2.16, 2.17; 03: 2.5; 04: 2.3, 2.6 |
| d-separation, Markov property, v-structure | 02: 2.16, 2.17; 04: 2.8, 2.13, 2.15 |
| Time: delays, indicators, timers, events on a time plane, tick nodes | 01: 2.1; 02: 2.10–2.12, 2.19; 03: 2.1; 05: 2.11 |
| Object graph, kinds of relation, "philosophy" | 02: 2.17; 03: 2.3; 04: 2.1, 2.7 |
| Outcome graph, query (evidence) graph, inference graph | 04: 2.6, 2.7, 2.13 |
| Relation types, direction coded in the type | 04: 2.7, 2.13 |
| Incomplete outcomes, unobservable value | 04: 2.13 |
| Size of the outcome space (formula and counts) | 04: 2.13 |
| Join of outcome graphs, local joint distribution | 04: 2.15, 2.17; 05: 2.10, 2.14 |
| Activation function (values as context after inference) | 04: 2.14 |
| Utility: agent, expected utility, aggregation | 04: 2.12; 05: 2.2, 2.5, 2.7, 2.10 |
| Planning: definitions and early ideas | 01: 2.10; 02: 2.9, 2.14; 03: 2.3 |
| Planning: algorithm (options, next step, beam search) | 05: 2.4, 2.5, 2.13 |
| Planning: hierarchy, top-down, goals, plan as outcomes | 04: 2.16; 05: 2.6–2.8 |
| Planner and executor; attention as plan switching | 05: 2.10 |
| Exploration and exploitation; probability against confidence | 05: 2.5, 2.6, 2.9, 2.10 |
| Attention (earlier attempts) | 01: 2.15, 2.17; 02: 2.9 |
| Forgetting | 01: 2.10, 2.16; 05: 2.8, 2.15 |
| Continuous and linear variables | 02: 2.7, 2.11; 04: 2.13; 05: 2.18 |
| Words, language, text | 02: 2.10, 2.17; 05: 2.10, 2.14, 2.15 |
| Internal reinforcement, emotions | 02: 2.4, 2.14, 2.16 |
| Simulation and tests of inference | 02: 2.16, 2.19; 03: 2.4; 04: 2.13, 2.15 |
| Implementations and files named in the notes | 02: 2.8, 2.11; 04: 2.13, 2.15; 05: 2.16 |
| Reading lists | 02: 2.18; 04: 2.10; 05: 2.20 |
| Outline of the article | 04: 2.16, 2.18 |

## 5. How the vocabulary changed

| Idea | Logs 1–2 (2014–16) | PRN (2016–23) | Stochastic planning (2022–23) |
|---|---|---|---|
| The agent's memory | map (карта) | relation graph Θ over a collection of outcome graphs | map = collection of outcomes, later of patterns |
| Unit of knowledge | reflection, then knot (a structured CPD) | outcome graph ω | outcome; track; pattern |
| Element | node (data, action, intermediate; concrete, abstract) | variable with values; value = event | input, output, intermediate node; state and action nodes; step |
| Strength of a connection | link weight in [−1, +1], offsets | count of outcomes containing the relation | probability of observation, confidence of action |
| Signal | spike height, activity | probability after inference | probability, expected utility |
| Kinds of connection | activating, inhibiting; later one kind for all relations | typed relations, direction in the type | abstraction (OR), composition (AND), sequence (THEN) |
| Current situation | context; cloud of activity; nodes with evidence | evidence graph; active values | context = root of the plans |
| Learning | change of weights by reinforcement and coincidence; then construction of memory nodes | adding outcome graphs (counting) | adding observed outcomes, utility stored apart |
| Choice of action | most active action node; "imbalance" of an action's values | MAP query; utility × probability | option with maximal expected utility |
| Training signal | reinforcement e, differential reinforcement Δe | utility coefficient of a node | utility variable or node |

## 6. Recurring examples

- **Cup and teapot** (cup = handle + cylinder; teapot = the same + spout): the test of every learning rule in Logs 1 and 2, because it needs an excluding pattern; reused for queries in the PRN notes.
- **Pacman**: the planned demo throughout (Log 2 tests, PRN demo with a plan layer, simple agent in the planning notes); finally judged too deterministic for a stochastic planner.
- **Clock** (digits in a cycle plus "broken"): the first example of a cyclic probability (PRN 2.3, 2.6, 2.11).
- **Lawn** (rain, grass, neighbour, sprinkler, UFO): the numeric example of the relation network with 23 observations (PRN 2.13).
- **Race of two cars; dice; coins; radar**: probability exercises (PRN 2.2, 2.6, 2.9; Log 2, 2.19).
- **Autopilot** (roads, jams, pedestrians): the planning example that replaces Pacman (Stochastic planning 2.8, 2.10, 2.11).

## 7. Ideas that were tried and dropped

Listed with the place where the reason is given.

| Idea | Why it was dropped | Where |
|---|---|---|
| Fine spike mechanics (charge levels, Gaussian thresholds, weights as distributions) | Too complex; plain weights suffice | 01: 2.1 |
| Output of a reflection in [−1, +1]; inhibition as 1 − ψ | No meaning for activation; counter-example | 01: 2.11 |
| Activation window; top-N as attention | Window falls with penalties; makes the map unstable, context must not depend on attention | 01: 2.15; 02: 2.9 |
| Multiplying reflections for strict AND | Hard to train, abstraction stops working | 01: 2.17 |
| Links crossing zero | Replaced by a new reflection of opposite sign | 01: 2.16 |
| Remembering reinforcement per knot or per pattern | Overlapping patterns spoil each other's values | 02: 2.5 |
| Backpropagation for the map | No gradient with reinforcement only | 02: 2.3 |
| Tabular CPDs; plain weighted-sum CPDs | 2ⁿ parameters; cannot express the timer behaviour | 02: 2.7, 2.12 |
| Transfer function on self-sustaining loops; smooth fading | Timing of actions becomes unpredictable | 02: 2.8 |
| Decreasing probability of the timer | The timer models an event that already happened | 02: 2.19 |
| Dynamic acyclic construction of the activity path; acyclic map | The agent must repeat actions; construction closes cycles anyway | 02: 2.7, 2.17 |
| Folding dynamic Bayesian networks into cycles | Time is linear and infinite | 04: 2.1, 2.10 |
| Adding cycles to a Bayesian network and solving for a stationary distribution | Not consistent with the joint distribution | 04: 2.9, 2.10 |
| Summing ("splicing") outcomes into one graph | Gives wrong probabilities (figure 23) | 04: 2.7 |
| A meaning for the "third dimension" (outcome index) of a variable | None found | 04: 2.11 |
| Directed relations as a primitive | Undirected typed relations; direction in the type | 04: 2.13 |
| v-structure as the basis of d-separation in the relation network | Holds only for balanced counts | 04: 2.15 |
| Full joint for an arbitrary relation network | Not enough information to join all outcomes | 04: 2.17 |
| Plain adding of executed plans as outcomes | The first plan chosen reinforces itself | 05: 2.5 |
| Classes and instances; cyclic outcomes with loops | Instances cannot be ordered into variables; cycles lose counts and need two values of one variable | 05: 2.8, 2.12 |
| Splitting outcomes at crossings; folding cycles with numbered edges | The past is lost; the next node cannot be determined | 05: 2.19 |

## 8. Questions still open at the end of the notes

- A compact representation of the relation network that keeps the structure of outcomes, also for continuous variables (04: section 3).
- General rules of separation in the relation network (04: 2.13, 2.15).
- Local joint distributions: which chains to join, with what weight, how to retract (04: 2.17; 05: 2.10).
- Leaving the stored path at a crossing; probability and utility of a combined branch (05: 2.19).
- Organisation of steps and tracks into variables; whether single-valued pattern nodes settle it (05: 2.10, 2.17).
- Credit assignment for utility: which outcome receives an external reinforcement, where outcomes are cut (05: 2.6, 2.10).
- Aggregation of utility over a plan and over repeated observations (05: 2.5, 2.7, 2.10).
- A concrete exploration rule (05: 2.10).
- Automatic construction of abstraction and composition (05: 2.9, 2.14).
- Representation of time in the relation network (05: 2.11).
- The balance of acting and planning (02: 2.14; 05: 2.9).

## 9. Entry points for the current inference-algorithm work

- The planner as written: 05, sections 2.4, 2.5 and 2.13.
- Chain probabilities as assumptions, with numbers: 05, sections 2.10 and 2.14 (table 22); the stated limit in 04, section 2.17; the splicing counter-example in 04, section 2.7.
- Probability of observation against the agent's own choices: 05, sections 2.5, 2.6 and 2.9.
- Utility on nodes and "as if" queries: 04, section 2.12; expected utility of options: 05, section 2.5; minimum against sum: 05, section 2.7.
- Earliest statements of "thinking as value iteration" and of planning as modelling: 01, section 2.10; 02, sections 2.14 and 2.16 (Bellman equation and decision networks marked for later).
- Reference implementation and test cases for any inference algorithm: 04, sections 2.7, 2.11, 2.13 (lawn example) and 2.15 (example 4).
- The crossing problem as a test case for planners: 05, section 2.19.

## 10. Combined glossary

The summaries use one English term per Russian term throughout. The fuller glossaries are at the start of each summary.

| English | Russian | First defined in |
|---|---|---|
| map | карта | 01 |
| node; data, action, intermediate node | нода; нода-данных, нода-действие, промежуточная нода | 01 |
| reflection | отражение | 01 |
| link | ссылка | 01 |
| spike | спайк | 01 |
| reinforcement, reward, penalty | подкрепление, поощрение, штраф | 01 |
| coincidence of activations | совпадение активаций | 01 |
| pattern, context | паттерн, контекст | 01 |
| boiling of the context | кипение контекста | 01 |
| offset; consolidation, restoration | смещение; закрепление, восстановление | 01 |
| imagination, thinking | воображение, обдумывание | 01 |
| laying a path by activity | прокладывание пути активностью | 02 |
| knot | узел (in Logs 1–2) | 02 |
| differential reinforcement | дельта-подкрепление | 02 |
| concrete / abstract node | конкретная / абстрактная нода | 02 |
| evidence | свидетельство (эвиденс) | 02 |
| cloud of activity; loop | облако активности; петля | 02 |
| indicator node; timer | нода-индикатор; таймер | 02 |
| map constructor; suggester | конструктор карты; подсказчик | 02 |
| event; static object | событие; статический объект | 03 |
| folding | сворачивание | 03 |
| outcome; outcome space | исход; пространство исходов | 04 |
| relation graph; outcome graph; query graph; inference graph | граф-отношений; граф-исход; граф-запрос; граф-вывод | 04 |
| relation; relation type | отношение; тип отношения | 04 |
| unobservable value | ненаблюдаемое значение | 04 |
| join of outcome graphs | объединение граф-исходов | 04 |
| activation of values | активация значений | 04 |
| utility; expected utility | полезность; вероятная полезность | 04, 05 |
| plan; option; step; root | план; вариант плана; шаг; корень плана | 05 |
| planner; executor | планировщик; исполнитель | 05 |
| probability of observation; confidence of action | вероятность наблюдения; уверенность действия | 05 |
| links of abstraction, composition, sequence | связи абстракции, композиции, последовательности | 05 |
| local joint distribution; break | локальное взаимное распределение; разрыв | 05 |
| full outcome; pattern (of the map) | полный исход; паттерн | 05 |

Note: in Logs 1–2 the Russian word "узел" means *knot* (a group of reflections); in the later notes the same word means an ordinary *node* of the graph.
