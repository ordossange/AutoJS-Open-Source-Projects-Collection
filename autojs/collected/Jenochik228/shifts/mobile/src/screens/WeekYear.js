// «Неделя» (каждый день — шкала 0–24 ч) и «Год» (двенадцать мини-месяцев).
import React from 'react';
import { View, ScrollView } from 'react-native';
import { colors } from '../ui/theme';
import { T, Press, Muted } from '../ui/kit';
import { Glass } from './Chrome';
import { S, type, nm, fmt, pad, nf, r2, dayHours, isOff, inkOn, alpha } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { V } from '../core/view';
import { daySegs, hh2, monthTotals } from '../core/shifts';
import { earnOn, payRange, payCalc } from '../core/pay';
import { eur } from '../core/sub';

const Sum = ({ v, l, accent, c }) => <View style={{ minWidth: 0 }}><T w="b" size={20} color={accent ? c.accent : c.text} style={{ lineHeight: 24 }}>{v}</T><Muted size={12}>{l}</Muted></View>;

export function WeekView({ onDay }) {
  const c = colors(), tk = fmt(new Date());
  let tot = 0, sh = 0, otTot = 0; const leg = new Map();
  const days = Array.from({ length: 7 }, (_, i) => {
    const d = new Date(V.weekStart.getFullYear(), V.weekStart.getMonth(), V.weekStart.getDate() + i), k = fmt(d), e = S.days[k] || {}, t = e.t && type(e.t);
    let h = 0; if (t && !t.overlay) h += dayHours(e, t);
    const oth = Object.values(e.ov || {}).reduce((a, v) => a + (+v || 0), 0); tot += h; if (h > 0) sh++; otTot += oth;
    const segs = daySegs(k); segs.forEach(s => { if (s.n) leg.set(s.n, s) });
    return { d, k, t, segs, oth };
  });
  const earn = earnOn() ? payRange(fmt(V.weekStart), fmt(new Date(V.weekStart.getFullYear(), V.weekStart.getMonth(), V.weekStart.getDate() + 6))) : null;
  const otT = S.types.find(x => x.overlay);
  return <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 6 }}>
    <Glass radius={20} style={{ flexDirection: 'row', gap: 22, paddingHorizontal: 16, paddingVertical: 10, marginBottom: 10, flexWrap: 'wrap' }}>
      <Sum c={c} v={`${nf(r2(tot))} ${tr('h')}`} l={tr('netWord')} /><Sum c={c} v={sh} l={tr('shiftsWord')} />
      {otTot > 0 && otT ? <Sum c={c} v={`${nf(r2(otTot))} ${tr('h')}`} l={nm(otT)} /> : null}
      {earn !== null ? <Sum c={c} accent v={eur(earn)} l={tr('earnNet')} /> : null}
    </Glass>
    <View style={{ paddingLeft: 65, paddingRight: 13, marginBottom: 4, height: 14 }}>
      {[0, 6, 12, 18, 24].map(x => <T key={x} size={10} muted style={{ position: 'absolute', left: `${x / 24 * 100}%`, transform: [{ translateX: x === 24 ? -16 : x ? -8 : 0 }] }}>{pad(x % 24)}</T>)}
    </View>
    <View style={{ gap: 8 }}>
      {days.map(({ d, k, t, segs, oth }) => <Press key={k} onPress={() => onDay(k)} scale={.98}>
        <Glass radius={22} style={[{ flexDirection: 'row', alignItems: 'center', gap: 10, paddingHorizontal: 12, paddingVertical: 9 }, k === tk && { borderColor: c.accent, borderWidth: 2 }]}>
          <View style={{ width: 42 }}>
            <Muted size={11} style={{ textTransform: 'uppercase', letterSpacing: .4 }}>{d.toLocaleDateString(LOC[LANG], { weekday: 'short' })}</Muted>
            <View style={{ flexDirection: 'row', alignItems: 'center', gap: 4 }}><T w="b" size={20}>{d.getDate()}</T>
              {oth ? <View style={{ backgroundColor: '#ff7a2f', borderRadius: 99, paddingHorizontal: 5 }}><T w="b" size={9} color="#fff">+{nf(oth)}</T></View> : null}</View>
          </View>
          <View style={{ flex: 1, height: 36, borderRadius: 12, backgroundColor: alpha(c.bg2, .7), overflow: 'hidden' }}>
            {[1, 2, 3].map(q => <View key={q} style={{ position: 'absolute', left: `${q * 25}%`, top: 0, bottom: 0, width: 1, backgroundColor: alpha(c.muted, .22) }} />)}
            {segs.map((s, i) => { const w = (s.b - s.a) / 24 * 100; return <View key={i} style={{ position: 'absolute', top: 5, bottom: 5, left: `${s.a / 24 * 100}%`, width: `${w}%`, borderRadius: 9, backgroundColor: s.c, paddingHorizontal: 8, justifyContent: 'center', overflow: 'hidden', borderWidth: s.ot ? 2 : 0, borderColor: 'rgba(255,255,255,.55)' }}>
              {w > 26 ? <T w="b" size={11} color={inkOn(s.c)} lines={1}>{hh2(s.a)}–{hh2(s.b)}</T> : null}</View> })}
            {!segs.length && t && !t.overlay ? <View style={{ flex: 1, alignItems: 'center', justifyContent: 'center' }}><T w="s" size={12} color={t.color}>{nm(t)}</T></View> : null}
          </View>
        </Glass>
      </Press>)}
    </View>
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 6, columnGap: 14, marginTop: 12, marginHorizontal: 4 }}>
      {[...leg.values()].map(s => <View key={s.n} style={{ flexDirection: 'row', alignItems: 'center', gap: 5 }}><View style={{ width: 10, height: 10, borderRadius: 5, backgroundColor: s.c }} /><Muted size={12}>{s.n}</Muted></View>)}
    </View>
    <Muted size={12} style={{ marginTop: 6, marginHorizontal: 4 }}>{tr('weekHint')}</Muted>
  </ScrollView>;
}

export function YearView({ onMonth }) {
  const c = colors(), y = V.yearY, tk = fmt(new Date());
  let hrs = 0, sh = 0, vac = 0, otY = 0;
  let earn = earnOn() ? 0 : null;
  const vt = S.types.find(t => t.key === 'v'), otT = S.types.find(t => t.overlay);
  const months = Array.from({ length: 12 }, (_, m) => {
    const first = new Date(y, m, 1), lead = (first.getDay() + 6) % 7, dn = new Date(y, m + 1, 0).getDate();
    const tt = monthTotals(first); hrs += tt.h; sh += tt.s; otY += tt.ot; if (earn !== null) earn += payCalc(`${y}-${pad(m + 1)}`, S.pay).net;
    const cells = [];
    for (let i = 0; i < lead; i++) cells.push({ e: 1 });
    for (let d = 1; d <= dn; d++) {
      const k = fmt(new Date(y, m, d)), e = S.days[k], t = e && e.t && type(e.t);
      let cls = '', col = '';
      if (t && !t.overlay) { col = t.color; cls = isOff(t) ? 'o' : 'w'; if (t.key === 'v') vac++ }
      else if (e && e.ov) { const o = S.types.find(x => x.overlay && (+e.ov[x.id] || 0) > 0); if (o) { col = o.color; cls = 'w' } }
      cells.push({ cls, col, t: k === tk });
    }
    return { m, first, cells };
  });
  const tiles = [[sh, tr('shiftsWord')], [nf(r2(hrs)), `${tr('netWord')} ${tr('h')}`], [vac, vt ? nm(vt) : '']];
  if (otY > 0 && otT) tiles.push([`${nf(r2(otY))} ${tr('h')}`, nm(otT)]);
  if (earn !== null) tiles.push([eur(earn), tr('earnNet'), true]);
  const q = tiles.length > 3;
  return <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 6 }}>
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 10, marginBottom: 12 }}>
      {tiles.map(([v, l, acc], i) => <Glass key={i} radius={20} style={{ flexBasis: q ? '47%' : '30%', flexGrow: 1, paddingHorizontal: 12, paddingVertical: 10 }}>
        <T w="b" size={20} color={acc ? c.accent : c.text}>{v}</T><Muted size={11}>{l}</Muted></Glass>)}
    </View>
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 10 }}>
      {months.map(({ m, first, cells }) => <Press key={m} onPress={() => onMonth(m)} scale={.97} style={{ flexBasis: '30%', flexGrow: 1 }}>
        <Glass radius={18} style={{ padding: 8 }}>
          <T w="b" size={12} style={{ marginBottom: 6, textTransform: 'capitalize' }}>{first.toLocaleDateString(LOC[LANG], { month: 'short' }).replace('.', '')}</T>
          <View style={{ flexDirection: 'row', flexWrap: 'wrap' }}>
            {cells.map((x, i) => <View key={i} style={{ width: `${100 / 7}%`, aspectRatio: 1, padding: 1 }}>
              <View style={[{ flex: 1, borderRadius: 3 }, x.e ? null : { backgroundColor: x.cls === 'w' ? x.col : x.cls === 'o' ? alpha(x.col, .38) : alpha(c.muted, .18) }, x.t && { borderWidth: 1.5, borderColor: c.text }]} />
            </View>)}
          </View>
        </Glass>
      </Press>)}
    </View>
  </ScrollView>;
}
