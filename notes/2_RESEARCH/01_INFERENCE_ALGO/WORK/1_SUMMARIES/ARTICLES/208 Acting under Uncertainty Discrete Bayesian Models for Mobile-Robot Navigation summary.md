# 208 — Acting under Uncertainty Discrete Bayesian Models for Mobile-Robot Navigation

- **Citation:** A. R. Cassandra, L. P. Kaelbling & J. A. Kurien (1996), Proceedings of the IEEE/RSJ International Conference on Intelligent Robots and Systems (IROS 1996), vol. 2, 963–972, doi:10.1109/IROS.1996.571080. Also technical report CS-96-17, Brown University, May 1996.
- **Full text:** not in `LIBRARY/ARTICLES`. The report page offers a PDF: <https://cs.brown.edu/research/pubs/techreports/reports/CS-96-17.html>. I did not find the direct address of the PDF (one guess failed), so the article is not in the download script. Save it from that page by hand as `208 Acting under Uncertainty Discrete Bayesian Models for Mobile-Robot Navigation.pdf`.
- **What I used:** the abstract on the report page (2026-11-30 and 2026-12-01); the description of its heuristics and test results in the survey of summary 209 (queried 2026-11-30); prior knowledge. Full text not read.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (source W1, section 5), and through it step 5 of N13 and Q13 of `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md`.
- **Relevance to the inference algorithm:** High

## What the article does

- A robot moves in an office building with discrete states and does not know its position for certain. It keeps a probability for each state (a belief) and updates it after every action and observation. The paper asks how to choose the action from that belief.
- It states the optimal solution as a partially observable Markov decision process and notes that computing it is intractable in general. It therefore compares heuristic rules that use the action values of the fully observable problem.
- The rules, as summary 209 describes them:
  - **Most likely state:** act as the best policy would in the most probable state.
  - **Voting:** each state gives its probability to its own best action; the action with the largest total is taken.
  - **Q-MDP:** take the action with the highest probability-weighted average of the action values.
  - **Action entropy:** if the votes are spread over several actions (their entropy is above a threshold), take the action expected to leave the least entropy in the belief; otherwise vote.
  - **Entropy weighting:** a fifth rule; I did not check its definition.
- The rules are compared in simulation and on a real robot. As summary 209 recounts the results: the most-likely-state rule was the most robust across office layouts; voting did poorly when the starting belief was uniform; Q-MDP did poorly when the start was uncertain and sometimes stayed in place in a loop.

## 1. Similarity

- The situation of step 5 of N13: several readings of the present with weights, stored values of the actions under each reading, and one action to choose.
- The multiplied form of N13.5 chooses what the first two rules choose in both cases of example E (see the RC1 note, section 5.2).

## 2. Difference

- The map and all transition and observation probabilities are given. The agent of the notes learns them from samples.
- States are flat places. The notes have a hierarchy of abstract nodes above the concrete ones.
- The action values come from solving the fully observable problem once, offline.

## 3. What it can add

- A catalogue of cheap rules for acting on weighted readings, each with a known failure.
- The action-entropy trigger: look for information only when the readings disagree about what to do, not whenever the present is uncertain.
- Evidence from a real robot that the cheapest rule can be the most robust. This supports keeping "act on the most likely reading" as the answer under a tight deadline.
