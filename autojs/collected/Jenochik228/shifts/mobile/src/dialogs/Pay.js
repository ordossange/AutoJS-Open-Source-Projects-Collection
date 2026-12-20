// Окно «Зарплата»: мастер (режим → ставка), расчёт месяца, сверка с листом, настройка по фото листов (нейросеть на сервере), все настройки.
import React, { useEffect, useState } from 'react';
import { View, Image } from 'react-native';
import Animated, { FadeIn, FadeInDown, LinearTransition } from 'react-native-reanimated';
import * as ImagePicker from 'expo-image-picker';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, IconBtn, Muted, Sec, Row, Input, NumInput, Seg, Line, Check, PR, Field, Tip, TipBox } from '../ui/kit';
import { Sheet, DHead } from '../ui/Sheet';
import { openDlg, closeDlg, setDlgProps } from '../ui/nav';
import { S, fmt, nf, r2, snap, save, done, toast, bump } from '../core/store';
import { tr, LANG } from '../core/i18n';
import { V, monthKey, monthLabel } from '../core/view';
import { setRole } from '../core/brigade';
import { payFix, payCalc, payDefaults, avgFor, fx, hintKey, payCheckExplain, aiAnalyze, applyAi, paySetPath, payGetPath, PD } from '../core/pay';
import { A } from '../core/account';
import { aiaOn, aiaCall, aiaTake, aiaLoadMe, aiaErrText, aiaPrep, SUB, paidOn, chkCalc } from '../core/sub';

const AIA_NEED = { setup: 3, tune: 1 };
// состояние окна живёт между перерисовками (как переменные модуля на сайте)
const W = { open: new Set(), tip: null, chk: 0, ai: null, aiErr: '', kind: '', job: false, jobAsk: false, files: [], busy: false, err: '', chkAns: '', chkErr: '', chkBusy: false };
const rr = () => bump();

/* ---------- настройка по фото расчётных листов ---------- */
async function pickSlip(i, kind) {
  W.err = '';
  const r = await ImagePicker.launchImageLibraryAsync({ mediaTypes: ['images'], quality: 1 });
  if (r.canceled || !r.assets || !r.assets[0]) return;
  try { W.files[i] = await aiaPrep(r.assets[0], kind) } catch (e) { W.files[i] = null; W.err = aiaErrText(e) }
  rr();
}
async function aiaGo() {
  const kind = W.kind, job = W.job && kind === 'setup', imgs = W.files.slice(0, AIA_NEED[kind]).filter(Boolean);
  if (W.busy || (job ? !imgs.length : imgs.length < AIA_NEED[kind])) return;
  W.busy = true; W.err = ''; W.ai = null; W.aiErr = ''; rr();
  try {
    const j = await aiaCall('/analyze', Object.assign({ kind, images: imgs.map(f => ({ type: f.type, data: f.data })) }, job ? { newJob: true } : {}));
    aiaTake(j); W.files = []; W.kind = ''; W.job = false;
    const res = aiAnalyze(j.text || '');
    if (res.err) W.aiErr = res.err; else { W.ai = res.prop; if (job) W.ai.fresh = true }
  } catch (e) { aiaTake(e.info); W.err = aiaErrText(e); if (e.code === 'MONTHS') W.files = [] }
  finally { W.busy = false; W.open.add('ai'); rr() }
}
function AiAuto({ close }) {
  const c = colors();
  if (!aiaOn()) return null;
  const head = <View style={{ flexDirection: 'row', alignItems: 'center', gap: 6, marginBottom: 6 }}><Icon n="sparkles" size={16} color={c.accent} /><T w="s">{tr('aiAutoTitle')}</T></View>;
  if (!A.acct) return <View>{head}<Muted>{tr('aiAutoLogin')}</Muted><Btn icon="user" title={tr('accSignIn')} style={{ marginTop: 10 }} onPress={() => { close(); setTimeout(() => openDlg('menu', { page: 'acc' }), 200) }} /></View>;
  if (SUB.meFor !== A.acct.uid) { SUB.me = null; W.kind = ''; W.files = [] }
  if (!SUB.me) { aiaLoadMe(); return <View>{head}<Muted>{tr('accStBusy')}</Muted></View> }
  if (SUB.me.fail) return <View>{head}<Line>{SUB.err}</Line><Btn title={tr('aiAutoRetry')} style={{ marginTop: 10 }} onPress={() => { SUB.me = null; rr() }} /></View>;
  if (!SUB.me.active) return <View>{head}<Muted>{tr('aiAutoOff')}</Muted><Btn kind="ghost" title={tr('aiAutoRetry')} style={{ marginTop: 6 }} onPress={() => { SUB.me = null; rr() }} /></View>;
  // первая настройка — по трём листам; потом по умолчанию поднастройка по одному; заново по трём — только «Я сменил работу»
  if (!SUB.me.done) { W.kind = 'setup'; W.job = false } else if (W.kind !== 'setup' || !W.job) { W.kind = 'tune'; W.job = false }
  const kind = W.kind, job = W.job, need = AIA_NEED[kind], left = job ? SUB.me.jobLeft : kind === 'setup' ? SUB.me.setupLeft : SUB.me.tuneLeft;
  const picked = W.files.slice(0, need).filter(Boolean).length, ready = job ? picked > 0 : picked === need;
  const until = new Date(SUB.me.until).toLocaleDateString(undefined, { day: 'numeric', month: 'long', year: 'numeric' });
  const [q, ...rest] = tr('aiAutoJobQ').split(/\n\s*\n/);
  return <View>
    {head}
    <Muted>{tr(job ? 'aiAutoJobHint' : kind === 'setup' ? 'aiAutoSetupHint' : 'aiAutoTuneHint')}</Muted>
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 10 }}>
      {Array.from({ length: need }, (_, i) => { const f = W.files[i]; return <Press key={i} disabled={W.busy} onPress={() => pickSlip(i, kind)} style={{ flex: 1, aspectRatio: .8, maxWidth: 140, borderRadius: 18, borderWidth: 1.5, borderStyle: f ? 'solid' : 'dashed', borderColor: f ? c.accent : c.line, backgroundColor: c.card, alignItems: 'center', justifyContent: 'center', overflow: 'hidden', gap: 4 }}>
        {f ? <Image source={{ uri: f.thumb }} style={{ position: 'absolute', width: '100%', height: '100%' }} /> : <Icon n="camera" size={22} color={c.muted} />}
        {!f ? <Muted size={11} center>{need > 1 ? tr('aiAutoSlot', { n: i + 1 }) : tr('aiAutoPick')}</Muted> : null}
      </Press> })}
    </View>
    <Line icon="lock">{tr('aiAutoConsent')}</Line>
    {W.busy ? <Line kind="ok" icon="clock">{tr('aiAutoBusy')}</Line> : null}
    {W.err ? <Line icon="alert">{W.err}</Line> : null}
    {left > 0 ? <Btn kind="primary" icon="sparkles" title={tr('aiAutoGo')} style={{ marginTop: 10 }} disabled={!ready || W.busy} onPress={aiaGo} /> : <Line>{tr('aiAutoELimit')}</Line>}
    <Muted style={{ marginTop: 8 }}>{tr('aiAutoUntil', { d: until })}{SUB.me.done ? ' · ' + tr('aiAutoTunesLeft', { t: SUB.me.tuneLeft }) : ''}</Muted>
    {!W.busy ? (job ? <Btn kind="ghost" title={tr('cancel')} style={{ marginTop: 6 }} onPress={() => { W.kind = 'tune'; W.job = false; W.files = []; rr() }} />
      : SUB.me.done && SUB.me.jobLeft > 0 ? (W.jobAsk
        ? <Animated.View entering={FadeInDown} style={{ marginTop: 10, padding: 14, borderRadius: 20, backgroundColor: 'rgba(245,158,11,.18)', flexDirection: 'row', gap: 10 }}>
          <Icon n="alert" size={20} /><View style={{ flex: 1 }}><T w="b">{q}</T><Muted style={{ marginTop: 4 }}>{rest.join(' ')}</Muted>
            <Row style={{ marginTop: 10 }}><Btn kind="primary" title={tr('aiAutoJobYes')} onPress={() => { W.jobAsk = false; W.kind = 'setup'; W.job = true; W.files = []; W.err = ''; rr() }} /><Btn kind="ghost" title={tr('cancel')} onPress={() => { W.jobAsk = false; rr() }} /></Row></View>
        </Animated.View>
        : <Btn kind="ghost" icon="brief" title={tr('aiAutoJob')} style={{ marginTop: 6 }} onPress={() => { W.jobAsk = true; rr() }} />) : null) : null}
  </View>;
}
// что нашла нейросеть — показываем и применяем по кнопке
function AiPreview({ p }) {
  const H = tr('h'), pc = n => String(n).replace('.', ','), cur = S.pay && S.pay.mode !== 'none' ? S.pay.mode : null, ch = p.check;
  const rows = [[tr('payWizTitle'), p.mode === 'student' ? tr('payModeStudent') : tr('payModeRegular')], [tr('payTypeLbl'), p.payType === 'monthly' ? tr('payTypeMonthly') : tr('payTypeHourly')]];
  if (p.payType === 'hourly' && p.rate) rows.push([tr('payRate'), `${fx(p.rate)} €/${H}`]);
  if (p.payType === 'monthly' && p.base) rows.push([tr('payBase'), `${fx(p.base)} €`]);
  if (p.payType === 'monthly' && p.dayH) rows.push([tr('payDayH'), String(p.dayH)]);
  if (p.fund) rows.push([`${tr('payFund')} · ${p.ym}`, `${pc(p.fund)} ${H}`]);
  [['night', 'payNight'], ['sat', 'paySat'], ['sun', 'paySun'], ['hol', 'payHol']].forEach(([k, l]) => { if (p.prem[k]) rows.push([tr(l), `${fx(p.prem[k])} €/${H}`]) });
  if (p.otPct !== null) rows.push([tr('payOtPct'), `${p.otPct} %`]);
  const rules = [];
  if (p.rules) {
    if (p.payType === 'monthly') rules.push([tr('payOtMode'), p.rules.otMode === 'fund' ? tr('payOtModeF') : tr('payOtModeM')]);
    if (p.otPct !== null) rules.push([tr('payOtBaseL'), p.rules.otPremBase === 'avg' ? tr('payOtBaseA') : tr('payOtBaseR')]);
    rules.push([tr('payAbsPay'), p.rules.absencePay === 'avg' ? tr('payAbsA') : tr('payAbsR')]);
    if (p.vacH) rules.push([tr('payVacH'), pc(p.vacH)]);
    if (p.pgH) rules.push([tr('payPgH'), pc(p.pgH)]);
  }
  const tail = [];
  if (p.deduct !== null) tail.push([tr('payDeduct'), `${fx(p.deduct)} €`]);
  if (p.contrib) p.contrib.forEach(([n, pct]) => tail.push([n, `${pc(pct)} %`]));
  if (p.contrib && !p.contrib.length) tail.push([tr('payContribRates'), '0 %']);
  if (p.taxRate !== null) tail.push([tr('payTaxRate'), `${pc(p.taxRate)} %`]);
  if (p.taxFree) tail.push([tr('payTaxFree'), `${fx(p.taxFree)} €`]);
  if (p.childBonus) tail.push([tr('payChild'), `${fx(p.childBonus)} €`]);
  if (p.official) tail.push([`${tr('payOfficial')}, ${H} · ${p.ym}`, pc(p.official)]);
  if (p.avgNah) tail.push([`${tr('payAvgNah')} · ${p.ym}`, pc(p.avgNah)]);
  if (p.avgNem) tail.push([`${tr('payAvgNem')} · ${p.ym}`, pc(p.avgNem)]);
  return <Animated.View entering={FadeIn}><Sec title={tr('aiFound')}>
    {rows.map(([l, v], i) => <PR key={i} l={l} v={v} />)}
    {cur && cur !== p.mode ? <Line>{tr('aiModeChange', { m: p.mode === 'student' ? tr('payModeStudent') : tr('payModeRegular') })}</Line> : null}
    {rules.length ? <Muted style={{ marginTop: 10 }}>{tr('aiRulesFound')}</Muted> : null}
    {rules.map(([l, v], i) => <PR key={'r' + i} l={l} v={v} />)}
    {tail.map(([l, v], i) => <PR key={'t' + i} l={l} v={v} />)}
    {(p.bonusItems || []).map((b, i) => <View key={'b' + i}>
      <PR l={b.n} v={b.auto ? `${pc(b.v)} ${b.u === '€/h' ? '€/' + H : b.u === '€/s' ? '€/' + tr('shiftsWord') : '%'}` : `${fx(b.amount)} €`} />
      {!b.auto ? <Check value={!!b.rec} onChange={v => { b.rec = v; rr() }} label={tr('aiBonusEvery')} style={{ marginVertical: 6 }} /> : null}
    </View>)}
    {p.netAdd ? <PR l={`${tr('payNetAdd')} · ${p.ym}`} v={`${fx(p.netAdd)} €`} /> : null}
    {p.notes.map((n, i) => <Muted key={'n' + i} style={{ marginTop: 6 }}>{n}</Muted>)}
    {ch.dedMissing ? <Line icon="alert">{tr('aiDedMissing', { d: fx(ch.dedMissing) })}</Line> : null}
    {ch.net ? (Math.abs(ch.net.diff) <= 0.02 ? <Line kind="ok" icon="check">{tr('aiNetOk', { a: fx(ch.net.calc), b: fx(ch.net.slip) })}</Line>
      : <Line icon="alert">{tr('aiNetDiff', { a: fx(ch.net.calc), b: fx(ch.net.slip), d: fx(Math.abs(ch.net.diff)) })}</Line>) : null}
    {ch.sum && Math.abs(ch.sum.diff) > 0.05 ? <Line icon="alert">{tr('aiSumDiff', { a: fx(ch.sum.calc), b: fx(ch.sum.gross) })}</Line> : null}
    <Btn kind="primary" title={tr('aiApply')} style={{ marginTop: 10 }} onPress={() => { applyAi(p); W.ai = null; W.aiErr = ''; ['basic', 'tax', 'prem'].forEach(g => W.open.add(g)); setDlgProps('pay', { step: null }) }} />
  </Sec></Animated.View>;
}
function AiBlock({ close }) {
  return <View>
    {aiaOn() ? <AiAuto close={close} /> : <Muted>{tr('aiAutoLogin')}</Muted>}
    {W.aiErr ? <Line>{tr(W.aiErr)}</Line> : null}
    {W.ai ? <AiPreview p={W.ai} /> : null}
    {W.ai || W.aiErr ? <Btn kind="ghost" title={tr('aiClear')} style={{ marginTop: 8 }} onPress={() => { W.ai = null; W.aiErr = ''; rr() }} /> : null}
  </View>;
}

/* ---------- «Почему не совпало?» ---------- */
async function chkAsk() {
  if (W.chkBusy) return;
  const r = await ImagePicker.launchImageLibraryAsync({ mediaTypes: ['images'], quality: 1 });
  if (r.canceled || !r.assets || !r.assets[0]) return;
  W.chkBusy = true; W.chkErr = ''; W.chkAns = ''; rr();
  try {
    const img = await aiaPrep(r.assets[0], 'tune'), ym = monthKey();
    const j = await aiaCall('/analyze', { kind: 'explain', images: [{ type: img.type, data: img.data }], calc: chkCalc(ym, payCalc(ym, S.pay), W.chk), lang: LANG });
    aiaTake(j); W.chkAns = String(j.text || '').trim();
  } catch (e) { aiaTake(e.info); W.chkErr = aiaErrText(e) }
  finally { W.chkBusy = false; rr() }
}
function CheckRes() {
  const c = colors();
  if (!(W.chk > 0)) return null;
  const R = payCheckExplain(monthKey(), W.chk), d = fx(Math.abs(R.diff));
  if (Math.abs(R.diff) <= 1) return <Line kind="ok" icon="check">{tr('chkOk', { d: fx(R.diff) })}</Line>;
  return <View>
    <Line icon="alert"><T w="b" size={13}>{tr(R.diff < 0 ? 'chkLess' : 'chkMore', { d })}</T>
      {R.like.length ? <T size={13}>{'\n' + tr('chkLike', { w: R.like.map(x => x.n + ' (' + fx(x.v) + ' €)').join(', ') })}</T> : R.hours ? <T size={13}>{'\n' + tr('chkHours', { h: nf(R.hours) })}</T> : null}
      <Muted>{'\n' + tr(R.diff < 0 ? 'chkLessHint' : 'chkMoreHint')}</Muted></Line>
    {aiaOn() && A.acct && SUB.me && SUB.me.active ? <View>
      {W.chkBusy ? <Line kind="ok" icon="clock">{tr('chkBusy')}</Line> : null}
      {W.chkAns ? <View style={{ marginTop: 10, padding: 12, borderRadius: 18, backgroundColor: c.accentSoft }}><Row gap={6}><Icon n="sparkles" size={16} color={c.accent} /><T w="b">{tr('chkTitle')}</T></Row><T size={14} style={{ marginTop: 6 }}>{W.chkAns}</T></View> : null}
      {W.chkErr ? <Line icon="alert">{W.chkErr}</Line> : null}
      {!W.chkAns && !W.chkBusy ? (SUB.me.explainLeft > 0 ? <View><Btn icon="camera" title={tr('chkAsk')} style={{ marginTop: 10 }} onPress={chkAsk} /><Muted style={{ marginTop: 6 }}>{tr('chkAskHint', { n: SUB.me.explainLeft })}</Muted></View>
        : <Muted style={{ marginTop: 6 }}>{tr('chkNoLeft')}</Muted>) : null}
    </View> : null}
  </View>;
}

/* ---------- поля настроек ---------- */
function Num({ label, path, step, ph }) {
  const k = hintKey(path), open = W.tip === path, v = payGetPath(path);
  return <View style={{ flexBasis: '47%', flexGrow: 1, minWidth: 0 }}>
    <Field label={label} tip={k ? <Tip k={k} open={open} onToggle={() => { W.tip = open ? null : path; rr() }} /> : null}>
      <NumInput value={v === undefined || v === null ? '' : v} placeholder={ph} onCommit={val => paySetPath(path, val === '' ? 0 : val)} />
    </Field>
    {open ? <TipBox title={tr('hintTitle')} text={tr(k)} /> : null}
  </View>;
}
function Pick({ label, path, opts }) {
  return <View style={{ marginTop: 12 }}><T w="s" size={12} muted style={{ marginBottom: 4 }}>{label}</T><Seg value={payGetPath(path)} onChange={v => paySetPath(path, v)} options={opts} /></View>;
}
function Group({ k, title, children }) {
  const c = colors(), open = W.open.has(k);
  return <Animated.View layout={LinearTransition} style={{ marginTop: 14, backgroundColor: c.bg2, borderRadius: 24, paddingHorizontal: 16, paddingBottom: open ? 16 : 0 }}>
    <Press onPress={() => { open ? W.open.delete(k) : W.open.add(k); rr() }} scale={.99} style={{ flexDirection: 'row', alignItems: 'center', paddingVertical: 14, gap: 8 }}>
      <View style={{ flex: 1 }}>{typeof title === 'string' ? <T w="s">{title}</T> : title}</View><View style={{ transform: [{ rotate: open ? '90deg' : '0deg' }] }}><Icon n="chevR" size={16} color={c.muted} /></View>
    </Press>
    {open ? <Animated.View entering={FadeIn.duration(260)}>{children}</Animated.View> : null}
  </Animated.View>;
}
const grid = ch => <View style={{ flexDirection: 'row', flexWrap: 'wrap', columnGap: 10 }}>{ch}</View>;

/* ---------- окно ---------- */
export function PaySheet({ d }) {
  const c = colors();
  const step = d.props.step === undefined ? (S.pay && S.pay.mode !== 'none' && (S.pay.rate || S.pay.base) ? null : 'mode') : d.props.step;
  const setStep = s => setDlgProps('pay', { step: s });
  const close = () => { if (!S.pay) { S.pay = { mode: 'none' }; save() } closeDlg('pay') };
  useEffect(() => { if (!paidOn()) { closeDlg('pay'); setTimeout(() => openDlg('sub'), 250) } }, []);
  const [rate, setRate] = useState('');
  if (step === 'mode') return <Sheet d={d}>
    <DHead title={tr('payWizTitle')} />
    {[['student', 'cap', 'payModeStudent', 'payModeStudentHint'], ['regular', 'brief', 'payModeRegular', 'payModeRegularHint']].map(([m, ic, t, h]) => <Press key={m} scale={.98} onPress={() => { setRole(m); PD.draft = { mode: m, type: 'hourly' }; setStep('rate') }}
      style={{ padding: 16, borderRadius: 24, backgroundColor: c.card, borderWidth: 1, borderColor: c.line, marginBottom: 8 }}>
      <Row gap={8} style={{ marginBottom: 2 }}><Icon n={ic} size={20} color={c.accent} /><T w="s">{tr(t)}</T></Row><Muted size={12}>{tr(h)}</Muted></Press>)}
    <Press onPress={() => { snap(); S.pay = { mode: 'none' }; save(); closeDlg('pay') }} style={{ padding: 16, borderRadius: 24, borderWidth: 1, borderColor: c.line }}><T w="s">{tr('payModeSkip')}</T></Press>
  </Sheet>;
  if (step === 'ai') return <Sheet d={d}>
    <DHead title={<Row gap={6}><Icon n="bot" size={20} /><T w="b" size={18}>{tr('aiTitle')}</T></Row>} />
    <AiBlock close={() => closeDlg('pay')} />
    <View style={{ marginTop: 20, alignItems: 'flex-end' }}><Btn title={tr('payBack')} onPress={() => setStep(S.pay && S.pay.mode !== 'none' ? null : 'rate')} /></View>
  </Sheet>;
  if (step === 'rate') {
    const monthly = PD.draft.type === 'monthly', k = monthly ? 'hBase' : 'hRate', open = W.tip === 'wiz';
    return <Sheet d={d}>
      <DHead title={tr('payRateTitle')} />
      <Seg value={PD.draft.type || 'hourly'} onChange={v => { PD.draft = { ...PD.draft, type: v }; rr() }} options={[['hourly', tr('payTypeHourly')], ['monthly', tr('payTypeMonthly')]]} />
      <Muted style={{ marginTop: 10 }}>{tr(monthly ? 'payBaseHint' : 'payRateHint')}</Muted>
      <Field label={tr(monthly ? 'payBase' : 'payRate')} tip={<Tip k={k} open={open} onToggle={() => { W.tip = open ? null : 'wiz'; rr() }} />}>
        <Input value={rate} onChangeText={setRate} keyboardType="decimal-pad" placeholder={monthly ? '1200' : '6,50'} autoFocus /></Field>
      {open ? <TipBox title={tr('hintTitle')} text={tr(k)} /> : null}
      <Press onPress={() => setStep('ai')} style={{ marginTop: 14, padding: 16, borderRadius: 24, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }}>
        <Row gap={8} style={{ marginBottom: 2 }}><Icon n="bot" size={20} color={c.accent} /><T w="s">{tr('aiOrSetup')}</T></Row><Muted size={12}>{tr('aiOrSetupHint')}</Muted></Press>
      <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
        <Btn title={tr('payBack')} onPress={() => setStep('mode')} />
        <Btn kind="primary" title={tr('payContinue')} onPress={() => { const v = parseFloat(String(rate).replace(',', '.')); if (!(v > 0)) return; snap(); S.pay = payDefaults(PD.draft.mode || 'regular', v, PD.draft.type || 'hourly'); done(tr('paySaved')); setStep(null) }} />
      </View>
    </Sheet>;
  }
  if (!S.pay || S.pay.mode === 'none') return <Sheet d={d}><DHead title={tr('payTitle')} /><Btn kind="primary" title={tr('payChange')} onPress={() => setStep('mode')} /></Sheet>;
  const P = payFix(S.pay), ym = monthKey(), C = payCalc(ym, P), st = P.mode === 'student', H = tr('h'), monthly = P.payType === 'monthly';
  const pc = n => String(n).replace('.', ',');
  const rows = [];
  rows.push(monthly ? [tr('payBaseLine'), `${fx(P.base)} €${C.absH ? ` − ${nf(C.absH)} ${H} / ${nf(C.fund)} ${H}` : ` · ${tr('payFund')} ${nf(C.fund)} ${H}`}`, fx(C.basePay) + ' €'] : [tr('payHoursPay'), `${nf(C.hours)} ${H} × ${fx(P.rate)}`, fx(C.basePay) + ' €']);
  [['night', 'payNight'], ['sat', 'paySat'], ['sun', 'paySun'], ['hol', 'payHol']].forEach(([k, l]) => { const pr = P.prem[k]; if (C.prem[k]) rows.push([tr(l), `${nf(C[k])} ${H} × ${pr.unit === '%' ? pc(pr.v) + ' % × ' + fx(C.hr) : fx(pr.v)}`, fx(C.prem[k]) + ' €']) });
  if (C.otPay) rows.push(['Nadčas', `${nf(C.ot)} ${H}${monthly && !st ? ' · ' + tr('payOtOver') : ''}`, fx(C.otPay) + ' €']);
  if (C.vacPay) rows.push([tr('payVac'), `${C.vacDays} × ${P.vacH} ${H}`, fx(C.vacPay) + ' €']);
  if (C.pgPay) rows.push([tr('payPg'), `${nf(C.pgH)} ${H}`, fx(C.pgPay) + ' €']);
  if (C.pnPay) rows.push([tr('payPn'), `${C.pnDays} ${tr('daysShort')}`, fx(C.pnPay) + ' €']);
  C.bonuses.forEach(b => { if (!b.a && !b.lost) return; if (b.lost) { rows.push([b.n || tr('payBonus'), tr('payBonusLost'), '0,00 €']); return } rows.push([b.n || tr('payBonus'), b.u === '%' ? `${pc(b.v)} % × ${fx(C.basePay)}` : b.u === '€/h' ? `${nf(C.hours)} ${H} × ${fx(b.v)}` : b.u === '€/s' ? `${C.shifts} × ${fx(b.v)}` : '', fx(b.a) + ' €']) });
  if (C.extra) rows.push([tr('payExtra'), '', fx(C.extra) + ' €']);
  const off = +P.official[ym] || 0;
  let fc = null;
  if (ym === fmt(new Date()).slice(0, 7) && !monthly) { const Cn = payCalc(ym, P, fmt(new Date())), rest = r2(C.net - Cn.net); if (rest > .005) fc = [Cn.net, rest] }
  const avN = avgFor(ym, P), ml = monthLabel(V.cur);
  const BU = [['€', tr('payBU1')], ['%', tr('payBU2')], ['€/h', tr('payBU3')], ['€/s', tr('payBU4')]];
  return <Sheet d={d} full>
    <DHead title={tr('payTitle')} />
    <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between', marginBottom: 10 }}>
      <IconBtn n="chevL" onPress={() => { V.cur.setMonth(V.cur.getMonth() - 1); W.chk = 0; W.chkAns = ''; bump() }} />
      <T w="s" style={{ textTransform: 'capitalize' }}>{ml}</T>
      <IconBtn n="chevR" onPress={() => { V.cur.setMonth(V.cur.getMonth() + 1); W.chk = 0; W.chkAns = ''; bump() }} />
    </View>
    <View style={{ backgroundColor: c.accentSoft, borderRadius: 24, paddingHorizontal: 18, paddingVertical: 14, marginBottom: 12 }}><Muted size={12}>{tr('payNet')}</Muted><T w="b" size={34} style={{ letterSpacing: -.7 }}>≈ {fx(C.net)} €</T></View>
    {fc ? <View><View style={{ flexDirection: 'row', gap: 8, marginBottom: 8 }}>
      <View style={{ flex: 1, backgroundColor: c.bg2, borderRadius: 20, paddingHorizontal: 12, paddingVertical: 8 }}><Muted size={12}>{tr('pfEarned')}</Muted><T w="b" size={16}>≈ {fx(fc[0])} €</T></View>
      <View style={{ flex: 1, backgroundColor: c.bg2, borderRadius: 20, paddingHorizontal: 12, paddingVertical: 8 }}><Muted size={12}>{tr('pfRest')}</Muted><T w="b" size={16}>+ {fx(fc[1])} €</T></View>
    </View><Muted style={{ marginBottom: 10 }}>{tr('pfHint')}</Muted></View> : null}
    {rows.map((r, i) => <PR key={i} l={r[0]} sub={r[1]} v={r[2]} />)}
    <PR tot l={tr('payGross')} v={fx(C.gross) + ' €'} />
    {C.contribs.map(([n, p, a], i) => <PR key={'c' + i} neg l={'− ' + n} sub={pc(p) + ' %'} v={fx(a) + ' €'} />)}
    <PR neg l={'− ' + tr('payTax')} sub={pc(P.taxRate) + ' %'} v={fx(C.tax) + ' €'} />
    <PR tot l={tr('payNet')} sub={P.calib !== 1 ? tr('payCalib', { k: P.calib.toFixed(3) }) : ''} v={fx(C.net) + ' €'} />
    {C.netAdd ? <View><PR l={tr('payNetAdd')} v={'+ ' + fx(C.netAdd) + ' €'} /><PR tot l={tr('payPayout')} v={fx(C.payout) + ' €'} /></View> : null}
    {st && !monthly && off ? (() => { const tot = C.basePay + C.otPay, a = r2(Math.min(off * P.rate, tot)); return <Muted style={{ marginTop: 6 }}>{tr('payOfficialSplit', { a: fx(a), b: fx(tot - a) })}</Muted> })() : null}
    {st ? <Muted style={{ marginTop: 8 }}>{tr('payStudentNote')}</Muted> : null}
    <Sec title={tr('payCheck')}>
      <Muted>{tr('payCheckHint')}</Muted>
      <Row style={{ marginTop: 8 }}>
        <Input defaultValue={W.chk ? String(W.chk).replace('.', ',') : ''} keyboardType="decimal-pad" placeholder={fx(C.net0)} style={{ width: 130 }}
          onChangeText={v => { const a = parseFloat(String(v).replace(',', '.')); W.chk = a > 0 ? a : 0; W.chkAns = ''; W.chkErr = ''; rr() }} />
        <Btn title={tr('payCheckApply')} onPress={() => { const a = W.chk; if (!(a > 0) || !(C.net0 > 0)) return; snap(); S.pay.calib = Math.max(.5, Math.min(1.5, a / C.net0)); done(tr('paySaved')) }} />
        {P.calib !== 1 ? <Btn kind="ghost" title={tr('payCalibReset')} onPress={() => { snap(); S.pay.calib = 1; done(tr('paySaved')) }} /> : null}
      </Row>
      <CheckRes />
    </Sec>
    <Sec><Group k="ai" title={<Row gap={6}><Icon n="bot" size={18} /><T w="s">{tr('aiTitle')}</T></Row>}><AiBlock close={() => closeDlg('pay')} /></Group></Sec>
    <Sec title={tr('paySettings')}>
      <Group k="basic" title={tr('payGrpBasic')}>
        <Pick label={tr('payTypeLbl')} path="payType" opts={[['hourly', tr('payTypeHourly')], ['monthly', tr('payTypeMonthly')]]} />
        {grid(monthly ? [<Num key="b" label={tr('payBase')} path="base" />, <Num key="d" label={tr('payDayH')} path="dayH" />, <Num key="f" label={`${tr('payFund')}, ${H} · ${ml}`} path={'fund.' + ym} ph={nf(C.fund)} />]
          : [<Num key="r" label={tr('payRate')} path="rate" />])}
      </Group>
      <Group k="prem" title={tr('payGrpPrem')}>
        <Muted>{tr('payPremH')} — {tr('payPremHint')}</Muted>
        {[['night', 'payNight'], ['sat', 'paySat'], ['sun', 'paySun'], ['hol', 'payHol']].map(([k, l]) => <View key={k}>
          <Num label={tr(l)} path={`prem.${k}.v`} />
          <Seg value={P.prem[k].unit} onChange={u => paySetPath(`prem.${k}.unit`, u)} options={[['€', `€/${H}`], ['%', '%']]} style={{ marginTop: 6 }} />
        </View>)}
        {!st ? <View>
          {grid([<Num key="o" label={tr('payOtPct')} path="otPct" />])}
          <Muted style={{ marginTop: 12 }}>{tr('payRules')}</Muted>
          {monthly ? <Pick label={tr('payOtMode')} path="rules.otMode" opts={[['marked', tr('payOtModeM')], ['fund', tr('payOtModeF')]]} /> : null}
          <Pick label={tr('payOtBaseL')} path="rules.otPremBase" opts={[['rate', tr('payOtBaseR')], ['avg', tr('payOtBaseA')]]} />
          <Pick label={tr('payAbsPay')} path="rules.absencePay" opts={[['avg', tr('payAbsA')], ['rate', tr('payAbsR')]]} />
        </View> : null}
      </Group>
      <Group k="tax" title={tr('payGrpTax')}>
        {grid([<Num key="t" label={tr('payTaxRate')} path="taxRate" />,
          ...(st && !monthly ? [<Num key="f" label={tr('payTaxFree')} path="taxFree" />, <Num key="d" label={tr('payDeduct')} path="deduct" />, <Num key="o" label={`${tr('payOfficial')}, ${H}`} path={'official.' + ym} />]
            : st ? [<Num key="f" label={tr('payTaxFree')} path="taxFree" />, <Num key="d" label={tr('payDeduct')} path="deduct" />]
            : [<Num key="f" label={tr('payTaxFree')} path="taxFree" />, <Num key="c" label={tr('payChild')} path="childBonus" />, <Num key="d" label={tr('payDeduct')} path="deduct" />])])}
        <Muted style={{ marginTop: 12 }}>{tr('payContribRates')}</Muted>
        {grid(P.contrib.map(([n], i) => <Num key={i} label={n + ', %'} path={`contrib.${i}.1`} />))}
      </Group>
      {!st ? <Group k="leave" title={tr('payGrpLeave')}>
        {grid([<Num key="v" label={tr('payVacH')} path="vacH" />, <Num key="p" label={tr('payPgH')} path="pgH" />])}
        <Muted style={{ marginTop: 12 }}>{tr('payAvgHint')}</Muted>
        {grid([<Num key="a" label={`${tr('payAvgNah')} · ${ml}`} path={'avgBy.' + ym + '.nah'} ph={avN.nah ? String(avN.nah) : fx(C.hr)} />, <Num key="n" label={`${tr('payAvgNem')} · ${ml}`} path={'avgBy.' + ym + '.nem'} ph={avN.nem ? String(avN.nem) : fx(C.hr * P.vacH)} />,
          <Num key="1" label={tr('payNem1')} path="nem1" />, <Num key="2" label={tr('payNem2')} path="nem2" />])}
        {avN.from ? <Muted style={{ marginTop: 6 }}>{tr('payAvgFrom', { m: monthLabel(new Date(+avN.from.slice(0, 4), +avN.from.slice(5) - 1, 1)) })}</Muted> : null}
      </Group> : null}
      <Group k="bonus" title={tr('payBonuses')}>
        <Muted>{tr('payBonusHint')}</Muted>
        {P.bonus.map((b, i) => <View key={i} style={{ marginTop: 10, gap: 6 }}>
          <Input defaultValue={b.n || ''} placeholder={tr('payBonusName')} maxLength={40} onEndEditing={e => paySetPath(`bonus.${i}.n`, e.nativeEvent.text)} onBlur={e => { const t = e && e.nativeEvent && e.nativeEvent.text; if (t !== undefined && t !== b.n) paySetPath(`bonus.${i}.n`, t) }} />
          <Row wrap={false}><NumInput value={b.v} onCommit={v => paySetPath(`bonus.${i}.v`, v === '' ? 0 : v)} style={{ width: 96 }} />
            <IconBtn n="x" kind="danger" onPress={() => { snap(); S.pay.bonus.splice(i, 1); done(tr('paySaved')) }} /></Row>
          <Seg value={b.u || '€'} onChange={u => paySetPath(`bonus.${i}.u`, u)} options={BU} />
          <Check value={!!b.lose} onChange={v => { snap(); S.pay.bonus[i].lose = v; done(tr('paySaved')) }} label={tr('payBonusLose')} />
        </View>)}
        <Btn title={'+ ' + tr('payBonusAdd')} style={{ marginTop: 10, alignSelf: 'flex-start' }} onPress={() => { snap(); S.pay.bonus.push({ n: '', v: 0, u: '€' }); done(tr('paySaved')) }} />
        {grid([<Num key="e" label={`${tr('payExtra')} · ${ml}`} path={'extra.' + ym} />, <Num key="n" label={`${tr('payNetAdd')} · ${ml}`} path={'netAdd.' + ym} />])}
      </Group>
    </Sec>
    <Muted style={{ marginTop: 12 }}>{tr('payFootnote')}</Muted>
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
      <Btn title={tr('payChange')} onPress={() => setStep('mode')} /><Btn kind="primary" title={tr('done')} onPress={close} />
    </View>
  </Sheet>;
}
