# 165 — Angelic Semantics for High-Level Actions

- **Citation:** B. Marthi, S. Russell, J. Wolfe (2007), ICAPS.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://www2.eecs.berkeley.edu/Pubs/TechRpts/2007/EECS-2007-89.pdf> (link from memory, not tested). This is the technical report version. The script `ARTICLES/download_T3_articles.ps1` saves it as `165 Angelic Semantics for High-Level Actions.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 51; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Gives a high-level action a description of the set of states it can reach by some refinement ("angelic": the agent chooses the refinement). Exact sets are impractical, so an optimistic and a pessimistic approximation are used.
- An abstract plan that fails under the optimistic description can be discarded; one that succeeds under the pessimistic description is certain to have a concrete refinement.

## 1. Similarity

- Abstract plans evaluated before the concrete level.

## 2. Difference

- No chance; goals, not rewards.

## 3. What it can add

- The condition under which N13's restriction to the chosen abstract plan is safe.
