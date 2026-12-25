# 125 — The Context-Tree Weighting Method: Basic Properties

- **Citation:** F. Willems, Y. Shtarkov, T. Tjalkens (1995), IEEE Transactions on Information Theory 41, 653–664.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 30; it bears on Q6, Q12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Predicts the next binary symbol by a weighted average over all context trees up to a maximum depth, with an estimator based on counts in each context.
- The average is computed recursively in time linear in the depth, and its loss is close to that of the best tree in hindsight.

## 1. Similarity

- Counts per context and a fallback between context lengths.

## 2. Difference

- Binary sequences; no values.

## 3. What it can add

- Instead of choosing one context length, mix all of them with weights that follow from how well each has predicted. It is the predictor inside summary 60.
