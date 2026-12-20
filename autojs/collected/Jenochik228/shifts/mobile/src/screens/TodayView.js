// «Сегодня»: карточка смены с циферблатом суток (его можно крутить пальцем), флип-часы и карусель сводки, ближайшие смены, заработок.
import React, { useEffect, useRef, useState } from 'react';
import { View, ScrollView } from 'react-native';
import Svg, { Circle, Path, Text as SText, Defs, LinearGradient, Stop, Rect } from 'react-native-svg';
import Animated, { useSharedValue, useAnimatedStyle, withTiming, withSequence, Easing, FadeIn, SlideInRight, SlideOutLeft } from 'react-native-reanimated';
import { Gesture, GestureDetector } from 'react-native-gesture-handler';
import * as Haptics from 'expo-haptics';
import { colors, FONT } from '../ui/theme';
import { T, Icon, Press, Muted } from '../ui/kit';
import { Glass } from './Chrome';
import { S, type, nm, fmt, pad, nf, times, dayHours, inkOn, alpha, mix, hhmm } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { nextShift, durTxt, daySegs, hh2 } from '../core/shifts';
import { sumItems } from '../core/stats';
import { earnOn, payDays } from '../core/pay';
import { eur } from '../core/sub';

/* ---------- карточка смены с циферблатом ---------- */
const DR = 54, DC = 85;
const dp = (r, h) => [DC + r * Math.sin(h / 24 * 2 * Math.PI), DC - r * Math.cos(h / 24 * 2 * Math.PI)];
const darc = (x, y) => { const [x0, y0] = dp(DR, x), [x1, y1] = dp(DR, Math.min(y, 23.99)); return `M${x0.toFixed(1)} ${y0.toFixed(1)}A${DR} ${DR} 0 ${(y - x) > 12 ? 1 : 0} 1 ${x1.toFixed(1)} ${y1.toFixed(1)}` };
function heroData(now, scr, real) {
  const k = fmt(now), e = S.days[k] || {}, t = e.t && type(e.t), nx = nextShift(now);
  const nowW = scr ? hhmm(now) : tr('nbNow');
  const rng = (a, b) => `${hhmm(a)}–${hhmm(b)}`;
  const when = a => fmt(new Date(now.getFullYear(), now.getMonth(), now.getDate() + 1)) === fmt(a) ? tr('nbTomorrow') : a.toLocaleDateString(LOC[LANG], { weekday: 'short', day: 'numeric', month: 'short' });
  let cap = '', main = tr('noShiftToday'), sub = '', color = '', btn = tr('add'), key = k;
  if (nx && (nx.a <= now || fmt(nx.a) === k)) {
    const live = nx.a <= now;
    color = nx.t.color; btn = tr('edit'); key = nx.k;
    cap = `${live ? nowW : tr('today')} · ${nm(nx.t)}`;
    main = live ? tr('nbEnds', { t: durTxt(nx.b - now) }) : tr('nbStarts', { t: durTxt(nx.a - now) });
    sub = rng(nx.a, nx.b);
  } else if (t && !t.overlay) {
    const tm = times(e, t), hh = dayHours(e, t), ot = Object.values(e.ov || {}).reduce((a, v) => a + (+v || 0), 0);
    cap = tr('today'); color = t.color; btn = tr('edit'); main = nm(t);
    sub = [tm ? `${tm[0]}–${tm[1]}` : '', hh ? `${nf(hh)} ${tr('h')}` : '', ot ? `+${nf(ot)} ${tr('h')}` : ''].filter(Boolean).join(' · ');
    if (!sub && e.note) sub = e.note;
    if (!sub && nx) sub = `${tr('nbNext')}: ${when(nx.a)}, ${rng(nx.a, nx.b)}`;
  } else if (S.types.some(x => x.overlay && (+(e.ov && e.ov[x.id]) || 0) > 0)) {
    const o = S.types.filter(x => x.overlay && (+(e.ov && e.ov[x.id]) || 0) > 0);
    cap = tr('today'); color = o[0].color; btn = tr('edit'); main = o.map(nm).join(', ');
    sub = o.map(x => `+${nf(+e.ov[x.id])} ${tr('h')}`).join(' · ');
    if (nx) sub += ` · ${tr('nbNext')}: ${when(nx.a)}`;
  } else if (nx) {
    color = nx.t.color; cap = `${tr('nbNext')} · ${nm(nx.t)}`;
    main = tr('nbStarts', { t: durTxt(nx.a - now) }); sub = `${when(nx.a)}, ${rng(nx.a, nx.b)}`;
  }
  return { k, key, cap, main, sub, color, btn, segs: daySegs(k) };
}
function Hero({ now, real, scr, setScrub, onOpen }) {
  const c = colors(), H = heroData(now, scr, real);
  const bc = H.color || c.accent, tc = inkOn(bc);
  const [box, setBox] = useState(null);
  const dialMin = (x, y, size) => { const dx = x - size / 2, dy = y - size / 2; let a = Math.atan2(dx, -dy); if (a < 0) a += 2 * Math.PI; return Math.round(a / (2 * Math.PI) * 288) * 5 };
  const g = Gesture.Pan().minDistance(0).runOnJS(true)
    .onBegin(e => { if (box) setScrub(dialMin(e.x, e.y, box)) })
    .onUpdate(e => { if (box) setScrub(dialMin(e.x, e.y, box)) });
  const nh = now.getHours() + now.getMinutes() / 60, [mx, my] = dp(DR, nh);
  const [rx, ry] = dp(DR, real.getHours() + real.getMinutes() / 60);
  return <View style={{ borderRadius: 30, overflow: 'hidden', borderWidth: 1, borderColor: 'rgba(255,255,255,.45)',
    shadowColor: bc, shadowOpacity: .35, shadowRadius: 22, shadowOffset: { width: 0, height: 18 }, elevation: 8, backgroundColor: bc }}>
    <Svg style={{ position: 'absolute', left: 0, top: 0, right: 0, bottom: 0 }} width="100%" height="100%">
      <Defs><LinearGradient id="hg" x1="0" y1="0" x2="1" y2="1"><Stop offset="0" stopColor={mix(bc, '#ffffff', .92)} /><Stop offset="1" stopColor={mix(bc, '#000000', .58)} /></LinearGradient>
        <LinearGradient id="hs" x1="0" y1="0" x2="0" y2="1"><Stop offset="0" stopColor="#fff" stopOpacity="0.2" /><Stop offset="1" stopColor="#fff" stopOpacity="0" /></LinearGradient></Defs>
      <Rect width="100%" height="100%" fill="url(#hg)" /><Rect width="100%" height="46%" fill="url(#hs)" />
    </Svg>
    <View style={{ paddingHorizontal: 18, paddingTop: 16, paddingBottom: 14 }}>
      <View style={{ flexDirection: 'row', justifyContent: 'space-between', alignItems: 'center', gap: 8 }}>
        <View style={{ maxWidth: '62%', backgroundColor: 'rgba(255,255,255,.24)', borderWidth: 1, borderColor: 'rgba(255,255,255,.35)', paddingHorizontal: 12, paddingVertical: 4, borderRadius: 99 }}>
          <T w="s" size={12} color={tc} lines={1}>{H.cap || ' '}</T></View>
        <View style={{ flexDirection: 'row', gap: 6 }}>
          {scr ? <Press onPress={() => setScrub(null)} style={pill}><T w="m" size={12} color={tc}>↺ {tr('nbNow')}</T></Press> : null}
          <Press onPress={() => onOpen(H.key)} style={pill}><T w="m" size={12} color={tc}>{H.btn}</T></Press>
        </View>
      </View>
      <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, marginTop: 6 }}>
        <View style={{ flex: 1, minWidth: 0 }}>
          <T w="b" size={26} color={tc} lines={2} adjustsFontSizeToFit minimumFontScale={.7} style={{ marginTop: 14, marginBottom: 4, letterSpacing: -.6, lineHeight: 30 }}>{H.main}</T>
          <T size={13} color={tc} style={{ opacity: .85 }} lines={2}>{H.sub || ' '}</T>
          <View style={{ gap: 3, marginTop: 8 }}>
            {H.segs.map((s, i) => <View key={i} style={{ flexDirection: 'row', alignItems: 'center', gap: 6 }}><View style={{ width: 14, height: 6, borderRadius: 3, backgroundColor: s.ot ? '#ffb27a' : tc }} /><T size={11} color={tc}>{s.n} {hh2(s.a)}–{hh2(s.b)}</T></View>)}
            <View style={{ flexDirection: 'row', alignItems: 'center', gap: 6 }}><View style={{ width: 10, height: 10, borderRadius: 5, backgroundColor: '#16161d', borderWidth: 2, borderColor: '#fff', marginHorizontal: 2 }} /><T size={11} color={tc}>{scr ? hhmm(now) : tr('nbNow')}</T></View>
            {scr ? <View style={{ flexDirection: 'row', alignItems: 'center', gap: 6 }}><View style={{ width: 10, height: 10, borderRadius: 5, borderWidth: 2, borderColor: tc, marginHorizontal: 2 }} /><T size={11} color={tc}>{tr('nbNow')} {hhmm(real)}</T></View> : null}
          </View>
        </View>
        <GestureDetector gesture={g}>
          <View onLayout={e => setBox(e.nativeEvent.layout.width)} style={{ width: 152, height: 152 }}>
            <Svg viewBox="0 0 170 170" width={152} height={152}>
              <Circle cx={DC} cy={DC} r={DR} fill="none" stroke={tc} strokeOpacity={.26} strokeWidth={14} />
              {H.segs.map((s, i) => <Path key={i} d={darc(s.a, s.b)} fill="none" stroke={s.ot ? '#ffb27a' : tc} strokeWidth={14} strokeLinecap="round" />)}
              {[0, 6, 12, 18].map(x => { const [tx, ty] = dp(DR + 19, x); return <SText key={x} x={tx} y={ty + 3.5} fill={tc} opacity={.85} fontSize={9} fontFamily={FONT.m} textAnchor="middle">{pad(x)}</SText> })}
              {scr ? <Circle cx={rx} cy={ry} r={5} fill="none" stroke={tc} strokeWidth={2.5} opacity={.85} /> : null}
              <SText x={DC} y={DC + 7} fill={tc} fontSize={21} fontFamily={FONT.b} textAnchor="middle">{hhmm(now)}</SText>
              <Circle cx={mx} cy={my} r={9} fill="#16161d" stroke="#fff" strokeWidth={4} />
            </Svg>
          </View>
        </GestureDetector>
      </View>
      {!scr ? <T size={11} color={tc} style={{ opacity: .72, marginTop: 6 }}>{tr('scrubHint')}</T> : null}
    </View>
  </View>;
}
const pill = { backgroundColor: 'rgba(255,255,255,.26)', borderRadius: 999, paddingHorizontal: 14, paddingVertical: 6 };

/* ---------- флип-часы ---------- */
function FlipDigit({ v, c }) {
  const [shown, setShown] = useState(v), [prev, setPrev] = useState(v);
  const rot = useSharedValue(0);
  useEffect(() => {
    if (v === shown) return;
    setPrev(shown); setShown(v); rot.value = 0;
    rot.value = withSequence(withTiming(-90, { duration: 230, easing: Easing.in(Easing.quad) }), withTiming(-180, { duration: 230, easing: Easing.out(Easing.quad) }));
  }, [v]);
  const top = useAnimatedStyle(() => ({ transform: [{ perspective: 220 }, { translateY: 9.5 }, { rotateX: Math.max(-90, rot.value) + 'deg' }, { translateY: -9.5 }], opacity: rot.value > -90 && rot.value < 0 ? 1 : 0 }));
  const bot = useAnimatedStyle(() => ({ transform: [{ perspective: 220 }, { translateY: -9.5 }, { rotateX: (rot.value <= -90 ? rot.value + 180 : 90) + 'deg' }, { translateY: 9.5 }], opacity: rot.value < -90 && rot.value > -180 ? 1 : 0 }));
  const half = (val, part, extra) => <View style={[{ position: 'absolute', left: 0, right: 0, height: 19, overflow: 'hidden', backgroundColor: c.bg2 },
    part === 't' ? { top: 0, borderTopLeftRadius: 6, borderTopRightRadius: 6, borderBottomWidth: .5, borderBottomColor: alpha(c.text, .16) } : { bottom: 0, borderBottomLeftRadius: 6, borderBottomRightRadius: 6 }, extra]}>
    <T w="b" size={27} style={{ height: 38, lineHeight: 38, textAlign: 'center', marginTop: part === 'b' ? -19 : 0 }}>{val}</T>
  </View>;
  if (shown === '') return <View style={{ width: 25, height: 38 }} />;
  return <View style={{ width: 25, height: 38 }}>
    {half(shown, 't')}{half(prev, 'b')}
    <Animated.View style={[{ position: 'absolute', left: 0, right: 0, top: 0, height: 19, zIndex: 3 }, top]}>{half(prev, 't', { position: 'relative' })}</Animated.View>
    <Animated.View style={[{ position: 'absolute', left: 0, right: 0, bottom: 0, height: 19, zIndex: 2 }, bot]}>{half(shown, 'b', { position: 'relative' })}</Animated.View>
  </View>;
}
const clkLoc = () => LANG === 'en' ? 'en-US' : LOC[LANG];
function clockParts(d) {
  let h12 = false; try { h12 = new Intl.DateTimeFormat(clkLoc(), { hour: 'numeric' }).resolvedOptions().hour12 } catch {}
  let h = d.getHours(), ap = '';
  if (h12) { ap = h < 12 ? 'AM' : 'PM'; h = h % 12 || 12 }
  const m = d.getMinutes();
  return { digits: [h12 ? (h >= 10 ? '1' : '') : String(Math.floor(h / 10)), String(h % 10), String(Math.floor(m / 10)), String(m % 10)], ap };
}
function Clock({ now, scr, onReset }) {
  const c = colors(), p = clockParts(now);
  return <View style={{ flex: 1, alignItems: 'center', justifyContent: 'center', gap: 7 }}>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 3 }}>
      <FlipDigit v={p.digits[0]} c={c} /><FlipDigit v={p.digits[1]} c={c} />
      <T w="b" size={24} style={{ opacity: .45, paddingBottom: 3 }}>:</T>
      <FlipDigit v={p.digits[2]} c={c} /><FlipDigit v={p.digits[3]} c={c} />
    </View>
    {scr ? <Press onPress={onReset}><T w="s" size={11} color={c.accent}>↺ {tr('nbNow')}</T></Press>
      : <Muted size={11}>{[p.ap, now.toLocaleDateString(clkLoc(), { weekday: 'short', day: 'numeric', month: 'short' })].filter(Boolean).join(' · ')}</Muted>}
  </View>;
}

/* ---------- карусель: часы → зарплата → цель → отпуск → свои элементы ---------- */
function Pager({ now, scr, setScrub, onOpenSum, menuOpen }) {
  const c = colors(), items = sumItems(), total = items.length + 1;
  const [i, setI] = useState(0), [dir, setDir] = useState(1);
  const pause = useRef(0), hold = useRef(null), base = useRef(0);
  const idx = i >= total ? 0 : i;
  const go = d => { setDir(d); setI(x => ((x >= total ? 0 : x) + d + total) % total) };
  useEffect(() => {
    const t = setInterval(() => { if (menuOpen.current || scr || Date.now() < pause.current) return; go(1) }, 4200);
    return () => clearInterval(t);
  }, [total, scr]);
  // свайп листает; удержание на часах (0,3 с) и движение пальцем — перемотка времени
  const g = Gesture.Pan().runOnJS(true).activateAfterLongPress(0).minDistance(0)
    .onBegin(e => { hold.current = { x: e.x, mode: null, t: setTimeout(() => { if (hold.current && !hold.current.mode && idx === 0) { hold.current.mode = 'scrub'; base.current = scr != null ? scr : now.getHours() * 60 + now.getMinutes(); Haptics.selectionAsync().catch(() => {}) } }, 300) } })
    .onUpdate(e => {
      const h = hold.current; if (!h) return;
      if (h.mode === 'scrub') { setScrub(Math.max(0, Math.min(1439, Math.round(base.current + e.translationX / 3)))); return }
      if (!h.mode && Math.abs(e.translationX) > 10) { h.mode = 'swipe'; clearTimeout(h.t) }
    })
    .onFinalize(e => {
      const h = hold.current; hold.current = null; if (!h) return; clearTimeout(h.t);
      if (h.mode === 'swipe' && Math.abs(e.translationX) >= 36) { pause.current = Date.now() + 9000; go(e.translationX < 0 ? 1 : -1) }
      else if (!h.mode) onOpenSum();
    });
  const it = idx > 0 ? items[idx - 1] : null, col = it && (it.color === 'accent' ? c.accent : it.color);
  return <GestureDetector gesture={g}>
    <View><Glass radius={24} style={{ marginTop: 10, height: 88, overflow: 'hidden' }}>
      <Animated.View key={idx + ':' + total} entering={dir > 0 ? SlideInRight.duration(330) : FadeIn.duration(300)} style={{ flex: 1 }}>
        {idx === 0 ? <Clock now={now} scr={scr} onReset={() => setScrub(null)} />
          : <View style={{ flex: 1, flexDirection: 'row', alignItems: 'center', gap: 14, padding: 12 }}>
            <View style={{ width: 40, height: 40, borderRadius: 20, backgroundColor: alpha(col.startsWith('#') ? col : '#4f6bff', .18), alignItems: 'center', justifyContent: 'center' }}><Icon n={it.icon} size={18} color={col} /></View>
            <View style={{ flex: 1, minWidth: 0 }}><Muted size={11} lines={1}>{it.label}</Muted><T w="s" size={21} lines={1} color={it.over ? c.red : c.text}>{it.value || '·'}</T></View>
          </View>}
      </Animated.View>
      <View style={{ position: 'absolute', right: 10, bottom: 8, flexDirection: 'row', gap: 4 }}>
        {Array.from({ length: total }, (_, k) => <View key={k} style={{ width: 5, height: 5, borderRadius: 3, backgroundColor: k === idx ? c.accent : c.line, transform: [{ scale: k === idx ? 1.25 : 1 }] }} />)}
      </View>
    </Glass></View>
  </GestureDetector>;
}

/* ---------- экран ---------- */
export function TodayView({ onDay, onOpenSum, menuOpen }) {
  const c = colors();
  const [tick, setTick] = useState(0), [scrub, setScrubV] = useState(null);
  const sT = useRef(0);
  useEffect(() => { const t = setInterval(() => setTick(x => x + 1), 1000); return () => clearInterval(t) }, []);
  const setScrub = v => { setScrubV(v); clearTimeout(sT.current); if (v != null) sT.current = setTimeout(() => setScrubV(null), 15000) };
  const real = new Date(), now = scrub != null ? new Date(real.getFullYear(), real.getMonth(), real.getDate(), 0, scrub) : real;
  // ближайшие дни с категорией или nadčas
  const today = new Date(real.getFullYear(), real.getMonth(), real.getDate()), rows = [];
  for (let i = 1; i <= 14 && rows.length < 4; i++) {
    const d = new Date(today.getFullYear(), today.getMonth(), today.getDate() + i), k = fmt(d), e = S.days[k]; if (!e) continue;
    const t = e.t && type(e.t), ovs = S.types.filter(o => o.overlay && (+(e.ov && e.ov[o.id]) || 0) > 0);
    if (!(t && !t.overlay) && !ovs.length) continue;
    const col = t && !t.overlay ? t.color : ovs[0].color, name = t && !t.overlay ? nm(t) : ovs.map(nm).join(', ');
    const tm = t && !t.overlay ? times(e, t) : null;
    const sub = [d.toLocaleDateString(LOC[LANG], { weekday: 'short' }), tm ? `${tm[0]}–${tm[1]}` : '', ovs.length && t && !t.overlay ? ovs.map(o => `+${nf(+e.ov[o.id])} ${tr('h')}`).join(' ') : ''].filter(Boolean).join(' · ');
    rows.push({ k, d, col, name, sub, i });
  }
  let earn = null;
  if (earnOn()) { const k = fmt(real), ym = k.slice(0, 7), D = payDays(ym, S.pay); let so = 0; for (const d in D.net) if (d <= k) so += D.net[d]; earn = [D.net[k] || 0, so, D.C.net] }
  return <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 6 }}>
    <Hero now={now} real={real} scr={scrub != null} setScrub={setScrub} onOpen={onDay} />
    <Pager now={now} scr={scrub} setScrub={setScrub} onOpenSum={onOpenSum} menuOpen={menuOpen} />
    {earn ? <Glass radius={20} style={{ marginTop: 12, paddingHorizontal: 16, paddingVertical: 10, flexDirection: 'row', justifyContent: 'space-between', gap: 10 }}>
      {[[earn[0], 'earnToday'], [earn[1], 'earnSoFar'], [earn[2], 'earnMonth']].map(([v, l]) => <View key={l}><T w="b" size={18} color={c.accent}>{eur(v)}</T><Muted size={12}>{tr(l)}</Muted></View>)}
    </Glass> : null}
    <T w="b" size={16} style={{ marginTop: 16, marginBottom: 8, marginHorizontal: 2 }}>{tr('nextTitle')}</T>
    {rows.length ? rows.map(r => <Press key={r.k} onPress={() => onDay(r.k)} scale={.98}><Glass radius={20} style={{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingHorizontal: 12, paddingVertical: 9, marginBottom: 8 }}>
      <View style={{ width: 44, height: 44, borderRadius: 14, backgroundColor: r.col, alignItems: 'center', justifyContent: 'center', shadowColor: r.col, shadowOpacity: .38, shadowRadius: 7, shadowOffset: { width: 0, height: 6 }, elevation: 3 }}>
        <T w="b" size={16} color={inkOn(r.col)}>{r.d.getDate()}</T></View>
      <View style={{ flex: 1 }}><T w="s" size={14}>{r.name}</T><Muted size={12}>{r.sub}</Muted></View>
      <Muted size={12}>{r.i === 1 ? tr('nbTomorrow') : tr('fanDays', { n: r.i })}</Muted>
    </Glass></Press>)
      : <Glass radius={20} style={{ padding: 12 }}><Muted center>{tr('nextNone')}</Muted></Glass>}
  </ScrollView>;
}
