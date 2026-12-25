# Old notes 01 — Log 1 ("Глава 1", Chapter 1): summary

| | |
|---|---|
| Source | `DOCS\OLD_NOTES\01- Log 1.pdf` |
| OneNote page | Section "Журнал" (Log), page "Глава 1" (Chapter 1), created 8 November 2014 |
| Language of the notes | Russian (this summary is in English; Russian terms are given once in the glossary) |
| Size | 20 PDF pages, about 156,000 characters; figures and tables numbered up to 60 |
| How it was read | Full text extraction with detection of struck-through text (about 12% of the words). Figures were sampled, not all viewed, so a figure is described only where the text explains it |

## 1. Overview

Chapter 1 is a working log, written from late 2014 into 2015, of the design of a learning agent built as a **map**: a graph of nodes that pass **spikes** of variable height, with **reflections** as the trainable elements between nodes. The map carries activity from data nodes (sensors, recognised objects) to action nodes and is trained by reward and penalty. The notes are a sequence of ideas, objections and replacements. Much of the text is later struck through by the author, usually with the reason written next to it.

The line of development in this chapter:

1. **Spiking node model** (pages 1–3): charge, levels, delays, fatigue. Most of the fine mechanics are dropped in favour of a spike of height in [0, 1] and one comparison with a threshold.
2. **Two-element structure** (pages 2–4): intermediate nodes (explicit or implicit) and reflections, each reflection being a small perceptron that takes spikes from several nodes and activates one node. Computation runs in ticks along an "activity conveyor".
3. **Reinforcement** (pages 5–9): reinforcement as a "floating" value that spreads backward over recently active elements with attenuation; kinds of reinforcement; the common-node problem; learning by coincidence of activations versus learning by reinforcement.
4. **Probabilistic reading** (pages 10–11): spikes and weights as probabilities, the total-probability formula for a reflection, P(I) = P(R)·(1 − P(N)) for supporting and excluding evidence. Verdict at this point: good for computing, poor for learning.
5. **Patterns and contexts** (pages 11–13): the context as the set of data nodes active in one iteration; sub-patterns, each with its own reflection; competition between reflections; a combined coincidence-plus-reinforcement rule fed from an activation table.
6. **"Boiling of the context"** (pages 13–20): a trial-and-error search over which nodes enter the next context, driven by penalties and fixed by rewards, implemented with temporary offsets of weights that are consolidated or rolled back. The chapter ends in the middle of this work, with a Gaussian search over offsets and a dry run on the cup and teapot example.

State at the end of the chapter: the structure (nodes, reflections, contexts) is stable; the learning rule is not. The running example is "cup = {handle, cylinder}, teapot = {handle, cylinder, spout}", which requires an excluding (inhibiting) pattern and is the test every learning variant has to pass.

### Glossary (Russian term → English term used here)

| Russian | English | Meaning in the notes |
|---|---|---|
| карта | map | the whole graph of nodes and reflections; the agent's memory |
| нода | node | element that receives activity and emits a spike |
| промежуточная нода | intermediate node | ordinary node of the map |
| явная / неявная (скрытая) нода | explicit / implicit (hidden) node | node that stands for something / pure construction node |
| нода-данных, нода-действие | data node, action node | input node (sensor, recognised object) / node that triggers a real action |
| отражение | reflection | trainable element joining several source nodes to one target node; holds the link weights (a perceptron) |
| ссылка | link | weighted connection from a node to a reflection |
| спайк | spike | a signal with height ("power") in [0, 1] |
| тик | tick | one step of the system counter |
| конвейер активности | activity conveyor | the per-tick pipeline: spikes → reflections → nodes → new spikes |
| подкрепление, поощрение, штраф | reinforcement, reward, penalty | training signal and its two signs |
| плавающее подкрепление | floating reinforcement | reinforcement kept as a variable that spreads over recently active elements |
| совпадение активаций | coincidence of activations | Hebbian-style learning signal |
| паттерн, суб-паттерн | pattern, sub-pattern | set of property nodes that a reflection links to an object node |
| контекст | context | set of data nodes active in the current iteration of the main loop |
| кипение контекста | boiling of the context | penalty-driven random variation of the set of nodes entering the next context |
| смещение (сдвиг) | offset (shift) | temporary copy or displacement of a weight, tested before consolidation |
| закрепление, восстановление | consolidation, restoration | offsets copied into weights / weights copied back into offsets |
| дообучение | fine-tuning | slow Hebbian correction of weights on reward |
| воображение, петля воображения | imagination, imagination loop | activity fed back as input without real action; the basis of "thinking" |
| обдумывание | thinking | repeated internal computation over the map |
| важность | importance | value of a node used to scale its output spike or its learning |
| тормозящее / активирующее отражение | inhibiting / activating reflection | reflection with negative / positive effect on its node |

## 2. Content in the order of the notes

Page numbers are those of the PDF. "Rejected" marks text the author struck through; where the author wrote a reason next to it, the reason is given.

### 2.1 Opening list of thoughts (pages 1–3)

A loose list of design thoughts for a map of spiking nodes. Grouped by subject:

**Purpose and principles**

- Fix a consistent set of terms.
- Build links that express cause and effect, in the manner of conditioned reflexes: if event A is followed by event B, which triggers action X, then A is linked to B and X so that they activate on A. Repetition of the sequence strengthens the links; absence of repetition weakens them.
- "Objectness" of the map (объектность карты): nodes stand for objects of the real world and are not an imitation of neurons.
- Two families of algorithms must be kept apart: those that construct and destroy patterns (nodes and links; they change the structure of the map) and those that learn or adapt (they change parameters of nodes and links, not structure).
- Many weak, short-lived nodes and links are generated all the time; learning makes some of them strong, the rest are destroyed.
- Growth in complexity: a short link (a sight linked directly to an action) that starts to be penalised after the world changes should be destroyed and replaced by a longer construction that fits the new world. How to do this is left open.
- The system should minimise the activity of the map, for example by slowly lowering all link weights ("slow forgetting"), so that one signal cannot activate the whole map.
- The map must avoid loops in which spikes circulate for ever. Proposed means: node "fatigue", penalties for activity without result, and construction rules that favour straight paths.

**Node and spike model**

- For simplicity all nodes accumulate charge. A node may have several activity levels (charge below 0.2 drains fast, above 0.5 drains slowly, above 0.8 activates). The node model must tune all its coefficients automatically: weights, times and levels.
- Signal strength is encoded as the height ("power") of a spike in [0, 1] and not as a frequency. Sources emit at a fixed rate tied to a system counter. The activation threshold then has to be adjustable, "pumping" by many spikes is not needed, and one comparison decides activation. Event nodes (for example "collision") emit one spike, not a series.
- Spike height is not preserved along a path. Explicit nodes emit a spike whose height depends on the importance of the node, so that an important node reached by a weak spike still drives the part of the map that depends on it.
- Per-link delay: an arriving spike, multiplied by the weight, stays active on the link for a while; if a spike on another link arrives in that time and the sum is sufficient, the node activates. The purpose is asynchronous processing along chains of different length. Delaying both the leading and the trailing edge could give a "sense of time". Delays could be tuned with a Gaussian distribution per edge: on reward the distribution narrows if the delay hit its peak, or the peak moves toward the delay used; on penalty it widens, up to uniform. Parameters should change a little on confirmation and a lot on penalty, so that the agent adapts quickly to a changed world.
- A temporal attention window ("now"), alongside attention to objects.

**Learning of link weights**

- New links get random weights within bounds, so that connected nodes activate in a random order, which acts as a search. A heuristic for the initial weights would be better.
- Path consolidation: when a spike at a node activates a neighbour, the links to activated neighbours are strengthened a little and the links to the others weakened a little, not below zero. If no neighbour activates, a new node is created.
- A penalty taken from a link is redistributed to the other links that did not lead to activation; this gives relearning.
- If a spike passes a link and the target is neither activated nor (for a negative link) inhibited, the weight is pulled slightly toward 0.
- Final rule after several rejected variants: on reinforcement only the links that were active are changed. Reward strengthens them (positive links become more positive, inhibiting links more negative), penalty weakens them and can drive them negative. Weights of inactive links are not changed, because it is unknown whether they had anything to do with the events that led to the reinforcement.
- The size of the reward or penalty must be taken into account.

**Open problems listed here**

- A balancing rule for a node activated by the sum of two spikes, so that the weights do not grow until one spike is enough.
- A node that has a correct and an obsolete activating link at the same time: penalising the obsolete one also damages the correct one.
- What height the output spike should have when a reflection is activated by two or more input spikes. Possible structures: a single layer of reflections between data nodes, or two layers, the first sensitive to spike height and the second to logic and timing only.
- A tuning algorithm that ignores noise yet adapts quickly; PID control is named as a candidate.

**Rejected in this list**

- Strengthening all links when no neighbour activates (replaced by creating a node).
- A usage counter per link for deleting rarely used links (replaced by deleting whole reflections).
- A Gaussian activation threshold centred on the most frequent spike height, and a "window of spike strength" in which a link passes only spikes of a certain height. Reason given: spike height stands for the probability of recognition, so a reflection must respond more strongly to a stronger spike; also too complex.
- Link weights as Gaussian distributions. Reason: too complex, plain weights work well enough.
- The assumption that spike height is unchanged along a path.
- Several more elaborate reward and penalty rules (labelled "overthinking" by the author).

### 2.2 Structure and construction of the map (pages 2–3, figures 5 and 9)

This is the first full statement of the structure used in the rest of the chapter.

- The map carries activity (spikes) from data nodes to action nodes. An "imagination loop" is to be added later.
- Two kinds of element:
  - **Intermediate nodes** (промежуточные ноды). Explicit ones stand for something, for example data nodes; implicit ones are plain construction nodes. An intermediate node may have any number of incoming links from reflections, combined by OR, and any number of outgoing links to reflections. Intermediate nodes are never linked to each other directly. When activated, by a link or from outside, a node emits a spike whose height is computed from its importance, the global state of the agent ("emotions") and similar factors.
  - **Reflections** (отражения; the author notes the name should be changed). A reflection has several inputs and one output, all connected to intermediate nodes. It is the link between a set of nodes and one node.
- In the older terminology of the author, an intermediate node is at once a "growth node" (нода роста, a source) and a "magnet node" (магнитная нода, a target), and reflections are the "inserted constructions". The intermediate nodes are the skeleton on which reflections grow.
- Explicit intermediate nodes are reflections of real-world objects, of two types: *real* (concrete) nodes, built from sensor data and activated only from outside, with no incoming links; and *abstract* nodes, built by algorithms such as generalisation and activated only from inside.
- An object is represented by one abstract node plus the real or abstract nodes of its properties, joined by a reflection (figure 9: spout, lid, handle → teapot). This replaces the earlier scheme in which a real data node had incoming links so that the agent could both "see" and "recall" it.
- Because a reflection can take inputs from real and abstract nodes together, the same set of real nodes can be recognised as different objects in different contexts, the context being the set of active abstract nodes.
- Growth: the map starts from a hand-built base set of nodes (for example motor nodes) and grows upward layer by layer; new reflections connect new nodes to older ones top-down, like a tree. Spikes run from real nodes (leaves) through reflections, abstract and hidden nodes (branches) to motor nodes (roots). Reflections that conduct in the opposite direction should be added reluctantly or not at all, to avoid loops. The author compares the arrangement to an Elman network.
- An implicit intermediate node is created when a new reflection has no suitable node for its output; it "dangles" until something connects to it. How to compute the importance of such a node is open. Simply relaying the incoming spike was rejected, because spike heights change during learning.
- Covering every combination of real nodes with a reflection was rejected in favour of heuristics, and reflections should follow cause and effect. The author notes that the construction rules need substantial work.

### 2.3 Abstraction by reducing the links of a reflection (page 3)

- Rejected "2/3 AND" idea: a reflection works as AND and activates when two thirds of its activating links are active. New links get roughly equal, slightly random weights that sum to 1.5 times the activation weight. Learning suppresses links that do not matter for recognising the object and strengthens those that do, which is a mechanism of abstraction. It was replaced by reflections without an activation function, which output a linear value corresponding to the probability that the object is recognised from its properties.
- Another mechanism of abstraction: create a reflection for a subset of active nodes whose weights were not enough to activate any existing reflection (figure 6: C and D active, reflections 2 and 3 not activated, so reflection 4: (C, D) ⇒ ? is created).

### 2.4 "Micro neural network": the map as an array of perceptrons (pages 3–4, figure 7)

- Reading list: radial basis function networks (Gaussian weights), the perceptron, the error-correction rule ("weights do not change while the neuron works correctly"), Kohonen networks (winner takes all, used when selecting among activated intermediate nodes), neural gas (changing topology).
- The mechanism creates associations between objects in space and time. If the agent sees α and β together and then γ, the reflection (α, β) ⇒ γ is built, and the next time α and β are active the agent recalls, that is predicts, γ.
- The map is an array of simplified perceptrons: growth nodes are the S layer, reflections the A layer, magnet nodes the R layer. Implicit nodes can make it resemble a multilayer perceptron, which should be avoided because hidden nodes are hard to train and control.
- Short-term and long-term memory: many perceptrons are created and destroyed (short-term); some are consolidated (long-term). A construction must be unstable without reinforcement and more stable the more it is reinforced.
- **Time and the activity conveyor** (конвейер активности). Time is discrete, in equal ticks counted by a system counter that all delays use. Each tick: (0) take the intermediate nodes active from the previous tick; (1) construct perceptrons; (2) compute reflections; (3) compute intermediate nodes; (4) apply the learning algorithms; (5) select, by importance, the active set for the next tick; (6) repeat.
- **Construction.** In the simplest form the system adds one reflection per magnet node, with links from all intermediate nodes that were active in the previous tick (figure 7). Magnet nodes are the nodes activated in the current tick and growth nodes those activated earlier, because cause precedes effect; the author first had this the other way round and corrected it. An existing reflection is reinforced, not duplicated. Links start with zero or context-dependent weights. Later refinements: reflections over subsets, constructions of several reflections, heuristics for the choice of nodes, for example treating the most frequently activated nodes as the "core of the context" and attaching new reflections to them first.
- A perceptron that is not reactivated within some time is deleted. One that is reinforced has its weights and timing adjusted so that it keeps the smallest sufficient set of properties that identifies the object.
- A forgetting mechanism deletes unused nodes and links to save memory.
- Open: how to decide which activated nodes act as growth nodes and which as magnet nodes.

### 2.5 Importance of a node from its incoming links (page 4)

- The incoming links of an intermediate node get weights. The node's importance is the largest weighted incoming spike (a sum was rejected because spikes do not arrive together). A more important node is more likely to enter the set of active nodes. Importance thereby depends on the context from which the spike came.
- Reflections can output spikes of variable height, higher when the object is recognised more exactly.
- Training: if a node is activated and enters the next context its importance grows, otherwise it falls slightly. Abstract nodes that never get attention fade and are deleted with their reflections. The author calls this a weak form of forgetting.

### 2.6 A worked pattern: recognising three objects (pages 4–5, figure 6)

Objects α = {A, B}, β = {A, B, C}, γ = {A, B, C, D} over growth nodes A to D, with magnet nodes X, Y, Z. One object and its magnet node are active per iteration. General rules:

1. If active growth nodes and an active magnet node have no reflection that connects them, one is constructed.
2. If a reflection activates and its magnet node does not, the active links of the reflection are penalised; if the magnet node activates, they are rewarded. In a real system the magnet node is expected within a set time after the reflection.
3. If only part of the links of a reflection were active and it did not activate, while another reflection did, the links the two share are penalised in the first. This makes reflections sensitive to what distinguishes them.
4. Growth nodes that are active together must have the full set of links.

The notes then trace how these rules teach α ⇒ X, β ⇒ Y, γ ⇒ Z, including the appearance of an inhibiting link from C to the reflection for α.

### 2.7 Reinforcement as a floating variable, and other notes (pages 5–7, figures 22, 26, 31)

- **Path laying by activity** needs no special tracking of unattached reflections: a node that activates often enough will be connected by the construction algorithm anyway, and unattached reflections can simply be deleted.
- Gaussian noise added to generated spikes should make the system more "mobile" and help adaptation. A later note that random changes of reflection weights are unnecessary was struck through and replaced by "they are needed".
- **Floating reinforcement** (плавающее подкрепление, "the third learning algorithm"). Reinforcement is one variable that floats around zero. Positive and negative events push it up or down; without events it decays to zero non-linearly. While it is non-zero, every activation of a node or reflection recomputes link weights: strengthened when the variable is positive, weakened when negative. Worked example (figure 22): the nodes "View1" and "Hunger" drive a reflection to the action "Forward"; a collision makes the variable negative, the reflection weakens and stops activating; the construction algorithm builds a second reflection to "Turn", which is strengthened once the variable recovers.
  - The author's own assessment: this implements emotions more than a reinforcement subsystem. It reinforces activity that happened *after* the reinforcement arrived, which may be unrelated to its cause, so a mechanism that propagates reinforcement backward is needed. Several such variables with different triggers and decay rates could model emotions.
  - "Bending" the floating reinforcement (figure 26): feed the learning function the change of the variable, smoothed by a moving average, not its value. A reflection then receives more reinforcement signals than the agent as a whole. The effect on the falling edge should be smaller than on the rising edge; it works as extra consolidation of the behaviour that ended a series of penalties. The author compares this to neurotransmitter levels that rise and fall smoothly.
- **Extending a reflection with new links** when a variant of an object appears (teapot, electric kettle) was rejected: extending breaks a trained reflection and the extended one is probably wrong. A new reflection is created and competes with the old one.
- **Short-term suppression of node importance.** After a penalty the intermediate nodes that were most active are suppressed for a while so that less active ones get a chance; importance recovers later. This gives a fast change of behaviour, as opposed to the slow learning of reflections, and can implement switching of context. The same can be done as short-term boosting. Analogy noted: LTP and LTD.
- **External and internal reinforcement.** External reinforcement is rare; during "thinking" (обдумывание, internal simulation of real events) the map needs frequent reinforcement. Internal reinforcement simulates external reinforcement so that patterns built without interacting with the world are still adequate. A simple implementation: two base nodes "good" and "bad", to which patterns are linked when external reinforcement arrives (driving forward into a wall links "forward in this square" to "bad"); during thinking the link from the pattern to the action is then suppressed. External reinforcement has priority.
- **Short cyclic constructions are harmful.** Pairs of nodes that keep each other active cause the agent to hang and waste computation; attention should be directed outward. They should be detected and suppressed. Long cycles are less dangerous because outside events break them. Options considered: forbid cycles entirely and implement cyclic behaviour through imagination; or keep cyclic links for specific associations (teapot ↔ cup) and use imagination for general ones.
- **Gluing abstract nodes.** Two abstract nodes joined by a reflection with no alternative, so that one always follows the other, probably stand for one object and can be merged. This also collapses closed chains of such nodes into one node, which is deleted if it has no other links.
- **Backward learning.** Reinforcement can be applied not only to the nodes active now but also to nodes active some steps earlier, with attenuation.
- **Computing reinforcement in a real system.** Two algorithms are separated: *coincidence of activations*, computed right after an activation using remembered reinforcement, and *reinforcement*, computed when reinforcement arrives and spread with attenuation over recently active nodes. For this each reflection must keep its last (better: average) incoming and outgoing spikes. If the intermediate node behind a reflection did not pass selection, the reflection gets no reinforcement but coincidence is still computed.
- **Importance of an intermediate node** is learned by the same two algorithms: the link from a reflection is strengthened when link and node activate together and weakened otherwise (no weakening when the node activates without the link, since nodes combine inputs by OR while reflections combine by AND).
- **Detecting links to delete** (figure 31). A reinforcement variable of a link that averages rewards and penalties hovers around zero and cannot signal uselessness. The idea is the opposite: let the variable run to one of its extremes on even a small imbalance of rewards and penalties. If coincidences are rewarded, the weight grows to its maximum and the behaviour is fixed. If they are penalised, the weight moves the other way until the link changes role (an activating link becomes inhibiting); continued penalty would make it oscillate, but the whole chain is being penalised too, the chain is suppressed, and the weight falls to zero. A high reinforcement variable together with a low weight marks a link for deletion.

### 2.8 The common-node problem and kinds of reinforcement (pages 7–8, figures 27, 28, 39)

- **Problem of the common node** (figure 28): a pattern β {A, B, C} activates at full strength when only γ {C} is active. Abstraction has gone wrong: {A} and {C} are recognised where {A, B} and {B, C} were meant. Tasks listed: collect all required features of the map from the notes; make abstraction safe; suppression of links should depend first on how often they are active, not on reinforcement; work out additional inhibiting links (a full perceptron); consider plain summation with normalisation in place of separate treatment of activating and inhibiting links.
- **Two kinds of reinforcement.** *Impulse* reinforcement comes from external and internal events. *Constant* reinforcement is the mood variables. Only impulses may affect the learning of reflections, because reflections recognise objects: a teapot must not stop being a teapot because the agent is in a bad mood. Both kinds affect intermediate nodes: impulses suppress or boost their activity briefly (a "shock"), moods set their level of activity and switch large constructions, that is whole modes of behaviour.
- **Activation and reinforcement are asynchronous.** The usual order is: inputs activate, activity spreads to outputs, reinforcement arrives. But reinforcement can arrive with no action, be absent after an action, or come after several unrelated activations. The system should bring as many cases as possible to the standard order by activating inputs at every tick and by generating enough internal reinforcement. Reinforcement must not be tied rigidly to activity: its sign and size are unknown before it arrives, and the delay naturally determines how many nodes it covers.
- **Three reinforcement signals** (figure 39), all produced by a reinforcement subsystem from external and internal events:
  - *Emotions*: variables that stay roughly constant over longer periods and switch large constructions (fear, interest). Each intermediate node has a sensitivity in [−1, +1] to each emotion, applied at every activation.
  - *Impulses of suppression or activation of intermediate nodes*: arrive after external actions and briefly lower or raise node activity (a robot vacuum cleaner hits a wall; the nodes active before are suppressed, others that know how to get out become active). Each node needs, per impulse type, a sensitivity in [−1, +1] and the time of the last impulse. Variants: suppress the node's active incoming links instead of the node, so that it can still be reached from another context; weaken a link that is often active while its node fails to activate, and delete the reflection at weight 0. Nodes should be penalised in proportion to their activity, and activation should have a random component, so that of two equally active nodes one "sinks" and the other "rises".
  - *Impulses for learning reflections*: control how reflections learn to recognise objects from their patterns. How to generate them is the open subject of this part of the notes.
- Incoming reinforcement always refers to past activity, so the system has to remember past activity. Reinforcement serves two processes, control of behaviour and recognition of objects, in different ways.

### 2.9 Learning reflections: coincidence, reinforcement, and the teapot example (pages 8–9, figures 40, 41)

- **Task of reflection learning**: given reflections and links already built, with wrong (for example zero) weights, set the weights from the frequency of coinciding activations and from reinforcement, so that the reflection gives a high spike when the nodes of the object's significant properties are active.
- **Coincidence alone** tends to run to extremes: weights always grow while links and reflection activate together, even if the result earns penalties. Reinforcing only intermediate nodes and learning reflections by coincidence only was rejected: after a penalty nothing activates, so nothing is learned.
- **Non-selective reinforcement, the teapot example** (figure 40). The agent learns the word "teapot" for visual features A, B, C (reflection 1 to node X), then learns that the teapot can be touched (reflection 2 from "touch" D and X to the action sequence Y). When it touches a hot teapot, all active nodes (A, B, C, D, X, Y) are penalised, so it would also forget the teapot. The author argues it still works: the nodes keep activating, only more weakly; a new reflection 3 links X and D to "do not touch" Z; Y and Z are mutually exclusive and the weaker Y loses. Reflection 1 recovers, reflection 2 should be destroyed and replaced by a choice construction (how is not yet clear). Conclusions: keep the reinforcement subsystem as it is for now; learning impulses for reflections should on the whole coincide with suppression impulses for nodes; construction and destruction algorithms matter most and need the most work.
- A further remedy: a per-node sensitivity to suppression and activation impulses, small for object nodes ("teapot") and large for action nodes ("touch"), possibly negative. It can be learned from the strength and frequency of impulses a node receives; object nodes activate earlier than actions and so receive weaker impulses.
- **What coincidence learning is for**: finding the subset of links that characterises the object. A moving average of coincidences (1 on coincidence, 0 otherwise) is the simplest weight, but it cannot separate important links: two links active in turn both end near 0.5 (figure 41). Small weights are wrong in principle: a reflection stands for one object in one context and, when well trained, should give a spike of maximum height in that context. Spike height also expresses how well trained the reflection is and therefore how confident the agent is. A reflection should split its links into significant ones (maximum weight) and insignificant ones (minimum weight). Both frequency and strength of activation must count.
- Raising the weight of links that carry high spikes, as a form of path laying, was rejected: a wrong link from a strongly active node would recover after every penalty and never be deleted. On a non-coincidence the weight must fall whatever the spike height. The conflict with Hebb's rule is resolved in the later "balancing algorithm with composition of reflections", where whole reflections are suppressed and deleted, not single links.
- **Inhibiting links are part of an object's pattern** (for a cup, the spout of a teapot is an inhibiting property) and are strengthened on coincidence like the others.
- **No new links for existing reflections.** Adding links breaks the abstraction (the reflection for {A, B, C} would respond more weakly once a link from D is added) and complicates the algorithms. New reflections are created instead, which also implements the remembering of events. Exception by a separate algorithm: when two reflections point to the same node and one is a subset of the other, they are merged gradually, by suppressing the links of the less active one. Adding inhibiting links to penalised reflections was first planned as an exception and then struck out: new reflections that include old and new links do the same.

### 2.10 Forgetting, and notes prompted by an AI course (pages 9–10, figure 42)

- **Forgetting, or garbage collection.** Each node stores the time of its last activation. Before the next computation, link weights are lowered by an amount that grows with the time since then; a link at weight zero is deleted, and a node with no links left is deleted. A periodic pass removes whatever has not been used for a long time.
- **Notes prompted by an AI course** (they connect the map to standard planning terms):
  - What the course calls a *state* is here "the set of active data nodes".
  - Backward spreading of reinforcement with attenuation resembles what planning agents do, except that planners compute forward from the current state to an end state and propagate reward back from the end, while here reinforcement spreads from the current state over a few previous ones.
  - At this stage the algorithm is a *reflex agent*: activation of some data nodes ends in real actions. It will be able to plan only after imagination and internal reinforcement exist, that is when one set of active data nodes can lead, cyclically, to another set of data nodes.
  - Thinking by imagination is seen as an analogue of *value iteration*: the agent learns the transition probabilities and the sequence of events as the structure and weights of the map, and the rewards as reflections linking states to internal-reinforcement nodes; thinking pumps activity and internal reinforcement through the map and corrects the weights. Differences noted: no V is computed for states (the degree of activity of a data node can be read as Q); the result of a computation is the next state, which may or may not contain action nodes; Q comes from the activity of the connected reflection and the accumulated reinforcement, and the data nodes with the highest new Q are selected.
- **Imagination against cyclic constructions.** Imagination connects nodes by recognition, not by links, so the connection is not one-to-one: two different sets of nodes that are active in the same pattern are recognised as the same thing (figure 42, a square made of circles). It needs no links, so it saves resources, and it is easier to supervise, so parasitic cycles are easier to catch.

### 2.11 Probability theory for computing reflections (pages 10–11, figures 44–46)

- Idea: read spikes as probabilities that properties were recognised, and link weights as probabilities that a property belongs, or does not belong, to the object. The task: given properties recognised with some probability, find the objects that fit and the probability of each. Each object gets its own value in [0, 1]. An output in [−1, +1] was rejected, since a negative value for activating a data node has no meaning.
- A reflection is a function from an array of spikes in [0, 1] to the degree to which this set resembles the pattern it recognises. A weight says how probable it is that the property belongs to the object: if the link was active in 9 of 10 activations of the reflection, the probability is 0.9.
- Rejected: weights of the outgoing links of one property must sum to 1. A property can be tied with high probability to several objects (an event followed with certainty by several other events).
- Rejected: split the active properties into connected subsets and compute them separately. It would create many parallel unrelated chains; only one chain should run at a time, as people hold one thought.
- The weights of the links *into* a reflection sum to 1, so that the reflection can be computed with the formula of total probability: spike = P(A), weight = P(B | A).
- Inhibiting links as inverse probabilities (1 − spike) were rejected, with a counter-example in which only the inhibiting property is active and the object still gets probability 0.2.
- Adopted form: a reflection has two kinds of link, properties that support "this pattern belongs to the object" and properties that support "it does not". Two independent probabilities are computed, P(R) and P(N), and combined as `P(I) = P(R) · (1 − P(N))`. The result in [0, 1] is the confidence of recognition.
- Alternative: "multiply and add everything", an artificial neuron without transfer function, giving a value in [−1, +1]. Simpler, but the result is an empirical value and not a probability.
- **Bias property** ("non-existing property"): the weights of a reflection may sum to less than 1; the sum is the probability that the reflection works correctly at all. The remainder can be represented as a link that never activates, whose weight falls over time while the others rise. The alternative, a separate variable for "probability that the reflection is correct", would need two variables and its own training.
- Bayesian networks were judged unsuitable for computing the weights: they work with probabilities of given variables, while here only probabilities are given.
- **Conclusion of the author:** probability theory describes well what has already been collected (computing a reflection) and helps in testing with prepared data, but it suits learning poorly, because the data needed to derive a weight are missing. Empirical rules ("on coincidence strengthen the most active links a little and weaken the less active") are more effective.
- Two views of how weights should behave. (1) *Run to extremes*, so that the reflection keeps a minimal set of properties. Objection: if most teapots seen are red, "red" becomes a key property. (2) *Balance* at values proportional to the significance of each property. The second is developed later.

### 2.12 Patterns, contexts and sub-patterns (pages 11–12, figures 45, 46)

- Definitions. A *pattern* is the set of data nodes (properties) linked by a reflection to another data node (the object). A *context* is the set of data nodes activated in the current iteration of the main loop.
- The earlier scheme had one reflection per object and context, holding the whole pattern with activating and inhibiting links, extended or pruned as properties were found. Problems: more than one reflection may activate in a context; activating and inhibiting links are really different patterns from different contexts; adding links breaks the reflection in other contexts.
- **Sub-patterns.** An object's pattern is split into several sub-patterns, each recognised by its own reflection with its own degree of training. The data node holds, for each of its reflections, a weight in [−1, +1]: the probability that this pattern belongs to the object, negative for an excluding reflection. Reflections themselves no longer have negative weights. The reflection weights in a node are not normalised to a sum, and among several active reflections the most active one is taken (OR), not the sum.
- **"Evolution of sub-patterns."** A new reflection is generated whenever a clearly different set of properties appears; the reflections that work best are kept and the others deleted. Since links no longer cross zero, a link whose influence falls below a threshold (for example 0.1/N for N links) can be deleted. A property can still change from activating to inhibiting, by being suppressed in the activating reflection and strengthened in the inhibiting one.
- **Competition in one context.** The less active of two reflections active in one context is penalised in proportion to the number of properties they share; with nothing shared there is no penalty (different contexts, or an OR construction). The rule is "the winner takes weight from the loser": the link from a shared property to the more active reflection grows and the one to the less active shrinks. This lets a more abstract reflection displace a less abstract one when it is also more successful. Two objects of the same name together ("two teapots") should be a node of their own. Conditioned reflexes follow from reflections with no shared links: {A} → X, later {B} → X and {A, B} → X, all strengthened when A and B occur together and are reinforced.
- **Coincidence and reinforcement on one weight.** The worry that coincidence learning would pull back a link that reinforcement had pushed out is answered: a weakened link stops bringing its node into the next context, so its coincidence count falls too, and the two algorithms work in the same direction. Example with cup {A, B} and teapot {A, B, C}.

### 2.13 Deep context, the combined learning algorithm and the activation table (pages 12–13, figures 47–52)

- **Deep computation of context.** Instead of one layer of reflections and nodes per iteration, compute several layers and only then select the most active nodes for the next context. More nodes are computed per iteration for the same context size, which should make "thinking" more abstract and faster, help attention, and reduce the need for links with time delays (still needed for real time). Example: counting two objects in one iteration (figure 47).
- **One algorithm for coincidence and reinforcement.** Statistics of activations are collected anyway, and reinforcement arrives often, so the weight change is computed when reinforcement arrives, from the joint-activation statistics since the last reinforcement. Coincidence is the base and reinforcement steers it: a coincidence that is rewarded strengthens the link, one that is penalised weakens it, in proportion to spike × activation of the reflection. Weights do not change between reinforcements. Decisive advantage: two nodes that activate each other no longer grow without limit, because a penalty hits them hard for being very active. Picture: activity spreads as waves from the activated nodes, reinforcement as waves in the opposite direction (figure 48).
- Older reflections and nodes should be less sensitive to learning, for example by scaling the learning step with the sum of a reflection's link weights.
- **Paths.** Activity enters through data nodes and leaves through action nodes, possibly after long wandering (figure 49). Construction algorithms create paths; learning algorithms select the useful ones. The more active a path, the more its weights change (figures 50, 51).
- **Activation table** (table 52). A queue per construction: each iteration appends the spikes ψ on the links, the activations ζ of the reflections, and the reinforcement e. When reinforcement arrives it is distributed over the stored iterations with attenuation, and the rows are fed to the learning algorithm from the oldest to the newest. Variable size (everything since the last reinforcement) is chosen as the simpler variant; an exponential moving average could replace the table later.
- For real use, backward propagation should start from action nodes and similar terminal nodes: activations after an action node are stored but not reinforced, and only paths that end in an action are reinforced, from the action back to the sources. Completed paths then stand out from the rest.

### 2.14 Two mutually exclusive nodes, and "boiling of the context" (pages 13–14)

- **Problem** found while implementing the cup and teapot example (three property nodes "handle", "cylindrical shape", "spout"; two object nodes with two reflections each): reflections of both object nodes are reinforced equally when they activate equally, so the construction cannot learn to activate only one. The algorithm covers AND, not OR. Inhibiting reflections can express the wanted behaviour ("cup" inhibited by "spout", "teapot" with a heavy link from "spout"); the difficulty is learning those weights. Option kept: penalise until one reflection stops entering the next context, after which the two learn separately. Option rejected: detect that OR is required, since the algorithm cannot know which node earned the reinforcement.
- **"Boiling of the context"** (кипение контекста). If the same context is activated and penalised again and again, weights should change so that nodes drop out of and return to the context, a different set each time because the changes are stochastic. When a reward comes, the nodes then in the context are strengthened ("rise") and the others weakened ("sink").
- **Which reflections are recomputed.** Recomputing reflections of nodes that did not enter the next context was rejected: properties occur far more often than any particular combination of them, so reflections would degrade. Weights change only if the node was activated, including the case where it was activated and then held back by an inhibiting reflection. Update table:

| Node and the next context | Reinforcement | Activating reflection | Inhibiting reflection |
|---|---|---|---|
| did not enter | reward or penalty | unchanged | unchanged |
| entered | reward | strengthened | weakened |
| entered | penalty | weakened | strengthened |
| activated, then held back by inhibition | reward | weakened | strengthened |
| activated, then held back by inhibition | penalty | strengthened | weakened |

- With this table a node that has been penalised enough never activates again, so boiling cannot arise from weights. It is therefore implemented with a *temporary shift of activity*: one value per reflection (not per node, or the teapot would be forgotten in every context) that shifts the result of the reflection for a while. Unlike weights, shifts are also corrected for nodes that did not activate, if they had been changed before, so that a reflection pushed out by one penalty can come back after the next.

### 2.15 Where the temporary shift lives: window, ranges, per reflection, per link (pages 15–16, figure 53)

- **Rejected: "activation window".** Select into the next context only the nodes whose activity lies in [max φ − 1, max φ], a floating window whose lower edge is the threshold. It was meant to give attention (rewarded nodes shift up and push weaker ones below the threshold). Reason for rejection: under penalty the window falls together with the activities, so nodes keep activating whatever their weights, and boiling cannot be realised.
- **Kept: "movable ranges of activity against a fixed threshold".** The shift moves the node's activity range relative to a fixed threshold. The probabilistic formula with threshold 0.5 is kept (the simple sum of maxima was rejected) because learning the shifts needs to detect *weak* activity, a node that activates but stays below the threshold. This variant does not give attention; another mechanism is needed for that.
- Side remarks: the shift algorithm can be seen as a second memory running in parallel with the main one; new reflections can be given a small weight and a large shift, so that those which do not gain weight before the shift fades are deleted as failures (a form of short-term memory).
- **How the shift passes into weights.** First version: when a strengthened or weakened reflection is reinforced, the shift "flows over" into the weight. Corrected: weights should change strongly only when the shift has pulled the node across the activation threshold and this was reinforced; otherwise they change not at all or very slowly (see the fine-tuning algorithm in 2.16). Otherwise reflections degrade again.
- **Learning the shift.** Shifts are computed even for nodes that did not cross the threshold. On penalty, nodes of the current context that did not enter the next one are shifted up and those that entered are shifted down; on a following reward the shift passes into the weights, on a following penalty the directions are swapped. The shift must have a stochastic component. Trial rule: add to the shift the overshoot above the threshold × reinforcement × |activation of the reflection|.
- **Sum of weights changes only through shifts.** The sum of a reflection's weights is corrected only by way of the temporary shift ("the activity of this node in this context should be higher or lower" is a hypothesis; if confirmed it becomes a rule). The shift also fades with time without passing into weights. Consequence stressed by the author: reinforcement must arrive in a "swinging" form, penalties followed by rewards, because consolidation happens only on reward.
- **Decay of activity along chains.** In the current computation an object node is never more active than its property nodes, so activity decays along a chain and long chains cannot work. Short chains are welcome, but not too short. Remedy: let nodes amplify activity, for example normalise the nodes that passed into the next context to 1, or use an amplification coefficient such as the importance of the context (which could also drive attention).
- **One shift per link** (replaces one per reflection). A reflection can be activated through different links each time, so a single shift would flow into the wrong weights. Each reflection therefore keeps, beside its weights, a set of *shifted weights* ("offsets", смещения), one per link. They are not stored in the database: the set is created by copying the weights at the first activation, the reflection is always computed from the offsets, and the set is dropped when the offsets have returned to the weights.

### 2.16 The two-phase learning rule: boil on penalty, consolidate or restore on reward (pages 16–18, figure 55)

A first two-stage version ("overflow of weights" and "correction of offsets", with a dead zone exactly at the threshold) is struck through and replaced by the following.

- **General rule.** On penalty the offsets change; on reward the offsets are consolidated into weights if the node was moved across the activation threshold.
- **Changing offsets (penalty).** Weights of links and reflections change so that the node moves from the ends of the activity range {0, 1} toward the threshold 0.5, faster and with more randomness the closer it is; at the threshold the node starts to jump to and fro (the boiling). For an activated node, offsets of activating reflections go down and those of inhibiting reflections go up. The step (the α of an EMA) depends on the *average* spike height of the reflection (per-link spike height was rejected because it breaks the sum-to-1 property), on the strength of reinforcement and on the distance to the threshold. Since the step shrinks away from the threshold, well-trained old reflections change less. Offsets must decay in time, since they are not stored. Offsets change even where weights are zero, which lets the algorithm pull out zero-weight links that became relevant, but prevents deletion by "sum of weights is zero".
- **Consolidation or restoration (reward).** The node activity is computed a second time from the weights. If activity-by-weights and activity-by-offsets lie on different sides of the threshold (the node was dragged across), the offsets are consolidated: they serve as the target for the weights in an EMA. If they lie on the same side, the offsets are restored: the weights serve as the target for the offsets. Step from the average spike height and the reinforcement. Effect described: a penalised chain stops conducting at its weakest node; if the chain is then rewarded again, the non-activation of the weak node is not consolidated and the others are restored, which protects the map.
- **Fine-tuning** (дообучение), a separate slow algorithm that works on reward only and directly on weights: it strengthens the links that led to activation of the node and weakens those that did not (Hebb's rule), direction from the node's position above or below the threshold, step from spike height, reward and distance from the threshold (larger when further). Together with the suppression of inactive links it implements abstraction. Side effect: links of a multi-link reflection that also fire singly lose weight and the reflection may be "forgotten". Three answers are listed: leave it (boiling restores it if it matters), change weights on coincidence only, or scale the step by the full activation in [0, 1].
- **Fine-tuning of reflections:** when a node activates, the reflections of that node that did not activate lose a little weight evenly; one way to implement forgetting.
- **Deleting obsolete links.** Working reflections drive their weights to the extremes; weights go to 0 under suppression or re-training. Proposal: delete links and reflections at the end of their active phase (offsets equal to weights again, before saving), if they lost weight or, being new, gained none. A link that was on its way through zero could be lost this way; the author then goes further:
- **No crossing of zero.** A reflection is either activating or inhibiting. A link or offset that reaches zero is deleted, and the map constructor builds a *new reflection of opposite sign* with the same links and an initial offset. One reflection thus splits into two that can both reach full weight. Worked example: XOR (figure 54.1), where a reflection built as activating is replaced by an inhibiting one after repeated penalties for joint activation of A and B. Consequence: the rule that suppresses two reflections of one node active in one context must not apply to an activating–inhibiting pair.
- **Conditioned reflexes** (figure 54). If a node is activated (or inhibited) and, beside the winning reflections, another reflection has a normalised sum of active spikes large enough to activate the node potentially (for example > 0.5), the offsets of its active links are pulled toward those of the winning reflection; for reflections that could not activate the node they are reduced. This happens at each activation regardless of reinforcement and is consolidated on reward. The constructor must create a reflection between two strongly active nodes of consecutive contexts, with large initial offsets. The author compares the rule to LTD and LTP, spike height standing for spike frequency.
- **Principle** restated: weights are copied to temporary variables, changed, tested, and then either consolidated or rolled back; weights that work are not changed.
- **Convergence to 0.5** (figure 55). Consolidation pulled activity only up to the threshold, after which restoration pulled both values together at 0.5. Fix: consolidate when the two activities are on different sides *or* the weights are nearer the threshold; restore when they are on the same side and the offsets are nearer the threshold.
- **Oscillation near the threshold.** Boiling changes offsets by very small amounts, so the node emits very weak spikes. Fix: between reinforcements, at every activation, keep moving the offsets in the direction and at the rate set by the last reinforcement; the next reward consolidates the result and the next penalty resets it. The author notes that this is a form of path laying combined with reinforcement.

### 2.17 Selection into the next context, attention, and small notes (page 18, example 56)

- **Selection by the sum of spikes per reflection.** After computing candidate nodes, sum their activity per reflection they feed, pick the N most active reflections, and admit the nodes linked to them. A reflection is either computed with all its spikes, including weak ones, or not at all. More exact and somewhat cheaper.
- **Attention by habituation.** The agent should lose interest in nodes that activate constantly and identically and notice changes. Two mechanisms: suppress links that keep activating without reinforcement, stopping once the node no longer crosses the threshold so that it can still be activated deliberately; give high weights to new reflections, created when no set of old reflections covers the active context. Integration with the other algorithms is left open.
- Weak spikes are kept (the idea to drop them is struck out): they can decide an activation (example 56).
- Rejected: multiplying reflections (product instead of sum) for a strict AND. Hard to train, and abstraction stops working because inactive links can no longer be identified.

### 2.18 Problems found when implementing boiling without zero crossing (pages 18–20, figures 57, 58; tables 59, 60)

- **Inactive links lose weight too fast during boiling** because of normalisation. During boiling only the links that *were* active should lose weight, since it is the wrong activation that is penalised. Increase keeps the normalising function (growing active links suppress the less active); decrease needs a new function proportional to link activity that leaves inactive links alone.
- **Offsets on reward.** After penalties the offsets sit right at the threshold, so a successful combination is easily lost. Moving them further on reward raised a fear of breaking the map. Example 57.1 ({B, C} → X with a new path through C) is judged harmless; the teapot construction 57.3 shows real damage: if the weights grow too much, the construction is penalised again and can run away. Conclusion: increase only a little, enough to pull activity away from the threshold.
- **Degree of connectedness of a property.** In the cup and teapot example the link from "spout" should weigh more than the links from the shared properties, but not enough to activate "teapot" alone; in the phrase example (57.2) links from a shared node must stay roughly equal. Conclusion: connectedness is taken into account, but only slightly.
- **Pulling a node a short distance from the threshold.** If an activated node is too close to the threshold, offsets of all its active links are raised by a step proportional to link activity and reinforcement, falling to zero at a small distance (for example 0.1, with a quadratic or cubic profile); if a non-activated node is too close, the active links are lowered. Inhibiting reflections the other way round. Notes: the sum of weights then does not reach 1, so making spike height depend on activation strength becomes problematic; the author sees a likeness to backpropagation; integration with abstraction is open. Implementation note: compute these offsets only after consolidation or restoration, so that the change is a hypothesis tested at the next activation.
- **Rare successful combinations.** During boiling the construction gets mostly penalties, and the rare rewards do not suffice to fix good weights. Idea: make the construction "hypersensitive" to reward by a **Gaussian search**: every link gets a spread σ around its offset δ (the median). Penalties widen σ and move δ toward the threshold, faster the wider σ; a reward collapses σ for the active links of the reflections of activated nodes, which fixes the found δ, and also slows the drift toward the threshold. One σ per link is kept (per reflection and per node were rejected). Using |δ − w| as σ was rejected. For inactive links and links of inactive nodes σ neither collapses nor grows. Open: fix strongly enough to survive several penalties, yet stay plastic in case the reward was an error.
- **Dry run on the cup and teapot construction** (figure 58, tables 59 and 60), for the cases where the first match is the cup or the teapot. The author calls the example strained, but it yields one rule: on reinforcement, fix only the offsets of the active links of the active nodes.
- The page ends with a pointer to a "concrete implementation" page and to the next page (Chapter 2).

## 3. Questions left open at the end of the chapter

- How to delete obsolete links and reflections safely when offsets can revive zero-weight links.
- How to combine the "pull away from the threshold" rule with abstraction (suppression of links inactive while the node is active).
- How strongly a reward should fix a found combination: enough to survive several penalties, yet reversible if the reward was wrong.
- How to make the height of an emitted spike depend on the strength of activation once weights no longer sum to 1.
- A mechanism for attention (the activation window was rejected, habituation is only sketched).
- How to compensate the decay of activity along long chains.
- Imagination, internal reinforcement and planning are named as necessary but are not designed in this chapter.

## 4. Points of contact with the later work

These are pointers for reuse, not claims made in the notes.

- **Reflection as a joint condition.** A reflection ties a *set* of property nodes to one object node, and the notes insist that a reflection is computed either with all its inputs or not at all (2.17). The later probabilistic relation network keeps this unit: a relation over several variables with a joint, structured outcome.
- **Probabilities on links** (2.11). The total-probability reading of a reflection, the split into supporting and excluding evidence, and the "bias property" that carries the probability of wrong recognition are first attempts at what `04 - PRN` develops fully. The 2014 verdict "probabilities are fine for computing but not for learning" is the position that the 2016 notes revise.
- **State = set of active data nodes; thinking ≈ value iteration** (2.10). This is the earliest form of the planning idea that returns in `05 - Stochastic planning` and in the current inference-algorithm work (T1–T3): transitions stored in the structure, rewards attached to states, the result of a computation being the next state and not an action.
- **Hypothesis, test, then consolidate or roll back** (2.15–2.18). The offset mechanism is a search over structure-free parameters with explicit rollback. The Gaussian search with a spread per link is a form of stochastic local search with adaptive variance.
- **One reflection per sub-pattern and split instead of sign change** (2.12, 2.16). Knowledge is kept as many small positive patterns plus separate excluding patterns, not as one unit with mixed signs.
