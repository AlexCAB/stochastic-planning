# 106 — Contextual Priming for Object Detection

- **Citation:** A. Torralba (2003), International Journal of Computer Vision 53(2), 169–191.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 19; it bears on N3, Q2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Uses global features of a scene to predict which objects are present, where and at what scale, before any object detector is run.
- The detector's local evidence is then combined with this prior by Bayes' rule.

## 1. Similarity

- Context first, local evidence second: the order proposed for Q2.

## 2. Difference

- The context is the whole image at one moment, not a history.

## 3. What it can add

- The factorisation `P(object | local, context) ∝ P(local | object) · P(object | context)` and the practical point that the context also says where to look.
