# 161 — Between MDPs and Semi-MDPs: A Framework for Temporal Abstraction in Reinforcement Learning

- **Citation:** R. Sutton, D. Precup, S. Singh (1999), Artificial Intelligence 112, 181–211.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <http://incompleteideas.net/papers/SPS-aij.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `161 Between MDPs and Semi-MDPs A Framework for Temporal Abstraction in Reinforcement Learning.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 48; it bears on N5, N12, N13), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Defines an option as a set of states in which it can start, a policy that it follows, and a condition for ending. Primitive actions are options that last one step.
- A model of an option gives its expected reward and where it ends. Planning and learning with such models use the ordinary Bellman equations, and options can be interrupted when a better one appears.

## 1. Similarity

- Abstract actions over sequences of concrete ones.

## 2. Difference

- Options are given; state observed.

## 3. What it can add

- The definition of a macro-step used in the T3 proposal (4.5), with its stored model and the discount by duration.
