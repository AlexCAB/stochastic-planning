# 119 — Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of Cognitive Maps

- **Citation:** D. George, R. Rikhye, N. Gothoskar, J. S. Guntupalli, A. Dedieu, M. Lázaro-Gredilla (2021), Nature Communications 12, 2392 (author list from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.nature.com/articles/s41467-021-22559-5.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `119 Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 27; it bears on N7, N9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Gives every observation value a set of hidden states ("clones"). All clones of a value emit that value with certainty; they differ in their transitions. Learning from action-observation sequences assigns different clones to the same observation in different contexts.
- The learned graph serves as a map: the same computation gives localisation, prediction, and plans by message passing. Places that look alike are told apart by how they were reached.

## 1. Similarity

- The note under T1-4.3: several concrete nodes for one IO value.

## 2. Difference

- Clones are allocated in advance and learned by expectation-maximization, not created from stored samples.

## 3. What it can add

- A tested model of exactly the structure the notes propose, with learning and planning. The first source to study for N7 and N9.
