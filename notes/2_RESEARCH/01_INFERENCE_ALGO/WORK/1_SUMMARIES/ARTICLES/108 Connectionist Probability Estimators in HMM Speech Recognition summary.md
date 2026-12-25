# 108 — Connectionist Probability Estimators in HMM Speech Recognition

- **Citation:** S. Renals, N. Morgan, H. Bourlard, M. Cohen, H. Franco (1994), IEEE Transactions on Speech and Audio Processing 2(1), 161–174.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 20; it bears on N3, Q2), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Combines a neural network that estimates the posterior probability of a speech sound given the acoustic frame with a hidden Markov model over sounds.
- The posterior is divided by the prior of the sound to obtain a scaled likelihood, because the Markov model supplies its own prior from the sequence.

## 1. Similarity

- A per-step recogniser plus a sequence model: vertical and horizontal inference.

## 2. Difference

- The recogniser is a trained network and the sequence model is given.

## 3. What it can add

- The exact rule for Q2: a vertical posterior must be divided by its base rate before it is multiplied by a prediction from the context.
