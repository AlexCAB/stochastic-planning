# 127 — Approximate Information State for Approximate Planning and Reinforcement Learning in Partially Observed Systems

- **Citation:** J. Subramanian, A. Sinha, R. Seraj, A. Mahajan (2022), Journal of Machine Learning Research 23(12), 1–83.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://jmlr.org/papers/volume23/20-1165/20-1165.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `127 Approximate Information State for Approximate Planning and Reinforcement Learning in Partially.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 31; it bears on N7, Q6), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Calls a function of the history an information state if it suffices to predict the expected reward and its own next value. Planning on such a state loses nothing.
- If the two properties hold only approximately, the loss of the resulting policy is bounded in terms of the two errors. The definition is used to learn the compression from data.

## 1. Similarity

- A context of bounded size standing in for the whole history.

## 2. Difference

- Assumes a learned compression function; the bounds are worst-case.

## 3. What it can add

- The test for Q6: a shortened context is acceptable if rewards and the next context can still be predicted from it. Both can be checked on stored samples.
