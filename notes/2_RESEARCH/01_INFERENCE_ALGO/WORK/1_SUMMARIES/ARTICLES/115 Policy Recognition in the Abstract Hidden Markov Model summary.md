# 115 — Policy Recognition in the Abstract Hidden Markov Model

- **Citation:** H. Bui, S. Venkatesh, G. West (2002), Journal of Artificial Intelligence Research 17, 451–499.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1106.0672>. The script `ARTICLES/download_T3_articles.ps1` saves it as `115 Policy Recognition in the Abstract Hidden Markov Model.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 25; it bears on N5, N7, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Models an agent that follows a hierarchy of abstract policies: each policy chooses policies of the level below until it ends. The observer sees noisy observations of the state.
- Infers the current policy at every level with a particle filter in which only the levels' end flags are sampled and the rest is computed exactly.

## 1. Similarity

- The hierarchy of abstract actions over concrete ones, and the question "which of them am I in".

## 2. Difference

- Recognition of another agent's plan; the policies are given.

## 3. What it can add

- The belief over "which macro-step is running at each level" as an object, and an efficient way to update it. The agent needs it for its own macro-steps.
