# 186 — Knowledge Acquisition via Incremental Conceptual Clustering

- **Citation:** D. Fisher (1987), Machine Learning 2, 139–172.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://link.springer.com/content/pdf/10.1023/A:1022852608280.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `186 Knowledge Acquisition via Incremental Conceptual Clustering.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 63; it bears on N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Sorts each new observation down a tree of classes. At every node it chooses among placing the observation in an existing child, creating a new child, merging two children or splitting one, by a measure called category utility.
- Category utility rewards classes whose members share attribute values and whose attribute values predict the class.

## 1. Similarity

- Classes with counts of attribute values at every node; incremental.

## 2. Difference

- Attributes and values, no sequences.

## 3. What it can add

- A procedure for the kind "alternatives" in Q9, and a criterion that asks both directions: does the class predict the features, and do the features predict the class.
