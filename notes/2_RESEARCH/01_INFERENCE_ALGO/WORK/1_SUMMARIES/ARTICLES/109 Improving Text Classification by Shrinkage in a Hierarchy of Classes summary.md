# 109 — Improving Text Classification by Shrinkage in a Hierarchy of Classes

- **Citation:** A. McCallum, R. Rosenfeld, T. Mitchell, A. Ng (1998), ICML, 359–367.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 21; it bears on N6, Q12), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- In a hierarchy of classes, replaces the estimate of a word probability in a leaf class by a weighted mixture of the estimates along the path from the leaf to the root.
- The mixture weights are learned by expectation-maximization on held-out data. Classes with few examples gain most.

## 1. Similarity

- A class hierarchy with counts at every level is the LINK hierarchy.

## 2. Difference

- Text classification; the hierarchy is given.

## 3. What it can add

- The fallback formula along LINK: when a concrete node has few samples, mix its estimate with that of its abstract parent, with a weight that depends on the counts.
