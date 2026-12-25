# 193 — Policy Invariance Under Reward Transformations: Theory and Application to Reward Shaping

- **Citation:** A. Ng, D. Harada, S. Russell (1999), ICML.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 67; it bears on N11, Q11), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Proves that adding `γ·Φ(s′) − Φ(s)` to the reward of every transition, for any function `Φ` of the state, leaves the set of optimal policies unchanged.
- Proves also that, if nothing is known about the dynamics, this is the only form with that guarantee. A good `Φ` is an estimate of the value.

## 1. Similarity

- Q11 asks how to place a final reward on the steps before it.

## 2. Difference

- State observed.

## 3. What it can add

- The answer to Q11: do not spread; if a signal per step is wanted, add a potential difference.
