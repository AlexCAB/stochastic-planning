# 120 — Learning Higher-Order Sequential Structure with Cloned HMMs

- **Citation:** A. Dedieu, N. Gothoskar, S. Swingle, W. Lehrach, M. Lázaro-Gredilla, D. George (2019), arXiv:1905.00507 (author list from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1905.00507>. The script `ARTICLES/download_T3_articles.ps1` saves it as `120 Learning Higher-Order Sequential Structure with Cloned HMMs.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 27; it bears on N7, Q6), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines the cloned hidden Markov model and shows that the restriction "each hidden state emits one fixed symbol" makes learning and inference much cheaper than in a general model.
- Learns contexts of variable length without fixing an order, and compares well with n-gram and sequence memory models on text.

## 1. Similarity

- Context held in the identity of the hidden node, not in a stored window of past events.

## 2. Difference

- No actions and no rewards in this paper.

## 3. What it can add

- An answer to Q6: the context does not have to be stored if the current node already says which history led to it.
