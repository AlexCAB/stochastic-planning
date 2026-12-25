# 121 — Towards a Mathematical Theory of Cortical Micro-circuits

- **Citation:** D. George, J. Hawkins (2009), PLoS Computational Biology 5(10), e1000532.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://journals.plos.org/ploscompbiol/article/file?id=10.1371/journal.pcbi.1000532&type=printable> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `121 Towards a Mathematical Theory of Cortical Micro-circuits.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 28; it bears on N3, N7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Describes hierarchical temporal memory formally. Every node stores coincidence patterns of its inputs and Markov chains over these patterns; a node of the next level sees which chain is active below.
- Recognition is belief propagation in this hierarchy, upward and downward, over space and time.

## 1. Similarity

- Two kinds of grouping at every level: values that occur together and values that follow each other.

## 2. Difference

- A fixed hierarchy of regions; learning is by level.

## 3. What it can add

- A worked design in which "parts" nodes and "chunk in time" nodes alternate, and a statement of the messages between them.
