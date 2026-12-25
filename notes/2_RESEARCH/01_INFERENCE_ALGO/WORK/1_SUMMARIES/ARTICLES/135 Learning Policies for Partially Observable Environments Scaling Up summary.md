# 135 — Learning Policies for Partially Observable Environments: Scaling Up

- **Citation:** M. Littman, A. Cassandra, L. Kaelbling (1995), ICML, 362–370.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 35; it bears on N13, Q13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Proposes simple approximations for large partially observable problems. The best known, QMDP, solves the fully observable problem and then chooses the action with the highest `Σ b(s) Q(s, a)` for the current belief `b`.
- It works well where uncertainty resolves by itself and fails where the agent has to act in order to find out.

## 1. Similarity

- Active nodes with probabilities and values per action.

## 2. Difference

- Assumes the state is known from the next step on.

## 3. What it can add

- The rule that replaces step 5 of N13: one sum per action over the hypotheses. Also its known limit: it never pays for information.
