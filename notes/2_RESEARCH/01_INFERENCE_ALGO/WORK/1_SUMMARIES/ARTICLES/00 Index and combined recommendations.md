# Article comparison index

Comparison of 28 related articles against the manuscript `ARTICLES/01 Directed Probabilistic Graphical Model.pdf` ("Cyclic Directed Probabilistic Graphical Model: A Proposal Based on Structured Outcomes", the probabilistic relation network, PRN). Each article has its own file in this folder with three sections: similarity, difference, and what it can add to the manuscript.

Prepared 2026-11-14. Part 2, added 2026-11-19 at the end of this file, covers 55 further articles (30–84) that relate to the inference and planning idea and are compared with that idea, not with the manuscript.

## How to read the sourcing

- **Local (02–20):** the PDF is in `ARTICLES`. For each I read the abstract, introduction and conclusion or discussion, and for article 04 also the model sections. I did not read every page; technical detail beyond those parts comes from my prior knowledge of the papers. Each file states what was read.
- **Web (21–29):** not in `ARTICLES`. A quick search found each one, but my workspace cannot download files, so none could be added to `ARTICLES`. These summaries rest on the abstract or excerpts the search returned plus prior knowledge. Links are in each file and in the list at the end.
- **25 (MissNODAG)** rests on the arXiv abstract alone.
- No article was skipped.

## Articles

| # | Article | Source | Relevance | Main thing it offers the manuscript |
|---|---|---|---|---|
| 02 | Spirtes 1995, directed cyclic graphs for feedback models | Local | Medium | Markov properties diverge with cycles; say which one PRN satisfies |
| 03 | Pearl & Dechter 1996, independencies with feedback | Local | Medium–High | d-separation and colliders; exposes a problem in Theorem B |
| 04 | Schmidt & Murphy 2009, discrete cyclic model | Local | **High** | Same family as factorized PRN; interventional meaning for direction |
| 05 | Heckerman et al. 2000, dependency networks | Local | **High** | Gibbs-sampling joint; consistency; real evaluation task |
| 06 | Forré & Mooij 2017, Markov properties with cycles | Local | Medium | Vocabulary of Markov properties; σ-separation |
| 07 | Bongers et al. 2021, cyclic SCM foundations | Local | Medium–Low | Checklist of properties a cyclic model should be tested for |
| 08 | Frey 2003, directed factor graphs | Local | **High** | Direction as normalization; Bayes-ball; expressiveness proof |
| 09 | Boutilier et al. 1996, context-specific independence | Local | Medium–High | Formal definition of value-level independence; compression |
| 10 | Geiger & Heckerman 1996, Bayesian multinets | Local | Medium–High | Precedent for "many graphs, one model"; completeness analysis |
| 11 | Lacerda et al. 2008, cyclic discovery by ICA | Local | Low–Medium | Where relation directions come from when data is flat |
| 12 | Hyttinen et al. 2012, linear cyclic with latents | Local | Low–Medium | Coverage ("pair") condition as model for an identifiability result |
| 13 | Mooij & Heskes 2013, equilibrium data | Local | Low–Medium | Sachs data as a real cyclic benchmark |
| 14 | Park & Raskutti 2016, identifiability with feedback | Local | Low–Medium | Faithfulness vocabulary; sparsity as pruning principle |
| 15 | Améndola et al. 2020, cyclic linear structure learning | Local | Low–Medium | Model dimension and a complexity-penalized score |
| 16 | Sethuraman et al. 2023, NODAGS-Flow | Local | Low–Medium | Invertible flows for the continuous-variable future work |
| 17 | Jin et al. 2025, lagged and instantaneous cyclic causality | Local | Low–Medium | Split lagged from simultaneous relations; Bayesian smoothing |
| 18 | Richardson & Domingos 2006, Markov logic networks | Local | **High** | Log-linear form; lifted templates; query-driven inference |
| 19 | Neville & Jensen 2007, relational dependency networks | Local | Medium–High | Data/model/inference graph terminology; pseudo-likelihood |
| 20 | Ahsan et al. 2022, cyclic relational causal models | Local | Medium | Ground versus lifted graph; sound and complete criterion |
| 21 | Richardson 1996, cyclic discovery algorithm (CCD) | Web | Low–Medium | What "structure learning" normally means; a baseline |
| 22 | Neal 2000, d-separation counterexample | Web | Medium | Test independence theorems on small cases |
| 23 | Forré & Mooij 2018, σ-separation discovery | Web | Low–Medium | Closure under conditioning and marginalization |
| 24 | Lauritzen & Richardson 2002, chain graphs | Web | Medium | Equilibrium reading of mixed directed/undirected edges |
| 25 | Sethuraman et al. 2024, MissNODAG | Web (abstract) | Medium | Missing-data view of the unobserved value u; EM |
| 26 | Kschischang et al. 2001, sum-product | Web | **High** | Marginals without the full joint |
| 27 | Minka & Winn 2008, gates | Web | **High** | Relation type as a selector variable in a factor graph |
| 28 | Smith & Anderson 2008, chain event graphs | Web | **High** | Closest outcome-centred model; compression; Bayesian learning |
| 29 | Friedman et al. 1999, probabilistic relational models | Web | Medium–High | Name clash to resolve; database-backed counting |

## Combined recommendations for the manuscript

Ordered by how much they would change a reviewer's assessment. Numbers in brackets point to the article summaries.

### 1. Position the factorized PRN against existing models
The factorized PRN is a globally normalized product of non-negative tables over a directed, possibly cyclic graph. Schmidt and Murphy [04] published that model for discrete data in 2009, and Markov logic networks [18] are the standard model built from typed relations and counts. The name is also very close to probabilistic relational models [29]. The manuscript cites none of them. It should, and it should state what is new: outcomes of arbitrary shape, several relation types between the same variables, partial observation, and learning with no parametric step. Chain event graphs [28] and multinets [10] are the precedents for the "structured outcome" idea itself.

### 2. Fix or narrow Theorem B
Theorem B claims independence "if and only if" all paths are blocked. The manuscript's own Student-network experiment contradicts the "only if" direction: D and I are independent with nothing observed, yet the factor for G connects them [03]. The "if" direction is the standard undirected-separation result and can be proved properly following [04]. Suggested changes: state it as sufficiency only; name it as an undirected Markov property on the factor graph [02, 06]; split soundness from completeness [20]; and test it numerically on small cases as Neal did [22].

### 3. Give directed relations a meaning
At present a directed relation is a label and has no effect on any probability. Three established ways to make it mean something: interventions that remove the potentials into a node [04]; direction as local normalization of a factor [08]; relation type as a selector variable [27]. Any one would let the title's "directed" be backed by a definition. The equilibrium interpretation in [24] explains how directed and undirected relations can coexist.

### 4. Add one worked directed-cyclic example
Both numerical comparisons use models that Bayesian and Markov networks already handle. One small example with a true directed cycle, with inference carried through, is needed [02, 13]. The Sachs signalling data [04, 13] is the standard real dataset where cycles matter.

### 5. Replace the full-joint algorithm
Algorithm 3.3 is variable elimination without the summation step. Adding it yields marginals directly [26]. For larger or cyclic networks use message passing [08, 26] or Gibbs sampling [05, 19]; query-driven grounding [18] is the "local joint distribution" of Future work.

### 6. Treat partial outcomes as missing data
The unobserved value u, dropped by normalization, assumes non-observation is unrelated to the missing value. State that assumption; consider EM to complete partial outcomes instead of the heuristic join [25]; separate "not applicable" from "not observed" [28]; and give a coverage condition under which the joint is determined [12].

### 7. Move from raw counts to a statistical model
Raw frequencies give zero probability to anything unseen. A log-linear form [04, 18] with a Dirichlet prior or regularization [17, 28] fixes that, supplies a likelihood for held-out evaluation [16], and with the outcome-count formulas read as model dimension gives a complexity-penalized score [15] for fair comparison with BN and MN [13].

### 8. Compress the representation
For the memory problem in Future work: merge outcomes that behave identically [28, 09], group outcomes into classes [10], lift outcomes to templates [18, 29], or compute counts by database query [29].

### 9. Tighten terminology
Use data graph / model graph / inference graph [19] or ground / lifted [20] for the three things currently all called a graph. Say what "structural learning" means here, since elsewhere it means inferring structure from flat data [11, 21]. List assumptions and exclusions explicitly [23], and check the standard properties of a cyclic model one by one [07].

### 10. Continuous variables
The Future-work idea of connecting values by a continuous bijective function matches invertible residual flows [16]; the linear SEM is the simplest case [11].

## Full texts not in ARTICLES

Found online but not saved, because my workspace cannot download files. If you save them yourself, the numbering below matches the summary files.

- 21 Richardson 1996: <https://arxiv.org/abs/1302.3599>
- 22 Neal 2000: <https://arxiv.org/pdf/1106.0237>
- 23 Forré & Mooij 2018: <https://arxiv.org/pdf/1807.03024>
- 24 Lauritzen & Richardson 2002: doi:10.1111/1467-9868.00340 (no free copy found)
- 25 MissNODAG 2024: <https://arxiv.org/abs/2410.18918>
- 26 Kschischang et al. 2001: <https://www.mit.edu/~6.454/www_fall_2002/lizhong/factorgraph.pdf>
- 27 Minka & Winn 2008: <https://papers.nips.cc/paper/3379-gates>
- 28 Smith & Anderson 2008: <https://warwick.ac.uk/fac/sci/statistics/research/crism/papers/paper05-3>
- 29 Friedman et al. 1999: <https://w3.cs.huji.ac.il/~nir/Papers/FGKP1.pdf>

## Notes

- Article 05 in `ARTICLES` is the UAI 2000 conference version. The JMLR 2000 journal version is longer and is the one usually cited.
- arXiv:1302.3595, which the manuscript gives for reference [5], belongs to article 03. The correct ID for Semnani & Robeva is arXiv:2305.06127.

---

# Part 2: articles related to the inference and planning idea (30–84)

Added 2026-11-19. These are the articles cited in `WORK/ANALYSIS/04 T2 - Analysis of Ideal knowledge base.md`. Each has its own file in this folder with the same three sections. The comparison is with the idea in `WORK/ANALYSIS/03 T2 - Ideal knowledge base.md` (an ideal knowledge base as a joint distribution over observations and actions with utilities), not with the manuscript.

## How to read the sourcing

- **No PDF was downloaded and none was read in full.** My workspace has no network access for downloads. For the 34 articles with a public PDF, `ARTICLES/download_T2_articles.ps1` fetches them under names that match the summary numbers; run it on your computer. The links were not tested from here.
- **Web (abstract):** the summary rests on the abstract or the excerpt returned by a web search on 2026-11-18, plus prior knowledge.
- **Web (part read):** 38 only; I read the introduction of the HTML version.
- **Memory:** nothing was looked up. Treat details with care, in particular for 34 and 36.
- arXiv IDs marked "from memory" in the summary files (39, 55, 63, 84) were not verified.
- Not included: books, theses (Kramer 1998, Duff 2002), lecture notes and the encyclopedia entry cited in analysis 04. Smith & Anderson 2008 is summary 28 in part 1.

## Articles

| # | Article | Source | Relevance | Main thing it offers the inference algorithm |
|---|---|---|---|---|
| 30 | Joyce 2000, why we still need the logic of decision | Web (abstract) | Medium | One store of outcomes can stay if actions are supposed causally |
| 31 | Gibbard & Harper 1978, two kinds of expected utility | Memory | Medium | Conditioning on an act versus doing it: the original distinction |
| 32 | Lewis 1981, causal decision theory | Memory | Low–Medium | Weights on world hypotheses must not depend on the act |
| 33 | Binmore 2007, rational decisions in large worlds | Web (abstract) | Medium | The complete base is a small-world ideal |
| 34 | Spohn 1977, no probabilities for acts | Memory | Medium | Acts should have no probabilities in the decision model |
| 35 | Rabinowicz 2002, deliberation and self-prediction | Web (abstract) | Low–Medium | Self-prediction is allowed, but not as input to valuation |
| 36 | Levi 2007, deliberation does crowd out prediction | Memory | Low | The strict position against act probabilities |
| 37 | Gilboa & Schmeidler 1995, case-based decision theory | Web (abstract) | Medium–High | Similarity-weighted cases; aspiration level for exploration |
| 38 | Wyeth & Hutter 2025, joint AIXI | Web (part read) | **High** | The joint model of actions and percepts fails even in the ideal case |
| 39 | Chen et al. 2021, Decision Transformer | Web (abstract) | **High** | The T2 cycle as a sequence model; works near determinism |
| 40 | Janner et al. 2021, Trajectory Transformer | Web (abstract) | **High** | Joint trajectory model with beam search as the planner |
| 41 | Schmidhuber 2019, upside-down RL | Web (abstract) | Medium | Episodes relabelled by achieved return; act by command |
| 42 | Srivastava et al. 2019, training with upside-down RL | Web (abstract) | Low–Medium | A learning loop over stored best episodes |
| 43 | Paster et al. 2022, you can't count on luck | Web (abstract) | **High** | Why conditioning on a good result fails with chance |
| 44 | Yang et al. 2022, dichotomy of control | Web (abstract) | **High** | Separate the agent's choices from the world's randomness |
| 45 | Brandfonbrener et al. 2022, when RCSL works | Web (abstract) | **High** | Exact conditions under which conditioning on results is correct |
| 46 | Ortega et al. 2021, delusions in sequence models | Web (abstract) | **High** | Own actions are interventions, not evidence |
| 47 | Attias 2003, planning by probabilistic inference | Web (abstract) | Medium–High | Planning as message passing; goal as evidence |
| 48 | Toussaint & Storkey 2006, inference for solving MDPs | Web (abstract) | Medium–High | Infer the world, optimise the policy; utility as a binary node |
| 49 | Botvinick & Toussaint 2012, planning as inference | Web (abstract) | Medium | Short overview and references |
| 50 | Levine 2018, control as inference (tutorial) | Web (abstract) | **High** | Why inference over a joint is optimistic, and the fix |
| 51 | Friston et al. 2017, active inference | Web (abstract) | Medium | Information gain as part of the score |
| 52 | Cooper 1988, belief networks as influence diagrams | Web (abstract) | Medium–High | Utility as a binary chance node; decisions without priors |
| 53 | Shachter & Peot 1992, decision making by inference | Web (abstract) | Medium–High | Posterior of a decision is proportional to expected utility |
| 54 | Pearl & Robins 1995, evaluation of sequential plans | Web (abstract) | **High** | When recorded data give the effect of a plan |
| 55 | Ortega & Braun 2010, Bayesian control rule | Web (abstract) | Medium–High | A joint stream model made correct by intervening on actions |
| 56 | Massey 1990, directed information | Memory | Low–Medium | Notation for the world's part and the agent's part |
| 57 | Permuter et al. 2011, interpretations of directed information | Web (abstract) | Low | Accessible definitions of causal conditioning |
| 58 | Precup et al. 2000, off-policy evaluation | Web (abstract) | Medium | Dividing habit out of whole episodes |
| 59 | Hutter 2003, universal sequential decisions (AIXI) | Web (abstract) | **High** | The ideal agent: conditional model plus expectimax |
| 60 | Veness et al. 2011, Monte-Carlo AIXI | Web (abstract) | **High** | Nearest complete system; Pacman benchmark |
| 61 | Guez et al. 2012, Bayes-adaptive planning (BAMCP) | Web (abstract) | Medium–High | Best behaviour under limited experience, by sampling worlds |
| 62 | Strens 2000, Bayesian framework for RL | Memory | Medium | Act on one sampled world: cheap exploration |
| 63 | Osband et al. 2013, posterior sampling | Memory | Medium | Guarantee for sampling a world per round |
| 64 | Russell & Subramanian 1995, bounded optimality | Web (abstract) | Medium | What 'best' means with limited computation |
| 65 | Gershman et al. 2015, computational rationality | Web (abstract) | Low–Medium | Spend computation where it changes the decision |
| 66 | Papadimitriou & Tsitsiklis 1987, complexity of MDPs | Web (abstract) | Medium | Selection stays hard with a perfect model |
| 67 | Madani et al. 1999, undecidability of probabilistic planning | Web (abstract) | Low–Medium | No exact answer in general without a horizon |
| 68 | Singh et al. 2004, predictive state representations | Web (abstract) | **High** | The complete history-by-future table and its finite rank |
| 69 | Littman et al. 2001, predictive representations of state | Memory | Medium–High | State from observable predictions only |
| 70 | Shalizi & Crutchfield 2001, causal states | Web (abstract) | **High** | The exact rule for folding histories into nodes |
| 71 | Barnett & Crutchfield 2015, ε-transducer | Web (abstract) | **High** | Causal states for systems with actions |
| 72 | Kaelbling et al. 1998, POMDPs | Web (abstract) | Medium–High | Estimator plus planner; belief as sufficient summary |
| 73 | Hutter 2009, feature reinforcement learning | Web (abstract) | Medium–High | A score for choosing how to fold histories |
| 74 | Givan et al. 2003, bisimulation and model minimization | Web (abstract) | Medium–High | Algorithm for merging nodes without loss |
| 75 | Dean & Givan 1997, model minimization | Web (abstract) | Medium | Approximate merging with a tolerance |
| 76 | Li et al. 2006, state abstraction | Memory | Medium–High | How coarse a merge stays safe |
| 77 | Grimm et al. 2020, value equivalence | Web (abstract) | Medium | Valuable knowledge is what changes the backups |
| 78 | Barclay et al. 2015, dynamic chain event graph | Memory | **High** | Infinite outcome tree folded into a cyclic graph |
| 79 | Collazo & Smith 2018, N time-slice dynamic CEG | Web (abstract) | Medium | Finite repeating description of an endless process |
| 80 | Thwaites & Smith 2017, decision chain event graphs | Web (abstract) | **High** | Backup by local messages on a folded outcome graph |
| 81 | Stolcke & Omohundro 1993, Bayesian model merging | Web (abstract) | **High** | Merge sample chains into a graph, with a stopping rule |
| 82 | Shalizi et al. 2002, causal-state splitting | Web (abstract) | **High** | Split nodes when histories continue differently |
| 83 | McCallum 1995, nearest sequence memory | Web (abstract) | **High** | Raw sequence store matched by longest suffix |
| 84 | Blundell et al. 2016, model-free episodic control | Memory | Medium | Best-return memory: fast, but only without chance |

## What the articles say together

Numbers in brackets point to the summaries. The full argument is in analysis 04.

1. **Keep the agent's own actions out of the probabilities.** A joint model over actions and observations evaluates an action by what used to accompany it [31, 34, 38, 46]. The remedies are the same everywhere: treat actions as inputs or interventions [32, 54, 55, 59], give decision variables a flat distribution [52, 53], or divide the past action frequencies out [58]. The split of a stored sequence into the agent's part and the world's part is in [56, 57].
2. **Do not select by conditioning on a good result.** It works without chance and with good data [39, 40, 45] and fails with chance [43, 44, 50, 84]. Infer the world's variables and optimise the agent's [48, 53, 80].
3. **The complete base is a table of histories against futures; the usable base is its folded form** [68, 69, 70, 71]. Published models that fold a tree of outcomes into a graph, including endless trees and trees with decisions: [78, 79, 80].
4. **Folding can be learned from sample sequences** by merging [81], by splitting [82], or by scoring whole maps from histories to states [73]. How coarse a merge may be without harming decisions: [74, 75, 76, 77].
5. **Limited experience has an exact formulation and cheap approximations** [59, 61, 62, 63]; case memories and sequence memories are the nearest existing designs to a store of samples [37, 60, 83].
6. **Limited computation**: selection stays hard with a perfect model [66, 67]; judge variants by reward obtained under the deadline [64, 65].
7. **The structure of the cycle**, estimate then decide, and the belief as a sufficient summary of history: [72].

## Full texts not in ARTICLES (part 2)

With a public PDF (downloaded by `ARTICLES/download_T2_articles.ps1`):

- 36 Deliberation Does Crowd Out Prediction: <https://www.fil.lu.se/hommageawlodek/site/papper/LeviIsaac.pdf>
- 38 Formalizing Embeddedness Failures in Universal Artificial Intelligence: <https://arxiv.org/pdf/2505.17882>
- 39 Decision Transformer Reinforcement Learning via Sequence Modeling: <https://arxiv.org/pdf/2106.01345>
- 40 Offline Reinforcement Learning as One Big Sequence Modeling Problem: <https://arxiv.org/pdf/2106.02039>
- 41 Reinforcement Learning Upside Down: <https://arxiv.org/pdf/1912.02875>
- 42 Training Agents using Upside-Down Reinforcement Learning: <https://arxiv.org/pdf/1912.02877>
- 43 You Cant Count on Luck: <https://arxiv.org/pdf/2205.15967>
- 44 Dichotomy of Control: <https://arxiv.org/pdf/2210.13435>
- 45 When does return-conditioned supervised learning work for offline reinforcement learning: <https://arxiv.org/pdf/2206.01079>
- 46 Shaking the foundations delusions in sequence models for interaction and control: <https://arxiv.org/pdf/2110.10819>
- 47 Planning by Probabilistic Inference: <https://proceedings.mlr.press/r4/attias03a/attias03a.pdf>
- 49 Planning as Inference: <https://argmin.lis.tu-berlin.de/papers/12-botvinick-TICS.pdf>
- 50 Reinforcement Learning and Control as Probabilistic Inference: <https://arxiv.org/pdf/1805.00909>
- 53 Decision Making Using Probabilistic Inference Methods: <https://arxiv.org/pdf/1303.5428>
- 54 Probabilistic Evaluation of Sequential Plans from Causal Models with Hidden Variables: <https://arxiv.org/pdf/1302.4977>
- 55 A Minimum Relative Entropy Principle for Learning and Acting: <https://arxiv.org/pdf/0810.3605>
- 57 Interpretations of Directed Information: <https://arxiv.org/pdf/0912.4872>
- 59 Universal Sequential Decisions in Unknown Environments: <https://arxiv.org/pdf/cs/0306091>
- 60 A Monte-Carlo AIXI Approximation: <https://arxiv.org/pdf/0909.0801>
- 61 Efficient Bayes-Adaptive Reinforcement Learning using Sample-Based Search: <https://arxiv.org/pdf/1205.3109>
- 63 More Efficient Reinforcement Learning via Posterior Sampling: <https://arxiv.org/pdf/1306.0940>
- 64 Provably Bounded-Optimal Agents: <https://arxiv.org/pdf/cs/9505103>
- 68 Predictive State Representations A New Theory for Modeling Dynamical Systems: <https://web.eecs.umich.edu/~baveja/Papers/uai2004psr.pdf>
- 70 Computational Mechanics Pattern and Prediction Structure and Simplicity: <https://arxiv.org/pdf/cond-mat/9907176>
- 71 Computational Mechanics of Input-Output Processes: <https://arxiv.org/pdf/1412.2690>
- 72 Planning and Acting in Partially Observable Stochastic Domains: <https://people.smp.uq.edu.au/YoniNazarathy/Control4406_2014/resources/KaelblingLittmanCassandra1998.pdf>
- 73 Feature Reinforcement Learning Part I: <https://arxiv.org/pdf/0906.1713>
- 77 The Value Equivalence Principle for Model-Based Reinforcement Learning: <https://arxiv.org/pdf/2011.03506>
- 79 An N Time-Slice Dynamic Chain Event Graph: <https://arxiv.org/pdf/1808.05726>
- 80 A New Method for Tackling Asymmetric Decision Problems: <https://arxiv.org/pdf/1510.00186>
- 81 Hidden Markov Model Induction by Bayesian Model Merging: <https://papers.neurips.cc/paper/1992/file/5c04925674920eb58467fb52ce4ef728-Paper.pdf>
- 82 An Algorithm for Pattern Discovery in Time Series: <https://arxiv.org/pdf/cs/0210025>
- 83 Instance-Based State Identification for Reinforcement Learning: <https://papers.neurips.cc/paper/1994/file/d2ed45a52bc0edfa11c2064e9edee8bf-Paper.pdf>
- 84 Model-Free Episodic Control: <https://arxiv.org/pdf/1606.04460>

Without a free PDF known to me:

- 30 Joyce 2000, why we still need the logic of decision: <https://www.cambridge.org/core/product/EE1652DD6C94DC277FA70E2D0DA1A899>
- 31 Gibbard & Harper 1978, two kinds of expected utility (no link)
- 32 Lewis 1981, causal decision theory (no link)
- 33 Binmore 2007, rational decisions in large worlds: <https://econpapers.repec.org/RePEc:adr:anecst:y:2007:i:86:p:25-41>
- 34 Spohn 1977, no probabilities for acts (no link)
- 35 Rabinowicz 2002, deliberation and self-prediction: <https://researchonline.lse.ac.uk/id/eprint/54490>
- 37 Gilboa & Schmeidler 1995, case-based decision theory: <https://econpapers.repec.org/RePEc:oup:qjecon:v:110:y:1995:i:3:p:605-639.>
- 48 Toussaint & Storkey 2006, inference for solving MDPs: <https://argmin.lis.tu-berlin.de/papers/06-toussaint-ICML>
- 51 Friston et al. 2017, active inference: <https://ueaeprints.uea.ac.uk/id/eprint/61907/>
- 52 Cooper 1988, belief networks as influence diagrams: <https://mlanthology.org/uai/1988/cooper1988uai-method/>
- 56 Massey 1990, directed information (no link)
- 58 Precup et al. 2000, off-policy evaluation: <https://mlanthology.org/icml/2000/precup2000icml-eligibility/>
- 62 Strens 2000, Bayesian framework for RL (no link)
- 65 Gershman et al. 2015, computational rationality: <https://erichorvitz.com/computational_rationality_science_349_6245.htm>
- 66 Papadimitriou & Tsitsiklis 1987, complexity of MDPs: <https://cir.nii.ac.jp/crid/1360574095180323840>
- 67 Madani et al. 1999, undecidability of probabilistic planning: <https://mlanthology.org/aaai/1999/madani1999aaai-undecidability>
- 69 Littman et al. 2001, predictive representations of state (no link)
- 74 Givan et al. 2003, bisimulation and model minimization (no link)
- 75 Dean & Givan 1997, model minimization: <https://mlanthology.org/aaai/1997/dean1997aaai-model/>
- 76 Li et al. 2006, state abstraction (no link)
- 78 Barclay et al. 2015, dynamic chain event graph: <https://projecteuclid.org/euclid.ejs/1442840119>

---

# Part 3: articles cited in the analysis of the T3 notes (85–207)

Added 2026-11-29. These are the articles in section 9 of `WORK/2_IDEA_ANALYSIS/06 T3 - Analysis of Improvements notes.md`. Each has its own file in this folder with the same three sections as in part 2. The comparison is with the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` (N1 to N13, Q1 to Q14), not with the manuscript. The folders were renamed since parts 1 and 2 were written: `WORK/ANALYSIS` is now `WORK/2_IDEA_ANALYSIS`, and `WORK/ARTICLES_SUMMARY` is now `WORK/1_SUMMARIES/ARTICLES`.

## How to read the sourcing

- **No PDF was downloaded and none was read in full.** My workspace has no network access for downloads. For the 71 articles with a link, `ARTICLES/download_T3_articles.ps1` fetches them under names that match the summary numbers; run it on your computer. No link was tested from here.
- **Web (abstract):** the summary rests on the abstract or the excerpt returned by a web search on 2026-11-27, plus prior knowledge. 81 articles.
- **Memory:** nothing was looked up. 42 articles. Treat details with care.
- **Links.** 28 links follow from identifiers seen in the search results (arXiv numbers, DOIs, proceedings pages). The other 43 are marked "from memory" in the summary files and in the list at the end of this part: they are recalled addresses of author or publisher copies and some will fail. The script deletes anything that is not a PDF and lists what failed.
- **"T3 source"** in the table is the number of the entry in section 9 of the T3 analysis.

## Sources of the T3 analysis that have no summary in this part

| T3 source | Work | Where it is covered |
|---|---|---|
| 1, 2, 4, 6, 7 | Textbooks: Russell & Norvig; Sutton & Barto; Mausam & Kolobov; Ghallab, Nau & Traverso; Thrun, Burgard & Fox | not summarised |
| 3 | Kochenderfer, Wheeler & Wray, *Algorithms for Decision Making* | `WORK/1_SUMMARIES/BOOKS/05 Algorithms for Decision Making summary.md` |
| 5 | Koller & Friedman, *Probabilistic Graphical Models*; Pearl 1988 | `WORK/1_SUMMARIES/BOOKS/03 Probabilistic Graphical Models summary.md`; Pearl not summarised |
| 12 | Kschischang, Frey & Loeliger 2001 | summary 26 |
| 18, 20, 66 | Books: Neal 1996; Bourlard & Morgan 1994; Ganter & Wille 1999 | not summarised |
| 29 | McCallum 1995 | summary 83 |
| 59 | Li, Walsh & Littman 2006 | summary 76 |
| 74 | Kaelbling, Littman & Cassandra 1998 (Tiger); Veness et al. 2011 (partially observable Pacman); MiniGrid (software) | summaries 72 and 60; software not summarised |

## Articles

| # | Article | T3 source | Source | Relevance | Main thing it offers the inference algorithm |
|---|---|---|---|---|---|
| 85 | Friedman, Geiger & Goldszmidt 1997 | 8 | Web (abstract) | Medium | Naive Bayes plus a tree of dependencies between features (TAN) |
| 86 | Keogh & Pazzani 1999 | 8 | Memory | Low | Adding arcs between features by their effect on accuracy |
| 87 | Ziebart, Dey & Bagnell 2007 | 8 | Web (abstract) | Medium | Forest of feature dependencies chosen per class value (the FAN family) |
| 88 | Lucas 2004 | 8 | Memory | Low | The paper that named the forest-augmented network (FAN) |
| 89 | Domingos & Pazzani 1997 | 9 | Web (abstract) | **High** | Why naive Bayes picks the right class while its probabilities are wrong |
| 90 | Zadrozny & Elkan 2001 | 9 | Web (abstract) | Medium | Naive Bayes scores pushed to 0 and 1; binning repairs them |
| 91 | Zheng & Webb 2000 | 10 | Web (abstract) | **High** | Condition exactly on a few observed values, naive Bayes for the rest |
| 92 | Webb, Boughton & Wang 2005 | 10 | Web (abstract) | Medium | Average over models in which each feature in turn is a second parent (AODE) |
| 93 | Zhang, Nielsen & Jensen 2004 | 11 | Web (abstract) | **High** | Hidden nodes between class and correlated features (hierarchical naive Bayes) |
| 94 | Langseth & Nielsen 2006 | 11 | Web (abstract) | Medium | A faster learner for hierarchical naive Bayes |
| 95 | Kim & Pearl 1983 | 12 | Memory | **High** | Exact message passing in graphs where a node has several parents |
| 96 | Murphy, Weiss & Jordan 1999 | 13 | Web (abstract) | Medium | Message passing on graphs with loops: often good, sometimes oscillates |
| 97 | Wellman & Henrion 1993 | 14 | Memory | Medium | When evidence for one cause lowers the probability of another |
| 98 | Jaakkola & Jordan 1999 | 14 | Web (abstract) | Medium | Many independent causes with shared findings: exact inference fails, bounds work |
| 99 | Poon & Domingos 2011 | 15 | Web (abstract) | **High** | Sum nodes for alternatives, product nodes for parts; one pass is exact under two conditions |
| 100 | Gens & Domingos 2013 | 15 | Web (abstract) | **High** | Build the hierarchy by splitting variables into independent groups or samples into clusters |
| 101 | Darwiche 2003 | 15 | Memory | Medium | A network as a polynomial; all posteriors from one upward and one downward pass |
| 102 | Zhu & Mumford 2006 | 16 | Web (abstract) | **High** | And-Or graph: decomposition edges plus relation edges |
| 103 | Graves, Srivastava, Atkinson & Gomez 2023 | 17 | Web (abstract) | Low | Independent Bayesian updates per dimension, coupled afterwards by a network |
| 104 | MacKay 1992 | 18 | Memory | Low | A distribution over network weights instead of one weight vector |
| 105 | Blundell, Cornebise, Kavukcuoglu & Wierstra 2015 | 18 | Memory | Low | Variational learning of a distribution over weights; also drives exploration |
| 106 | Torralba 2003 | 19 | Web (abstract) | Medium | The scene as a prior for objects before local evidence is used |
| 107 | Lee & Mumford 2003 | 19 | Memory | Medium | Each level combines evidence from below with a prior from above |
| 108 | Renals, Morgan, Bourlard, Cohen & Franco 1994 | 20 | Web (abstract) | **High** | Divide a classifier's posterior by the class prior before a sequence model uses it |
| 109 | McCallum, Rosenfeld, Mitchell & Ng 1998 | 21 | Web (abstract) | **High** | Estimates of a class interpolated with those of its ancestors |
| 110 | Rabiner 1989 | 22 | Memory | **High** | Forward recursion: the probability of a history in one multiplication per step |
| 111 | Earley 1970 | 23 | Memory | **High** | Parsing a stream with items "rule, position, start" and three operations |
| 112 | Stolcke 1995 | 23 | Web (abstract) | **High** | Earley parsing with probabilities: probability of the input so far and of the next symbol |
| 113 | Fine, Singer & Tishby 1998 | 24 | Web (abstract) | **High** | States that are themselves sequence models, with explicit end states |
| 114 | Murphy & Paskin 2001 | 24 | Web (abstract) | Medium | The hierarchical model as a dynamic Bayesian network with one "finished" flag per level |
| 115 | Bui, Venkatesh & West 2002 | 25 | Web (abstract) | **High** | Recognising which abstract policy is running, level by level, from noisy observations |
| 116 | Bui 2003 | 25 | Web (abstract) | Medium | Abstract policies with memory of their own stage |
| 117 | Pynadath & Wellman 2000 | 26 | Web (abstract) | Medium | A plan grammar whose rule probabilities depend on the state of the world |
| 118 | Geib & Goldman 2009 | 26 | Web (abstract) | Medium | Several plans in progress at once, tracked by the set of actions that could come next |
| 119 | George et al. 2021 | 27 | Web (abstract) | **High** | Several hidden nodes per observation value, learned from sequences, used for planning |
| 120 | Dedieu et al. 2019 | 27 | Web (abstract) | **High** | The sequence model behind 119: sparse HMM in which hidden states are copies of observations |
| 121 | George & Hawkins 2009 | 28 | Web (abstract) | Medium | Hierarchical temporal memory as belief propagation over coincidences and sequences |
| 122 | Hawkins, George & Niemasik 2009 | 28 | Web (abstract) | Medium | Requirements for a sequence memory and a design that splits states by context |
| 123 | McCallum 1996 | 29 | Web (abstract) | **High** | U-Tree: split a history only where the split changes expected reward |
| 124 | Ron, Singer & Tishby 1996 | 30 | Memory | Medium | A tree of contexts that is deep only where a longer context changes the prediction |
| 125 | Willems, Shtarkov & Tjalkens 1995 | 30 | Memory | Medium | Average over all context trees up to a depth, computed in one pass |
| 126 | Cleary & Witten 1984 | 30 | Memory | Medium | Predict from the longest matching context and "escape" to a shorter one for unseen symbols |
| 127 | Subramanian, Sinha, Seraj & Mahajan 2022 | 31 | Web (abstract) | **High** | When a compressed history is good enough, and how much is lost when it is only nearly so |
| 128 | Chen & Goodman 1999 | 32 | Web (abstract) | **High** | Which way of combining long-context and short-context counts predicts best |
| 129 | MacKay & Peto 1995 | 32 | Memory | Medium | The interpolation formula derived as a Bayesian estimate |
| 130 | Bradtke & Duff 1995 | 33 | Memory | Medium | Bellman equations and learning rules when steps take different amounts of time |
| 131 | Dechter, Meiri & Pearl 1991 | 33 | Memory | Low | Events as nodes, allowed time differences as edges |
| 132 | Nodelman, Shelton & Koller 2002 | 33 | Memory | Low | A graph over variables that change at arbitrary times; cycles allowed |
| 133 | Lauritzen & Nilsson 2001 | 34 | Web (abstract) | **High** | Decision networks in which a decision sees only a stated part of the past |
| 134 | Liu & Ihler 2012 | 34 | Web (abstract) | Medium | Maximum expected utility of an influence diagram as a variational problem |
| 135 | Littman, Cassandra & Kaelbling 1995 | 35 | Web (abstract) | **High** | QMDP: weight each state's action values by the probability of the state and sum |
| 136 | Russell & Zimdars 2003 | 36 | Web (abstract) | **High** | Several value sources: each reports Q per action, the sum decides |
| 137 | Hansen & Zilberstein 2001 | 37 | Web (abstract) | **High** | Best-first search for a policy when the graph has chance nodes and loops |
| 138 | Barto, Bradtke & Singh 1995 | 38 | Web (abstract) | **High** | Trials from the present state with a backup at each visited state |
| 139 | Bonet & Geffner 2003 | 38 | Web (abstract) | Medium | Mark states whose values have settled and stop revisiting them |
| 140 | Korf 1990 | 38 | Memory | Medium | Act after a bounded lookahead and store what was learned |
| 141 | Kearns, Mansour & Ng 2002 | 39 | Web (abstract) | Medium | Lookahead on sampled next states; cost independent of the number of states |
| 142 | Bonet & Geffner 2012 | 39 | Web (abstract) | Medium | Best-first search made anytime and compared with tree search by sampling |
| 143 | Kocsis & Szepesvári 2006 | 39 | Memory | Medium | UCT: treat the choice of action at every tree node as a bandit |
| 144 | Silver & Veness 2010 | 40 | Web (abstract) | **High** | POMCP: tree search over histories with a particle belief; the tree is kept after each step |
| 145 | Rosin 2011 | 41 | Web (abstract) | Medium | A prior over actions that guides which ones a search tries first |
| 146 | Silver et al. 2017 | 41 | Web (abstract) | Medium | Search guided by a learned prior and value; the search result trains both |
| 147 | Schrittwieser et al. 2020 | 41 | Web (abstract) | Medium | A learned model that predicts only reward, value and policy, used inside tree search |
| 148 | Tesauro & Galperin 1996 | 41 | Memory | Medium | Rollouts: value each action by simulating the existing policy after it |
| 149 | Anthony, Tian & Barber 2017 | 41 | Memory | Medium | Expert iteration: the search teaches the fast policy, the fast policy speeds the search |
| 150 | Brown, Smith & Sun 2010 | 42 | Web (abstract) | **High** | Deciding with knowledge of the future gives an upper bound; a penalty tightens it |
| 151 | Chong, Givan & Chang 2000 | 42 | Memory | Medium | Value an action by the average of the best plans for sampled futures |
| 152 | Yoon, Fern, Givan & Kambhampati 2008 | 42 | Memory | Medium | Hindsight optimisation with a deterministic planner; where it fails |
| 153 | Moore & Atkeson 1993 | 43 | Web (abstract) | **High** | After a change, update the states whose values change most, then their predecessors |
| 154 | Koenig & Likhachev 2002 | 44 | Web (abstract) | Low | Repairing a shortest path when the map changes while the agent moves |
| 155 | Likhachev, Ferguson, Gordon, Stentz & Thrun 2005 | 44 | Web (abstract) | Low | A first rough plan quickly, improved while time remains, repaired when the world changes |
| 156 | Russell & Wefald 1991 | 45 | Web (abstract) | Medium | The value of a computation is the value of the information it may yield |
| 157 | Dean & Boddy 1988 | 45 | Memory | Medium | Anytime algorithms and how to divide time among them |
| 158 | Zilberstein 1996 | 45 | Memory | Medium | Survey: interruptible and contract algorithms, composing and monitoring them |
| 159 | Ormoneit & Sen 2002 | 46 | Web (abstract) | **High** | Values computed directly on stored transitions, weighted by similarity |
| 160 | Levine, Kumar, Tucker & Fu 2020 | 47 | Web (abstract) | Medium | Learning to act from a fixed data set; the danger of actions the data do not cover |
| 161 | Sutton, Precup & Singh 1999 | 48 | Web (abstract) | **High** | Options: an abstract action is a policy with a start set and an end condition |
| 162 | Dietterich 2000 | 49 | Web (abstract) | **High** | A hierarchy of subtasks; the value splits into reward inside a subtask and completion after it |
| 163 | Marthi, Russell & Andre 2006 | 50 | Web (abstract) | Medium | Pass the value at the exit of a subtask down from the parent |
| 164 | Parr & Russell 1998 | 50 | Memory | Medium | Abstract actions as partly specified programs with choice points |
| 165 | Marthi, Russell & Wolfe 2007 | 51 | Web (abstract) | **High** | What an abstract action can and cannot achieve, stated without refining it |
| 166 | Marthi, Russell & Wolfe 2008 | 51 | Web (abstract) | **High** | Angelic bounds with costs: an optimal hierarchical search and a real-time version |
| 167 | Bacchus & Yang 1994 | 52 | Web (abstract) | **High** | Abstraction pays when every abstract solution can be refined without going back up |
| 168 | Korf 1987 | 53 | Web (abstract) | Medium | How much subgoals, macro-operators and abstraction reduce search, in numbers |
| 169 | Knoblock 1994 | 53 | Web (abstract) | Medium | Abstraction levels derived from the problem so that lower levels cannot undo higher ones |
| 170 | Bäckström & Jonsson 1995 | 53 | Web (abstract) | Medium | A hierarchy can also make planning exponentially worse |
| 171 | Sacerdoti 1974 | 53 | Memory | Low | The first planner that solved an abstract problem first (ABSTRIPS) |
| 172 | Erol, Hendler & Nau 1994 | 53 | Memory | Low | Planning by decomposing tasks with given methods; how hard it is |
| 173 | Holte, Perez, Zimmer & MacDonald 1996 | 54 | Web (abstract) | **High** | The abstract solution as a heuristic, not as a skeleton |
| 174 | Gopalan et al. 2017 | 55 | Web (abstract) | **High** | A hierarchy in which every level is a small decision problem of its own |
| 175 | Kaelbling & Lozano-Pérez 2011 | 56 | Web (abstract) | **High** | Plan abstractly, commit to the first step, refine only that |
| 176 | Vien & Toussaint 2015 | 57 | Web (abstract) | Medium | Tree search by sampling with a task hierarchy, also under partial observation |
| 177 | Bai, Wu & Chen 2015 | 57 | Web (abstract) | Medium | MAXQ-OP: online search inside a MAXQ hierarchy, with completion values estimated |
| 178 | Hauskrecht, Meuleau, Kaelbling, Dean & Boutilier 1998 | 58 | Memory | Medium | Regions with macro-actions between their borders; the abstract problem has only border states |
| 179 | Dayan & Hinton 1993 | 58 | Memory | Medium | Managers set goals for sub-managers and reward them for reaching those goals |
| 180 | Singh, Jaakkola & Jordan 1995 | 59 | Memory | Medium | Values of clusters of states depend on how often each member is visited |
| 181 | Abel, Hershkowitz & Littman 2016 | 59 | Memory | Medium | Merging states that are only approximately alike costs a bounded amount of value |
| 182 | Gat 1998 | 60 | Web (abstract) | Medium | Controller, sequencer, deliberator: three layers by how they use internal state |
| 183 | Paden, Čáp, Yong, Yershov & Frazzoli 2016 | 60 | Web (abstract) | Low | The decision hierarchy of a self-driving car: route, behaviour, motion, control |
| 184 | LeCun 2022 | 61 | Web (abstract) | Low | A proposed agent built around a hierarchical predictive world model |
| 185 | Nevill-Manning & Witten 1997 | 62 | Web (abstract) | **High** | SEQUITUR: replace every repeated pair by a rule, while reading the sequence once |
| 186 | Fisher 1987 | 63 | Web (abstract) | **High** | COBWEB: a hierarchy of classes grown one observation at a time |
| 187 | Konidaris, Kaelbling & Lozano-Pérez 2018 | 64 | Web (abstract) | **High** | The abstract observations an agent needs are determined by its abstract actions |
| 188 | Konidaris 2016 | 64 | Web (abstract) | Medium | Alternate: new skills on the current symbols, new symbols for the new skills |
| 189 | McGovern & Barto 2001 | 65 | Memory | Medium | Subgoals are states that appear on successful trajectories and not on failed ones |
| 190 | Hengst 2002 | 65 | Memory | Medium | Levels ordered by how often each variable changes |
| 191 | Bacon, Harb & Precup 2017 | 65 | Memory | Low | Learning options, their policies and their end conditions by gradient |
| 192 | Laird, Rosenbloom & Newell 1986 | 65 | Memory | Medium | Store the result of solving a subgoal as a rule, so it is not solved again |
| 193 | Ng, Harada & Russell 1999 | 67 | Web (abstract) | **High** | The only additions to the reward that never change the best behaviour |
| 194 | Randløv & Alstrøm 1998 | 67 | Web (abstract) | Medium | A reward for progress taught the agent to ride in circles |
| 195 | Marthi 2007 | 68 | Web (abstract) | **High** | Solve an abstract problem and use its values as the shaping potential |
| 196 | Arjona-Medina et al. 2019 | 69 | Web (abstract) | Medium | Move a late reward to the steps at which the predicted final result changed |
| 197 | Minsky 1961 | 69 | Memory | Low | Where the credit assignment problem was named |
| 198 | Sutton 1988 | 69 | Memory | Medium | Learn a prediction from the difference between successive predictions |
| 199 | Dayan 1993 | 70 | Web (abstract) | **High** | Store which states will be visited from each state; the value is then one weighted sum |
| 200 | Barreto et al. 2017 | 70 | Web (abstract) | Medium | Successor representation with features, and the best of several stored policies per state |
| 201 | Schaul, Horgan, Gregor & Silver 2015 | 71 | Web (abstract) | Medium | One value function with the goal as an argument |
| 202 | Andrychowicz et al. 2017 | 71 | Web (abstract) | **High** | Store each episode again as a success for the goal it actually reached |
| 203 | Kaelbling 1993 | 71 | Memory | Medium | Learn the distance from every state to every goal at once |
| 204 | Toro Icarte, Klassen, Valenzano & McIlraith 2018 | 72 | Web (abstract) | Medium | A task as a small automaton over abstract events with a reward per transition |
| 205 | Bertsekas & Tsitsiklis 1991 | 73 | Memory | Medium | Goal-reaching under chance without discount: when values exist and iteration converges |
| 206 | Bakker 2002 | 74 | Memory | Low | Source of the T-maze test: a signal at the start decides the turn at the end |
| 207 | Smith & Simmons 2004 | 74 | Memory | Medium | Upper and lower bounds on the value, search where the gap is largest; source of RockSample |

## What the articles say together

1. **Independent concrete nodes are the naive Bayes assumption: good for ranking, poor for probabilities** [89, 90]. The published repairs add a few dependencies [85, 86, 87, 88, 92], condition exactly on part of the evidence [91], or add a hidden node above dependent features [93, 94].
2. **Message passing along LINK is exact under stated conditions and risky outside them.** Exact with two-way messages on graphs without loops [95] and in networks of sum and product nodes [99, 101]; with loops it may oscillate [96]; shared children couple their parents [97], and at scale that problem is hard [98]. The nearest published structure to LINK plus relations is the And-Or graph [102].
3. **Context and local evidence combine as prediction times likelihood** [106, 107]; a posterior from the local stage has to be divided by its base rate first [108].
4. **Tracking a hierarchy of sequences is parsing or filtering.** The operations and the item structure: [111, 112]; hierarchical models with explicit ends of sub-sequences: [113, 114]; the belief over which abstract unit is running: [115, 116, 117, 118]; the forward recursion for weights: [110].
5. **Several nodes for one observation value is a tested design** [119, 120], with relatives in [121, 122].
6. **The context can be bounded by what matters for prediction and value** [123, 124, 127], by mixing context lengths [125, 126, 128, 129], or by making the decision rule itself local [133]. Fallback along a class hierarchy uses the same formula [109].
7. **Under uncertainty about the present, sum over hypotheses per action** [135]; add values of simultaneous components [136]; search over histories when information has to be paid for [144].
8. **Search with chance is search for a policy:** best-first on graphs with loops [137, 142], trials with backups [138, 139, 140], sampling [141, 143]. Under a deadline: anytime computation and the value of computing [155, 156, 157, 158]. Recorded behaviour as a guide to the search and as its student: [145, 146, 148, 149].
9. **An abstract action is a closed-loop unit with a stored model** [161, 164, 178], discounted by its duration [130]. Deciding with knowledge of future observations gives a bound, not a value [150, 151, 152].
10. **Hierarchy helps only under conditions.** The gain and its limits: [167, 168, 170]. Abstract solutions are safe as estimates [173] or with bounds [165, 166]; refinement of the next step only: [175]; hierarchies of decision problems: [162, 174, 176, 177]. What is lost when each subtask is solved for itself, and the repair: [162, 163]. Values of abstract nodes depend on the behaviour that produced the samples [180].
11. **The hierarchy can be built** by repeated phrases [185], by clustering [186, 100], by dependence among features [93, 94], by subgoals and rates of change [189, 190], from the start and end conditions of skills [187, 188], with a tolerance for merging [181] and a condition between levels [169].
12. **Rewards stay on events.** Shaping is safe only as a potential difference [193], with the abstract values as potential [195]; other additions misfire [194]; redistribution is by contribution [196, 198]. Partly matching samples are weighted as evidence [159, 128].
13. **Goals:** a goal is a reward on a node, with conditions for convergence [205]; values indexed by goal [201, 203], successor counts [199, 200], relabelling stored samples [202], macro-steps that do not depend on the goal [178], tasks as small automata [204].
14. **Keeping results between events:** update where something changed, largest change first [153]; keep the subtree that happened [144]; repair deterministic parts [154, 155]; mark finished parts [139].
15. **The agent as a whole:** layers that run at different rates [182, 183]; agents built on a learned model and search [147, 184]; acting from a fixed store, with pessimism where data are thin [160]. Test problems: [162, 206, 207].
16. **Background and side topics:** neural models named in Q3 [103, 104, 105]; durations on events [131, 132]; decisions by message passing [134]; the origins of hierarchical planning and of the credit assignment question [171, 172, 197]; goals passed down as rewards [179]; learned and cached abstract actions [191, 192].

## Full texts not in ARTICLES (part 3)

With a link (downloaded by `ARTICLES/download_T3_articles.ps1`; "from memory" marks links that were recalled, not found by search):

- 85 Bayesian Network Classifiers: <https://link.springer.com/content/pdf/10.1023/A:1007465528199.pdf> (from memory)
- 87 Learning Selectively Conditioned Forest Structures with Applications to DBNs and Classification: <https://arxiv.org/pdf/1206.5281>
- 89 On the Optimality of the Simple Bayesian Classifier under Zero-One Loss: <https://link.springer.com/content/pdf/10.1023/A:1007413511361.pdf>
- 90 Obtaining Calibrated Probability Estimates from Decision Trees and Naive Bayesian Classifiers: <https://cseweb.ucsd.edu/~elkan/calibrated.pdf>
- 91 Lazy Learning of Bayesian Rules: <https://link.springer.com/content/pdf/10.1023/A:1007613203719.pdf> (from memory)
- 92 Not So Naive Bayes Aggregating One-Dependence Estimators: <https://link.springer.com/content/pdf/10.1007/s10994-005-4258-6.pdf>
- 94 Classification using Hierarchical Naive Bayes Models: <https://link.springer.com/content/pdf/10.1007/s10994-006-6136-2.pdf>
- 96 Loopy Belief Propagation for Approximate Inference An Empirical Study: <https://arxiv.org/pdf/1301.6725>
- 98 Variational Probabilistic Inference and the QMR-DT Network: <https://arxiv.org/pdf/1105.5462> (from memory)
- 99 Sum-Product Networks A New Deep Architecture: <https://arxiv.org/pdf/1202.3732>
- 100 Learning the Structure of Sum-Product Networks: <https://proceedings.mlr.press/v28/gens13.pdf>
- 101 A Differential Approach to Inference in Bayesian Networks: <https://arxiv.org/pdf/1301.3847> (from memory)
- 102 A Stochastic Grammar of Images: <http://www.stat.ucla.edu/~sczhu/papers/Reprint_Grammar.pdf> (from memory)
- 103 Bayesian Flow Networks: <https://arxiv.org/pdf/2308.07037>
- 105 Weight Uncertainty in Neural Networks: <https://arxiv.org/pdf/1505.05424> (from memory)
- 107 Hierarchical Bayesian Inference in the Visual Cortex: <https://www.cnbc.cmu.edu/~tai/papers/lee_mumford_josa.pdf> (from memory)
- 110 A Tutorial on Hidden Markov Models and Selected Applications in Speech Recognition: <https://www.cs.ubc.ca/~murphyk/Bayes/rabiner.pdf> (from memory)
- 112 An Efficient Probabilistic Context-Free Parsing Algorithm that Computes Prefix Probabilities: <https://aclanthology.org/J95-2002.pdf>
- 113 The Hierarchical Hidden Markov Model Analysis and Applications: <https://link.springer.com/content/pdf/10.1023/A:1007469218079.pdf> (from memory)
- 115 Policy Recognition in the Abstract Hidden Markov Model: <https://arxiv.org/pdf/1106.0672>
- 116 A General Model for Online Probabilistic Plan Recognition: <https://www.ijcai.org/Proceedings/03/Papers/186.pdf> (from memory)
- 117 Probabilistic State-Dependent Grammars for Plan Recognition: <https://arxiv.org/pdf/1301.3888>
- 119 Clone-Structured Graph Representations Enable Flexible Learning and Vicarious Evaluation of: <https://www.nature.com/articles/s41467-021-22559-5.pdf> (from memory)
- 120 Learning Higher-Order Sequential Structure with Cloned HMMs: <https://arxiv.org/pdf/1905.00507>
- 121 Towards a Mathematical Theory of Cortical Micro-circuits: <https://journals.plos.org/ploscompbiol/article/file?id=10.1371/journal.pcbi.1000532&type=printable> (from memory)
- 124 The Power of Amnesia Learning Probabilistic Automata with Variable Memory Length: <https://link.springer.com/content/pdf/10.1023/A:1026490906255.pdf> (from memory)
- 127 Approximate Information State for Approximate Planning and Reinforcement Learning in Partially: <https://jmlr.org/papers/volume23/20-1165/20-1165.pdf> (from memory)
- 128 An Empirical Study of Smoothing Techniques for Language Modeling: <https://aclanthology.org/P96-1041.pdf>
- 129 A Hierarchical Dirichlet Language Model: <http://www.inference.org.uk/mackay/lang4.pdf> (from memory)
- 132 Continuous Time Bayesian Networks: <https://arxiv.org/pdf/1301.0591> (from memory)
- 133 Representing and Solving Decision Problems with Limited Information: <https://www.stats.ox.ac.uk/~steffen/papers/limids.pdf>
- 134 Belief Propagation for Structured Decision Making: <https://arxiv.org/pdf/1210.4897>
- 136 Q-Decomposition for Reinforcement Learning Agents: <https://aima.eecs.berkeley.edu/~russell/papers/ml03-qdecomp.pdf>
- 137 LAO-star A Heuristic Search Algorithm that Finds Solutions with Loops: <http://rbr.cs.umass.edu/shlomo/papers/HZaij01b.pdf> (from memory)
- 141 A Sparse Sampling Algorithm for Near-Optimal Planning in Large Markov Decision Processes: <https://link.springer.com/content/pdf/10.1023/A:1017932429737.pdf> (from memory)
- 143 Bandit Based Monte-Carlo Planning: <http://ggp.stanford.edu/readings/uct.pdf> (from memory)
- 144 Monte-Carlo Planning in Large POMDPs: <https://papers.neurips.cc/paper/2010/file/edfbe1afcf9246bb0d40eb4d8027d90f-Paper.pdf> (from memory)
- 145 Multi-Armed Bandits with Episode Context: <https://chrisrosin.com/isaim2010final.pdf> (from memory)
- 147 Mastering Atari, Go, Chess and Shogi by Planning with a Learned Model: <https://arxiv.org/pdf/1911.08265>
- 149 Thinking Fast and Slow with Deep Learning and Tree Search: <https://arxiv.org/pdf/1705.08439> (from memory)
- 153 Prioritized Sweeping Reinforcement Learning with Less Data and Less Time: <https://link.springer.com/content/pdf/10.1007/BF00993104.pdf> (from memory)
- 154 D-star Lite: <https://cdn.aaai.org/AAAI/2002/AAAI02-072.pdf> (from memory)
- 158 Using Anytime Algorithms in Intelligent Systems: <http://rbr.cs.umass.edu/shlomo/papers/Zaimag96.pdf> (from memory)
- 159 Kernel-Based Reinforcement Learning: <https://link.springer.com/content/pdf/10.1023/A:1017928328829.pdf> (from memory)
- 160 Offline Reinforcement Learning Tutorial, Review, and Perspectives on Open Problems: <https://arxiv.org/pdf/2005.01643>
- 161 Between MDPs and Semi-MDPs A Framework for Temporal Abstraction in Reinforcement Learning: <http://incompleteideas.net/papers/SPS-aij.pdf> (from memory)
- 162 Hierarchical Reinforcement Learning with the MAXQ Value Function Decomposition: <https://arxiv.org/pdf/cs/9905014>
- 163 A Compact, Hierarchical Q-function Decomposition: <https://arxiv.org/pdf/1206.6851>
- 165 Angelic Semantics for High-Level Actions: <https://www2.eecs.berkeley.edu/Pubs/TechRpts/2007/EECS-2007-89.pdf> (from memory)
- 166 Angelic Hierarchical Planning Optimal and Online Algorithms: <https://www2.eecs.berkeley.edu/Pubs/TechRpts/2008/EECS-2008-150.pdf> (from memory)
- 167 Downward Refinement and the Efficiency of Hierarchical Problem Solving: <https://www.ijcai.org/Proceedings/91-1/Papers/043.pdf> (from memory)
- 173 Hierarchical A-star Searching Abstraction Hierarchies Efficiently: <https://cdn.aaai.org/AAAI/1996/AAAI96-079.pdf> (from memory)
- 174 Planning with Abstract Markov Decision Processes: <https://ojs.aaai.org/index.php/ICAPS/article/download/13867/13716> (from memory)
- 175 Hierarchical Task and Motion Planning in the Now: <https://people.csail.mit.edu/lpk/papers/hpnICRAFinal.pdf> (from memory)
- 176 Hierarchical Monte-Carlo Planning: <https://ojs.aaai.org/index.php/AAAI/article/download/9687/9546> (from memory)
- 179 Feudal Reinforcement Learning: <https://www.cs.toronto.edu/~fritz/absps/dh93.pdf> (from memory)
- 181 Near Optimal Behavior via Approximate State Abstraction: <https://proceedings.mlr.press/v48/abel16.pdf> (from memory)
- 183 A Survey of Motion Planning and Control Techniques for Self-Driving Urban Vehicles: <https://arxiv.org/pdf/1604.07446>
- 184 A Path Towards Autonomous Machine Intelligence: <https://openreview.net/pdf?id=BZ5a1r-kVsf> (from memory)
- 185 Identifying Hierarchical Structure in Sequences A Linear-Time Algorithm: <https://arxiv.org/pdf/cs/9709102>
- 186 Knowledge Acquisition via Incremental Conceptual Clustering: <https://link.springer.com/content/pdf/10.1023/A:1022852608280.pdf> (from memory)
- 187 From Skills to Symbols Learning Symbolic Representations for Abstract High-Level Planning: <https://jair.org/index.php/jair/article/download/11175/26380> (from memory)
- 188 Constructing Abstraction Hierarchies Using a Skill-Symbol Loop: <https://arxiv.org/pdf/1509.07582>
- 191 The Option-Critic Architecture: <https://arxiv.org/pdf/1609.05140> (from memory)
- 196 RUDDER Return Decomposition for Delayed Rewards: <https://arxiv.org/pdf/1806.07857>
- 198 Learning to Predict by the Methods of Temporal Differences: <http://incompleteideas.net/papers/sutton-88-with-erratum.pdf> (from memory)
- 200 Successor Features for Transfer in Reinforcement Learning: <https://arxiv.org/pdf/1606.05312>
- 201 Universal Value Function Approximators: <https://proceedings.mlr.press/v37/schaul15.pdf>
- 202 Hindsight Experience Replay: <https://arxiv.org/pdf/1707.01495>
- 204 Using Reward Machines for High-Level Task Specification and Decomposition in Reinforcement: <https://proceedings.mlr.press/v80/icarte18a/icarte18a.pdf> (from memory)
- 207 Heuristic Search Value Iteration for POMDPs: <https://arxiv.org/pdf/1207.4166> (from memory)

Without a link:

- 86 Learning Augmented Bayesian Classifiers
- 88 Restricted Bayesian Network Structure Learning
- 93 Latent Variable Discovery in Classification Models
- 95 A Computational Model for Combined Causal and Diagnostic Reasoning in Inference Systems
- 97 Explaining Explaining Away
- 104 A Practical Bayesian Framework for Backpropagation Networks
- 106 Contextual Priming for Object Detection
- 108 Connectionist Probability Estimators in HMM Speech Recognition
- 109 Improving Text Classification by Shrinkage in a Hierarchy of Classes
- 111 An Efficient Context-Free Parsing Algorithm
- 114 Linear-Time Inference in Hierarchical HMMs
- 118 A Probabilistic Plan Recognition Algorithm Based on Plan Tree Grammars (open archive of the journal)
- 122 Sequence Memory for Prediction, Inference and Behaviour
- 123 Reinforcement Learning with Selective Perception and Hidden State
- 125 The Context-Tree Weighting Method Basic Properties
- 126 Data Compression Using Adaptive Coding and Partial String Matching
- 130 Reinforcement Learning Methods for Continuous-Time Markov Decision Problems
- 131 Temporal Constraint Networks (open archive of the journal)
- 135 Learning Policies for Partially Observable Environments Scaling Up
- 138 Learning to Act Using Real-Time Dynamic Programming (open archive of the journal)
- 139 Labeled RTDP Improving the Convergence of Real-Time Dynamic Programming
- 140 Real-Time Heuristic Search (open archive of the journal)
- 142 Action Selection for MDPs Anytime AO-star Versus UCT
- 146 Mastering the Game of Go without Human Knowledge
- 148 On-line Policy Improvement using Monte-Carlo Search
- 150 Information Relaxations and Duality in Stochastic Dynamic Programs
- 151 A Framework for Simulation-Based Network Control via Hindsight Optimization
- 152 Probabilistic Planning via Determinization in Hindsight
- 155 Anytime Dynamic A-star An Anytime, Replanning Algorithm
- 156 Principles of Metareasoning (open archive of the journal)
- 157 An Analysis of Time-Dependent Planning
- 164 Reinforcement Learning with Hierarchies of Machines
- 168 Planning as Search A Quantitative Approach (open archive of the journal)
- 169 Automatically Generating Abstractions for Planning (open archive of the journal)
- 170 Planning with Abstraction Hierarchies can be Exponentially Less Efficient
- 171 Planning in a Hierarchy of Abstraction Spaces (open archive of the journal)
- 172 HTN Planning Complexity and Expressivity
- 177 Online Planning for Large Markov Decision Processes with Hierarchical Decomposition
- 178 Hierarchical Solution of Markov Decision Processes using Macro-actions
- 180 Reinforcement Learning with Soft State Aggregation
- 182 On Three-Layer Architectures
- 189 Automatic Discovery of Subgoals in Reinforcement Learning using Diverse Density
- 190 Discovering Hierarchy in Reinforcement Learning with HEXQ
- 192 Chunking in Soar The Anatomy of a General Learning Mechanism
- 193 Policy Invariance Under Reward Transformations Theory and Application to Reward Shaping
- 194 Learning to Drive a Bicycle using Reinforcement Learning and Shaping
- 195 Automatic Shaping and Decomposition of Reward Functions
- 197 Steps Toward Artificial Intelligence
- 199 Improving Generalization for Temporal Difference Learning The Successor Representation
- 203 Learning to Achieve Goals
- 205 An Analysis of Stochastic Shortest Path Problems
- 206 Reinforcement Learning with Long Short-Term Memory


# Part 4: articles of the note on weighting a history (208–215)

Added 2026-12-01. These are the sources of `WORK/3_COMPONENTS/1_RECOGNITION_AND_CONTEXT/02 RC1 - How other works weight a history.md` that had no summary yet: its new sources W1 to W6, the conference version of summary 60 that the note cites, and the article from which its description of W5 was taken. Each has its own file in this folder with the same three sections as in parts 2 and 3. The comparison is with that note and, through it, with step 5 of N13 and Q13 of `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md`. The folders were renamed since part 3 was written: `ARTICLES` is now `LIBRARY/ARTICLES` and `BOOKS` is now `LIBRARY/BOOKS`. The earlier download scripts moved with the folder and still work, because they save next to themselves.

## How to read the sourcing

- **No PDF was downloaded.** My workspace has no network access for downloads. For the six articles with a direct link, `LIBRARY/ARTICLES/download_RC1_articles.ps1` fetches them under names that match the summary numbers; run it on your computer.
- **Text queried:** the text of the public PDF was queried on 2026-11-30 or 2026-12-01 through a tool that answers questions about a page. This is more than an abstract and less than reading the article: the summary holds what the answers contained. 6 articles (209, 210, 211, 213, 214, 215). For 211 only about the first third of the thesis was covered.
- **Abstract and secondary:** the summary rests on the abstract and on how other sources describe the work. 2 articles (208, 212).
- **Links.** The six addresses in the script answered a page query. None was tested as a file download.
- **"RC1 source"** in the table is the mark of the source in section 8 of the note.

## Sources of the note that have no summary in this part

| Source in the note | Where it is covered |
|---|---|
| The lecture notes listed under W5 | not summarised: teaching material, used only for the three reductions named in summary 212 |
| [23], [36], [40] and the other numbered sources of the T3 report | summaries 110 to 144 in part 3 |
| Ortega & Braun 2010; McCallum 1995; Veness et al. 2011 | summaries 55, 83 and 60 in part 2 |
| Kochenderfer, Wheeler & Wray; Koller & Friedman | `WORK/1_SUMMARIES/BOOKS/05 Algorithms for Decision Making summary.md` and `03 Probabilistic Graphical Models summary.md` |

The PDFs of the articles in the second and third row are fetched by the two earlier scripts where a link is known. `LIBRARY/ARTICLES` held only the files 01 to 20 on 2026-12-01, so those scripts appear not to have been run yet.

## Articles

| # | Article | RC1 source | Source | Relevance | Main thing it offers the inference algorithm |
|---|---|---|---|---|---|
| 208 | Cassandra, Kaelbling & Kurien 1996 | W1 | Abstract and secondary | High | Cheap rules for acting on weighted readings (most likely state, voting, Q-MDP, action entropy), tested on a robot |
| 209 | Bowyer 2021 | W2 | Text queried | Medium | The formulas of those rules in one place; pointers to the classical theory |
| 210 | Celani & Panizon 2024 | W3 | Text queried | Medium | A second comparison of the rules; two formulas for valuing information; the oscillation warning |
| 211 | Humphrys 1997 | W4 | Text queried (first third) | Medium | Four named ways to arbitrate between sources of value; an argument against the highest single value |
| 212 | Reid 1979 | W5 | Abstract and secondary | Medium | Weighted histories with recursive probabilities; ways to bound their number; independent groups |
| 213 | Goldman, Geib & Miller 1999 | W6 | Text queried | Medium–High | The weight of an explanation as a product of choices; plans at once kept apart from alternative explanations |
| 214 | Veness, Ng, Hutter & Silver 2010 | listed with summary 60 | Text queried | High | Context depths weighted by prediction success; own actions extend the context and update nothing |
| 215 | Brekke & Chitre 2018 | listed under W5 | Text queried | Low | Weighted histories are an exact Bayesian update until hypotheses are dropped |

## What the articles say together

1. **Acting on weighted readings has a small set of published cheap rules, and each has a known failure** [208, 209, 210]. Acting on the most likely reading and voting ignore how much is lost under the lighter reading; the weighted average of action values gives no credit for finding out and can loop in place.
2. **Which cheap rule does best depends on the conditions** [208, 210]. In the navigation tests the most-likely-state rule was the most robust; in odour search the weighted average did well with frequent observations and a drawn reading with rare ones. A near-optimal solver beat all of them [210].
3. **Information can be valued without a full search** by an entropy term, used either as a switch or as part of the score [208, 210]. Both sources also describe a variant that measures the entropy of the recommended actions instead of the entropy of the readings.
4. **A weighted history is a standard object outside planning** [212, 213, 215]. Its probability is updated from that of its parent at each event, it is exact as long as nothing is dropped [215], and practice bounds the number by dropping, merging and settling old choices [212].
5. **Readings of which one is true and goals that hold together are different cases** [211, 213]. The first are weighted and normalised; for the second there are several arbitration rules, of which the sum is only one [211].
6. **The agent's own actions never enter the weight** [214]: they extend the context, and only percepts are predicted and scored.

## Full texts not in LIBRARY/ARTICLES (part 4)

With a link (downloaded by `LIBRARY/ARTICLES/download_RC1_articles.ps1`):

- 209 Approximation Methods for Partially Observed Markov Decision Processes: <https://arxiv.org/pdf/2108.13965>
- 210 Olfactory Search: <https://arxiv.org/pdf/2405.03374>
- 211 Action Selection Methods using Reinforcement Learning: <https://humphryscomputing.com/Publications/h.phd.97.pdf>
- 213 A New Model of Plan Recognition: <https://arxiv.org/pdf/1301.6700>
- 214 Reinforcement Learning via AIXI Approximation: <https://arxiv.org/pdf/1007.2049>
- 215 Relationship between Finite Set Statistics and the Multiple Hypothesis Tracker: <https://arl.nus.edu.sg/wp-content/publications/Brekke2018_FiniteSetStatistics.pdf>

Without a direct link:

- 208 Acting under Uncertainty Discrete Bayesian Models for Mobile-Robot Navigation: the PDF is offered on <https://cs.brown.edu/research/pubs/techreports/reports/CS-96-17.html>; save it by hand
- 212 An Algorithm for Tracking Multiple Targets: no free copy found
