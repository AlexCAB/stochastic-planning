# 187 — From Skills to Symbols: Learning Symbolic Representations for Abstract High-Level Planning

- **Citation:** G. Konidaris, L. Kaelbling, T. Lozano-Pérez (2018), Journal of Artificial Intelligence Research 61, 215–289.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://jair.org/index.php/jair/article/download/11175/26380> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `187 From Skills to Symbols Learning Symbolic Representations for Abstract High-Level Planning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 64; it bears on N9, N10, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Asks which symbols an agent needs in order to plan with a given set of skills. The answer: the symbols must be able to express, for each skill, the set of states in which it can start and the set in which it ends.
- Shows how to learn these sets from experience and to plan with the result, also in a probabilistic version.

## 1. Similarity

- Abstract observation nodes and abstract action nodes built on top of samples.

## 2. Difference

- Skills are given first.

## 3. What it can add

- The order of construction for Q9: macro-steps first, then exactly those abstract observations that tell where a macro-step can start and where it ends. It also grounds goals (N10).
