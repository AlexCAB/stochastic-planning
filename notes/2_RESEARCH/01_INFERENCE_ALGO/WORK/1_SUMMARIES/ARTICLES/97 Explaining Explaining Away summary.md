# 97 — Explaining "Explaining Away"

- **Citation:** M. Wellman, M. Henrion (1993), IEEE Transactions on Pattern Analysis and Machine Intelligence 15, 287–292.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 14; it bears on N6), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Analyses the pattern in which two causes share an effect: once the effect is observed, evidence for one cause lowers the probability of the other.
- Gives the condition on the conditional probabilities under which this happens, and shows that the opposite can also occur.

## 1. Similarity

- `root` under both `tree` and `equation` is this pattern.

## 2. Difference

- Qualitative analysis of one pattern, no algorithm.

## 3. What it can add

- The condition tells when the simple upward pass overestimates a second parent and when it underestimates it.
