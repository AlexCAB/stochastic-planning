# 99 — Sum-Product Networks: A New Deep Architecture

- **Citation:** H. Poon, P. Domingos (2011), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1202.3732>. The script `ARTICLES/download_T3_articles.ps1` saves it as `99 Sum-Product Networks A New Deep Architecture.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 15; it bears on N3, N6, Q4), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines a network of sum nodes and product nodes over indicator variables. A sum node mixes alternatives; a product node combines parts.
- If the children of every sum node cover the same variables and the children of every product node cover different ones, one upward pass computes any marginal exactly, and a downward pass gives all posteriors.

## 1. Similarity

- Old notes distinguish links between nodes in one outcome (AND) and in different outcomes (OR); these are product and sum nodes.

## 2. Difference

- The network is a model in itself, with learned weights; it is not built from stored samples.

## 3. What it can add

- The conditions under which message passing along LINK is exact (the answer to Q4), and the treatment of unobserved variables: all their indicators are set to 1.
