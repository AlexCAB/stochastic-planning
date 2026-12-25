# Hierarchy models in agent behavior

- **Topic:** building or learning a semantic abstraction hierarchy as a graph model, in agent behavior.
- **Written:** 2026-12-25
- **In one line:** for an agent the hierarchy has two halves, what counts as one action and what counts as one situation. Most methods learn one half and assume the other, and a learned hierarchy helps only relative to the set of tasks it is meant for.
- **Companion files:** [[01 Hierarchy models in image recognition]], [[02 Hierarchy models in language modeling]].

Coverage: works with "full text" under Read reached me as an automatic summary of their full text, not the text itself, so check an exact number against the paper before you reuse it; works marked "(not read in full)" were read as an abstract or as a bibliographic record, and no book was opened. The fetch service limited access to the PLOS site, so Tomov 2020 and Correa 2023 were read as abstracts, and Ho 2022 was read as its arXiv preprint. Preprints from the last few weeks may be missing; I can search arXiv directly if you need them.

How to read this file:

- Each work is cited as a link to its DOI or, where it has none, to the record or proceedings copy that was retrieved. First author and year are those of the retrieved record, so a conference paper can carry the year of its preprint or of a reissue.
- **Read** says how much of a work was in front of me: an automatic summary of the full text, the abstract only, or the bibliographic record only.
- "Summary 161" and Obsidian links such as [[161 Between MDPs and Semi-MDPs A Framework for Temporal Abstraction in Reinforcement Learning summary]] point to `WORK/1_SUMMARIES/`. The library already holds most of the classical work on this topic, so section 2 lists only works without a summary, and section 5 lists the summaries. They were not re-read for this file.
- "The notes" are [[01 RC1 - Initial algorithm]], [[01 PA1 - Initial algorithm]] and [[01 LW1 - Initial algorithm]]. Their terms are used as they stand: abstraction DAG, actions DAG, LINK and THEN edges, AND and OR colliders, levels `k`, samples, state and choice nodes.
- Section 4 is my own reading of what the literature means for the notes. It is untested.

---

## 1. Essay

### 1.1 Two halves of the hierarchy

A hierarchy of behaviour abstracts over time and over state at once, and the literature mostly treats the two separately. The temporal half says that a sequence of actions is one action at the level above. The state half says that many situations are one situation at the level above. Plan libraries have long carried two kinds of link, a plan is a kind of more general plan and a plan is made of steps ([Kautz 1986](https://www.aaai.org/Papers/AAAI/1986/AAAI86-006.pdf) (not read in full)), and research on supervisory control separates a means-ends abstraction hierarchy from part-whole decomposition ([Rasmussen 1985](https://doi.org/10.1109/TSMC.1985.6313353) (not read in full)). In reinforcement learning the temporal half became options, MAXQ and hierarchies of machines (summaries 161, 162 and 164). In planning it became hierarchical task networks and abstraction spaces (summaries 171 and 172, overview in [Bercher 2019](https://doi.org/10.24963/ijcai.2019/875) (not read in full)). The state half became model minimisation and state aggregation (summaries 74 to 76 and 181). [Botvinick 2009](https://doi.org/10.1016/j.cognition.2008.08.011) (not read in full) relate the same structure to human action.

### 1.2 Given and learned hierarchies

A hierarchy that is given works. The hard part is building it, and a bad one costs more than none. [Konidaris 2019](https://doi.org/10.1016/j.cobeha.2018.11.005) states the position of the field: an agent has to form its own abstract representations, the difficulty in action abstraction is choosing subgoals, poorly chosen options slow learning, and even simple formulations of choosing them optimally are computationally hard. The planning literature has the matching negative results (summaries 167 and 170). Every method below should therefore be read with two questions: what is its hierarchy good for, and how was that measured.

### 1.3 Temporal structure from the interaction graph

The best-developed way to learn the temporal half is to treat experience as a graph of states and transitions and to cut it. Early methods look for bottleneck states between densely connected regions (summary 189, [Şimşek 2005](https://doi.org/10.1145/1102351.1102454) (not read in full), [Şimşek 2008](https://proceedings.neurips.cc/paper_files/paper/2008/file/934815ad542a4a7c5e8a2dfa04fea9f5-Paper.pdf) (not read in full)). [Machado 2017](https://doi.org/10.48550/arXiv.1703.00956) argue that bottleneck options can hurt exploration and derive a flat set of options from the eigenvectors of the graph Laplacian. [Evans 2023](https://doi.org/10.48550/arXiv.2306.09980) obtain several levels at once by maximising modularity: clusters, then clusters of clusters, and a skill for each move between neighbouring clusters at each level, with eight levels for a million states. The method assumes a discrete state graph, and the growing number of skills is an open cost. [Cannon 2024](https://doi.org/10.48550/arXiv.2411.02998) (not read in full) is a follow-up.

Cognitive science gives the same answer a normative basis. [Solway 2014](https://doi.org/10.1371/journal.pcbi.1003779) define the best hierarchy as the one that maximises the model evidence of the optimal behaviours over a set of tasks, show that it cuts the graph at bottlenecks, and find that people choose those cuts. [Schapiro 2013](https://doi.org/10.1038/nn.3331) show that people segment a sequence at community boundaries even when every transition is equally probable, so prediction error ([Zacks 2007](https://doi.org/10.1037/0033-2909.133.2.273) (not read in full)) is not the only cue. [Tomov 2020](https://doi.org/10.1371/journal.pcbi.1007594) (not read in full) and [Correa 2023](https://doi.org/10.1371/journal.pcbi.1011087) (not read in full) model the discovery as Bayesian inference and as a trade-off between task utility and the cost of planning.

### 1.4 Task hierarchies from traces

Task hierarchies can also be parsed out of example behaviour, given a model of what the actions do. [Mehta 2008](https://doi.org/10.1145/1390156.1390238) take action models and one successful trajectory, mark which action supplies a precondition of which later action, and partition the trajectory recursively into subtasks, each with the smallest set of state variables it needs. The result matched a hand-built hierarchy on Taxi. It handles conjunctive goals only. Task networks are learned in the same spirit from annotated plan traces ([Hogg 2008](https://openalex.org/W2160841629) (not read in full), [Nejati 2006](https://doi.org/10.1145/1143844.1143928) (not read in full), [Zhuo 2014](https://doi.org/10.1016/j.artint.2014.04.003) (not read in full)). A recent paper drops the action model: [Harvey 2026](https://doi.org/10.48550/arXiv.2601.23156) segment unlabelled video into skills and run Sequitur (summary 185) over the sequences of skills, so grammar induction transfers directly from text to behaviour. The authors note that it is fragile to noise in the segmentation.

### 1.5 State abstraction and symbols

The state half has to fit the action half, and the work that takes this seriously builds the two in alternation. The skill-symbol loop (summaries 187 and 188) acquires skills, constructs the symbols needed to plan with them, and repeats on the new level. [Ahmetoglu 2025](https://doi.org/10.52202/085713-0358) (not read in full) derive that an abstract state for given abstract actions must be a distribution over ground states, and [Huang 2026](https://doi.org/10.48550/arXiv.2611.38427) (not read in full), a preprint, reports that planning over skills permits a coarser state abstraction. Predicates can be invented from demonstrations ([Silver 2023](https://doi.org/10.1609/aaai.v37i10.26429) (not read in full)), and a propositional state space can be learned from pairs of images ([Asai 2018](https://doi.org/10.1609/aaai.v32i1.12077) (not read in full)). [Ho 2022](https://doi.org/10.1038/s41586-022-04743-9) show that people plan with a simplified construal of the task that trades the value of the plan against the number of details represented, without saying how a good construal is found. [Abel 2022](https://doi.org/10.48550/arXiv.2203.00397) (not read in full) gives the theory of what an abstraction has to preserve.

### 1.6 Deep hierarchies and world models

Hierarchies learned end to end in deep reinforcement learning work on benchmarks, but the reason is disputed. [Nachum 2019](https://doi.org/10.48550/arXiv.1909.10618) took hierarchical agents apart on four simulated robot tasks and found that most of the gain came from better exploration: flat agents given hierarchy-like exploration matched them on most tasks. The newest overview treats the question of what counts as good structure as still open ([Klissarov 2026](https://doi.org/10.1108/ftmal-11-2025-0130) (not read in full)). Other work keeps an explicit graph of remembered states and learned reachability that a planner searches ([Eysenbach 2019](https://doi.org/10.48550/arXiv.1906.05253) (not read in full), [Bagaria 2021](https://proceedings.mlr.press/v139/bagaria21a/bagaria21a.pdf) (not read in full)). Hierarchical world models are the current growth area: [Gumbsch 2024](https://proceedings.iclr.cc/paper_files/paper/2024/file/13b45b44e26c353c64cba9529bf4724f-Paper-Conference.pdf) take rare changes of a latent context as event boundaries for a slower level, [Hafner 2022](https://doi.org/10.48550/arXiv.2206.04114) (not read in full) plan over learned latent goals, and [Zhang 2026](https://doi.org/10.48550/arXiv.2610.06805), a preprint, stack predictive models with coarser time steps (73% success against 18% for a flat model on a long navigation task), which implements the proposal of summary 184. The spatial counterpart in robotics is a layered scene graph ([Hughes 2024](https://doi.org/10.1177/02783649241229725) (not read in full)).

### 1.7 Skill libraries

Agents built on language models have made the library the hierarchy. [Ellis 2021](https://doi.org/10.1145/3453483.3454080) (not read in full) is the precursor: solved programs are refactored into reusable components, and the library deepens as later components call earlier ones. [Wang 2023](https://doi.org/10.48550/arXiv.2305.16291) store each acquired skill as code that can call earlier skills. [Wong 2023](https://doi.org/10.48550/arXiv.2312.08566) have a language model propose symbolic operators and keep those that survive execution (79% success on a household benchmark against 21% for the best baseline, with the predicates given). A survey from 2026 ([Zhou 2026](https://doi.org/10.48550/arXiv.2605.07358)) names abstraction quality as the open problem: a skill distilled from experience is either too specific to reuse or too abstract to execute.

### 1.8 Open problems

1. No definition of a good hierarchy that is independent of a set of tasks. Solway 2014 and Konidaris 2019 both make it relative to tasks.
2. Both halves learned together at scale. The loop of 1.5 has been shown on small domains.
3. The Or structure. Methods that learn several alternative ways to achieve one task are rare, and Mehta 2008 stops at conjunctive goals.
4. Attribution. A gain measured with a hierarchy may be an exploration gain (Nachum 2019), so a comparison needs a flat agent with matched exploration.

## 2. Articles

### 2.1 Foundations and overviews

#### Kautz 1986: plan hierarchies

- **Citation:** [Kautz 1986](https://www.aaai.org/Papers/AAAI/1986/AAAI86-006.pdf) (not read in full), 'Generalized plan recognition', 2 authors, AAAI 1986.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** plan recognition as deduction over a plan library with two relations: abstraction (a plan is a kind of more general plan) and decomposition (a plan consists of steps). Recognition finds the smallest sets of top-level plans that explain the observed actions. Summary 213 covers a later probabilistic model of the same task.

#### Rasmussen 1985: abstraction hierarchy

- **Citation:** [Rasmussen 1985](https://doi.org/10.1109/TSMC.1985.6313353) (not read in full), 'The role of hierarchical knowledge representation in decisionmaking and system management', one author, IEEE Transactions on Systems, Man, and Cybernetics SMC-15(2).
- **Read:** abstract only.
- **Summary:** the knowledge of an operator who controls a complex system is described at several levels of abstraction in a functional hierarchy, from physical form up to purpose. Each level is the means for the level above and the end for the level below. This means-ends hierarchy is kept distinct from the decomposition of a system into parts. The source of the term "abstraction hierarchy" in human-factors research.

#### Botvinick 2009: hierarchy in human behaviour

- **Citation:** [Botvinick 2009](https://doi.org/10.1016/j.cognition.2008.08.011) (not read in full), 'Hierarchically organized behavior and its neural foundations: A reinforcement learning perspective', 3 authors, Cognition 113(3).
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** reviews the hierarchical structure of human action (actions within subtasks within tasks) and proposes hierarchical reinforcement learning with options as a model of it and of prefrontal function. Names the discovery of useful subgoals as the open problem.

#### Barto 2003: hierarchical reinforcement learning

- **Citation:** [Barto 2003](https://doi.org/10.1023/A:1022140919877) (not read in full), 'Recent Advances in Hierarchical Reinforcement Learning', 2 authors, Discrete Event Dynamic Systems 13.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** the standard review of options, hierarchies of machines and MAXQ within the framework of semi-Markov decision processes. Useful as the common notation for summaries 161, 162 and 164.

#### Bercher 2019: survey of hierarchical planning

- **Citation:** [Bercher 2019](https://doi.org/10.24963/ijcai.2019/875) (not read in full), 'A Survey on Hierarchical Planning - One Abstract Idea, Many Concrete Realizations', 3 authors, IJCAI 2019.
- **Read:** abstract only.
- **Summary:** a survey of hierarchical planning formalisms and problem classes. They differ, sometimes fundamentally, in expressivity and complexity: some are equivalent to non-hierarchical planning and others are strictly more expressive.

#### Konidaris 2019: necessity of abstraction

- **Citation:** [Konidaris 2019](https://doi.org/10.1016/j.cobeha.2018.11.005), 'On the necessity of abstraction', one author, Current Opinion in Behavioral Sciences 29.
- **Read:** full text, as an automatic summary.
- **Summary:** argues that general intelligence requires an agent to build its own problem-specific abstract representations. Reinforcement learning splits the task into state abstraction and action abstraction. Poorly chosen options can slow learning, and explicit criteria for good options lead to optimisation problems that are hard even in simple versions. Building skills first and then the state representation for planning with them is named as the less explored direction.
  - Open problems stated: making the two kinds of abstraction fit together, discovering skills efficiently, predicting which skills will help on future tasks.

#### Abel 2022: theory of abstraction

- **Citation:** [Abel 2022](https://doi.org/10.48550/arXiv.2203.00397) (not read in full), 'A Theory of Abstraction in Reinforcement Learning', one author, PhD thesis, Brown University.
- **Read:** abstract only.
- **Summary:** a dissertation on state abstraction, action abstraction and their combination in reinforcement learning, organised around what an abstraction should do: keep near-optimal behaviour representable, be learnable efficiently, and reduce the cost of planning or learning. Extends the line of summaries 76 and 181.

#### Klissarov 2026: overview of temporal structure

- **Citation:** [Klissarov 2026](https://doi.org/10.1108/ftmal-11-2025-0130) (not read in full), 'Discovering temporal structure: an overview of hierarchical reinforcement learning', 6 authors, Foundations and Trends in Machine Learning; preprint arXiv:2506.14045.
- **Read:** abstract only.
- **Summary:** the most recent overview of hierarchical reinforcement learning. Its starting point is that the field has many methods for discovering temporal structure and no agreed definition of what makes a structure good or of the problems where finding it helps.

### 2.2 Structure from the interaction graph

#### Şimşek 2005: local graph partitioning

- **Citation:** [Şimşek 2005](https://doi.org/10.1145/1102351.1102454) (not read in full), 'Identifying useful subgoals in reinforcement learning by local graph partitioning', 3 authors, ICML 2005.
- **Read:** abstract only.
- **Summary:** subgoals are found by partitioning a graph of only the most recent transitions. The cut separates two densely connected regions, the states on it become subgoals, and a skill is created to reach each. Working locally keeps the cost low.

#### Şimşek 2008: betweenness

- **Citation:** [Şimşek 2008](https://proceedings.neurips.cc/paper_files/paper/2008/file/934815ad542a4a7c5e8a2dfa04fea9f5-Paper.pdf) (not read in full), 'Skill characterization based on betweenness', 2 authors, NIPS 2008.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** characterises useful subgoals as states with high betweenness on the interaction graph, that is, states that lie on many shortest paths, and gives an incremental way to find them.

#### Machado 2017: eigenoptions

- **Citation:** [Machado 2017](https://doi.org/10.48550/arXiv.1703.00956), 'A Laplacian Framework for Option Discovery in Reinforcement Learning', 3 authors, ICML 2017.
- **Read:** full text, as an automatic summary.
- **Summary:** each eigenvector of the graph Laplacian of the transition graph defines an intrinsic reward, the change of the eigenvector's value along a transition, and an option that follows it until no more reward can be gained. The options are found without task reward.
  - Result: a set of such options shortens the expected number of steps between two random states, where bottleneck options made the agent move back and forth between doorways; faster learning in grid domains; meaningful options in two Atari games.
  - Limits stated: needs a representative sample of transitions; the options form a flat set.

#### Evans 2023: multi-level skill hierarchies

- **Citation:** [Evans 2023](https://doi.org/10.48550/arXiv.2306.09980), 'Creating Multi-Level Skill Hierarchies in Reinforcement Learning', 2 authors, NeurIPS 2023.
- **Read:** full text, as an automatic summary.
- **Summary:** the interaction graph is clustered by modularity maximisation with the Louvain algorithm, which returns a hierarchy of partitions. Every move between neighbouring clusters at every level becomes a skill, and a skill at one level calls skills of the level below.
  - Result: better than eigenoptions and betweenness skills on grid domains, Taxi and Towers of Hanoi; eight levels for a graph of 10^6 states; a refinement of a low-level skill improves every skill above it.
  - Limits stated: discrete state graph required; more skills mean a larger branching factor; strict layering.

#### Cannon 2024: skill hierarchies for transfer

- **Citation:** [Cannon 2024](https://doi.org/10.48550/arXiv.2411.02998) (not read in full), 'Accelerating Task Generalisation with Multi-Level Skill Hierarchies', 2 authors, ICLR 2025.
- **Read:** abstract only.
- **Summary:** a multi-level method that finds recurring patterns in the agent's own behaviour and turns them into options according to their expected future usefulness. Reported to improve as the hierarchy gets deeper and to transfer to new tasks.

#### Solway 2014: optimal behavioural hierarchy

- **Citation:** [Solway 2014](https://doi.org/10.1371/journal.pcbi.1003779), 'Optimal Behavioral Hierarchy', 7 authors, PLOS Computational Biology 10(8).
- **Read:** full text, as an automatic summary.
- **Summary:** the optimal hierarchy is the one with the highest Bayesian model evidence for the optimal behaviours over an ensemble of tasks. Maximising it also minimises the code length of those behaviours. The optimal partitions cut the state graph at bottlenecks between densely connected clusters.
  - Experiments: four, with 40, 10, 21 and 35 participants. People chose bottleneck locations about 4.4 times as often as others, preferred routes through them, and preferred a solution that crossed fewer region boundaries in a Tower of Hanoi variant.
  - Limits stated: the evidence is not something people compute, so discovery stays open; one and two levels, deterministic and reversible transitions.

#### Schapiro 2013: community structure of events

- **Citation:** [Schapiro 2013](https://doi.org/10.1038/nn.3331), 'Neural representations of events arise from temporal community structure', 5 authors, Nature Neuroscience 16(4).
- **Read:** full text, as an automatic summary.
- **Summary:** sequences were generated by a random walk on a graph of 15 nodes in three dense clusters, with all transitions equally likely, so that no step is more surprising than another. Participants still marked event boundaries at the moves between clusters, and items of one cluster evoked more similar activity patterns in several brain regions.
  - Size: 30, 10 and 20 participants in three experiments.

#### Tomov 2020: discovery of hierarchy

- **Citation:** [Tomov 2020](https://doi.org/10.1371/journal.pcbi.1007594) (not read in full), 'Discovery of hierarchical representations for efficient planning', 5 authors, PLOS Computational Biology 16(4).
- **Read:** abstract only.
- **Summary:** proposes that people organise an environment spontaneously into clusters of states that support hierarchical planning, and formalises the discovery of the clusters as Bayesian inference.

#### Correa 2023: task decomposition by cost

- **Citation:** [Correa 2023](https://doi.org/10.1371/journal.pcbi.1011087) (not read in full), 'Humans decompose tasks by trading off utility and computational cost', 5 authors, PLOS Computational Biology 19(6).
- **Read:** abstract only.
- **Summary:** a normative account of subgoal choice: people decompose a task so as to reduce the total cost of planning while keeping performance. The analysis covers 11,117 graph-structured tasks and is said to justify several existing heuristics for subgoals.

#### Zacks 2007: event perception

- **Citation:** [Zacks 2007](https://doi.org/10.1037/0033-2909.133.2.273) (not read in full), 'Event perception: A mind-brain perspective', 5 authors, Psychological Bulletin 133(2).
- **Read:** abstract only.
- **Summary:** event segmentation theory. Perception runs on a model of the current event and predicts what comes next; when prediction error rises briefly, a boundary is perceived and the event model is updated.

### 2.3 Task hierarchies from traces

#### Mehta 2008: discovery of MAXQ hierarchies

- **Citation:** [Mehta 2008](https://doi.org/10.1145/1390156.1390238), 'Automatic discovery and transfer of MAXQ hierarchies', 4 authors, ICML 2008.
- **Read:** full text, as an automatic summary.
- **Summary:** HI-MAT takes dynamic Bayesian network models of the actions and one successful trajectory. It annotates the trajectory with causal links (one action sets a variable that a later action needs), parses it backwards from the goal into subtasks, finds for each subtask the smallest set of state variables that is safe to keep, and adds actions with similar effects that the example did not use.
  - Result: on Taxi the induced hierarchy performed like a hand-built one; in the strategy game Wargus it did better, with stricter termination conditions; in a synthetic domain it was exponentially smaller than the hierarchy of a method that uses the action models alone.
  - Limits stated: conjunctive goals only; action models must be given; the hierarchy is static once built.

#### Hogg 2008: HTN-MAKER

- **Citation:** [Hogg 2008](https://openalex.org/W2160841629) (not read in full), 'HTN-MAKER: learning HTNs with minimal additional knowledge engineering required', 3 authors, AAAI 2008.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** learns the methods of a hierarchical task network from plan traces and a set of annotated tasks, each given by preconditions and effects. A segment of a trace that achieves a task becomes a method for it, and methods may refer to tasks learned earlier.

#### Nejati 2006: task networks by observation

- **Citation:** [Nejati 2006](https://doi.org/10.1145/1143844.1143928) (not read in full), 'Learning hierarchical task networks by observation', 3 authors, ICML 2006.
- **Read:** abstract only.
- **Summary:** learns hierarchical task networks from the operator sequences of expert solutions, as an alternative to learning plan knowledge by search.

#### Zhuo 2014: networks from partial traces

- **Citation:** [Zhuo 2014](https://doi.org/10.1016/j.artint.2014.04.003) (not read in full), 'Learning hierarchical task network domains from partially observed plan traces', 3 authors, Artificial Intelligence 212.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** learns the action models and the method preconditions of a hierarchical task network domain from plan traces in which the intermediate states are only partly observed. As far as I recall, the decomposition structure of the traces is given and not learned.

#### Harvey 2026: unsupervised skill hierarchy

- **Citation:** [Harvey 2026](https://doi.org/10.48550/arXiv.2601.23156), 'Unsupervised Hierarchical Skill Discovery', 5 authors, accepted to ICML 2026 according to the arXiv record.
- **Read:** full text, as an automatic summary.
- **Summary:** HiSD in two stages. Video frames are segmented into a sequence of discrete skills by optimal transport with a temporal regularity constraint, without action labels or rewards. Sequitur is then run over the skill sequences of many episodes, and its rules form the hierarchy.
  - Result: 33% mean intersection-over-union on a Minecraft task against 8% and 5% for two baselines; on a synthetic task exactly the 9 ground-truth trees; a downstream agent with the skills learned a task on which a flat agent failed.
  - Limits stated: the number of atomic skills is fixed in advance; Sequitur is deterministic and breaks on segmentation noise; skills are sequential and do not overlap.

### 2.4 State abstraction and symbols

#### Ahmetoglu 2025: states for given skills

- **Citation:** [Ahmetoglu 2025](https://doi.org/10.52202/085713-0358) (not read in full), 'Skill-driven neurosymbolic state abstractions', 6 authors, NeurIPS 2025.
- **Read:** abstract only.
- **Summary:** asks how to build a state abstraction that fits a given set of abstract actions. From the Bellman equation the authors conclude that an abstract state should be a distribution over ground states, give the conditions under which the abstract process is Markov and approximately preserves the model, and derive algorithms to build and plan with it.

#### Huang 2026: bisimulation over skills

- **Citation:** [Huang 2026](https://doi.org/10.48550/arXiv.2611.38427) (not read in full), 'Temporally Abstract Bisimulation in Learned World Models', 3 authors, preprint.
- **Read:** abstract only.
- **Summary:** state abstraction and temporal abstraction are usually studied apart. The paper finds that they help each other: when the agent plans over skills, the state abstraction can be more aggressive, because the skills take care of low-level control detail.

#### Silver 2023: predicate invention

- **Citation:** [Silver 2023](https://doi.org/10.1609/aaai.v37i10.26429) (not read in full), 'Predicate Invention for Bilevel Planning', 7 authors, AAAI 2023. Preprint arXiv:2203.09634.
- **Read:** abstract only.
- **Summary:** in bilevel planning an abstract plan guides the search in the original continuous space. Earlier work learned operators and samplers when the predicates were designed by hand. This paper learns the predicates from demonstrations.

#### Asai 2018: planning in latent space

- **Citation:** [Asai 2018](https://doi.org/10.1609/aaai.v32i1.12077) (not read in full), 'Classical Planning in Deep Latent Space: Bridging the Subsymbolic-Symbolic Boundary', 2 authors, AAAI 2018. Preprint arXiv:1705.00154.
- **Read:** abstract only.
- **Summary:** LatPlan learns a propositional state representation from pairs of images that show allowed transitions, without labels, and then solves image-defined problems with a classical planner in that representation.

#### Ho 2022: simplified task construals

- **Citation:** [Ho 2022](https://doi.org/10.1038/s41586-022-04743-9), 'People construct simplified mental representations to plan', 6 authors, Nature 606.
- **Read:** full text of the arXiv preprint (2105.06948), as an automatic summary.
- **Summary:** a construal is a simplified model of a task that keeps only some cause-effect relations, for example which obstacles matter. Its value is the utility of the plan it yields in the real task minus a cost that grows with the number of relations kept.
  - Experiments: maze navigation with later probes of awareness and memory of the obstacles; 161, 162 and 156 participants in three pre-registered experiments. The model predicted which obstacles people attended to, also against ten alternative mechanisms.
  - Limits stated: no account of how construals are found or learned; one kind of task.

#### Kuipers 2000: spatial semantic hierarchy

- **Citation:** [Kuipers 2000](https://doi.org/10.1016/S0004-3702%2800%2900017-5) (not read in full), 'The Spatial Semantic Hierarchy', one author, Artificial Intelligence 119.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** a model of spatial knowledge as several interacting levels, from sensorimotor control laws through causal schemas of views and actions to a topological map of places and paths and a metrical map. Each level defines the objects of the next.

### 2.5 Deep hierarchies and world models

#### Nachum 2019: why hierarchy works

- **Citation:** [Nachum 2019](https://doi.org/10.48550/arXiv.1909.10618), 'Why Does Hierarchy (Sometimes) Work So Well in Reinforcement Learning?', 6 authors, preprint; presented at the NeurIPS 2019 Deep RL workshop.
- **Read:** full text, as an automatic summary.
- **Summary:** an empirical dissection of hierarchical agents on four simulated robot tasks. The claimed benefits are tested one by one: training over longer time steps, exploring over longer time steps, and semantically meaningful high-level actions.
  - Result: most of the gain is better exploration. A flat agent trained on the experience of a hierarchical one does about as well, and two flat exploration schemes inspired by hierarchy match the hierarchical agents on most tasks. The benefit of training over longer time steps is largely that of multi-step rewards.
  - Limits stated: four tasks, a few hierarchical designs, fixed length of high-level steps.

#### Eysenbach 2019: search on replay buffer

- **Citation:** [Eysenbach 2019](https://doi.org/10.48550/arXiv.1906.05253) (not read in full), 'Search on the Replay Buffer: Bridging Planning and Reinforcement Learning', 3 authors, NeurIPS 2019.
- **Read:** abstract only.
- **Summary:** combines planning and goal-conditioned reinforcement learning. Remembered observations are the nodes of a graph, learned estimates of reachability are the edges, and a shortest-path search over the graph yields subgoals for the learned policy.

#### Bagaria 2021: deep skill graphs

- **Citation:** [Bagaria 2021](https://proceedings.mlr.press/v139/bagaria21a/bagaria21a.pdf) (not read in full), 'Skill discovery for exploration and planning using deep skill graphs', 3 authors, ICML 2021.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** the agent builds a graph whose nodes are the regions where skills start and end and whose edges are skills, extends it towards unexplored regions, and plans on it to reach new goals.

#### Hafner 2022: Director

- **Citation:** [Hafner 2022](https://doi.org/10.48550/arXiv.2206.04114) (not read in full), 'Deep Hierarchical Planning from Pixels', 4 authors, NeurIPS 2022.
- **Read:** abstract only.
- **Summary:** learns hierarchical behaviour from pixels inside a learned world model. A high-level policy picks goals in the latent space of the model every fixed number of steps, and a low-level policy learns to reach them.

#### Gumbsch 2024: adaptive temporal abstraction

- **Citation:** [Gumbsch 2024](https://proceedings.iclr.cc/paper_files/paper/2024/file/13b45b44e26c353c64cba9529bf4724f-Paper-Conference.pdf), 'Learning hierarchical world models with adaptive temporal abstractions from discrete latent dynamics', 4 authors, ICLR 2024.
- **Read:** full text, as an automatic summary.
- **Summary:** THICK, a world model of two levels. Part of the latent state of the lower level is a context that is penalised for changing, so it changes only at events that alter the dynamics. The higher level predicts when the next context change will occur and what the state will be just before it.
  - Result: with the higher level, a Dreamer agent keeps its success rate as the horizon grows in a corridor task where the flat agent drops, and a planning agent solves robot tasks from offline data.
  - Limits stated: sensitive to the weight of the sparsity penalty; two levels.

#### Zhang 2026: H-JEPA

- **Citation:** [Zhang 2026](https://doi.org/10.48550/arXiv.2610.06805), 'H-JEPA: End-to-End Learning of Hierarchical World Models for Visual Planning', 5 authors, preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** a stack of latent predictive world models, each with its own encoder and a coarser time step than the one below. Planning runs top-down: the first predicted state at one level is the subgoal of the level below. Training needs no reconstruction of pixels.
  - Result: 73% success against 18% for the flat model on a visual maze task with a quadruped, at lower compute. Higher levels drop fast-changing features and keep slow ones.
  - Limits stated: needs long episodes and action labels; evaluated offline on real-robot data.

#### Hughes 2024: hierarchical scene graphs

- **Citation:** [Hughes 2024](https://doi.org/10.1177/02783649241229725) (not read in full), 'Foundations of spatial perception for robotics: Hierarchical representations and real-time systems', 7 authors, International Journal of Robotics Research 43(10). Preprint arXiv:2305.07154.
- **Read:** abstract only.
- **Summary:** argues that flat metric-semantic maps do not scale and that spatial perception for robots needs hierarchical representations, and presents real-time systems that build a 3-D scene graph with layers from geometry through objects and places to rooms and buildings.

### 2.6 Skill libraries

#### Ellis 2021: DreamCoder

- **Citation:** [Ellis 2021](https://doi.org/10.1145/3453483.3454080) (not read in full), 'DreamCoder: bootstrapping inductive program synthesis with wake-sleep library learning', 9 authors, PLDI 2021. Preprint arXiv:2006.08381.
- **Read:** abstract only.
- **Summary:** inductive program synthesis that grows its own language. Solved tasks are refactored to extract reusable components into a library, a neural network learns to guide the search with the library, and the two improve each other in alternation.

#### Wang 2023: Voyager

- **Citation:** [Wang 2023](https://doi.org/10.48550/arXiv.2305.16291), 'Voyager: An Open-Ended Embodied Agent with Large Language Models', 8 authors, preprint; later in TMLR.
- **Read:** full text, as an automatic summary.
- **Summary:** a Minecraft agent driven by a language model, with three parts: a curriculum that proposes the next task, a library that stores each acquired skill as executable code retrievable by embedding, and a loop that revises a program from execution feedback and a self-check.
  - Result: 63 unique items in 160 iterations, 3.3 times the best baseline; the only agent compared that reached diamond tools; the library transfers to a new world.
  - Limits stated: no visual input; cost and errors of the language model.

#### Wong 2023: learned action abstractions

- **Citation:** [Wong 2023](https://doi.org/10.48550/arXiv.2312.08566), 'Learning adaptive planning representations with natural language guidance', 8 authors, ICLR 2024.
- **Read:** full text, as an automatic summary.
- **Summary:** Ada. For a new task a language model proposes high-level steps and defines them as planning operators with preconditions and effects. A symbolic planner and a low-level controller try them out, and operators that work are kept in a library that grows over tasks.
  - Result: 100% success on a small crafting benchmark and 79% on the household benchmark ALFRED, against 39% and 21% for the best baselines.
  - Limit stated: the predicates are given.

#### Zhou 2026: survey of agent skills

- **Citation:** [Zhou 2026](https://doi.org/10.48550/arXiv.2605.07358), 'A Comprehensive Survey on Agent Skills: Taxonomy, Techniques, and Applications', 6 authors, preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** a survey of reusable procedural skills for agents built on language models, organised as a life cycle: representation (text, code or both), acquisition (from people, experience, a task or a corpus), retrieval and selection, and evolution with validation.
  - Open problems stated: skills from experience are either too specific or too abstract; code attached to a skill goes stale; governance and security of shared libraries.

## 3. Books

No book was opened; each note rests on prior knowledge of its contents.

- [Sutton 2018](https://openalex.org/W7248974792) (not read in full), 'Reinforcement Learning: An Introduction, second edition', 2 authors, MIT Press. Options and temporal abstraction are in the chapter on frontiers; the book fixes the notation of all the reinforcement-learning work above.
- [Ghallab 2016](https://doi.org/10.1017/CBO9781139583923) (not read in full), 'Automated Planning and Acting', 3 authors, Cambridge University Press. Planning and acting with hierarchical refinement methods, in which a task is refined into subtasks and commands by alternative methods.
- [Ghallab 2025](https://doi.org/10.1017/9781009579346) (not read in full), 'Acting, Planning, and Learning', Cambridge University Press. The successor volume, which adds learning to the same framework.
- [Miller 1960](https://doi.org/10.1037/10039-000) (not read in full), 'Plans and the structure of behavior', 3 authors, Henry Holt. Behaviour as a hierarchy of plans built from test-operate-test-exit units. The origin of the idea in psychology.
- [Simon 2019](https://doi.org/10.7551/mitpress/12107.001.0001) (not read in full), 'The Sciences of the Artificial', one author, MIT Press; 3rd edition 1996, reissued. The chapter "The architecture of complexity" argues that complex systems are hierarchies whose parts interact weakly, and that this is what makes them evolvable and understandable.
- [Laird 2012](https://doi.org/10.7551/mitpress/7688.001.0001) (not read in full), 'The Soar Cognitive Architecture', one author, MIT Press. The Soar architecture: subgoals arise at impasses, and chunking turns the result of a subgoal into a rule. Summary 192 covers chunking.
- [Drescher 1991](https://doi.org/10.7551/mitpress/4378.001.0001) (not read in full), 'Made-Up Minds: A Constructivist Approach to Artificial Intelligence', one author, MIT Press. The schema mechanism: an agent that learns context-action-result schemas from experience and builds new state items and composite actions from them. The closest book to the notes in spirit.
- [Colledanchise 2018](https://doi.org/10.1201/9780429489105) (not read in full), 'Behavior Trees in Robotics and AI: An Introduction', 2 authors, CRC Press. Preprint arXiv:1709.00084. Behaviour trees: a modular hierarchy of control in which a sequence node runs its children in order and a fallback node tries alternatives.
- [Schank 2013](https://doi.org/10.4324/9780203781036) (not read in full), 'Scripts, Plans, Goals, and Understanding', 2 authors, Psychology Press reissue; first published 1977. Scripts as stereotyped sequences of events, with plans and goals above them.
- In the library: [[05 Algorithms for Decision Making summary]].

## 4. For the abstraction DAG

My reading, untested.

| Point of the notes | Closest work here | What it adds |
|---|---|---|
| Actions DAG with AND and OR colliders (PA1, note 006) | Kautz 1986, summary 172, Mehta 2008 | The same two link types as in plan libraries (decomposition and specialisation). Task networks keep them as two kinds of node: a task (OR over its methods) and a method (AND over its ordered subtasks). |
| Unfolding futures from `k = 0` downwards (PA1, note 003) | summaries 165 to 167, 171 and 175 | Top-down refinement is safe only when an abstract plan can always be refined. Where that is not guaranteed, bounds on the utility of an abstract action are needed before the lower level is opened. |
| Utility of a set of underlying trajectories (PA1, Q1) | summaries 161, 162 and 137 | The usual rule of an And-Or evaluation: alternatives that the agent chooses among take the maximum, outcomes that the world chooses take the probability-weighted mean, and parts that all occur in THEN order add up. |
| Where to cut a trajectory into higher-level events | Şimşek 2005, Evans 2023, Schapiro 2013, Zacks 2007, Gumbsch 2024 | Two cues: the structure of the transition graph (bottlenecks, community boundaries) and a jump in prediction error or a rare change of context. Evans 2023 gives several levels in one pass. |
| Building levels from samples | Harvey 2026, summary 185, Mehta 2008 | Grammar induction over sequences of events gives AND nodes. Causal annotation of one successful trajectory gives subtasks together with the variables each one needs. |
| State and choice nodes generalised (RC1, note 007) | summaries 187 and 188, Ahmetoglu 2025 | An abstract state that fits abstract actions is a distribution over lower states. Symbols are built after skills, then skills again over the symbols. |
| Choice of a situation (RC1, note 007) | Hafner 2022, Zhang 2026 | A high-level choice that selects a state to be reached, with the lower level filling in the actions, is the goal-conditioned form of hierarchy. |
| Cost of a growing set of abstract nodes | Evans 2023, Zhou 2026 | More skills mean a larger branching factor. Libraries need pruning and a validation step before a new abstraction is kept. |
| Whether the hierarchy helps | Nachum 2019 | Compare with a flat planner that explores in the same way. |

## 5. Related summaries in the library

| Summaries | What they cover |
|---|---|
| [[161 Between MDPs and Semi-MDPs A Framework for Temporal Abstraction in Reinforcement Learning summary]], [[162 Hierarchical Reinforcement Learning with the MAXQ Value Function Decomposition summary]], [[164 Reinforcement Learning with Hierarchies of Machines summary]], [[163 A Compact, Hierarchical Q-function Decomposition summary]] | given temporal hierarchies in reinforcement learning |
| [[179 Feudal Reinforcement Learning summary]], [[178 Hierarchical Solution of Markov Decision Processes using Macro-actions summary]], [[191 The Option-Critic Architecture summary]] | managers and macro-actions; options learned end to end |
| [[189 Automatic Discovery of Subgoals in Reinforcement Learning using Diverse Density summary]], [[190 Discovering Hierarchy in Reinforcement Learning with HEXQ summary]] | early discovery of subgoals and of hierarchy |
| [[171 Planning in a Hierarchy of Abstraction Spaces summary]], [[169 Automatically Generating Abstractions for Planning summary]], [[172 HTN Planning Complexity and Expressivity summary]], [[173 Hierarchical A-star Searching Abstraction Hierarchies Efficiently summary]] | abstraction in classical planning |
| [[167 Downward Refinement and the Efficiency of Hierarchical Problem Solving summary]], [[170 Planning with Abstraction Hierarchies can be Exponentially Less Efficient summary]] | when abstraction hierarchies help and when they hurt |
| [[165 Angelic Semantics for High-Level Actions summary]], [[166 Angelic Hierarchical Planning Optimal and Online Algorithms summary]], [[175 Hierarchical Task and Motion Planning in the Now summary]] | bounds for high-level actions; planning top-down while acting |
| [[174 Planning with Abstract Markov Decision Processes summary]], [[176 Hierarchical Monte-Carlo Planning summary]], [[177 Online Planning for Large Markov Decision Processes with Hierarchical Decomposition summary]] | planning with a given hierarchy under uncertainty |
| [[74 Equivalence Notions and Model Minimization in Markov Decision Processes summary]], [[75 Model Minimization in Markov Decision Processes summary]], [[76 Towards a Unified Theory of State Abstraction for MDPs summary]], [[180 Reinforcement Learning with Soft State Aggregation summary]], [[181 Near Optimal Behavior via Approximate State Abstraction summary]] | state abstraction |
| [[187 From Skills to Symbols Learning Symbolic Representations for Abstract High-Level Planning summary]], [[188 Constructing Abstraction Hierarchies Using a Skill-Symbol Loop summary]] | symbols built from skills, and the loop between them |
| [[192 Chunking in Soar The Anatomy of a General Learning Mechanism summary]], [[185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm summary]] | building higher units from experience |
| [[115 Policy Recognition in the Abstract Hidden Markov Model summary]], [[116 A General Model for Online Probabilistic Plan Recognition summary]], [[117 Probabilistic State-Dependent Grammars for Plan Recognition summary]], [[118 A Probabilistic Plan Recognition Algorithm Based on Plan Tree Grammars summary]], [[213 A New Model of Plan Recognition summary]] | recognising a hierarchy of plans from observed behaviour |
| [[119 Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of summary]], [[199 Improving Generalization for Temporal Difference Learning The Successor Representation summary]], [[200 Successor Features for Transfer in Reinforcement Learning summary]] | learned graphs and predictive maps of state |
| [[184 A Path Towards Autonomous Machine Intelligence summary]], [[204 Using Reward Machines for High-Level Task Specification and Decomposition in Reinforcement summary]] | a proposal for hierarchical world models; task structure as an automaton |
| [[137 LAO-star A Heuristic Search Algorithm that Finds Solutions with Loops summary]] | evaluation of And-Or graphs |
