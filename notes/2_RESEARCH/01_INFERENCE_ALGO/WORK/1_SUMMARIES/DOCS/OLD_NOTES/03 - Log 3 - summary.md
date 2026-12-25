# Old notes 03 — Log 3 ("Глава 3", Chapter 3): summary

| | |
|---|---|
| Source | `DOCS\OLD_NOTES\03 - Log 3.pdf` |
| OneNote page | Section "Журнал" (Log), page "Глава 3" (Chapter 3), created 21 April 2016 |
| Language of the notes | Russian (this summary is in English) |
| Size | 6 PDF pages (pages 5 and 6 nearly empty), about 34,000 characters; figures 2–9 and one lecture screenshot |
| How it was read | Full text extraction with detection of struck-through text. The figures were not viewed; they are described as far as the text explains them |

## 1. Overview

Chapter 3 is one long note and a to-do list. The note was written for the development of a **world emulator** to test inference (see the summary of Log 2, sections 2.16 and 2.19). It defines how a sequence of events can be represented as an **infinite Bayesian network laid out on a plane of time**, in a deterministic and in a probabilistic variant, and then states the main task of the whole project in one sentence: to **fold this infinite acyclic representation into a finite one with cycles**, a directed cyclic graph (DCG) that can be stored, computed, built and trained automatically, and that can be unrolled back into the acyclic form for checking.

This is the shortest of the old notes and the most programmatic. It connects the "map" of Chapters 1 and 2 with the probabilistic relation network of the next notebook page.

Terms used in this chapter:

| Russian | English | Meaning in the notes |
|---|---|---|
| событие реального мира | real-world event | any change of the world that a person can recognise |
| событие, нода | event, node | a node of the event graph |
| зависимость событий | dependence of events | the relation shown by an edge (the word "correlation" was first used and then rejected as too narrow) |
| причинно-следственная связь | cause–effect relation | dependence with a time gap in which removing the earlier event removes the later one |
| плоскость времени, линия настоящего | plane of time, line of the present | the layout of the event graph: past, present, future |
| детерминистическое / вероятностное представление | deterministic / probabilistic representation | the two variants of the model |
| статический объект | static object | an object that exists continuously, as opposed to an event |
| сворачивание | folding | turning the infinite acyclic graph into a finite cyclic one |
| эмуляция | emulation | running the model forward in time, events receiving evidence as they happen |

## 2. Content in the order of the notes

### 2.1 A sequence of events as an infinite Bayesian network (pages 1–2, figures 2–8)

The model is "something like a dynamic (temporal) Bayesian network": events and their dependences as an infinite directed acyclic graph laid out on a plane of time. A similar picture from an AI course used Markov networks, which the author considers not optimal because they do not take the past into account.

**Terms.** A real-world event is any change of the world a person can recognise (the author notes in passing that natural language has several words for it, such as "event", "incident", "accident", because the words also code the type or context of the change). A node of the graph is treated, for convenience, as something apart from the real world. Correlation does not exist for real events; it is a statistical instrument that needs an observer. The term was replaced by "dependence of events", since correlation means linear statistical dependence only. A cause–effect relation is defined by two conditions: a time gap between the events, and the removal of the earlier event (or group) removing the later one; switching on the kettle is the cause of its boiling, certainly in the deterministic representation and with high probability in the probabilistic one.

**Properties of events** after the simplification needed for formal treatment:

- *Events are instantaneous.* A real event with duration is represented by two events, start and end; detail can be increased without limit because time is continuous. In the probabilistic representation two nodes can also stand for "the event happened" and "the event did not happen", when it becomes known for certain either way; a single node without evidence only means that it is not known whether the event happened. Evidence on both nodes shows that the model is inexact and must be refined.
- *Events happen only once.* A future event has not happened; a past event has happened (deterministic). Correction for the probabilistic case: an event that happened is in the past; one that has not happened has no definite position, it has a distribution over time.
- *Events happen only in the present.* The present is an infinitely thin line between past and future. Events receive evidence on this line, at their fixed time in the deterministic case and stochastically, according to their distribution, in the probabilistic case.
- *Events are abstract.* A real event of any complexity can be one node, by choosing a high level of abstraction, or several simple events joined by dependences when detail is needed. Difference from the map noted here: in the map an object of any complexity always has one node, so that the object is present at all levels of abstraction and the agent can think about it at any of them.

**Dependences of events.**

- Deterministic model: the only relation worth an edge is cause and effect, shown by a directed edge. All probabilities are 1.
- Probabilistic model: any probabilistic dependence (causal, correlation, conditional probability). Undirected edges would be natural for events that occur together, but to stay within the apparatus of Bayesian networks the graph must be a DAG; an undirected dependence of two variables is then represented by a third variable, not necessarily real but reasonable to assume, on which both depend (figure 2).
- Dependences "do not matter much" for emulation, but they complete the representation and allow prediction.

**Time.** A plane like an endless sheet of paper divided into past, present and future (figure 3); the line of the present moves over it during emulation.

- Deterministic model: an event is a point; it happens when the line of the present crosses it (figure 4).
- Probabilistic model: an event is an infinite curve, a probability distribution over time, usually normal with its peak at the most probable time, with integral 1 (figure 5). There is no fixed moment at which it will happen; once it happens it is in the past. The deterministic model is the limit in which every curve is an infinitely narrow, infinitely high peak (figure 6). Since the curves are infinite, an event may in principle happen at any time; even a cause after its effect is possible, though unlikely. Figure 7 walks through that case: when the effect receives evidence, the probability of the cause rises at its own proper time, which is already past, and so falls at the present, and the cause will most probably never happen. The author calls this normal for probabilistic modelling: the model is not exact enough (a model that took all facts into account would be deterministic), and people make the same kind of error when they expect one event and another occurs.
- To stay within Bayesian networks, the dependence of an event on time is represented by a separate continuous random variable "time", always under evidence and linked to every event (one such node suffices); each event keeps its own distribution in its CPD (figure 8).

### 2.2 Deterministic (concrete) and probabilistic (abstract) representation (pages 2–3, figure 9)

- **Deterministic representation.** Contains only events that will happen, are happening or have happened; none that may or may not happen. It can be written as a special case of the probabilistic one, although it does not need probabilities. It has little practical use, because it is extremely hard to build, possible only for very simple worlds, and still harder to emulate. It is described as what the probabilistic representation becomes under complete refinement.
- **Probabilistic representation** is an *abstraction* of the deterministic one: it reflects fewer events of the real world than there are. The less detail, the higher the level of abstraction and the more compact the model. The price is that events become less predictable in time. Example: with all factors included (initial temperature of the water, heating power, heat losses) the moment the kettle boils is known exactly; when some factors are removed, the modelled time deviates from the real one, more so the more abstract the model. Probability theory is the convenient way to express these deviations, which is why the representation is called probabilistic. The distributions are narrower and higher the lower the level of abstraction, and "smear out" as abstraction grows.
- The probabilistic event graph contains events that *may* happen (with a distribution over time), events that have happened (received evidence in emulation) and events that are happening. Two ways to draw it (figure 9): by the median of each event's distribution, which keeps the order of dependences readable but can put an event that already happened in the future; or by the actual time of occurrence, which is correct relative to the present but hides what depends on what.

### 2.3 How this representation relates to the map (page 3)

- The event graph reflects only events. Objects that are not events are called **static objects**: a kettle is a static object ("it cannot happen"), the boiling of the kettle is an event. Static objects are reflected only indirectly, through the events that happen to them.
- The map differs in an essential way: it is a **stationary** reflection of the world, its objects are not placed on the plane of time, and there is no real difference in it between events and static objects. Nodes of the map resemble the events of this note from the moment they are constructed (in the present) until they are merged into a stationary object and lose their tie to absolute time.
- While the map works, the incoming information and the planning or modelling do produce an event graph, but one without a future: even a constructed plan has, from this point of view, already happened, and executing it is a new sequence of events. This event graph is then **folded** into the stationary representation by merging similar nodes (the kettle seen once is like an event in the past; at the next appearance the old and the new node are merged into "kettle", a static object). The folded version is what is used for choosing actions, planning and modelling.
- Therefore the models of this note are regarded as a necessary stage in developing the map. Idea noted for later: *unfolding* such a model may serve as the implementation of prediction in planning and modelling; event nodes can be seen as a subset of the nodes of the map.

### 2.4 Short notes (page 3)

- The author remarks that models reached empirically earlier (the object model of the world, events as a graph from past to future, abstraction as the removal of some objects) now fit together and map onto existing mathematics (probability theory and Bayesian networks).
- Practical limits of both representations. The deterministic one can be built only for very simple worlds and short intervals. The probabilistic one is also hard to build, and being inexact it drifts out of step with the real world, so it too is limited to short intervals. Neither can be learned from data and then used to predict, because they use absolute time: building the full graph inside the described world would mean knowing its future. A graph can be built "from outside" the world, by hand, or in retrospect from data, but then all its events have already happened and it is only descriptive.
- Still, the representations matter as stages toward the map, "which should turn out a fuller and more useful model".
- **Framework for modelling a world,** two stages: (1) an *emulator* that runs a hand-built probabilistic event graph; (2) a *generator* that produces such a graph from another model, namely the one planned as the main model (with random variables, cycles and so on).

### 2.5 Addition: the representation with cyclic links (page 4)

This is the central passage of the chapter.

- **The main task** is to fold the infinite DAG representation into a finite one that fits in memory, can be computed, and can be built and trained automatically.
- Many real events are very similar although in fact different. Abstracting from the small differences, they are the same event recurring with some period: a cyclic event. Example: the minute hand of a mechanical clock passes the vertical position every hour, each pass slightly different because of inaccuracy and wear.
- In the models above, cyclic events are an infinite sequence of nodes tied to different absolute times. This is impractical: it cannot be stored, and it cannot be built forward for prediction, only in retrospect.
- **Idea:** represent cyclic events by cyclic constructions of a **directed cyclic graph (DCG)**, including self-loops for the repetition of a single event. Such a graph would be easy to build, train and use for prediction. The obstacle: the mathematics of Bayesian networks does not work for a DCG, and a new mathematical model has to be developed.
- The usual way round is to build a DAG dynamically (for example from a heuristic model, which the author plans to do in the generator project) and then apply DAG algorithms. **The author's stated goal is different: a DCG model that can be worked with directly, without the cost of conversion to a DAG.** The DCG model must nevertheless be able to unfold completely into a DAG representation, which is essential for checking correctness by comparing inference results.
- Natural neural networks are an existing implementation of a model with a DCG, but copying them is called unproductive: the principles have to be understood first, otherwise it is "like trying to learn to fly by making wings of feathers".
- Folding the DAG model by giving up some principles:
  - *Deterministic model.* Drop "events happen only once", keep "events are instantaneous", and add cyclic links such as loops. The time functions keep their shape but get more than one peak. This works because links are not needed for emulating a deterministic model. It applies only where the events of the sequence are indistinguishable or the differences are negligible: very simple virtual worlds, or precisely recurring real events over limited intervals.
  - *Probabilistic model.* Much harder. It can be pictured (by stretching the peaks) as a stationary distribution, but how to emulate it is unclear: instantaneous events could occur infinitely often inside a stretched time function, and for non-instantaneous ones the beginning and end are undefined. Proposed first step: build a **static representation with cyclic links**, an instantaneous slice of time.
  - Ideas marked for emulation: let the node receive evidence continually, with values drawn from its current distribution (compared with neurons that fire all the time with a variable rate; here the rate is fixed and the values vary). Distributions are corrected for the nodes that did not receive evidence in an iteration and recomputed from the changes of their neighbours. Evidence values "dance around the true value of the node", so a definite value (for example for an action node) is obtained by averaging or smoothing several of them.
  - Open problem for the map: how to make activity relative (to the activity of other nodes) and not absolute; the earlier scheme with a threshold and advancing activity is not liked, and a linear form is wanted.

### 2.6 To-do list and fragments (pages 4–6)

- Framework for modelling probabilities: go through a statistics course before experiments; read about "cyclic probability"; then develop.
- Inference algorithm for the map: more reading and lectures on sampling, its application to cyclic networks and its local application; study the library named "Scala-baye" as a possible base for (simplified) computation of the map and for comparing algorithms.
- Reflex algorithm: implementation in Scala; rewrite the note on the algorithm in the light of planning and modelling.
- Read about dynamic Bayesian networks and write a comparison with the algorithm under development (useful for the article).
- Continue the converter and the pacman example; check the ideas by building a map by hand with indicator nodes.
- Struck out: suppression of looped nodes after activation by an event.
- Fragment: the fall of activity with time can be read as the fall of the probability that an object is still in the state in which it was observed; the system should learn after what time objects change state. The page breaks off in the middle of a sentence, and the heading "Check on the pacman example" has no text.

## 3. Questions left open

- A mathematical model for probabilities on a directed cyclic graph, and the meaning of "cyclic probability".
- Emulation of a probabilistic model with cycles (how often events occur, how distributions are corrected while evidence keeps arriving).
- Relative instead of absolute activity in the map.
- How the folding by merging similar nodes is carried out and when a node loses its tie to absolute time.

## 4. Points of contact with the later work

These are pointers for reuse, not claims made in the notes.

- **The research programme of the manuscript is stated here**: a cyclic directed probabilistic model that can be used directly and that unfolds into an acyclic one for verification. `04 - PRN` is the next notebook page and carries this out.
- **Probabilistic = abstract.** The argument that a probabilistic model is a deterministic model with facts removed, and that the width of a distribution measures the level of abstraction, is a compact justification for using probabilities in an agent's model of the world.
- **Unfolding as prediction.** The remark that unrolling the folded model could implement prediction for planning is close to the current inference-algorithm ideas (T1, T2), in which a plan is obtained by inference over the cyclic model unrolled in time.
- **Time as an observed variable** linked to every event (2.1) and "a plan, once built, has already happened" (2.3) are two modelling choices worth keeping in mind when time and horizons are added to the planner.
- **Emulator and generator** (2.4) describe the test method: a hand-built or generated acyclic event graph as ground truth for inference on the cyclic model.
