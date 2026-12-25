# 100 — Learning the Structure of Sum-Product Networks

- **Citation:** R. Gens, P. Domingos (2013), ICML, PMLR 28.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://proceedings.mlr.press/v28/gens13.pdf>. The script `ARTICLES/download_T3_articles.ps1` saves it as `100 Learning the Structure of Sum-Product Networks.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 15; it bears on N9, Q9), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Learns a sum-product network top-down from a table of samples. At each step it either splits the variables into groups that are independent of each other (a product node) or clusters the samples into similar groups (a sum node), and recurses.

## 1. Similarity

- Works on a table of samples with counts and produces a hierarchy with two kinds of node.

## 2. Difference

- Batch learning on a fixed set of variables; no sequences.

## 3. What it can add

- A complete procedure for Q9 for the kinds "parts" and "alternatives", with a clear test at each step.
