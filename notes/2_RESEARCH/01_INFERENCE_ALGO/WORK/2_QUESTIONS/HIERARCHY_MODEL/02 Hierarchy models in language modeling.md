# Hierarchy models in language modeling

- **Topic:** building or learning a semantic abstraction hierarchy as a graph model, in language modeling.
- **Written:** 2026-12-25
- **In one line:** language research keeps hierarchies in three places: in lexical resources, in the structure of the model, and in the geometry of trained networks. Induction from text works for is-a relations between nouns, is unreliable for syntax-like trees, and the hierarchy found inside large models looks like a by-product of co-occurrence statistics.
- **Companion files:** [[01 Hierarchy models in image recognition]], [[03 Hierarchy models in agent behavior]].

Coverage: works with "full text" under Read reached me as an automatic summary of their full text, not the text itself, so check an exact number against the paper before you reuse it; works marked "(not read in full)" were read as an abstract or as a bibliographic record, and no book was opened. The notes on Collins 1969, Caraballo 1999, Morin 2005 and Mnih 2008 rest on the record and on prior knowledge. Preprints from the last few weeks may be missing; I can search arXiv directly if you need them.

How to read this file:

- Each work is cited as a link to its DOI or, where it has none, to the record or proceedings copy that was retrieved. First author and year are those of the retrieved record, so a conference paper can carry the year of its preprint.
- **Read** says how much of a work was in front of me: an automatic summary of the full text, the abstract only, or the bibliographic record only.
- "Summary 185" and Obsidian links such as [[185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm summary]] point to `WORK/1_SUMMARIES/`. Those summaries were not re-read for this file.
- "The notes" are [[01 RC1 - Initial algorithm]], [[01 PA1 - Initial algorithm]] and [[01 LW1 - Initial algorithm]]. Their terms are used as they stand: abstraction DAG, LINK and THEN edges, AND and OR colliders, levels `k`, samples.
- Section 4 is my own reading of what the literature means for the notes. It is untested.

---

## 1. Essay

### 1.1 Three places for a hierarchy

A hierarchy can be a resource that the model consults, a structure of the model itself, or something found inside a trained model, and the evidence for each is of a different kind. The first is the semantic network. [Collins 1969](https://doi.org/10.1016/S0022-5371%2869%2980069-1) (not read in full) proposed a hierarchy of concepts in which a property is stored once, at the most general node it applies to, and WordNet ([Miller 1995](https://doi.org/10.1145/219717.219748) (not read in full)) built such a network of word senses by hand. The second covers word classes, trees over the vocabulary and grammars. The third is recent, and most current work sits there.

### 1.2 Taxonomies induced from text

Is-a hierarchies over nouns can be induced from text with useful precision, and that has been true for three decades. [Hearst 1992](https://doi.org/10.3115/992133.992154) showed that a few lexical patterns, such as "X such as Y", pick out hyponym pairs, and [Caraballo 1999](https://doi.org/10.3115/1034678.1034705) (not read in full) built a whole noun tree by clustering and named its inner nodes with such patterns. [Snow 2006](https://doi.org/10.3115/1220175.1220276) turned extraction into structure learning: the taxonomy is chosen to maximise the probability of all the pattern evidence and distributional evidence at once, which added about 10,000 synsets to WordNet at 84% precision. [Wu 2012](https://doi.org/10.1145/2213836.2213891) (not read in full) scaled patterns to the web with probabilities on the edges, [Cimiano 2005](https://doi.org/10.1613/jair.1648) (not read in full) derived a concept lattice instead of a tree, and in a direct comparison patterns beat purely distributional similarity ([Roller 2018](https://doi.org/10.18653/v1/P18-2057) (not read in full)).

Pretrained language models now supply the evidence. [Chen 2021](https://doi.org/10.18653/v1/2021.naacl-main.373) score every pair of terms with a fine-tuned model and take the maximum spanning tree. The trees come out too flat, and abstract concepts do worse than physical ones. [Lo 2024](https://doi.org/10.48550/arXiv.2410.23584) fine-tune a model to generate whole subgraphs and reach a fuzzy F1 of 0.915 on Wikipedia categories, against 0.538 for a pattern baseline, for is-a relations only and with no guarantee of transitivity. The standing result is narrow but solid: noun taxonomies work, and other relations, deep levels and consistency are open. [Wang 2017](https://doi.org/10.18653/v1/D17-1123) (not read in full) and [Babaei Giglou 2023](https://doi.org/10.1007/978-3-031-47240-4_22) (not read in full) give a survey and a zero-shot evaluation.

### 1.3 Hierarchy inside statistical models

When the hierarchy is part of the language model, its job is to share statistics, and the measured price is some accuracy. [Brown 1992](https://aclanthology.org/J92-4003.pdf) cluster words into a binary tree and obtain a class trigram model with perplexity 271, against 244 for the word model, at about a third of the storage. A tree over the vocabulary also makes the output of a neural model cheap to compute ([Morin 2005](https://proceedings.mlr.press/r5/morin05a/morin05a.pdf) (not read in full), [Mnih 2008](https://proceedings.neurips.cc/paper_files/paper/2008/file/1e056d2b0ebd5c878c550da6ac5d3724-Paper.pdf) (not read in full)). The other use is a hierarchy over contexts: in [Teh 2006](https://doi.org/10.3115/1220175.1220299) (not read in full) the distribution after a long context is drawn around the one after the shorter context, which reproduces interpolated Kneser-Ney smoothing (summaries 128 and 129). Topic models add hierarchies over themes, as a tree ([Blei 2010](https://doi.org/10.1145/1667053.1667056) (not read in full)) or as a DAG ([Li 2006](https://doi.org/10.1145/1143844.1143917) (not read in full)).

### 1.4 Hierarchy over sequences

Hierarchies of sequence can be induced from raw text, and the algorithms that do it build two kinds of node. Sequitur ([Nevill-Manning 1997](https://doi.org/10.1613/jair.374) (not read in full), summary 185) replaces every repeated phrase by a rule. ADIOS ([Solan 2005](https://doi.org/10.1073/pnas.0409746102)) loads sentences as paths in a graph over words, finds significant patterns (sub-paths that many sentences share) and equivalence classes (items that can replace each other in one slot), adds each as a new node, and repeats. It recovered a simple artificial grammar almost exactly and reached 40% recall on held-out sentences of a small corpus. It is greedy, so the order of the sentences affects the result. [de Marcken 1996](https://arxiv.org/abs/cmp-lg/9611002) (not read in full) and [Klein 2001](https://doi.org/10.3115/1073083.1073106) (not read in full) are the description-length version and the distributional version, and neural models make the tree a latent variable ([Shen 2018](https://doi.org/10.48550/arXiv.1810.09536) (not read in full), [Kim 2019](https://doi.org/10.18653/v1/P19-1228) (not read in full)). The caution comes from [Williams 2018](https://doi.org/10.1162/tacl_a_00019): latent trees trained through a downstream task are shallow, differ between random restarts, and match treebank syntax barely above random trees, although the models do well on the task. A tree that helps prediction is not evidence of a meaningful tree.

### 1.5 Hierarchy inside neural models

Networks trained only to predict words end up encoding hierarchy, and the best current explanation is statistical, not architectural. [Elman 1990](https://doi.org/10.1207/s15516709cog1402_1) (not read in full) found that the hidden states of a small recurrent network cluster into a hierarchy of word classes, and in large models distances in the parse tree can be read from contextual vectors by a linear map ([Hewitt 2019](https://doi.org/10.18653/v1/N19-1419) (not read in full), [Manning 2020](https://doi.org/10.1073/pnas.1907367117) (not read in full)). For concepts, [Park 2024](https://doi.org/10.48550/arXiv.2406.01506) show in the output layer of two open models that a child concept adds a direction orthogonal to that of its parent. [Nava 2026](https://doi.org/10.48550/arXiv.2605.23821) then derive the same geometry from word co-occurrence alone, and word2vec vectors pass the same tests. Their conclusion is that the geometry shows that the information is in the data, not that the model built a mechanism for it. [Saxe 2019](https://doi.org/10.1073/pnas.1820226116) give the matching account of learning, with broad distinctions learned before fine ones, and [Sakata 2026](https://doi.org/10.48550/arXiv.2604.07886) (not read in full), a preprint, extend the linear picture to intermediate layers.

In dictionaries of features learned from activations the hierarchy shows as a defect. When a general feature and a specific one should both be active, a sparse dictionary folds the general one into the specific one ([Chanin 2024](https://doi.org/10.48550/arXiv.2409.14507)). Nested dictionaries reduce the effect ([Bussmann 2025](https://doi.org/10.48550/arXiv.2503.17547)).

### 1.6 Units above the token

A separate line makes the model operate on larger units. [Hwang 2025](https://doi.org/10.48550/arXiv.2507.07955) learn where chunk boundaries fall, from bytes upward, as part of training, and [LCM team 2024](https://doi.org/10.48550/arXiv.2412.08821) (not read in full) predict embeddings of whole sentences in place of tokens. Outside the model, [Sarthi 2024](https://doi.org/10.48550/arXiv.2401.18059) (not read in full) and [Edge 2024](https://doi.org/10.48550/arXiv.2404.16130) (not read in full) have a language model summarise clusters of text recursively into a tree or a graph, which is then searched at several levels of abstraction. For a hierarchy that is given, hyperbolic embeddings fit a tree in few dimensions ([Nickel 2017](https://doi.org/10.48550/arXiv.1705.08039) (not read in full), [He 2024](https://doi.org/10.48550/arXiv.2401.11374) (not read in full)).

### 1.7 Open problems

1. Hierarchies beyond nouns. Verbs, events and abstract concepts are where induction is weakest (Chen 2021).
2. Consistency. Induced graphs are not guaranteed to be transitive (Lo 2024), and models that name a leaf fail on its ancestors (Tan 2025 in the image file).
3. One learned graph that joins the class hierarchy with the sequence hierarchy. ADIOS is the only work here that learns both kinds of node together, and it was run on small corpora.
4. Graph against geometry. The evidence inside large models shows that hierarchical information is linearly available. It does not give a graph that a planner could walk.
5. The form itself. Tree, DAG or lattice is assumed in almost all of this work. [Kemp 2008](https://doi.org/10.1073/pnas.0802631105) (not read in full) is the exception: the form is selected by Bayesian model comparison.

## 2. Articles

### 2.1 Lexical hierarchies built by hand

#### Collins 1969: semantic memory

- **Citation:** [Collins 1969](https://doi.org/10.1016/S0022-5371%2869%2980069-1) (not read in full), 'Retrieval time from semantic memory', 2 authors, Journal of Verbal Learning and Verbal Behavior 8(2).
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** semantic memory as a hierarchy of concept nodes, with each property stored at the highest node it applies to. The time people need to confirm a sentence such as "a canary is an animal" grew with the number of levels between the two nodes.

#### Miller 1995: WordNet

- **Citation:** [Miller 1995](https://doi.org/10.1145/219717.219748) (not read in full), 'WordNet: a lexical database for English', one author, Communications of the ACM 38(11).
- **Read:** abstract only.
- **Summary:** a hand-built lexical database in which words are grouped into sets of synonyms and the sets are linked by relations. For nouns the main relation is hypernymy, which gives the is-a hierarchy used as the reference in most of this file and of the image file.

### 2.2 Taxonomies induced from text

#### Hearst 1992: lexical patterns

- **Citation:** [Hearst 1992](https://doi.org/10.3115/992133.992154), 'Automatic acquisition of hyponyms from large text corpora', one author, COLING 1992.
- **Read:** full text, as an automatic summary.
- **Summary:** hyponym pairs are extracted from plain text with lexico-syntactic patterns such as "NP such as NP, NP and NP" and "NP and other NP". New patterns are found by taking pairs known to be in the relation and looking for the contexts they share, a step done by hand.
  - Result: on 8.6 million words of an encyclopedia, 152 relations from 7,067 "such as" sentences (330 with looser restrictions); 61 of 106 checkable relations were already in WordNet.
  - Limits stated: metonymy, underspecified or too general hypernyms, relations that hold only in context, word sense.

#### Caraballo 1999: noun hierarchy by clustering

- **Citation:** [Caraballo 1999](https://doi.org/10.3115/1034678.1034705) (not read in full), 'Automatic construction of a hypernym-labeled noun hierarchy from text', one author, ACL 1999.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** builds a noun hierarchy bottom-up by clustering nouns on their contexts, then labels each inner node with the hypernym that pattern evidence supports for most of its members.

#### Snow 2006: taxonomy induction as inference

- **Citation:** [Snow 2006](https://doi.org/10.3115/1220175.1220276), 'Semantic taxonomy induction from heterogenous evidence', 3 authors, COLING-ACL 2006.
- **Read:** full text, as an automatic summary.
- **Summary:** the taxonomy is the one that maximises the probability of the observed evidence. Evidence comes from a hypernym classifier over dependency paths and a coordinate-term classifier over distributional clusters. A best-first search adds one relation at a time together with the relations it implies, and picks word senses by the same criterion.
  - Result: about 10,000 new noun synsets added to WordNet 2.1 at about 84% precision; with 30,000 added hyponyms, a relative F-score gain of about 23% on a hypernym test set.
  - Limits stated: precision falls to 68% at 20,000 links in the finer evaluation; independence assumptions.

#### Cimiano 2005: concept lattices from text

- **Citation:** [Cimiano 2005](https://doi.org/10.1613/jair.1648) (not read in full), 'Learning Concept Hierarchies from Text Corpora using Formal Concept Analysis', 3 authors, JAIR 24.
- **Read:** abstract only.
- **Summary:** formal concept analysis applied to a corpus. A term is described by the syntactic contexts it occurs in, and the lattice of formal concepts over these attributes is taken as the concept hierarchy. A node of the lattice can have several parents.

#### Wu 2012: Probase

- **Citation:** [Wu 2012](https://doi.org/10.1145/2213836.2213891) (not read in full), 'Probase: a probabilistic taxonomy for text understanding', 4 authors, SIGMOD 2012.
- **Read:** abstract only.
- **Summary:** a taxonomy harvested from web text with pattern extraction, with 2.7 million concepts. Each is-a edge carries a probability, so the taxonomy can say how typical an instance is of a concept.

#### Roller 2018: patterns revisited

- **Citation:** [Roller 2018](https://doi.org/10.18653/v1/P18-2057) (not read in full), 'Hearst Patterns Revisited: Automatic Hypernym Detection from Large Text Corpora', 3 authors, ACL 2018. Preprint arXiv:1806.03191.
- **Read:** abstract only.
- **Summary:** compares pattern-based and distributional methods on several hypernymy tasks. Simple pattern-based methods win consistently; the authors conclude that patterns carry contextual constraints which distributional methods do not capture.

#### Wang 2017: survey of taxonomy learning

- **Citation:** [Wang 2017](https://doi.org/10.18653/v1/D17-1123) (not read in full), 'A Short Survey on Taxonomy Learning from Text Corpora: Issues, Resources and Recent Advances', 3 authors, EMNLP 2017.
- **Read:** abstract only.
- **Summary:** a short survey that arranges the subtasks of taxonomy learning from text into one pipeline and lists resources and open issues. Entry point to the literature between 2006 and 2017.

#### Chen 2021: taxonomies from pretrained models

- **Citation:** [Chen 2021](https://doi.org/10.18653/v1/2021.naacl-main.373), 'Constructing Taxonomies from Pretrained Language Models', 3 authors, NAACL 2021. Preprint arXiv:2010.12813.
- **Read:** full text, as an automatic summary.
- **Summary:** two steps. A pretrained model, fine-tuned as a classifier, scores "A is a B" for every pair of terms, optionally with dictionary glosses. The maximum spanning tree over the scores is the taxonomy.
  - Result: ancestor F1 of 66.7 on 761 WordNet subtrees against 55.6 before; first baselines for nine further languages.
  - Limits stated: trees too flat, intermediate nodes skipped; abstract concepts worse than physical ones; does not scale to very large taxonomies.

#### Lo 2024: end-to-end ontology learning

- **Citation:** [Lo 2024](https://doi.org/10.48550/arXiv.2410.23584), 'End-to-End Ontology Learning with Large Language Models', 4 authors, NeurIPS 2024.
- **Read:** full text, as an automatic summary.
- **Summary:** a language model is fine-tuned to generate the subgraph of a taxonomy that is relevant to a document, written as a list of paths. A regulariser masks frequent relations during training so that the model does not memorise the top of the hierarchy. The generated subgraphs are summed into a weighted graph and pruned.
  - Result: fuzzy F1 of 0.915 on Wikipedia categories against 0.538 for Hearst patterns; transfer to the arXiv taxonomy with about 2,000 examples.
  - Limits stated: is-a relations only; transitivity not enforced; possible contamination of the test data.

#### Babaei Giglou 2023: zero-shot ontology learning

- **Citation:** [Babaei Giglou 2023](https://doi.org/10.1007/978-3-031-47240-4_22) (not read in full), 'LLMs4OL: Large Language Models for Ontology Learning', 3 authors, ISWC 2023. Preprint arXiv:2307.16648.
- **Read:** abstract only.
- **Summary:** tests by zero-shot prompting whether language models can do three tasks of ontology learning: typing a term, finding the taxonomy among types, and extracting other relations. Nine model families are compared.

### 2.3 Hierarchies inside statistical models

#### Brown 1992: class-based n-grams

- **Citation:** [Brown 1992](https://aclanthology.org/J92-4003.pdf), 'Class-based n-gram models of natural language', 5 authors, Computational Linguistics 18(4).
- **Read:** full text, as an automatic summary.
- **Summary:** the probability of a word is that of its class given the previous classes, times that of the word given its class. Classes are found by greedy merging that loses the least average mutual information between adjacent classes, and the sequence of merges is a binary tree over the vocabulary.
  - Data: statistics from about 366 million words; a vocabulary of 260,741 words.
  - Result: perplexity 244 for a word trigram model, 271 for the class model, 236 for the two interpolated; the class model needs about a third of the storage.

#### Morin 2005: hierarchical output layer

- **Citation:** [Morin 2005](https://proceedings.mlr.press/r5/morin05a/morin05a.pdf) (not read in full), 'Hierarchical probabilistic neural network language model', 2 authors, AISTATS 2005.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** replaces the output layer of a neural language model by a binary tree over the vocabulary, so that the probability of a word is a product of binary decisions along its path. The tree was derived from WordNet. A large gain in speed, at some cost in accuracy.

#### Mnih 2008: learned word tree

- **Citation:** [Mnih 2008](https://proceedings.neurips.cc/paper_files/paper/2008/file/1e056d2b0ebd5c878c550da6ac5d3724-Paper.pdf) (not read in full), 'A scalable hierarchical distributed language model', 2 authors, NIPS 2008.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** the same tree-structured output, with the tree learned from the data by clustering word representations instead of taken from a lexical resource.

#### Teh 2006: hierarchical Pitman-Yor model

- **Citation:** [Teh 2006](https://doi.org/10.3115/1220175.1220299) (not read in full), 'A hierarchical Bayesian language model based on Pitman-Yor processes', one author, COLING-ACL 2006.
- **Read:** abstract only.
- **Summary:** a Bayesian n-gram model in which the distribution after a context has, as its prior mean, the distribution after the context shortened by one word. With Pitman-Yor processes the model produces the power-law behaviour of word frequencies, and an approximation of it recovers interpolated Kneser-Ney smoothing exactly.

#### Blei 2010: nested Chinese restaurant process

- **Citation:** [Blei 2010](https://doi.org/10.1145/1667053.1667056) (not read in full), 'The nested chinese restaurant process and bayesian nonparametric inference of topic hierarchies', 3 authors, Journal of the ACM 57(2).
- **Read:** abstract only.
- **Summary:** a prior over trees of unbounded depth and branching. A document is a path from the root, and topics near the root are shared by many documents. The model behind the visual taxonomies of Bart 2008 and Sivic 2008 in the image file.

#### Li 2006: pachinko allocation

- **Citation:** [Li 2006](https://doi.org/10.1145/1143844.1143917) (not read in full), 'Pachinko allocation: DAG-structured mixture models of topic correlations', 2 authors, ICML 2006.
- **Read:** abstract only.
- **Summary:** a topic model on a DAG. Leaves are words, and each inner node is a distribution over its children, so an inner node can express a correlation between topics and a topic can have several parents.

### 2.4 Hierarchies over sequences

#### Nevill-Manning 1997: Sequitur

- **Citation:** [Nevill-Manning 1997](https://doi.org/10.1613/jair.374) (not read in full), 'Identifying Hierarchical Structure in Sequences: A linear-time algorithm', 2 authors, JAIR 7.
- **Read:** abstract only. In the library: [[185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm summary]].
- **Summary:** infers a hierarchy from one sequence of symbols by replacing each repeated phrase with a rule that generates it, recursively, in linear time. Two constraints drive it: no pair of adjacent symbols appears twice, and every rule is used more than once.

#### Solan 2005: ADIOS

- **Citation:** [Solan 2005](https://doi.org/10.1073/pnas.0409746102), 'Unsupervised learning of natural languages', 4 authors, PNAS 102(33).
- **Read:** full text, as an automatic summary, from the free copy in PubMed Central (PMC1187953).
- **Summary:** the corpus is a directed graph whose vertices are words and in which each sentence is a path. A significant pattern is a sub-path shared by many paths, found by a statistical test on how the flow of paths converges and diverges. An equivalence class is a set of units that can replace each other in one position of a pattern. Each new pattern becomes a vertex, and the search repeats, so the result is a forest of patterns built from patterns and classes.
  - Result: precision 100% and recall 99% on a simple artificial grammar; 40% recall on held-out sentences of ATIS-2; also run on child-directed speech, a Bible corpus in several languages and protein sequences.
  - Limits stated: greedy, so the order of sentences matters; syntax only, no grounding.

#### de Marcken 1996: unsupervised language acquisition

- **Citation:** [de Marcken 1996](https://arxiv.org/abs/cmp-lg/9611002) (not read in full), 'Unsupervised Language Acquisition', one author, PhD thesis, MIT.
- **Read:** abstract only.
- **Summary:** a lexicon and grammar are learned from unsegmented text and speech by fitting a generative model under a minimum description length criterion. Each unit is represented as a composition of other units plus a perturbation, so the lexicon is itself a hierarchy.

#### Klein 2001: constituent-context model

- **Citation:** [Klein 2001](https://doi.org/10.3115/1073083.1073106) (not read in full), 'A generative constituent-context model for improved grammar induction', 2 authors, ACL 2002.
- **Read:** abstract only. The record gives 2001; the paper appeared at ACL 2002.
- **Summary:** an unsupervised model of syntax that generates, for every span of a sentence, its content and its context, depending on whether the span is a constituent. Trained by expectation-maximisation, it reached 71% F1 on short treebank sentences.

#### Shen 2018: ordered neurons

- **Citation:** [Shen 2018](https://doi.org/10.48550/arXiv.1810.09536) (not read in full), 'Ordered Neurons: Integrating Tree Structures into Recurrent Neural Networks', 4 authors, ICLR 2019.
- **Read:** abstract only.
- **Summary:** an LSTM whose units are ordered, with gates that force all lower units to update when a higher one does. A closing constituent then closes everything nested in it, and a tree can be read from the gate values.

#### Kim 2019: compound grammars

- **Citation:** [Kim 2019](https://doi.org/10.18653/v1/P19-1228) (not read in full), 'Compound Probabilistic Context-Free Grammars for Grammar Induction', 3 authors, ACL 2019. Preprint arXiv:1906.10225.
- **Read:** abstract only.
- **Summary:** grammar induction with a probabilistic context-free grammar whose rule probabilities depend on a continuous latent variable per sentence. The trees are summed out by dynamic programming and the latent variable is handled by variational inference.

#### Williams 2018: are latent trees meaningful

- **Citation:** [Williams 2018](https://doi.org/10.1162/tacl_a_00019), 'Do latent tree learning models identify meaningful structure in sentences?', 3 authors, TACL 6. Preprint arXiv:1709.01121.
- **Read:** full text, as an automatic summary.
- **Summary:** examines two models that learn a parse tree as a by-product of a sentence-understanding task.
  - Result: the trees are shallow, change with the random seed (self-F1 below 50%) and agree with treebank trees 23 to 27% of the time, against 21% for random trees. One of the models still beat a sequential baseline on the task (69.5% against 69.1%).
  - Conclusion: the models find task-specific shortcuts, not grammar.

#### Hwang 2025: dynamic chunking

- **Citation:** [Hwang 2025](https://doi.org/10.48550/arXiv.2507.07955), 'Dynamic Chunking for End-to-End Hierarchical Sequence Modeling', 3 authors, preprint; listed as ICLR 2026 in the paper index I searched.
- **Read:** full text, as an automatic summary.
- **Summary:** H-Net, a model on raw bytes in which an encoder marks chunk boundaries where adjacent representations differ, a main network works on the chunks, and a decoder returns to bytes. The boundary decision is made differentiable, and a loss sets the target compression. Two stages give bytes, small chunks and large chunks.
  - Result: a two-stage H-Net outperforms a tokenised transformer of similar size on English; about four times more data-efficient than non-hierarchical baselines on DNA; more robust to character noise.
  - Limits stated: about twice slower to train; variable memory use.

#### LCM team 2024: large concept models

- **Citation:** [LCM team 2024](https://doi.org/10.48550/arXiv.2412.08821) (not read in full), 'Large Concept Models: Language Modeling in a Sentence Representation Space', 21 authors, preprint.
- **Read:** abstract only.
- **Summary:** a language model that works on an explicit higher-level unit, called a concept, in place of tokens. In this study a concept is a sentence, represented in a fixed multilingual sentence-embedding space, and the model predicts the next embedding.

### 2.5 Hierarchies inside neural models

#### Elman 1990: structure in time

- **Citation:** [Elman 1990](https://doi.org/10.1207/s15516709cog1402_1) (not read in full), 'Finding Structure in Time', one author, Cognitive Science 14(2).
- **Read:** abstract only.
- **Summary:** introduces the simple recurrent network, in which the hidden state is fed back as context. Trained to predict the next word of simple sentences, its hidden states cluster hierarchically into word classes, nouns against verbs and then finer groups, with no such classes given.

#### Hewitt 2019: structural probe

- **Citation:** [Hewitt 2019](https://doi.org/10.18653/v1/N19-1419) (not read in full), 'A Structural Probe for Finding Syntax in Word Representations', 2 authors, NAACL 2019.
- **Read:** abstract only.
- **Summary:** tests whether a whole syntax tree is embedded in the word vectors of a network. A linear map is learned under which squared distance between two word vectors matches their distance in the parse tree; such a map exists for contextual models and not for the baselines.

#### Manning 2020: emergent linguistic structure

- **Citation:** [Manning 2020](https://doi.org/10.1073/pnas.1907367117) (not read in full), 'Emergent linguistic structure in artificial neural networks trained by self-supervision', 5 authors, PNAS 117(48).
- **Read:** abstract only.
- **Summary:** an overview by the same group: networks trained only to predict masked words learn a large part of syntactic structure, readable from attention and by the structural probe.

#### Park 2024: geometry of hierarchical concepts

- **Citation:** [Park 2024](https://doi.org/10.48550/arXiv.2406.01506), 'The Geometry of Categorical and Hierarchical Concepts in Large Language Models', 4 authors, ICLR 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** extends the linear representation hypothesis from binary contrasts to categories and hierarchies. After a whitening transformation of the output space, a concept is a vector, a category is a polytope with its members at the vertices, and the step from a parent to a child is orthogonal to the parent's vector.
  - Result: checked on Gemma-2B and LLaMA-3-8B with more than 900 WordNet concepts. Adding a parent vector changes the probability of the parent's tokens and leaves the relative probabilities of its children almost unchanged.
  - Limits stated: final layer only; depends on the whitening.

#### Nava 2026: geometry from co-occurrence

- **Citation:** [Nava 2026](https://doi.org/10.48550/arXiv.2605.23821), 'Hierarchical Concept Geometry in Language Models Emerges from Word Co-occurrence', 2 authors, preprint; listed as a NeurIPS 2026 poster in the paper index I searched.
- **Read:** full text, as an automatic summary.
- **Summary:** a theory of why that geometry appears. Co-occurrence of two words decays roughly exponentially with their distance in the WordNet tree. For such a matrix on a regular tree the eigenvectors can be solved: the first tracks depth, the next split the broadest branches, later ones split finer branches.
  - Result: theoretical vectors, word2vec vectors and the unembeddings of Gemma 2B agree on sampled subtrees under 21 WordNet roots, and the theoretical vectors reproduce the orthogonality tests of Park 2024.
  - Conclusion and limit: co-occurrence statistics are a null hypothesis that any claim of a hierarchy mechanism has to beat; the proof covers static embeddings on regular trees.

#### Sakata 2026: hierarchy across layers

- **Citation:** [Sakata 2026](https://doi.org/10.48550/arXiv.2604.07886) (not read in full), 'Linear Representations of Hierarchical Concepts in Language Models', 5 authors, accepted to EACL 2027 according to the arXiv record.
- **Read:** abstract only.
- **Summary:** linear maps specific to a depth and a domain recover parent-child relations from intermediate layers, for entities of several tokens, in four models and five domains, and interventions along the extracted directions change predictions.

#### Saxe 2019: theory of semantic development

- **Citation:** [Saxe 2019](https://doi.org/10.1073/pnas.1820226116), 'A mathematical theory of semantic development in deep neural networks', 3 authors, PNAS 116(23). Preprint arXiv:1810.10531.
- **Read:** full text, as an automatic summary.
- **Summary:** exact solutions of gradient-descent learning in deep linear networks trained on items and their properties. Learning follows the singular value decomposition of the input-output correlations, strongest mode first, and each mode is learned in a sigmoidal jump. For hierarchically structured data this gives progressive differentiation, animals against plants before robin against sparrow, and predicts the over-generalisation errors seen between stages.
  - Limit stated: linear networks.

#### Chanin 2024: feature absorption

- **Citation:** [Chanin 2024](https://doi.org/10.48550/arXiv.2409.14507), 'A is for Absorption: Studying Feature Splitting and Absorption in Sparse Autoencoders', 6 authors, NeurIPS 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** when features form a hierarchy, a sparse autoencoder avoids activating parent and child together: the parent's direction is folded into the child's latent, and the parent latent fails to fire on those inputs. The authors prove on a toy model that this solution has lower loss than the intended one.
  - Result: found in every dictionary tested on three models, including hundreds of public ones; the rate grows with sparsity and with dictionary size.

#### Bussmann 2025: Matryoshka dictionaries

- **Citation:** [Bussmann 2025](https://doi.org/10.48550/arXiv.2503.17547), 'Learning Multi-Level Features with Matryoshka Sparse Autoencoders', 4 authors, ICML 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** nested dictionaries of increasing size are trained together, and each prefix must reconstruct the input alone. Early latents then hold general features and later ones refine them.
  - Result: absorption rate 0.05 against 0.49 for the standard method on a first-letter probe; one latent per concept where the standard method uses three on average; slightly worse reconstruction (70% against 72% of variance).
  - Limit stated: tested on a simple hierarchy; about 50% more training time.

### 2.6 Embeddings and text trees

#### Nickel 2017: Poincaré embeddings

- **Citation:** [Nickel 2017](https://doi.org/10.48550/arXiv.1705.08039) (not read in full), 'Poincaré Embeddings for Learning Hierarchical Representations', 2 authors, NIPS 2017.
- **Read:** abstract only.
- **Summary:** embeds the nodes of a hierarchy in a Poincaré ball. In hyperbolic space the volume grows exponentially with the radius, as the number of nodes of a tree does with depth, so a tree fits with little distortion in few dimensions.

#### He 2024: hierarchy encoders

- **Citation:** [He 2024](https://doi.org/10.48550/arXiv.2401.11374) (not read in full), 'Language Models as Hierarchy Encoders', 4 authors, NeurIPS 2024.
- **Read:** abstract only.
- **Summary:** retrains transformer encoders so that their output lies in a Poincaré ball, with losses that cluster related entities and place parents nearer the origin than children.

#### Kemp 2008: discovery of structural form

- **Citation:** [Kemp 2008](https://doi.org/10.1073/pnas.0802631105) (not read in full), 'The discovery of structural form', 2 authors, PNAS 105(31).
- **Read:** abstract only.
- **Summary:** a Bayesian model that chooses, for a data set, both the form of the structure (tree, chain, ring, grid and others, each defined by a graph grammar) and the best instance of that form.

#### Sarthi 2024: RAPTOR

- **Citation:** [Sarthi 2024](https://doi.org/10.48550/arXiv.2401.18059) (not read in full), 'RAPTOR: Recursive Abstractive Processing for Tree-Organized Retrieval', 6 authors, ICLR 2024.
- **Read:** abstract only.
- **Summary:** text chunks are embedded, clustered and summarised by a language model, and the summaries are clustered and summarised again, which gives a tree from passages to abstractions. Retrieval draws from all levels.

#### Edge 2024: GraphRAG

- **Citation:** [Edge 2024](https://doi.org/10.48550/arXiv.2404.16130) (not read in full), 'From Local to Global: A Graph RAG Approach to Query-Focused Summarization', 10 authors, preprint.
- **Read:** abstract only.
- **Summary:** a language model extracts an entity graph from a corpus, the graph is partitioned into communities at several levels, and each community gets a summary. Questions about the corpus as a whole are answered from the summaries.

## 3. Books

No book was opened; each note rests on prior knowledge of its contents.

- [Fellbaum 1998](https://doi.org/10.7551/mitpress/7287.001.0001) (not read in full), 'WordNet: An Electronic Lexical Database', MIT Press. Edited by Christiane Fellbaum. The reference volume on WordNet: the design of the noun, verb and adjective networks and their relations.
- [Cimiano 2006](https://doi.org/10.1007/978-0-387-39252-3) (not read in full), 'Ontology Learning and Population from Text: Algorithms, Evaluation and Applications', one author, Springer. Ontology learning from text as a stack of tasks, from terms and synonyms to concept hierarchies, relations and axioms, with the formal-concept-analysis method of Cimiano 2005 and a treatment of evaluation.
- [Ganter 1999](https://doi.org/10.1007/978-3-642-59830-2) (not read in full), 'Formal Concept Analysis: Mathematical Foundations', 2 authors, Springer. The mathematics of concept lattices. A lattice built from objects and attributes is a DAG in which a concept can have several parents, the alternative to a tree.
- [Rogers 2004](https://doi.org/10.7551/mitpress/6161.001.0001) (not read in full), 'Semantic Cognition: A Parallel Distributed Processing Approach', 2 authors, MIT Press. The connectionist account of semantic knowledge: a network trained on items and properties differentiates concepts from general to specific. The empirical base of Saxe 2019.
- [de la Higuera 2010](https://doi.org/10.1017/CBO9781139194655) (not read in full), 'Grammatical Inference: Learning Automata and Grammars', one author, Cambridge University Press. Learning automata and grammars from strings: identification in the limit, state merging, probabilistic grammars.
- [Manning 1999](https://openalex.org/W1574901103) (not read in full), 'Foundations of Statistical Natural Language Processing', 2 authors, MIT Press. The standard text for n-gram models and smoothing, clustering, hidden Markov models and probabilistic grammars.
- [Griffiths 2024](https://doi.org/10.7551/mitpress/8765.001.0001) (not read in full), 'Bayesian Models of Cognition: Reverse Engineering the Mind', 3 authors, MIT Press. Bayesian models of cognition, including hierarchical Bayesian models and the learning of structural forms.
- [Murphy 2002](https://doi.org/10.7551/mitpress/1602.001.0001) (not read in full), 'The Big Book of Concepts', one author, MIT Press. The psychology of concepts and taxonomies; also listed in the image file.

## 4. For the abstraction DAG

My reading, untested.

| Point of the notes | Closest work here | What it adds |
|---|---|---|
| AND and OR colliders (RC1, note 004) | Solan 2005 | A pattern is an AND over items in THEN order; an equivalence class is an OR. ADIOS creates the two as distinct node types in alternation, and a pattern may hold a class in one of its slots. This is the published counterpart of `(leaves -> branches -> root -> soil) => living_tree` together with `(drawn_tree, living_tree) => tree`. |
| Frequent words (LW1, note 003) | Brown 1992, Teh 2006, Hwang 2025, summaries 124 to 126 and 128 | Three published devices. Keep statistics per class and not per word. Do not keep long contexts for a frequent word, and back off to a shorter context with a principled discount. Or do not make the word a node of its own, and let chunking absorb it into larger units. None of them stores every sample of "the". |
| Knowledge approximation by splitting samples (RC1, note 005) | Teh 2006, summaries 128 and 129 | Splitting a long sample into edges is an n-gram approximation. The smoothing literature says how to recombine short and long statistics so that the specificity of the long sample and the counts of the short ones are both kept. |
| Where levels `k` come from | Nevill-Manning 1997, Solan 2005, de Marcken 1996 | From recursion: a new node may be built from earlier new nodes. The criteria on offer are repetition, statistical significance of a shared sub-path, and description length. |
| Is-a edges from dialogue | Hearst 1992, Snow 2006 | A sentence of the form "X is a Y" is direct evidence for a LINK edge. Snow 2006 shows how to weigh such evidence against the structure already present. |
| Does a learned hierarchy mean anything | Williams 2018 | Test the learned abstraction DAG for stability across runs and orders of presentation, not only for its effect on prediction. ADIOS shares the order dependence. |
| Parent stays active when a child is active | Chanin 2024, Bussmann 2025 | As in the image file: sparse learned codes lose the parent, explicit sample counts do not. |
| Dialogue as observations and actions (LW1, note 003) | none here | Outside this topic; see [[02 Markov decision processes and large language models]]. |

## 5. Related summaries in the library

| Summary | Why it belongs here |
|---|---|
| [[185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm summary]] | Sequitur |
| [[81 Hidden Markov Model Induction by Bayesian Model Merging summary]] | structure by merging states under a Bayesian criterion |
| [[113 The Hierarchical Hidden Markov Model Analysis and Applications summary]] | a hidden Markov model whose states are themselves models |
| [[114 Linear-Time Inference in Hierarchical HMMs summary]] | inference in that model |
| [[124 The Power of Amnesia Learning Probabilistic Automata with Variable Memory Length summary]] | contexts of variable length as a tree |
| [[125 The Context-Tree Weighting Method Basic Properties summary]] | averaging over all context trees |
| [[126 Data Compression Using Adaptive Coding and Partial String Matching summary]] | backing off to shorter contexts |
| [[128 An Empirical Study of Smoothing Techniques for Language Modeling summary]] | smoothing, including Kneser-Ney |
| [[129 A Hierarchical Dirichlet Language Model summary]] | smoothing as a hierarchical prior |
| [[109 Improving Text Classification by Shrinkage in a Hierarchy of Classes summary]] | sharing statistics along a class hierarchy |
| [[111 An Efficient Context-Free Parsing Algorithm summary]] | parsing with a grammar |
| [[112 An Efficient Probabilistic Context-Free Parsing Algorithm that Computes Prefix Probabilities summary]] | its probabilistic form |
| [[120 Learning Higher-Order Sequential Structure with Cloned HMMs summary]] | sequence structure by cloned states |
| [[122 Sequence Memory for Prediction, Inference and Behaviour summary]] | hierarchical sequence memory |
