# 162 — Hierarchical Reinforcement Learning with the MAXQ Value Function Decomposition

- **Citation:** T. Dietterich (2000), Journal of Artificial Intelligence Research 13, 227–303.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/cs/9905014>. The script `ARTICLES/download_T3_articles.ps1` saves it as `162 Hierarchical Reinforcement Learning with the MAXQ Value Function Decomposition.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 49; it bears on N8, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Decomposes a task into a hierarchy of subtasks, each with its own goal and its own relevant part of the state. The value of doing a subtask in a parent is the reward collected inside it plus the value of completing the parent afterwards.
- The learning algorithm converges to a recursively optimal policy: each subtask is optimal given its children, which can be worse than the best policy the hierarchy allows. State abstraction inside subtasks is what makes the hierarchy pay. The Taxi problem is introduced here.

## 1. Similarity

- Plans at several levels in which a lower plan serves one step of a higher one.

## 2. Difference

- The hierarchy is designed by hand.

## 3. What it can add

- Names the loss that N13 incurs by refining each abstract step for itself, and gives a test problem.
