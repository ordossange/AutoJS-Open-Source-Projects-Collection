"""Тестовое облако: хранилище как в Firestore, атомарная сверка версий (compareSet) и права как в firestore.rules.
Используется тестами синхронизации; общий для нескольких «телефонов» (браузерных контекстов)."""
import json, time, threading, http.server, functools, urllib.parse, copy
ADMIN = 'IHmWxBxYKgWMwC5WP836kTccmJk1'
class Cloud:
    def __init__(self): self.store = {}; self.log = []; self.lock = threading.Lock(); self.writes = 0
    def member(self, uid): return ((self.store.get('clubs/main') or {}).get('members') or {}).get(uid)
    def allowed(self, uid, path, data, op):
        club = self.store.get('clubs/main'); me = self.member(uid); adm = bool(me and me['role'] == 'admin')
        parts = path.split('/')
        if path == 'clubs/main': return (op == 'set' and uid == ADMIN and not club) or adm
        if path.startswith('clubs/main/requests/'): return parts[-1] == uid or adm
        if path.startswith('clubs/main/games/'):
            if not me: return False
            gpath = '/'.join(parts[:4]); old = self.store.get(gpath)
            if len(parts) > 4:   # история
                return adm or (old is not None and old.get('owner') == uid)
            if adm: return True
            if old is None: return (data or {}).get('owner') == uid
            return old.get('owner') == uid
        if path.startswith('clubs/main/trash/'):
            if not me: return False
            old = self.store.get(path); return adm or (old.get('owner') == uid if old else (data or {}).get('owner') == uid)
        if path.startswith('clubs/main/'): return bool(me)
        if path.startswith('public/') or path.startswith('keys/'): return bool(me)
        if path.startswith('rooms/'):   # комнаты игры без ведущего
            room = self.store.get('/'.join(parts[:2])); owner = bool(uid) and (room or {}).get('owner') == uid
            if len(parts) == 2: return (bool(me) and (data or {}).get('owner') == uid) if room is None else owner
            sub = parts[2]
            if sub == 'claims': return (op == 'set' and self.store.get(path) is None and isinstance((data or {}).get('s'), str) and len(data['s']) >= 24 and set(data) <= {'s', 'at'}) or owner
            if sub == 'inbox': return owner if op == 'del' else (set(data or {}) <= {'pid', 'at', 'role', 'intent', 'vote', 'chat'} and (self.store.get('/'.join(parts[:2]) + '/claims/' + str((data or {}).get('pid'))) or {}).get('s') == parts[3])
            if sub == 'out': return owner
            return False
        return True
    def can_read(self, uid, path):
        if path.startswith('rooms/'):
            parts = path.split('/'); room = self.store.get('/'.join(parts[:2])) or {}
            return len(parts) == 2 or parts[2] == 'out' or (bool(uid) and room.get('owner') == uid)
        if path.startswith('public/'):
            club = self.store.get('clubs/main') or {}
            return bool(self.member(uid)) or (club.get('publicEnabled', True) is not False and club.get('space') == path.split('/')[1])
        return True
    def emit(self, path): self.log.append({'path': path, 'data': self.store.get(path)})
def serve(root, port, cloud):
    class H(http.server.SimpleHTTPRequestHandler):
        def log_message(self, *a): pass
        def j(self, o, code=200):
            b = json.dumps(o).encode(); self.send_response(code); self.send_header('Content-Type', 'application/json'); self.send_header('Content-Length', str(len(b))); self.end_headers(); self.wfile.write(b)
        def do_GET(self):
            u = urllib.parse.urlparse(self.path); q = urllib.parse.parse_qs(u.query); uid = (q.get('uid') or [''])[0]
            if u.path == '/__c/get':
                p = q['path'][0]
                if not cloud.can_read(uid, p): return self.j({'err': 'permission-denied'}, 403)
                return self.j({'data': cloud.store.get(p)})
            if u.path == '/__c/since':
                n = int(q['n'][0]); return self.j({'n': len(cloud.log), 'ch': [c for c in cloud.log[n:] if cloud.can_read(uid, c['path'])]})
            if u.path == '/__c/list':
                p = q['path'][0]; return self.j({'docs': [{'id': k.split('/')[-1], 'data': v} for k, v in cloud.store.items() if k.startswith(p + '/') and '/' not in k[len(p) + 1:] and cloud.can_read(uid, k)]})
            return super().do_GET()
        def do_POST(self):
            b = json.loads(self.rfile.read(int(self.headers['Content-Length']))); op = b['op']; path = b['path']; data = b.get('data'); uid = b.get('uid')
            with cloud.lock:
                if op == 'cas':
                    cur = cloud.store.get(path)
                    if (cur.get('_h') if cur else None) != b.get('expected') or (cur.get('_rev') if cur else None) != b.get('curRev'):
                        return self.j({'err': 'conflict', 'remote': cur}, 409)
                    if not cloud.allowed(uid, path, data, 'set') or any(not cloud.allowed(uid, o['path'], o.get('data'), o['op']) for o in b.get('ops', [])):
                        return self.j({'err': 'permission-denied'}, 403)
                    for o in b.get('ops', []):
                        if o['op'] == 'set': cloud.store[o['path']] = o['data']
                        else: cloud.store.pop(o['path'], None)
                        cloud.writes += 1; cloud.emit(o['path'])
                    cloud.store[path] = data; cloud.writes += 1; cloud.emit(path); return self.j({'data': data})
                if not cloud.allowed(uid, path, data or {}, op): return self.j({'err': 'permission-denied'}, 403)
                if op == 'set': cloud.store[path] = data
                elif op == 'del': cloud.store.pop(path, None)
                elif op == 'update':
                    cur = copy.deepcopy(cloud.store.get(path) or {})
                    for k, v in data.items():
                        ks = k.split('.'); o = cur
                        for x in ks[:-1]: o = o.setdefault(x, {})
                        if v is None: o.pop(ks[-1], None)
                        else: o[ks[-1]] = v
                    cloud.store[path] = cur
                cloud.writes += 1; cloud.emit(path)
            return self.j({'ok': True})
    srv = http.server.ThreadingHTTPServer(('127.0.0.1', port), functools.partial(H, directory=root))
    threading.Thread(target=srv.serve_forever, daemon=True).start(); return srv
FAKE = r"""
(() => {
  const subs = []; let n = 0; const uid = () => window.__uid || '';
  const err = j => { const e = new Error(j.err); e.code = j.err; e.remote = j.remote; return e; };
  const post = async b => { if (window.__offline) throw Object.assign(new Error('offline'), { code: 'unavailable' }); const r = await fetch('/__c', { method: 'POST', body: JSON.stringify(Object.assign(b, { uid: uid() })) }); const j = await r.json(); if (j.err) throw err(j); return j; };
  const under = (p, col) => p.startsWith(col + '/') && !p.slice(col.length + 1).includes('/');
  setInterval(async () => { if (window.__offline) return; try { const r = await (await fetch('/__c/since?n=' + n + '&uid=' + uid())).json(); n = r.n; r.ch.forEach(c => subs.forEach(s => { if (s.doc ? s.path === c.path : under(c.path, s.path)) s.cb(c.path, c.data); })); } catch (e) {} }, 120);
  const get = async p => { if (window.__offline) throw Object.assign(new Error('offline'), { code: 'unavailable' }); const j = await (await fetch('/__c/get?path=' + encodeURIComponent(p) + '&uid=' + uid())).json(); if (j.err) throw err(j); return j.data; };
  const list = async p => (await (await fetch('/__c/list?path=' + encodeURIComponent(p) + '&uid=' + uid())).json()).docs;
  window.__fakeCloud = {
    set: (p, d) => post({ op: 'set', path: p, data: JSON.parse(JSON.stringify(d)) }), del: p => post({ op: 'del', path: p }), update: (p, d) => post({ op: 'update', path: p, data: d }),
    get, now: () => Date.now(), listCol: list,
    // как транзакция Firestore: прочитать, сверить, записать вместе с историей
    compareSet: async (p, expected, doc) => {
      const cur = await get(p);
      if ((cur ? cur._h : undefined) !== expected) throw Object.assign(new Error('conflict'), { code: 'conflict', remote: cur });
      const ops = []; const extra = typeof historyPlan === 'function' ? historyPlan(p, cur, doc, (id, data) => ops.push({ op: 'set', path: p + '/history/' + id, data }), id => ops.push({ op: 'del', path: p + '/history/' + id })) : (cur && cur.d && p.includes('/games/') ? (ops.push({ op: 'set', path: p + '/history/' + ((cur._rev || 0) + 1), data: { at: Date.now(), by: cur._email || '', d: cur.d } }), {}) : {});
      const next = Object.assign({}, doc, extra, { _rev: (cur && cur._rev || 0) + 1 });
      return (await post({ op: 'cas', path: p, expected: expected === undefined ? null : expected, curRev: cur ? (cur._rev === undefined ? null : cur._rev) : null, data: JSON.parse(JSON.stringify(next)), ops })).data;
    },
    watch: (p, cb, onErr) => { subs.push({ doc: true, path: p, cb: (_, d) => cb(d, false) }); get(p).then(d => cb(d, false)).catch(e => onErr && onErr(e)); return () => {}; },
    watchCol: (p, cb) => { subs.push({ doc: false, path: p, cb: (path, d) => cb([{ id: path.split('/').pop(), data: d, pending: false }]) }); list(p).then(ds => cb(ds.map(x => ({ id: x.id, data: x.data, pending: false })))); return () => {}; },
    watchHistory: (p, cb) => { subs.push({ doc: false, path: p, cb: (path, d) => cb([{ id: path.split('/').pop(), data: d }]) }); list(p).then(ds => cb(ds.map(x => ({ id: x.id, data: x.data })))); return () => {}; },
    onUser: cb => setTimeout(() => cb(window.__uid ? { email: window.__email, uid: window.__uid } : null), 50),
  };
})();
"""
