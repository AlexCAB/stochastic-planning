# 42 — Training Agents using Upside-Down Reinforcement Learning

- **Citation:** R. K. Srivastava, P. Shyam, F. Mutz, W. Jaśkowski & J. Schmidhuber (2019), arXiv:1912.02877.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1912.02877>. The script `ARTICLES/download_T2_articles.ps1` saves it as `42 Training Agents using Upside-Down Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Low–Medium

## What the article does

- Implementation and experiments for summary 41. A behaviour function is trained on a replay buffer of the agent's best episodes; commands for new episodes are set slightly above what has been achieved.
- Competitive with standard methods on some tasks, notably with sparse rewards.

## 1. Similarity

- A loop of act, store the episode, retrain on the store.

## 2. Difference

- Keeps only the best episodes in the buffer. This is the selection that appendix B of analysis 04 warns about.

## 3. What it can add

- An example of a learning loop around a store of episodes.
- A concrete case of keeping 'the most valuable' outcomes, with its optimism.
