# 212 — An Algorithm for Tracking Multiple Targets

- **Citation:** D. B. Reid (1979), *IEEE Transactions on Automatic Control* 24(6), 843–854, doi:10.1109/TAC.1979.1102177. An earlier version was given at the IEEE Conference on Decision and Control 1978, doi:10.1109/CDC.1978.268125.
- **Full text:** not in `LIBRARY/ARTICLES`. No free copy found. Publisher page: <https://ieeexplore.ieee.org/document/1102177>.
- **What I used:** the abstract (search on 2026-12-01); the account of the algorithm in summary 215; search excerpts of two sets of lecture notes on its later practice (2026-11-30); prior knowledge. Full text not read.
- **Compared with:** `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` (source W5, section 3).
- **Relevance to the inference algorithm:** Medium

## What the article does

- Tracks several targets from measurements that contain false reports and miss real ones. It can start new tracks and handle sets of dependent reports.
- A hypothesis is one complete assignment of all measurements so far: to known targets, to new targets, or to false alarms. Under each hypothesis the state of every target is estimated by a Kalman filter.
- The probability of each hypothesis is computed recursively as measurements arrive, from the density of unknown targets, the density of false reports, the probability of detection and the uncertainty of position.
- To limit the work, targets and measurements are split into independent groups (clusters, from memory) that are solved separately.
- Demonstrated on aircraft tracking.
- Later practice, from the lecture notes and not from the paper: light hypotheses are dropped, similar ones are merged, and with N-scan pruning the currently best hypothesis settles every choice older than N steps.

## 1. Similarity

- A hypothesis is a whole reading of the history, with a probability that is updated at every event. This is weight A of the RC1 note in its "weighted paths" form.
- Decisions about the past are postponed until later data settle them.

## 2. Difference

- States are continuous and each hypothesis carries filters. The notes have discrete places in stored samples.
- The uncertainty is about which measurement belongs to which object. There are no actions and no values.

## 3. What it can add

- Three standard ways to bound the number of weighted histories: drop by weight, merge, settle everything older than N steps.
- Clustering: histories that do not interact are weighted in separate groups, so their numbers add up and do not multiply. Sequence trees of the context that share no nodes could be treated the same way.
