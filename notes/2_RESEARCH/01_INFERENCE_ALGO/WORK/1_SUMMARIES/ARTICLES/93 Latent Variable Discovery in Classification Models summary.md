# 93 — Latent Variable Discovery in Classification Models

- **Citation:** N. L. Zhang, T. D. Nielsen, F. V. Jensen (2004), Artificial Intelligence in Medicine 30, 283–299.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 11; it bears on N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines hierarchical naive Bayes models: a tree with the class at the root, the attributes at the leaves and latent variables in between.
- Learns where to put a latent variable and how many values it has, by searching for groups of attributes that remain dependent given the class.

## 1. Similarity

- A latent variable over a group of dependent features is an intermediate abstract node.

## 2. Difference

- The latent nodes are found to improve a classifier, not to shorten a description or to plan.

## 3. What it can add

- A criterion for Q9, kind "parts": create an abstract node where children are correlated beyond what their present parent explains.
