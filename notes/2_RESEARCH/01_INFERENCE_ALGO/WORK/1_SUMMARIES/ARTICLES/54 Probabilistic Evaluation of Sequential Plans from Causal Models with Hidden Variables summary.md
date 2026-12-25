# 54 — Probabilistic Evaluation of Sequential Plans from Causal Models with Hidden Variables

- **Citation:** J. Pearl & J. M. Robins (1995), UAI-95, 444–453. arXiv:1302.4977.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1302.4977>. The script `ARTICLES/download_T2_articles.ps1` saves it as `54 Probabilistic Evaluation of Sequential Plans from Causal Models with Hidden Variables.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Asks when the effect of a plan, a set of actions taken together or in sequence, can be computed from passive observations of a system in which some variables are unmeasured.
- Gives a graphical criterion for identifiability and, when it holds, a closed formula for the probability that the plan reaches its goal (a sequential adjustment formula).

## 1. Similarity

- The question behind T2: what does a store of recorded sequences say about a plan that is yet to be executed?

## 2. Difference

- Data come from some other agent; variables the past agent used may be hidden.
- Causal diagrams, not sample stores.

## 3. What it can add

- The condition for the base to be usable: the context used for counting must contain what past choices depended on. For the agent's own complete history it holds.
- The formula: the plan's value is built from conditionals of each observation given its past, never from the joint conditioned on later actions.
