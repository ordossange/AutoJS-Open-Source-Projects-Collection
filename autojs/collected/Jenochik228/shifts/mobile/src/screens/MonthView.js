// «Месяц»: недели строками, слева номер недели, день — круг цвета смены. Свайп листает месяцы, соседний месяц уже на экране.
import React, { useEffect, useRef, useState, memo } from 'react';
import { View, useWindowDimensions } from 'react-native';
import Animated, { useSharedValue, useAnimatedStyle, withTiming, runOnJS, Easing } from 'react-native-reanimated';
import { Gesture, GestureDetector } from 'react-native-gesture-handler';
import { colors } from '../ui/theme';
import { T, Press, Muted, tap } from '../ui/kit';
import { Glass } from './Chrome';
import { S, type, nm, fmt, nf, r2, isOff, inkOn, alpha, bump, getRev } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { V, monthAt, isoWeek, monthKey } from '../core/view';
import { holidayOf, holidayMap } from '../core/holidays';
import { isBrig, isBusyDay } from '../core/brigade';
import { monthTotals } from '../core/shifts';
import { earnOn, payCalc } from '../core/pay';
import { eur } from '../core/sub';
import { F, friendDays } from '../core/friends';

// одна клетка дня
const Day = memo(function Day({ k, n, other, today, ds, onDay, c, fm }) {
  const e = S.days[k] || {}, t = e.t && type(e.t), tk = fmt(new Date()), brig = isBrig();
  let st = {}, ink = c.text, kind = '';
  if (t && !t.overlay) {
    kind = k > tk ? 'auto' : isOff(t) ? 'off' : e.auto ? 'auto' : 'on';
    if (kind === 'on') { st = { backgroundColor: t.color }; ink = inkOn(t.color) }
    else if (kind === 'off') { st = { backgroundColor: alpha(t.color, .16), borderWidth: 2, borderColor: t.color } }
    else { st = { borderWidth: 1.5, borderStyle: 'dashed', borderColor: t.color }; ink = t.color }
  }
  const busy = brig && (e.busy || (!(t && !t.overlay) && isBusyDay(k, e)));
  if (brig && e.busy) { st = {}; ink = c.muted }
  if (busy) st = { ...st, backgroundColor: alpha(c.muted, .14), borderWidth: 1.5, borderColor: alpha(c.muted, .35), borderStyle: 'dashed' };
  const ov = Object.entries(e.ov || {}).filter(([id]) => type(id));
  const otw = ov.find(([, v]) => (+v || 0) > 0);
  if (otw && !(brig && e.busy) && !(t && !t.overlay && !isOff(t))) { const o = type(otw[0]); st = k > tk ? { borderWidth: 1.5, borderStyle: 'dashed', borderColor: o.color } : { backgroundColor: o.color }; ink = k > tk ? o.color : inkOn(o.color) }
  const hn = holidayOf(k), fr = fm && fm[k];
  return <Press onPress={() => onDay(k)} scale={.9} style={{ flex: 1, alignItems: 'center', justifyContent: 'center', opacity: other ? .3 : 1 }}>
    <View style={[{ width: ds, height: ds, borderRadius: ds / 2, alignItems: 'center', justifyContent: 'center' }, st]}>
      {today ? <View style={{ position: 'absolute', left: -4, top: -4, right: -4, bottom: -4, borderRadius: ds, borderWidth: 2, borderColor: c.text }} /> : null}
      <T w="m" size={13} color={ink}>{n}</T>
      {ov.length ? <View style={{ position: 'absolute', right: -4, top: -4, minWidth: 16, height: 16, paddingHorizontal: 3, borderRadius: 8, backgroundColor: type(ov[0][0]).color, alignItems: 'center', justifyContent: 'center', borderWidth: 2, borderColor: c.card }}>
        <T w="b" size={8} color="#fff" style={{ lineHeight: 10 }}>+{nf(ov.reduce((a, [, v]) => a + (+v || 0), 0))}</T></View> : null}
      {e.emo ? <T size={13} style={{ position: 'absolute', top: -8, [ov.length ? 'left' : 'right']: -6, lineHeight: 15 }}>{e.emo}</T> : null}
      {e.note ? <View style={{ position: 'absolute', bottom: 3, width: 4, height: 4, borderRadius: 2, backgroundColor: ink, opacity: .7 }} /> : null}
      {hn ? <View style={{ position: 'absolute', left: 1, top: 1, width: 7, height: 7, borderRadius: 4, backgroundColor: '#e5484d', borderWidth: 1.5, borderColor: c.card }} /> : null}
      {fr ? <View style={{ position: 'absolute', right: -1, bottom: -1, width: 10, height: 10, borderRadius: 5, backgroundColor: fr.w ? fr.c : c.card, borderWidth: fr.w ? 1.5 : 2, borderColor: fr.w ? c.card : fr.c }} /> : null}
    </View>
  </Press>;
}, (a, b) => a.sig === b.sig && a.k === b.k && a.other === b.other && a.today === b.today && a.ds === b.ds);
function Grid({ m, ds, onDay, c, env }) {
  const y = m.getFullYear(), mo = m.getMonth(), lead = (new Date(y, mo, 1).getDay() + 6) % 7;
  const cells = Math.ceil((lead + new Date(y, mo + 1, 0).getDate()) / 7) * 7, tk = fmt(new Date());
  const fm = F.show ? friendDays(F.show) : null;
  const rows = [];
  for (let r = 0; r < cells / 7; r++) {
    const days = [];
    for (let i = 0; i < 7; i++) {
      const d = new Date(y, mo, 1 - lead + r * 7 + i), k = fmt(d);
      const f = fm && fm[k];
      // всё, от чего зависит вид дня: запись дня, друг, праздник и общее (тема, категории, занятость, сегодня)
      const sig = env + '|' + JSON.stringify(S.days[k] || 0) + '|' + (f ? f.c + f.w : '') + '|' + (holidayOf(k) ? 1 : 0);
      days.push(<Day key={k} sig={sig} k={k} n={d.getDate()} other={d.getMonth() !== mo} today={k === tk} ds={ds} onDay={onDay} c={c} fm={fm} />);
    }
    rows.push(<View key={r} style={{ flex: 1, flexDirection: 'row', alignItems: 'center' }}>
      <T size={9} color={alpha(c.muted, .7)} style={{ width: 16, textAlign: 'center' }}>{isoWeek(new Date(y, mo, 1 - lead + r * 7))}</T>{days}</View>);
  }
  return <View style={{ flex: 1 }}>{rows}</View>;
}

// листание из шапки (стрелки): App вызывает monthNav.go(±1), пока экран месяца открыт
export const monthNav = { go: null };
export function MonthView({ onDay }) {
  const c = colors(), { width } = useWindowDimensions();
  const env = [c.dark, c.oled, c.accent, JSON.stringify(S.types), (S.busyWd || []).join(), isBrig(), fmt(new Date())].join('|');
  const [w, setW] = useState(width - 32);
  const ds = Math.max(30, Math.min(42, width * .105));
  // каждый месяц — своя панель на месте (номер месяца − точка отсчёта) × ширина; base сдвигает ленту к открытому месяцу, x — палец и анимация.
  // После листания base и x меняются в одном кадре (сумма та же), поэтому ничего не сбрасывается и не мелькает
  const mi = d => d.getFullYear() * 12 + d.getMonth();
  const [anchor] = useState(() => mi(V.cur)), idx = mi(V.cur);
  const x = useSharedValue(0), base = useSharedValue(-(idx - anchor) * w);
  useEffect(() => { base.value = -(idx - anchor) * w; x.value = 0 }, [idx, w]);
  const busy = useRef(false), fade = useSharedValue(1);
  const commit = dir => { busy.current = false; V.cur = monthAt(dir); bump() };
  const OUT = Easing.out(Easing.cubic);
  // стрелки в шапке: месяц плавно уезжает в сторону (как при свайпе)
  const slide = dir => {
    if (busy.current) return; busy.current = true;
    x.value = withTiming(-dir * w, { duration: 380, easing: Easing.bezier(.3, .8, .3, 1) }, f => { if (f) { base.value = base.value - dir * w; x.value = 0 } runOnJS(commit)(dir) });
  };
  useEffect(() => { monthNav.go = slide; return () => { monthNav.go = null } });
  const pan = Gesture.Pan().activeOffsetX([-10, 10]).failOffsetY([-12, 12])
    .onUpdate(e => { x.value = e.translationX })
    .onEnd(e => {
      const go = Math.abs(e.translationX) > w * .25 || (Math.abs(e.velocityX) > 350 && Math.sign(e.velocityX) === Math.sign(e.translationX));
      if (go && e.translationX) {
        // доезд продолжает движение пальца: чем быстрее свайп и чем меньше осталось, тем короче; замедляется плавно
        const dir = e.translationX < 0 ? 1 : -1, left = w - Math.abs(e.translationX), v = Math.max(Math.abs(e.velocityX), 500);
        const ms = Math.max(260, Math.min(440, left / v * 1000 * 2.2));
        x.value = withTiming(-dir * w, { duration: ms, easing: OUT }, f => { if (f) { base.value = base.value - dir * w; x.value = 0; runOnJS(commit)(dir) } });
      } else x.value = withTiming(0, { duration: 300, easing: OUT });
    });
  const track = useAnimatedStyle(() => ({ opacity: fade.value, transform: [{ translateX: base.value + x.value }] }));
  // сводка месяца
  const tt = monthTotals(V.cur), now = new Date();
  const isNow = V.cur.getFullYear() === now.getFullYear() && V.cur.getMonth() === now.getMonth();
  const ym = monthKey(), used = new Set();
  for (const [k, e] of Object.entries(S.days)) if (k.startsWith(ym)) { if (e.t) used.add(e.t); for (const id of Object.keys(e.ov || {})) used.add(id) }
  const hasHol = Object.keys(holidayMap(V.cur.getFullYear())).some(k => k.startsWith(ym));
  const fr = F.show && F.list.find(x => x.id === F.show);
  const otT = S.types.find(x => x.overlay);
  const Sum = ({ v, l, accent }) => <View><T w="b" size={19} color={accent ? c.accent : c.text} style={{ lineHeight: 23 }}>{v}</T><Muted size={12}>{l}</Muted></View>;
  const goToday = () => { const t = new Date(); t.setDate(1); t.setHours(0, 0, 0, 0); const dir = Math.sign(t - V.cur); if (!dir) return; tap();
    const jump = () => { V.cur = t; bump(); fade.value = withTiming(1, { duration: 240 }) };
    fade.value = withTiming(0, { duration: 140 }, f => { runOnJS(jump)() }) };
  return <View style={{ flex: 1 }}>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 16, marginHorizontal: 2, marginBottom: 12 }}>
      <View style={{ flexDirection: 'row', gap: 16, flex: 1, flexWrap: 'wrap' }}>
        <Sum v={`${nf(tt.h)} ${tr('h')}`} l={tr('netWord')} /><Sum v={tt.s} l={tr('shiftsWord')} /><Sum v={tt.o} l={tr('offsWord')} />
        {tt.ot > 0 && otT ? <Sum v={`${nf(r2(tt.ot))} ${tr('h')}`} l={nm(otT)} /> : null}
        {earnOn() ? <Sum accent v={eur(payCalc(ym, S.pay).net)} l={tr('earnNet')} /> : null}
      </View>
      {!isNow ? <Press onPress={goToday} style={{ paddingHorizontal: 14, paddingVertical: 7, borderRadius: 999, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }}><T size={13}>{tr('today')}</T></Press> : null}
    </View>
    <Glass radius={26} style={{ flex: 1, paddingTop: 12, paddingBottom: 10, paddingHorizontal: 6, overflow: 'hidden' }}>
      <View style={{ flexDirection: 'row', paddingBottom: 6 }}>
        <View style={{ width: 16 }} />
        {Array.from({ length: 7 }, (_, i) => <T key={i} w="m" size={11} muted style={{ flex: 1, textAlign: 'center' }}>{cap(new Date(2024, 0, 1 + i).toLocaleDateString(LOC[LANG], { weekday: 'short' }))}</T>)}
      </View>
      <GestureDetector gesture={pan}>
        <View style={{ flex: 1, overflow: 'hidden' }} onLayout={e => setW(e.nativeEvent.layout.width)}>
          <Animated.View style={[{ flex: 1 }, track]}>
            {[-1, 0, 1].map(o => { const m = monthAt(o); return <View key={mi(m)} style={{ position: 'absolute', top: 0, bottom: 0, width: w, left: (mi(m) - anchor) * w }}><Grid m={m} ds={ds} onDay={onDay} c={c} env={env} /></View> })}
          </Animated.View>
        </View>
      </GestureDetector>
      <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 4, columnGap: 14, paddingHorizontal: 10, paddingTop: 8 }}>
        {S.types.filter(t => used.has(t.id)).map(t => <Leg key={t.id} c={t.color} off={isOff(t)} l={nm(t)} />)}
        {hasHol ? <Leg c="#e5484d" l={tr('holiday')} /> : null}
        {isBrig() && ((S.busyWd || []).length || Object.entries(S.days).some(([k, e]) => k.startsWith(ym) && e.busy)) ? <Leg c={c.muted} off l={tr('busyLegend')} /> : null}
        {fr ? <Leg c={c.accent} off l={fr.n} /> : null}
      </View>
    </Glass>
  </View>;
}
const cap = s => s ? s[0].toUpperCase() + s.slice(1) : s;
export function Leg({ c: col, off, l }) {
  return <View style={{ flexDirection: 'row', alignItems: 'center', gap: 5 }}>
    <View style={[{ width: 9, height: 9, borderRadius: 5 }, off ? { backgroundColor: alpha(col, .16), borderWidth: 2, borderColor: col } : { backgroundColor: col }]} />
    <Muted size={11}>{l}</Muted>
  </View>;
}
