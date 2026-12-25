# 145 — Multi-Armed Bandits with Episode Context

- **Citation:** C. Rosin (2011), Annals of Mathematics and Artificial Intelligence 61, 203–230 (journal details from memory).
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://chrisrosin.com/isaim2010final.pdf> (link from memory, not tested). The script `ARTICLES/download_T3_articles.ps1` saves it as `145 Multi-Armed Bandits with Episode Context.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 41; it bears on N2), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- Studies a bandit problem in which a predictor gives, for each episode, a recommendation over the arms. The algorithm (PUCB) uses the recommendation as a bias that fades as trials accumulate.
- A bad recommendation costs little in the long run; a good one saves most of the exploration.

## 1. Similarity

- The habit as a recommendation for the planner.

## 2. Difference

- One decision, no sequence.

## 3. What it can add

- The safe use of the habit named in N2: it orders the search and loses influence as the search collects its own results.
