# 58 — Eligibility Traces for Off-Policy Policy Evaluation

- **Citation:** D. Precup, R. S. Sutton & S. Singh (2000), ICML 17, 759–766.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://mlanthology.org/icml/2000/precup2000icml-eligibility/>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Evaluates one policy from episodes produced by another. Each episode is weighted by the product of ratios (probability of each action under the target policy) / (probability under the behaviour policy).
- Introduces per-decision weighting, which lowers variance, and combines it with eligibility traces.

## 1. Similarity

- Uses stored episodes that contain the behaviour's own action frequencies.

## 2. Difference

- Divides the behaviour's action probabilities out explicitly.
- Evaluation only; needs the behaviour's probabilities.

## 3. What it can add

- The exact way to remove habit from whole stored outcomes: divide by the probability of the actions taken.
- A warning: the weights have high variance for long sequences, which is a reason to prefer one-step conditionals.
