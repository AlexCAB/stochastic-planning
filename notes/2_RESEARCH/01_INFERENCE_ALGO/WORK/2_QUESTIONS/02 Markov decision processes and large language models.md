# Markov decision processes and large language models

- **Question:** is there research that explores Markov decision processes (MDPs) in the context of large language models (LLMs)?
- **Written:** 2026-12-04
- **Answer in one line:** yes, a large body of work, in five lines; 19 works are summarised below.
- **How far each kind of claim was checked:**
  - Every work was found by web search and by its arXiv record on 2026-12-04, and its DOI was resolved.
  - The summaries rest on the text of each paper as queried through a tool that answers questions about a page. I did not read the texts myself, so check an exact number against the paper before reusing it.
  - The tool sees roughly the first 100,000 characters of a page. For long papers the later sections were not covered; each summary says what was missing.
  - No citation-graph step was run. This is a map of the main lines, not a complete census.
  - The remarks on the inference algorithm are my own and untested.

How to read this file:

- Each work is cited as a link to its DOI. Year and first author are taken from the retrieved record; for journal versions the year is that of the journal record.
- "Summary 60" and similar point to the files in `WORK/1_SUMMARIES/ARTICLES/`. None of the 19 works has a summary there yet.
- "The notes" are the T1 to T3 notes and their analyses in `WORK/3_IDEA_ANALYSIS/`.

---

## 1. Overview

Research joining MDPs and LLMs falls into five lines.

| Line | What plays the part of the MDP | Works below |
|---|---|---|
| A. Generation as an MDP | writing a response token by token; used to fine-tune the model | 2.1 to 2.4 |
| B. Agents as partially observable MDPs | an LLM acting in an environment through text | 3.1 to 3.2 |
| C. The model as a Markov chain | the LLM itself, as a stochastic process over contexts | 4.1 |
| D. LLM as part of an MDP solver | the LLM supplies the world model, the policy or the reward; a classical planner searches | 5.1 to 5.5 |
| E. Reinforcement learning in context | a frozen LLM solves a decision problem from data in its prompt | 6.1 to 6.4 |

Three surveys cover the field as a whole (section 7).

What the works say together:

1. **Token-level generation is a deterministic, tree-shaped MDP**, and this view is now standard for fine-tuning (2.1 to 2.4). The alternative view, one response as one action of a bandit, loses information that a reward per token keeps (2.2).
2. **Agents are modelled as partially observable MDPs whose state is the text history** (3.1, 3.2, 7.3). Theory exists for a planner that learns from its context, and it needs deliberate exploration to avoid linear regret (3.1).
3. **Search over a tree of states with the LLM as proposer helps** (5.1 to 5.3), whether the next state comes from the LLM (5.1), from a belief sampled from the LLM (5.2) or from the real environment (5.3).
4. **Whether the LLM is a reliable world model is contested** (5.5 against 5.1). Both sides agree that the gain comes from a search or a check outside the model.
5. **A frozen LLM can run policy iteration in its prompt on small problems** (6.1), but it does not explore reliably without help (6.2).
6. **The state space of the model as a Markov chain is of order T^K** for vocabulary T and window K (4.1). None of the works offers a principled compression of the history.

## 2. Line A: generation as an MDP

### 2.1 Ramamurthy et al. 2022: reinforcement learning for text generation

- **Citation:** [Ramamurthy 2022](https://doi.org/10.48550/arXiv.2210.01241), 'Is Reinforcement Learning (Not) for Natural Language Processing: Benchmarks, Baselines, and Building Blocks for Natural Language Policy Optimization', 8 authors, ICLR 2023.
- **Read:** first half of the text; the paper has no limitations section in that part.
- **The MDP:** state = task prompt plus tokens generated so far; action = next token; transition = append the token, deterministic; the episode ends at a length limit or an end token; reward at the end, computed from the finished text. Discount 0.95. With discount 1 the problem reduces to a bandit, which did worse on naturalness. A per-token penalty for moving away from the initial model keeps the text fluent.
- **What it offers:** a library (RL4LMs) and a benchmark of seven generation tasks (GRUE) in which the supervision is a reward function and not a target string.
- **Method of its own:** NLPO. The vocabulary (about 50,000 tokens) is the action space, and its size makes learning unstable. NLPO keeps a periodically refreshed copy of the policy that masks all but the most probable tokens (top-p 0.9), which shrinks the action space during training.
- **Findings:**
  - Reinforcement learning beats supervised training where the untrained model is already reasonable; supervised training wins where it is not.
  - Supervised warm start followed by reinforcement learning is best overall, and NLPO generally beats PPO.
  - A reward model trained on 10% of the labels gave better policies than supervised training on about five times more data.
  - Without the penalty term the policy exploits the reward.
- **Limits:** training is still unstable; one model per task; human preference data had low agreement between annotators.
- **For the inference algorithm:** an example of how a very large action set is handled by masking to the plausible actions under the current policy, which is what the habit does for the planner in the notes.

### 2.2 Zhong et al. 2024: from bandit to MDP in fine-tuning from human feedback

- **Citation:** [Zhong 2024](https://doi.org/10.48550/arXiv.2404.18922), 'DPO Meets PPO: Reinforced Token Optimization for RLHF', 9 authors, ICML 2025.
- **Read:** the whole text within the tool's range.
- **The MDP:** state = prompt plus response tokens so far; action = next token; transition deterministic; reward per token; horizon H. Preferences between two responses follow a Bradley-Terry model over the summed token rewards.
- **The argument for the MDP view (its Proposition 3.2):** with a reward only for the whole response, finding the best response needs on the order of A^H samples (A = vocabulary size). With a reward per token it needs A^min(ξ+1, H), where ξ measures how unlikely the best response is and is typically far below H.
- **Method (RTO):** learn a per-token reward from preference data, taking the implicit reward of a DPO-trained model as the token-level signal, then optimise that dense reward with PPO.
- **Results:** Llama-3-8B on UltraFeedback. AlpacaEval 2 length-controlled win rate 27.0, against 19.5 for PPO and 17.4 for DPO. Arena-Hard win rate 21.4 against 15.6 and 13.8. The method reaches PPO's level with about one eighth of the data.
- **Limits:** the theory assumes linear rewards and a known transition; the practical method is not covered by the guarantees; one base model, two benchmarks, LLM judges.
- **For the inference algorithm:** a formal statement of why rewards on events are worth more than a reward on the whole episode, which the T3 analysis recommends.

### 2.3 Rafailov et al. 2024: the language model as a Q-function

- **Citation:** [Rafailov 2024](https://doi.org/10.48550/arXiv.2404.12358), 'From r to Q*: Your Language Model is Secretly a Q-Function', 4 authors, COLM 2024.
- **Read:** most of the text; no limitations section in that part.
- **The MDP:** the same token-level MDP, deterministic and tree-shaped.
- **Claim:** in maximum-entropy reinforcement learning the optimal policy is a softmax over the optimal Q-function. In a deterministic tree-shaped MDP there is a one-to-one mapping between reward functions and optimal Q-functions (its Lemma 1). The logits of a language model can therefore be read as the optimal soft Q-function for some reward, and DPO fits the implied per-token reward, β·log(π/π_ref), to the preference data.
- **Consequences shown:**
  - **Credit assignment.** In examples the implied reward is highest on the erroneous tokens of a rejected summary. The authors call this an early sign.
  - **Search.** Searching for high-reward sequences is equivalent to likelihood search over the trained policy. A 5-beam search raised the win rate by roughly 10 to 15 points; wider beams made outputs longer and worse.
  - **Reference policy.** The expected implied reward equals the negative divergence from the reference policy, so it falls during training.
- **Limits:** the equivalence needs deterministic transitions and a tree; small experiments (one 2.8B model, one dataset, 256 prompts).
- **For the inference algorithm:** the idea that a stored preference over next steps already is a value function, under stated conditions. It does not carry over directly, because the worlds of the notes are stochastic and their graphs are not trees.

### 2.4 Chaudhari et al. 2024: a critical analysis of the approach

- **Citation:** [Chaudhari 2024](https://doi.org/10.48550/arXiv.2404.08555), 'RLHF Deciphered: A Critical Analysis of Reinforcement Learning from Human Feedback for LLMs', 8 authors, preprint.
- **Read:** first part of the text; the discussion and conclusion were not covered.
- **The MDP:** as above, with the remarks that the action space is very large (about 32,000 tokens for LLaMA), the space of initial states is effectively unbounded, and transitions are deterministic.
- **Main analysis:** the reward model is the weak part.
  - Its training problem is underdetermined: many reward functions fit the preference data and few match the intended one.
  - **Misgeneralisation:** feedback covers a tiny part of the possible contexts and outputs.
  - **Sparsity:** feedback comes only for complete outputs.
  - **Misspecification:** one scalar averages annotators who disagree.
- **On training:** with a penalty of weight β for leaving the pretrained model, the converged policy is proportional to the pretrained model times exp(reward/β). Errors of the reward model do most damage on unfamiliar contexts and lead to reward exploitation and invented content; a larger β reduces this at a cost in performance.
- **For the inference algorithm:** a catalogue of what goes wrong when a learned reward is optimised hard, relevant to any learned value in the notes.

## 3. Line B: agents as partially observable MDPs

### 3.1 He et al. 2024: theory of an LLM planner

- **Citation:** [He 2024](https://doi.org/10.48550/arXiv.2405.19883), 'From Words to Actions: Unveiling the Theoretical Underpinnings of LLM-Driven Autonomous Systems', 4 authors, ICML 2024.
- **Read:** the first part of a very long text. The full list of assumptions was not covered. No experiments were in the part read.
- **Model:** three parts in a hierarchy.
  - The **planner** (the LLM) works in a language-conditioned partially observable MDP. Its actions are subgoals in language. It sees only text reports.
  - The **actor** executes a subgoal in an ordinary MDP with a short horizon, using pretrained skills.
  - The **reporter** turns physical observations into text.
  - An unknown latent variable stands for the environment's transitions and the actor's behaviour; its set of values is finite.
- **Results:**
  - A planner pretrained on mixed expert trajectories performs Bayesian aggregated imitation learning through its context (Proposition 4.2).
  - Following that planner naively can give linear regret (Proposition 4.3).
  - Deviating from it occasionally (ε-greedy) gives sublinear regret when the pretraining error is small (Theorem 4.6).
  - In the practical setting the regret is a term of order √T plus a term for the statistical error of pretraining (Theorem 5.7).
  - Extensions: the LLM as a world model that infers the transition model; several actors.
- **For the inference algorithm:** the closest formal counterpart of the notes' split between abstract planning and concrete execution. Its second result is the same warning as in the T3 analysis: a planner that only imitates what its data did does not explore.

### 3.2 Liu et al. 2023: plan several steps, act one

- **Citation:** [Liu 2023](https://doi.org/10.48550/arXiv.2309.17382), 'Reason for Future, Act for Now: A Principled Framework for Autonomous LLM Agents with Provable Sample Efficiency', 7 authors, accepted at ICML.
- **Read:** the first part of a very long text. The regret formula was garbled in the copy, and neither the assumptions nor the experimental numbers were covered.
- **Model:** an infinite-horizon Bayesian adaptive MDP. The unknown transition and reward model is drawn from a prior. The agent's memory of past states, actions, rewards and next states is its information state.
- **Algorithm (RAFA):**
  1. From the memory, the LLM estimates the model or the values (learning).
  2. It plans a trajectory several steps ahead from the current state (planning). Depending on the task this emulates value iteration, random shooting or tree search.
  3. It executes only the first action of the plan, stores the feedback, and re-plans when a switching condition holds.
- **Result:** a regret bound of order √T, according to the abstract. Two variants improve exploration: an optimism bonus and posterior sampling.
- **Experiments:** Game of 24, ALFWorld, BlocksWorld and Tic-Tac-Toe; the paper says it outperforms earlier frameworks.
- **For the inference algorithm:** the same loop as in N13 of the T3 notes, plan ahead, do one step, re-plan after the event, with a regret analysis attached. The posterior-sampling variant matches the "one drawn reading" rule in `WORK/2_QUESTIONS/01 How other works weight a history.md`.

## 4. Line C: the model as a Markov chain

### 4.1 Zekri et al. 2024

- **Citation:** [Zekri 2024](https://doi.org/10.48550/arXiv.2410.02724), 'Large Language Models as Markov Chains', 6 authors, preprint.
- **Read:** the first 200,000 characters of a very long text, up to the middle of its section 4.3.
- **Construction:** an autoregressive model with vocabulary size T and context window K is a Markov chain whose states are all token sequences of length up to K. There are T(T^K − 1)/(T − 1) of them, of order T^K. A transition appends the predicted token and drops the oldest one when the window is full, so the transition matrix is sparse and has a block structure.
- **Results:**
  - The chain has a unique stationary distribution (Proposition 3.3).
  - It approaches that distribution at a rate bounded by (1 − 2ε)^(⌊n/K⌋ − 1), where ε is the smallest entry of the K-step transition matrix on the recurrent class (Proposition 3.4). Temperature changes the speed: on a toy model, temperature 0.2 had not converged after 10^6 steps, temperature 1 took about 300 steps and temperature 2 about 30.
  - A generalisation bound for pretraining on dependent data, of order 1/√(number of training sequences) (Theorem 4.2).
  - A bound for learning a Markov chain from the prompt, of order 1/√(prompt length) scaled by the mixing time (Theorem 4.3).
- **Experiments:** a toy model with T = 2 and K = 3; Llama and Gemma models from 2B to 27B parameters; Mistral 7B on random 3-state chains.
- **Limits stated:** one constant of the bounds needs the pretraining data and was not estimated; one result assumes perfect pretraining.
- **For the inference algorithm:** the exact size of the state space when the state is the recent history. It is the same T^K that the T3 notes face with a context of K events, and the paper offers no compression.

## 5. Line D: the LLM as part of an MDP solver

### 5.1 Hao et al. 2023: the LLM as world model, with tree search

- **Citation:** [Hao 2023](https://doi.org/10.18653/v1/2023.emnlp-main.507), 'Reasoning with Language Model is Planning with World Model', 7 authors, EMNLP 2023.
- **Read:** the main text.
- **The MDP:** states are the situation at a reasoning step (block configurations, values of intermediate variables, known facts); actions are next steps proposed by the LLM; the same LLM predicts the next state; rewards combine the likelihood of the action, agreement between sampled answers, the LLM's own judgement and task heuristics.
- **Planner:** Monte Carlo tree search with the UCT rule: select, expand with sampled actions, simulate with a cheap reward, back up Q-values.
- **Results:**

| Task | Chain-of-thought prompting | Tree search (RAP) |
|---|---|---|
| Blocksworld, 2-step | 0.17 | 1.00 |
| Blocksworld, 4-step | 0.02 | 0.88 |
| Blocksworld, 6-step | 0.00 | 0.42 |
| GSM8K (arithmetic word problems) | 29.4% | 51.6% |
| PrOntoQA, prediction accuracy | 87.8% | 94.2% |

- **Limits:** the LLM is frozen, so the world model is only as good as its pretraining.
- **For the inference algorithm:** the nearest published relative of the planning graph: a tree of predicted states, values backed up from simulated futures, one model serving as habit and as predictor. The difference is where the predictions come from: an LLM's general knowledge there, the agent's own samples in the notes.

### 5.2 Zhao et al. 2023: world model or policy?

- **Citation:** [Zhao 2023](https://doi.org/10.48550/arXiv.2305.14078), 'Large Language Models as Commonsense Knowledge for Large-Scale Task Planning', 3 authors, NeurIPS 2023.
- **Read:** the whole text within the tool's range.
- **Problem:** rearranging objects in a household (VirtualHome), a large partially observable MDP with actions such as pick, place, open, close and move.
- **Method (LLM-MCTS):** the LLM has two parts. It samples where objects are likely to be, which gives a prior belief over world states. And it serves as a heuristic policy that guides the choice of actions inside the tree search. The search chooses the action.
- **Results:** on 800 tasks, plain UCT solved none. On new compositions of three tasks in known apartments, the method solved 33.6% against 5.4% for the LLM used as a policy alone. Both the prior belief and the heuristic policy contribute.
- **The description-length argument:** use the LLM as a world model when the model is much shorter to describe than the policy. Multiplication: a small digit table plus an algorithm against a huge lookup table. Air travel: a sparse graph of flights against a table of all routes.
- **Limits:** about 68 seconds per decision; most failures came from the policy part.
- **For the inference algorithm:** two things. A belief over hidden states sampled from prior knowledge and then searched, which is the POMCP scheme (summary 144) with a learned prior. And a criterion for when to store transitions and plan, and when to store behaviour: by which of the two is shorter.

### 5.3 Zhou et al. 2023: tree search with the real environment

- **Citation:** [Zhou 2023](https://doi.org/10.48550/arXiv.2310.04406), 'Language Agent Tree Search Unifies Reasoning Acting and Planning in Language Models', 5 authors, preprint in the record I retrieved.
- **Read:** the first part of the text; the Game of 24 results and the full WebShop table were not covered.
- **Setting:** a node of the tree is the input plus the sequence of actions and observations so far. Actions are environment actions and reasoning steps. Unlike 5.1 there is no LLM world model: the next observation comes from the real environment.
- **Search:** selection by UCT; expansion by sampling several actions from the LLM; evaluation of a new node by the LLM's own assessment combined with a consistency score, after the environment has answered; simulation to a terminal state; back-up; and after a failure a written reflection that is kept as context for later trials.
- **Results:** HotPotQA exact match with GPT-3.5: ReAct 0.32, Reflexion 0.51, RAP 0.54, this method 0.63, and 0.71 in a combined variant. HumanEval pass@1 with GPT-3.5: ReAct 56.9, Reflexion 68.1, RAP 63.1, this method 83.8; with GPT-4, 92.7.
- **Assumption:** the environment can be reset to an earlier state. The authors argue this is easy for text tasks, where an earlier state is restored by re-sending the earlier text.
- **Limits:** cost grows with the number of sampled nodes; the question-answering test tells the agent whether its answer was right.
- **For the inference algorithm:** the reset assumption is the one the notes cannot make in a real world, which is why they plan on stored samples instead.

### 5.4 Benechehab et al. 2024: predicting continuous dynamics in context

- **Citation:** [Benechehab 2024](https://doi.org/10.48550/arXiv.2410.11711), 'Zero-shot Model-based Reinforcement Learning using Large Language Models', 9 authors, ICLR 2025.
- **Read:** the whole text within the tool's range.
- **Setting:** MDPs with continuous states. Each state dimension is rescaled and written as digit tokens; the model's probabilities over the digit tokens give a distribution for the next value. No fine-tuning.
- **Two obstacles and the method (DICL):** actions have to enter the context, and state and action dimensions are correlated. The method decorrelates the features with principal component analysis, forecasts each component with the LLM, and transforms back.
- **Uses:**
  - **Policy evaluation:** run the first part of an episode for real and predict the rest.
  - **Data augmentation:** add LLM-generated transitions to the replay buffer of an off-policy learner. Early learning is faster on Pendulum and HalfCheetah; performance drops as the share of generated data grows.
- **Theory:** a bound on the gap between true and model-estimated return for short branched rollouts. The gap shrinks with a longer context and grows with the length and frequency of the branches.
- **Finding on uncertainty:** the LLM's predicted distributions are well calibrated.
- **Limits:** only linear dependencies are removed; a burn-in of about 70 steps before predictions are accurate; depends on a tokenizer with one token per number up to 999.
- **For the inference algorithm:** evidence that a sequence model fed only with the trajectory so far can serve as a calibrated one-step predictor, and that short model rollouts branching off real data are safer than long ones.

### 5.5 Kambhampati et al. 2024: the case against

- **Citation:** [Kambhampati 2024](https://doi.org/10.48550/arXiv.2402.01817), 'LLMs Can't Plan, But Can Help Planning in LLM-Modulo Frameworks', 8 authors, ICML 2024. A position paper.
- **Read:** the whole text within the tool's range.
- **Claim:** autoregressive LLMs cannot plan by themselves and cannot reliably verify plans.
- **Evidence:**
  - Across planning domains of the PlanBench kind, the best model tested produced a correct plan about 12% of the time on average.
  - Zero-shot Blocksworld accuracy ranged from 0.5% to 59.3% across models. On a variant with obfuscated names it was between 0% and 4.3%. The authors read the drop as approximate retrieval and not planning.
  - In a graph-colouring study the model verified solutions no better than it produced them, and iterated self-critique did not help.
- **Proposal (LLM-Modulo):** the LLM generates candidate plans; a bank of external critics checks them (sound verifiers for hard constraints, softer checks for style); a controller turns the criticism into the next prompt. Soundness comes from the verifiers; completeness depends on what the LLM proposes.
- **Results of the proposal:** Blocksworld 82% within 15 rounds, Logistics 70%, the obfuscated variant about 10%.
- **On other methods:** step-by-step prompting is called largely ineffective for planning; the tree in tree-of-thoughts methods is described as a way to vary prompts.
- **For the inference algorithm:** a reminder to test a planner on a world whose surface is unfamiliar. A planner that works from its own samples, as in the notes, does not depend on familiar names, and that is a property worth showing in the test worlds.

## 6. Line E: reinforcement learning in context

### 6.1 Brooks et al. 2022: policy iteration in the prompt

- **Citation:** [Brooks 2022](https://doi.org/10.48550/arXiv.2210.03821), 'Large Language Models can Implement Policy Iteration', 4 authors, NeurIPS 2023.
- **Read:** the conference version, whole text within the tool's range.
- **Method (in-context policy iteration):** no gradient step anywhere.
  1. A store holds the trajectories experienced so far.
  2. To value an action, the LLM is prompted with stored transitions and simulates a rollout: it predicts the next observation, the reward and whether the episode ends, and it chooses the following actions, prompted with stored behaviour.
  3. The Q-value of the action is the discounted sum of the simulated rewards.
  4. The agent takes the action with the highest Q-value. The new trajectory joins the store.
  5. Better stored behaviour gives better rollouts, which gives better behaviour.
- **Tests:** six small domains (chain, distractor chain, maze, mini catch, mini invaders, point-mass); five models from 6B parameters up to the largest Codex.
- **Results:** only the largest model learned good policies in all six domains; the smaller ones mostly failed except on the simplest. It learned faster than tabular Q-learning, which needs several thousand steps on all but the simplest domain. Removing the argmax, or any of several prompt devices, broke learning on some domain.
- **Errors observed:** rollouts sometimes give wrong values, for instance when the prompt is dominated by one action.
- **Limits:** states must fit in text and trajectories in the context window; described as preliminary.
- **For the inference algorithm:** the closest work to the notes in this list. Stored trajectories are the knowledge, values come from rollouts over what was stored, and behaviour improves by acting on those values. The differences: the notes build an explicit graph with counts where this work lets an LLM generalise from examples in a prompt, and the notes compute an expectation by a backup where this work samples rollouts. The observed error, a rollout policy stuck on one action, is the habit problem analysed for T3.

### 6.2 Krishnamurthy et al. 2024: can LLMs explore?

- **Citation:** [Krishnamurthy 2024](https://doi.org/10.48550/arXiv.2403.15371), 'Can large language models explore in-context?', 5 authors, NeurIPS 2024.
- **Read:** most of the text; the end of the discussion was not covered.
- **Setup:** multi-armed bandits with 5 arms, a gap of 0.2 between the best arm and the rest, and 100 rounds. The LLM gets the description and the history in its prompt. GPT-3.5, GPT-4 and Llama2-13B; 32 prompt designs from five binary choices.
- **Finding:** exactly one configuration explored satisfactorily: GPT-4 with a suggestive framing, a history summarised outside the model (averages per arm), a reinforced chain of thought and temperature 0. The same configuration with the raw history failed.
- **Failure modes:**
  - **Suffix failure:** after some early rounds the model never or almost never chooses the best arm again. All but five configurations showed it in at least 15% of runs.
  - **Uniform-like failure:** the model keeps choosing all arms about equally and never narrows down.
- **Conclusion:** current models may explore in simple settings with careful prompting but do not do so robustly by default. Summarising the history outside the model may not be possible in harder settings.
- **Limits:** few runs per configuration because of cost; bandits only.
- **For the inference algorithm:** the suffix failure is the outcome the T3 analysis predicts for a planner whose values are averages over its own past behaviour. And the one success needed counts and averages per action handed to the model, which is what the knowledge base of the notes stores explicitly.

### 6.3 Song et al. 2025: improvement from rewards during inference

- **Citation:** [Song 2025](https://doi.org/10.48550/arXiv.2506.06303), 'Reward Is Enough: LLMs Are In-Context Reinforcement Learners', 7 authors, preprint.
- **Read:** the whole text within the tool's range.
- **Method:** several rounds on the same task. The prompt of each round holds the task, the earlier attempts and a scalar reward for each. No weights change and no verbal feedback is given. An instruction per round says either to try something different from the past or to build on the best attempts.
- **Results:** Game of 24 with GPT-4.1: 90% after 50 trials, against 49% for picking the best of N independent attempts and 44 to 47% for reflection methods. Gains also on a text-game benchmark, on creative writing and on competition mathematics.
- **Evidence that this is learning from reward:** it still improves when the reward comes from the same LLM acting as judge; it degrades with rewards set to zero, with a short context or without the instruction; exploring without rewards does worse.
- **Limits:** gains need long contexts; small task sets; the evidence is behavioural, which the authors call a duck test.
- **For the inference algorithm:** attempts with rewards kept as a growing history are samples in the sense of the notes, and the alternation of explore and exploit instructions is a hand-made exploration rule.

### 6.4 Zhang et al. 2026: fine-tuning for sequential decisions

- **Citation:** [Zhang 2026](https://doi.org/10.48550/arXiv.2605.09009), 'Large Language Models for Sequential Decision-Making: Improving In-Context Learning via Supervised Fine-Tuning', 3 authors, preprint.
- **Read:** the whole text within the tool's range.
- **Settings:** fully observable MDPs, partially observable ones with noisy observations, and "ambiguous" partially observable ones in which the model itself is uncertain. Trajectories are written as text; a few demonstration trajectories form the context.
- **Method:** fine-tune Llama-2-7B with low-rank adapters on trajectories labelled by an optimal or near-optimal oracle (backward induction, with beliefs or robust variants where needed). At test time no parameters change.
- **Theory:** for linear MDPs, one linear attention layer trained this way can be read as estimating the optimal Q-function from the context. The suboptimality bound has two terms: an estimation error that falls with more context trajectories, and a bias that falls with more training trajectories.
- **Results:** on a synthetic energy-management task with horizons 5, 10 and 15, the gap to the optimum was about 58%, 50% and 46% for random behaviour; 16%, 31% and 43% for the model used in context only; and 3%, 15% and 15% after fine-tuning.
- **Limits:** needs an oracle; theory for one linear layer; synthetic environments only.
- **For the inference algorithm:** a measurement of how fast in-context decision quality falls with the horizon when nothing computes a backup: from a 16% gap at 5 steps to 43% at 15.

## 7. Surveys

### 7.1 Cao et al. 2025: roles of the LLM in reinforcement learning

- **Citation:** [Cao 2025](https://doi.org/10.1109/TNNLS.2024.3497992), 'Survey on Large Language Model-Enhanced Reinforcement Learning: Concept, Taxonomy, and Methods', 10 authors, IEEE Transactions on Neural Networks and Learning Systems. Preprint arXiv:2404.00282.
- **Read:** about two thirds of the preprint.
- **Frame:** the classical MDP tuple and the agent-environment loop. The LLM can take four roles in it.

| Role | What the LLM does | Examples named |
|---|---|---|
| Information processor | turns observations or instructions into usable representations, or translates them into a formal task language | HELM, RLang |
| Reward designer | scores behaviour, or writes reward code that is evaluated and refined | Eureka, Text2Reward |
| Decision-maker | chooses actions as a sequence model, or proposes candidate actions for another learner | SayCan, instructRL |
| Generator | simulates trajectories as a world model, or explains a policy | Dynalang |

- **Challenges it lists:** invented content and systematic bias, weak adaptation to new environments, computing cost.

### 7.2 Pternea et al. 2024: a taxonomy by direction of help

- **Citation:** [Pternea 2024](https://doi.org/10.1613/jair.1.15960), 'The RL/LLM Taxonomy Tree: Reviewing Synergies Between Reinforcement Learning and Large Language Models', 7 authors, Journal of Artificial Intelligence Research. Preprint arXiv:2402.01874.
- **Read:** the first half of the preprint; its last two sections were not covered.
- **Three classes:**
  - **RL4LLM:** reinforcement learning improves an LLM on language tasks (fine-tuning with or without human feedback, prompt search).
  - **LLM4RL:** an LLM helps train an agent on a task that is not about language, by designing rewards, proposing goals, or supplying a policy prior.
  - **RL+LLM:** separately trained models are combined for planning.
- **Shortcomings it reports:** unstable training in the first class; about 10% of generated reward code incorrect in the second.

### 7.3 Zhang et al. 2025: from single-step to agentic reinforcement learning

- **Citation:** [Zhang 2025](https://doi.org/10.48550/arXiv.2509.02547), 'The Landscape of Agentic Reinforcement Learning for LLMs: A Survey', 25 authors, Transactions on Machine Learning Research.
- **Read:** the first quarter of a long text; of the applications only search and code agents were covered.
- **Two formalisations set side by side:**

| | Conventional fine-tuning | Agentic |
|---|---|---|
| Process | a degenerate MDP with one step | a partially observable MDP with many steps |
| State | one prompt | a world state seen through observations |
| Action | a whole text | text and structured actions such as tool calls |
| Transition | deterministic, straight to the end | stochastic |
| Reward | one score for the response | per step, sparse task success plus denser parts |

- **Capabilities treated as learnable by reinforcement:** planning, tool use, memory, reasoning, self-improvement, perception.
- **Open problems it lists:** credit assignment over long horizons, stability of training, memory with structure (graphs), which it calls largely unexplored.

## 8. For the inference algorithm, in short

| Point of the notes | Closest work here | What it adds |
|---|---|---|
| Values from stored trajectories | 6.1 | a working loop of the same kind, and its observed failure when the rollout policy is one-sided |
| Planning graph over predicted states | 5.1, 5.3 | tree search with a learned proposer; the role of resets |
| Belief over readings of the present | 5.2 | a sampled prior belief searched in the POMCP manner (summary 144) |
| Plan ahead, act one step, re-plan | 3.2 | the same loop with a regret bound and a posterior-sampling variant |
| Abstract planning above concrete execution | 3.1 | a formal hierarchy, and a proof that imitation without exploration fails |
| Exploration | 6.2, 3.1 | measured failure modes; the need for explicit counts per action |
| Size of the context | 4.1 | the state space of a history of length K is of order T^K |
| Rewards on events | 2.2 | a sample-complexity argument for rewards per step |
| World model or habit | 5.2 | a description-length criterion for which to store |
| Test worlds | 5.5 | test on worlds with unfamiliar surface |

Related summaries already in `WORK/1_SUMMARIES/ARTICLES/`: 39 (Decision Transformer), 60 and 214 (a tree search over histories with a learned mixture model), 143 (UCT), 144 (POMCP), 63 (posterior sampling).

## 9. Sources

All links were resolved on 2026-12-04. Public texts: every work below has a free copy at `https://arxiv.org/abs/<number>`.

| # | Work | arXiv | Published |
|---|---|---|---|
| 2.1 | Ramamurthy et al. 2022 | 2210.01241 | ICLR 2023 |
| 2.2 | Zhong et al. 2024 | 2404.18922 | ICML 2025 |
| 2.3 | Rafailov et al. 2024 | 2404.12358 | COLM 2024 |
| 2.4 | Chaudhari et al. 2024 | 2404.08555 | preprint |
| 3.1 | He et al. 2024 | 2405.19883 | ICML 2024 |
| 3.2 | Liu et al. 2023 | 2309.17382 | ICML (year not checked) |
| 4.1 | Zekri et al. 2024 | 2410.02724 | preprint |
| 5.1 | Hao et al. 2023 | 2305.14992 | EMNLP 2023 |
| 5.2 | Zhao et al. 2023 | 2305.14078 | NeurIPS 2023 |
| 5.3 | Zhou et al. 2023 | 2310.04406 | venue not checked |
| 5.4 | Benechehab et al. 2024 | 2410.11711 | ICLR 2025 |
| 5.5 | Kambhampati et al. 2024 | 2402.01817 | ICML 2024 |
| 6.1 | Brooks et al. 2022 | 2210.03821 | NeurIPS 2023 |
| 6.2 | Krishnamurthy et al. 2024 | 2403.15371 | NeurIPS 2024 |
| 6.3 | Song et al. 2025 | 2506.06303 | preprint |
| 6.4 | Zhang et al. 2026 | 2605.09009 | preprint |
| 7.1 | Cao et al. 2025 | 2404.00282 | IEEE TNNLS |
| 7.2 | Pternea et al. 2024 | 2402.01874 | JAIR |
| 7.3 | Zhang et al. 2025 | 2509.02547 | TMLR |
