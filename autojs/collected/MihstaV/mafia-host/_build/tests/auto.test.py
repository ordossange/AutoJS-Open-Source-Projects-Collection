"""Игра без ведущего: python3 tests/auto.test.py <папка-приложения> [метка]
Часть 1 — один телефон по кругу. Часть 2 — каждый со своего телефона: стол (админ) и пять телефонов игроков на общем тестовом облаке."""
import sys, os, json, time
from playwright.sync_api import sync_playwright
HERE = os.path.dirname(os.path.abspath(__file__)); sys.path.insert(0, HERE)
from cloudsim import Cloud, serve, FAKE, ADMIN
APP = os.path.abspath(sys.argv[1]); TAG = sys.argv[2] if len(sys.argv) > 2 else 'src'
cloud = Cloud(); PORT = 8860 if TAG == 'src' else 8861; srv = serve(APP, PORT, cloud)
SH = os.path.join(HERE, 'shots', 'auto-' + TAG + '-'); os.makedirs(os.path.join(HERE, 'shots'), exist_ok=True)
res, errs = [], []
def check(c, m): res.append(('ok   ' if c else 'FAIL ') + m); return c
def wait(pg, js, sec=8):
    end = time.time() + sec
    while time.time() < end:
        try:
            if pg.evaluate(js): return True
        except Exception: pass
        time.sleep(0.15)
    return False
VP = dict(viewport={'width': 390, 'height': 844}, device_scale_factor=2, is_mobile=True, has_touch=True)
with sync_playwright() as p:
    b = p.chromium.launch()
    def phone(uid, fixture=False):
        ctx = b.new_context(**VP)
        ctx.add_init_script(f"window.__uid='{uid}';window.__email='{'admin@club' if uid else ''}';")
        if fixture: ctx.add_init_script(open(os.path.join(HERE, 'fixture.js')).read())
        ctx.add_init_script(FAKE)
        pg = ctx.new_page(); pg.on('pageerror', lambda e: errs.append(f'pageerror[{uid or "игрок"}]: ' + str(e)))
        pg.on('console', lambda m: m.type == 'error' and 'Failed to load resource' not in m.text and errs.append('console: ' + m.text))
        return pg
    # ================= Часть 1: один телефон по кругу =================
    pg = phone(ADMIN, True); pg.goto(f'http://127.0.0.1:{PORT}/'); pg.wait_for_timeout(800)
    ev = lambda js, a=None: pg.evaluate(js, a) if a is not None else pg.evaluate(js)
    ev("() => { const dev = D.device; D = migrate(__fixture()); D.device = dev; save(); render(); }")
    ev("() => ACT.autoNew()"); pg.wait_for_timeout(150)
    check(ev("() => game().status === 'setup' && game().auto.via === 'pass'"), 'партия без ведущего создана')
    ev("() => mutG(x => { x.auto.comp = { mafia: 1, don: 1, sheriff: 1, doctor: 1 }; })"); pg.wait_for_timeout(100)
    pg.screenshot(path=SH + 'setup.png', full_page=True)
    order = ev("() => autoOrder(game())")
    roles = ['civ', 'civ', 'sheriff', 'mafia', 'don', 'civ', 'doctor', 'civ', 'civ', 'civ']
    ev("() => ACT.autoStart()"); pg.wait_for_timeout(150)
    def round_roles(rs):
        for pid, r in zip(order, rs):
            ev("(p) => ACT.autoOpen({ v: p })", pid)
            ev("(r) => ACT.aIn({ k: 'role', v: r })", r)
            ev("() => ACT.autoTurnDone()")
    # неверный ввод: две мафии вместо Дона
    round_roles(['civ', 'civ', 'sheriff', 'mafia', 'mafia', 'civ', 'doctor', 'civ', 'civ', 'civ'])
    check(ev("() => !game().auto.ready && /не сошлись/.test(game().auto.err) && autoLast(game()).auto.turn === 0"), 'роли не сошлись с составом — круг заново')
    ev("(p) => ACT.autoOpen({ v: p })", order[0]); pg.wait_for_timeout(100)
    check(pg.locator('main .rolegrid button').count() >= 5, 'свой ход: выбор роли с карты')
    pg.screenshot(path=SH + 'pass-role.png', full_page=True)
    ev("() => { U.autoOpen = null; render(); }")
    round_roles(roles)
    check(ev("() => game().auto.ready && game().players.map(p => p.role).join() === " + json.dumps(','.join(roles))), 'роли с карт приняты')
    check(ev("() => autoLast(game()).auto.stage") == 'meet', 'знакомство мафии')
    pg.screenshot(path=SH + 'pass-meet.png', full_page=True)
    ev("() => ACT.autoDay()"); pg.wait_for_timeout(150)
    check(ev("() => D.ui.secret === true && !SEC()") and pg.locator('main .plist .team-maf, main .plist .team-civ').count() == 0, 'днём роли за столом не видны, даже если тайное включено')
    check(pg.locator('header [data-a=toggleSecret]').count() == 0, 'переключателя тайного нет')
    # ночь 1
    ev("() => ACT.goNight()"); pg.wait_for_timeout(150)
    if ev("() => U.sheet && U.sheet.type") == 'confirm': ev("() => ACT.confirmOk()")
    check(ev("() => autoLast(game()).auto.stage") == 'wake', 'ночь: сначала время мафии')
    check(pg.locator('header [data-a=undo][disabled]').count() == 1, 'ночью отмена недоступна')
    ev("() => ACT.autoPass()")
    pid = lambda i: order[i]
    acts = {3: [("maf", pid(7))], 4: [("maf", pid(8))], 2: [("step", pid(3), 'checker')], 6: [("step", pid(8), 'medic')]}
    alive = ev("() => L.compute(game(), gs(game())).phases.slice(-1)[0].aliveStart")
    shot_done = False
    for i, p_ in enumerate(order):
        ev("(p) => ACT.autoOpen({ v: p })", p_)
        for a in acts.get(i, [("sus", pid(0))]):
            if a[0] == 'maf': ev("(v) => ACT.aIn({ k: 'maf', v })", a[1])
            elif a[0] == 'sus': ev("(v) => ACT.aIn({ k: 'sus', v })", a[1])
            else: ev("([v, s]) => ACT.aIn({ k: 'step', s, f: 't', v })", [a[1], a[2]])
        if i == 2:
            check('Мафия' in pg.locator('main').inner_text(), 'Шериф сразу видит результат проверки')
            pg.screenshot(path=SH + 'pass-sheriff.png', full_page=True)
        if i == 4:
            check('4 Арбуз: 8 Ира' in pg.locator('main').inner_text(), 'Дон видит выбор своих')
            pg.screenshot(path=SH + 'pass-don.png', full_page=True)
        if i == 5 and not shot_done: pg.screenshot(path=SH + 'pass-civ.png', full_page=True); shot_done = True
        ev("() => ACT.autoTurnDone()")
    check(ev("() => autoLast(game()).auto.stage") == 'done', 'круг пройден')
    ev("() => ACT.autoMorning()"); pg.wait_for_timeout(150)
    dead = ev("() => L.compute(game(), gs(game())).phases.slice(-1)[0].deaths.map(d => d.p)")
    check(dead == [], 'Дон выбрал игрока 9, Доктор его вылечил — никто не погиб: ' + str(dead))
    pg.screenshot(path=SH + 'pass-morning.png', full_page=True)
    check('Только для ведущего' not in pg.locator('main').inner_text(), 'утром нет тайных подробностей')
    # конец партии: роли открываются
    ev("() => { ACT.finishSheet({ v: 'civ' }); ACT.finDo(); }"); pg.wait_for_timeout(300)
    check(ev("() => game().status === 'finished' && SEC()"), 'после конца партии роли видны')

    # ================= Часть 2: каждый со своего телефона =================
    ev("() => { Cloud.withAuth = false; D.cloud = { on: true, email: 'admin@club' }; cloudInit(true); }")
    ok = wait(pg, "() => Sync.state === 'ok'", 10); check(ok, 'облако клуба подключено')
    ev("() => { D.curGame = null; ACT.autoNew(); }"); pg.wait_for_timeout(150)
    ev("() => mutG(x => { x.players = x.players.slice(0, 6); Object.assign(x.auto, { via: 'net', deal: 'cards', comp: { mafia: 2, sheriff: 1 }, phoneVotes: true, me: x.players[0].pid }); })")
    order = ev("() => autoOrder(game())")
    ev("() => ACT.autoStart()"); pg.wait_for_timeout(300)
    rid = ev("() => game().auto.room")
    check(wait(pg, f"() => !!AUTO.last['rooms/{rid}']", 6), 'комната опубликована')
    ev("() => closeSheet()")
    players = []
    for k in range(1, 6):
        q = phone(''); q.goto(f'http://127.0.0.1:{PORT}/?r={rid}'); players.append(q)
    for k, q in enumerate(players, 1):
        wait(q, "() => RM.loaded && !!RM.pub", 8)
        q.evaluate("(p) => ACT.rClaim({ p })", order[k])
    players[0].screenshot(path=SH + 'net-player-joined.png', full_page=True)
    check(wait(pg, "() => Object.keys(game().auto.claims || {}).length === 5", 8), 'все подключились')
    # занятое место не взять
    q2 = phone(''); q2.goto(f'http://127.0.0.1:{PORT}/?r={rid}'); wait(q2, "() => RM.loaded && !!RM.pub", 8)
    q2.evaluate("(p) => ACT.rClaim({ p })", order[1]); time.sleep(0.6)
    check(q2.evaluate("() => !RM.me"), 'занятое место второй раз не занять')
    q2.screenshot(path=SH + 'net-seats.png', full_page=True); q2.context.close()
    nroles = ['civ', 'mafia', 'mafia', 'sheriff', 'civ', 'civ']
    for k, q in enumerate(players, 1):
        wait(q, "() => RM.out && RM.out.pickRole", 8); q.evaluate("(r) => ACT.aIn({ k: 'role', v: r })", nroles[k])
    ev("() => ACT.aIn({ k: 'role', v: 'civ' })")
    check(wait(pg, "() => game().auto.ready", 8), 'роли с телефонов сошлись с составом')
    check(wait(players[0], "() => RM.out && RM.out.role === 'Мафия' && RM.out.mates.length === 1", 8), 'мафия видит своего')
    check(wait(players[2], "() => RM.out && RM.out.role === 'Шериф' && !RM.out.mates", 8), 'Шериф не видит мафию')
    # чат мафии в ночь знакомства
    players[0].evaluate("() => { document.querySelector('#aChatIn').value = 'Привет, я 2'; ACT.aChatSend(); }")
    check(wait(players[1], "() => (RM.out.chat || []).some(m => m.text === 'Привет, я 2')", 8), 'чат мафии работает')
    check(players[2].evaluate("() => !(RM.out.chat || []).length"), 'чат мафии не виден другим')
    players[1].screenshot(path=SH + 'net-mafia-chat.png', full_page=True)
    ev("() => ACT.autoDay()"); pg.wait_for_timeout(200)
    check(wait(players[1], "() => RM.pub.phase.type === 'day'", 8) and players[1].evaluate("() => !document.querySelector('.achat')"), 'днём чата мафии на экране нет')
    pg.screenshot(path=SH + 'net-table-meet.png', full_page=True)
    # день 1: выставление и голосование с телефонов
    ev("(t) => { const { g, idx } = dayCtx(); mutG(x => { x.phases[idx].speeches = { [x.players[3].pid]: { nom: t } }; const items = dayItems(x, idx, L.compute(x, gs(x))); x.phases[idx].pos = items.findIndex(i => i.k === 'vote'); }); }", order[1])
    check(wait(players[3], "() => RM.pub && RM.pub.vote && RM.pub.vote.round === 'r1'", 8), 'голосование открылось на телефонах')
    for q in players[2:5]: wait(q, "() => RM.pub && RM.pub.vote", 8); q.evaluate("(c) => ACT.rVote({ v: c })", order[1])
    check(wait(pg, f"() => (autoLast(game()).vote.r1 || {{}})['{order[1]}'] === 3", 8), 'голоса с телефонов дошли до стола')
    check(wait(players[0], f"() => RM.pub.vote && (RM.pub.vote.picks['{order[3]}'] || []).includes('{order[1]}')", 8), 'другие игроки видят, кто как голосовал')
    players[0].screenshot(path=SH + 'net-player-vote.png', full_page=True)
    ev("() => { ACT.voteNext({ v: 'r1done' }); ACT.voteConfirm(); }"); pg.wait_for_timeout(200)
    check(ev(f"() => L.compute(game(), gs(game())).S.deaths['{order[1]}'].cause") == 'vote', 'изгнан по голосам с телефонов')
    # ночь 1: ходы с телефонов
    ev("() => ACT.goNight()"); pg.wait_for_timeout(200)
    check(wait(players[1], "() => RM.out && RM.out.night && RM.out.night.maf", 8), 'мафия получила ночной ход')
    players[1].evaluate("(t) => { ACT.aIn({ k: 'maf', v: t }); ACT.aIn({ k: 'done' }); }", order[4])
    wait(players[2], "() => RM.out && RM.out.night && RM.out.night.steps.length", 8)
    players[2].evaluate("(t) => { ACT.aIn({ k: 'step', s: 'checker', f: 't', v: t }); ACT.aIn({ k: 'done' }); }", order[2])
    players[2].screenshot(path=SH + 'net-sheriff-night.png', full_page=True)
    for q in (players[3], players[4]):
        wait(q, "() => RM.out && RM.out.night", 8); q.evaluate("(t) => { ACT.aIn({ k: 'sus', v: t }); ACT.aIn({ k: 'done' }); }", order[2])
    pg.screenshot(path=SH + 'net-table-night.png', full_page=True)
    ev("() => ACT.aIn({ k: 'sus', v: autoOrder(game())[2] })"); ev("() => ACT.aIn({ k: 'done' })")
    check(wait(pg, "() => autoLast(game()).stage === 'report'", 8), 'утро наступило, когда сходили все')
    check(ev(f"() => L.compute(game(), gs(game())).S.deaths['{order[4]}'].cause") == 'mafia', 'выстрел мафии с телефона')
    check(wait(players[2], "() => (RM.out.results || []).some(t => /Мафия/.test(t))", 8), 'Шериф узнал результат утром')
    check(wait(players[0], f"() => RM.pub.morning.length === 1", 8), 'игроки видят, кто погиб ночью')
    players[2].screenshot(path=SH + 'net-sheriff-morning.png', full_page=True)
    # итог
    ev("() => { ACT.finishSheet({ v: 'civ' }); ACT.finDo(); }"); pg.wait_for_timeout(300)
    check(wait(players[0], "() => RM.pub.status === 'finished' && RM.pub.seats.every(s => s.role)", 8), 'после конца партии игроки видят роли')
    players[0].screenshot(path=SH + 'net-player-end.png', full_page=True)
    b.close()
srv.shutdown()
print('\n'.join(res)); print('ERRORS:', len(errs)); [print(' -', e) for e in errs[:12]]
sys.exit(1 if errs or any(r.startswith('FAIL') for r in res) else 0)
