# 101 — A Differential Approach to Inference in Bayesian Networks

- **Citation:** A. Darwiche (2003), Journal of the ACM 50, 280–305.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1301.3847> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `101 A Differential Approach to Inference in Bayesian Networks.pdf`.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 15; it bears on Q4, Q14), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Writes the distribution of a Bayesian network as a polynomial in evidence indicators and parameters, represented compactly as an arithmetic circuit.
- The value of the circuit is the probability of the evidence. Its partial derivatives, obtained in one downward pass, give the posterior of every variable and the effect of changing any one piece of evidence.

## 1. Similarity

- Upward pass for the evidence, downward pass for the rest, as the T3 analysis asks for nodes below the top.

## 2. Difference

- The circuit is compiled from a known network.

## 3. What it can add

- The derivatives answer "what if this observation were different" without recomputation, which is useful for incremental update after an event.
