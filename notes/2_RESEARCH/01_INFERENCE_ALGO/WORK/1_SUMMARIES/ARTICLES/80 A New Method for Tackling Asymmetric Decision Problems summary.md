# 80 — A New Method for Tackling Asymmetric Decision Problems

- **Citation:** P. A. Thwaites & J. Q. Smith (2017), International Journal of Approximate Reasoning 88, 624–639. arXiv:1510.00186.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1510.00186>. The script `ARTICLES/download_T2_articles.ps1` saves it as `80 A New Method for Tackling Asymmetric Decision Problems.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Turns a chain event graph into a decision model: some vertices are decisions, the others are chance, and utilities are attached.
- Gives a local propagation algorithm that finds the best strategy by backing up expected utility through the graph, and rules that simplify the graph first.
- Aimed at asymmetric problems, where different choices lead to different later variables.

## 1. Similarity

- An outcome-centred graph with decisions and utilities: the PRN planner's nearest published relative.

## 2. Difference

- Model is specified by an analyst, not learned.
- Finite, no cycles.

## 3. What it can add

- Shows the backup on a folded outcome graph: maximum at decision vertices, expectation at chance vertices, done by local messages.
- Chance and decision vertices are different kinds of node. The PRN would need the same marking for action and observation nodes.
