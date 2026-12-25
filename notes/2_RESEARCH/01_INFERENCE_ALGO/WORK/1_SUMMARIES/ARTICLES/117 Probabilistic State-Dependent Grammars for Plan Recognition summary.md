# 117 — Probabilistic State-Dependent Grammars for Plan Recognition

- **Citation:** D. Pynadath, M. Wellman (2000), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1301.3888>. The script `ARTICLES/download_T3_articles.ps1` saves it as `117 Probabilistic State-Dependent Grammars for Plan Recognition.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 26; it bears on N7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Describes plans by a probabilistic grammar in which the probability of expanding a goal in a given way depends on a state variable.
- Gives an inference procedure that answers queries about the plan in progress from a prefix of observed actions.

## 1. Similarity

- A hierarchy of expansions whose choice depends on the context.

## 2. Difference

- The grammar is written by hand.

## 3. What it can add

- Context-dependent choice among alternative expansions of the same abstract node: the weights of an "alternatives" node need not be constants.
