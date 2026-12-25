# 64 — Provably Bounded-Optimal Agents

- **Citation:** S. J. Russell & D. Subramanian (1995), Journal of Artificial Intelligence Research 2, 575–609. arXiv:cs/9505103.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cs/9505103>. The script `ARTICLES/download_T2_articles.ps1` saves it as `64 Provably Bounded-Optimal Agents.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Replaces 'the best action' by 'the best program': an agent is bounded-optimal if no other program running on the same machine does better in the given environment.
- Shows how to construct such agents for a class of machines and real-time environments, and defines an asymptotic version that is easier to use.

## 1. Similarity

- Addresses T2's third restriction: limited time to respond.

## 2. Difference

- Optimises over programs for a fixed architecture; T2 lists optimisations informally.

## 3. What it can add

- A definition of success under a deadline: reward obtained by the whole agent including its thinking time, measured per round.
- Justifies comparing variants (depth of look-ahead, number of layers) by measured reward and not by how exact their plans are.
