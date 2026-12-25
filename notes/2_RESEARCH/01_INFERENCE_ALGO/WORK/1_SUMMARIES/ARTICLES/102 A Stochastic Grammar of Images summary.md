# 102 — A Stochastic Grammar of Images

- **Citation:** S.-C. Zhu, D. Mumford (2006), Foundations and Trends in Computer Graphics and Vision 2(4), 259–362.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://www.stat.ucla.edu/~sczhu/papers/Reprint_Grammar.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `102 A Stochastic Grammar of Images.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 16; it bears on N3, N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Represents visual knowledge as an And-Or graph. An And-node decomposes an object into parts; an Or-node lists alternative ways to form it. Relations between parts at the same level are added as horizontal edges.
- A particular image is explained by a parse graph: one choice at every Or-node, with the relations that hold. Probabilities are learned from annotated parse graphs.

## 1. Similarity

- Vertical decomposition edges and horizontal relation edges are LINK and relation edges; a parse graph is an outcome.

## 2. Difference

- Space, not time; relations are spatial and contextual, not "then".

## 3. What it can add

- The nearest published representation to the knowledge base of the notes. It keeps the two kinds of abstract node apart and attaches relations to And-nodes.
