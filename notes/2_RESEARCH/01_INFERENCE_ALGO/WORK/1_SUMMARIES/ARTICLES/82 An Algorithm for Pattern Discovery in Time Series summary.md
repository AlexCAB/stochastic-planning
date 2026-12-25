# 82 — An Algorithm for Pattern Discovery in Time Series

- **Citation:** C. R. Shalizi, K. L. Shalizi & J. P. Crutchfield (2002), arXiv:cs/0210025.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cs/0210025>. The script `ARTICLES/download_T2_articles.ps1` saves it as `82 An Algorithm for Pattern Discovery in Time Series.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- An algorithm that estimates causal states (summary 70) from data. It starts with one state and adds structure only when the data require it.
- For histories of growing length, it tests whether the distribution of the next symbol differs from that of the state the history would belong to; if so the history gets another or a new state. A last step makes transitions between states deterministic given the symbol. Converges to the true causal states.

## 1. Similarity

- Builds the folded graph from sequences by counting what follows each context.

## 2. Difference

- No actions (the extension is direct: condition on the action).
- Needs a maximum history length and a significance level.

## 3. What it can add

- The splitting direction of folding: start with one node per situation, split when the histories reaching it continue differently by more than chance.
- A statistical test is the stated criterion for 'differ'.
