# 191 — The Option-Critic Architecture

- **Citation:** P.-L. Bacon, J. Harb, D. Precup (2017), AAAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1609.05140> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `191 The Option-Critic Architecture.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 65; it bears on Q9), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Derives gradients for the policy inside an option and for its termination condition, so that options are learned together with the policy over them, without subgoals given in advance.

## 1. Similarity

- Abstract actions learned from reward.

## 2. Difference

- Gradient methods on parametrised functions; the number of options is fixed.

## 3. What it can add

- Shows that the end condition of a macro-step can be learned from value alone; the method itself does not transfer to a count-based store.
