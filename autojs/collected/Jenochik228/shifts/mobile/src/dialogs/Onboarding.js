// Первый запуск: приветствие и выбор «бригадник / обычный работник» (закрыть нельзя), затем короткое обучение под выбранную роль.
import React, { useEffect, useState } from 'react';
import { View, Image } from 'react-native';
import Animated, { FadeIn, FadeInRight, FadeInLeft, ZoomIn } from 'react-native-reanimated';
import { SPR_IN } from '../ui/motion';
import { Gesture, GestureDetector } from 'react-native-gesture-handler';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, Muted, Rich } from '../ui/kit';
import { Sheet } from '../ui/Sheet';
import { openDlg, closeDlg } from '../ui/nav';
import { S, bump } from '../core/store';
import { tr, L, LANGS, LANG } from '../core/i18n';
import { R, setRole, isBrig } from '../core/brigade';
import { paidOn } from '../core/sub';
import { PD } from '../core/pay';

const HELP_KEY = 'shiftcal.help';
// после заставки: первый запуск — приветствие; иначе (с подпиской и без настроенной зарплаты) — мастер зарплаты
export function startFlow() {
  let first = false;
  try { if (localStorage.getItem(HELP_KEY) !== '1') { if (!Object.keys(S.days).length) first = true; else localStorage.setItem(HELP_KEY, '1') } } catch {}
  if (first) setTimeout(() => openDlg('role'), 300);
  else if (!S.pay && paidOn()) setTimeout(() => openDlg('pay', { step: 'mode' }), 500);
}
const LangBtn = () => {
  const c = colors();
  return <View style={{ alignItems: 'flex-end' }}><Press onPress={() => openDlg('lang')} style={{ flexDirection: 'row', alignItems: 'center', gap: 6, paddingHorizontal: 12, paddingVertical: 7, borderRadius: 99, backgroundColor: c.bg2 }}>
    <Icon n="globe" size={16} /><T size={13}>{LANGS.find(l => l[0] === LANG)[1]} ▾</T></Press></View>;
};
function Bob({ children, delay = 0 }) {
  return <Animated.View entering={ZoomIn.delay(delay).springify().damping(SPR_IN.damping)}>{children}</Animated.View>;
}
export function RoleSheet({ d }) {
  const c = colors();
  const pick = r => { setRole(r); bump(); closeDlg('role'); setTimeout(() => openDlg('help', { first: true }), 300) };
  const Opt = ({ r, ic, t, h }) => <Press onPress={() => pick(r)} scale={.98} style={{ padding: 16, borderRadius: 24, backgroundColor: c.card, borderWidth: 1, borderColor: c.line, marginBottom: 8 }}>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, marginBottom: 2 }}><Icon n={ic} size={20} color={c.accent} /><T w="s">{tr(t)}</T></View><Muted size={12}>{tr(h)}</Muted>
  </Press>;
  return <Sheet d={d} locked full>
    <LangBtn />
    <View style={{ height: 168, borderRadius: 24, backgroundColor: c.bg2, marginVertical: 12, alignItems: 'center', justifyContent: 'center', overflow: 'hidden' }}>
      <View style={{ position: 'absolute', width: 150, height: 150, borderRadius: 75, backgroundColor: c.accentSoft }} />
      <Bob><Image source={require('../../assets/icon.png')} style={{ width: 92, height: 92, borderRadius: 28 }} /></Bob>
      <View style={{ position: 'absolute', left: '15%', top: '24%' }}><Bob delay={250} dur={2500}><View style={{ width: 26, height: 26, borderRadius: 13, backgroundColor: '#e08a00' }} /></Bob></View>
      <View style={{ position: 'absolute', right: '17%', top: '18%' }}><Bob delay={400} dur={2700}><View style={{ width: 20, height: 20, borderRadius: 10, backgroundColor: '#4f46e5' }} /></Bob></View>
      <View style={{ position: 'absolute', right: '24%', bottom: '16%' }}><Bob delay={550} dur={2300}><View style={{ width: 16, height: 16, borderRadius: 8, backgroundColor: '#10b981' }} /></Bob></View>
    </View>
    <T w="b" size={28} center>{tr('hlp0t')}</T>
    <Muted size={15} center style={{ marginTop: 6 }}>{tr('hlp0b')}</Muted>
    <T w="b" size={17} center style={{ marginTop: 18, marginBottom: 10 }}>{tr('roleAsk')}</T>
    <Opt r="student" ic="cap" t="roleBrig" h="roleBrigHint" />
    <Opt r="regular" ic="brief" t="roleReg" h="roleRegHint" />
  </Sheet>;
}

/* ---------- обучение ---------- */
const flow = () => [
  { t: 'nh1t', b: 'nh1b', art: 'cats' }, { t: 'nh2t', b: 'nh2b', art: 'views' }, { t: 'nh3t', b: 'nh3b', art: 'look' },
  ...(isBrig() ? [{ t: 'nhbt', b: 'nhbb', art: 'tpl' }] : []),
  { t: 'nh4t', b: 'nh4b', art: 'acct' }, { t: 'nh5t', b: 'nh5b', art: 'sl1' },
];
function Art({ art }) {
  const c = colors(), T2 = L().types, C = { d: '#e08a00', n: '#4f46e5', o: '#10b981' };
  const chip = (x, i) => <Animated.View key={i} entering={ZoomIn.delay(i * 50).springify().damping(SPR_IN.damping)} style={{ paddingHorizontal: 14, paddingVertical: 8, borderRadius: 999, backgroundColor: c.card, shadowColor: '#141e3c', shadowOpacity: .08, shadowRadius: 8, elevation: 2 }}>{x}</Animated.View>;
  let items;
  if (art === 'views') items = ['clock', 'list', 'calendar', 'chart'].map((i, k) => chip(<Icon n={i} size={20} />, k));
  else if (art === 'look') items = ['list', 'sun', 'moon', 'drop', 'globe'].map((i, k) => chip(<Icon n={i} size={20} />, k));
  else if (art === 'acct') items = ['user', 'cloud', 'lock'].map((i, k) => chip(<Icon n={i} size={20} />, k));
  else if (art === 'cats') items = ['d', 'n', 'o'].map((k, i) => <Animated.View key={k} entering={ZoomIn.delay(i * 50).springify().damping(SPR_IN.damping)} style={{ flexDirection: 'row', alignItems: 'center', gap: 8, paddingHorizontal: 12, paddingVertical: 8, borderRadius: 20, borderWidth: 1.5, borderColor: C[k] + '66', backgroundColor: C[k] + '1a' }}>
    <View style={{ minWidth: 30, height: 30, borderRadius: 15, backgroundColor: C[k], alignItems: 'center', justifyContent: 'center' }}><T w="b" size={13} color="#fff">{T2[k][1]}</T></View><T size={14}>{T2[k][0]}</T></Animated.View>);
  else if (art === 'tpl') items = ['6–16', '8–14', '14–22'].map((x, i) => chip(<T w="s">{x}</T>, i));
  else items = [chip(<T size={15}><Muted size={12}>{tr('payNet')}</Muted> <T w="b" size={20}>≈ 577 €</T></T>, 0)];
  return <View style={{ minHeight: 84, marginVertical: 12, padding: 16, backgroundColor: c.bg2, borderRadius: 24, flexDirection: 'row', flexWrap: 'wrap', gap: 6, alignItems: 'center', justifyContent: 'center' }}>{items}</View>;
}
export function HelpSheet({ d }) {
  const c = colors(), first = !!d.props.first, F = flow();
  const [i, setI] = useState(0), [dir, setDir] = useState(0);
  const go = n => { if (n < 0 || n >= F.length) return; setDir(n > i ? 1 : -1); setI(n) };
  const done = () => {
    try { localStorage.setItem(HELP_KEY, '1') } catch {}
    closeDlg('help');
    if (!S.pay && paidOn()) setTimeout(() => {
      if (R.role === 'student' || R.role === 'regular') { PD.draft = { mode: R.role, type: 'hourly' }; openDlg('pay', { step: 'rate' }) } else openDlg('pay', { step: 'mode' });
    }, 300);
  };
  const sw = Gesture.Pan().runOnJS(true).activeOffsetX([-20, 20]).onEnd(e => { if (Math.abs(e.translationX) > 60) go(i + (e.translationX < 0 ? 1 : -1)) });
  const s = F[i], last = i === F.length - 1;
  return <Sheet d={d} locked={first}>
    <LangBtn />
    <GestureDetector gesture={sw}>
      <Animated.View key={i} entering={dir > 0 ? FadeInRight.duration(250) : dir < 0 ? FadeInLeft.duration(250) : undefined}>
        <Art art={s.art} />
        <T w="b" size={22} style={{ marginBottom: 8 }}>{tr(s.t)}</T>
        <Rich text={tr(s.b)} muted size={15} />
      </Animated.View>
    </GestureDetector>
    <View style={{ flexDirection: 'row', justifyContent: 'center', gap: 6, marginTop: 18 }}>
      {F.map((_, k) => <View key={k} style={{ width: k === i ? 20 : 7, height: 7, borderRadius: 4, backgroundColor: k === i ? c.accent : c.muted + '59' }} />)}
    </View>
    <View style={{ flexDirection: 'row', justifyContent: 'space-between', marginTop: 20 }}>
      {i ? <Btn title={tr('helpBack')} onPress={() => go(i - 1)} /> : <View />}
      <Btn kind="primary" title={tr(last ? 'helpStart' : 'helpNext')} onPress={() => last ? done() : go(i + 1)} />
    </View>
  </Sheet>;
}
