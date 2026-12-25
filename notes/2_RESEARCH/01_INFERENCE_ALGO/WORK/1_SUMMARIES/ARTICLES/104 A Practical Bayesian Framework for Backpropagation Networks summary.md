# 104 — A Practical Bayesian Framework for Backpropagation Networks

- **Citation:** D. MacKay (1992), Neural Computation 4, 448–472.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 18; it bears on Q3), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Treats the weights of a neural network as uncertain, approximates their posterior by a Gaussian around the best weights, and uses it to compare models and to put error bars on predictions.

## 1. Similarity

- None with the structure of the notes.

## 2. Difference

- Concerns uncertainty about parameters, not independence between inputs.

## 3. What it can add

- Relevant only if a neural network does the lowest level of recognition and its confidence has to be trusted.
