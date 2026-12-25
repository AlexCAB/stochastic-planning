# 23 — Constraint-based Causal Discovery for Non-Linear Structural Causal Models with Cycles and Latent Confounders

- **Citation:** P. Forré, J. M. Mooij (2018), UAI-18, PMLR pp. 268–277. arXiv:1807.03024
- **Full text:** not in `ARTICLES` (found online, could not be downloaded from my workspace). Links: <https://arxiv.org/pdf/1807.03024>, code <https://github.com/caus-am/sigmasep>
- **What I used:** abstract and introduction excerpts returned by web search, plus prior knowledge. Not read in full.
- **Relevance to manuscript:** Low–Medium (companion to summary 06)

## What the article does

- Works within modular structural causal models (mSCMs), a class that handles cycles, latent confounders and non-linear relations.
- Introduces σ-connection graphs, mixed graphs with undirected, bidirected and directed edges plus extra structure, and extends σ-separation to them. σ-separation generalizes d-separation, stays valid with cycles and non-linearity, and reduces to d-separation in the acyclic case.
- Proves σ-separation is closed under marginalization and conditioning, which makes it testable on these graphs.
- Builds what the authors describe as the first causal discovery algorithm that handles non-linear relations, latent confounders, cycles and data from multiple interventional settings together; excludes selection bias and faithfulness violations.
- Proof of concept on synthetic data; the implementation encodes the rules as a logic program.

## 1. Similarity

- Directed cycles accepted as part of the model.
- Graphs with several edge types, as PRN has several relation types.
- Combines evidence from different data sets into one structure.

## 2. Difference

- Causal discovery from independence tests on continuous non-linear data versus counting given relations in discrete data.
- Edge types have fixed formal meanings (direct cause, confounding, selection). PRN relation types are user-defined labels.
- No probabilistic inference over variable values.

## 3. What it can add to the manuscript

- **Closure properties.** The paper treats closure under conditioning and marginalization as the properties that make a graphical class usable. For PRN, closure under conditioning holds by construction (Formula 16 returns a PRN). Closure under marginalization is not discussed and should be, since the unobserved value u is a marginalization device.
- **Fixed semantics for edge types.** PRN's open-ended relation types are flexible but mean nothing to the theory. Reserving a few types with defined probabilistic meaning, as here, would allow theorems that depend on type.
- **Multiple contexts.** The treatment of data from several experimental regimes suggests how PRN could merge outcomes collected under different conditions without pooling them blindly.
- **Assumption list.** The paper states exactly what it excludes. The manuscript would benefit from the same explicit list.
