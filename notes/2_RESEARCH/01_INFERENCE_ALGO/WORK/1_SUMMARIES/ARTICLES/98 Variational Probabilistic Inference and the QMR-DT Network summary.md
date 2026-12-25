# 98 — Variational Probabilistic Inference and the QMR-DT Network

- **Citation:** T. Jaakkola, M. Jordan (1999), Journal of Artificial Intelligence Research 10, 291–322.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1105.5462> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `98 Variational Probabilistic Inference and the QMR-DT Network.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 14; it bears on N6, Q4), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Treats a two-layer network for medical diagnosis: about 600 diseases, marginally independent, above about 4,000 findings combined by noisy-or.
- Exact inference is out of reach for most cases. The paper replaces some findings by variational bounds so that the rest can be handled exactly, and obtains upper and lower bounds on the posteriors.

## 1. Similarity

- Abstract nodes that may all be present, above shared concrete nodes, are this network.

## 2. Difference

- Fixed two layers and a noisy-or assumption.

## 3. What it can add

- Shows that the "all may be present" reading of the LINK graph leads to a hard problem at scale, and offers bounds instead of point values.
