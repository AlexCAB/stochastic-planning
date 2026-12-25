# 211 — Action Selection Methods using Reinforcement Learning

- **Citation:** M. Humphrys (1997), 'Action selection methods using reinforcement learning', PhD dissertation, University of Cambridge (Trinity Hall). Technical Report UCAM-CL-TR-426, Computer Laboratory, June 1997, 195 pages, doi:10.48456/tr-426. A conference paper with the same title appeared in *From Animals to Animats 4* (SAB-96), 135–144.
- **Full text:** not in `LIBRARY/ARTICLES`: my workspace cannot download files. Public PDF on the author's site: <https://humphryscomputing.com/Publications/h.phd.97.pdf> (the address answered on 2026-12-01). Report page: <https://www.cl.cam.ac.uk/techreports/UCAM-CL-TR-426.html>. The script `LIBRARY/ARTICLES/download_RC1_articles.ps1` saves it as `211 Action Selection Methods using Reinforcement Learning.pdf`.
- **What I used:** roughly the first third of the PDF text (chapters 1 to 5 and the table of contents), queried on 2026-12-01; the web page of chapter 14, queried on 2026-11-30; a search excerpt of chapter 9. The experimental results for W-learning were not in the part I queried.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (source W4, section 6).
- **Relevance to the inference algorithm:** Medium

## What the article does

- The action selection problem: choosing at run time between conflicting goals that are pursued in parallel and may never end. The thesis separates it from the problem of reaching one goal.
- The model: a set of agents inside one body. Each has its own reward function and its own Q-values and could drive the body alone. A switch obeys one of them at each step.
- Rules for the switch, with the author's names:
  - **Maximize the Best Happiness (W = Q):** each agent bids the Q-value of its preferred action; the highest bid wins.
  - **Minimize the Worst Unhappiness (W-learning):** each agent learns how much it loses when it is not obeyed; the agent with most to lose wins.
  - **Maximize Collective Happiness:** take the action with the highest sum of Q-values.
  - **Minimize Collective Unhappiness:** take the action with the lowest sum of losses.
  - Variants with negotiation, and hierarchical Q-learning, in which a switch learns whom to obey from a global reward.
- Test world: a house robot in a grid with dirt, a plug, fire and people. Scores per 100 steps in the part I queried: a single Q-learner 6.285, a hand-written hierarchical program 8.612, hierarchical Q-learning 13.641.
- From chapter 14: under W = Q only one agent is ever in charge; the collective rules can override an individual agent and can dither.

## 1. Similarity

- Several sources of value compete for the single action of each step.
- W = Q is the best-pair rule of N13.5 without the weights: the highest single value decides.

## 2. Difference

- The competing sources are goals that all hold at once. In step 5 of N13 they are alternative readings of which only one is true, and they carry probabilities.
- Learning is model-free; there is no look-ahead.

## 3. What it can add

- Names and definitions for four ways to arbitrate, and an argument against letting the highest single value decide.
- For readings that hold at the same time (4.7, weak spot 6 of the T3 analysis): the rule "obey the one with most to lose" as an alternative to adding values, when the values of different goals are not on one scale.
