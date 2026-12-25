# 213 — A New Model of Plan Recognition

- **Citation:** R. P. Goldman, C. W. Geib & C. A. Miller (1999), Proceedings of the Fifteenth Conference on Uncertainty in Artificial Intelligence (UAI 1999), 245–254. arXiv:1301.6700.
- **Full text:** not in `LIBRARY/ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/1301.6700> (the address answered on 2026-11-30). The script `LIBRARY/ARTICLES/download_RC1_articles.ps1` saves it as `213 A New Model of Plan Recognition.pdf`.
- **What I used:** the text of the PDF, queried on 2026-11-30 through a tool that answers questions about a page; the abstract (search on 2026-12-01). Not read in full.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (source W6, section 3), and N7 and Q13 of the T3 notes. It is the earlier paper behind summary 118.
- **Relevance to the inference algorithm:** Medium–High

## What the article does

- A probabilistic theory of recognising another agent's plans from its observed actions. Unlike earlier theories it is built around a model of how plans are executed, not around plan graphs as formal objects.
- Execution model: the agent takes up some goals, chooses a method for each, and at every step picks one action from the set of actions that are currently enabled (the pending set). Actions of several plans can be interleaved.
- Three kinds of choice carry probabilities: taking up a goal (possibly depending on the situation), choosing a method for a goal, and picking the next action from the pending set. The examples use equal probabilities for the last two.
- An explanation is a set of such choices that accounts for the observations. Under the abduction scheme the paper adopts (Poole's probabilistic Horn abduction) its probability is the product of the probabilities of its choices. The paper gives no formula of its own; it reports posterior probabilities of goals, which follow by adding up the explanations that contain a goal and normalising.
- It handles the cumulative effect of a sequence of observations, partially ordered and interleaved plans, the effect of context on taking up a plan, and another agent intervening in the execution.
- It is a formal model with a proof-of-concept interpreter. The authors say they offer no efficient algorithm.

## 1. Similarity

- Explanations of the observed sequence with weights, updated as observations arrive. An abstract goal gets the summed weight of the explanations that contain it.
- A hierarchy of goals, methods and actions, like abstract and concrete nodes.

## 2. Difference

- The plan library and its probabilities are given, not learned from samples.
- It recognises what another agent is doing. In the notes the agent recognises its own situation and then acts.

## 3. What it can add

- A clean separation of two cases that the recognition DAG mixes: several plans pursued at once inside one explanation, and several explanations of which one is true.
- The pending set as a way to say which next events are possible when several trajectories run at once.
- A definition of the weight of an explanation as a product of the choices it assumes, which can be compared with the path weight proposed for Q13.
