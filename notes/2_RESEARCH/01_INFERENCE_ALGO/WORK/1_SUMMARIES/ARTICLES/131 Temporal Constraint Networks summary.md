# 131 — Temporal Constraint Networks

- **Citation:** R. Dechter, I. Meiri, J. Pearl (1991), Artificial Intelligence 49, 61–95.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 33; it bears on N7, Q5), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Represents events as variables and constraints of the form "B happens between a and b time units after A" as edges. For the simple case (one interval per edge) consistency and the tightest bounds are found by shortest paths.

## 1. Similarity

- THEN edges that carry a delay (old notes).

## 2. Difference

- No probabilities.

## 3. What it can add

- If durations are added to THEN edges, this is the standard way to check that a plan's timing is possible.
