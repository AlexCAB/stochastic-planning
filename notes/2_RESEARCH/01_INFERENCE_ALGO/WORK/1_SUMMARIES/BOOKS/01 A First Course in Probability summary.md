# A First Course in Probability: summary

| | |
|---|---|
| **Source file** | `BOOKS\A First Course in Probability 9th Edition.pdf` |
| **Book** | Sheldon Ross, *A First Course in Probability*, 9th edition, Pearson, 2014 |
| **Size** | 475 PDF pages; 10 chapters, answers to selected problems, solutions to the self-test problems |
| **Page numbers** | Printed page numbers are used below. PDF page = printed page + 9 |
| **Level** | Undergraduate. Needs elementary calculus, no measure theory. Many worked examples; each chapter ends with a summary, problems, theoretical exercises and self-test problems with full solutions |
| **Summary written** | 2026-11-29 |
| **Basis of this summary** | Contents, preface, the summary section of every chapter, and general knowledge of the book. It was not read in full. Check the page before citing a detail |

## 1. Overview

The book is the elementary reference for probability as a calculus: how to count, how to condition, how to work with random variables and expectations. It states results for discrete and continuous variables separately and proves them at the level of calculus. For this project it is the place to look up a formula or a standard distribution, and a source of small problems with known answers. The rigorous version of the same material is in `02 A Modern Approach to Probability Theory summary.md`.

## 2. Notation

| Symbol | Meaning |
|---|---|
| $S$, $E$, $E^c$, $EF$ | sample space, event, complement, intersection |
| $P(E \mid F)$ | conditional probability |
| $p(x)$, $f(x)$, $F(x)$ | probability mass function, density, cumulative distribution function |
| $E[X]$, $\mathrm{Var}(X)$, $\mathrm{Cov}(X,Y)$, $\rho(X,Y)$ | expectation, variance, covariance, correlation |
| $M(t) = E[e^{tX}]$ | moment generating function |
| $H(X)$ | entropy |

## 3. Content by chapter

| Ch. | Page | Content |
|---|---|---|
| 1 Combinatorial analysis | 1 | Basic principle of counting; permutations; combinations and the binomial theorem; multinomial coefficients; number of integer solutions of equations |
| 2 Axioms of probability | 21 | Sample space and events; the three axioms; simple propositions and inclusion-exclusion; equally likely outcomes; probability as a continuous set function; probability as a measure of belief (2.7) |
| 3 Conditional probability and independence | 56 | Conditional probability and the multiplication rule; Bayes's formula and the odds form; independent events; $P(\cdot \mid F)$ is a probability, conditional independence (3.5) |
| 4 Random variables | 112 | Discrete random variables; expectation; expectation of a function; variance; Bernoulli, binomial, Poisson, geometric, negative binomial, hypergeometric; expectation of sums; distribution function |
| 5 Continuous random variables | 176 | Density; expectation and variance; uniform, normal, exponential (memoryless property, hazard rate), gamma, Weibull, Cauchy, beta; distribution of a function of a variable |
| 6 Jointly distributed random variables | 220 | Joint distribution functions; independence; sums of independent variables (convolution); conditional distributions, discrete and continuous; order statistics; functions of several variables; exchangeable random variables (6.8) |
| 7 Properties of expectation | 280 | Expectation of sums; moments of the number of events that occur; covariance and correlation; conditional expectation and computing by conditioning (7.5); conditional expectation as the best predictor (7.6); moment generating functions; multivariate normal; general definition of expectation |
| 8 Limit theorems | 367 | Markov and Chebyshev inequalities; weak law of large numbers; central limit theorem; strong law of large numbers; one-sided Chebyshev, Chernoff bounds, Jensen's inequality; error of the Poisson approximation |
| 9 Additional topics | 395 | Poisson process; Markov chains and limiting probabilities; surprise, uncertainty and entropy; coding theory and entropy |
| 10 Simulation | 415 | Inverse transform and rejection methods; simulating discrete distributions; variance reduction: antithetic variables, conditioning, control variates |

## 4. Formulas worth having at hand

**Conditioning (chapter 3).**

$$P(E_1 E_2 \cdots E_n) = P(E_1)\, P(E_2 \mid E_1) \cdots P(E_n \mid E_1 \cdots E_{n-1})$$

$$P(E) = \sum_i P(E \mid F_i)\, P(F_i), \qquad P(F_j \mid E) = \frac{P(E \mid F_j)\, P(F_j)}{\sum_i P(E \mid F_i)\, P(F_i)}$$

$$\frac{P(H \mid E)}{P(H^c \mid E)} = \frac{P(H)}{P(H^c)} \cdot \frac{P(E \mid H)}{P(E \mid H^c)} \quad \text{(odds form)}$$

- Section 3.5: for a fixed $F$, $P(\cdot \mid F)$ satisfies the axioms. Every formula therefore has a conditional version, for example $P(E_1 \mid F) = P(E_1 \mid E_2 F)\, P(E_2 \mid F) + P(E_1 \mid E_2^c F)\, P(E_2^c \mid F)$.
- Events $E_1$ and $E_2$ are conditionally independent given $F$ if $P(E_1 E_2 \mid F) = P(E_1 \mid F)\, P(E_2 \mid F)$. Conditional independence neither implies nor follows from independence.
- Laplace's rule of succession is an example of this section: after $n$ successes in $n$ trials with an unknown, uniformly distributed success probability, the next trial succeeds with probability $(n+1)/(n+2)$.

**Expectation (chapters 4 and 7).**

$$E\Big[\sum_i X_i\Big] = \sum_i E[X_i] \quad \text{(no independence needed)}$$

$$\mathrm{Var}\Big(\sum_i X_i\Big) = \sum_i \mathrm{Var}(X_i) + 2 \sum_{i<j} \mathrm{Cov}(X_i, X_j)$$

$$E[X] = E\big[E[X \mid Y]\big], \qquad \mathrm{Var}(X) = E[\mathrm{Var}(X \mid Y)] + \mathrm{Var}(E[X \mid Y])$$

- Section 7.6: among all functions $g(Y)$, the conditional expectation $E[X \mid Y]$ minimises $E[(X - g(Y))^2]$. It is the best predictor of $X$ from $Y$.

**Bounds and limits (chapter 8).**

$$P\{X \ge a\} \le \frac{E[X]}{a} \;(X \ge 0), \qquad P\{\lvert X - \mu \rvert \ge k\sigma\} \le \frac{1}{k^2}$$

- Central limit theorem: for independent, identically distributed $X_i$ with mean $\mu$ and variance $\sigma^2$, the sum of the first $n$ is approximately normal with mean $n\mu$ and variance $n\sigma^2$.
- Strong law of large numbers: with probability 1 the average of the first $n$ converges to $\mu$. Applied to the indicator of an event, it gives the long-run frequency meaning of $P(A)$.

**Markov chains and entropy (chapter 9).**

$$\pi_j = \sum_i \pi_i P_{i,j}, \quad \sum_j \pi_j = 1; \qquad H(X) = -\sum_i p_i \log_2 p_i$$

- $H(X, Y) = H(Y) + H_Y(X)$ and $H_Y(X) \le H(X)$: observing $Y$ does not, on average, increase the uncertainty about $X$.
- Noiseless coding theorem: the expected length of any uniquely decodable binary code for $X$ is at least $H(X)$.

**Simulation (chapter 10).**

- Inverse transform: if $U$ is uniform on $(0,1)$, then $F^{-1}(U)$ has distribution function $F$.
- Rejection: to sample from density $f$ with a sampler for $g$ and a constant $c \ge f/g$, draw $Y$ from $g$ and accept it with probability $f(Y) / (c\, g(Y))$. The number of rounds is geometric with mean $c$.
- Estimating by simulation is more efficient with antithetic variables, with conditional expectations in place of raw values, and with control variates.

## 5. Distributions (inside covers and chapters 4, 5)

| Distribution | Mass or density | Mean | Variance |
|---|---|---|---|
| Binomial $(n, p)$ | $\binom{n}{i} p^i (1-p)^{n-i}$ | $np$ | $np(1-p)$ |
| Poisson $(\lambda)$ | $e^{-\lambda} \lambda^i / i!$ | $\lambda$ | $\lambda$ |
| Geometric $(p)$ | $p(1-p)^{i-1}$ | $1/p$ | $(1-p)/p^2$ |
| Uniform $(a, b)$ | $1/(b-a)$ | $(a+b)/2$ | $(b-a)^2/12$ |
| Exponential $(\lambda)$ | $\lambda e^{-\lambda x}$ | $1/\lambda$ | $1/\lambda^2$ |
| Normal $(\mu, \sigma^2)$ | $\frac{1}{\sqrt{2\pi}\sigma} e^{-(x-\mu)^2 / 2\sigma^2}$ | $\mu$ | $\sigma^2$ |
| Beta $(a, b)$ | $\propto x^{a-1}(1-x)^{b-1}$ | $a/(a+b)$ | $ab / ((a+b)^2 (a+b+1))$ |

The Poisson distribution approximates the number of successes in many nearly independent trials with small success probabilities.

## 6. Use for this project

| Need | Where |
|---|---|
| Rules for conditioning on a growing set of observed events | 3.2, 3.3, 3.5 |
| Updating the odds of competing hypotheses with each new observation (weights of hypotheses) | 3.3 |
| Estimating a probability from counts and how fast the estimate converges | 8.2 to 8.4 |
| How many samples are needed for a given accuracy (Chebyshev, Chernoff) | 8.2, 8.5 |
| A sequence whose order does not matter; counts as the only relevant information | 6.8 |
| Prediction of one quantity from another | 7.6 |
| Long-run behaviour of a system that moves between situations | 9.2 |
| Uncertainty of a prediction as a number | 9.3 |
| Generating test data with known probabilities; cheaper estimates | 10 |
| Small exercises with solutions for checking an inference routine | self-test problems, p. 435 onward |

## 7. Key takeaways

1. Conditioning is used as a method of calculation throughout the book, not only as a way to include information: pick the event or variable that makes the rest easy, compute given it, and average.
2. Linearity of expectation needs no independence. Many counting problems are solved by writing the count as a sum of indicators.
3. Conditional probabilities obey all the rules of probabilities. Anything proved for $P$ holds for $P(\cdot \mid F)$.
4. The laws of large numbers are what justify reading a ratio of counts as a probability, and the inequalities of chapter 8 say how far off a ratio can be.

## 8. Links

- `02 A Modern Approach to Probability Theory summary.md` in this folder for the measure-theoretic treatment.
- `03 Probabilistic Graphical Models summary.md`, section 3.1, for the same basics in the notation used for graphical models.
