# 52 — A Method for Using Belief Networks as Influence Diagrams

- **Citation:** G. F. Cooper (1988), UAI-88 (Workshop on Uncertainty in Artificial Intelligence), 55–63.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://mlanthology.org/uai/1988/cooper1988uai-method/>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read. Details from memory.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- Shows how to solve an influence diagram with belief-network inference alone.
- The utility node becomes a binary chance node whose probability of being true is proportional to utility; decision nodes are treated as chance nodes without informative priors; the expected utility of each decision alternative is read from an inference query. Decisions are processed from the last to the first.

## 1. Similarity

- A decision computed from one probabilistic network that contains decisions and utility, which is what T2 wants from the PRN.

## 2. Difference

- Decision nodes get no learned distribution.
- Chance variables are summed before a decision is maximised, in the right order.

## 3. What it can add

- The recipe for putting utility into a PRN: a binary 'good' variable with probability proportional to utility.
- The rule that decision variables must not carry frequencies.
