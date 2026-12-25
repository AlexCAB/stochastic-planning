# 124 — The Power of Amnesia: Learning Probabilistic Automata with Variable Memory Length

- **Citation:** D. Ron, Y. Singer, N. Tishby (1996), Machine Learning 25, 117–149.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1026490906255.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `124 The Power of Amnesia Learning Probabilistic Automata with Variable Memory Length.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 30; it bears on Q6, Q12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Learns a prediction suffix tree: for each context a distribution of the next symbol, where a context is extended by one more past symbol only if that changes the distribution enough and the context is frequent enough.
- Proves that such models can be learned efficiently.

## 1. Similarity

- Contexts of different length for different situations.

## 2. Difference

- No actions; symbols only.

## 3. What it can add

- A rule with two thresholds for when a longer context is worth keeping: enough support, and enough difference in what follows.
