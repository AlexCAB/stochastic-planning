# 112 — An Efficient Probabilistic Context-Free Parsing Algorithm that Computes Prefix Probabilities

- **Citation:** A. Stolcke (1995), Computational Linguistics 21(2), 165–201.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://aclanthology.org/J95-2002.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `112 An Efficient Probabilistic Context-Free Parsing Algorithm that Computes Prefix Probabilities.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 23; it bears on N7, Q5, Q13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Adds probabilities to Earley's parser. Every item carries a forward probability (of everything read so far together with this item) and an inner probability (of the part the item itself covers).
- From these it computes, after each symbol, the probability of the prefix and the distribution of the next symbol, and it handles loops in the grammar by a matrix inversion done once.

## 1. Similarity

- Weighted paths through a hierarchy, updated at each event.

## 2. Difference

- Needs a grammar with rule probabilities; the knowledge base has samples.

## 3. What it can add

- The full algorithm behind Q13 when the knowledge base is read as a grammar, including prediction of the next event.
