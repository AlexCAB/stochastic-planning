# 122 — Sequence Memory for Prediction, Inference and Behaviour

- **Citation:** J. Hawkins, D. George, J. Niemasik (2009), Philosophical Transactions of the Royal Society B 364, 1203–1209.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 28; it bears on N7, N9), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Lists what a sequence memory needs: learning online, handling sequences of variable order, and making several predictions at once.
- Proposes a memory that starts with one state per input and splits a state into several when its successor depends on what came before.

## 1. Similarity

- Splitting a concrete node into several by context.

## 2. Difference

- A sketch with a biological reading; few results.

## 3. What it can add

- The splitting rule: create a second concrete node for a value when its continuations differ by predecessor.
