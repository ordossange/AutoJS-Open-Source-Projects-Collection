// Окна поменьше: PIN-замок, выбор языка и страны праздников, подписка, редактор категории.
import React, { useState, useEffect } from 'react';
import { View } from 'react-native';
import Animated, { useSharedValue, useAnimatedStyle, withSequence, withTiming } from 'react-native-reanimated';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, IconBtn, Muted, Sec, Row, Input, NumInput, TimeInput, Check, LRow, Field } from '../ui/kit';
import { Sheet, DHead } from '../ui/Sheet';
import { openDlg, closeDlg, flushQueue } from '../ui/nav';
import { ask } from './Ask';
import { S, type, nm, sh, span, r2, SWATCH, lunchOf, toast, bump } from '../core/store';
import { tr, LANGS, LANG, setLangValue, L } from '../core/i18n';
import { H, HCOUNTRIES, setHolCountry, regionName, regionNative, COUNTRY } from '../core/holidays';
import { A, pinSave, pinCheck, pinUnlock, pinForgot, pinClear } from '../core/account';
import { SUB, SUB_FEATURES, premiumOn, subUntilText, trialLeft, PRICE, storeApp } from '../core/sub';
import { saveType, deleteType } from '../core/cats';

/* ---------- PIN ---------- */
export function LockSheet({ d }) {
  const c = colors(), p = d.props;
  const [mode, setMode] = useState(p.mode || 'unlock'), [buf, setBuf] = useState(''), [first, setFirst] = useState(''), [msg, setMsg] = useState(''), [fails, setFails] = useState(0), [until, setUntil] = useState(0), [pass, setPass] = useState(''), [, tick] = useState(0);
  const shake = useSharedValue(0);
  const st = useAnimatedStyle(() => ({ transform: [{ translateX: shake.value }] }));
  const bad = m => { setMsg(m); shake.value = withSequence(withTiming(-10, { duration: 50 }), withTiming(10, { duration: 50 }), withTiming(-6, { duration: 50 }), withTiming(0, { duration: 50 })) };
  useEffect(() => { if (until > Date.now()) { const t = setInterval(() => tick(x => x + 1), 1000); return () => clearInterval(t) } }, [until]);
  const wait = Math.ceil((until - Date.now()) / 1000);
  const locked = mode === 'unlock' || A.locked;
  const finish = () => { closeDlg('lock'); setTimeout(flushQueue, 260) };
  const key = async k => {
    if (k === 'del') { setBuf(buf.slice(0, -1)); return }
    if (wait > 0 || buf.length >= 4) return;
    const code = buf + k; setBuf(code); setMsg('');
    if (code.length < 4) return;
    await new Promise(r => setTimeout(r, 140));
    setBuf('');
    if (mode === 'new') { setFirst(code); setMode('repeat'); return }
    if (mode === 'repeat') {
      if (code === first) { await pinSave(code); closeDlg('lock'); toast(tr('pinSaved'), false); bump() }
      else { setMode('new'); bad(tr('pinMismatch')) }
      return;
    }
    if (await pinCheck(code)) {
      setFails(0);
      if (mode === 'unlock') { pinUnlock(); finish() }
      else if (p.then === 'new') { setMode('new') }
      else if (p.then === 'off') { pinClear(); closeDlg('lock'); toast(tr('pinRemoved'), false); bump() }
    } else {
      bad(tr('pinWrong'));
      if (fails + 1 >= 5) { setFails(0); setUntil(Date.now() + 30000) } else setFails(fails + 1);   // пять промахов подряд — пауза 30 секунд
    }
  };
  if (mode === 'forgot') return <Sheet d={d} locked={locked} opaque={locked}>
    <View style={{ alignItems: 'center', gap: 10 }}>
      <View style={{ width: 56, height: 56, borderRadius: 28, backgroundColor: c.accentSoft, alignItems: 'center', justifyContent: 'center' }}><Icon n="lock" size={28} color={c.accent} /></View>
      <T w="b" size={20}>{tr('pinForgot')}</T>
      <Muted center>{tr('pinForgotHint', { e: A.acct ? A.acct.email : '' })}</Muted>
    </View>
    <Input value={pass} onChangeText={setPass} secureTextEntry placeholder={tr('accPass')} style={{ marginTop: 14 }} />
    {msg ? <T size={13} color={c.red} center style={{ marginTop: 8 }}>{msg}</T> : null}
    <Btn kind="primary" title={tr('pinRemove')} style={{ marginTop: 12 }} onPress={async () => { try { await pinForgot(pass); finish() } catch (e) { setMsg(e.text || '?') } }} />
    <Btn kind="ghost" title={tr('payBack')} style={{ marginTop: 6 }} onPress={() => { setMode('unlock'); setMsg('') }} />
  </Sheet>;
  const title = tr({ unlock: 'pinEnter', check: 'pinCur', new: 'pinNew', repeat: 'pinRepeat' }[mode]);
  const K = ({ k, children }) => <Press onPress={() => key(k)} scale={.9} style={{ width: 72, height: 72, borderRadius: 36, alignItems: 'center', justifyContent: 'center', backgroundColor: c.bg2 }}>{children || <T w="m" size={26}>{k}</T>}</Press>;
  return <Sheet d={d} locked={locked} opaque={locked} full>
    <View style={{ alignItems: 'center', gap: 12, paddingVertical: 10 }}>
      <View style={{ width: 56, height: 56, borderRadius: 28, backgroundColor: c.accentSoft, alignItems: 'center', justifyContent: 'center' }}><Icon n="lock" size={28} color={c.accent} /></View>
      <T w="b" size={20}>{title}</T>
      <Animated.View style={[{ flexDirection: 'row', gap: 14, marginVertical: 6 }, st]}>{[0, 1, 2, 3].map(i => <View key={i} style={{ width: 14, height: 14, borderRadius: 7, backgroundColor: i < buf.length ? c.accent : 'transparent', borderWidth: 2, borderColor: i < buf.length ? c.accent : c.muted }} />)}</Animated.View>
      <T size={13} color={c.red} style={{ minHeight: 18 }}>{wait > 0 ? tr('pinWait', { n: wait }) : msg}</T>
      <View style={{ width: 252, flexDirection: 'row', flexWrap: 'wrap', gap: 18, justifyContent: 'center' }}>
        {[1, 2, 3, 4, 5, 6, 7, 8, 9].map(n => <K key={n} k={String(n)} />)}
        <Press onPress={() => mode === 'unlock' ? (setMode('forgot'), setMsg('')) : closeDlg('lock')} style={{ width: 72, height: 72, alignItems: 'center', justifyContent: 'center' }}>
          <T size={12} muted center>{mode === 'unlock' ? tr('pinForgot') : tr('cancel')}</T></Press>
        <K k="0" />
        <K k="del"><Icon n="back" size={24} /></K>
      </View>
    </View>
  </Sheet>;
}

/* ---------- язык ---------- */
export function LangSheet({ d }) {
  return <Sheet d={d}>
    <DHead title={tr('language')} />
    <View style={{ gap: 6 }}>{LANGS.map(([cd, n, en]) => <LRow key={cd} code={cd.toUpperCase()} title={n} sub={en} on={cd === LANG} onPress={() => { setLangValue(cd); bump(); setTimeout(() => closeDlg('lang'), 340) }} />)}</View>
  </Sheet>;
}
/* ---------- страна праздников ---------- */
export function CountrySheet({ d }) {
  const c = colors();
  const rows = [['auto', 'globe', tr('holAuto') + (COUNTRY[LANG] ? ` (${regionName(COUNTRY[LANG])})` : ''), ''], ['none', 'ban', tr('holOff'), ''], ...HCOUNTRIES.map(cc => [cc, null, regionName(cc), regionNative(cc)])];
  return <Sheet d={d}>
    <DHead title={tr('holCountry')} />
    <View style={{ gap: 6 }}>{rows.map(([v, ic, n, s]) => <LRow key={v} code={v} codeEl={ic ? <Icon n={ic} size={18} color={c.accent} /> : null} title={n} sub={s && s !== n ? s : null} on={v === H.c}
      onPress={() => { setHolCountry(v); bump(); setTimeout(() => closeDlg('country'), 340) }} />)}</View>
  </Sheet>;
}

/* ---------- подписка ---------- */
export function SubSheet({ d }) {
  const c = colors(), on = premiumOn();
  const go = () => {
    if (!A.acct) { closeDlg('sub'); toast(tr('subNeedAcc'), false, 6000); setTimeout(() => openDlg('menu', { page: 'acc' }), 220) }
    else toast(tr('subSoon'), false, 6000);
  };
  return <Sheet d={d}>
    <DHead title={<Row gap={8}><Icon n="sparkles" size={20} color={c.accent} /><T w="b" size={18}>{tr('subTitle')}</T></Row>} />
    <Muted>{tr('subLead')}</Muted>
    <View style={{ gap: 8, marginVertical: 12 }}>{SUB_FEATURES.map(k => <Row key={k} wrap={false} style={{ alignItems: 'flex-start' }}><Icon n="check" size={16} color={c.accent} /><T size={14} style={{ flex: 1 }}>{tr(k)}</T></Row>)}</View>
    <Muted>{tr('subFree')}</Muted>
    {on ? <View style={{ marginTop: 12, padding: 10, borderRadius: 16, backgroundColor: 'rgba(16,185,129,.18)' }}><T size={13}>✓ {tr(SUB.cache.plan === 'trial' ? 'subTrialActive' : 'subActive', { d: subUntilText() })}</T></View>
      : storeApp() ? <Muted style={{ marginTop: 14 }}>{tr('subSoon')}</Muted>
      : <View style={{ marginTop: 14 }}>
        <T w="b" size={30}>{trialLeft() ? PRICE.trial : PRICE.quarter} <Muted>{tr(trialLeft() ? 'subPerTrial' : 'subPerQ')}</Muted></T>
        <Btn kind="primary" title={tr(trialLeft() ? 'subGoTrial' : 'subGo')} onPress={go} style={{ marginTop: 10 }} />
        <Muted style={{ marginTop: 8 }}>{tr(trialLeft() ? 'subTerms' : 'subTermsQ')}</Muted>
      </View>}
  </Sheet>;
}

/* ---------- редактор категории ---------- */
export function TypeSheet({ d }) {
  const c = colors(), id = d.props.id, t = id ? type(id) : null;
  const [name, setName] = useState(t ? nm(t) : ''), [short, setShort] = useState(t ? sh(t) : ''), [touched, setTouched] = useState(!!t);
  const [color, setColor] = useState(t ? t.color : SWATCH[Math.floor(Math.random() * SWATCH.length)]);
  const [hours, setHours] = useState(t ? t.hours : 8), [start, setStart] = useState(t && t.start || ''), [end, setEnd] = useState(t && t.end || ''), [lunch, setLunch] = useState(t ? lunchOf(t) : 30);
  const [overlay, setOverlay] = useState(!!(t && t.overlay)), [ignore, setIgnore] = useState(!!(t && t.ignore));
  const timed = start && end, g = timed ? span(start, end) : +hours || 0, net = g > 0 ? Math.max(0, r2(g - (+lunch || 0) / 60)) : 0;
  const saveIt = () => {
    if (!name.trim()) return;
    saveType(id, { name: name.trim(), short, color, hours, start, end, lunch, ignore, overlay });
    closeDlg('type');
  };
  return <Sheet d={d}>
    <DHead title={t ? tr('catTitle') : tr('newCat')} />
    <Field label={tr('name')}><Input value={name} onChangeText={v => { setName(v); if (!touched) setShort(v.trim().slice(0, 2)) }} placeholder={tr('namePh')} maxLength={30} autoFocus={!t} /></Field>
    <Row style={{ marginTop: 12, alignItems: 'flex-end' }}>
      <Field label={tr('short')} style={{ marginTop: 0, width: 90 }}><Input value={short} onChangeText={v => { setShort(v); setTouched(true) }} maxLength={3} /></Field>
      <Field label={tr('hours')} style={{ marginTop: 0, width: 100 }}>{timed ? <Input value={String(g).replace('.', ',')} editable={false} style={{ opacity: .6 }} /> : <NumInput value={hours} onCommit={setHours} />}</Field>
      <View style={{ width: 40, height: 40, borderRadius: 20, backgroundColor: color, borderWidth: 2, borderColor: c.line }} />
    </Row>
    <Row gap={8} style={{ marginTop: 8 }}>{SWATCH.map(s => <Press key={s} onPress={() => setColor(s)} style={{ width: 34, height: 34, borderRadius: 17, backgroundColor: s, borderWidth: 2, borderColor: s === color ? c.text : 'transparent' }} />)}</Row>
    {!overlay ? <View>
      <Row style={{ marginTop: 12, alignItems: 'flex-end' }}>
        <Field label={tr('start')} style={{ marginTop: 0 }}><TimeInput value={start} onChange={setStart} /></Field>
        <Field label={tr('end')} style={{ marginTop: 0 }}><TimeInput value={end} onChange={setEnd} /></Field>
        <Field label={tr('lunch')} style={{ marginTop: 0, width: 90 }}><NumInput value={lunch} onCommit={setLunch} /></Field>
        <Btn small title={tr('noTime')} onPress={() => { setStart(''); setEnd('') }} />
      </Row>
      <Muted style={{ marginTop: 6 }}>{tr('timeHint')}</Muted>
      <T w="b" size={13}>{tr('net', { h: net })}</T>
    </View> : null}
    <Check value={overlay} onChange={v => { if (!t) setOverlay(v) }} label={tr('overlayLbl')} sub={tr('overlayHint')} style={{ marginTop: 12, opacity: t ? .6 : 1 }} />
    <Check value={ignore} onChange={setIgnore} label={tr('ignoreLbl')} sub={tr('ignoreHint')} style={{ marginTop: 12 }} />
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end', flexWrap: 'wrap' }}>
      {t ? <Btn kind="danger" title={tr('delete')} style={{ marginRight: 'auto' }} onPress={async () => { if (await ask(tr('confirmDelType'), { danger: true, ok: tr('delete') })) { deleteType(id); closeDlg('type') } }} /> : null}
      <Btn title={tr('cancel')} onPress={() => closeDlg('type')} /><Btn kind="primary" title={tr('save')} onPress={saveIt} disabled={!name.trim()} />
    </View>
  </Sheet>;
}
