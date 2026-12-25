# 204 — Using Reward Machines for High-Level Task Specification and Decomposition in Reinforcement Learning

- **Citation:** R. Toro Icarte, T. Klassen, R. Valenzano, S. McIlraith (2018), ICML, PMLR 80, 2107–2116.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://proceedings.mlr.press/v80/icarte18a/icarte18a.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `204 Using Reward Machines for High-Level Task Specification and Decomposition in Reinforcement.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 72; it bears on N10, N11), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Specifies a task by a finite state machine whose transitions are triggered by high-level events and which outputs the reward. Sequences, conditions and loops of subgoals can be expressed.
- Because the machine is known to the learner, experience can be reused across its states, which speeds learning and decomposes the task.

## 1. Similarity

- A goal given from outside as an abstract node, and rewards that depend on what happened before.

## 2. Difference

- The events must be detectable.

## 3. What it can add

- A form for tasks that are more than one goal node: "first A, then B" as a few nodes above the knowledge base.
