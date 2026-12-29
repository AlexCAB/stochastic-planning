"""
Inference of unobserved nodes on a knowledge base of split samples.
Prototype for the report "04 Inference of unobserved nodes on approximate samples.md"
(WORK/2_QUESTIONS).  Standard library only.  Run:  python split_samples_inference.py

Model in short
  sample     one whole experience: nodes joined by THEN ("->") and LINK ("=>") edges, with a count
  side       one of the four sides of a node: THEN in, THEN out, LINK in, LINK out
  fragment   a piece of a sample; a sample is cut only at a node, between two of its sides
             (edges that meet a node on the same side stay together; a ring of the sample is not cut)
  counts     c(n) per node, c(f) per fragment, open(n, side) = c(n) - sum of c(f) on that side
  join       fragments glued at nodes;  count = prod c(f) * prod open / prod c(n)^(sides(n) - 1)
"""
import os
import random
import re
import sys
from collections import defaultdict
from fractions import Fraction as Fr

OPEN = "open"


# ----------------------------------------------------------------------------- samples and cutting
class Sample:
    def __init__(self, name, edges, count, nodes=()):
        self.name, self.edges, self.count = name, frozenset(edges), count
        ns = set(nodes)
        for u, v, _ in self.edges:
            ns.update((u, v))
        self.nodes = frozenset(ns)


def S(name, text, count):
    """'a -> b -> c' is a THEN chain, 'x, y => z' are LINK edges, ';' separates clauses."""
    edges, nodes = [], []
    for clause in text.split(";"):
        parts = re.split(r"\s*(->|=>)\s*", clause.strip())
        groups = [[x.strip() for x in g.split(",") if x.strip()] for g in parts[0::2]]
        for i, arrow in enumerate(parts[1::2]):
            edges += [(u, v, "T" if arrow == "->" else "L") for u in groups[i] for v in groups[i + 1]]
        nodes += [x for g in groups for x in g]
    return Sample(name, edges, count, nodes)


class Policy:
    """Where samples may be cut.  cut=None: at every node.  cut=set: only at these nodes."""

    def __init__(self, cut=None):
        self.cut, self.uncut = cut, set()

    def block(self, n, side):
        if n in self.uncut or (self.cut is not None and n not in self.cut):
            return (n, "all")
        return (n, side)


def attachments(g, pol):
    att = set()
    for u, v, k in g:
        att.add(pol.block(u, k + "out"))
        att.add(pol.block(v, k + "in"))
    return att


def fragments_of(sample, pol):
    edges = sorted(sample.edges)
    top = {e: e for e in edges}

    def find(e):
        while top[e] != e:
            e = top[e]
        return e

    by = defaultdict(list)
    for e in edges:
        by[pol.block(e[0], e[2] + "out")].append(e)
        by[pol.block(e[1], e[2] + "in")].append(e)
    for es in by.values():
        for e in es[1:]:
            top[find(e)] = find(es[0])
    groups = defaultdict(set)
    for e in edges:
        groups[find(e)].add(e)
    return sorted((frozenset(g) for g in groups.values()), key=sorted)


def apply_ring_rule(samples, pol):
    """A ring of a sample is not cut: un-cut nodes until the fragments of every sample form a tree."""
    while True:
        fix = None
        for s in samples:
            frs = fragments_of(s, pol)
            for g in frs:                                    # one fragment on two sides of a node
                seen = {}
                for n, b in sorted(attachments(g, pol)):
                    if seen.setdefault(n, b) != b:
                        fix = n
            if fix is None:                                  # two fragments that meet twice
                comp = {n: n for n in s.nodes}

                def find(n):
                    while comp[n] != n:
                        n = comp[n]
                    return n

                for g in frs:
                    ns = sorted({n for n, _ in attachments(g, pol)})
                    roots = set()
                    for n in ns:
                        if find(n) in roots:
                            fix = n
                        roots.add(find(n))
                    if fix is not None:
                        break
                    for n in ns[1:]:
                        comp[find(n)] = find(ns[0])
            if fix is not None:
                break
        if fix is None:
            return
        pol.uncut.add(fix)


class KB:
    def __init__(self, samples, pol=None, ring_rule=True):
        self.samples, self.pol = samples, pol or Policy()
        if ring_rule:
            apply_ring_rule(samples, self.pol)
        self.N = sum(s.count for s in samples)
        self.cn, self.cf = defaultdict(int), defaultdict(int)
        for s in samples:
            for n in s.nodes:
                self.cn[n] += s.count
            for g in fragments_of(s, self.pol):
                self.cf[g] += s.count
        self.att = {g: sorted(attachments(g, self.pol)) for g in self.cf}
        self.fnodes = {g: frozenset(n for n, _ in self.att[g]) for g in self.cf}
        self.at, self.gports, self.ports = defaultdict(list), defaultdict(list), defaultdict(list)
        for g in sorted(self.cf, key=sorted):
            for n, b in self.att[g]:
                self.at[(n, b)].append(g)
                self.gports[(g, n)].append((n, b))
        for nb in sorted(self.at):
            self.ports[nb[0]].append(nb)

    def open(self, port):
        return self.cn[port[0]] - sum(self.cf[g] for g in self.at[port])


# ----------------------------------------------------------------------------- reference computations
def post_true(samples, pos, neg=()):
    """Whole samples: share of the samples that hold the evidence (manuscript, Formulas 16 and 17)."""
    pos, neg = set(pos), set(neg)
    ok = [s for s in samples if pos <= s.nodes and not (neg & s.nodes)]
    Z = sum(s.count for s in ok)
    if Z == 0:
        return None
    nodes = set().union(*[s.nodes for s in samples])
    return {n: Fr(sum(s.count for s in ok if n in s.nodes), Z) for n in nodes}


def tilings(kb, root, rings=False, limit=400000):
    """Every complete join of fragments that contains root.  rings=False: no join that closes a ring."""
    out = []

    def rec(present, assign, pending):
        while pending and pending[0] in assign:
            pending = pending[1:]
        if not pending:
            out.append((present, assign))
            if len(out) > limit:
                raise OverflowError
            return
        port, rest = pending[0], pending[1:]
        if kb.open(port) > 0:
            a2 = dict(assign)
            a2[port] = OPEN
            rec(present, a2, rest)
        for g in kb.at[port]:
            if any(p in assign for p in kb.att[g]):
                continue
            if sum(1 for x in kb.fnodes[g] if x in present) > 1 and not rings:
                continue
            a2 = dict(assign)
            for p in kb.att[g]:
                a2[p] = g
            new = sorted(x for x in kb.fnodes[g] if x not in present)
            rec(present | set(new), a2, rest + tuple(p for x in new for p in kb.ports[x] if p not in a2))

    rec(frozenset([root]), {}, tuple(kb.ports[root]))
    return out


def weight(kb, present, assign, mode="join"):
    w = Fr(1)
    for g in set(v for v in assign.values() if v is not OPEN):
        w *= kb.cf[g]
    if mode == "raw":                                        # product of fragment counts, nothing divided
        return w
    for n in present:
        w *= Fr(kb.cn[n]) ** (1 - len(kb.ports[n]))
    for port, v in assign.items():
        if v is OPEN:
            w *= kb.open(port)
    return w


def post_enum(kb, pos, neg=(), rings=False, mode="join", closed_only=False):
    """The join model computed the long way: build every join, weigh it, add up."""
    pos, neg = set(pos), set(neg)
    num, Z = defaultdict(Fr), Fr(0)
    for present, assign in tilings(kb, sorted(pos)[0], rings):
        if not pos <= present or neg & present:
            continue
        if closed_only and OPEN in assign.values():
            continue
        w = weight(kb, present, assign, mode)
        Z += w
        for n in present:
            num[n] += w
    return None if Z == 0 else {n: num[n] / Z for n in kb.cn}


def rebuilt_count(kb, s, mode="join"):
    """Count that the join rule gives to one whole sample."""
    assign = {}
    for g in fragments_of(s, kb.pol):
        for p in kb.att[g]:
            assign[p] = g
    for n in s.nodes:
        for p in kb.ports[n]:
            assign.setdefault(p, OPEN)
    return weight(kb, s.nodes, assign, mode)


# ----------------------------------------------------------------------------- the proposed algorithm
def post_collect_distribute(kb, pos, neg=()):
    """Two passes of messages; exact when the base graph around the evidence is a tree.
    Returns (posterior of every node, probability weight of the evidence), or None if no join holds it."""
    pos, neg = set(pos), set(neg)
    root = sorted(pos)[0]
    far_m, bey_m, A_m, B_m = {}, {}, {}, {}

    def other_ports(g, x):
        return [p for p in kb.ports[x] if p not in kb.gports[(g, x)]]

    def far(g, n):                                           # nodes behind fragment g, seen from n
        if (g, n) not in far_m:
            res = set()
            for x in kb.fnodes[g] - {n}:
                res.add(x)
                for p in other_ports(g, x):
                    res |= beyond(p)
            far_m[(g, n)] = res
        return far_m[(g, n)]

    def beyond(port):                                        # nodes behind one side of a node
        if port not in bey_m:
            bey_m[port] = set()
            res = set()
            for g in kb.at[port]:
                res |= far(g, port[0])
            bey_m[port] = res
        return bey_m[port]

    def A(g, n):                                             # support of fragment g, seen from n
        if (g, n) not in A_m:
            v = Fr(1)
            for x in kb.fnodes[g] - {n}:
                if x in neg:
                    v = Fr(0)
                    break
                for p in other_ports(g, x):
                    v *= B(p)
            A_m[(g, n)] = v
        return A_m[(g, n)]

    def term(g, port):                                       # ratio of one alternative times its support
        n = port[0]
        if not (pos & beyond(port)) <= far(g, n):
            return Fr(0)
        return Fr(kb.cf[g], kb.cn[n]) * A(g, n)

    def B(port):                                             # support of one side of a node
        if port not in B_m:
            v = sum((term(g, port) for g in kb.at[port]), Fr(0))
            if not pos & beyond(port):
                v += Fr(kb.open(port), kb.cn[port[0]])
            B_m[port] = v
        return B_m[port]

    Z = Fr(1)
    for p in kb.ports[root]:
        Z *= B(p)
    if Z == 0:
        return None
    q = defaultdict(Fr)
    q[root] = Fr(1)
    stack = [(root, [], Fr(1))]
    while stack:                                             # distribute
        x, entry, m = stack.pop()
        for p in kb.ports[x]:
            if p in entry:
                continue
            for g in kb.at[p]:
                t = term(g, p)
                if t:
                    qg = m * t / B(p)
                    for y in kb.fnodes[g] - {x}:
                        q[y] += qg
                        stack.append((y, kb.gports[(g, y)], qg))
    return {n: q.get(n, Fr(0)) for n in kb.cn}, Z * Fr(kb.cn[root], kb.N)


def connecting_joins(kb, pos, neg=(), max_frags=7):
    """The smallest ring-free joins that hold all observed nodes (and no excluded one)."""
    pos, neg = set(pos), set(neg)
    found, seen = {}, set()

    def needed(frs):                                         # no fragment hangs loose without evidence on it
        for g in frs:
            shared = {n for n in kb.fnodes[g] if any(n in kb.fnodes[h] for h in frs if h is not g)}
            if len(shared) <= 1 and not (kb.fnodes[g] - shared) & pos:
                return False
        return True

    def rec(present, frs, used):
        key = frozenset(frs)
        if key in seen:
            return
        seen.add(key)
        if pos <= present:
            if needed(frs):
                found[key] = (present, used)
            return
        if len(frs) >= max_frags:
            return
        for x in sorted(present):
            for p in kb.ports[x]:
                if p in used:
                    continue
                for g in kb.at[p]:
                    if kb.fnodes[g] & neg or len(kb.fnodes[g] & present) > 1 or any(q in used for q in kb.att[g]):
                        continue
                    rec(present | kb.fnodes[g], frs + (g,), used | set(kb.att[g]))

    rec(frozenset([sorted(pos)[0]]), (), frozenset())
    return found


def post_general(kb, pos, neg=(), max_frags=7, depth=12):
    """Any graph: first the joins that connect the observed nodes, then spreading from each of them.
    Every spreading branch carries its trail, so that no branch closes a ring.  Returns (posterior, weight)."""
    pos, neg = set(pos), set(neg)
    tot, Z = defaultdict(Fr), Fr(0)

    def ok(g, x, trail):
        return kb.fnodes[g] & trail <= {x}

    def A(g, x, trail, d):                                   # nothing excluded behind fragment g
        if kb.fnodes[g] & neg:
            return Fr(0)
        v, t2 = Fr(1), trail | kb.fnodes[g]
        for y in kb.fnodes[g] - {x}:
            for p in kb.ports[y]:
                if p not in kb.gports[(g, y)]:
                    v *= B(p, t2, d - 1)
        return v

    def B(port, trail, d):                                   # nothing excluded behind one free side
        if d <= 0 or not neg:
            return Fr(1)
        x = port[0]
        return 1 - sum((Fr(kb.cf[g], kb.cn[x]) * (1 - A(g, x, trail, d)) for g in kb.at[port] if ok(g, x, trail)), Fr(0))

    def spread(x, entry, m, trail, d):
        if d <= 0:
            return
        for p in kb.ports[x]:
            if p in entry:
                continue
            b = B(p, trail, d)
            for g in kb.at[p]:
                if ok(g, x, trail) and b:
                    qg = m * Fr(kb.cf[g], kb.cn[x]) * A(g, x, trail, d) / b
                    if qg:
                        t2 = trail | kb.fnodes[g]
                        for y in kb.fnodes[g] - {x}:
                            tot[y] += qg
                            spread(y, kb.gports[(g, y)], qg, t2, d - 1)

    for frs, (present, used) in connecting_joins(kb, pos, neg, max_frags).items():
        w = Fr(1)
        for g in frs:
            w *= kb.cf[g]
        for n in present:
            w *= Fr(kb.cn[n]) ** (1 - sum(1 for g in frs if n in kb.fnodes[g]))
        free = [(x, p) for x in sorted(present) for p in kb.ports[x] if p not in used]
        for x, p in free:
            w *= B(p, present, depth)
        if not w:
            continue
        Z += w
        for x in present:
            tot[x] += w
        for x in sorted(present):
            spread(x, [p for p in kb.ports[x] if p in used], w, present, depth)
    if Z == 0:
        return None
    return {n: min(Fr(1), tot.get(n, Fr(0)) / Z) for n in kb.cn}, Z / kb.N


def post_spread(kb, root, iters=400, tol=1e-13):
    """One observed node, any graph, numbers only (no trails): cheap, and wrong where routes form rings."""
    src = {(root, ()): 1.0}
    alpha = dict(src)
    for _ in range(iters):
        new = dict(src)
        for (x, entry), m in alpha.items():
            for p in kb.ports[x]:
                if p in entry:
                    continue
                for g in kb.at[p]:
                    if root in kb.fnodes[g] and x != root:   # the observed node is there already
                        continue
                    mg = m * kb.cf[g] / kb.cn[x]
                    for y in kb.fnodes[g] - {x}:
                        key = (y, tuple(kb.gports[(g, y)]))
                        new[key] = new.get(key, 0.0) + mg
        diff = max(abs(new.get(k, 0.0) - alpha.get(k, 0.0)) for k in set(new) | set(alpha))
        alpha = new
        if diff < tol:
            break
    p = defaultdict(float)
    for (x, _), m in alpha.items():
        p[x] += m
    return {n: min(1.0, p.get(n, 0.0)) for n in kb.cn}


# ----------------------------------------------------------------------------- printing
LINES = []


def out(text=""):
    LINES.append(text)
    print(text)


def fm(x):
    if x is None:
        return "-"
    if isinstance(x, Fr):
        return f"{float(x):.4f} ({x})" if x.denominator < 1000 else f"{float(x):.4f}"
    return f"{x:.4f}"


def show_base(kb):
    out("  nodes:     " + ", ".join(f"{n} {kb.cn[n]}" for n in sorted(kb.cn)) + f";  N = {kb.N}")
    for g in sorted(kb.cf, key=sorted):
        out("  fragment:  " + "  ".join(f"{u}{'->' if k == 'T' else '=>'}{v}" for u, v, k in sorted(g))
            + f"   count {kb.cf[g]}")
    opens = [f"{p[0]}.{p[1]} {kb.open(p)}" for n in sorted(kb.ports) for p in kb.ports[n] if kb.open(p)]
    out("  open ends: " + (", ".join(opens) if opens else "none"))


def show_query(samples, kb, pos, neg=(), nodes=None, raw=False):
    t = post_true(samples, pos, neg)
    e = post_enum(kb, pos, neg)
    r = post_collect_distribute(kb, pos, neg)
    m = r[0] if r else None
    head = f"  observed {sorted(pos)}" + (f", excluded {sorted(neg)}" if neg else "")
    if e is None:
        out(head + ":  no join of the stored fragments holds this evidence"
            + (f"   (whole samples: {sum(1 for _ in [t] if t)} match)" if t is None else ""))
        return
    out(head + f"   weight of the evidence {fm(r[1])}" if r else head)
    cols = ["whole samples", "all joins built", "collect/distribute"] + (["product of counts"] if raw else [])
    out("    " + "node".ljust(12) + "".join(c.ljust(24) for c in cols))
    w = post_enum(kb, pos, neg, mode="raw", closed_only=True) if raw else None
    for n in nodes or sorted(kb.cn):
        if n in pos or n in neg:
            continue
        row = [fm(t[n]) if t else "-", fm(e[n]), fm(m[n]) if m else "-"] + ([fm(w[n]) if w else "-"] if raw else [])
        out("    " + n.ljust(12) + "".join(c.ljust(24) for c in row))
    gen = post_general(kb, pos, neg)
    if gen is not None and m is not None:
        diff = [f"{n} {fm(gen[0][n])}" for n in sorted(kb.cn) if gen[0][n] != m[n]]
        out("    connect/spread: " + ("the same values" if not diff else "differs: " + ", ".join(diff)))


def show_rebuilt(samples, kb, extra=()):
    out("    " + "sample".ljust(34) + "stored".ljust(10) + "join rule".ljust(22) + "product of counts, scaled")
    raws = [rebuilt_count(kb, s, "raw") for s in samples]
    scale = Fr(sum(s.count for s in samples), sum(raws))
    for s, rw in zip(list(samples), raws):
        out("    " + s.name.ljust(34) + str(s.count).ljust(10) + fm(rebuilt_count(kb, s)).ljust(22) + fm(rw * scale))
    for s in extra:
        out("    " + s.name.ljust(34) + "0".ljust(10) + fm(rebuilt_count(kb, s)))


# ----------------------------------------------------------------------------- worked examples
def examples():
    out("=" * 100)
    out("EX1  The H graph of RC1 005, counts as written (e3 -> e4 has 100, so ten experiences are not listed)")
    h = lambda a, b, c: S(f"{a} -> e3 -> e4 -> {b}", f"{a} -> e3 -> e4 -> {b}", c)
    four = [h("e1", "e5", 5), h("e1", "e6", 10), h("e2", "e5", 25), h("e2", "e6", 50)]
    ex1 = four + [S("e3 -> e4 (assumed for the ten)", "e3 -> e4", 10)]
    kb = KB(ex1)
    show_base(kb)
    show_rebuilt(ex1, kb, [S("e1 -> e3 -> e4 (ends)", "e1 -> e3 -> e4", 0), S("e2 -> e3 -> e4 (ends)", "e2 -> e3 -> e4", 0),
                           S("(starts) e3 -> e4 -> e5", "e3 -> e4 -> e5", 0), S("(starts) e3 -> e4 -> e6", "e3 -> e4 -> e6", 0)])
    for pos in (["e1"], ["e5"], ["e1", "e5"], ["e4"]):
        show_query(ex1, kb, pos, raw=(pos == ["e1"]))

    out("=" * 100)
    out("EX2  The same with 90 for e3 -> e4 (only the four listed samples)")
    kb = KB(four)
    show_base(kb)
    show_rebuilt(four, kb)
    for pos in (["e1"], ["e5"]):
        show_query(four, kb, pos, raw=True)

    out("=" * 100)
    out("EX3  Same fragment counts as EX2, but the end depends on the start")
    dep = [h("e1", "e5", 14), h("e1", "e6", 1), h("e2", "e5", 16), h("e2", "e6", 59)]
    for label, pol in (("cut at every node", Policy()), ("cut at e3 only", Policy({"e3"})), ("not cut", Policy(set()))):
        kb = KB(dep, pol)
        out(f"  -- {label}: {len(kb.cf)} fragments")
        if label == "cut at every node":
            show_base(kb)
            show_rebuilt(dep, kb)
        show_query(dep, kb, ["e1"], nodes=["e5", "e6"])

    out("=" * 100)
    out("EX4  Two routes: why the count of the shared node is divided out")
    two = [S("e1 -> m1 -> e5", "e1 -> m1 -> e5", 10), S("e1 -> m2 -> e6", "e1 -> m2 -> e6", 10),
           S("e2 -> m2 -> e6", "e2 -> m2 -> e6", 80)]
    kb = KB(two)
    show_base(kb)
    show_rebuilt(two, kb)
    show_query(two, kb, ["e1"], raw=True)
    show_query(two, kb, ["e1"], ["e6"])

    out("=" * 100)
    out("EX5 One collider that is AND and OR (RC1 004): S_1 e1 => e3 (4), S_2 e2 => e3 (3), S_3 e1, e2 => e3 (2)")
    col = [S("S_1", "e1 => e3", 4), S("S_2", "e2 => e3", 3), S("S_3", "e1, e2 => e3", 2)]
    kb = KB(col)
    show_base(kb)
    show_query(col, kb, ["e1"])
    show_query(col, kb, ["e1", "e2"])
    show_query(col, kb, ["e1"], ["e2"])
    show_query(col, kb, ["e3"])

    out("=" * 100)
    out("EX6  The tree of RC1 004 with a level added above it; cut at every node the ring rule allows")
    tree = [S("drawn, in a book", "paper, root, branches, leaves => drawn_tree => tree => book", 2),
            S("living, in a forest", "leaves -> branches -> root -> soil; leaves, branches, root, soil => living_tree"
              " => tree => forest", 3),
            S("living, in a garden", "leaves -> branches -> root -> soil; leaves, branches, root, soil => living_tree"
              " => tree => garden", 1),
            S("drawn, in a garden plan", "paper, root, branches, leaves => drawn_tree => tree => garden", 2)]
    kb = KB(tree)
    out(f"  not cut because of rings: {sorted(kb.pol.uncut)}")
    show_base(kb)
    show_rebuilt(tree, kb, [S("living, in a book", "leaves -> branches -> root -> soil; leaves, branches, root, soil"
                              " => living_tree => tree => book", 0)])
    show_query(tree, kb, ["leaves"], nodes=["paper", "soil", "drawn_tree", "living_tree", "tree", "book", "forest", "garden"])
    show_query(tree, kb, ["leaves", "garden"], nodes=["paper", "soil", "drawn_tree", "living_tree"])
    show_query(tree, kb, ["leaves"], ["paper"], nodes=["soil", "drawn_tree", "living_tree", "book", "forest", "garden"])
    show_query(tree, kb, ["soil", "book"])

    out("=" * 100)
    out("EX7  Shared feature (RC1 006): S_1 o1c, o2c => o1 (3), S_3 o2c, o3c => o2 (5), and S_2 with both (1)")
    s1, s3 = S("S_1", "o1c, o2c => o1", 3), S("S_3", "o2c, o3c => o2", 5)
    s2 = S("S_2", "o1c, o2c => o1; o2c, o3c => o2", 1)
    for label, base in (("without S_2", [s1, s3]), ("with S_2", [s1, s3, s2])):
        kb = KB(base)
        out(f"  -- {label}")
        show_base(kb)
        show_query(base, kb, ["o1c"])
        show_query(base, kb, ["o1c", "o2c", "o3c"])

    out("=" * 100)
    out("EX8  A sample with a ring: a => b, a => c, b => d, c => d (6); and a => b => d2 (4)")
    ring = [S("ring", "a => b, c; b, c => d", 6), S("a => b => d2", "a => b => d2", 4)]
    for label, rule in (("ring rule on", True), ("ring rule off: the ring is cut", False)):
        kb = KB(ring, Policy(), rule)
        out(f"  -- {label}; not cut: {sorted(kb.pol.uncut)}")
        show_base(kb)
        t, e = post_true(ring, ["a"]), post_enum(kb, ["a"], rings=True)
        sp, gen = post_spread(kb, "a"), post_general(kb, ["a"])[0]
        out("    " + "node".ljust(8) + "whole samples".ljust(22) + "all joins built".ljust(22)
            + "connect/spread".ljust(22) + "numbers-only spread")
        for n in ("b", "c", "d", "d2"):
            out("    " + n.ljust(8) + fm(t[n]).ljust(22) + fm(e[n]).ljust(22) + fm(gen[n]).ljust(22) + fm(sp[n]))


# ----------------------------------------------------------------------------- random tests
def random_base(rng, nv, extra):
    names = [f"n{i}" for i in range(nv)]
    edges, have = [], set()
    for i in range(1, nv):
        j = rng.randrange(i)
        u, v = (names[i], names[j]) if rng.random() < 0.5 else (names[j], names[i])
        edges.append((u, v, rng.choice("TL")))
        have.add(frozenset((u, v)))
    for _ in range(200):
        if extra <= 0:
            break
        a, b = rng.sample(names, 2)
        if frozenset((a, b)) not in have:
            have.add(frozenset((a, b)))
            edges.append((a, b, rng.choice("TL")))
            extra -= 1
    return names, edges


def random_samples(rng, names, edges, ns, max_edges):
    res = []
    for i in range(ns):
        nodes, es = {rng.choice(names)}, set()
        for _ in range(rng.randint(1, max_edges)):
            cand = sorted(e for e in edges if (e[0] in nodes) != (e[1] in nodes))
            if not cand:
                break
            e = rng.choice(cand)
            es.add(e)
            nodes.update(e[:2])
        res.append(Sample(f"S{i}", es, rng.randint(1, 9), nodes))
    return res


def stats(diffs):
    d = sorted(diffs)
    return (f"mean {sum(d) / len(d):.4f}, median {d[len(d) // 2]:.4f}, 90th percentile {d[int(0.9 * len(d))]:.4f}, "
            f"largest {d[-1]:.4f}, within 0.01: {100 * sum(1 for x in d if x <= 0.01) / len(d):.1f}%")


def random_tests():
    rng = random.Random(20261229)
    out("=" * 100)
    out("T1  Tree-shaped bases, cut at every node: collect/distribute against all joins built (exact fractions)")
    n_q = n_neg = n_multi = 0
    err = {"cut at every node": [], "cut at half of the nodes": [], "not cut": []}
    for _ in range(600):
        names, edges = random_base(rng, rng.randint(5, 8), 0)
        samples = random_samples(rng, names, edges, rng.randint(4, 7), 4)
        s = rng.choice(samples)
        pos = rng.sample(sorted(s.nodes), min(len(s.nodes), rng.randint(1, 3)))
        rest = sorted(set(names) - s.nodes)
        neg = rng.sample(rest, min(len(rest), rng.randint(0, 2)))
        truth = post_true(samples, pos, neg)
        half = set(rng.sample(names, len(names) // 2))
        for label, pol in (("cut at every node", Policy()), ("cut at half of the nodes", Policy(half)), ("not cut", Policy(set()))):
            kb = KB(samples, pol)
            e = post_enum(kb, pos, neg)
            m = post_collect_distribute(kb, pos, neg)
            assert e is not None and m is not None
            assert all(e[n] == m[0][n] for n in kb.cn), "collect/distribute differs from the joins built"
            gen = post_general(kb, pos, neg)
            assert gen is not None and all(gen[0][n] == m[0][n] for n in kb.cn) and gen[1] == m[1], "connect/spread differs"
            if label == "not cut":
                assert all(e[n] == truth[n] for n in kb.cn), "uncut base differs from the whole samples"
            err[label] += [abs(float(e[n] - truth[n])) for n in kb.cn if n not in pos and n not in neg]
        n_q += 1
        n_neg += bool(neg)
        n_multi += len(pos) > 1
    out(f"  {n_q} bases, one query each ({n_multi} with several observed nodes, {n_neg} with excluded nodes), three ways of cutting")
    out("  collect/distribute equal to the joins built, as exact fractions: in all of them")
    out("  connect/spread (the version for any graph) equal to collect/distribute: in all of them")
    out("  T4  distance of the join model from the whole samples, per unobserved node:")
    for label in err:
        out(f"    {label.ljust(26)} {stats(err[label])}")

    out("=" * 100)
    out("T2  Bases whose graph has rings (2 or 3 extra edges; every sample is still a tree), cut at every node")
    d = {"connect/spread with trails": [], "all ring-free joins built": [], "numbers-only spread": [],
         "connect/spread with trails, same queries": []}
    skipped = n_q = n_one = n_rings = n_multi = n_neg = 0
    for _ in range(600):
        names, edges = random_base(rng, rng.randint(5, 8), rng.randint(2, 3))
        samples = random_samples(rng, names, edges, rng.randint(4, 7), 4)
        kb = KB(samples)
        s = rng.choice(samples)
        pos = rng.sample(sorted(s.nodes), min(len(s.nodes), rng.randint(1, 3)))
        rest = sorted(set(names) - s.nodes)
        neg = rng.sample(rest, min(len(rest), rng.randint(0, 2)))
        try:
            e = post_enum(kb, pos, neg)
            e_r = post_enum(kb, pos, neg, rings=True)
        except OverflowError:
            skipped += 1
            continue
        gen, truth = post_general(kb, pos, neg), post_true(samples, pos, neg)
        assert e is not None and gen is not None
        free = [n for n in kb.cn if n not in pos and n not in neg]
        n_q += 1
        n_multi += len(pos) > 1
        n_neg += bool(neg)
        n_rings += any(e[n] != e_r[n] for n in kb.cn)
        d["connect/spread with trails"] += [abs(float(gen[0][n] - truth[n])) for n in free]
        d["all ring-free joins built"] += [abs(float(e[n] - truth[n])) for n in free]
        if len(pos) == 1 and not neg:
            sp = post_spread(kb, pos[0])
            n_one += 1
            d["numbers-only spread"] += [abs(sp[n] - float(truth[n])) for n in free]
            d["connect/spread with trails, same queries"] += [abs(float(gen[0][n] - truth[n])) for n in free]
    out(f"  {n_q} bases, one query each ({n_multi} with several observed nodes, {n_neg} with excluded nodes, {skipped} skipped);")
    out(f"  in {n_rings} of them some join closes a ring.  Distance from the whole samples, per unobserved node:")
    for label in ("connect/spread with trails", "all ring-free joins built"):
        out(f"    {label.ljust(42)} {stats(d[label])}")
    out(f"  the {n_one} queries with one observed node and nothing excluded:")
    for label in ("numbers-only spread", "connect/spread with trails, same queries"):
        out(f"    {label.ljust(42)} {stats(d[label])}")


def statistics_experiment():
    rng = random.Random(7)
    out("=" * 100)
    out("T3  Whole samples or split samples, when the base is learned from N random experiences")
    out("    world: start a1/a2/a3 (0.6, 0.3, 0.1) -> m -> end b1/b2/b3; error = mean |estimate - true P(end | start)|")
    starts, ends, ps = ["a1", "a2", "a3"], ["b1", "b2", "b3"], [0.6, 0.3, 0.1]
    worlds = (("the end does not depend on the start", {a: [0.5, 0.3, 0.2] for a in starts}),
              ("the end depends on the start", {"a1": [0.8, 0.1, 0.1], "a2": [0.1, 0.8, 0.1], "a3": [0.1, 0.1, 0.8]}))
    for label, table in worlds:
        out(f"  -- {label}")
        out("    " + "N".ljust(8) + "whole samples".ljust(18) + "split at m".ljust(18) + "start never seen (whole samples have no answer)")
        for N in (30, 100, 300, 1000, 3000):
            ew = es = k = miss = 0
            for _ in range(400):
                cnt = defaultdict(int)
                for _ in range(N):
                    a = rng.choices(starts, ps)[0]
                    cnt[(a, rng.choices(ends, table[a])[0])] += 1
                for a in starts:
                    ca = sum(cnt[(a, b)] for b in ends)
                    if ca == 0:
                        miss += 1
                        continue
                    for j, b in enumerate(ends):
                        ew += abs(cnt[(a, b)] / ca - table[a][j])
                        es += abs(sum(cnt[(x, b)] for x in starts) / N - table[a][j])
                        k += 1
            out("    " + str(N).ljust(8) + f"{ew / k:.4f}".ljust(18) + f"{es / k:.4f}".ljust(18) + f"{miss} of {400 * 3}")


if __name__ == "__main__":
    examples()
    random_tests()
    statistics_experiment()
    here = os.path.dirname(os.path.abspath(sys.argv[0] if "__file__" not in globals() else __file__))
    path = os.path.join(here, "split_samples_inference_output.txt")
    try:
        with open(path, "w", encoding="utf-8") as fh:
            fh.write("\n".join(LINES) + "\n")
        print("output written to", path)
    except OSError as exc:
        print("output file not written:", exc)
