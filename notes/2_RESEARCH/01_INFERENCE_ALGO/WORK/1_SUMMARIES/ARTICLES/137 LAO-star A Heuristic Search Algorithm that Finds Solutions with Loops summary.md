# 137 — LAO*: A Heuristic Search Algorithm that Finds Solutions with Loops

- **Citation:** E. Hansen, S. Zilberstein (2001), Artificial Intelligence 129, 35–62.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://rbr.cs.umass.edu/shlomo/papers/HZaij01b.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `137 LAO-star A Heuristic Search Algorithm that Finds Solutions with Loops.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 37; it bears on N8, Q7), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Generalises AO*, which finds solutions in the form of a tree for problems with chance, to problems whose solution contains loops, such as Markov decision problems.
- Expands only states reachable under the current best partial policy, and uses dynamic programming on the expanded part. With an admissible heuristic it finds an optimal policy without evaluating the whole state space.

## 1. Similarity

- Search from the present along THEN edges, with loops.

## 2. Difference

- The model is known and the state observed.

## 3. What it can add

- The right kind of search for Q7 in place of A*.
