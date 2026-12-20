// Меню: список разделов; каждый раздел открывается внутри той же шторки со стрелкой «назад».
import React, { useEffect, useState } from 'react';
import { View, Platform, Share } from 'react-native';
import Animated, { FadeIn, FadeInRight, FadeInLeft } from 'react-native-reanimated';
import * as Clipboard from 'expo-clipboard';
import { colors, P, ACCENTS, setTheme, setAccent } from '../ui/theme';
import { T, Icon, Press, Btn, IconBtn, Muted, Sec, Row, Input, NumInput, TimeInput, Switch, Seg, Line, LRow, NavRow, Chip, Dot, PR, Stat, ProTag } from '../ui/kit';
import { Sheet, DHead } from '../ui/Sheet';
import { openDlg, closeDlg, setDlgProps } from '../ui/nav';
import { ask, promptText } from './Ask';
import { S, type, nm, sh, parse, pad, nf, r2, fmt, typeNet, dayHours, alpha, hist, undo, toast, APP_VERSION, save } from '../core/store';
import { tr, LANGS, LANG, LOC } from '../core/i18n';
import { V, monthKey, monthLabel } from '../core/view';
import { H, setHolOn, holCountry, regionName, COUNTRY } from '../core/holidays';
import { isBrig, brigHides, goalState, goalUnit, goalAutoKeys, goalReset, setGoal, applyPlan, tplList, tplLabel, wdNames, toggleBusyWd } from '../core/brigade';
import { monthStatsData, balStat, analysisText, generate, getRem, setRem, buildIcs, RL } from '../core/shifts';
import { payOn, fx } from '../core/pay';
import { paidOn, PAID, aiaOn, premiumOn, SUB, subPriceText, subUntilText } from '../core/sub';
import { A, profName } from '../core/account';
import { F, setShow, delFriend, renameFriend, unpackShare, addFriend, shareNick, shareLink, liveLink, liveEnable, liveDisable, liveRefresh, frCompare, setMe } from '../core/friends';
import { monthStat, findDays } from '../core/stats';
import { clearMonth, confirmAuto, clearAuto, importData, setQuota } from '../core/cats';
import { saveFile, pickTextFile } from '../core/files';
import { notifPerm, notifSync } from '../core/notify';
import { AccountPage } from './Account';
import { LookPage } from './Look';
import { Legal } from './Account';
import { Avatar } from '../screens/Avatar';

const NAV = [
  ['acc', 'user', () => tr('accTitle'), () => A.acct ? (profName() || A.acct.email.split('@')[0]) : ''],
  ['cats', 'list', () => tr('categories'), () => String(S.types.length)],
  ['auto', 'sparkles', () => tr('auto'), () => ''],
  ['bal', 'umbrella', () => tr('navBal'), () => '', () => !isBrig()],
  ['goal', 'target', () => tr('goalTitle'), () => { const s = goalState(monthKey()); return s && !s.nopay ? (s.left > 0 ? nf(Math.round(s.left * 10) / 10) + ' ' + goalUnit(s.u) : '✓') : '' }, isBrig],
  ['stats', 'chart', () => tr('stTitle'), () => ''],
  ['find', 'search', () => tr('fdTitle'), () => ''],
  ['friends', 'users', () => tr('frTitle'), () => F.list.length ? String(F.list.length) : ''],
  ['hol', 'flag', () => tr('holTitle'), () => H.on ? (holCountry() ? regionName(holCountry()) : tr('navOn')) : tr('navOff')],
  ['pay', 'wallet', () => tr('payTitle'), () => ''],
  ['rem', 'bell', () => tr('remTitle'), () => getRem().on ? tr('navOn') : tr('navOff')],
  ['look', 'drop', () => tr('lookTitle'), () => LANG.toUpperCase()],
  ['data', 'db', () => tr('data'), () => 'v' + APP_VERSION],
  ['help', 'help', () => tr('helpBtn'), () => ''],
];
export const subBanner = () => {
  const c = colors();
  return <Press onPress={() => openDlg('sub')} scale={.98} style={{ flexDirection: 'row', alignItems: 'center', gap: 12, padding: 12, borderRadius: 22, backgroundColor: c.accentSoft, borderWidth: 1, borderColor: c.accent, marginTop: 14 }}>
    <View style={{ width: 38, height: 38, borderRadius: 19, backgroundColor: c.accent, alignItems: 'center', justifyContent: 'center' }}><Icon n="sparkles" size={20} color="#fff" /></View>
    <View style={{ flex: 1 }}><T w="b">{tr('subOpen')}</T>{subPriceText() ? <Muted size={12}>{subPriceText()}</Muted> : null}</View>
    <Icon n="chevR" size={16} color={c.accent} />
  </Press>;
};

export function MenuSheet({ d }) {
  const c = colors();
  const [page, setPageV] = useState(d.props.page || null), [dir, setDir] = useState(0);
  useEffect(() => { setPageV(d.props.page || null) }, [d.v]);
  const go = p => {
    if (p === 'pay') { closeDlg('menu'); setTimeout(() => openDlg('pay'), 200); return }
    if (p === 'help') { closeDlg('menu'); setTimeout(() => openDlg('help', { first: false }), 200); return }
    if (p && PAID.has(p) && !paidOn()) { openDlg('sub'); return }
    setDir(p ? 1 : -1); setPageV(p);
  };
  let pg = page && (page !== 'goal' || isBrig()) && (page !== 'bal' || !isBrig()) && !(PAID.has(page) && !paidOn()) ? page : null;
  const free = !paidOn();
  let body;
  if (!pg) {
    const st = monthStatsData(monthKey());
    body = <View>
      <DHead title={tr('menu')} />
      <Btn icon="undo" title={tr('undoBtn')} onPress={() => undo()} disabled={!hist.length} />
      <Sec title={tr('summary', { m: monthLabel(V.cur) })}>
        <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 8 }}>
          <Stat big v={st.total} l={tr('totalHours')} />
          {S.types.filter(t => t.overlay && st.over[t.id]).map(t => { const p = st.per[t.id] || {}; return <Stat key={t.id} color={t.color} v={r2(st.over[t.id])} l={`${nm(t)}, ${tr('h')}`} sub={['d', 'n'].filter(k => p[k]).map(k => `${k === 'd' ? '☀' : '☾'} ${r2(p[k])}`).join(' · ')} /> })}
          {S.types.filter(t => st.cnt[t.id]).map(t => <Stat key={t.id} color={t.color} v={st.cnt[t.id]} l={nm(t)} />)}
        </View>
      </Sec>
      {free ? subBanner() : null}
      <View style={{ gap: 6, marginTop: 18 }}>
        {NAV.filter(n => !n[4] || n[4]()).map(([k, ic, l, h]) => { const lock = free && PAID.has(k); return <NavRow key={k} icon={ic} label={l()} hint={lock ? '' : h()} lock={lock} onPress={() => go(k)} /> })}
      </View>
    </View>;
  } else {
    const title = NAV.find(n => n[0] === pg)[2]();
    const back = () => { if (pg === 'friends' && d.props.fr) { setDlgProps('menu', { fr: null }); return } go(null) };
    body = <View>
      <DHead title={title} onBack={back} />
      {pg === 'acc' ? <AccountPage /> : pg === 'cats' ? <CatsPage /> : pg === 'auto' ? <AutoPage /> : pg === 'bal' ? <BalPage /> : pg === 'goal' ? <GoalPage />
        : pg === 'stats' ? <StatsPage /> : pg === 'find' ? <FindPage /> : pg === 'friends' ? <FriendsPage d={d} /> : pg === 'hol' ? <HolPage /> : pg === 'rem' ? <RemPage />
        : pg === 'look' ? <LookPage first /> : pg === 'data' ? <DataPage /> : null}
    </View>;
  }
  return <Sheet d={d} full>
    <Animated.View key={pg || 'main'} entering={dir > 0 ? FadeInRight.duration(200) : dir < 0 ? FadeInLeft.duration(200) : undefined}>{body}</Animated.View>
  </Sheet>;
}

/* ---------- категории ---------- */
function CatsPage() {
  const c = colors();
  return <View style={{ gap: 6 }}>
    {S.types.filter(t => !brigHides(t)).map(t => <Press key={t.id} onPress={() => openDlg('type', { id: t.id })} scale={.98} style={{ flexDirection: 'row', alignItems: 'center', gap: 10, paddingHorizontal: 12, paddingVertical: 8, borderRadius: 20, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }}>
      <Dot color={t.color} label={sh(t)} /><T style={{ flex: 1 }} lines={1}>{nm(t)}</T>
      <Muted>{t.overlay ? tr('overlayTag') : (t.start && t.end ? t.start + '–' + t.end + ' · ' : '') + typeNet(t) + ' ' + tr('h')}</Muted><Icon n="chevR" size={16} color={c.muted} />
    </Press>)}
    <Btn kind="primary" title={tr('addCat')} onPress={() => openDlg('type', { id: null })} style={{ marginTop: 6 }} />
  </View>;
}

/* ---------- автопланирование ---------- */
function AutoPage() {
  const [m, setM] = useState(3);
  return <View>
    <Muted style={{ marginBottom: 10 }}>{analysisText()}</Muted>
    <Row><T>{tr('autoOn')}</T><NumInput value={m} onCommit={v => setM(Math.max(1, Math.min(12, Math.round(+v || 3))))} style={{ width: 64 }} /><T>{tr('months')}</T>
      <Btn kind="primary" title={tr('build')} onPress={() => { if (generate(m)) closeDlg('menu'); else ask(tr('cantDetect'), { ok: 'OK' }) }} /></Row>
    <Row style={{ marginTop: 8 }}><Btn title={tr('confirmAuto')} onPress={confirmAuto} /><Btn kind="ghost" title={tr('clearAuto')} onPress={clearAuto} /></Row>
    <Muted style={{ marginTop: 8 }}>{tr('autoHint')}</Muted>
  </View>;
}

/* ---------- отпуск и Paragraf: лимиты за год ---------- */
function BalPage() {
  const c = colors(), y = V.cur.getFullYear(), list = S.types.filter(t => !t.overlay && (t.key === 'v' || t.key === 'pg'));
  let noLimit = false;
  return <View>
    <Muted style={{ marginBottom: 8 }}>{tr('balTitle', { y })}</Muted>
    {list.map(t => {
      const { days, hrs, q } = balStat(t, y), left = q - days; if (!q) noLimit = true;
      return <View key={t.id} style={{ backgroundColor: c.bg2, borderRadius: 20, paddingHorizontal: 12, paddingVertical: 10, marginBottom: 8 }}>
        <Row wrap={false} style={{ marginBottom: 8 }}><Dot color={t.color} label={sh(t)} /><T w="s" style={{ flex: 1 }}>{nm(t)}</T>
          <Muted>{tr('limit')}</Muted><NumInput value={q || ''} placeholder="—" onCommit={v => setQuota(t.id, v)} style={{ width: 64 }} /><Muted>{tr('daysShort')}</Muted></Row>
        <View style={{ height: 6, borderRadius: 3, backgroundColor: alpha(c.muted, .25), overflow: 'hidden', marginBottom: 6 }}><View style={{ height: '100%', width: `${q ? Math.min(100, days / q * 100) : 0}%`, backgroundColor: t.color, borderRadius: 3 }} /></View>
        <Muted>{tr('marked')}: <T w="b" size={13}>{days}</T> {tr('daysShort')}{hrs ? ` · ${nf(hrs)} ${tr('h')}` : ''}{q ? <T size={13} muted> · {tr('left')}: <T w="b" size={13} color={left < 0 ? c.red : c.text}>{left}</T></T> : null}</Muted>
      </View>;
    })}
    {noLimit ? <Muted>{tr('limitHint')}</Muted> : null}
  </View>;
}

/* ---------- цель на месяц (бригадник) ---------- */
function GoalPage() {
  const c = colors(), g = S.goal || { u: 'h', v: 0 }, ym = monthKey(), s = goalState(ym), e = g.u === 'e';
  const pct = x => Math.min(100, x / s.target * 100);
  const bw = S.busyWd || [];
  return <View>
    <Muted style={{ marginBottom: 10 }}>{tr('goalHint')} {tr('goalRule')}</Muted>
    <Sec title={tr('goalSet')} first>
      <Seg value={e ? 'e' : 'h'} onChange={u => setGoal({ u })} options={[['h', tr('goalUnitH')], ['e', tr('goalUnitE')]]} />
      <Row wrap={false} style={{ marginTop: 8 }}><NumInput value={g.v || ''} placeholder={e ? '600' : '84'} onCommit={v => setGoal({ v: Math.max(0, +v || 0) })} style={{ flex: 1 }} /><Muted>{goalUnit(g.u)}</Muted></Row>
      {g.v > 0 || goalAutoKeys(ym).length ? <Btn kind="ghost" icon="undo" title={tr('goalReset')} textStyle={{ color: c.danger }} style={{ marginTop: 10 }} onPress={async () => { if (await ask(tr('goalResetQ', { m: monthLabel(V.cur) }), { danger: true, ok: tr('goalReset') })) goalReset(ym) }} /> : null}
    </Sec>
    {s && s.nopay ? <Muted style={{ marginTop: 10 }}>{tr('goalNoPay')}</Muted> : s ? <View>
      <Sec title={monthLabel(V.cur)}>
        <View style={{ backgroundColor: c.bg2, borderRadius: 20, padding: 12 }}>
          <View style={{ height: 10, borderRadius: 5, backgroundColor: alpha(c.muted, .25), overflow: 'hidden', flexDirection: 'row', marginBottom: 8 }}>
            <View style={{ width: `${pct(s.wk)}%`, backgroundColor: c.accent }} /><View style={{ width: `${Math.min(100 - pct(s.wk), pct(s.pl))}%`, backgroundColor: c.accentSoft }} /></View>
          <Muted>{tr('goalWk')}: <T w="b" size={13}>{nf(s.wk)}</T> · {tr('goalPl')}: <T w="b" size={13}>{nf(s.pl)}</T> · {tr('goalLeft')}: <T w="b" size={13}>{nf(s.left)}</T> {tr('goalOf', { t: nf(s.target) + ' ' + goalUnit(s.u) })}</Muted>
        </View>
      </Sec>
      {s.left > 0 ? <Sec title={tr('goalPlanTitle')}>
        <Muted>{tr('goalNeed', { h: nf(s.needH) })} · {tr('goalFree', { n: s.free })}</Muted>
        {s.vars.filter(v => v.fit).length ? <View style={{ gap: 6, marginTop: 6 }}>
          {s.vars.filter(v => v.fit).map(v => <LRow key={v.i} check={false} code={String(v.cnt)} title={`${v.cnt} × ${tplLabel(tplList()[v.i])}`} sub={`${nf(v.len)} ${tr('h')}`} onPress={() => applyPlan(ym, v.i)} right={<Icon n="chevR" size={16} color={c.muted} />} />)}
          <Muted>{tr('goalPlanHint')}</Muted></View> : <Muted style={{ marginTop: 6 }}>{tr('goalNoDays')}</Muted>}
      </Sec> : null}
    </View> : null}
    <Sec title={tr('goalBusyWd')}>
      <Row gap={6}>{wdNames().map(([dd, n]) => <Chip key={dd} label={n} on={bw.includes(dd)} onPress={() => toggleBusyWd(dd)} />)}</Row>
      <Muted style={{ marginTop: 8 }}>{tr('goalBusyWdHint')}</Muted>
    </Sec>
  </View>;
}

/* ---------- статистика ---------- */
const monthName = d => d.toLocaleDateString(LOC[LANG], { month: 'short' }).replace('.', '');
function StatsPage() {
  const c = colors(), pay = payOn();
  const [tab, setTab] = useState('months'), [mode, setMode] = useState('h'), [y, setY] = useState(V.cur.getFullYear());
  const money = pay && mode === 'm';
  let body;
  if (tab === 'months') {
    const ms = []; for (let i = 5; i >= 0; i--) { const dd = new Date(V.cur.getFullYear(), V.cur.getMonth() - i, 1); ms.push({ d: dd, s: monthStat(`${dd.getFullYear()}-${pad(dd.getMonth() + 1)}`) }) }
    const val = m => money ? (m.s.C ? m.s.C.net : 0) : m.s.h, fv = v => money ? Math.round(v) + ' €' : nf(v);
    const mx = Math.max(1, ...ms.map(val)), a = ms[5], p = ms[4], dv = r2(val(a) - val(p)), pct = val(p) ? Math.round(dv / val(p) * 100) : null, sg = dv > 0 ? '+' : dv < 0 ? '−' : '';
    const rows = [[tr('stHours'), x => nf(x.h)], [tr('stShifts'), x => x.s]];
    if (!isBrig()) rows.push([tr('stOt'), x => nf(x.ot)], [tr('stVac'), x => x.v], [tr('stPg'), x => x.pg], [tr('stSick'), x => x.sk]);
    if (pay) rows.push([tr('stNet'), x => x.C ? fx(x.C.net) + ' €' : '—']);
    body = <View>
      {pay ? <Seg value={mode} onChange={setMode} options={[['h', tr('stHours')], ['m', tr('stMoney')]]} style={{ marginBottom: 4 }} /> : null}
      <View style={{ flexDirection: 'row', alignItems: 'flex-end', gap: 8, height: 170, marginVertical: 12 }}>
        {ms.map((m, i) => <View key={i} style={{ flex: 1, height: '100%', alignItems: 'center', justifyContent: 'flex-end', gap: 4 }}>
          <T w="s" size={11} lines={1}>{fv(val(m))}</T>
          <View style={{ width: '100%', maxWidth: 44, height: Math.max(3, 132 * val(m) / mx), borderTopLeftRadius: 14, borderTopRightRadius: 14, borderBottomLeftRadius: 6, borderBottomRightRadius: 6, backgroundColor: i === 5 ? c.accent : c.accentSoft }} />
          <Muted size={11} style={{ textTransform: 'capitalize' }}>{monthName(m.d)}</Muted>
        </View>)}
      </View>
      <Muted center>{tr('stVs')}: <T w="b" size={13} color={dv < 0 ? c.red : dv > 0 ? '#16a34a' : c.text}>{sg}{fv(Math.abs(dv))}{money ? '' : ' ' + tr('h')}{pct !== null ? ` (${sg}${Math.abs(pct)} %)` : ''}</T></Muted>
      <Sec>
        <View style={{ flexDirection: 'row', marginBottom: 4 }}><View style={{ flex: 1 }} /><Muted style={{ width: 80, textAlign: 'right', textTransform: 'capitalize' }}>{monthName(p.d)}</Muted><Muted style={{ width: 80, textAlign: 'right', textTransform: 'capitalize' }}>{monthName(a.d)}</Muted></View>
        {rows.map(([l, f]) => <View key={l} style={{ flexDirection: 'row', paddingVertical: 4 }}><T size={14} style={{ flex: 1 }}>{l}</T><T size={14} style={{ width: 80, textAlign: 'right' }}>{f(p.s)}</T><T size={14} style={{ width: 80, textAlign: 'right' }}>{f(a.s)}</T></View>)}
      </Sec>
      <Muted style={{ marginTop: 10 }}>{tr('stPlanNote')}</Muted>
    </View>;
  } else {
    const Tt = { h: 0, s: 0, ot: 0, v: 0, pg: 0, sk: 0, gross: 0, con: 0, tax: 0, net: 0 }, list = [];
    for (let m = 1; m <= 12; m++) { const s = monthStat(`${y}-${pad(m)}`); Tt.h += s.h; Tt.s += s.s; Tt.ot += s.ot; Tt.v += s.v; Tt.pg += s.pg; Tt.sk += s.sk; if (s.C) { Tt.gross += s.C.gross; Tt.con += s.C.cTot; Tt.tax += s.C.tax; Tt.net += s.C.net } list.push([m, s]) }
    body = <View>
      <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between', marginBottom: 10 }}><IconBtn n="chevL" onPress={() => setY(y - 1)} /><T w="s">{y}</T><IconBtn n="chevR" onPress={() => setY(y + 1)} /></View>
      {pay ? <View style={{ backgroundColor: c.accentSoft, borderRadius: 24, paddingHorizontal: 18, paddingVertical: 14, marginBottom: 12 }}><Muted size={12}>{tr('stNetYear')}</Muted><T w="b" size={32}>≈ {fx(Tt.net)} €</T></View> : null}
      <PR l={tr('stHours')} v={nf(Tt.h) + ' ' + tr('h')} /><PR l={tr('stShifts')} v={Tt.s} />
      {!isBrig() ? <View><PR l={tr('stOt')} v={nf(Tt.ot) + ' ' + tr('h')} /><PR l={tr('stVac')} v={Tt.v + ' ' + tr('daysShort')} /><PR l={tr('stPg')} v={Tt.pg + ' ' + tr('daysShort')} /><PR l={tr('stSick')} v={Tt.sk + ' ' + tr('daysShort')} /></View> : null}
      {pay ? <View><PR tot l={tr('stGross')} v={fx(Tt.gross) + ' €'} /><PR neg l={'− ' + tr('stCon')} v={fx(Tt.con) + ' €'} /><PR neg l={'− ' + tr('stTax')} v={fx(Tt.tax) + ' €'} /><PR tot l={tr('stNet')} v={fx(Tt.net) + ' €'} /></View> : null}
      <Sec title={tr('stByMonth')}>{list.filter(([, s]) => s.h || s.v || s.pg || s.sk).map(([m, s]) => <PR key={m} l={monthName(new Date(y, m - 1, 1))} v={`${nf(s.h)} ${tr('h')}${s.C ? ` · ${fx(s.C.net)} €` : ''}`} />)}</Sec>
      <Muted style={{ marginTop: 10 }}>{tr('stPlanNote')}{pay ? ' ' + tr('stNoPay') : ''}</Muted>
    </View>;
  }
  return <View><Seg value={tab} onChange={setTab} options={[['months', tr('stMonths')], ['year', tr('stYear')]]} style={{ marginBottom: 12 }} />{body}</View>;
}

/* ---------- поиск ---------- */
function FindPage() {
  const c = colors();
  const [q, setQ] = useState(''), [sel, setSel] = useState(new Set());
  const r = findDays(q, sel);
  const goDay = k => { closeDlg('menu'); const p = parse(k); V.cur = new Date(p.getFullYear(), p.getMonth(), 1); V.view = 'month'; save(); setTimeout(() => openDlg('cat', { k }), 320) };
  return <View>
    <Input value={q} onChangeText={setQ} placeholder={tr('fdPh')} />
    <Row gap={6} style={{ marginTop: 10 }}>{S.types.map(t => <Chip key={t.id} dot={t.color} label={nm(t)} on={sel.has(t.id)} onPress={() => { const s = new Set(sel); s.has(t.id) ? s.delete(t.id) : s.add(t.id); setSel(s) }} />)}</Row>
    {!r.keys.length ? <Muted style={{ marginTop: 12 }}>{tr(q || sel.size ? 'fdEmpty' : 'fdHint')}</Muted> : <View>
      <Muted style={{ marginTop: 12, marginHorizontal: 2 }}>{tr('fdCount', { n: r.keys.length, h: nf(r.hrs) })}</Muted>
      {r.keys.slice(0, 150).map(k => {
        const e = S.days[k], t0 = e.t && type(e.t), t = t0 && !t0.overlay ? t0 : null, hh = t ? dayHours(e, t) : 0;
        return <Press key={k} onPress={() => goDay(k)} scale={.98} style={{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingHorizontal: 12, paddingVertical: 8, borderRadius: 20, marginTop: 6, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }}>
          <Dot color={t ? t.color : c.muted} label={t ? sh(t) : '•'} />
          <View style={{ flex: 1 }}><T w="s" size={14}>{parse(k).toLocaleDateString(LOC[LANG], { weekday: 'short', day: 'numeric', month: 'short', year: 'numeric' })}</T>{e.note ? <Muted size={12} lines={1}>{e.note}</Muted> : t ? <Muted size={12}>{nm(t)}</Muted> : null}</View>
          <Muted>{hh ? nf(hh) + ' ' + tr('h') : ''}</Muted>
        </Press>;
      })}
    </View>}
  </View>;
}

/* ---------- друзья ---------- */
function FriendsPage({ d }) {
  const c = colors(), frOpen = d.props.fr;
  const [me, setMeV] = useState(F.me), [paste, setPaste] = useState(''), [link, setLink] = useState(''), [flt, setFlt] = useState('free'), [busy, setBusy] = useState(false);
  useEffect(() => { liveRefresh() }, []);
  const needNick = () => { if (shareNick()) return false; toast(tr('frNeedNick', { f: tr('frMyName') }), false, 6000); return true };
  const shareText = async url => {
    try { await Share.share(Platform.OS === 'ios' ? { url, message: tr('frShareTxt', { n: F.me || '' }) } : { message: tr('frShareTxt', { n: F.me || '' }) + '\n' + url }) }
    catch { try { await Clipboard.setStringAsync(url); toast(tr('frCopied'), false) } catch {} }
  };
  if (frOpen) {
    const f = F.list.find(x => x.id === frOpen);
    if (f) {
      const r = frCompare(f), shown = flt === 'all' ? r.list : r.list.filter(x => x.kind === flt);
      const chip = (t, col) => <View style={{ minWidth: 28, height: 28, borderRadius: 14, paddingHorizontal: 6, backgroundColor: col, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={12} color="#fff">{t}</T></View>;
      return <View>
        <Muted style={{ marginBottom: 10 }}>{tr('frVs', { n: f.n })}</Muted>
        <View style={{ flexDirection: 'row', gap: 8 }}><Stat v={r.free} l={tr('frSumFree')} /><Stat v={r.work} l={tr('frSumWork')} /></View>
        <Seg value={flt} onChange={setFlt} options={[['free', tr('frTogFree')], ['work', tr('frTogWork')], ['all', tr('frTogAll')]]} style={{ marginTop: 12, marginBottom: 4 }} />
        {shown.length ? shown.map(x => <View key={x.k} style={{ flexDirection: 'row', alignItems: 'center', gap: 10, paddingVertical: 8, paddingHorizontal: 4, borderBottomWidth: 1, borderBottomColor: c.line }}>
          <T size={14} style={{ flex: 1, textTransform: 'capitalize' }}>{parse(x.k).toLocaleDateString(LOC[LANG], { weekday: 'short', day: 'numeric', month: 'short' })}</T>
          <Row gap={6} wrap={false}>{x.mine ? chip(sh(x.mine), x.mine.color) : <Muted>—</Muted>}{chip(x.ft.s || '•', x.ft.c)}</Row>
          <T style={{ width: 22, textAlign: 'center' }}>{x.kind === 'free' ? '🎉' : x.kind === 'work' ? '🤝' : ''}</T>
        </View>) : <Muted style={{ marginTop: 12 }}>{tr('frNoMatch')}</Muted>}
      </View>;
    }
  }
  return <View>
    <Muted>{tr('frHint')}</Muted>
    <Sec title={tr('frMine')}>
      <T w="s" size={12} muted style={{ marginBottom: 4 }}>{tr('frMyName')}</T>
      <Input value={me} onChangeText={setMeV} onEndEditing={() => setMe(me.trim())} onBlur={() => setMe(me.trim())} maxLength={24} placeholder={profName() || tr('frMyNamePh')} />
      <Btn kind="primary" icon="link" title={tr('frShare')} style={{ marginTop: 10 }} onPress={() => {
        if (needNick()) return;
        const url = shareLink(); setLink(url); shareText(url);
      }} />
      {link ? <Press onPress={async () => { await Clipboard.setStringAsync(link); toast(tr('frCopied'), false) }} style={{ marginTop: 10, padding: 10, borderRadius: 14, backgroundColor: c.bg2 }}><Muted size={12} lines={3}>{link}</Muted></Press> : null}
      {aiaOn() && A.acct ? <View>
        <View style={{ flexDirection: 'row', alignItems: 'center', gap: 12, marginTop: 12 }}>
          <View style={{ flex: 1 }}><T>{tr('frLive')}</T><Muted>{tr('frLiveHint')}</Muted></View>
          <Switch value={!!F.live} disabled={busy} onChange={async on => {
            if (on && needNick()) return;
            if (on && !paidOn()) { openDlg('sub'); return }
            setBusy(true);
            try { on ? await liveEnable() : await liveDisable() } catch (e) { toast(tr('frLiveErr', { m: e.code || '?' }), false, 6000) }
            setBusy(false);
          }} />
        </View>
        {F.live ? <Animated.View entering={FadeIn}>
          <Btn kind="primary" icon="share" title={tr('frLiveCopy')} style={{ marginTop: 10 }} onPress={() => shareText(liveLink(F.live.code))} />
          <Muted size={12} style={{ marginTop: 6 }}>{liveLink(F.live.code)}</Muted>
        </Animated.View> : null}
      </View> : null}
    </Sec>
    <Sec title={tr('frList')}>
      {F.list.length ? F.list.map(f => <View key={f.id} style={{ backgroundColor: c.bg2, borderRadius: 20, paddingHorizontal: 12, paddingVertical: 10, marginBottom: 8 }}>
        <Row wrap={false} style={{ marginBottom: 6 }}>
          <Dot color={c.accent} label={([...f.n][0] || '?').toUpperCase()} />
          <T w="s" style={{ flex: 1 }} lines={1}>{f.n}</T>
          {f.live ? <ProTag text={f.gone ? tr('frGone') : tr('frLiveTag')} /> : null}
          <Switch value={F.show === f.id} onChange={v => setShow(v ? f.id : '')} />
        </Row>
        <Muted>{tr('frShowCal')}</Muted>
        <Row style={{ marginTop: 8 }} gap={6}>
          <Btn small kind="primary" icon="calendar" title={tr('frCal')} onPress={() => openDlg('frcal', { id: f.id })} />
          <Btn small title={tr('frCompare')} onPress={() => setDlgProps('menu', { fr: f.id })} />
          <Btn small kind="ghost" icon="edit" title={tr('frRenameBtn')} onPress={async () => { const n = await promptText(tr('frRename'), f.n, { max: 24 }); if (n != null) renameFriend(f.id, n) }} />
          <Btn small kind="ghost" title={tr('frDel')} textStyle={{ color: c.danger }} onPress={async () => { if (await ask(tr('frDelQ', { n: f.n }), { danger: true, ok: tr('frDel') })) delFriend(f.id) }} />
        </Row>
      </View>) : <Muted>{tr('frNone')}</Muted>}
      <Row wrap={false} style={{ marginTop: 8 }}>
        <Input value={paste} onChangeText={setPaste} placeholder={tr('frPastePh')} style={{ flex: 1 }} autoCapitalize="none" />
        <IconBtn n="copy" onPress={async () => { const t = await Clipboard.getStringAsync(); if (t) setPaste(t) }} />
        <Btn title={tr('frAdd')} onPress={() => unpackShare(paste).then(o => { const f = addFriend(o); setPaste(''); toast(tr('frAdded', { n: f.n }), false) }).catch(() => toast(tr('frBad'), false))} />
      </Row>
    </Sec>
  </View>;
}

/* ---------- праздники ---------- */
function HolPage() {
  const c = colors(), ch = H.c === 'none' ? ['ban', tr('holOff')] : H.c === 'auto' ? ['globe', tr('holAuto') + (COUNTRY[LANG] ? ` (${regionName(COUNTRY[LANG])})` : '')] : [null, regionName(H.c)];
  return <View>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 12 }}><T style={{ flex: 1 }}>{tr('holShow')}</T><Switch value={H.on} onChange={v => { setHolOn(v); save() }} /></View>
    <Sec title={tr('holCountry')}>
      <LRow check={false} codeEl={ch[0] ? <Icon n={ch[0]} size={18} color={c.accent} /> : null} code={H.c} title={ch[1]} onPress={() => openDlg('country')} right={<Icon n="chevR" size={16} color={c.muted} />} />
    </Sec>
    <Muted style={{ marginTop: 6 }}>{H.on && !holCountry() ? tr('holPick') + ' ' : ''}{tr('holHint')}</Muted>
  </View>;
}

/* ---------- напоминания: родные уведомления телефона ---------- */
function RemPage() {
  const c = colors(), R = getRem();
  const [perm, setPerm] = useState('');
  useEffect(() => { notifPerm(false).then(setPerm) }, []);
  const set = p => { setRem(p); try { localStorage.removeItem(RL) } catch {} save(); notifSync() };
  const native = Platform.OS !== 'web';
  return <View>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 12 }}>
      <View style={{ flex: 1 }}><T>{tr('remShifts')}</T><Muted>{native ? tr('pushHint') : tr('remShiftsHint')}</Muted></View>
      <Switch value={R.on} onChange={async v => { set({ on: v }); if (v && native) setPerm(await notifPerm(true)) }} />
    </View>
    <Row style={{ marginTop: 10 }}><T>{tr('remTime')}</T><TimeInput value={R.time} onChange={v => { if (v) set({ time: v }) }} /></Row>
    {native ? (perm === 'granted' ? <Muted style={{ marginTop: 10 }}>✓ {tr('remPermOn')}</Muted>
      : perm === 'denied' ? <Muted style={{ marginTop: 10 }}>{tr('remPermDenied')}</Muted>
      : <Btn icon="bell" title={tr('remPerm')} style={{ marginTop: 10 }} onPress={async () => { setPerm(await notifPerm(true)); notifSync() }} />) : null}
    <Btn icon="calendar" title={tr('remIcs')} style={{ marginTop: 10 }} onPress={async () => { const ics = buildIcs(); if (!ics) { toast(tr('icsEmpty'), false); return } await saveFile(`shifts-${fmt(new Date())}.ics`, ics, 'text/calendar') }} />
    <Muted style={{ marginTop: 8 }}>{tr('remIcsHint')}</Muted>
    <Muted style={{ marginTop: 6 }}>{tr('remNote')}</Muted>
  </View>;
}

/* ---------- данные: копия, импорт, очистка месяца ---------- */
function DataPage() {
  const c = colors(), ym = monthKey(), has = Object.keys(S.days).some(k => k.startsWith(ym));
  return <View>
    <Row>
      <Btn title={tr('export')} icon="download" onPress={() => saveFile(`shifts-${fmt(new Date())}.json`, JSON.stringify(S, null, 1), 'application/json')} />
      <Btn title={tr('import')} onPress={async () => { const t = await pickTextFile(); if (t == null) return; if (!importData(t)) ask(tr('badFile'), { ok: 'OK' }) }} />
    </Row>
    <Muted style={{ marginTop: 8 }}>{tr(A.acct ? 'accDataNote' : 'localNote')}</Muted>
    <Muted style={{ marginTop: 12 }}>{tr('version')} {APP_VERSION}</Muted>
    <Sec title={tr('legalTitle')}><Legal /></Sec>
    <Sec title={tr('clearSec')}>
      <Btn kind="danger" icon="trash" title={tr('clearMonthBtn', { m: monthLabel(V.cur) })} disabled={!has} onPress={async () => { if (await ask(tr('confirmClear', { m: monthLabel(V.cur) }), { danger: true, ok: tr('delete') })) clearMonth(ym) }} />
      <Muted style={{ marginTop: 8 }}>{tr('clearHint')}</Muted>
    </Sec>
  </View>;
}
