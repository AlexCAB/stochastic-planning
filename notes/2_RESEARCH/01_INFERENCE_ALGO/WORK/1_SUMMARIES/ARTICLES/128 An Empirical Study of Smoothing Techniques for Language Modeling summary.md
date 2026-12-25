# 128 — An Empirical Study of Smoothing Techniques for Language Modeling

- **Citation:** S. Chen, J. Goodman (1999), Computer Speech & Language 13, 359–394; conference version ACL 1996.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://aclanthology.org/P96-1041.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `128 An Empirical Study of Smoothing Techniques for Language Modeling.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 32; it bears on Q12, Q10), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Compares the methods for estimating the probability of the next word from counts of word sequences when most long sequences were never seen: additive, Katz back-off, Jelinek-Mercer interpolation, Witten-Bell, absolute discounting, Kneser-Ney.
- Interpolating with the shorter context does better than switching to it only when the count is zero, and how much to trust a context should depend on its count.

## 1. Similarity

- The estimate of what follows a context from stored sequences.

## 2. Difference

- Words, very large corpora, no actions.

## 3. What it can add

- The practical answer to Q12 and Q10: interpolate between context lengths, with a weight that grows with the count.
