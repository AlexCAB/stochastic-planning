# 95 — A Computational Model for Combined Causal and Diagnostic Reasoning in Inference Systems

- **Citation:** J. H. Kim, J. Pearl (1983), IJCAI, 190–193.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 12; it bears on N6, Q4), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Extends Pearl's message passing from trees to singly connected networks (polytrees), in which a node may have several parents as long as no two nodes are joined by more than one path.
- Each node keeps a message from above (π) and a message from below (λ); its belief is their product. The message to one parent depends on the messages from the other parents.

## 1. Similarity

- LINK edges with shared children are this kind of graph when there are no loops.

## 2. Difference

- Needs both directions of messages; the notes send messages upward only.

## 3. What it can add

- States exactly what the upward pass of N6 is missing: at a shared child, what is sent to one parent must take the other parents into account.
