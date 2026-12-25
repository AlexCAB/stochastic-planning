# 24 — Chain Graph Models and their Causal Interpretations

- **Citation:** S. L. Lauritzen, T. S. Richardson (2002), Journal of the Royal Statistical Society B 64(3), pp. 321–348. doi:10.1111/1467-9868.00340
- **Full text:** not in `ARTICLES`. The search found only the publisher record and abstract; no freely available copy turned up.
- **What I used:** the published abstract plus prior knowledge of the paper. Not read in full.
- **Relevance to manuscript:** Medium

## What the article does

- Chain graphs contain both directed and undirected edges and generalize DAGs and undirected graphs.
- Warns that their apparent simplicity hides subtle independence semantics, and that several intuitive readings of chain graphs are wrong and lead to flawed use of background knowledge in model selection.
- Gives a valid interpretation: the distribution of a chain graph arises as the equilibrium distribution of a dynamic model with feedback (in effect, a Gibbs-sampling process within each undirected block).
- Derives from this a theory of intervention extending the DAG case.
- Contrasts chain graphs under this reading with the simultaneous-equation models traditionally used for feedback in econometrics.

## 1. Similarity

- **Mixed edge types in one model.** The manuscript allows undirected relations ("both") and directed ones ("2 after 1") in the same network; chain graphs are the classical model with that mix.
- Feedback is the motivating phenomenon in both.
- Both relate one graph to a globally normalized distribution within connected blocks.

## 2. Difference

- Chain graphs forbid partially directed cycles; PRN allows any cycle.
- Chain-graph edges have precise (and several competing) Markov semantics. PRN edges do not.
- The article is about interpretation and intervention; no learning from structured samples.
- Variable-level graph versus value-level relations.

## 3. What it can add to the manuscript

- **A justified reading of mixed edges.** The equilibrium interpretation explains what it means for a symmetric and a directed dependence to coexist. The manuscript could adopt it to say what a PRN with both kinds of relation represents.
- **A caution to heed.** The article's central message is that plausible informal readings of a mixed graph are often wrong. The manuscript should state plainly what an edge in Θ asserts (two values co-occurred with that relation in some outcome) and what it does not (causal influence, or a particular conditional independence).
- **Data-generating process.** Schmidt and Murphy (summary 04) reuse this article's Gibbs-process construction for their cyclic model; the same construction would give PRN a generative story and a sampler.
- **Intervention theory**, if directed relations are to be given causal meaning.
- **Econometric contrast.** Useful for the related-work section, since simultaneous-equation models are the oldest cyclic models.
