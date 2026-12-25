# 110 — A Tutorial on Hidden Markov Models and Selected Applications in Speech Recognition

- **Citation:** L. Rabiner (1989), Proceedings of the IEEE 77, 257–286.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www.cs.ubc.ca/~murphyk/Bayes/rabiner.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `110 A Tutorial on Hidden Markov Models and Selected Applications in Speech Recognition.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 22; it bears on N7, Q13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Presents hidden Markov models and their three problems: the probability of an observation sequence (forward algorithm), the most likely state sequence (Viterbi), and learning the parameters (Baum-Welch).
- The forward variable is the joint probability of the observations so far and the present state. It is updated from its previous value at each step.

## 1. Similarity

- Hypotheses about the present place with weights are the forward variable.

## 2. Difference

- States are given and exclusive; no actions.

## 3. What it can add

- The recursion asked for in Q13, and scaling to keep the weights from underflowing in long sequences.
