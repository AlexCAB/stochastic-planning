# 183 — A Survey of Motion Planning and Control Techniques for Self-Driving Urban Vehicles

- **Citation:** B. Paden, M. Čáp, S. Z. Yong, D. Yershov, E. Frazzoli (2016), IEEE Transactions on Intelligent Vehicles 1, 33–55.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1604.07446>. The script `ARTICLES/download_T3_articles.ps1` saves it as `183 A Survey of Motion Planning and Control Techniques for Self-Driving Urban Vehicles.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-27, plus prior knowledge. Full text not read.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 60; it bears on N1, N10), not the manuscript.
- **Relevance to the inference algorithm:** Low

## What the article does

- Surveys how self-driving cars decide: a route through the road network, a behaviour for the current traffic situation, a trajectory that realises it, and feedback control that follows the trajectory.
- Each level has its own model, time scale and methods.

## 1. Similarity

- The three-level example of N10 is this hierarchy.

## 2. Difference

- The lower levels are continuous and model-based.

## 3. What it can add

- For N1: what the layer below a discrete planner looks like in one of the target systems.
