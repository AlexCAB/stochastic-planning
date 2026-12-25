# 87 — Learning Selectively Conditioned Forest Structures with Applications to DBNs and Classification

- **Citation:** B. Ziebart, A. Dey, J. A. Bagnell (2007), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1206.5281>. The script `ARTICLES/download_T3_articles.ps1` saves it as `87 Learning Selectively Conditioned Forest Structures with Applications to DBNs and Classification.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 8; it bears on N6, Q3), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Extends forest-augmented naive Bayes: the forest of dependencies between features may differ from one value of the class to another, and for some class values a feature may be independent of the rest.
- Gives an efficient exact algorithm for the best such structure and applies it to classification and to dynamic Bayesian networks.

## 1. Similarity

- Different abstract nodes over the same concrete nodes can need different dependencies among them, as with `living_tree` and `graph_tree`.

## 2. Difference

- Still a single class variable with exclusive values.

## 3. What it can add

- The form of dependency that Q3 asks about, including the case in which the dependency itself depends on the abstract node.
