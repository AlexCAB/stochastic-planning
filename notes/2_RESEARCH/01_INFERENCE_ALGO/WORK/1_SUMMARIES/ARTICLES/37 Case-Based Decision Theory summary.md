# 37 — Case-Based Decision Theory

- **Citation:** I. Gilboa & D. Schmeidler (1995), Quarterly Journal of Economics 110(3), 605–639.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://econpapers.repec.org/RePEc:oup:qjecon:v:110:y:1995:i:3:p:605-639.>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- A decision theory without states of the world or prior probabilities. Memory holds cases (problem, act, result).
- An act is valued by the sum, over remembered cases in which it was chosen, of similarity(current problem, past problem) × utility(result). The act with the highest sum is chosen.
- Adds an aspiration level: results below it count as negative, which makes the agent try other acts. Gives axioms for the rule.

## 1. Similarity

- The same raw material as the PRN planner: stored samples of what was done and what resulted, weighted by how well they match the present.
- No model is fitted; the store is the knowledge.

## 2. Difference

- No probabilities and no world responses: a case is one lump. T2 keeps counts and sequences.
- The sum is not an average, so often-chosen acts gain weight; a later variant uses averages.
- Evaluates only acts that were tried; exploration comes from the aspiration level.

## 3. What it can add

- Similarity weighting is a principled form of partial context matching (T1 analysis 5.1, 8.5).
- The aspiration level is a simple exploration device.
- It has the limits of reading R3 in analysis 04: the value of an act is what happened after it in the past.
