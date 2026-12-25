# 214 — Reinforcement Learning via AIXI Approximation

- **Citation:** J. Veness, K. S. Ng, M. Hutter & D. Silver (2010), 'Reinforcement Learning via AIXI Approximation', arXiv:1007.2049, dated 13 July 2010. Presented at AAAI 2010 (venue from memory). It is the short version of the journal article of summary 60.
- **Full text:** not in `LIBRARY/ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1007.2049> (the address answered on 2026-12-01). The script `LIBRARY/ARTICLES/download_RC1_articles.ps1` saves it as `214 Reinforcement Learning via AIXI Approximation.pdf`.
- **What I used:** the text of the PDF, queried on 2026-12-01 through a tool that answers questions about a page. Not read in full.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (section 3, "own actions are conditions"; section 4, "by earlier prediction success").
- **Relevance to the inference algorithm:** High, for the same reasons as summary 60

## What the article does

- Setting: the agent acts in cycles and receives a percept (observation and reward) after each action. An environment is a sequence of probability functions for percepts given actions.
- Model: a mixture over a class of environment models, each weighted by a prior. The probability of a percept sequence given the action sequence is the prior-weighted sum of what each model gives (its equation 11). Prediction is then a posterior-weighted average, with the weights updated by Bayes' rule.
- The class of models is all prediction suffix trees up to a fixed depth. Context tree weighting computes the mixture over them exactly at a cost that grows with the depth and not with the amount of experience. Simpler trees get a larger prior.
- Action-conditional variant: percepts are coded as bits and predicted; actions are added to the context without any update of the estimators. The model therefore predicts percepts given actions and never predicts the agent's own actions.
- Planning: a Monte Carlo tree search (ρUCT) whose nodes are histories. At a node that ends in an action a percept is sampled from the mixture; at a node that ends in a percept an action is chosen by an upper-confidence rule; unvisited nodes are valued by a random rollout. It can be stopped at any time.
- Because the search runs on the mixture itself, it can in principle prefer actions that gather information.
- Tests: Cheese Maze, Tiger, a 4x4 grid, TicTacToe, biased Rock-Paper-Scissors, Kuhn poker and a partially observable Pacman. The agent reaches the optimum where it is known.
- Limits the authors state: it does poorly when no tree of bounded depth predicts the environment; large trees need very much experience; image or audio input is out of reach.

## 1. Similarity

- Histories are weighted by how well they have predicted, and several context lengths are used at once.
- Values are attached to histories in a search tree, as in the planning graph of the notes.

## 2. Difference

- Bit-level contexts of fixed maximal depth; no abstraction hierarchy and no stored samples.
- No explicit belief over places: the uncertainty is over models.

## 3. What it can add

- A worked answer to "how to weight a history" in which the weights are not set by hand: each context depth is weighted by its past prediction success.
- The rule for the agent's own actions in one line: they extend the context and update nothing.
- A complete, tested pairing of such a predictor with a tree search over histories.
