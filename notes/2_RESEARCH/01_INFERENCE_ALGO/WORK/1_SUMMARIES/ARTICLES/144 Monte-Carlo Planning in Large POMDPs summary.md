# 144 — Monte-Carlo Planning in Large POMDPs

- **Citation:** D. Silver, J. Veness (2010), NeurIPS 23, 2164–2172.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://papers.neurips.cc/paper/2010/file/edfbe1afcf9246bb0d40eb4d8027d90f-Paper.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `144 Monte-Carlo Planning in Large POMDPs.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 40; it bears on N13, Q13, Q14), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Runs UCT on a tree whose nodes are histories of actions and observations. Each simulation starts from a state sampled from the current belief.
- The same simulations update the belief as a set of particles. After the real action and observation, the matching subtree becomes the new tree.

## 1. Similarity

- A planning graph rooted in the context, extended at each event.

## 2. Difference

- Needs a simulator of the world.

## 3. What it can add

- The remedy for the limit of the sum over hypotheses (it values information), and the tree reuse asked for in Q14.
