# 118 — A Probabilistic Plan Recognition Algorithm Based on Plan Tree Grammars

- **Citation:** C. Geib, R. Goldman (2009), Artificial Intelligence 173(11), 1101–1132.
- **Full text:** not in `ARTICLES`. No direct PDF link is known to me. The journal has an open archive, so the article is probably free to read on the publisher's site.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 26; it bears on N7), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Recognises plans from observed actions when several plans are interleaved, steps are only partly ordered and some actions serve more than one plan.
- Keeps explanations: sets of partly built plan trees together with the "pending set" of actions that would continue one of them.

## 1. Similarity

- A forest in which several trees are open at once.

## 2. Difference

- Other agents' plans; no noise in the observation of actions.

## 3. What it can add

- A clean separation of the two cases mixed in the active forest of N7: alternative explanations (different sets of trees) and simultaneous plans (several trees inside one explanation).
