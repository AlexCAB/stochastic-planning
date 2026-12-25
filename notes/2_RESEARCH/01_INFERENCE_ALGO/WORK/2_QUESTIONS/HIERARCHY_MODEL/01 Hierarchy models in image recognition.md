# Hierarchy models in image recognition

- **Topic:** building or learning a semantic abstraction hierarchy as a graph model, in image recognition.
- **Written:** 2026-12-25
- **In one line:** vision uses two hierarchies, a taxonomy of categories and a composition of parts. The first is mostly built by hand, the second is mostly learned implicitly inside deep networks, and explicit graphs that hold both have been learned only at small scale.
- **Companion files:** [[02 Hierarchy models in language modeling]], [[03 Hierarchy models in agent behavior]].

Coverage: works with "full text" under Read reached me as an automatic summary of their full text, not the text itself, so check an exact number against the paper before you reuse it; works marked "(not read in full)" were read as an abstract or as a bibliographic record, and no book was opened. Six works are marked as read from the bibliographic record only, and the notes on them rest on prior knowledge; for Deng 2014 and Marszałek 2008 the pages could not be fetched. Preprints from the last few weeks may be missing; I can search arXiv directly if you need them.

How to read this file:

- Each work is cited as a link to its DOI or, where it has none, to the record or proceedings copy that was retrieved. First author and year are those of the retrieved record, so a conference paper can carry the year of its preprint or of a reissue.
- **Read** says how much of a work was in front of me: an automatic summary of the full text, the abstract only, or the bibliographic record only.
- "Summary 102" and Obsidian links such as [[102 A Stochastic Grammar of Images summary]] point to `WORK/1_SUMMARIES/`. Those summaries were not re-read for this file.
- "The notes" are [[01 RC1 - Initial algorithm]], [[01 PA1 - Initial algorithm]] and [[01 LW1 - Initial algorithm]]. Their terms are used as they stand: abstraction DAG, LINK and THEN edges, AND and OR colliders, levels `k` with `k = 0` the most abstract, samples.
- Section 4 is my own reading of what the literature means for the notes. It is untested.

---

## 1. Essay

### 1.1 Two hierarchies in one graph

A semantic abstraction hierarchy in vision is two different graphs that are easy to confuse. The taxonomic one links a category to a more general category (a husky is a dog), and a node stands for a choice among alternatives. The compositional one links a whole to its parts (a face has eyes, a nose and a mouth in an arrangement), and a node stands for a conjunction. The And-Or graph of [Zhu 2007](https://doi.org/10.1561/0600000018) (not read in full) holds both: And-nodes decompose scenes into objects, parts and primitives, Or-nodes list alternative forms, and horizontal links carry spatial relations (summary 102). Both kinds have roots in perception research. People name objects at a preferred middle level of a taxonomy ([Rosch 1976](https://doi.org/10.1016/0010-0285%2876%2990013-X) (not read in full)), and [Biederman 1987](https://doi.org/10.1037/0033-295X.94.2.115) (not read in full) proposes that objects are recognised as arrangements of a small set of volumetric components.

### 1.2 Taxonomies built by hand

The category taxonomy used in practice was written by lexicographers, not learned from images: [Deng 2009](https://doi.org/10.1109/CVPR.2009.5206848) (not read in full) filled the WordNet noun hierarchy with images, and most later work takes that tree as given. Used as a graph over labels, it buys consistency more than accuracy. [Deng 2014](https://doi.org/10.1007/978-3-319-10590-1_4) (not read in full) encode subsumption and mutual exclusion between labels and restrict a classifier to the label sets that the graph allows. [Bertinetto 2020](https://doi.org/10.1109/CVPR42600.2020.01252) show that hierarchy-aware losses trade a little top-1 accuracy for less severe mistakes, and that the severity of mistakes had stayed nearly constant from AlexNet onwards while the error rate fell. The fixed tree has two known limits. Semantic relations form a DAG, and these losses need a tree. And the lexical tree is not the visual one: [Wan 2020](https://doi.org/10.48550/arXiv.2004.00221) obtain better trees by clustering the output weights of a trained classifier than by taking WordNet.

### 1.3 Taxonomies learned from images

Taxonomies can be learned from images, but the result is a tree of appearance, usually binary, and small. Nonparametric Bayesian models did it first without labels: [Sivic 2008](https://doi.org/10.1109/CVPR.2008.4587622) (not read in full) and [Bart 2008](https://doi.org/10.1109/CVPR.2008.4587620) place each image on a path of a tree whose upper nodes hold shared appearance and whose leaves hold specific appearance. Later work builds the tree from confusions between classes to gain speed ([Griffin 2008](https://doi.org/10.1109/CVPR.2008.4587410) (not read in full)), keeps a class that is hard to separate in both branches ([Marszałek 2008](https://doi.org/10.1007/978-3-540-88693-8_35) (not read in full)), or adds tags or text to the image features ([Li 2010](https://doi.org/10.1109/CVPR.2010.5540027) (not read in full), [Zhang 2016](https://doi.org/10.48550/arXiv.1606.09239) (not read in full)). Recent deep versions keep the same shape: [Wang 2025](https://doi.org/10.48550/arXiv.2509.23602) fit a complete binary tree of prototypes inside a variational autoencoder and name the fixed balanced tree as the main limitation, and [Lang 2026](https://doi.org/10.48550/arXiv.2612.02190) learn the tree in hyperbolic space. These works agree that a hierarchy learned from pixels is a hierarchy of appearance. Apart from Marszałek 2008, none of them returns a DAG.

### 1.4 Part hierarchies learned explicitly

Explicit part-whole graphs have been learned from images, structure included, but only on small benchmarks. [Fidler 2014](https://doi.org/10.48550/arXiv.1408.5516), first presented as [Fidler 2007](https://doi.org/10.1109/CVPR.2007.383269) (not read in full), learn a six-layer vocabulary layer by layer: frequent spatial configurations of lower parts become new parts, the lower layers need no labels, and Or-nodes group the variants of one part. Sharing parts across classes makes the vocabulary grow sublinearly with the number of classes. [Si 2013](https://doi.org/10.1109/TPAMI.2013.35) (not read in full) learn And-Or templates by a recursive pursuit of a dictionary of primitives, parts and objects followed by a compression of the graph, and [Zhu 2008](https://doi.org/10.1007/978-3-540-88688-4_56) (not read in full) learn a compositional model of one object class from cluttered images. [George 2017](https://doi.org/10.1126/science.aag2612) (not read in full) and [Lake 2015](https://doi.org/10.1126/science.aab3050) (not read in full) show the other benefit of an explicit generative hierarchy, learning from few examples. All of these report on small datasets or narrow domains. This search turned up no explicit learner of a compositional graph with results at the scale of ImageNet.

### 1.5 Hierarchies inside trained networks

Deep networks learn both hierarchies without being given either, and current work reads them out afterwards. Along depth, units go from colours and textures to parts and objects ([Zeiler 2014](https://doi.org/10.1007/978-3-319-10590-1_53) (not read in full), [Bau 2017](https://doi.org/10.1109/CVPR.2017.354) (not read in full)). Across classes, the confusions of a trained network follow a class hierarchy ([Bilal 2018](https://doi.org/10.1109/TVCG.2017.2744683) (not read in full)). [Zhang 2018](https://doi.org/10.1609/aaai.v32i1.11819) turn this into a graph: each filter of a pretrained network is split into nodes that stand for one part pattern each, with edges between adjacent layers for co-activation and relative position. Architectures that would represent the parse of an image explicitly remain proposals ([Sabour 2017](https://doi.org/10.48550/arXiv.1710.09829) (not read in full), [Hinton 2023](https://doi.org/10.1162/neco_a_01557)). In image-text models the hierarchy is a property of the embedding space. It can be trained in ([Vendrov 2015](https://doi.org/10.48550/arXiv.1511.06361) (not read in full), [Desai 2023](https://doi.org/10.48550/arXiv.2304.09172), [Pal 2024](https://doi.org/10.48550/arXiv.2410.06912) (not read in full)), and part of it is there without training for it ([Alper 2024](https://doi.org/10.1007/978-3-031-72943-0_13) (not read in full)). [Marin-Llobet 2026](https://doi.org/10.48550/arXiv.2612.36231), a preprint accepted to ICLR 2027, find across 20 vision encoders that the subspace in which a child concept varies lies inside that of its parent, and that language-supervised encoders keep this readable at the output while self-supervised ones lose most of it.

### 1.6 Two recent limits

Two recent results mark the limits of reading the hierarchy out. Nested sparse dictionaries order the features of a network from general to specific ([Zaigrajew 2025](https://doi.org/10.48550/arXiv.2502.20578)). But [Grandien 2026](https://doi.org/10.48550/arXiv.2606.22994), a preprint, find that five of six such methods give only two-level hierarchies and that a child feature tends to suppress its parent instead of firing with it, because sparsity penalises two active features where one would do. And [Tan 2025](https://doi.org/10.48550/arXiv.2505.24840) show that vision-language models that name the leaf category correctly often get its ancestors wrong: 55.0% leaf accuracy against 32.8% for the whole path, for one large open model on plants. The visual features still carry the hierarchy, and the fault lies in the language model.

### 1.7 Open problems

Four things are missing, in order of weight for a model that must learn its hierarchy from experience.

1. One learned graph that holds both the And and the Or structure at scale. The explicit learners of 1.4 stop at small benchmarks, and the models that scale keep the structure implicit.
2. Taxonomies shaped as a DAG. Learned taxonomies are trees.
3. A principled treatment of the gap between visual and semantic similarity.
4. Co-activation of parent and child, which sparse codes work against.

## 2. Articles

### 2.1 Label hierarchies built by hand

#### Deng 2009: ImageNet

- **Citation:** [Deng 2009](https://doi.org/10.1109/CVPR.2009.5206848) (not read in full), 'ImageNet: A large-scale hierarchical image database', 6 authors, CVPR 2009.
- **Read:** abstract only.
- **Summary:** an image database organised by the WordNet noun hierarchy, with the aim of filling most of WordNet's 80,000 noun synsets with checked images. It made a hand-built lexical taxonomy the default label space of image recognition.

#### Deng 2014: label relation graphs

- **Citation:** [Deng 2014](https://doi.org/10.1007/978-3-319-10590-1_4) (not read in full), 'Large-Scale Object Classification Using Label Relation Graphs', 9 authors, ECCV 2014.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** labels are nodes of a graph with two kinds of edge, hierarchy (one label subsumes another) and exclusion (two labels cannot both hold). A probabilistic classifier is restricted to label assignments that are consistent with the graph, which lets training use labels given at any level of the hierarchy. The closest thing in this list to a hand-built semantic graph model over image labels.

#### Bertinetto 2020: better mistakes

- **Citation:** [Bertinetto 2020](https://doi.org/10.1109/CVPR42600.2020.01252), 'Making Better Mistakes: Leveraging Class Hierarchies With Deep Networks', 5 authors, CVPR 2020. Preprint arXiv:1912.09393.
- **Read:** full text, as an automatic summary.
- **Summary:** two drop-in losses that use a class tree. One factorises the class probability along the path from the root and discounts deeper levels; the other spreads label mass to classes near the true one in the tree.
  - Data: tieredImageNet-H (608 classes, 13 levels, from WordNet) and iNaturalist-H (1,010 classes, 8 levels).
  - Result: a trade-off curve between top-1 error and the tree distance of mistakes. On tieredImageNet-H one setting gave 27.68% top-1 error against 27.55% for the standard loss, with clearly less severe mistakes. The gains vanished when the class labels were shuffled.
  - Limit stated: a strict tree is required.

#### Tousch 2012: survey of semantic hierarchies

- **Citation:** [Tousch 2012](https://doi.org/10.1016/j.patcog.2011.05.017) (not read in full), 'Semantic hierarchies for image annotation: A survey', 3 authors, Pattern Recognition 45(1).
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** a survey of how semantic hierarchies were used in image annotation up to 2011. Listed as the entry point to the older literature.

### 2.2 Taxonomies learned from images

#### Sivic 2008: visual class hierarchies

- **Citation:** [Sivic 2008](https://doi.org/10.1109/CVPR.2008.4587622) (not read in full), 'Unsupervised discovery of visual object class hierarchies', 5 authors, CVPR 2008.
- **Read:** abstract only. The description of the model rests on prior knowledge.
- **Summary:** asks whether a hierarchy can be found from visual appearance alone, from unlabeled images, where earlier unsupervised discovery gave a flat partition into classes. Uses a hierarchical topic model in which an image is a path in a tree.

#### Bart 2008: visual taxonomies

- **Citation:** [Bart 2008](https://doi.org/10.1109/CVPR.2008.4587620), 'Unsupervised learning of visual taxonomies', 4 authors, CVPR 2008.
- **Read:** full text, as an automatic summary.
- **Summary:** the TAX model, a nonparametric Bayesian model built on the nested Chinese restaurant process. An image is a bag of visual words generated along a path from the root to a leaf; nodes near the root hold what many images share, nodes near the leaves hold what few share. Inference is by Gibbs sampling.
  - Result: 58% unsupervised accuracy on 13 scene categories; 68% in a supervised variant against 64% for a supervised flat topic model.
  - Limits stated: about 24 hours for 1,300 images; bag-of-words features.

#### Griffin 2008: taxonomies for speed

- **Citation:** [Griffin 2008](https://doi.org/10.1109/CVPR.2008.4587410) (not read in full), 'Learning and using taxonomies for fast visual categorization', 2 authors, CVPR 2008.
- **Read:** abstract only.
- **Summary:** builds a binary classification tree by splitting the set of categories recursively into the two subsets that are confused least, so that the cost of classification grows with the logarithm of the number of categories. The abstract reports 5 to 20-fold speedups; the cost in accuracy was in the part I did not see.

#### Marszałek 2008: relaxed hierarchy

- **Citation:** [Marszałek 2008](https://doi.org/10.1007/978-3-540-88693-8_35) (not read in full), 'Constructing Category Hierarchies for Visual Recognition', 2 authors, ECCV 2008.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** argues that a strict tree forces early decisions that cannot be undone, and builds a relaxed hierarchy in which classes that cannot be separated cleanly at a node are passed to both children. The structure is a DAG.

#### Salakhutdinov 2013: hierarchical-deep models

- **Citation:** [Salakhutdinov 2013](https://doi.org/10.1109/TPAMI.2012.269) (not read in full), 'Learning with Hierarchical-Deep Models', 3 authors, IEEE TPAMI 35(8).
- **Read:** abstract only.
- **Summary:** joins a deep Boltzmann machine with a hierarchical Dirichlet process prior over its top-level features. Categories are grouped into supercategories, and a new category can be learned from very few examples by sharing features with its supercategory.

#### Li 2010: semantivisual hierarchy

- **Citation:** [Li 2010](https://doi.org/10.1109/CVPR.2010.5540027) (not read in full), 'Building and using a semantivisual image hierarchy', 5 authors, CVPR 2010.
- **Read:** abstract only.
- **Summary:** builds an image hierarchy from image features and user tags together, on the argument that hierarchies from either source alone had been of limited use. Evaluated on organising photo collections and on annotation and classification.

#### Zhang 2016: multimodal taxonomies

- **Citation:** [Zhang 2016](https://doi.org/10.48550/arXiv.1606.09239) (not read in full), 'Learning Concept Taxonomies from Multi-modal Data', 6 authors, ACL 2016.
- **Read:** abstract only.
- **Summary:** induces is-a taxonomies from text and images jointly with a probabilistic model over tree structures, trained on existing ontologies and applied to unseen sets of concepts. A bridge to [[02 Hierarchy models in language modeling]].

#### Wan 2020: neural-backed decision trees

- **Citation:** [Wan 2020](https://doi.org/10.48550/arXiv.2004.00221), 'NBDT: Neural-Backed Decision Trees', 9 authors, ICLR 2021.
- **Read:** full text, as an automatic summary.
- **Summary:** replaces the last linear layer of a classifier by a soft decision tree. The tree is induced by clustering the rows of the classifier's weight matrix, and a tree loss trains the network to separate the classes at every inner node.
  - Result: accuracy on a par with the original networks on CIFAR, TinyImageNet and ImageNet; trees induced from weights did better than WordNet trees.
  - Limit stated: inner nodes have no names and need separate labelling.

#### Bilal 2018: class hierarchy in CNNs

- **Citation:** [Bilal 2018](https://doi.org/10.1109/TVCG.2017.2744683) (not read in full), 'Do Convolutional Neural Networks Learn Class Hierarchy?', 5 authors, IEEE TVCG 24(1). Preprint arXiv:1710.06501.
- **Read:** abstract only.
- **Summary:** a visual-analytics study. The confusion patterns of CNN classifiers follow a hierarchy over the classes, and the paper relates that hierarchy to the internal features of the network.
- **Name:** the record gives the first author's family name as Bilal. His name is Bilal Alsallakh, so the paper is also cited as Alsallakh 2018.

#### Wang 2025: deep taxonomic networks

- **Citation:** [Wang 2025](https://doi.org/10.48550/arXiv.2509.23602), 'Deep Taxonomic Networks for Unsupervised Hierarchical Prototype Discovery', 5 authors, NeurIPS 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** a variational autoencoder whose prior is a complete binary tree of Gaussians. The parameters of a parent are a convex combination of those of its children. The authors prove that maximising the evidence bound of this model equals maximising category utility, the measure used by Cobweb (summary 186).
  - Result: 67.97% unsupervised accuracy on CIFAR-10 against 52.98% for TreeVAE; 26.36% against 11.98% on CIFAR-100. The best prototype for an image is often an inner node.
  - Limits stated: the tree is complete and balanced; memory grows with depth.

#### Lang 2026: HyperTree

- **Citation:** [Lang 2026](https://doi.org/10.48550/arXiv.2612.02190), 'HyperTree: Scalable Unsupervised Hierarchy Discovery in Hyperbolic Space', 6 authors, NeurIPS 2026.
- **Read:** full text, as an automatic summary.
- **Summary:** unsupervised discovery of a tree over images in hyperbolic space. A corrected closed form for the lowest common ancestor of two points, a normalised version of Dasgupta's cost as the loss, and triplet sampling whose cost does not grow with the size of the dataset.
  - Result: dendrogram purity 0.934 on ImageNet-1k in 32 dimensions, above the supervised hyperbolic baseline it is compared with.
  - Limit stated: on the two large datasets the backbone was frozen.

### 2.3 Part hierarchies and image grammars

#### Zhu 2007: stochastic image grammar

- **Citation:** [Zhu 2007](https://doi.org/10.1561/0600000018) (not read in full), 'A Stochastic Grammar of Images', 2 authors, Foundations and Trends in Computer Graphics and Vision 2(4).
- **Read:** abstract only. In the library: [[102 A Stochastic Grammar of Images summary]].
- **Summary:** the And-Or graph as a unified representation for many object categories. And-nodes decompose, Or-nodes switch between alternatives, horizontal links carry relations, and a parse graph is one instance drawn from the grammar. The monograph also treats learning of the parameters and of the relation set, and inference that combines bottom-up and top-down steps.

#### Fidler 2014: hierarchy of parts

- **Citation:** [Fidler 2014](https://doi.org/10.48550/arXiv.1408.5516), 'Learning a Hierarchical Compositional Shape Vocabulary for Multi-class Object Representation', 3 authors, preprint.
- **Earlier version:** [Fidler 2007](https://doi.org/10.1109/CVPR.2007.383269) (not read in full), 'Towards Scalable Representations of Object Categories: Learning a Hierarchy of Parts', 2 authors, CVPR 2007.
- **Read:** full text, as an automatic summary, for the 2014 preprint.
- **Summary:** a six-layer compositional shape vocabulary. Layer 1 is fixed oriented edges. Layers 2 and 3 are learned without labels from natural images by promoting frequent pairs of parts to new parts. Layers 4 to 6 are class-specific and learned with bounding boxes. Or-nodes group similar compositions.
  - Result: 66.5% on Caltech-101 with 30 training images; a 15-class model takes 1.6 MB; the vocabulary grows sublinearly with the number of classes.
  - Limits stated: shape contours only; generative, so similar classes give false positives.

#### Zhu 2008: unsupervised structure learning

- **Citation:** [Zhu 2008](https://doi.org/10.1007/978-3-540-88688-4_56) (not read in full), 'Unsupervised Structure Learning: Hierarchical Recursive Composition, Suspicious Coincidence and Competitive Exclusion', 5 authors, ECCV 2008.
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** learns the structure of a hierarchical compositional model for one deformable object class from images in which the object's position is unknown. The title names its two criteria: a composition is proposed when its parts co-occur more often than chance (suspicious coincidence) and kept when it wins against overlapping alternatives (competitive exclusion).

#### Si 2013: And-Or templates

- **Citation:** [Si 2013](https://doi.org/10.1109/TPAMI.2013.35) (not read in full), 'Learning AND-OR Templates for Object Recognition and Detection', 2 authors, IEEE TPAMI 35(9).
- **Read:** abstract only.
- **Summary:** unsupervised learning of an And-Or template with three node types: And-nodes for composition, geometric Or-nodes for deformation and articulation, structural Or-nodes for alternative compositions. Structure and parameters are learned by information projection in two steps: a recursive block pursuit that builds the dictionary of primitives, parts and objects, then a graph compression that shrinks the structure.

#### Riesenhuber 1999: hierarchical model of cortex

- **Citation:** [Riesenhuber 1999](https://doi.org/10.1038/14819) (not read in full), 'Hierarchical models of object recognition in cortex', 2 authors, Nature Neuroscience 2(11).
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** the HMAX model of the ventral stream: layers of template matching, which build selectivity by conjunction, alternate with layers of max pooling, which build invariance by taking the strongest of several alternatives. The hierarchy is fixed by design and not learned.

#### Lake 2015: probabilistic program induction

- **Citation:** [Lake 2015](https://doi.org/10.1126/science.aab3050) (not read in full), 'Human-level concept learning through probabilistic program induction', 3 authors, Science 350(6266).
- **Read:** abstract only.
- **Summary:** a concept, here a handwritten character, is a small program that composes strokes from parts and relations. New concepts are learned from one example and used for classification and for generating new examples.

#### George 2017: recursive cortical network

- **Citation:** [George 2017](https://doi.org/10.1126/science.aag2612) (not read in full), 'A generative vision model that trains with high data efficiency and breaks text-based CAPTCHAs', 12 authors, Science 358(6368).
- **Read:** abstract only.
- **Summary:** a probabilistic generative model of shape in which inference by message passing handles recognition, segmentation and reasoning about occlusion together. Trained on few examples, it breaks text CAPTCHAs. Summary 121 covers earlier work by the same first author.

#### Sabour 2017: capsules

- **Citation:** [Sabour 2017](https://doi.org/10.48550/arXiv.1710.09829) (not read in full), 'Dynamic Routing Between Capsules', 3 authors, NIPS 2017.
- **Read:** abstract only.
- **Summary:** a capsule is a group of units whose activity vector stands for one entity and its pose. Lower capsules predict the pose of higher ones, and a higher capsule becomes active when several predictions agree. An And-relation between parts and whole computed by agreement.

#### Hinton 2023: GLOM

- **Citation:** [Hinton 2023](https://doi.org/10.1162/neco_a_01557), 'How to Represent Part-Whole Hierarchies in a Neural Network', one author, Neural Computation 35(3). Preprint arXiv:2102.12627.
- **Read:** full text, as an automatic summary.
- **Summary:** a design, not an implemented system. Every image location has a column of embeddings, one per level of the part-whole hierarchy. Each embedding is updated from the level below, the level above, its own past and nearby columns. Locations that belong to one part come to hold identical vectors at that level, and these islands of agreement are the nodes of the parse tree.
  - Open points stated: weight sharing across columns, the need for contrastive learning, no experiments.

#### Zhang 2018: explanatory graph

- **Citation:** [Zhang 2018](https://doi.org/10.1609/aaai.v32i1.11819), 'Interpreting CNN Knowledge via an Explanatory Graph', 5 authors, AAAI 2018. Preprint arXiv:1708.01785.
- **Read:** full text, as an automatic summary.
- **Summary:** mines a graph from a pretrained CNN without part labels. One filter is split into several nodes, each a part pattern; an edge links patterns in adjacent layers that fire together in a stable relative position. Learning runs top-down by expectation-maximisation.
  - Result: on VGG-16 a node was a consistent part 95.4% of the time in a human study, against 19.8% for a raw filter.
  - Limit stated: an approximation of the network's knowledge; costly for very deep networks.

### 2.4 Hierarchy in embedding geometry

#### Vendrov 2015: order embeddings

- **Citation:** [Vendrov 2015](https://doi.org/10.48550/arXiv.1511.06361) (not read in full), 'Order-Embeddings of Images and Language', 4 authors, ICLR 2016.
- **Read:** abstract only.
- **Summary:** hypernymy, textual entailment and image captioning are treated as one partial order over words, sentences and images. Embeddings are trained so that the order between two items can be read coordinate-wise.

#### Desai 2023: hyperbolic image-text model

- **Citation:** [Desai 2023](https://doi.org/10.48550/arXiv.2304.09172), 'Hyperbolic Image-Text Representations', 5 authors, ICML 2023.
- **Read:** full text, as an automatic summary.
- **Summary:** MERU, a contrastive image-text model in the Lorentz model of hyperbolic space with learnable curvature. An entailment loss places each image inside a cone projected by its caption.
  - Result: trained on 12 million pairs, it matches or exceeds a CLIP baseline on retrieval and on most zero-shot classification sets, and does better at low dimension (32.3% against 30.2% ImageNet accuracy at 64 dimensions).
  - Limits stated: slightly lower linear-probe quality; not tested at larger scale.

#### Pal 2024: compositional entailment

- **Citation:** [Pal 2024](https://doi.org/10.48550/arXiv.2410.06912) (not read in full), 'Compositional Entailment Learning for Hyperbolic Vision-Language Models', 6 authors, ICLR 2025.
- **Read:** abstract only.
- **Summary:** extends hyperbolic image-text training beyond whole pairs: parts of the image and parts of the caption are added and ordered by entailment against the whole.

#### Alper 2024: emergent hierarchies

- **Citation:** [Alper 2024](https://doi.org/10.1007/978-3-031-72943-0_13) (not read in full), 'Emergent Visual-Semantic Hierarchies in Image-Text Representations', 2 authors, ECCV 2024. Preprint arXiv:2407.08521.
- **Read:** abstract only.
- **Summary:** existing image-text models already show an understanding of visual-semantic hierarchies, the ordering from general to specific among the texts that can describe one image, although they were not trained for it. The paper studies how to probe and use this.

#### Marin-Llobet 2026: nested subspaces

- **Citation:** [Marin-Llobet 2026](https://doi.org/10.48550/arXiv.2612.36231), 'On the Geometry of Hierarchy: An Empirical Study in Vision and Language Transformers', 4 authors, accepted to ICLR 2027 according to the arXiv record.
- **Read:** full text, as an automatic summary.
- **Summary:** tests where and in what shape a semantic tree lives in trained transformers. Each concept is a cloud of activations; the question is whether the principal subspace of a child lies inside that of its parent, with the parent estimated from its other children only.
  - Result: nesting holds in toy models, 20 vision encoders and more than 20 language models. At the output, the subsumption score (does a detector for the parent fire when the detector for the child fires) is 0.83 for a CLIP model, 0.65 to 0.67 for class-supervised ViTs and 0.38 for DINOv2-B.
  - Limits stated: linear spans only; scaling trends are descriptive.

### 2.5 Hierarchies read from trained networks

#### Zeiler 2014: visualising layers

- **Citation:** [Zeiler 2014](https://doi.org/10.1007/978-3-319-10590-1_53) (not read in full), 'Visualizing and Understanding Convolutional Networks', 2 authors, ECCV 2014. Preprint arXiv:1311.2901.
- **Read:** abstract only.
- **Summary:** a method that projects the activity of an inner layer back to the pixels. It made the layered progression of features in a convolutional network visible and was used to improve the architecture.

#### Bau 2017: network dissection

- **Citation:** [Bau 2017](https://doi.org/10.1109/CVPR.2017.354) (not read in full), 'Network Dissection: Quantifying Interpretability of Deep Visual Representations', 5 authors, CVPR 2017. Preprint arXiv:1704.05796.
- **Read:** abstract only.
- **Summary:** scores every hidden unit of a CNN against a labelled set of visual concepts (colours, textures, parts, objects, scenes). Gives a count, per layer, of units that align with a concept of each kind.

#### Zaigrajew 2025: hierarchical sparse autoencoders

- **Citation:** [Zaigrajew 2025](https://doi.org/10.48550/arXiv.2502.20578), 'Interpreting CLIP with Hierarchical Sparse Autoencoders', 3 authors, ICML 2025.
- **Read:** full text, as an automatic summary.
- **Summary:** a Matryoshka sparse autoencoder for CLIP embeddings: several sparsity levels are trained at once, so the first features carry coarse information and later ones add detail.
  - Result: less than 0.1 of the variance unexplained at 80% sparsity; the features were used to expose and edit a gender bias in a classifier.

#### Grandien 2026: do the hierarchies hold

- **Citation:** [Grandien 2026](https://doi.org/10.48550/arXiv.2606.22994), 'Do Sparse Autoencoders Learn Meaningful Concept Hierarchies?', 4 authors, preprint.
- **Read:** full text, as an automatic summary.
- **Summary:** an evaluation protocol for concept hierarchies in sparse autoencoders, at three levels: each concept is interpretable, parents are more abstract than children and siblings are related, and on real inputs an active child implies an active and stronger parent.
  - Result: of six methods on CLIP and DINOv2 features, all but one give two-level hierarchies only. The authors find "soft absorption": the stronger the child, the weaker the parent. Forcing the hierarchy in the architecture gives clean co-activation and poor concepts.
  - Limit stated: all measures are automatic proxies.

#### Tan 2025: language model as bottleneck

- **Citation:** [Tan 2025](https://doi.org/10.48550/arXiv.2505.24840), 'The LLM Bottleneck: Why Open-Source Vision LLMs Struggle with Hierarchical Visual Recognition', 3 authors, CVPR 2026.
- **Read:** full text, as an automatic summary.
- **Summary:** about one million four-choice questions that ask a vision-language model for the category of an image at each level of a taxonomy, over six taxonomies.
  - Result: large gaps between leaf accuracy and accuracy on the whole path, for example 55.00% against 32.82% for Qwen2.5-VL-72B on iNat21-Plant. Linear probes on the visual tokens recover the hierarchy far better than the full model does, and the language models fail on the same questions asked in text.
  - Limit stated: closed models could not be probed.

### 2.6 Perceptual foundations

#### Rosch 1976: basic-level categories

- **Citation:** [Rosch 1976](https://doi.org/10.1016/0010-0285%2876%2990013-X) (not read in full), 'Basic objects in natural categories', 5 authors, Cognitive Psychology 8(3).
- **Read:** bibliographic record only; the note rests on prior knowledge.
- **Summary:** in a taxonomy there is one level, the basic level (chair, not furniture and not kitchen chair), at which people name objects first, at which category members share the most attributes and shape, and which children learn first.

#### Biederman 1987: recognition by components

- **Citation:** [Biederman 1987](https://doi.org/10.1037/0033-295X.94.2.115) (not read in full), 'Recognition-by-components: A theory of human image understanding', one author, Psychological Review 94(2).
- **Read:** abstract only.
- **Summary:** an object is recognised by segmenting its image at concavities into simple volumetric components and matching their arrangement. A set of about 36 components, derived from five edge properties that survive changes of viewpoint, is argued to be enough. The record lists a clarification notice from 1989, which I could not open.

## 3. Books

No book was opened; each note rests on prior knowledge of its contents.

- [Marr 2010](https://doi.org/10.7551/mitpress/9780262514620.001.0001) (not read in full), 'Vision: A Computational Investigation into the Human Representation and Processing of Visual Information', one author, MIT Press; first published 1982. The three levels of analysis, and a sequence of representations from the primal sketch to a 3-D model that is itself a hierarchy of parts.
- [Zhu 2023](https://doi.org/10.1007/978-3-030-96530-3) (not read in full), 'Computer Vision: Statistical Models for Marr's Paradigm', 2 authors, Springer. Textbook of the statistical line behind the image grammar: natural image statistics, textures and textons, the primal sketch, layered and 2.5-D representations, learning by information projection. Background for the lower levels of an image hierarchy.
- [Mumford 2010](https://doi.org/10.1201/b10620) (not read in full), 'Pattern Theory: The Stochastic Analysis of Real-World Signals', 2 authors, A K Peters / CRC Press. Stochastic models of signals in order of growing complexity; the chapter on character recognition introduces grammars and parse trees for images.
- [Ullman 1996](https://doi.org/10.7551/mitpress/3496.001.0001) (not read in full), 'High-Level Vision: Object Recognition and Visual Cognition', one author, MIT Press. Recognition by alignment, visual routines, and a bidirectional model of processing between lower and higher areas.
- [Murphy 2002](https://doi.org/10.7551/mitpress/1602.001.0001) (not read in full), 'The Big Book of Concepts', one author, MIT Press. The psychology of concepts: typicality, taxonomic organisation and the basic level, and how concepts are acquired. Also relevant to the language file.
- [Dickinson 2009](https://doi.org/10.1017/CBO9780511635465) (not read in full), 'Object Categorization: Computer and Human Vision Perspectives', Cambridge University Press. An edited volume on object categorisation, with chapters on hierarchical and compositional models and a history of the problem of abstraction in vision.
- [Goodfellow 2016](https://openalex.org/W2557283755) (not read in full), 'Deep Learning', 3 authors, MIT Press. The chapters on convolutional networks and on representation learning give the standard account of depth as a hierarchy of features.
- In the library: [[03 Probabilistic Graphical Models summary]], for structure learning with hidden variables.

## 4. For the abstraction DAG

My reading, untested.

| Point of the notes | Closest work here | What it adds |
|---|---|---|
| AND and OR colliders at one node (RC1, note 004) | Zhu 2007, Si 2013, Fidler 2014 | And-Or graphs keep the two as separate node types. The notes let one node be both. The published device for that case is an Or-node whose children are And-nodes: one extra node per alternative, and inference stays a dynamic program. |
| Learning LINK edges from samples | Fidler 2014, Zhu 2008 | Bottom-up, one level at a time: a configuration of lower nodes that recurs more often than chance becomes a new node (AND), then configurations that can replace each other are grouped (OR). |
| Number of levels `k` | Wang 2025, Lang 2026 | Fixed, balanced binary trees are current practice and are named as a limitation. Nothing in this list chooses the depth from data. |
| Concrete nodes are dependent (RC1, note 006, Q4) | Zhang 2018, Zhu 2007 | Both keep relations between sibling parts on edges instead of assuming independence. In Zhang 2018 a stable relative position is the test that separates a part from noise. |
| Parent stays active when a child is active | Grandien 2026 | In learned sparse codes the child suppresses the parent. A parent whose probability is the sum over the samples that contain it, as in the notes, cannot fail this way. Worth showing in a test world. |
| Recognition DAG built bottom-up, checked top-down | Zhu 2007, Hinton 2023 | The image grammar combines bottom-up and top-down steps in inference. Hinton 2023 goes further and updates every level from the level below and the level above at each step. |
| Abstract node reached from few observations | Lake 2015, George 2017, Salakhutdinov 2013 | Learning from few examples is the documented advantage of explicit hierarchies over implicit ones. |
| Semantic level against appearance level | Wan 2020, Tan 2025 | A hierarchy learned from appearance differs from the one people name. If the knowledge base is to hold both, the name has to enter as an observation of its own, as in Li 2010 and Zhang 2016. |

## 5. Related summaries in the library

| Summary | Why it belongs here |
|---|---|
| [[102 A Stochastic Grammar of Images summary]] | the And-Or graph |
| [[107 Hierarchical Bayesian Inference in the Visual Cortex summary]] | hierarchy as inference between cortical areas |
| [[121 Towards a Mathematical Theory of Cortical Micro-circuits summary]] | a hierarchy of sequence and spatial pooling nodes |
| [[106 Contextual Priming for Object Detection summary]] | scene context as a level above objects |
| [[99 Sum-Product Networks A New Deep Architecture summary]] | sum and product nodes as Or and And |
| [[100 Learning the Structure of Sum-Product Networks summary]] | learning that structure from data |
| [[186 Knowledge Acquisition via Incremental Conceptual Clustering summary]] | incremental taxonomy learning (Cobweb) |
| [[94 Classification using Hierarchical Naive Bayes Models summary]] | latent nodes above observed features |
| [[93 Latent Variable Discovery in Classification Models summary]] | when to introduce a latent node |
