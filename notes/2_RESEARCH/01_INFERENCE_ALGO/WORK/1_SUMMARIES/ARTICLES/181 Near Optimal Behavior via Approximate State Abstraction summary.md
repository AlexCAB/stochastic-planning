# 181 — Near Optimal Behavior via Approximate State Abstraction

- **Citation:** D. Abel, D. E. Hershkowitz, M. Littman (2016), ICML, PMLR 48.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://proceedings.mlr.press/v48/abel16.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `181 Near Optimal Behavior via Approximate State Abstraction.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 59; it bears on Q9, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Considers abstractions that merge states whose optimal action values, or models, differ by at most ε.
- Proves that the best policy of the abstract problem loses at most an amount proportional to ε in the original problem, for four kinds of approximate abstraction.

## 1. Similarity

- Abstract nodes as classes of situations with nearly the same continuation.

## 2. Difference

- Needs the quantities that define similarity.

## 3. What it can add

- A tolerance for the merging rule in Q9: how unequal two nodes may be before merging them harms decisions. Continues summaries 74 to 76.
