# 198 — Learning to Predict by the Methods of Temporal Differences

- **Citation:** R. Sutton (1988), Machine Learning 3, 9–44.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://incompleteideas.net/papers/sutton-88-with-erratum.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `198 Learning to Predict by the Methods of Temporal Differences.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 69; it bears on Q11, N12), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Instead of waiting for the final outcome, updates each prediction toward the next prediction. Introduces the family TD(λ) with traces that reach back over earlier steps.
- On multi-step problems this uses the data more efficiently than learning from final outcomes alone.

## 1. Similarity

- Values on earlier steps derived from later ones.

## 2. Difference

- Prediction only in this paper.

## 3. What it can add

- The mechanism that carries a late reward back as value, one step at a time, without any change to the reward.
