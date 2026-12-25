# 51 — Active Inference A Process Theory

- **Citation:** K. Friston, T. FitzGerald, F. Rigoli, P. Schwartenbeck & G. Pezzulo (2017), Neural Computation 29(1), 1–49.
- **Full text:** not in `ARTICLES`. No free PDF link known to me. Page: <https://ueaeprints.uea.ac.uk/id/eprint/61907/>
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read. Details of the model are from memory.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** Medium

## What the article does

- An agent holds a generative model of hidden states, observations and its own policies (sequences of actions).
- Preferences are a prior over observations. Policies are scored by expected free energy, which combines expected preference satisfaction with expected information gain, and actions are sampled from the resulting distribution over policies.
- Derives neuronal update equations and simulates behaviour.

## 1. Similarity

- One generative model that contains the agent's own action sequences, with preferences inside the model.

## 2. Difference

- Policies are whole fixed action sequences, scored by an expectation over outcomes; this avoids choosing a single future.
- Includes a term for information gain, so exploration is built in.
- Hidden states with a given structure; T2 has none.

## 3. What it can add

- A principled exploration term: value an action also by how much it is expected to teach.
- Preferences as a distribution over observations is an alternative to utilities per outcome.
