# 46 — Shaking the foundations delusions in sequence models for interaction and control

- **Citation:** P. A. Ortega, M. Kunesch, G. Delétang, T. Genewein, J. Grau-Moya, J. Veness and others (2021), DeepMind technical report, arXiv:2110.10819.
- **Full text:** not in `ARTICLES`: my workspace cannot download files. Public PDF: <https://arxiv.org/pdf/2110.10819>. The script `ARTICLES/download_T2_articles.ps1` saves it as `46 Shaking the foundations delusions in sequence models for interaction and control.pdf`.
- **What I used:** Abstract or excerpt found by web search on 2026-11-18, plus prior knowledge. Full text not read.
- **Compared with:** the planning idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` and its analysis (`04 T2 - Analysis of Ideal knowledge base.md`), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Explains why sequence models used as agents draw wrong inferences from their own actions ('auto-suggestive delusions'): the model treats an action it generated as evidence about hidden facts, as if an informed expert had chosen it.
- Shows the problem disappears when the model's own actions are treated as causal interventions and observations as ordinary evidence.
- Shows how to train for this with separate factual and counterfactual error signals.

## 1. Similarity

- The T2 activation step sets the agent's own action nodes like observations; this report describes what that causes.

## 2. Difference

- Neural sequence models; latent variables.
- Gives the rule (intervene on actions, condition on observations) without a count-based form.

## 3. What it can add

- The rule for activation: an observed value restricts the outcomes; the agent's own action selects a branch and must not change beliefs about anything the action does not cause.
- The condition in analysis 04, 4.1: the matched context must contain what the past choice depended on.
