# 182 — On Three-Layer Architectures

- **Citation:** E. Gat (1998), in Artificial Intelligence and Mobile Robots, MIT Press, 195–210.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 60; it bears on N1, N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Describes the robot architecture that emerged in several groups independently: a controller of fast feedback loops with no internal state, a sequencer that selects which loops run and remembers the past, and a deliberator that plans and predicts the future.
- The layers run at different speeds, and a slow layer never blocks a fast one.

## 1. Similarity

- Levels from concrete to abstract with different time scales.

## 2. Difference

- An engineering pattern; no learning.

## 3. What it can add

- The arrangement that N13 needs under a deadline: the level that acts does not wait for the level that plans.
