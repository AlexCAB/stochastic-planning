# 132 — Continuous Time Bayesian Networks

- **Citation:** U. Nodelman, C. Shelton, D. Koller (2002), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1301.0591> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `132 Continuous Time Bayesian Networks.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 33; it bears on N7, Q5), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Models a set of discrete variables that change in continuous time. Each variable has a rate matrix for its own changes that depends on the current values of its parents.
- The graph may contain cycles, because it describes influence on rates and not a distribution at one instant.

## 1. Similarity

- A directed cyclic graph over values, with events instead of time slices.

## 2. Difference

- Needs rates, hence durations; the notes keep order only.

## 3. What it can add

- An existing model in which cycles are unproblematic because time is explicit. Worth citing in the manuscript's comparison with cyclic models.
