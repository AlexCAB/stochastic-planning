# 83 — Instance-Based State Identification for Reinforcement Learning

- **Citation:** R. A. McCallum (1995), NeurIPS 7, 377–384.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://papers.neurips.cc/paper/1994/file/d2ed45a52bc0edfa11c2064e9edee8bf-Paper.pdf>. The script `ARTICLES/download_T2_articles.ps1` saves it as `83 Instance-Based State Identification for Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Nearest Sequence Memory. The agent stores its raw experience as one chain of (action, observation, reward) steps.
- To act, it finds the k stored steps whose preceding history matches the current history for the greatest length, averages the stored values of each action over them, and takes the best. Values of the matched steps are then updated.
- Learns tasks with hidden state in few trials. Does not handle noise well, which motivated the author's later statistical methods (U-Tree).

## 1. Similarity

- T2's activation: match the current history against stored sequences, longest match first, and decide from what followed.

## 2. Difference

- Stores values on the steps and updates them by backup, so it is not limited to averaging past returns.
- No probabilities.

## 3. What it can add

- A working design with a raw sequence store. Its use of match length is a ready rule for weighting hypotheses.
- Its weakness under noise is the reason to count and test (summary 82) instead of trusting the longest match.
