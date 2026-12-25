# 129 — A Hierarchical Dirichlet Language Model

- **Citation:** D. MacKay, L. Bauman Peto (1995), Natural Language Engineering 1, 289–307.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://www.inference.org.uk/mackay/lang4.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `129 A Hierarchical Dirichlet Language Model.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 32; it bears on Q12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Places a Dirichlet prior on the distribution of the next word in each context, with the context-free distribution as its mean, and infers the prior's strength from the data.
- The resulting prediction is `(count + α · shorter-context estimate) / (total + α)`.

## 1. Similarity

- The formula of T1-8.2 and of the answer to Q12.

## 2. Difference

- Two levels only.

## 3. What it can add

- The meaning of `α`: the number of imaginary samples that the shorter context contributes. It can be estimated instead of set by hand.
