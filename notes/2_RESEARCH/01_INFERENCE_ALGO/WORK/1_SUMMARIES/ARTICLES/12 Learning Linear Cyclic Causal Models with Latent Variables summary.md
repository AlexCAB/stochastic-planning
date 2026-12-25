# 12 — Learning Linear Cyclic Causal Models with Latent Variables

- **Citation:** A. Hyttinen, F. Eberhardt, P. O. Hoyer (2012), JMLR 13, pp. 3387–3439
- **Full text:** `ARTICLES/12 Learning Linear Cyclic Causal Models with Latent Variables.pdf`
- **What I read:** abstract, introduction, conclusion, definition of the pair condition; remaining detail from prior knowledge
- **Relevance to manuscript:** Low–Medium

## What the article does

- Learns linear causal models that may contain cycles and latent confounders from a set of randomized experiments (the LLC algorithm).
- Gives necessary and sufficient identifiability conditions. The key one is the pair condition: for every ordered pair of variables there must be an experiment that intervenes on the first and observes the second.
- Shows that when the conditions fail, the underdetermination is local, and describes what can still be concluded.
- Tested extensively in simulation and on the DREAM gene-network challenges.

## 1. Similarity

- Cyclic directed models learned from data.
- Combines information from several partial views (experiments) into one model, as the manuscript combines partial outcomes into one network.

## 2. Difference

- Requires interventional data; the manuscript uses passive observations.
- Linear continuous structural equations versus discrete outcomes.
- Provides formal identifiability theory and a completeness proof; the manuscript provides neither.
- Latent confounders are modelled explicitly; the manuscript has only the unobserved value u.

## 3. What it can add to the manuscript

- **A coverage condition for partial outcomes.** The pair condition suggests a direct analogue: state which sets of partial outcomes are sufficient to determine the full joint (for example, every set of variables that interact must co-occur in some outcome). This would turn the informal caveat at the end of §3.3 into a theorem with a clear boundary.
- **Local underdetermination.** The article's treatment of what remains identifiable when conditions fail is the right model for the Future-work "local joint distribution" idea: say which parts of the joint are determined by the data and which are guesses.
- **Benchmarks.** DREAM network-inference data is a recognized test bed for cyclic structure.
- **Comparison baselines.** The paper's simulation protocol (vary graph density, sample size, number of experiments) is a template for an experimental section, which the manuscript lacks.
