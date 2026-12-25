# 210 — Olfactory Search

- **Citation:** A. Celani & E. Panizon (2024), 'Olfactory search', arXiv:2405.03374. Both authors at the Abdus Salam International Centre for Theoretical Physics, Trieste. The title is as shown in the search result and the year follows from the arXiv number; neither a date nor a venue was in the text I queried. It reads as a review chapter.
- **Full text:** not in `LIBRARY/ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2405.03374> (the address answered on 2026-12-01). The script `LIBRARY/ARTICLES/download_RC1_articles.ps1` saves it as `210 Olfactory Search.pdf`.
- **What I used:** the text of the PDF, queried on 2026-11-30 and 2026-12-01 through a tool that answers questions about a page. Not read in full.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (source W3, sections 5.1 and 5.4).
- **Relevance to the inference algorithm:** Medium

## What the article does

- The task is to find the source of an odour in a turbulent flow. Detections come in rare bursts separated by clean air, so the signal is sparse and unreliable.
- It is stated as a partially observable decision problem. The hidden part is the position of the source; the belief is a map of probabilities over possible positions, updated by Bayes' rule after each step with a model of the plume.
- Cheap rules for acting on the belief: go to the most probable position; draw one position from the belief and act for it (Thompson sampling); let positions vote for actions; the Q-MDP average.
- Rules that seek information: infotaxis (take the step that most reduces the entropy of the belief); a variant that adds the expected distance to the source, to counter the excessive curiosity of infotaxis; dual mode control (reduce entropy while it is above a threshold, then exploit); a variant that measures entropy over the best actions and not over states.
- Near-optimal solutions: point-based value iteration (Perseus), deep reinforcement learning on beliefs, small finite memories trained by policy gradient.
- Findings it reports: the near-optimal solver beat every heuristic; the Q-MDP rule did relatively well when detections are frequent and Thompson sampling when they are rare; the purely exploiting rules ignore the worth of reducing doubt and can swing back and forth between two equally likely places.
- Open problems it names: search without a model of the observations, and policies that replace the full belief by a compressed memory of the history. It calls the construction of such memories an open problem.

## 1. Similarity

- An agent with rare, noisy observations has to act on weighted readings of what it cannot see.
- The same list of cheap rules as in summary 208, tested in a different domain.

## 2. Difference

- One fixed hidden quantity (where the source is) and a given observation model. In the notes the hidden quantity is the agent's place in its own learned trajectories, and it moves.
- No hierarchy and no learned world model.

## 3. What it can add

- A second, independent comparison of the rules, with the conditions under which each does well.
- Two ready formulas for valuing information: expected reduction of entropy, and that term combined with a term for progress towards the goal.
- The warning about oscillation between equally heavy readings, with the remedy of keeping a chosen action for some time.
- A statement, from another field, that compressing the history into a small memory is unsolved. This is Q6 of the T3 notes.
