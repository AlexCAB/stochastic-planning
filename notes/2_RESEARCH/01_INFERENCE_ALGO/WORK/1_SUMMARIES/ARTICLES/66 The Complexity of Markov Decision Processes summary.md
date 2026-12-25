# 66 — The Complexity of Markov Decision Processes

- **Citation:** C. H. Papadimitriou & J. N. Tsitsiklis (1987), Mathematics of Operations Research 12(3), 441–450.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://cir.nii.ac.jp/crid/1360574095180323840>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Complexity of finding the best policy from a known model. Fully observed problems are P-complete (solvable in polynomial time, but hard to parallelise).
- With partial observation and a bounded horizon the problem is PSPACE-complete; with no observation it is NP-complete.

## 1. Similarity

- Concerns the step T2 treats as easy: selecting the best behaviour once the model is complete.

## 2. Difference

- Worst-case results.

## 3. What it can add

- Evidence that a complete base does not make selection cheap when the agent does not see everything.
- The P-completeness result is a caution for the actor design: value computation is inherently sequential in the worst case, so parallel message passing will not always speed it up.
