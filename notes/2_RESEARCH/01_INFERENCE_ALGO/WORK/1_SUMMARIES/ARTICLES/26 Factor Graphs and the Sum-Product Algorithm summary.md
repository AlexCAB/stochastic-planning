# 26 — Factor Graphs and the Sum-Product Algorithm

- **Citation:** F. R. Kschischang, B. J. Frey, H.-A. Loeliger (2001), IEEE Transactions on Information Theory 47(2), pp. 498–519. doi:10.1109/18.910572
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). A copy is hosted at <https://www.mit.edu/~6.454/www_fall_2002/lizhong/factorgraph.pdf>
- **What I used:** abstract and introduction excerpts returned by web search, plus prior knowledge of this well-known tutorial. Not re-read in full.
- **Relevance to manuscript:** High (it is the efficient version of the manuscript's inference step)

## What the article does

- Defines a factor graph: a bipartite graph of variable nodes and factor nodes showing how a global function of many variables factors into local functions.
- Presents the sum-product algorithm, a single message-passing rule that computes marginals of the global function: exactly when the factor graph is a tree, approximately and iteratively when it has cycles.
- Shows that many algorithms are instances of it: forward/backward, Viterbi, Pearl's belief propagation, turbo decoding, the Kalman filter, some FFTs.
- Describes transformations of factor graphs (clustering, stretching) that remove cycles at the cost of larger local domains.

## 1. Similarity

- The manuscript states that a factorized PRN "is essentially a factor graph" and that its full-joint algorithm "implements the factor product". This paper is the canonical reference for both objects.
- §4.1 converts Bayesian and Markov networks to factors; Appendix B of this paper does the same.
- Both care about cyclic factor structures.

## 2. Difference

- **What is computed.** Sum-product computes the requested marginals and never forms the joint. The manuscript's algorithm 3.3 multiplies factors together variable by variable into the full joint and only then reads off marginals.
- **Cost.** Sum-product is exponential only in the size of the largest factor (or cluster). Algorithm 3.3 is exponential in the number of variables.
- **Cycles.** Handled by iteration (loopy propagation) or by clustering. The manuscript has no special treatment.
- No notion of typed relations, partial outcomes or learning.

## 3. What it can add to the manuscript

- **The missing summation step.** Algorithm 3.3 is variable elimination without the elimination: it combines the factors that mention a variable and keeps the variable. Summing that variable out whenever it is not part of the query gives exact marginals at a fraction of the cost. This one change answers the Conclusion's admission that the algorithm "will unlikely be used in real-life applications".
- **Message passing for the "local joint".** The Future-work goal of computing a joint over a few variables of interest by touching only a small part of the model is what sum-product does.
- **Loopy propagation** as an approximate method for cyclic PRNs, with clustering as the exact alternative.
- **Citation.** The manuscript cites only Loeliger's 2004 introduction; this is the primary reference and should be added.
