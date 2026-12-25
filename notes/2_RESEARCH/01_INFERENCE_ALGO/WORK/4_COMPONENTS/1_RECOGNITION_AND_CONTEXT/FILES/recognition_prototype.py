"""Recognition on the actor model: a small prototype of the protocol described in
"02 RC1 - Recognition algorithm on actors.md".

It is not the Scala code. It models node actors and the planner as objects that only exchange messages,
delivers the messages in random order, and compares the result with a direct computation on the samples.
Standard library only.  Run:  python recognition_prototype.py
"""
from fractions import Fraction as F
from dataclasses import dataclass
from collections import defaultdict
import random

# ============================================================ knowledge base
@dataclass
class NodeDef:
    name: str
    kind: str            # 'con' (bound to one value of an IO variable) | 'abs'
    var: str = None
    val: str = None

class Sample:
    """LINK edges (kid, parent), THEN edges (a, b) and a count. Every node occurs at most once.
    A bottom is a node without kids inside the sample. Each bottom has a step (an order index inside
    the sample, not a time); an abstract node spans the steps of the bottoms below it."""
    def __init__(self, sid, count, links=(), thens=(), steps=None, extra=()):
        self.sid, self.count = sid, count
        self.links, self.thens = set(links), set(thens)
        self.nodes = set(extra)
        for a, b in self.links | self.thens: self.nodes |= {a, b}
        self.kids, self.parents = defaultdict(set), defaultdict(set)
        for k, p in self.links:
            self.kids[p].add(k); self.parents[k].add(p)
        self.bottom_nodes = {n for n in self.nodes if not self.kids[n]}
        self.steps = dict(steps) if steps else self._derive_steps()
        self.span = {}
        for n in self.nodes: self._span(n)
        self.bottoms = defaultdict(set)
        for b in self.bottom_nodes: self.bottoms[self.steps[b]].add(b)
    def _up(self, n):
        out, todo = {n}, [n]
        while todo:
            for p in self.parents[todo.pop()]:
                if p not in out: out.add(p); todo.append(p)
        return out
    def _derive_steps(self):
        # a comes before b if a THEN edge runs from a (or an ancestor of a) to b (or an ancestor of b);
        # the step of a bottom is the length of the longest such chain that ends in it
        up = {b: self._up(b) for b in self.bottom_nodes}
        prec = {b: {a for a in self.bottom_nodes if a != b and any(u in up[a] and v in up[b] for u, v in self.thens)}
                for b in self.bottom_nodes}
        steps = {}
        def depth(b, stack=()):
            assert b not in stack, f"THEN order of sample {self.sid} has a cycle"
            if b not in steps:
                steps[b] = 1 + max((depth(a, stack + (b,)) for a in prec[b]), default=-1)
            return steps[b]
        for b in self.bottom_nodes: depth(b)
        return steps
    def _span(self, n):
        if n not in self.span:
            if n in self.bottom_nodes: self.span[n] = (self.steps[n], self.steps[n])
            else:
                sp = [self._span(k) for k in self.kids[n]]
                self.span[n] = (min(f for f, _ in sp), max(l for _, l in sp))
        return self.span[n]

class KB:
    def __init__(self, nodes, samples):
        self.nodes = {n.name: n for n in nodes}
        self.samples = {s.sid: s for s in samples}
        for s in samples:
            for n in s.nodes:
                assert n in self.nodes, (s.sid, n)
                if self.nodes[n].kind == 'con': assert n in s.bottom_nodes, (s.sid, n)
            for i, B in s.bottoms.items():
                vs = [self.nodes[b].var for b in B if self.nodes[b].kind == 'con']
                assert len(vs) == len(set(vs)), f"sample {s.sid}, step {i}: two values of one variable"
    def seen(self, obs):
        return frozenset(n.name for n in self.nodes.values() if n.kind == 'con' and obs.get(n.var) == n.val)

def up_closure(s, start):
    out, todo = set(start), list(start)
    while todo:
        for p in s.parents[todo.pop()]:
            if p not in out: out.add(p); todo.append(p)
    return out

# ============================================================ the planner's arithmetic (a pure function)
def normalise(table, prev=None, rho=F(0)):
    """table: place -> dict(count, cov, size, ...). cov is the set of observed IO variables the place explains.
    Returns the weights of the non-dominated places, the evidence groups, and the dominated places."""
    places = sorted(table)
    dominated = {x for x in places if any(table[x]['cov'] < table[y]['cov'] for y in places)}
    nd = [x for x in places if x not in dominated]
    parent = {}
    def find(a):
        parent.setdefault(a, a)
        while parent[a] != a:
            parent[a] = parent[parent[a]]; a = parent[a]
        return a
    for x in nd:
        cov = sorted(table[x]['cov'])
        for c in cov: find(c)
        for c in cov[1:]: parent[find(c)] = find(cov[0])
    groups = defaultdict(list)
    for x in nd: groups[find(min(table[x]['cov']))].append(x)
    out, ginfo = {}, {}
    for gi, xs in enumerate(sorted(groups.values(), key=min)):
        items = frozenset().union(*[table[x]['cov'] for x in xs])
        C = sum(table[x]['count'] for x in xs)
        v = {x: (prev or {}).get((x[0], x[1] - 1), F(0)) for x in xs}   # weight of the previous place of the same sample
        V = sum(v.values())
        for x in xs:
            c = F(table[x]['count'], C)
            out[x] = dict(w=((1 - rho) * v[x] / V + rho * c) if V > 0 else c, group=gi, cont=v[x] > 0)
        ginfo[gi] = dict(items=items, exact=all(table[x]['cov'] == items for x in xs), n=C, places=xs)
    return out, ginfo, dominated

def prob(entries, imp=False):
    """entries: (weight, group, tier, status) of the places a node holds."""
    by, j = defaultdict(F), F(0)
    for w, g, t, st in entries:
        if st == 'anc' or (st == 'imp' and not imp): continue
        if t == 1: by[g] += w
        else: j += w
    return max(max(by.values(), default=F(0)), min(F(1), j))

# ============================================================ reference: direct computation on the samples
def ref_alive(kb, obs):
    seen, vars_ = kb.seen(obs), set(obs)
    table = {}
    for s in kb.samples.values():
        for i, B in s.bottoms.items():
            if any(kb.nodes[b].kind == 'abs' for b in B): continue                      # anchored step: tier 2
            if any(kb.nodes[b].var in vars_ and b not in seen for b in B): continue     # holds an excluded value
            leaves = frozenset(b for b in B if b in seen)
            if leaves:
                table[(s.sid, i)] = dict(count=s.count, cov=frozenset(kb.nodes[b].var for b in leaves), size=len(B), leaves=leaves)
    return table

def reference(kb, events, rho=F(0), tier2=True, expect=True):
    prev, out = {}, []
    n_ground = {n: sum(s.count for s in kb.samples.values() if n in s.nodes and s.kids[n]) for n in kb.nodes}
    for obs in events:
        seen, vars_ = kb.seen(obs), set(obs)
        table = ref_alive(kb, obs)
        nd, ginfo, dom = normalise(table, prev, rho)
        live = {x: d for x, d in nd.items() if d['w'] > 0}
        state = defaultdict(dict)
        for x, d in live.items():
            for n in up_closure(kb.samples[x[0]], table[x]['leaves']): state[n][x] = (d['w'], d['group'], 1, 'ev')
        joined = {}
        changed = tier2
        while changed:
            changed = False
            Pm = {n: prob(pl.values()) for n, pl in state.items()}
            for s in kb.samples.values():
                for i, B in s.bottoms.items():
                    absb = [b for b in B if kb.nodes[b].kind == 'abs']
                    if not absb: continue
                    if any(kb.nodes[b].kind == 'con' and kb.nodes[b].var in vars_ and b not in seen for b in B): continue
                    if any(Pm.get(b, F(0)) == 0 for b in absb): continue
                    w = min(Pm[b] * min(F(1), F(s.count, n_ground[b])) for b in absb)
                    x = (s.sid, i)
                    if w > joined.get(x, F(0)):
                        joined[x] = w; changed = True
                        for n in up_closure(s, set(absb) | {b for b in B if b in seen}):
                            state[n][x] = (w, 'J', 2, 'anc' if n in absb else 'ev')
        if expect:
            for x in list(live) + list(joined):
                s = kb.samples[x[0]]
                val = (live[x]['w'], live[x]['group'], 1) if x in live else (joined[x], 'J', 2)
                for n in up_closure(s, s.bottoms[x[1]]):
                    if x not in state[n]: state[n][x] = (*val, 'imp')
        out.append(dict(state={n: dict(p) for n, p in state.items() if p}, table=table, nd=nd, ginfo=ginfo, dom=dom, joined=joined))
        prev = {x: d['w'] for x, d in live.items()}
    return out

# ============================================================ actors
class Runtime:
    """Delivers queued messages in RANDOM order (stricter than Pekko, which keeps the order per sender-receiver pair)."""
    def __init__(self, seed=0):
        self.rng, self.q, self.sent, self.actors = random.Random(seed), [], defaultdict(int), {}
    def send(self, dst, msg):
        self.q.append((dst, msg)); self.sent[msg[0]] += 1
    def run(self):
        while self.q:
            dst, msg = self.q.pop(self.rng.randrange(len(self.q)))
            self.actors[dst].receive(self, msg)

RANK = {'imp': 0, 'anc': 1, 'ev': 2}

class Node:
    """A node actor. It sees its own samples, its LINK edges per sample and, where it is a bottom,
    the other bottoms of its step (the step signature). Nothing global."""
    def __init__(self, kb, name):
        d = kb.nodes[name]; self.name, self.kind, self.var = name, d.kind, d.var
        self.samples, self.out_link, self.sig, self.n_ground = {}, {}, {}, 0
        for s in kb.samples.values():
            if name not in s.nodes: continue
            bottom = name in s.bottom_nodes
            self.samples[s.sid] = dict(count=s.count, span=s.span[name], bottom=bottom)
            self.out_link[s.sid] = set(s.parents[name])
            if bottom:
                self.sig[s.sid] = tuple(sorted((b, kb.nodes[b].kind, kb.nodes[b].var)
                                               for b in s.bottoms[s.steps[name]] if b != name))
            else: self.n_ground += s.count
        self.tick, self.places = None, {}       # places: place -> [weight, group, tier, status, kids that delivered it]
    def R(self, tick):
        if tick != self.tick: self.tick, self.places = tick, {}
        return self.places
    def P(self, imp=False):
        return prob([v[:4] for v in self.places.values()], imp)
    def receive(self, rt, msg):
        if self.tick is not None and msg[1] < self.tick: return      # a message of an abandoned event
        getattr(self, 'on_' + msg[0])(rt, *msg[1:])

    def on_Match(self, rt, tick, seen, vars_):                       # phase 1, at a seen leaf
        self.R(tick); out = []
        for sid, info in self.samples.items():
            sig = self.sig[sid]
            if any(k == 'abs' for _, k, _ in sig): continue                      # anchored step, left to tier 2
            if any(v in vars_ and n not in seen for n, k, v in sig): continue    # the step holds an excluded value
            cov = frozenset([self.var] + [v for n, _, v in sig if n in seen])
            out.append(((sid, info['span'][0]), info['count'], cov, len(sig) + 1))
        rt.send('planner', ('Matched', tick, self.name, out))

    def absorb(self, rt, tick, src, places, hw, st_new, msgtype):
        R = self.R(tick); p0 = self.P(); was_active = any(v[3] != 'imp' for v in R.values())
        fwd, tops = {}, []
        for pl, (w, g, t) in places.items():
            cur = R.get(pl)
            if cur is None:
                cur = R[pl] = [w, g, t, st_new, set()]; changed = True
            else:
                changed = False
                if w > cur[0]: cur[0] = w; changed = True
                if RANK[st_new] > RANK[cur[3]]: cur[3] = st_new; changed = True
            if src is not None: cur[4].add(src)
            if changed: fwd[pl] = (cur[0], g, t)
        out = defaultdict(dict)
        for pl, v in fwd.items():                                    # only what is new here travels on
            ps = self.out_link[pl[0]]
            if ps:
                for q in ps: out[q][pl] = v
            else: tops.append(pl)
        share = hw / (len(out) + 1)                                  # weight throwing: one share per message, one back
        for q, pls in out.items(): rt.send(q, (msgtype, tick, self.name, pls, share))
        now_active = any(v[3] != 'imp' for v in R.values())
        rt.send('planner', ('Raised', tick, self.name, share, now_active and not was_active, self.P() != p0, tops))

    def on_Raise(self, rt, tick, places, hw, st):                    # from the planner: a seen leaf ('ev') or an anchor ('anc')
        self.absorb(rt, tick, None, places, hw, st, 'Evidence')
    def on_Evidence(self, rt, tick, src, places, hw):
        self.absorb(rt, tick, src, places, hw, 'ev', 'Evidence')
    def on_Implied(self, rt, tick, src, places, hw):
        self.absorb(rt, tick, src, places, hw, 'imp', 'Implied')

    def on_Expect(self, rt, tick, seen, hw):                         # a bottom informs the unobserved bottoms of its step
        R = self.R(tick); out = defaultdict(dict)
        for pl, (w, g, t, st, kids) in R.items():
            if st == 'imp' or not self.samples[pl[0]]['bottom']: continue
            for n, k, v in self.sig[pl[0]]:
                if k == 'con' and n not in seen: out[n][pl] = (w, g, t)
        share = hw / (len(out) + 1)
        for n, pls in out.items(): rt.send(n, ('Implied', tick, None, pls, share))
        rt.send('planner', ('Raised', tick, self.name, share, False, False, []))

    def on_Anchors(self, rt, tick):                                  # tier 2: the samples in which this node is a bottom
        self.R(tick)
        items = [((sid, info['span'][0]), info['count'], self.sig[sid]) for sid, info in self.samples.items() if info['bottom']]
        rt.send('planner', ('Anchored', tick, self.name, self.P(), self.n_ground, items))

class Planner:
    def __init__(self, kb, rho=F(0), tier2=True, expect=True):
        self.kb, self.rho, self.tier2, self.expect = kb, rho, tier2, expect
        self.tick, self.prev = 0, {}
    def start(self, rt, obs):
        self.tick += 1; self.phase = 'match'; self.done = False
        self.seen, self.vars = self.kb.seen(obs), frozenset(obs)
        self.reports, self.pending = {}, set(self.seen)
        self.active, self.tops, self.dirty = set(), defaultdict(set), set()
        self.table, self.nd, self.ginfo, self.dom = {}, {}, {}, set()
        self.joined, self.Pmap, self.nground, self.anch, self.join_targets = {}, {}, {}, {}, set()
        self.h_out = self.h_in = F(0)
        for c in self.seen: rt.send(c, ('Match', self.tick, self.seen, self.vars))
        if not self.pending: self._after_match(rt)
    def receive(self, rt, msg):
        if msg[1] != self.tick: return
        getattr(self, 'on_' + msg[0])(rt, *msg[2:])
    def on_Matched(self, rt, leaf, places):
        self.reports[leaf] = places; self.pending.discard(leaf)
        if not self.pending: self._after_match(rt)
    def _after_match(self, rt):
        for leaf, places in self.reports.items():
            for pl, count, cov, size in places:
                d = self.table.setdefault(pl, dict(count=count, cov=cov, size=size, leaves=frozenset()))
                assert d['cov'] == cov and d['count'] == count and d['size'] == size     # all leaves of a place agree
                d['leaves'] |= {leaf}
        self.nd, self.ginfo, self.dom = normalise(self.table, self.prev, self.rho)
        self.phase = 'raise'; self.h_out = self.h_in = F(0)
        for leaf in self.seen:
            kept = {pl: (d['w'], d['group'], 1) for pl, d in self.nd.items() if d['w'] > 0 and leaf in self.table[pl]['leaves']}
            if kept:
                rt.send(leaf, ('Raise', self.tick, kept, F(1), 'ev')); self.h_out += 1
        if self.h_out == 0: self._phase_done(rt)
    def on_Raised(self, rt, node, hw, activated, changed, tops):
        self.h_in += hw
        if activated: self.active.add(node)
        if changed and self.kb.nodes[node].kind == 'abs': self.dirty.add(node)
        for pl in tops: self.tops[pl].add(node)
        if self.h_in == self.h_out: self._phase_done(rt)
    def _phase_done(self, rt):
        if self.phase in ('raise', 'join'):
            if self.tier2 and self.dirty:
                self.phase = 'anchors'; self.pending = set(self.dirty); self.dirty = set()
                for n in self.pending: rt.send(n, ('Anchors', self.tick))
                return
            if self.expect: return self._start_expect(rt)
        self._finish()
    def on_Anchored(self, rt, node, P, nground, items):
        self.Pmap[node], self.nground[node], self.anch[node] = P, nground, items
        self.pending.discard(node)
        if not self.pending: self._join(rt)
    def _join(self, rt):
        cand = {}
        for node, items in self.anch.items():
            for pl, count, sig in items:
                cand[pl] = (count, {node: ('abs', None)} | {n: (k, v) for n, k, v in sig})
        to_raise = {}
        for pl, (count, bottoms) in cand.items():
            absb = [b for b, (k, v) in bottoms.items() if k == 'abs']
            if any(self.Pmap.get(b, F(0)) == 0 for b in absb): continue                  # every abstract bottom must be active
            if any(k == 'con' and v in self.vars and b not in self.seen for b, (k, v) in bottoms.items()): continue
            w = min(self.Pmap[b] * min(F(1), F(count, self.nground[b])) for b in absb)
            if w > self.joined.get(pl, F(0)):
                self.joined[pl] = w
                to_raise[pl] = absb + [b for b, (k, v) in bottoms.items() if k == 'con' and b in self.seen]
        self.phase = 'join'; self.h_out = self.h_in = F(0)
        for pl, targets in to_raise.items():
            for b in targets:
                st = 'anc' if self.kb.nodes[b].kind == 'abs' else 'ev'
                rt.send(b, ('Raise', self.tick, {pl: (self.joined[pl], 'J', 2)}, F(1), st)); self.h_out += 1
                self.join_targets.add(b)
        if self.h_out == 0: self._phase_done(rt)
    def _start_expect(self, rt):
        self.phase = 'expect'; self.h_out = self.h_in = F(0)
        holders = {leaf for pl, d in self.nd.items() if d['w'] > 0 for leaf in self.table[pl]['leaves']} | self.join_targets
        for b in holders:
            rt.send(b, ('Expect', self.tick, self.seen, F(1))); self.h_out += 1
        if self.h_out == 0: self._finish()
    def _finish(self):
        self.done = True; self.phase = 'done'
        self.prev = {pl: d['w'] for pl, d in self.nd.items() if d['w'] > 0}

def simulate(kb, events, seed=0, rho=F(0), tier2=True, expect=True):
    rt = Runtime(seed)
    for n in kb.nodes: rt.actors[n] = Node(kb, n)
    pl = Planner(kb, rho, tier2, expect); rt.actors['planner'] = pl
    results = []
    for obs in events:
        before = dict(rt.sent)
        pl.start(rt, obs); rt.run()
        assert pl.done and pl.h_in == pl.h_out, "a phase did not complete"
        acts = {n: a for n, a in rt.actors.items() if n != 'planner' and a.tick == pl.tick and a.places}
        results.append(dict(
            state={n: {p: tuple(v[:4]) for p, v in a.places.items()} for n, a in acts.items()},
            kids={n: {p: set(v[4]) for p, v in a.places.items()} for n, a in acts.items()},
            P={n: a.P() for n, a in acts.items()}, Pexp={n: a.P(imp=True) for n, a in acts.items()},
            table=dict(pl.table), nd=dict(pl.nd), ginfo=dict(pl.ginfo), dom=set(pl.dom), joined=dict(pl.joined),
            tops={k: set(v) for k, v in pl.tops.items()}, active=set(pl.active),
            msgs={k: rt.sent[k] - before.get(k, 0) for k in rt.sent if rt.sent[k] - before.get(k, 0)}))
    return results

def check(kb, events, seeds=(0, 1, 2), **kw):
    """The actor run, under several delivery orders, must equal the direct computation."""
    ref = reference(kb, events, **kw)
    runs = [simulate(kb, events, seed=s, **kw) for s in seeds]
    for sim in runs:
        for r, q in zip(ref, sim):
            assert r['table'] == q['table'], "alive places differ"
            assert r['nd'] == q['nd'] and r['dom'] == q['dom'], "weights differ"
            assert r['joined'] == q['joined'], "joined places differ"
            assert r['state'] == q['state'], "node states differ"
    return runs[0]

def trace(kb, obs, seed=0, **kw):
    """Print the messages of one event in the order in which they were delivered."""
    class LogRuntime(Runtime):
        def run(self):
            self.log = []
            while self.q:
                dst, msg = self.q.pop(self.rng.randrange(len(self.q)))
                self.log.append((dst, msg)); self.actors[dst].receive(self, msg)
    rt = LogRuntime(seed)
    for n in kb.nodes: rt.actors[n] = Node(kb, n)
    pl = Planner(kb, **kw); rt.actors['planner'] = pl
    pl.start(rt, obs); rt.run()
    pn = lambda p: f"{p[0]}@{p[1]}"
    for k, (dst, m) in enumerate(rt.log, 1):
        t = m[0]
        if t == 'Match':      s = f"planner -> {dst}: Match(seen = {sorted(m[2])}, observed variables = {sorted(m[3])})"
        elif t == 'Matched':  s = f"{m[2]} -> planner: Matched(" + "; ".join(f"{pn(p)} count {c}, explains {sorted(cov)}, step size {sz}" for p, c, cov, sz in m[3]) + ")"
        elif t == 'Raise':    s = f"planner -> {dst}: Raise(" + ", ".join(f"{pn(p)} w = {w}" for p, (w, g, tr) in m[2].items()) + f"; weight {m[3]})"
        elif t in ('Evidence', 'Implied'): s = f"{m[2]} -> {dst}: {t}(" + ", ".join(pn(p) for p in m[3]) + f"; weight {m[4]})"
        elif t == 'Raised':   s = f"{m[2]} -> planner: Raised(weight {m[3]}, first activation {m[4]}, top of {[pn(p) for p in m[6]]})"
        else:                 s = f"planner -> {dst}: {t}"
        print(f"    {k:2d}. {s}")
    print(f"    {sum(rt.sent.values())} messages: " + ", ".join(f"{k} {v}" for k, v in sorted(rt.sent.items()))
          + f"; the completion weights returned in full: {pl.h_in == pl.h_out}")

# ============================================================ examples
def fr(x): return f"{x} ({float(x):.3f})" if x.denominator != 1 else f"{x}"
def con(*names): return [NodeDef(n, 'con', n, 'yes') for n in names]      # one variable per feature
def ab(*names):  return [NodeDef(n, 'abs') for n in names]
def pname(p): return f"{p[0]}@{p[1]}"
def show(res, nodes, label):
    print(f"  {label}")
    print("    alive places :", ", ".join(f"{pname(p)} (count {d['count']}, explains {len(d['cov'])} of {len(set().union(*[g['items'] for g in res['ginfo'].values()]))} observed, {len(d['leaves'])}/{d['size']} of its step)" for p, d in sorted(res['table'].items())) or "-")
    print("    dominated    :", ", ".join(sorted(pname(p) for p in res['dom'])) or "-")
    print("    weights      :", ", ".join(f"{pname(p)} {fr(d['w'])}" for p, d in sorted(res['nd'].items())) or "-",
          "| group exact:", [g['exact'] for g in res['ginfo'].values()])
    if res['joined']: print("    joined       :", ", ".join(f"{pname(p)} {fr(w)}" for p, w in sorted(res['joined'].items())))
    for n in nodes:
        if n in res['P']:
            st = "+".join(sorted({v[3] for v in res['state'][n].values()}))
            print(f"    {n:12s} P = {fr(res['P'][n]):14s} expected = {fr(res['Pexp'][n]):14s} [{st}]")
        else: print(f"    {n:12s} not in the recognition DAG")
    print("    messages     :", ", ".join(f"{k} {v}" for k, v in sorted(res['msgs'].items())), f"(total {sum(res['msgs'].values())})")

def examples():
    print("STEPS derived from THEN and LINK edges")
    tests = {
     "RC1 004 S_2 living tree": (Sample("x", 1, links={(f, "living_tree") for f in ["leaves","branches","root","soil"]} | {("living_tree","tree")},
                                  thens={("leaves","branches"),("branches","root"),("root","soil")}), {"leaves":0,"branches":1,"root":2,"soil":3}),
     "RC1 004 S_1 drawn tree":  (Sample("x", 1, links={(f, "drawn_tree") for f in ["paper","root","branches","leaves"]} | {("drawn_tree","tree")}),
                                  {"paper":0,"root":0,"branches":0,"leaves":0}),
     "LW1 003 o1=>o2; a1=>a2; o2->a2": (Sample("x", 1, links={("o1","o2"),("a1","a2")}, thens={("o2","a2")}), {"o1":0,"a1":1}),
     "PA1 008 o1=>o2<=o3; a1=>a2<=a3; o1->a1; o2->a2; o3->a3": (Sample("x", 1, links={("o1","o2"),("o3","o2"),("a1","a2"),("a3","a2")},
                                  thens={("o1","a1"),("o2","a2"),("o3","a3")}), {"o1":0,"o3":0,"a1":1,"a3":1}),
     "RC1 007 s1->q1->s2, each => S": (Sample("x", 1, links={("s1","S"),("q1","S"),("s2","S")}, thens={("s1","q1"),("q1","s2")}), {"s1":0,"q1":1,"s2":2}),
    }
    for name, (s, want) in tests.items():
        assert s.steps == want, (name, s.steps)
        print(f"    {name}: steps {dict(sorted(s.steps.items(), key=lambda kv: (kv[1], kv[0])))}; spans {dict(sorted((n, s.span[n]) for n in s.nodes - s.bottom_nodes))}")

    kb1 = KB(con("paper", "root", "branches", "leaves", "soil") + ab("drawn_tree", "living_tree", "tree"), [
        Sample("S_1", 2, links={(f, "drawn_tree") for f in ["paper","root","branches","leaves"]} | {("drawn_tree","tree")}),
        Sample("S_2", 3, links={(f, "living_tree") for f in ["leaves","branches","root","soil"]} | {("living_tree","tree")},
               thens={("leaves","branches"),("branches","root"),("root","soil")})])
    N1 = ["drawn_tree", "living_tree", "tree", "paper", "root", "branches", "soil"]
    print("\nEX1  RC1 note 004, the tree: S_1 drawn tree (count 2), S_2 living tree (count 3)")
    show(check(kb1, [{f: 'yes' for f in ["paper","root","branches","leaves"]}])[0], N1, "A. paper, root, branches, leaves observed together")
    show(check(kb1, [{"leaves": 'yes'}])[0], N1, "B. only leaves observed")
    print("  B again, phases 1 to 3 only: the messages in one delivery order")
    trace(kb1, {"leaves": 'yes'}, seed=0, tier2=False, expect=False)
    for rho in (F(0), F(1, 10)):
        r = check(kb1, [{"leaves": 'yes'}, {"branches": 'yes'}], rho=rho)
        show(r[1], N1, f"C. leaves, then branches at the next event; default prior with rho = {rho}")
        print("    continues    :", ", ".join(f"{pname(p)} {d['cont']}" for p, d in sorted(r[1]['nd'].items())))

    kb2 = KB([NodeDef("e1", 'con', "v1", "a"), NodeDef("e2", 'con', "v2", "a"), NodeDef("e2x", 'con', "v2", "b")] + ab("e3"), [
        Sample("S_1", 4, links={("e1","e3")}), Sample("S_2", 3, links={("e2","e3")}), Sample("S_3", 2, links={("e1","e3"),("e2","e3")})])
    print("\nEX2  RC1 note 004, a collider that is AND and OR: S_1 e1=>e3 (4), S_2 e2=>e3 (3), S_3 e1=>e3<=e2 (2)")
    show(check(kb2, [{"v1": "a"}])[0], ["e3", "e2"], "A. e1 observed, the variable of e2 not observed")
    show(check(kb2, [{"v1": "a", "v2": "a"}])[0], ["e3", "e2"], "B. e1 and e2 observed")
    show(check(kb2, [{"v1": "a", "v2": "b"}])[0], ["e3", "e2"], "C. e1 observed, the variable of e2 observed with another value")

    kb3 = KB(con("root", "benches", "leaves", "number") + ab("tree", "equation"), [
        Sample("A", 6, links={(f, "tree") for f in ["root","benches","leaves"]}),
        Sample("B", 2, links={(f, "tree") for f in ["root","benches"]}),
        Sample("C", 3, links={(f, "equation") for f in ["root","number"]}),
        Sample("D", 1, links={("number","equation")})])
    print("\nEX3  appendix L of the T3 analysis; its rule (a) gives tree/equation 0.727/0.273, 1/0, 1/0, 0/1, 'no stored step'")
    for obs in (["root"], ["benches","leaves"], ["root","benches"], ["root","number"], ["root","benches","number"]):
        r = check(kb3, [{f: 'yes' for f in obs}])[0]
        print(f"    observed {', '.join(obs):24s} tree {fr(r['P'].get('tree', F(0))):14s} equation {fr(r['P'].get('equation', F(0))):14s}"
              f" group exact: {[g['exact'] for g in r['ginfo'].values()]}  places kept: {sorted(p[0] for p in r['nd'])}")

    def kb4(with_S2):
        ss = [Sample("S_1", 3, links={("o1c","o1"),("o2c","o1")}), Sample("S_3", 5, links={("o2c","o2"),("o3c","o2")})]
        if with_S2: ss.append(Sample("S_2", 1, links={("o1c","o1"),("o2c","o1"),("o2c","o2"),("o3c","o2")}))
        return KB(con("o1c", "o2c", "o3c") + ab("o1", "o2"), ss)
    N4 = ["o1", "o2", "o2c", "o3c"]
    print("\nEX4  RC1 note 006: S_1 o1c=>o1<=o2c (3), S_3 o2c=>o2<=o3c (5), S_2 both colliders in one sample (1)")
    show(check(kb4(False), [{"o1c": 'yes'}])[0], N4, "A. o1c observed, S_2 not stored")
    show(check(kb4(True),  [{"o1c": 'yes'}])[0], N4, "B. o1c observed, S_2 stored")
    show(check(kb4(False), [{c: 'yes' for c in ["o1c","o2c","o3c"]}])[0], ["o1", "o2"], "C. all three observed, S_2 not stored")
    show(check(kb4(True),  [{c: 'yes' for c in ["o1c","o2c","o3c"]}])[0], ["o1", "o2"], "D. all three observed, S_2 stored")

    cells = [NodeDef(f"[1,1]_{i}", 'con', "cell", "1,1") for i in (1, 2, 3, 4)] + [NodeDef("[1,2]", 'con', "cell", "1,2")]
    moves = [NodeDef(f"none_{i}", 'con', "move", "none") for i in (1, 2, 3)] + [NodeDef("up", 'con', "move", "up")]
    chain = ["[1,1]_1", "none_1", "[1,1]_2", "none_2", "[1,1]_3", "none_3", "[1,1]_4", "up", "[1,2]"]
    kb5 = KB(cells + moves, [Sample("S", 1, thens=set(zip(chain, chain[1:])))])
    events = [{"cell": "1,1"}, {"move": "none"}, {"cell": "1,1"}, {"move": "none"}, {"cell": "1,1"}, {"move": "none"}, {"cell": "1,1"}]
    print("\nEX5  appendix D of the T2 analysis: one sample [1,1] -> none -> [1,1] -> none -> [1,1] -> none -> [1,1] -> up -> [1,2], clone nodes, rho = 0")
    for ev, r in zip(events, check(kb5, events, rho=F(0))):
        live = {p[1]: d['w'] for p, d in sorted(r['nd'].items()) if d['w'] > 0}
        nxt = f"   P(the next action in the sample is up) = {sum((w for i, w in live.items() if chain[i + 1] == 'up'), F(0))}" if "cell" in ev else ""
        print(f"    after {str(ev):18s} places, step: weight = {({i: str(w) for i, w in live.items()})}{nxt}")

    def layered(w, d, leaves=1):
        L = [[f"x{j}" for j in range(leaves)]] + [[f"n{i}_{j}" for j in range(w)] for i in range(d)] + [["top"]]
        links = {(a, b) for lo, hi in zip(L, L[1:]) for a in lo for b in hi}
        nodes = [NodeDef(x, 'con', x, 'yes') for x in L[0]] + [NodeDef(n, 'abs') for layer in L[1:] for n in layer]
        return KB(nodes, [Sample("S", 1, links=links)]), len(links), leaves * w ** d
    print("\nEX6  appendix F of the T1 analysis: w abstract nodes per layer, fully linked, d layers, one top node, one sample")
    for w, d, lv in [(2, 3, 1), (4, 5, 1), (4, 8, 1), (8, 5, 1), (4, 5, 3)]:
        kb, edges, paths = layered(w, d, lv)
        r = check(kb, [{f"x{j}": 'yes' for j in range(lv)}], tier2=False, expect=False)[0]
        print(f"    w={w} d={d} observed leaves={lv}: LINK edges {edges}, leaf-to-top paths {paths}, Evidence messages {r['msgs']['Evidence']}, "
              f"reports to the planner {r['msgs']['Raised']}, all messages {sum(r['msgs'].values())}")

    kb7 = KB(con("a", "b", "c") + ab("p", "q", "q2", "r", "z", "u"), [
        Sample("f1", 10, links={("a","p"),("b","p")}), Sample("f2", 6, links={("p","q")}), Sample("f3", 4, links={("p","q2")}),
        Sample("f4", 6, links={("q","r")}), Sample("f5", 4, links={("q2","r")}), Sample("f7", 8, links={("c","z")}),
        Sample("f6", 5, links={("p","u"),("z","u")})])
    N7 = ["p", "q", "q2", "r", "z", "u"]
    print("\nEX7  joins at shared nodes: f1 a,b=>p (10); f2 p=>q (6); f3 p=>q2 (4); f4 q=>r (6); f5 q2=>r (4); f7 c=>z (8); f6 p,z=>u (5)")
    show(check(kb7, [{"a": 'yes', "b": 'yes'}])[0], N7, "A. a and b observed")
    show(check(kb7, [{"a": 'yes', "b": 'yes', "c": 'yes'}])[0], N7, "B. a, b and c observed")

# ============================================================ random tests
def random_kb(rng):
    nvars = rng.randint(2, 4)
    values = {f"v{i}": [f"v{i}={j}" for j in range(rng.randint(2, 3))] for i in range(nvars)}
    L = [[f"a{i}" for i in range(rng.randint(2, 4))], [f"b{i}" for i in range(rng.randint(1, 3))], [f"c{i}" for i in range(rng.randint(1, 2))]]
    nodes = {n: NodeDef(n, 'abs') for layer in L for n in layer}
    samples = []
    for k in range(rng.randint(3, 8)):                       # whole samples: 1 to 3 steps, bottoms are concrete
        steps, links, used, leaves = {}, set(), set(), []
        for i in range(rng.randint(1, 3)):
            for v in rng.sample(sorted(values), rng.randint(1, nvars)):
                val = rng.choice(values[v]); c = 0
                while f"{val}#{c}" in used: c += 1           # a value repeated inside one sample gets a clone node
                name = f"{val}#{c}"; used.add(name)
                nodes[name] = NodeDef(name, 'con', v, val); steps[name] = i; leaves.append(name)
        lower = list(leaves)
        for layer in L:
            chosen = rng.sample(layer, rng.randint(0, min(2, len(layer))))
            for p in chosen:
                for kid in rng.sample(lower, rng.randint(1, min(3, len(lower)))): links.add((kid, p))
            lower = lower + chosen
        samples.append(Sample(f"s{k}", rng.randint(1, 5), links=links, steps=steps, extra=leaves))
    for k in range(rng.randint(0, 4)):                       # fragments whose bottoms include abstract nodes
        j = rng.randint(0, 1)
        bots = rng.sample(L[j], rng.randint(1, min(2, len(L[j]))))
        steps, links = {b: 0 for b in bots}, set()
        if rng.random() < 0.3:
            v = rng.choice(sorted(values)); val = rng.choice(values[v]); name = f"{val}#0"
            nodes[name] = NodeDef(name, 'con', v, val); bots = bots + [name]; steps[name] = 0
        p = rng.choice(L[j + 1])
        for b in bots: links.add((b, p))
        if j == 0 and rng.random() < 0.5: links.add((p, rng.choice(L[2])))
        samples.append(Sample(f"f{k}", rng.randint(1, 5), links=links, steps=steps))
    return KB(list(nodes.values()), samples), values

def random_tests(n_kb=400, seed=20261225):
    rng = random.Random(seed)
    stats = defaultdict(int)
    for _ in range(n_kb):
        kb, values = random_kb(rng)
        def obs(): return {v: rng.choice(values[v]) for v in rng.sample(sorted(values), rng.randint(1, len(values)))}
        runs = [[obs()], [obs()], [obs(), obs(), obs()]]
        for events in runs:
            rho = F(1, 10) if len(events) > 1 else F(0)
            res = check(kb, events, seeds=(0, 1, 2), rho=rho)
            stats['event sequences'] += 1
            for r in res:
                stats['events'] += 1
                stats['events with alive places'] += bool(r['table'])
                stats['events with dominated places'] += bool(r['dom'])
                stats['events with more than one evidence group'] += len(r['ginfo']) > 1
                stats['events with a group that is not exact'] += any(not g['exact'] for g in r['ginfo'].values())
                stats['events with joined places'] += bool(r['joined'])
                stats['events with implied nodes'] += any(v[3] == 'imp' for st in r['state'].values() for v in st.values())
                stats['events with a continued place'] += any(d['cont'] for d in r['nd'].values())
                for g in r['ginfo'].values():
                    assert sum(r['nd'][x]['w'] for x in g['places']) == 1, "weights of a group must sum to 1"
            # tier 1 alone: the number of Evidence messages against the LINK edges that carry an alive place
            for ev in events[:1]:
                q = simulate(kb, [ev], seed=7, tier2=False, expect=False)[0]
                per_place = [{e for e in kb.samples[x[0]].links if e[0] in up_closure(kb.samples[x[0]], q['table'][x]['leaves'])}
                             for x, d in q['nd'].items() if d['w'] > 0]
                edges = set().union(*per_place) if per_place else set()
                sent = q['msgs'].get('Evidence', 0)
                assert len(edges) <= sent <= sum(len(p) for p in per_place), (len(edges), sent)
                stats['tier 1: LINK edges that carry an alive place'] += len(edges)
                stats['tier 1: Evidence messages'] += sent
    return stats

def main():
    examples()
    print("\nRANDOM TESTS  actor run (3 delivery orders each) against the direct computation")
    for k, v in random_tests().items(): print(f"    {k}: {v}")
    print("    all comparisons passed")

if __name__ == "__main__":
    main()
