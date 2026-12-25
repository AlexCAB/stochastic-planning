# 78 — The Dynamic Chain Event Graph

- **Citation:** L. M. Barclay, R. A. Collazo, J. Q. Smith, P. A. Thwaites & A. E. Nicholson (2015), Electronic Journal of Statistics 9, 2130–2169.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://projecteuclid.org/euclid.ejs/1442840119>
- **What I used:** From memory and from descriptions in other papers found by search. Full text not read; the page could not be opened.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Extends chain event graphs (summary 28) to processes that go on without end. The underlying event tree is infinite.
- Vertices whose futures have the same distribution are merged; the resulting graph can be finite and then has cycles. With holding times on the edges it corresponds to a semi-Markov process. Relates the model to dynamic Bayesian networks. (Details from memory.)

## 1. Similarity

- The construction asked about in Q1, in the model family closest to the PRN: an infinite tree of outcomes folded into a cyclic graph.

## 2. Difference

- No actions and no utilities.
- Statistical modelling of cohorts, not an agent.

## 3. What it can add

- A precedent to cite and follow for folding outcome trees into cyclic graphs.
- Bayesian scoring for the merges, inherited from chain event graphs.
