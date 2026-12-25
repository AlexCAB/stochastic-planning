# 196 — RUDDER: Return Decomposition for Delayed Rewards

- **Citation:** J. Arjona-Medina, M. Gillhofer, M. Widrich, T. Unterthiner, J. Brandstetter, S. Hochreiter (2019), NeurIPS.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1806.07857>. The script `ARTICLES/download_T3_articles.ps1` saves it as `196 RUDDER Return Decomposition for Delayed Rewards.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 69; it bears on Q11), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Trains a network to predict the final return from the sequence so far. The difference between successive predictions is given as reward at that step.
- The redistributed problem has the same optimal policies, and expected future rewards become zero, which makes learning much faster when rewards are long delayed.

## 1. Similarity

- A reward at the end of a sample and the wish to credit earlier steps.

## 2. Difference

- Needs a learned return predictor.

## 3. What it can add

- If rewards are redistributed at all, it has to be by contribution, which is again a difference of predicted values, and not evenly.
