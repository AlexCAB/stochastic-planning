# 150 — Information Relaxations and Duality in Stochastic Dynamic Programs

- **Citation:** D. Brown, J. Smith, P. Sun (2010), Operations Research 58(4), 785–801.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 42; it bears on N5, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Lets the decision maker use information that would not be available (for example all future chance outcomes) and charges a penalty for using it. The value obtained is an upper bound on the value of any real policy.
- With a well-chosen penalty the bound is tight. The gap between the bound and a candidate policy measures how far the policy can be from optimal.

## 1. Similarity

- Choosing an action chain after seeing the whole observation chain (N5).

## 2. Difference

- Used to assess policies in operations research, not inside a search.

## 3. What it can add

- The exact status of the value in N5: an optimistic bound. Bounds of this kind can order and close the search (T3 4.13).
