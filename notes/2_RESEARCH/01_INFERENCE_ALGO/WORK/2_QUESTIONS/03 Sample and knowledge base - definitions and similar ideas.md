# Sample and knowledge base: definitions and similar ideas

- **Question:** what is a sample and what is a knowledge base in the notes, and which published works hold similar ideas?
- **Refers to:** `WORK/4_COMPONENTS/1_RECOGNITION_AND_CONTEXT/01 RC1 - Initial algorithm.md`, `WORK/4_COMPONENTS/3_PLANNING_AND_ACTION/01 PA1 - Initial algorithm.md` and `WORK/4_COMPONENTS/2_LEARNING_AND_WORLD/01 LW1 - Initial algorithm.md`; for the first definitions, `WORK/3_IDEA_ANALYSIS/01 T1 - Initial Idea.md` and `03 T2 - Ideal knowledge base.md`.
- **Written:** 2026-12-25
- **Answer in one line:** a sample is one stored piece of experience, a small graph of events with a count and a reward, and the knowledge base is the set of samples together with the graph of their union. Each part has a published counterpart, but this search found no model whose stored unit is a counted event graph over several abstraction levels and that plans on the union of such units.

Coverage: sections 2 to 7 rest on a literature search in which works with "full text" under Read reached me as an automatic summary of their full text, not the text itself, so check an exact number against the paper before you reuse it; works marked "(not read in full)" were read as an abstract or as a bibliographic record, and no book was opened. Pages at Wiley, Springer and OpenReview could not be fetched, so Gonzalez 2003, Bod 2009, Carrasco 1994 and Zhu 2020 were not read in full, and for Wang 2026 and Yao 2026 the summary stopped before the result tables. Preprints from the last few weeks may be missing; I can search arXiv directly if you need them.

How to read this file:

- Section 1 summarises the notes [[01 RC1 - Initial algorithm]], [[01 PA1 - Initial algorithm]] and [[01 LW1 - Initial algorithm]], with [[01 T1 - Initial Idea]] and [[03 T2 - Ideal knowledge base]] for the first definitions. "RC1 003" is note 003 of the RC1 file, and "RC1 Q3" its open question 3. Their terms are used as they stand.
- Each published work is cited as a link to its DOI or, where it has none, to the record or proceedings copy that was retrieved. First author and year are those of the retrieved record, so a conference paper can carry the year of its preprint.
- **Read** says how much of a work was in front of me: an automatic summary of the full text, the abstract only, or the bibliographic record only.
- "Summary 83" and Obsidian links such as [[83 Instance-Based State Identification for Reinforcement Learning summary]] point to `WORK/1_SUMMARIES/`. The library already holds most of the classical work on acting from stored experience, so section 4 lists only works without a summary, and section 7 lists the summaries. Fourteen of them were re-read for this file (28, 37, 39, 60, 78, 81, 82, 83, 84, 123, 124, 126, 159, 196); the others are listed by title.
- "Similar ideas" is taken as work that matches the sample or the knowledge base as section 1 describes them. How a hierarchy is learned is the subject of [[01 Hierarchy models in image recognition]], [[02 Hierarchy models in language modeling]] and [[03 Hierarchy models in agent behavior]] and is not repeated here.
- Earlier comparisons of the same two terms with the literature are in section 3 of [[04 T2 - Analysis of Ideal knowledge base]] and section 4.9 of [[06 T3 - Analysis of Improvements notes]].
- Section 6 is my own reading of what the literature means for the notes. It is untested.

---

## 1. The two terms in the notes

### 1.1 Sample

A sample is one piece of the agent's experience, stored in the knowledge base as a small DAG of events (RC1 003 and 004). T1 introduces it as an outcome `ω` of the relation network, with a probability `P(ω)` and a utility `U(ω)` learned from the world. T2 describes the ideal case, one sample for each possible combination of node values and edge types.

- **Shape:** event nodes joined by THEN edges (`->`, order in time) and LINK edges (`=>`, up to a more abstract node). On one level it is a chain, `S_1: e1 -> e2 -> e3`. Across levels it looks like `leaves -> branches -> root -> soil`, each `=> living_tree => tree`.
- **Values:** a probability count `P^c`, normalised to a probability `P` (RC1 005), and a reward `R` (PA1 004). T1 calls the stored value a utility `U(ω)`; PA1 keeps `U` for the expected utility of a future.
- **Origin:** learning. In the taxi example, `S_3` is added once the agent reaches `E1` and is rewarded (PA1 004). Stored samples are meant to be an average of experience, not raw episodes, because all approximation happens at learning time (RC1 003).
- **Splitting:** a long sample can be cut into shorter ones, down to single edges, and rejoined locally to recover its probability. That costs precision and loses which start led to which end (RC1 005).
- **Role in inference:** in recognition, an observed value includes the samples containing its concrete node and excludes those containing the other values (RC1 008, a draft thought; T1 and T2 have the same step). In planning, only samples that match the history exactly are kept, and they supply the futures and their reward (RC1 003).
- **Role in the graph:** the samples under a node fix its collider type. Parents that share a sample form an AND, parents in separate samples form an OR, and one node can be both (RC1 004, PA1 006). Two nodes are dependent only if some sample contains both (RC1 006).

Still open in the notes:

- **Partial matches:** PA1 004, 005 and 007 each try a rule for samples that match the history only partly (start a new sequence tree, shorten the history, weight by overlap).
- **Reward:** how it is divided when a sample is split (RC1 Q3).
- **Frequent nodes:** a node such as "the" would collect a huge number of samples (LW1 003).

### 1.2 Knowledge base

The knowledge base is the agent's learned store of experience: the set of samples together with the graph that their union forms (RC1 004). T1 calls it the map, a relation network plus input and output variables. T2 describes its ideal form, a network that holds the full joint distribution with a probability and a utility for every sample, and states that a real base can only be partial and should keep the most valuable knowledge.

- **Nodes:** Boolean random variables for events in the agent's world, for example words and concepts in a language model. In T1 the value "observed" of a node has the summed probability of the samples that include the node. Each node is an observation or an action, generalised in RC1 007 to state nodes `s` and choice nodes `q`.
- **Edges and levels:** LINK (`==>`) and THEN (`-->`). The LINK part is a DAG split into abstraction levels, from concrete nodes tied to input and output variable values up to `k = 0`, the most abstract. The THEN part may contain cycles (T1).
- **Two vertical halves:** an observations DAG, resolved bottom-up (RC1 004), and an actions DAG, resolved top-down from `k = 0` to concrete actions (PA1 006). Both read as AND and OR colliders.
- **Size:** kept below the set of exact samples by averaging at learning time and by splitting, with one sample per edge as the limit (RC1 003, 005).
- **Growth:** new samples arrive as the agent acts and is rewarded (PA1 004). The LINK structure between levels is to be built during learning, and where lower-level trajectories are missing the agent has to recover them by exploring (PA1 003). A language model learned from dialogue is planned as part of it (LW1 003, still marked `???`).
- **Separate from:** the recognition DAG, built from current input, and the planning graph, built during planning from the samples that match the history. Each has its own arrow notation (RC1 002).

### 1.3 Readings that had to be chosen

- **LINK between actions and observations:** RC1 004 says a LINK edge never joins the two, but the situation nodes of RC1 007 link a state node to a mix of state and choice nodes. This summary treats 007 as the later rule and leaves the restriction out.
- **Observations DAG and actions DAG:** RC1 002 defines them as parts of the planning graph, while RC1 004 and PA1 006 use the same names for the knowledge base. This summary describes them as the knowledge base's.
- **Arrow notation:** RC1 002 labels `==>`/`-->` and `≈>`/`~>` as "THEN and THEN". Both pairs are read here as LINK and THEN, as the examples use them.

## 2. Similar ideas: the sample

### 2.1 Experience kept as instances

The sample has its oldest relatives in models that keep every experience as its own record and generalise only at retrieval. In psychology the context model derives classification from stored exemplars alone, with the probe acting as a retrieval cue for similar items ([Medin 1978](https://doi.org/10.1037/0033-295X.85.3.207) (not read in full)). MINERVA 2 gives each experience a separate trace and derives an abstract concept from the pool of traces at the moment a cue activates them by similarity ([Hintzman 1986](https://doi.org/10.1037/0033-295X.93.4.411) (not read in full)). The instance theory treats skill as a growing store of separate records of each exposure to a task ([Logan 1988](https://doi.org/10.1037/0033-295X.95.4.492) (not read in full)). Artificial intelligence reached the same design as memory-based reasoning ([Stanfill 1986](https://doi.org/10.1145/7902.7906) (not read in full)), instance-based learning ([Aha 1991](https://doi.org/10.1007/BF00153759) (not read in full)) and case-based reasoning ([Aamodt 1994](https://doi.org/10.3233/AIC-1994-7104) (not read in full)), and [Hammond 1990](https://doi.org/10.1207/s15516709cog1403_3) (not read in full) made the case store a planner's memory of what its own plans did.

The closest published unit to the sample is the instance of instance-based learning theory. It holds a decision situation, the action taken and the utility that followed, and it is retrieved by its similarity to the present situation ([Gonzalez 2003](https://doi.org/10.1207/s15516709cog2704_2) (not read in full)). The theory was implemented in ACT-R, whose declarative memory holds such units as chunks ([Anderson 2004](https://doi.org/10.1037/0033-295X.111.4.1036) (not read in full)). Case-based decision theory (summary 37) is the same unit inside decision theory.

Two differences from the notes recur across this group. The stored unit is flat, a feature vector or one case, where the sample is a graph over several abstraction levels with an order in time. And matching is by graded similarity at the moment of use, where RC1 003 asks for exact filtering with all approximation moved to learning.

Whether a store should keep its exceptions has a clear result for language tasks, and it favours keeping them. [Daelemans 1999](https://doi.org/10.1023/A:1007585615670) compared a learner that keeps every training instance with versions that edit out atypical instances and with two decision-tree learners, on four tasks. Editing generally lowered accuracy, sometimes when only 1% was removed. The full store beat one tree learner on all four tasks (83.48% against 78.28% on prepositional-phrase attachment), beat the other on two and narrowly lost to it on part-of-speech tagging (97.94% against 97.97%). The authors' explanation is that abstraction cannot tell noise from small productive groups of exceptions. This bears on RC1 Q2.

### 2.2 Episodes used for control

Acting directly from stored episodes is fast with little data and weak in the long run, and that has been the finding since the idea was stated. [Lengyel 2007](https://proceedings.neurips.cc/paper_files/paper/2007/file/1f4477bad7af3616c1f933a02bfabe4e-Paper.pdf) define an episodic controller that stores, for each unusually large reward, the sequence of states and actions that led to it, and replays the best stored sequence when a stored state returns. In tree-structured decision problems it beat a noisy model-based controller while experience was scarce and gave way to a cached model-free controller after much experience; the authors note its poor asymptotic performance. Deep versions keep this profile: model-free episodic control (summary 84), a buffer of past experience with rapidly updated value estimates ([Pritzel 2017](https://doi.org/10.48550/arXiv.1703.01988) (not read in full)), and a variant that plans over stored tuples near the current state ([Hansen 2018](https://doi.org/10.48550/arXiv.1810.08163) (not read in full)). [Zhu 2020](https://openalex.org/W2996624412) (not read in full) link the stored episodes into a graph. In cognitive architectures, Soar gained an episodic memory beside its rules ([Nuxoll 2012](https://doi.org/10.1016/j.cogsys.2011.10.002) (not read in full)), and [Gershman 2017](https://doi.org/10.1146/annurev-psych-122414-033625) (not read in full) review what episodic memory could add to reinforcement learning when states are high-dimensional and only partly observable.

The standing account of why a raw store and an averaged store are both needed is complementary learning systems. In [McClelland 1995](https://doi.org/10.1037/0033-295X.102.3.419) (not read in full) a memory is first stored quickly in the hippocampal system, is reinstated in the neocortex, and changes neocortical connections a little each time, so that remote memory rests on accumulated small changes. [Tulving 2002](https://doi.org/10.1146/annurev.psych.53.100901.135114) (not read in full) gives the psychological distinction between episodic memory and other memory systems. In the notes' terms, exact samples and their average are two stores with different jobs and not two stages of one store.

### 2.3 History matched against the store

Exact longest match of the current history against stored sequences, with a fall-back to shorter histories, remains a strong predictor at scale, and its known failure is the continuation that was never seen. The library holds the classical forms (summaries 83, 123, 124, 125, 126 and 60). The recent large-scale form is the unbounded n-gram model of [Liu 2024](https://doi.org/10.48550/arXiv.2401.17377). The context it uses is the longest suffix of the prompt that occurs in the corpus, the estimate is a plain ratio of counts with no discounting, and the context is shortened only when it has no count. Over about 5 trillion tokens indexed by a suffix array, it gave the true next token a probability above 0.5 for 47% of the tokens of human text, against 29% for contexts of at most five tokens, and for more than 75% when the matched context had 16 tokens or more. It cannot be scored alone, because unseen continuations get probability zero, and it is used by interpolation with a neural model, where it cut perplexity by up to 73%.

[Khandelwal 2019](https://doi.org/10.48550/arXiv.1911.00172) match approximately instead. Every training prefix is stored under the model's representation of it, and the next word is read from the nearest stored prefixes. On Wikitext-103 this lowered perplexity from 18.65 to 16.12, and the gains came mainly from rare patterns. [Wood 2011](https://doi.org/10.1145/1897816.1897842) (not read in full) is the Bayesian model with contexts of unbounded length.

The same device decides how much history a sequence-model agent should condition on. Decision Transformer (summary 39) struggles to join the good parts of different stored trajectories. [Wu 2023](https://doi.org/10.48550/arXiv.2307.02484) repair this at test time by searching over history lengths and keeping the one for which a learned estimate of attainable return is highest: a long history while the past trajectory is good, a short one otherwise. On D4RL locomotion it averaged 63.4 against 52.5 for Decision Transformer, and stayed below the 66.7 of a Q-learning method. This is PA1 005 with a different criterion, attainable return in place of the first match.

Joining parts of different samples is studied as trajectory stitching, and the working versions merge states first and evaluate afterwards. [Char 2022](https://doi.org/10.48550/arXiv.2204.12026) (not read in full) form a tabular decision process over logged data and add transitions between nearby states. [Zhu 2022](https://doi.org/10.48550/arXiv.2206.04384) merge states that lie within a learned distance into one vertex, make each observed transition an edge with the average observed reward, and run value iteration once on the graph; the agent then plans a short path on the graph at every step. Totals on three D4RL suites exceeded a Q-learning baseline (192.4 against 159.8 on Kitchen). [Malato 2025](https://doi.org/10.52202/085713-4969) predict with no trained model at all: transitions are stored, the stored states nearest to the current one are retrieved, and their successors are the prediction. With five stored trajectories this matched or beat a trained model given thirty, for prediction and not yet for action selection.

### 2.4 Whole samples or fragments

The choice in RC1 005 between a whole sample and its split parts was worked through in computational linguistics, and the outcome there is a store of fragments of every size with a statistical rule for which large ones to keep. Data-oriented parsing has no rules: an analysed corpus is the knowledge, the fragments are subtrees of its trees, whole trees included, and a new sentence is analysed by the most probable way of building it from fragments ([Bod 1992](https://doi.org/10.3115/992383.992386); the paper reports no experiments). [Bod 2009](https://doi.org/10.1111/j.1551-6709.2009.01031.x) (not read in full) argues that rules and exemplars are the two ends of one distribution of partial trees. Later models learn which fragments deserve storage. Adaptor grammars let the probability of reusing a whole stored structure depend on its earlier uses ([Johnson 2007](https://doi.org/10.7551/mitpress/7503.003.0085) (not read in full)), and tree-substitution grammars were induced with priors of the same family ([Cohn 2010](https://openalex.org/W2157874452) (not read in full)).

For the all-split end there is an older exact result. [Chow 1968](https://doi.org/10.1109/TIT.1968.1054142) (not read in full) show how to approximate a joint distribution over n discrete variables by a product of pairwise distributions along a tree, and which n - 1 pairs lose the least information. [Della Pietra 1997](https://doi.org/10.1109/34.588021) (not read in full) go the other way and grow a model from small features to features on larger subgraphs, adding them greedily and fitting their weights to the data. Together they give RC1 005 its two principled forms: the best single-edge approximation, and a rule for which longer pieces to add back.

Agent memories built on language models have met the same trade-off. In [Zhu 2026](https://doi.org/10.48550/arXiv.2610.19381) a whole retrieved workflow brings irrelevant steps and an isolated operation loses its dependencies, so the store keeps operations as edges between abstract states, each with explicit input and output conditions. In the ablation, task completion was 29.79 with whole-workflow retrieval, 31.39 with independent operations and 33.47 when the directed connections were added. The differences were not tested for significance.

## 3. Similar ideas: the knowledge base

### 3.1 Samples folded into a graph

A graph made as the union of observed sequences and then compressed is a standard construction, and the fields differ mainly in the rule for merging. The library has Bayesian model merging (summary 81), state splitting (summary 82) and chain event graphs (summaries 28 and 78). Grammatical inference starts from a prefix tree of the samples with their frequencies and merges states whose continuations are statistically compatible ([Carrasco 1994](https://doi.org/10.1007/3-540-58473-0_144) (not read in full)), and process mining discovers a workflow model from a log of event traces ([van der Aalst 2004](https://doi.org/10.1109/TKDE.2004.47) (not read in full)).

The sample's shape, events that are partly ordered in time and partly simultaneous, is the episode of event-sequence mining. In [Mannila 1997](https://doi.org/10.1023/A:1009748302351) an episode is a partially ordered set of event types; a serial episode is totally ordered, a parallel one has no order, and composite episodes are built hierarchically from the two. Its frequency is the fraction of sliding time windows that contain it, and a rule from a sub-episode β to an episode α has confidence fr(α)/fr(β). The method was run on 73,679 telecommunication alarms, among other data. General partial orders had to be decomposed; [Achar 2009](https://doi.org/10.48550/arXiv.0902.1227) (not read in full) later gave algorithms for them and argued that frequency alone is not a sufficient measure of interest. In text, [Chambers 2008](https://aclanthology.org/P08-1090.pdf) learn partially ordered chains of events that share a protagonist, scored by how often two events share an argument and ordered by a temporal classifier.

What to do with a reward once trajectories are merged (RC1 Q3) has a consistent recent answer: do not divide it, compute values on the merged graph, and credit each step with the change in value. [Feng 2026](https://openreview.net/forum?id=vgqdqXYwsC) join the attempts at one task into a state graph, give successful end states potential 1, propagate it backward with a decay per step along the shortest path, and reward an action by the difference in potential between the state it reaches and the state it leaves. Shortest-path propagation did better than averaging over paths (49.5% against 33.6% success on Sokoban), and a batch with no success gives no signal. [Yao 2026](https://doi.org/10.48550/arXiv.2609.28963) merge rollouts into a graph in the same way and run Bellman iteration from the terminal nodes; the summary I read stopped before their result tables. [Patil 2020](https://doi.org/10.48550/arXiv.2009.14108) do it without a graph: demonstrations are aligned as sequences of events, with a tool from bioinformatics, and a new episode is rewarded at each step by the change in its alignment score. The redistributed reward is not guaranteed to be Markov. RUDDER (summary 196) is the learned-predictor form of the same rule.

### 3.2 Events with order and alternatives

One graph that holds composition, alternatives, time and cause exists in published form as the spatial-temporal-causal And-Or graph, the nearest complete counterpart of the knowledge base. In [Tu 2014](https://doi.org/10.1109/MMUL.2014.29) a spatial graph decomposes scenes and objects, a temporal graph decomposes events into sub-events and atomic actions, and a causal graph links events to changes of state. An And-node composes its parts, an Or-node lists alternatives, and one interpretation of a video or a text selects one branch at each Or-node. Energies on Or-choices and And-relations define the probability. [Si 2011](https://doi.org/10.1109/ICCV.2011.6126223) (not read in full) learn the temporal part from video without labels, by an information and description-length criterion. Compared with the notes there are no actions of the agent and no reward, and a node has one type only (the image companion file treats that point).

Two recent models learn both kinds of node for sequences from counts alone. The hierarchical chunking model keeps marginal and transition counts for its chunks, tests consecutive pairs for dependence, and merges the most probable dependent pair into a new chunk; an idealised version provably recovers the generating hierarchy ([Wu 2022](https://doi.org/10.52202/068431-2660)). Its successor adds the Or: several chunks that share the same preceding and following chunks become one variable ([Wu 2024](https://doi.org/10.48550/arXiv.2410.21332)). The model's likelihood tracked human recall times (R = 0.86 in training, 0.7 in transfer). A variable cannot start or end a sequence, and later learning depends on what was learned first.

### 3.3 State and choice nodes

Graphs of Boolean event variables that contain the agent's actions and rewards, and are planned on, exist as schema models; they are one level deep and assume a deterministic world. In the schema mechanism a schema is a context, an action and a predicted result with a reliability, the probability that the result follows. [Holmes 2004](https://proceedings.neurips.cc/paper_files/paper/2004/file/18bb68e2b38e4a8ce7cf4f6b2625768c-Paper.pdf) extend it to multi-valued sensors and to hidden state, and report accuracy close to predictive state representations with faster learning on small benchmark problems. In [Kansky 2017](https://doi.org/10.48550/arXiv.1706.04317) every entity attribute, action and reward is a binary variable, a schema is an AND of preconditions that predicts one variable at the next step, and the schemas for one variable are ORed. Planning clamps a desired reward and infers the actions backward by max-product message passing. Trained on standard Breakout, the model outscored a deep reinforcement learner on every variation without retraining (35.22 against 9.55 on one of them). The authors list binary states, deterministic dynamics and noise-free observation as the simplifications.

In both, an action is an input to a prediction and never something predicted, which is the separation that section 4.1 of the T2 analysis asks for. The decision-theoretic form of the same split, chance nodes against decision nodes, is in the library (summaries 52, 133 and 80).

Cognitive architectures give the system view. A proposed standard model collects what the main architectures agree on ([Laird 2017](https://doi.org/10.1609/aimag.v38i4.2744) (not read in full)), and Sigma rebuilds such an architecture on graphical models ([Rosenbloom 2016](https://doi.org/10.1515/jagi-2016-0001) (not read in full)). Two general-intelligence projects, described among the books of section 5, attach counted evidence to every stored statement.

### 3.4 Graph memories of language agents

Since 2023 the split between raw episodes and a structured store built from them has been rebuilt around language models, and the 2026 papers are mostly about what goes wrong. [Sumers 2023](https://doi.org/10.48550/arXiv.2309.02427) give the vocabulary: working memory, episodic memory of earlier decision cycles, semantic memory of knowledge about the world and the agent, and procedural memory, with learning defined as writing to one of them. They name the modification and deletion of memories as understudied. Agents that retrieve past experience into the prompt followed ([Park 2023](https://doi.org/10.1145/3586183.3606763) (not read in full), [Zhao 2024](https://doi.org/10.1609/aaai.v38i17.29936) (not read in full), [Kagaya 2024](https://doi.org/10.48550/arXiv.2402.03610) (not read in full)).

The nearest to the notes' union of samples is the memory graph of [Anokhin 2024](https://doi.org/10.48550/arXiv.2407.04363). Facts are edges between entity nodes, and each observation adds one episodic node with an episodic edge that ties it to all facts extracted from it. The episodic edge is the sample identity that a plain union of sample graphs forgets (weak spot 3 in section 4.9 of the T3 analysis). On one text game the agent reached a normalised score of 1.0 where full history gave 0.47 and retrieval over text 0.33; the authors did not measure the quality of the graph itself. [Kim 2023](https://doi.org/10.1609/aaai.v37i1.25075) (not read in full) model short-term, episodic and semantic memory as three knowledge graphs.

Two 2026 preprints speak to open questions of RC1. A stored trajectory rarely matches a new task exactly, so [Bai 2026](https://doi.org/10.48550/arXiv.2610.11707) decide step by step whether to replay a stored step, re-ground it with new parameters, or ignore memory; replay of whole trajectories solved 9.1% of tasks built from the same template, against 86.4%. And stored abstractions can perpetuate their own errors: in [Wang 2026](https://doi.org/10.48550/arXiv.2610.27406) an error in a stored rule shapes later trajectories, from which the same error is abstracted again. Their remedy is to keep only raw trajectories and outcomes, derive guidance on demand and discard it after use; the part of the paper I read did not include the aggregate figures. [Xu 2026](https://doi.org/10.48550/arXiv.2610.25119) (not read in full) treat the value of a memory as a belief whose reliability depends on the amount of evidence.

### 3.5 Open points

1. A stored unit like the sample. This search found no model whose stored unit is a counted event graph spanning several abstraction levels, and none that plans on the union of such units. The nearest are the And-Or event graph of [Tu 2014](https://doi.org/10.1109/MMUL.2014.29) (no actions, no reward), the schema networks of [Kansky 2017](https://doi.org/10.48550/arXiv.1706.04317) (one level, deterministic) and chain event graphs (paths of a tree; summaries 28 and 78).
2. Exact against approximate matching. Exact longest match works when the store is very large or the world is regular ([Liu 2024](https://doi.org/10.48550/arXiv.2401.17377), summary 83). Approximate matching is needed when tasks vary ([Bai 2026](https://doi.org/10.48550/arXiv.2610.11707), [Khandelwal 2019](https://doi.org/10.48550/arXiv.1911.00172)). Published systems combine the two by interpolation, and I found no principled rule for the mixture.
3. Averaging at learning time. The evidence found leans toward keeping the raw samples and treating every abstraction as something that can be rebuilt ([Daelemans 1999](https://doi.org/10.1023/A:1007585615670), [McClelland 1995](https://doi.org/10.1037/0033-295X.102.3.419) (not read in full), [Wang 2026](https://doi.org/10.48550/arXiv.2610.27406)).
4. Reward on merged samples. Value differences on the merged graph are the common answer ([Feng 2026](https://openreview.net/forum?id=vgqdqXYwsC), [Yao 2026](https://doi.org/10.48550/arXiv.2609.28963), [Patil 2020](https://doi.org/10.48550/arXiv.2009.14108)), shown for one level of abstraction only.

## 4. Articles

### 4.1 Instances, exemplars and cases

#### Medin 1978: context model

- **Citation:** [Medin 1978](https://doi.org/10.1037/0033-295X.85.3.207) (not read in full), 'Context theory of classification learning', Psychological Review 85(3).
- **Read:** abstract only.
- **Summary:** classification judgments derive exclusively from stored exemplars. A probe acts as a retrieval cue for the stored items similar to it. Set against theories that rely on category-level information.

#### Hintzman 1986: MINERVA 2

- **Citation:** [Hintzman 1986](https://doi.org/10.1037/0033-295X.93.4.411) (not read in full), '"Schema abstraction" in a multiple-trace memory model', Psychological Review 93(4).
- **Read:** abstract only.
- **Summary:** a simulation model of episodic memory applied to concept learning. Each experience leaves a separate trace. Knowledge of an abstract concept is derived from the pool of traces at retrieval, when a cue activates every trace according to its similarity to the cue.

#### Logan 1988: instance theory

- **Citation:** [Logan 1988](https://doi.org/10.1037/0033-295X.95.4.492) (not read in full), 'Toward an instance theory of automatization', Psychological Review 95(4).
- **Read:** abstract only.
- **Summary:** skill as the acquisition of a knowledge base made of separate representations of each exposure to a task. Performance becomes automatic when it relies on retrieval of stored instances; practice increases what is retrieved and how fast.

#### Stanfill 1986: memory-based reasoning

- **Citation:** [Stanfill 1986](https://doi.org/10.1145/7902.7906) (not read in full), 'Toward memory-based reasoning', Communications of the ACM 29(12).
- **Read:** abstract only (one sentence in the record).
- **Summary:** the position paper of the approach: machine reasoning should rest on recalling specific past episodes from a large memory, not on rules.

#### Aha 1991: instance-based learning

- **Citation:** [Aha 1991](https://doi.org/10.1007/BF00153759) (not read in full), 'Instance-based learning algorithms', Machine Learning 6.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** nearest-neighbour classification from stored instances, in three versions. The later ones store only instances that were misclassified and drop instances with a poor record, to cut storage and to tolerate noise.

#### Aamodt 1994: case-based reasoning

- **Citation:** [Aamodt 1994](https://doi.org/10.3233/AIC-1994-7104) (not read in full), 'Case-Based Reasoning: Foundational Issues, Methodological Variations, and System Approaches', AI Communications 7(1).
- **Read:** abstract only.
- **Summary:** an overview of the foundations and main methods of case-based reasoning. As far as I recall, the cycle of retrieve, reuse, revise and retain comes from this paper.

#### Hammond 1990: case-based planning

- **Citation:** [Hammond 1990](https://doi.org/10.1207/s15516709cog1403_3) (not read in full), 'Case-Based Planning: A Framework for Planning from Experience', Cognitive Science 14(3).
- **Read:** abstract only.
- **Summary:** planning as a task supported by a dynamic memory. The planner builds new plans from its own past plans and relies on its memory of observed effects, not on a set of rules. It learns by creating plans and analysing how they interact with the world.

#### Gonzalez 2003: instance-based learning theory

- **Citation:** [Gonzalez 2003](https://doi.org/10.1207/s15516709cog2704_2) (not read in full), 'Instance-based learning in dynamic decision making', Cognitive Science 27(4).
- **Read:** abstract only; the publisher's page could not be fetched. A free copy is listed at <https://kilthub.cmu.edu/articles/journal_contribution/Instance-Based_Learning_in_Dynamic_Decision_Making/6571193>.
- **Summary:** a learning theory for dynamic decision making with five mechanisms: instance-based knowledge, recognition-based retrieval, adaptive strategies, necessity-based choice and feedback updates. An instance holds the decision situation, the action and the utility of the decision. Situations are recognised by similarity to past instances, judgment moves from heuristics to instances with practice, and feedback refines what is stored. Implemented as an ACT-R model that follows the trend of human data in a dynamic task.

#### Anderson 2004: ACT-R

- **Citation:** [Anderson 2004](https://doi.org/10.1037/0033-295X.111.4.1036) (not read in full), 'An Integrated Theory of the Mind', Psychological Review 111(4).
- **Read:** abstract only.
- **Summary:** ACT-R as a set of modules (perceptual-motor, goal, declarative memory) that place chunks in buffers. From prior knowledge: the activation of a chunk grows with the frequency and recency of its use, retrieval can match partially, and blending returns a weighted average over matching chunks.

#### Daelemans 1999: forgetting exceptions

- **Citation:** [Daelemans 1999](https://doi.org/10.1023/A:1007585615670), 'Forgetting Exceptions is Harmful in Language Learning', Machine Learning 34.
- **Read:** full text of the arXiv copy (cs/9812021), as an automatic summary.
- **Summary:** tests the practice of removing exceptional training instances.
  - Tasks: grapheme-to-phoneme conversion, part-of-speech tagging, prepositional-phrase attachment and noun-phrase chunking, with 23,898 to 1,046,152 instances.
  - Compared: a memory-based learner that keeps every instance, the same learner after editing out instances of low typicality or low class-prediction strength, and two decision-tree learners.
  - Result: editing generally hurt accuracy, sometimes at 1%. The full store beat one tree learner on all tasks (83.48% against 78.28% on attachment) and the other on two; that one led narrowly on tagging (97.97% against 97.94%).
  - Explanation given: exceptions in language come in small groups that stay productive, and abstraction cannot separate them from noise.

### 4.2 Episodic memory and control

#### Tulving 2002: episodic memory

- **Citation:** [Tulving 2002](https://doi.org/10.1146/annurev.psych.53.100901.135114) (not read in full), 'Episodic Memory: From Mind to Brain', Annual Review of Psychology 53.
- **Read:** abstract only.
- **Summary:** episodic memory as a memory system distinct from the others, which lets a person remember past experiences; a history of the concept since it was proposed about thirty years earlier.

#### McClelland 1995: complementary learning systems

- **Citation:** [McClelland 1995](https://doi.org/10.1037/0033-295X.102.3.419) (not read in full), 'Why there are complementary learning systems in the hippocampus and neocortex', Psychological Review 102(3).
- **Read:** abstract only.
- **Summary:** memories are first stored by fast changes in the hippocampal system, which supports their reinstatement in the neocortex. Neocortical connections change a little on each reinstatement, and remote memory rests on the accumulated changes. From prior knowledge: the argument is that fast learning of new items in the slow store would overwrite what it already holds.

#### Lengyel 2007: episodic control

- **Citation:** [Lengyel 2007](https://proceedings.neurips.cc/paper_files/paper/2007/file/1f4477bad7af3616c1f933a02bfabe4e-Paper.pdf), 'Hippocampal Contributions to Control: The Third Way', NIPS 20.
- **Read:** full text, as an automatic summary.
- **Summary:** a third controller beside model-based search and cached values. It stores, for each unusually large reward, the state-action sequence that led to it, and replays the best stored sequence from a stored state.
  - Tasks: simulated tree-structured decision problems with branching factor 2 to 4.
  - Result: better than noisy model-based control with little data; cached control takes over after substantial experience.
  - Limits stated: trees ignore revisited states; poor asymptotic performance; purely computational analysis.

#### Pritzel 2017: neural episodic control

- **Citation:** [Pritzel 2017](https://doi.org/10.48550/arXiv.1703.01988) (not read in full), 'Neural Episodic Control', ICML 2017.
- **Read:** abstract only.
- **Summary:** an agent with a semi-tabular value function: a buffer of past experience that holds slowly changing state representations and rapidly updated value estimates. Reported to learn faster than other deep reinforcement-learning agents.

#### Hansen 2018: value adjustments from memory

- **Citation:** [Hansen 2018](https://doi.org/10.48550/arXiv.1810.08163) (not read in full), 'Fast deep reinforcement learning using online adjustments from the past', NeurIPS 2018.
- **Read:** abstract only.
- **Summary:** the value predicted by a network is shifted by a value estimate found by planning over experience tuples from the replay buffer near the current state. Combines slot-based storage, content-based retrieval and memory-based planning.

#### Zhu 2020: associative memory over episodes

- **Citation:** [Zhu 2020](https://openalex.org/W2996624412) (not read in full), 'Episodic Reinforcement Learning with Associative Memory', ICLR 2020.
- **Read:** bibliographic record only; the note rests on prior knowledge, and the OpenReview copy could not be fetched.
- **Summary:** stored episodes are organised as a graph over states, so that values propagate between trajectories that share a state.

#### Gershman 2017: episodic memory and reinforcement learning

- **Citation:** [Gershman 2017](https://doi.org/10.1146/annurev-psych-122414-033625) (not read in full), 'Reinforcement Learning and Episodic Memory in Humans and Animals: An Integrative Framework', Annual Review of Psychology 68.
- **Read:** abstract only, as far as the record gives it.
- **Summary:** a review that starts from the gap between laboratory tasks and real state spaces, which are high-dimensional, continuous and partly observable, and brings episodic memory into one framework with reinforcement learning.

#### Nuxoll 2012: episodic memory in Soar

- **Citation:** [Nuxoll 2012](https://doi.org/10.1016/j.cogsys.2011.10.002) (not read in full), 'Enhancing intelligent agents with episodic memory', Cognitive Systems Research 17-18.
- **Read:** bibliographic record only; the note rests on prior knowledge and on the abstract of the first author's thesis of the same title.
- **Summary:** an episodic memory added to a cognitive architecture: episodes are recorded automatically and retrieved by a cue. The work maps the design space and tests what the memory lets an agent do.

### 4.3 History matching and stitching

#### Khandelwal 2019: nearest-neighbour language model

- **Citation:** [Khandelwal 2019](https://doi.org/10.48550/arXiv.1911.00172), 'Generalization through Memorization: Nearest Neighbor Language Models', ICLR 2020.
- **Read:** full text, as an automatic summary.
- **Summary:** a datastore whose keys are the model's representations of every training prefix and whose values are the tokens that followed. The nearest neighbours of the current prefix give a distribution over the next word, which is interpolated with the model's own.
  - Result: Wikitext-103 test perplexity 18.65 for the base model, 16.12 with the datastore, 15.79 with a cache added.
  - Finding: the gains come mainly from rare patterns; a model trained to memorise, without retrieval, improves little.
  - Costs stated: slower inference; storage grows with the corpus.

#### Liu 2024: unbounded n-grams

- **Citation:** [Liu 2024](https://doi.org/10.48550/arXiv.2401.17377), 'Infini-gram: Scaling Unbounded n-gram Language Models to a Trillion Tokens', COLM 2024.
- **Read:** full text (first third of the page), as an automatic summary.
- **Summary:** an n-gram model with no fixed n. The context is the longest suffix of the prompt with a non-zero count in the corpus; the estimate is count(context, token) / count(context); the context is shortened only when its count is zero.
  - Index: a suffix array over the tokenised corpus, about 7 bytes per token; about 5 trillion tokens in all.
  - Result: on human-written text the true next token gets probability above 0.5 for 47% of tokens (29% with n of at most 5), and for more than 75% when the effective n is 16 or more. Interpolation with neural models cuts perplexity by up to 73%.
  - Limits stated: zero probabilities make the model unscorable alone.

#### Wood 2011: sequence memoizer

- **Citation:** [Wood 2011](https://doi.org/10.1145/1897816.1897842) (not read in full), 'The sequence memoizer', Communications of the ACM 54(2).
- **Read:** abstract only, as far as the record gives it.
- **Summary:** a probabilistic sequence model for data with long-range dependencies and power-law statistics. From prior knowledge: a hierarchical Bayesian model whose contexts have unbounded length, the unbounded form of Teh 2006 in the language companion file.

#### Wu 2023: elastic history

- **Citation:** [Wu 2023](https://doi.org/10.48550/arXiv.2307.02484), 'Elastic Decision Transformer', NeurIPS 2023.
- **Read:** full text, as an automatic summary.
- **Summary:** at each step the agent searches history lengths from 1 to a maximum (20 on D4RL) and keeps the length with the highest estimate of the best achievable return, given by an extra output trained with expectile regression.
  - Result: D4RL locomotion average 63.4, against 52.5 for Decision Transformer and 66.7 for IQL; 276.4 against 191.3 and 235.1 in a multi-task setting.
  - Limits stated: the search over lengths is slow; IQL is not fully matched on single tasks.

#### Char 2022: trajectory stitching

- **Citation:** [Char 2022](https://doi.org/10.48550/arXiv.2204.12026) (not read in full), 'BATS: Best Action Trajectory Stitching', workshop paper, NeurIPS Offline RL Workshop 2021.
- **Read:** abstract only.
- **Summary:** plans on the fixed dataset directly. A tabular decision process is formed over the logged data, new transitions are added by planning short trajectories between states with learned dynamics models, and exact value iteration is run on the result.

#### Zhu 2022: value memory graph

- **Citation:** [Zhu 2022](https://doi.org/10.48550/arXiv.2206.04384), 'Value Memory Graph: A Graph-Structured World Model for Offline Reinforcement Learning', preprint.
- **Read:** full text (first half of the page), as an automatic summary.
- **Summary:** episodes are embedded in a learned metric space in which distance reflects reachability in a few steps. States within a threshold are merged into one vertex, each observed transition is a directed edge, and edge rewards are averages of dataset rewards. Value iteration runs once on the graph; the agent finds its nearest vertex, plans a path to a high-value vertex and translates the first edge into an action.
  - Result: D4RL totals of 192.4 (Kitchen), 496.3 (AntMaze) and 138.9 (Adroit), against 159.8, 378.0 and 118.2 for IQL.

#### Malato 2025: world model by search in memory

- **Citation:** [Malato 2025](https://doi.org/10.52202/085713-4969), 'Zero-shot World Models via Search in Memory', NeurIPS 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** transitions between latent states are stored. To predict, the stored latents closest to the current one are retrieved, optionally filtered by action, and their successors are used as the next latent. No transition model is trained.
  - Result: one-step quality comparable to a trained PlaNet; better at a 20-step horizon; five stored trajectories match or beat a PlaNet trained on 30.
  - Limits stated: accuracy depends on how well the stored trajectories cover the state space; aimed at prediction, not at action selection.

### 4.4 Fragments and factorisation

#### Bod 1992: data-oriented parsing

- **Citation:** [Bod 1992](https://doi.org/10.3115/992383.992386), 'A computational model of language performance: Data Oriented Parsing', COLING 1992.
- **Read:** full text, as an automatic summary.
- **Summary:** language experience in the form of an analysed corpus, not rules, is the basis of processing. Fragments are subtrees of corpus trees and patterns with free slots; whole trees count as fragments. The probability of an analysis is the probability that at least one combination of fragments that builds it occurs. The paper has a two-tree example and no experiments.

#### Bod 2009: from exemplar to grammar

- **Citation:** [Bod 2009](https://doi.org/10.1111/j.1551-6709.2009.01031.x) (not read in full), 'From Exemplar to Grammar: A Probabilistic Analogy-Based Model of Language Learning', Cognitive Science 33(5).
- **Read:** abstract only.
- **Summary:** rules and exemplars are end points of one distribution, and both are represented as partial trees. From prior knowledge: the learner assigns every possible tree to its early input and lets the fragments of all of them compete.

#### Johnson 2007: adaptor grammars

- **Citation:** [Johnson 2007](https://doi.org/10.7551/mitpress/7503.003.0085) (not read in full), 'Adaptor Grammars: A Framework for Specifying Compositional Nonparametric Bayesian Models', NIPS 19.
- **Read:** abstract only.
- **Summary:** probabilistic context-free grammars extended with adaptors, which make successive uses of a rule dependent. With an adaptor based on the Pitman-Yor process, known nonparametric Bayesian models of language can be written as simple grammars. From prior knowledge: the effect is that a structure generated before is reused whole with a probability that grows with its count.

#### Cohn 2010: tree-substitution grammars

- **Citation:** [Cohn 2010](https://openalex.org/W2157874452) (not read in full), 'Inducing Tree-Substitution Grammars', Journal of Machine Learning Research 11.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** grammars whose rules are tree fragments of any size, induced with a nonparametric Bayesian prior that decides which fragments are worth keeping.

#### Chow 1968: dependence trees

- **Citation:** [Chow 1968](https://doi.org/10.1109/TIT.1968.1054142) (not read in full), 'Approximating discrete probability distributions with dependence trees', IEEE Transactions on Information Theory 14(3).
- **Read:** abstract only.
- **Summary:** the optimal approximation of an n-dimensional discrete distribution by a product of second-order distributions. The task is to choose n - 1 pairwise dependences; the procedure given minimises the difference in information.

#### Della Pietra 1997: feature induction

- **Citation:** [Della Pietra 1997](https://doi.org/10.1109/34.588021) (not read in full), 'Inducing features of random fields', IEEE Transactions on Pattern Analysis and Machine Intelligence 19(4).
- **Read:** abstract only.
- **Summary:** builds a random field from training samples by adding features supported by increasingly large subgraphs. Features are added one at a time by a greedy algorithm, and each has a weight trained by minimising the divergence between the model and the data.

### 4.5 Traces, episodes and event chains

#### Carrasco 1994: state merging

- **Citation:** [Carrasco 1994](https://doi.org/10.1007/3-540-58473-0_144) (not read in full), 'Learning stochastic regular grammars by means of a state merging method', ICGI 1994.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** the ALERGIA algorithm. The samples are loaded into a prefix tree with frequencies, and two states are merged when their outgoing statistics agree within a confidence bound.

#### van der Aalst 2004: workflow mining

- **Citation:** [van der Aalst 2004](https://doi.org/10.1109/TKDE.2004.47) (not read in full), 'Workflow mining: discovering process models from event logs', IEEE Transactions on Knowledge and Data Engineering 16(9).
- **Read:** abstract only, as far as the record gives it.
- **Summary:** discovers a process model from a log of event traces instead of requiring a designed model. From prior knowledge: ordering relations between activities are read from the traces and turned into a net.

#### Mannila 1997: frequent episodes

- **Citation:** [Mannila 1997](https://doi.org/10.1023/A:1009748302351), 'Discovery of Frequent Episodes in Event Sequences', Data Mining and Knowledge Discovery 1(3).
- **Read:** full text of the author copy, as an automatic summary.
- **Summary:** an episode is a partially ordered set of event types. Serial episodes are totally ordered, parallel episodes have no order, and composite episodes are built hierarchically from the two.
  - Frequency: the fraction of fixed-width sliding windows that contain the episode. A second algorithm works with minimal occurrences, the shortest intervals in which an episode occurs.
  - Rules: from a sub-episode β to an episode α, with confidence fr(α)/fr(β).
  - Data: 73,679 telecommunication alarms, a web server log, text and protein sequences.
  - Limits stated: not suited to online use; the window width depends on the domain; general partial orders need decomposition.

#### Achar 2009: general partial orders

- **Citation:** [Achar 2009](https://doi.org/10.48550/arXiv.0902.1227) (not read in full), 'Discovering general partial orders in event streams', preprint.
- **Read:** abstract only.
- **Summary:** algorithms for frequent episodes whose order is a general partial order, with serial and parallel episodes as special cases. The authors argue that frequency alone is not a sufficient measure of interest and propose another.

#### Chambers 2008: narrative event chains

- **Citation:** [Chambers 2008](https://aclanthology.org/P08-1090.pdf), 'Unsupervised Learning of Narrative Event Chains', ACL 2008.
- **Read:** full text, as an automatic summary.
- **Summary:** a narrative chain is a partially ordered set of events that share a protagonist. Relatedness of two events is the pointwise mutual information of their sharing a coreferring argument in a corpus, and a temporal classifier orders the pairs.
  - Result: in a cloze test that removes one event from a chain, the protagonist-based model improves on a verb-only baseline by 36.5%.

### 4.6 And-Or events, chunks, schemas

#### Si 2011: event And-Or grammar

- **Citation:** [Si 2011](https://doi.org/10.1109/ICCV.2011.6126223) (not read in full), 'Unsupervised learning of event AND-OR grammar and semantics from video', ICCV 2011.
- **Read:** abstract only, as far as the record gives it.
- **Summary:** learns an event And-Or grammar from video of one environment without supervision about which events happen and when, under information projection and minimum description length. Unary and binary relations are detected first.

#### Tu 2014: spatial-temporal-causal And-Or graph

- **Citation:** [Tu 2014](https://doi.org/10.1109/MMUL.2014.29), 'Joint Video and Text Parsing for Understanding Events and Answering Queries', IEEE MultiMedia 21(2).
- **Read:** full text of the arXiv copy (1308.6628, first half of the page), as an automatic summary.
- **Summary:** one knowledge representation in three parts: a spatial graph for objects and scenes, a temporal graph for events, sub-events and atomic actions, and a causal graph that links events to changes of state. An And-node composes parts into a whole, an Or-node lists alternatives, and a parse graph selects one branch at each Or-node. Energies on Or-selections and And-relations give the prior of a parse graph.
  - Use: parse graphs from video and from text are joined by matching, deduction and revision, and who, what, when, where and why questions are answered from the result.
  - Result: joint parses were more accurate than video-only or text-only parses.

#### Wu 2022: hierarchical chunking

- **Citation:** [Wu 2022](https://doi.org/10.52202/068431-2660), 'Learning Structure from the Ground up: Hierarchical Representation Learning by Chunking', NeurIPS 2022.
- **Read:** full text, as an automatic summary.
- **Summary:** the model keeps marginal and transition counts for its current chunks. A chi-squared test flags consecutive chunk pairs that are dependent, and the pair with the largest joint probability becomes a new chunk.
  - Guarantee: for an idealised version, the learned hierarchy becomes isomorphic to the generating one as the sequence grows.
  - Result: lower divergence than a three-layer recurrent network on synthetic hierarchical sequences; a closer match to human chunking.
  - Limits stated: fixed thresholds for decay and deletion; no abstraction.

#### Wu 2024: chunks and variables

- **Citation:** [Wu 2024](https://doi.org/10.48550/arXiv.2410.21332), 'Building, Reusing, and Generalizing Abstract Representations from Concrete Sequences', preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** consecutive chunks whose transition is significantly correlated are merged into a new chunk, and several chunks that share the same preceding and following chunks are proposed as one variable. The model stores chunk and transition counts and a prefix-trie parsing graph.
  - Result: likelihood tracks human recall times (R = 0.86 in training, 0.7 in transfer); language models did not separate sequences that share a variable as people did. The comparison with Lempel-Ziv on text was mixed in the summary I read.
  - Limits stated: variables cannot start or end a sequence; later learning depends on earlier representations.

#### Kansky 2017: schema networks

- **Citation:** [Kansky 2017](https://doi.org/10.48550/arXiv.1706.04317), 'Schema Networks: Zero-shot Transfer with a Generative Causal Model of Intuitive Physics', preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** binary variables stand for entity attributes, actions and rewards. A schema ANDs its preconditions to predict one attribute or reward at the next step, and the schemas for one variable are ORed. Schemas are learned greedily, keeping perfect precision. Planning is maximum a posteriori inference by max-product belief propagation: a desired reward is clamped and the actions are recovered backward.
  - Result: after training on standard Breakout, higher zero-shot scores than A3C on every variation (35.22 against 9.55 on one).
  - Limits stated: binary states, deterministic dynamics, no uncertainty in observation.

#### Holmes 2004: schema learning

- **Citation:** [Holmes 2004](https://proceedings.neurips.cc/paper_files/paper/2004/file/18bb68e2b38e4a8ce7cf4f6b2625768c-Paper.pdf), 'Schema Learning: Experience-Based Construction of Predictive Action Models', NIPS 17.
- **Read:** full text, as an automatic summary.
- **Summary:** a schema is a context of sensor conditions, an action and a predicted result, with a reliability. The paper extends Drescher's mechanism to sensors with several values, revises the criteria for creating and refining schemas, and maintains synthetic items for hidden state by schema predictions.
  - Result: better than the original mechanism on benchmark problems with hidden state; accuracy near predictive state representations with faster learning.
  - Limits stated: discrete sensors; actions take effect after one step.

### 4.7 Architectures and language agents

#### Laird 2017: standard model of the mind

- **Citation:** [Laird 2017](https://doi.org/10.1609/aimag.v38i4.2744) (not read in full), 'A Standard Model of the Mind', AI Magazine 38(4).
- **Read:** abstract only, as far as the record gives it.
- **Summary:** proposes a consensus model of humanlike minds as a common reference point for cognitive architectures. From prior knowledge: it is drawn from Soar, ACT-R and Sigma and has working, procedural and declarative memory.

#### Rosenbloom 2016: Sigma

- **Citation:** [Rosenbloom 2016](https://doi.org/10.1515/jagi-2016-0001) (not read in full), 'The Sigma Cognitive Architecture and System', Journal of Artificial General Intelligence 7(1).
- **Read:** abstract only.
- **Summary:** a cognitive architecture guided by the hypothesis that progress comes from combining what was learned in cognitive architectures with graphical models.

#### Sumers 2023: architectures for language agents

- **Citation:** [Sumers 2023](https://doi.org/10.48550/arXiv.2309.02427), 'Cognitive Architectures for Language Agents', TMLR.
- **Read:** full text (first half of the page), as an automatic summary.
- **Summary:** a framework for agents built on language models. Working memory holds what is active in the current decision cycle, episodic memory holds experience from earlier cycles, semantic memory holds knowledge about the world and the agent, and procedural memory is the model's weights and the agent's code. Learning actions write to long-term memory; reflection turns episodes into semantic knowledge.
  - Open directions stated: modifying and deleting memories, learned retrieval, adaptive recall.

#### Park 2023: generative agents

- **Citation:** [Park 2023](https://doi.org/10.1145/3586183.3606763) (not read in full), 'Generative Agents: Interactive Simulacra of Human Behavior', UIST 2023.
- **Read:** abstract only, as far as the record gives it.
- **Summary:** software agents that simulate believable human behaviour. From prior knowledge: a stream of recorded observations is retrieved by recency, importance and relevance, and periodic reflections are written back to it.

#### Zhao 2024: experiential learners

- **Citation:** [Zhao 2024](https://doi.org/10.1609/aaai.v38i17.29936) (not read in full), 'ExpeL: LLM Agents Are Experiential Learners', AAAI 2024.
- **Read:** abstract only, as far as the record gives it.
- **Summary:** an agent that learns from experience without fine-tuning the model. From prior knowledge: it gathers trajectories, extracts insights in natural language and retrieves similar successful trajectories as examples.

#### Kagaya 2024: retrieval-augmented planning

- **Citation:** [Kagaya 2024](https://doi.org/10.48550/arXiv.2402.03610) (not read in full), 'RAP: Retrieval-Augmented Planning with Contextual Memory for Multimodal LLM Agents', preprint.
- **Read:** abstract only.
- **Summary:** past experiences that correspond to the current situation and context are retrieved to improve planning, in text-only and multimodal environments.

#### Anokhin 2024: semantic and episodic graph

- **Citation:** [Anokhin 2024](https://doi.org/10.48550/arXiv.2407.04363), 'AriGraph: Learning Knowledge Graph World Models with Episodic Memory for LLM Agents', preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** semantic vertices are the subjects and objects of extracted triplets and semantic edges are the triplets. Each observation adds an episodic vertex that holds its text and an episodic edge that joins it to all triplets extracted from it. On an update, outdated edges that touch the new triplets are removed.
  - Result: normalised scores on TextWorld of 1.0 on Treasure Hunt (0.47 full history, 0.33 summary, 0.33 retrieval, 0.93 Reflexion) and 0.79 on Cleaning (0.05, 0.35, 0.39, 0.27).
  - Limits stated: no procedural memory; simple graph search; graph quality not measured directly.

#### Kim 2023: three memory graphs

- **Citation:** [Kim 2023](https://doi.org/10.1609/aaai.v37i1.25075) (not read in full), 'A Machine with Short-Term, Episodic, and Semantic Memory Systems', AAAI 2023.
- **Read:** abstract only.
- **Summary:** an agent with short-term, episodic and semantic memory systems, each modelled as a knowledge graph, in an environment where it has to learn how to encode, store and retrieve memories to answer questions.

#### Zhu 2026: operation-level graphs

- **Citation:** [Zhu 2026](https://doi.org/10.48550/arXiv.2610.19381), 'EvoWeave: Composing Reusable Agent Experience through Operation Level Graphs', preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** abstract states are nodes. Each reusable operation is a directed edge that carries a description, input and output contracts, conditions and effects, and provenance. For a new task a planner builds a dependency graph, each step gets up to three candidate operations by similarity, and a bounded search links candidates along each dependency. Concrete execution history is kept apart from abstract experience.
  - Result: on AppWorld, about 7 points over no memory on the normal split and 5 on the challenge split. Ablation: 29.79 with whole-workflow retrieval, 31.39 with independent operations, 33.47 with directed connections.
  - Limits stated: no significance tests; baselines re-implemented; another method wins on some metrics.

#### Bai 2026: step-level reuse

- **Citation:** [Bai 2026](https://doi.org/10.48550/arXiv.2610.11707), 'DeltaReplay: Task-Relative Memory Reuse for Mobile GUI Agents', preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** what can be reused from a stored trajectory depends on its relation to the new task, through two factors: whether the recorded screen matches the current one, and whether the step's operation transfers or its parameters belong to the old task. Memory is stored as paths in a transition graph. At each step the agent replays a matched step, re-grounds it with new parameters, or discards memory.
  - Result: gains of 7.8 to 10.3 points on AndroidWorld and 16.6 to 25.0 on SPA-Bench over the base agent; verbatim replay solved 9.1% of same-template tasks against 86.4%.
  - Limits stated: records are retrieved by benchmark task identifiers; success judged by a language model.

#### Wang 2026: error reproduction

- **Citation:** [Wang 2026](https://doi.org/10.48550/arXiv.2610.27406), 'More Memory, Worse Agents: Error Reproduction and Anti-Persistence in LLM Agents', preprint.
- **Read:** full text (first fifth of the page), as an automatic summary; the aggregate results and the limitations were not reached.
- **Summary:** asks whether an agent should keep only observed trajectories and outcomes or also the rules, summaries and skills inferred from them. Error reproduction is a loop in which an error in a stored abstraction shapes the agent's trajectories, and a later abstraction regenerates the same error. The remedy keeps raw trajectories and outcomes, builds task-specific guidance on demand and discards it after use.
  - Setup: ALFWorld, WebShop and ScienceWorld with three model backbones.
  - Result: the abstract reports higher held-out success and the lowest cost for the remedy; I could not confirm the figures.

#### Xu 2026: memory as belief

- **Citation:** [Xu 2026](https://doi.org/10.48550/arXiv.2610.25119) (not read in full), 'Memory as Belief: Bayesian Evolution of Memory for Self-Evolving LLM Agents', preprint.
- **Read:** abstract only.
- **Summary:** valuing a stored memory by its past retrieval success ignores context and the amount of evidence behind the estimate. The paper reformulates the valuation as inference.

### 4.8 Reward on merged trajectories

#### Patil 2020: reward by alignment

- **Citation:** [Patil 2020](https://doi.org/10.48550/arXiv.2009.14108), 'Align-RUDDER: Learning From Few Demonstrations by Reward Redistribution', preprint.
- **Read:** full text (first fifth of the page), as an automatic summary.
- **Summary:** events are clusters of state differences. Demonstrations are aligned with a multiple-sequence-alignment tool into a profile model, and a new episode is rewarded at each step in proportion to the change in its alignment score.
  - Result: on two grid tasks with delayed reward it outperforms four baselines when given 10 or fewer demonstrations.
  - Limits stated: the redistributed reward is not guaranteed to be Markov; alignment works best with about 20 events.

#### Yao 2026: trajectory graphs

- **Citation:** [Yao 2026](https://doi.org/10.48550/arXiv.2609.28963), 'Back to the Definition: Estimating Step-Level Advantages via Trajectory Graphs for Agentic Reinforcement Learning', preprint.
- **Read:** full text (first fifth of the page), as an automatic summary; the result tables and the limitations were not reached.
- **Summary:** all rollouts for one prompt form a directed graph. States are identified by exact hash or by merging contexts whose embeddings are similar above a threshold. Bellman iteration starts from terminal nodes fixed to their outcome, and the advantage of a step is the discounted value of the next state minus the value of the current one.
  - Result: the abstract reports gains over group-based baselines; I could not confirm the figures.

#### Feng 2026: reward from graph topology

- **Citation:** [Feng 2026](https://openreview.net/forum?id=vgqdqXYwsC), 'RewardFlow: Can Action-Level Reward Be Estimated from State-Graph Topology in Agentic RL?', NeurIPS 2026 poster.
- **Read:** an automatic summary of the full text, at <https://lacuna.tiptreesystems.com/work/rewardflow-can-action-level-reward-be-estimated>; the OpenReview copy could not be fetched.
- **Summary:** the attempts at one task are joined into a state graph by grouping equal or similar states. Successful terminal states get potential 1, which is propagated backward by reverse breadth-first search with a decay per hop. The reward of an action is the potential of the state it reaches minus that of the state it leaves, and it is added to the usual outcome-based signal.
  - Result: 6.2 points over the GiGPO baseline on ALFWorld and WebShop, 29.7 on Sokoban. Shortest-path propagation gave 49.5% success on Sokoban against 33.6% for averaging over paths.
  - Limits stated: a batch in which every attempt fails gives no signal; grouping states is hard in open-ended tasks.

## 5. Books

No book was opened; each note rests on prior knowledge of its contents.

- [Bod 1998](https://openalex.org/W1539587067) (not read in full), 'Beyond Grammar: An Experience-Based Theory of Language', CSLI Publications. The book-length statement of data-oriented parsing: a corpus of analysed utterances as the grammar, with fragments of all sizes and their frequencies.
- [O'Donnell 2015](https://doi.org/10.7551/mitpress/9780262028844.001.0001) (not read in full), 'Productivity and Reuse in Language: A Theory of Linguistic Computation and Storage', MIT Press. Which structures to store whole and which to compute from parts, treated as one inference problem. The closest book to RC1 005.
- [Daelemans 2005](https://doi.org/10.1017/CBO9780511486579) (not read in full), 'Memory-Based Language Processing', Cambridge University Press. Language processing by keeping all examples and classifying by similarity, with the results behind Daelemans 1999.
- [Riesbeck 2013](https://doi.org/10.4324/9780203781821) (not read in full), 'Inside Case-Based Reasoning', Psychology Press reissue; first published 1989. Case memory, indexing and adaptation, with working programs.
- [Schank 1999](https://doi.org/10.1017/CBO9780511527920) (not read in full), 'Dynamic Memory Revisited', Cambridge University Press. Memory organisation packets: episodes stored under the generalised scenes they share, with reminding and failure-driven reorganisation. Scripts as shared parts of episodes.
- [Tulving 1985](https://openalex.org/W1519522181) (not read in full), 'Elements of Episodic Memory', Clarendon Press; first published 1983. The distinction between episodic and semantic memory.
- [Anderson 2007](https://doi.org/10.1093/acprof:oso/9780195324259.001.0001) (not read in full), 'How Can the Human Mind Occur in the Physical Universe?', Oxford University Press. ACT-R in book form: declarative chunks with activation from frequency and recency, and partial matching.
- [Gilboa 2001](https://doi.org/10.1017/CBO9780511493539) (not read in full), 'A Theory of Case-Based Decisions', Cambridge University Press. The book of summary 37; already source [5] of the T2 analysis.
- [Collazo 2018](https://doi.org/10.1201/9781315120515) (not read in full), 'Chain Event Graphs', CRC Press. Event trees folded into graphs, with Bayesian model selection for the merges; already source [33] of the T2 analysis.
- [van der Aalst 2016](https://doi.org/10.1007/978-3-662-49851-4) (not read in full), 'Process Mining: Data Science in Action', Springer. Discovery of process models from event logs, conformance checking, and the trade-off between fitting the log and generalising beyond it.
- [Wang 2012](https://doi.org/10.1142/8665) (not read in full), 'Non-Axiomatic Logic: A Model of Intelligent Reasoning', World Scientific, and [Wang 2006](https://doi.org/10.1007/1-4020-5045-3) (not read in full), 'Rigid Flexibility: The Logic of Intelligence', Springer. A reasoning system whose every statement carries a truth value of frequency and confidence, both computed from counts of positive and total evidence, with inheritance, temporal implication and operations as statement types.
- [Goertzel 2009](https://doi.org/10.1007/978-0-387-76872-4) (not read in full), 'Probabilistic Logic Networks', Springer, and [Goertzel 2014](https://doi.org/10.2991/978-94-6239-027-0) (not read in full), 'Engineering General Intelligence, Part 1', Atlantis Press. A hypergraph knowledge base whose links carry a strength and a count, with inheritance links, sequential and predictive links, and schematic knowledge of the form context, procedure, goal.
- In the companion files: Drescher 1991 (the schema mechanism), Laird 2012 (Soar, with its episodic and semantic memories), de la Higuera 2010 (state merging) and Murphy 2002 (exemplars and prototypes).
- In the library: [[03 Probabilistic Graphical Models summary]] and [[05 Algorithms for Decision Making summary]].

## 6. For sample and knowledge base

My reading, untested. Works are named as in section 4, where each carries its Read status.

| Point of the notes | Closest work here | What it adds |
|---|---|---|
| Sample as a piece of experience with a reward (RC1 003, PA1 004) | Gonzalez 2003, Lengyel 2007, summary 37 | The published unit is situation, decision, utility. A sample that runs to a reward is the stored sequence of the episodic controller, whose documented limit is poor long-run performance. |
| Sample as a graph with THEN order and same-tick parts (RC1 004) | Mannila 1997, Achar 2009 | Serial, parallel and composite episodes have this shape. Frequency is counted per time window and not per sample, which removes the question of where a sample ends. |
| Exact filtering by history (RC1 003, Q2) | Liu 2024, summaries 83 and 124 to 126; against: Bai 2026, Khandelwal 2019 | Exact longest match is strong and cannot stand alone, because a continuation never seen gets probability zero. A two-tier design follows: exact match first, a similarity tier behind it. |
| Reduce-history heuristic and history weight (PA1 005, PA1 004) | Wu 2023, Liu 2024, summary 126 | Falling back to the longest suffix with a count is the same rule. Wu 2023 choose the length by attainable return, so a shorter history is preferred when it opens a better continuation. |
| New sequence tree at an unconnected sample (PA1 004, Q3) | Char 2022, Zhu 2022, Feng 2026 | Known as trajectory stitching. The published versions join at merged states and then run value iteration, so the joined path gets a value without a separate history weight. |
| Split samples and local joining (RC1 005) | Bod 1992, Johnson 2007, Chow 1968, Della Pietra 1997 | Keep fragments of all sizes and let a statistical rule decide which large ones stay. Chow 1968 give the best all-pairs approximation; Della Pietra 1997 add larger pieces by information gain. |
| Loss of causal sequence after splitting (RC1 005) | Zhu 2026 | Fragments stored with their dependency edges did better than whole workflows and than isolated operations. |
| All approximation at learning time (RC1 003) | McClelland 1995, Hintzman 1986, Daelemans 1999, Wang 2026 | The opposite position has evidence: keep raw traces and abstract at retrieval, or keep both stores. Stored abstractions can reproduce their own errors. |
| Reward when a sample is split (RC1 Q3) | Feng 2026, Yao 2026, Patil 2020, summary 196 | Do not divide the reward. Give each edge the difference of the values of its end states, computed on the merged graph. |
| Similarity weights for partial overlap (PA1 007) | summaries 37 and 159, Patil 2020, Bai 2026 | Similarity-weighted sums and averages are the published form. Sequence alignment scores the overlap of sub-chains. Bai 2026 decide per step and not per sample. |
| Knowledge base as union of samples (RC1 004) | summaries 81, 82, 28 and 78, Carrasco 1994, Anokhin 2024 | Merge rules based on statistics. The episodic edge of Anokhin 2024 keeps together what one observation contributed. |
| LINK and THEN with AND and OR in one graph (RC1 002, RC1 004, PA1 006) | Tu 2014, Si 2011, Wu 2024 | The And-Or event graph is the nearest complete structure. Wu 2024 learn the AND in time and the OR from counts. |
| State and choice nodes (RC1 007) | Kansky 2017, Holmes 2004, summaries 52, 133 and 80 | In schema models an action is part of the precondition and never predicted. Planning clamps the reward and infers the actions. |
| Counts on stored knowledge (RC1 005) | Xu 2026, Wang 2012, Goertzel 2009 | A truth value that carries the amount of evidence beside the frequency, so that a sample seen once and a sample seen often are not trusted alike. |
| Language model inside the knowledge base (LW1 003) | Liu 2024, Khandelwal 2019, Chambers 2008, Bod 1992 | An explicit store beside a generalising model is the working design. A suffix index over the stored sequences answers a query by context, so a frequent word needs no list of its own samples. |

## 7. Related summaries in the library

| Summaries | What they cover |
|---|---|
| [[37 Case-Based Decision Theory summary]], [[83 Instance-Based State Identification for Reinforcement Learning summary]], [[123 Reinforcement Learning with Selective Perception and Hidden State summary]], [[84 Model-Free Episodic Control summary]] | decisions from stored cases, sequences and episodes |
| [[159 Kernel-Based Reinforcement Learning summary]], [[160 Offline Reinforcement Learning Tutorial, Review, and Perspectives on Open Problems summary]] | values computed on a fixed store of transitions |
| [[124 The Power of Amnesia Learning Probabilistic Automata with Variable Memory Length summary]], [[125 The Context-Tree Weighting Method Basic Properties summary]], [[126 Data Compression Using Adaptive Coding and Partial String Matching summary]], [[128 An Empirical Study of Smoothing Techniques for Language Modeling summary]], [[129 A Hierarchical Dirichlet Language Model summary]] | contexts of variable length, fall-back and smoothing |
| [[60 A Monte-Carlo AIXI Approximation summary]], [[214 Reinforcement Learning via AIXI Approximation summary]], [[73 Feature Reinforcement Learning Part I summary]], [[68 Predictive State Representations A New Theory for Modeling Dynamical Systems summary]] | agents that work on the history directly |
| [[81 Hidden Markov Model Induction by Bayesian Model Merging summary]], [[82 An Algorithm for Pattern Discovery in Time Series summary]], [[70 Computational Mechanics Pattern and Prediction Structure and Simplicity summary]] | merging and splitting of states built from sample sequences |
| [[28 Conditional Independence and Chain Event Graphs summary]], [[78 The Dynamic Chain Event Graph summary]], [[79 An N Time-Slice Dynamic Chain Event Graph summary]], [[80 A New Method for Tackling Asymmetric Decision Problems summary]] | event trees folded into graphs, with a decision version |
| [[09 Context-Specific Independence in Bayesian Networks summary]], [[10 Knowledge representation and inference in similarity networks and Bayesian multinets summary]], [[27 Gates summary]] | structure that depends on the values observed |
| [[99 Sum-Product Networks A New Deep Architecture summary]], [[100 Learning the Structure of Sum-Product Networks summary]], [[102 A Stochastic Grammar of Images summary]] | sum and product nodes, And-Or graphs |
| [[119 Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of summary]], [[120 Learning Higher-Order Sequential Structure with Cloned HMMs summary]] | graphs learned from sequences with repeated observations |
| [[39 Decision Transformer Reinforcement Learning via Sequence Modeling summary]], [[40 Offline Reinforcement Learning as One Big Sequence Modeling Problem summary]], [[43 You Cant Count on Luck summary]], [[44 Dichotomy of Control summary]], [[46 Shaking the foundations delusions in sequence models for interaction and control summary]] | stored trajectories with their return, and the failures with chance |
| [[52 A Method for Using Belief Networks as Influence Diagrams summary]], [[133 Representing and Solving Decision Problems with Limited Information summary]] | chance nodes and decision nodes |
| [[185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm summary]], [[186 Knowledge Acquisition via Incremental Conceptual Clustering summary]], [[192 Chunking in Soar The Anatomy of a General Learning Mechanism summary]] | higher units built from experience |
| [[196 RUDDER Return Decomposition for Delayed Rewards summary]], [[193 Policy Invariance Under Reward Transformations Theory and Application to Reward Shaping summary]], [[198 Learning to Predict by the Methods of Temporal Differences summary]] | moving reward to earlier steps |
| [[18 Markov Logic Networks summary]], [[29 Learning Probabilistic Relational Models summary]] | knowledge bases with weights or probabilities over relations |
