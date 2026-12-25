# 215 — Relationship between Finite Set Statistics and the Multiple Hypothesis Tracker

- **Citation:** E. Brekke & M. Chitre (2018), *IEEE Transactions on Aerospace and Electronic Systems*, doi:10.1109/TAES.2018.2805178. Volume and pages not checked.
- **Full text:** not in `LIBRARY/ARTICLES`: my workspace cannot download files. Accepted manuscript on an institute site: <https://arl.nus.edu.sg/wp-content/publications/Brekke2018_FiniteSetStatistics.pdf> (the address answered on 2026-12-01). The script `LIBRARY/ARTICLES/download_RC1_articles.ps1` saves it as `215 Relationship between Finite Set Statistics and the Multiple Hypothesis Tracker.pdf`.
- **What I used:** the text of the PDF, queried on 2026-12-01 through a tool that answers questions about a page. Not read in full.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (listed under source W5 as the article from which the description of summary 212 was taken).
- **Relevance to the inference algorithm:** Low

## What the article does

- Asks how two approaches to tracking several targets, both called optimal, relate: the multiple hypothesis tracker of summary 212 and the multitarget Bayes filter built on finite set statistics.
- Describes the tracker of summary 212: a hypothesis is a collection of tracks, each a history of measurements. The probability of a hypothesis is computed from that of its parent, with factors for detections and missed detections, for the rate of false reports, for the rate of new targets, and for how well each measurement fits its track.
- Result: the posterior of the Bayes filter can be written as a mixture over association hypotheses with a probability formula that generalises the one of summary 212. With linear Gaussian motion, Poisson false reports and births, and no target death, the two formulas differ in two terms that concern targets that exist but have not been detected yet.
- The tracker of summary 212 is thus the special case in which a target is born when it is first detected. Without births and deaths, and with all hypotheses kept, it equals the Bayes filter.
- The more general form has infinitely many hypotheses, so pruning is unavoidable. In the paper's small example, pruning left 27 hypotheses for the original tracker and 300 for the general form.
- Limits stated: the Gaussian analysis is approximate, and the check is one small simulated scenario.

## 1. Similarity

- Histories with recursively updated probabilities, shown to be a correct form of the Bayesian update under stated assumptions.

## 2. Difference

- A different domain (continuous states, radar-like measurements, no actions), and a question about the foundations of tracking, not about acting.

## 3. What it can add

- Reassurance that keeping weighted histories and updating each from its parent is an exact Bayesian computation as long as no hypothesis is dropped; the approximation lies only in the pruning.
- A reminder to account for what exists but has not been observed yet. For the notes: readings that start at a place the agent has not recognised so far, which the restart share of the T3 analysis (4.7) stands for.
