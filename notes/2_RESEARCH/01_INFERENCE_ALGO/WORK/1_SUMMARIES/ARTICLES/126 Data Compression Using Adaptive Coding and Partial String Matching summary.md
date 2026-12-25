# 126 — Data Compression Using Adaptive Coding and Partial String Matching

- **Citation:** J. Cleary, I. Witten (1984), IEEE Transactions on Communications 32, 396–402.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 30; it bears on Q12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Predicts the next symbol from counts in the longest context seen before. A part of the probability, the escape, is reserved for symbols not yet seen in that context and is distributed by the next shorter context.

## 1. Similarity

- The fallback from a long context to a short one for continuations never seen.

## 2. Difference

- A compression method; the escape probabilities are heuristic.

## 3. What it can add

- The simplest working form of the fallback asked for in Q12.
