# 105 — Weight Uncertainty in Neural Networks

- **Citation:** C. Blundell, J. Cornebise, K. Kavukcuoglu, D. Wierstra (2015), ICML.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1505.05424> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `105 Weight Uncertainty in Neural Networks.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 18; it bears on Q3), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Learns an independent Gaussian for every weight of a network by gradient descent on a variational bound ("Bayes by backprop").
- Uses the weight uncertainty for exploration in bandit problems by sampling weights and acting on the sample.

## 1. Similarity

- Sampling a model and acting on it is posterior sampling (summary 63).

## 2. Difference

- The independence assumed is between weights.

## 3. What it can add

- For Q3 nothing. For exploration, an example of acting on a sampled model.
