# 111 — An Efficient Context-Free Parsing Algorithm

- **Citation:** J. Earley (1970), Communications of the ACM 13, 94–102.
- **Full text:** not in `ARTICLES`. No public PDF link is known to me.
- **What I used:** Memory only; nothing was looked up. Treat details with care.
- **Compared with:** the notes in `WORK/2_IDEA_ANALYSIS/05 T3 - Improvements notes.md` and their analysis (`06 T3 - Analysis of Improvements notes.md`, where this is part of source 23; it bears on N7, Q5), not the manuscript.
- **Relevance to the inference algorithm:** High

## What the article does

- Parses any context-free grammar from left to right. For each input position it keeps a set of items: a rule, how far the rule has been matched, and where the match began.
- Three operations extend the sets: predict (start rules that could come next), scan (advance items that expected the symbol read), complete (when a rule is finished, advance the items that were waiting for it).

## 1. Similarity

- The three rules of N7 for sequence paths are scan, an open item of a higher rule, and a new start.

## 2. Difference

- No probabilities and no noise; an unexpected symbol ends the parse.

## 3. What it can add

- What N7 lacks: the position inside a rule as part of the item, and the completion step that advances the level above.
