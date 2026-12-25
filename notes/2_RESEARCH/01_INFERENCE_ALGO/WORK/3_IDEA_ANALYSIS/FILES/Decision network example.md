# Example: Decision Networks

Source image: ![[Decision network example.png]]

Slide 9 of CS188, lecture 17 "Decision Networks and VPI".

## Extracted text

### Left side: calculations

**Umbrella = leave**

$$
\mathrm{EU}(\text{leave} \mid \text{bad}) = \sum_{w} P(w \mid \text{bad})\, U(\text{leave}, w) = 0.34 \cdot 100 + 0.66 \cdot 0 = 34
$$

**Umbrella = take**

$$
\mathrm{EU}(\text{take} \mid \text{bad}) = \sum_{w} P(w \mid \text{bad})\, U(\text{take}, w) = 0.34 \cdot 20 + 0.66 \cdot 70 = 53
$$

**Optimal decision = take**

$$
\mathrm{MEU}(F = \text{bad}) = \max_{a} \mathrm{EU}(a \mid \text{bad}) = 53
$$

### Right side: tables

Utility table `U(A, W)`:

| A     | W    | U(A,W) |
| ----- | ---- | ------ |
| leave | sun  | 100    |
| leave | rain | 0      |
| take  | sun  | 20     |
| take  | rain | 70     |

Posterior of weather given the forecast, `P(W | F=bad)`:

| W    | P(W\|F=bad) |
| ---- | ----------- |
| sun  | 0.34        |
| rain | 0.66        |

### Node labels in the diagram

`Umbrella`, `Weather`, `U`, `Forecast =bad`

## Network description

The network has four nodes of three kinds and three directed edges.

| Node     | Shape             | Kind                   | Values       |
| -------- | ----------------- | ---------------------- | ------------ |
| Umbrella | rectangle         | decision (action) node | leave, take  |
| Weather  | oval              | chance node, hidden    | sun, rain    |
| Forecast | oval, shaded grey | chance node, observed  | fixed to bad |
| U        | diamond           | utility node           | number       |

Edges:

- `Umbrella -> U`: the utility depends on the chosen action.
- `Weather -> U`: the utility depends on the actual weather.
- `Weather -> Forecast`: the forecast is a noisy observation caused by the weather.

```
[Umbrella] ----\
                >--> <U>
(Weather) -----/
    |
    v
(Forecast = bad)   <- shaded: observed evidence
```

Things to note:

- `Umbrella` has no parents: the agent sets it, so it has no probability distribution.
- There is no edge between `Umbrella` and `Weather`: the action does not change the weather, and the weather does not determine the action.
- No edge from `Forecast` to `Umbrella` is drawn. The forecast influences the decision only as evidence that the expected utility is conditioned on.
- `U` has two parents (`Umbrella`, `Weather`) and no children; its table is a deterministic function, not a distribution.
- `Weather` is never observed. The evidence `Forecast = bad` updates its distribution to `P(W | F=bad)` = (sun 0.34, rain 0.66); this posterior is given on the slide as already computed.

## How the decision is made

1. Fix the evidence: `Forecast = bad`.
2. For each action, compute the posterior over the parents of `U` that are chance nodes (here `Weather`).
3. Compute the expected utility of each action: 34 for leave, 53 for take.
4. Choose the action with the maximum expected utility: take, with MEU = 53.

## Illustration

Bottom right: a cartoon robot holding a closed green umbrella looks at a radio. A speech bubble from the radio shows a rain cloud and a question mark.
