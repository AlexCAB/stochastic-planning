# 113 — The Hierarchical Hidden Markov Model: Analysis and Applications

- **Citation:** S. Fine, Y. Singer, N. Tishby (1998), Machine Learning 32, 41–62.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1007469218079.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `113 The Hierarchical Hidden Markov Model Analysis and Applications.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 24; it bears on N5, N7), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines a hidden Markov model whose states can be models of the same kind. An abstract state, when entered, starts a sub-model; when the sub-model reaches its end state, control returns and the abstract state moves on.
- Gives inference and learning algorithms, cubic in the length of the sequence.

## 1. Similarity

- An abstract node that stays current over several concrete events (N7, rule b).

## 2. Difference

- A strict tree of levels; a sub-model belongs to one parent.

## 3. What it can add

- The missing piece of rule (b): an explicit end of the lower sequence, which is the moment the abstract node advances.
