# 59 — Universal Sequential Decisions in Unknown Environments

- **Citation:** M. Hutter (2003), arXiv:cs/0306091. A short version of the AIXI theory; the full account is the book Universal Artificial Intelligence (2005). Venue not checked.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cs/0306091>. The script `ARTICLES/download_T2_articles.ps1` saves it as `59 Universal Sequential Decisions in Unknown Environments.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines the agent–environment loop over complete histories. The environment is a chronological conditional distribution of percepts given actions; no Markov or stationarity assumption.
- For a known environment the best action is given by expectimax over the future (AIμ). For an unknown one, the environment is replaced by a weighted mixture over a class of environments (AIξ, AIXI).
- States optimality properties of the mixture agent.

## 1. Similarity

- The complete model of the interaction over whole histories is the T2 ideal.

## 2. Difference

- Conditional on actions, not joint.
- Best is defined by expectimax, not by selecting a future.
- Not computable in general.

## 3. What it can add

- The corrected definition of the ideal knowledge base (level 0 in analysis 04).
- The mixture answers the first restriction: with limited experience, plan against a weighted set of worlds consistent with it.
