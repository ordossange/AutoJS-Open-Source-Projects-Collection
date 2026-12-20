"""Синхронизация клуба на нескольких телефонах: python3 tests/sync.test.py <папка-приложения> [папка-прежней-версии]
Каждый «телефон» — отдельный браузерный контекст со своей памятью; облако — общее тестовое (cloudsim.py)."""
import sys, os, json, time, tempfile, shutil
from playwright.sync_api import sync_playwright
HERE = os.path.dirname(os.path.abspath(__file__)); sys.path.insert(0, HERE)
from cloudsim import Cloud, serve, FAKE, ADMIN
APP = os.path.abspath(sys.argv[1]); OLD = os.path.abspath(sys.argv[2]) if len(sys.argv) > 2 else None
# Папки версий подключаются ссылками. В Windows символическая ссылка требует прав администратора —
# тогда делается точка соединения (junction); удаляются ссылки явно, чтобы очистка не задела сами папки
def link(src, dst):
    try: os.symlink(src, dst, target_is_directory=True)
    except OSError:
        if os.name != 'nt': raise
        import _winapi; _winapi.CreateJunction(src, dst)
root = tempfile.mkdtemp(); links = [os.path.join(root, 'new')] + ([os.path.join(root, 'old')] if OLD else [])
link(APP, links[0])
if OLD: link(OLD, links[1])
cloud = Cloud(); PORT = 8840; srv = serve(root, PORT, cloud)
res, errs = [], []
def check(c, m): res.append(('ok   ' if c else 'FAIL ') + m); return c
def wait(pg, js, t=10, arg=None):
    end = time.time() + t
    while time.time() < end:
        try:
            if pg.evaluate(js, arg) if arg is not None else pg.evaluate(js): return True
        except Exception: pass
        time.sleep(0.2)
    return False
def phone(b, uid, email, path='new', fixture=False):
    ctx = b.new_context(viewport={'width': 390, 'height': 844})
    ctx.add_init_script(f"window.__uid='{uid}';window.__email='{email}';")
    ctx.add_init_script(open(os.path.join(HERE, 'fixture.js')).read()); ctx.add_init_script(FAKE)
    pg = ctx.new_page(); pg.on('pageerror', lambda e: errs.append(email + ': ' + str(e)))
    pg.goto(f'http://127.0.0.1:{PORT}/{path}/'); pg.wait_for_timeout(800)
    if fixture: pg.evaluate("(e) => { const dev = D.device; D = migrate(__fixture()); D.device = dev; D.cloud = { on: true, email: e }; save(); }", email)
    else: pg.evaluate("(e) => { D.cloud = Object.assign({ on: true }, D.cloud, { email: e }); save(); }", email)
    pg.evaluate("() => { Cloud.withAuth = false; cloudInit(true); }")
    return pg
def ready(pg, t=15): return wait(pg, "() => Sync.ready && Sync.state === 'ok'", t)
issues = lambda pg: pg.evaluate("() => syncIssues().map(x => x.kind + ': ' + x.label)")
def settle(*pgs, t=2.5): time.sleep(t)
with sync_playwright() as p:
    b = p.chromium.launch()
    # --- S0: переход с прежней версии без переписывания облака
    if OLD:
        A = phone(b, ADMIN, 'admin@club', 'old', True)
        check(wait(A, "() => Sync.state === 'ok'", 20), 'прежняя версия выложила данные в облако')
        time.sleep(2); w0 = cloud.writes
        A.goto(f'http://127.0.0.1:{PORT}/new/'); A.wait_for_timeout(800); A.evaluate("() => { Cloud.withAuth = false; cloudInit(true); }")
        check(ready(A, 20), 'новая версия подхватила ту же базу')
        time.sleep(3)
        recw = [l['path'] for l in cloud.log[-(cloud.writes - w0) or len(cloud.log):] if l['path'].startswith('clubs/main/') and '/history/' not in l['path']] if cloud.writes > w0 else []
        check(not issues(A), 'после перехода нет расхождений: ' + json.dumps(issues(A), ensure_ascii=False))
        check(len(recw) <= 2, f'переход почти не переписывает облако (записей клуба: {len(recw)}: {recw})')
    else:
        A = phone(b, ADMIN, 'admin@club', 'new', True); check(ready(A, 20), 'A синхронизирован')
    # --- S1: второй телефон под тем же входом
    B = phone(b, ADMIN, 'admin@club')
    check(ready(B, 20) and B.evaluate("() => Object.keys(D.games).length") == A.evaluate("() => Object.keys(D.games).length"), 'B получил все партии')
    # --- S2: A ведёт партию, B смотрит и не может её изменить
    gid = A.evaluate("""() => { D.curEvening = 'e2'; ACT.tab({ v: 'game' }); ACT.newGame({ v: 'empty' });
      mutG(x => { x.players = ['p0','p1','p2','p3','p4','p5','p6','p7'].map((pid, i) => ({ pid, seat: i + 1, role: i < 2 ? 'mafia' : 'civ', nick: D.players[pid].nick })); });
      ACT.startGameNow(); ACT.startDay(); return D.curGame; }""")
    check(wait(B, "(g) => D.games[g] && D.games[g].status === 'running'", 10, gid), 'B видит идущую партию A')
    B.evaluate("(g) => ACT.openGame({ v: g })", gid)
    check(B.evaluate("(g) => !canEditGame(D.games[g])", gid), 'на B партия только для просмотра')
    check('Партию ведёт' in B.evaluate("() => gameBanner(game())"), 'на B плашка «Партию ведёт…»')
    before = A.evaluate("(g) => JSON.stringify(D.games[g].phases)", gid)
    B.evaluate("() => { mutG(x => { x.phases[x.phases.length - 1].events.push({ k: 'foul', p: 'p3' }); }); ACT.undo(); }")
    settle(A, B)
    check(A.evaluate("(g) => JSON.stringify(D.games[g].phases)", gid) == before, 'действия на B не дошли до партии A')
    for i in range(6): A.evaluate("(i) => mutG(x => { x.phases[x.phases.length - 1].events.push({ k: 'foul', p: 'p' + (i % 8) }); })", i); time.sleep(0.4)
    check(wait(B, "(g) => D.games[g].phases.slice(-1)[0].events.length === 6", 10, gid), 'ходы A приходят на B')
    # --- S6: история не пишется на каждый ход
    hist = [k for k in cloud.store if k.startswith(f'clubs/main/games/{gid}/history/')]
    check(len(hist) <= 2, f'история партии: {len(hist)} снимков за 8 действий')
    # --- S3: A без сети делает ходы, B перехватывает ведение и продолжает
    A.evaluate("() => { window.__offline = true; }")
    A.evaluate("() => { mutG(x => { x.phases[x.phases.length - 1].events.push({ k: 'foul', p: 'p6' }); }); }")
    B.evaluate("() => ACT.takeDriver()"); settle(B)
    check(B.evaluate("(g) => canEditGame(D.games[g]) && D.games[g].driver === D.device", gid), 'B перехватил ведение')
    B.evaluate("() => mutG(x => { x.phases[x.phases.length - 1].events.push({ k: 'foul', p: 'p7' }); })"); settle(B)
    A.evaluate("() => { window.__offline = false; window.dispatchEvent(new Event('online')); schedulePush(0); }")
    check(wait(A, "(g) => !canEditGame(D.games[g])", 12, gid), 'A стал только смотреть')
    check(wait(A, "(g) => D.games[g].phases.slice(-1)[0].events.some(e => e.p === 'p7')", 10, gid), 'у A партия как у B')
    kept = [v for k, v in cloud.store.items() if k.startswith(f'clubs/main/games/{gid}/history/kept-')]
    check(any('"p6"' in v['d'] for v in kept), 'офлайн-ход A не пропал: он в «Прошлых версиях»')
    check(not issues(A) and not issues(B), 'перехват без ручных расхождений')
    # --- S4: два стола одновременно заводят партию в одном вечере
    A.evaluate("() => { D.curEvening = 'e2'; ACT.newGame({ v: 'empty' }); window.__ga = D.curGame; }")
    B.evaluate("() => { D.curEvening = 'e2'; ACT.newGame({ v: 'empty' }); window.__gb = D.curGame; }")
    time.sleep(5)
    na = A.evaluate("() => eveningGames(D.evenings.e2).map(g => g.num)"); nb = B.evaluate("() => eveningGames(D.evenings.e2).map(g => g.num)")
    check(len(set(na)) == len(na) and na == nb, f'номера партий без повторов и одинаковы на обоих: {na} / {nb}')
    check(not issues(A) and not issues(B), 'два стола в одном вечере — без расхождений')
    # --- S5: общие записи правятся одновременно на двух телефонах
    A.evaluate("() => { window.__offline = true; D.evenings.e2.title = 'Вечер А'; D.players.p5.favRole = 'doctor'; save(); }")
    B.evaluate("() => { D.players.p5.note = 'с Б'; renamePlayer('p5', 'Кеша Б'); save(); }")
    time.sleep(2.5); A.evaluate("() => { window.__offline = false; window.dispatchEvent(new Event('online')); schedulePush(0); }")
    ok = wait(B, "() => D.evenings.e2.title === 'Вечер А' && D.players.p5.favRole === 'doctor' && D.players.p5.nick === 'Кеша Б'", 12) and wait(A, "() => D.players.p5.nick === 'Кеша Б' && D.players.p5.note === 'с Б' && D.players.p5.favRole === 'doctor'", 12)
    check(ok, 'правки одного игрока с двух телефонов слились: ' + A.evaluate("() => JSON.stringify([D.evenings.e2.title, D.players.p5.nick, D.players.p5.favRole, D.players.p5.note])"))
    check(not issues(A) and not issues(B), 'слияние без ручных расхождений')
    # --- S7: завершённую партию правят на двух телефонах без сети — ручной выбор, остальное работает
    A.evaluate("() => { window.__offline = true; ACT.openGame({ v: 'g3' }); U.reviewSession = { gid: 'g3', at: Date.now() }; mutG(x => { x.bonus = { p1: 0.5 }; }); }")
    B.evaluate("() => { ACT.openGame({ v: 'g3' }); U.reviewSession = { gid: 'g3', at: Date.now() }; mutG(x => { x.bonus = { p2: 0.7 }; }); }")
    time.sleep(2.5); A.evaluate("() => { window.__offline = false; window.dispatchEvent(new Event('online')); schedulePush(0); }")
    check(wait(A, "() => syncIssues().length === 1", 10), 'у A один случай для выбора: ' + json.dumps(issues(A), ensure_ascii=False))
    check(any('Партия' in x for x in issues(A)), 'случай назван понятно: ' + json.dumps(issues(A), ensure_ascii=False))
    sp = A.evaluate("() => D.cloud.space"); before = json.dumps(cloud.store.get(f'public/{sp}/games/g4'))
    A.evaluate("() => { ACT.openGame({ v: 'g4' }); U.reviewSession = { gid: 'g4', at: Date.now() }; mutG(x => { x.bonus = { p3: 0.3 }; }); }")
    check(wait(A, f"() => true", 1) and (time.sleep(4) or json.dumps(cloud.store.get(f'public/{sp}/games/g4')) != before), 'витрина обновляется, пока ждёт выбор')
    A.evaluate("() => ACT.conflicts()"); A.wait_for_timeout(300); A.screenshot(path=os.path.join(HERE, 'shots', 'sync-conflicts.png'))
    A.evaluate("() => ACT.conflictChoose({ v: 'g:g3', k: 'local' })")
    check(wait(B, "() => +((D.games.g3.bonus || {}).p1 || 0) === 0.5", 10), 'выбор A дошёл до B')
    check(wait(A, "() => !syncIssues().length", 5), 'после выбора расхождений нет')
    # --- S8: облако отказало — данные телефона не пропадают
    C = phone(b, 'u-host', 'host@club')
    wait(C, "() => Sync.state === 'waiting'", 10); A.evaluate("() => ACT.memberRole({ p: 'u-host', v: 'host', e: 'host@club' })")
    check(ready(C, 20), 'ведущий принят')
    C.evaluate("() => { D.games.g4.bonus = { p9: 9 }; save(); }"); time.sleep(3)
    check(C.evaluate("() => +((D.games.g4.bonus || {}).p9 || 0)") == 9, 'отказ облака не стёр правку на телефоне')
    check(any('denied' in x for x in issues(C)), 'отказ виден: ' + json.dumps(issues(C), ensure_ascii=False))
    C.evaluate("() => ACT.conflictChoose({ v: 'g:g4', k: 'remote' })")
    check(C.evaluate("() => !(D.games.g4.bonus || {}).p9") and not issues(C), '«Взять облачную» вернула запись из облака')
    # --- S9: закрытый доступ игроков действительно закрывает витрину
    V = b.new_context(); V.add_init_script("window.__uid='';"); V.add_init_script(FAKE); vp = V.new_page(); vp.on('pageerror', lambda e: errs.append('viewer: ' + str(e)))
    vp.goto(f'http://127.0.0.1:{PORT}/new/?v={sp}'); vp.wait_for_timeout(2500)
    check(vp.evaluate("() => !!V.index"), 'зритель видит витрину по ссылке')
    A.evaluate("() => ACT.privacyToggle()"); time.sleep(1.5)
    V2 = b.new_context(); V2.add_init_script("window.__uid='';"); V2.add_init_script(FAKE); vp2 = V2.new_page(); vp2.goto(f'http://127.0.0.1:{PORT}/new/?v={sp}'); vp2.wait_for_timeout(2500)
    check(not vp2.evaluate("() => !!(V.index && V.index.evenings)"), 'после закрытия доступа витрина не читается')
    A.evaluate("() => ACT.privacyToggle()"); time.sleep(1)
    b.close()
srv.shutdown()
for l in links:
    try: os.unlink(l)
    except OSError: os.rmdir(l)
shutil.rmtree(root, ignore_errors=True)
print('\n'.join(res)); print('ERRORS:', len(errs)); [print(' -', e) for e in errs[:10]]
sys.exit(1 if errs or any(r.startswith('FAIL') for r in res) else 0)
