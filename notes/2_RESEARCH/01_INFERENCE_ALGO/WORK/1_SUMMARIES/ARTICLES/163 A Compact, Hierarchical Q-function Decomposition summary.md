# 163 — A Compact, Hierarchical Q-function Decomposition

- **Citation:** B. Marthi, S. Russell, D. Andre (2006), UAI.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1206.6851>. The script `ARTICLES/download_T3_articles.ps1` saves it as `163 A Compact, Hierarchical Q-function Decomposition.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 50; it bears on N13), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Earlier decompositions that reach the best policy of the hierarchy need an "exit value" term, the value of what happens after a subtask ends, which destroys state abstraction.
- The paper represents the exit value through the parent's value function on the subtask's exit states and passes it to the child, which then needs to distinguish only the ways it can end.

## 1. Similarity

- The abstract plan above gives the lower level a reason to end in one place and not another.

## 2. Difference

- Programmable hierarchies written by hand.

## 3. What it can add

- The repair for the loss named in 162: the level above tells the level below what each way of ending is worth.
