// Каркас главного экрана: фон с мягкими цветными пятнами, шапка, нижние вкладки, сообщение с «Отменить».
import React, { useEffect, useRef, useState } from 'react';
import { View, StyleSheet, useWindowDimensions } from 'react-native';
import Svg, { Defs, RadialGradient, Stop, Rect } from 'react-native-svg';
import Animated, { useSharedValue, useAnimatedStyle, withTiming, FadeIn, FadeInDown, FadeOutDown } from 'react-native-reanimated';
import { smooth, springy, SPR_IN } from '../ui/motion';
import { colors } from '../ui/theme';
import { T, Icon, IconBtn, Press, Muted } from '../ui/kit';
import { tr, LOC, LANG } from '../core/i18n';
import { V, VIEWS, isoWeek } from '../core/view';
import { setToastHandler, undo, hist } from '../core/store';
import { A, avLetter, profAv } from '../core/account';
import { aiaOn, premiumOn } from '../core/sub';
import { Avatar } from './Avatar';

/* ---------- фон ---------- */
export function Background() {
  const c = colors(), { width, height } = useWindowDimensions();
  const blobs = c.oled
    ? [[.1, 0, .6, .3, 'rgb(196,106,18)', .14], [1, 1, .5, .3, c.accent, .16]]
    : c.dark
      ? [[.08, 0, .7, .38, 'rgb(196,106,18)', .3], [1, .22, .6, .4, c.accent, .34], [.15, 1, .7, .4, 'rgb(19,152,114)', .24], [1, 1, .5, .35, 'rgb(176,44,122)', .22]]
      : [[.08, 0, .7, .38, 'rgb(255,176,96)', .34], [1, .22, .6, .4, c.accent, .3], [.15, 1, .7, .4, 'rgb(70,217,174)', .26], [1, 1, .5, .35, 'rgb(255,127,192)', .2]];
  return <Svg style={StyleSheet.absoluteFill} width={width} height={height}>
    <Defs>{blobs.map(([x, y, rx, ry, col, op], i) => <RadialGradient key={i} id={'g' + i} cx={x * width} cy={y * height} rx={rx * width} ry={ry * height} gradientUnits="userSpaceOnUse">
      <Stop offset="0" stopColor={col} stopOpacity={op} /><Stop offset="0.7" stopColor={col} stopOpacity={0} /></RadialGradient>)}</Defs>
    <Rect x="0" y="0" width={width} height={height} fill={c.bg} />
    {blobs.map((_, i) => <Rect key={i} x="0" y="0" width={width} height={height} fill={`url(#g${i})`} />)}
  </Svg>;
}
// стеклянная карточка (как .glass на сайте)
export function Glass({ style, children, radius = 22 }) {
  const c = colors();
  return <View style={[{ backgroundColor: c.glass, borderRadius: radius, borderWidth: 1, borderColor: c.glassB, shadowColor: c.dark ? '#000' : '#28286e', shadowOpacity: c.dark ? .35 : .12, shadowRadius: 14, shadowOffset: { width: 0, height: 10 }, elevation: 3 }, style]}>{children}</View>;
}

/* ---------- шапка ---------- */
export function Header({ onPrev, onNext, onMenu, onAcc, menuOpen }) {
  const c = colors();
  let title = '', sub = '';
  const shortM = d => d.toLocaleDateString(LOC[LANG], { month: 'short' }).replace('.', '');
  if (V.view === 'today') { title = tr('today'); sub = new Date().toLocaleDateString(LOC[LANG], { weekday: 'long', day: 'numeric', month: 'long' }) }
  else if (V.view === 'week') {
    const a = V.weekStart, b = new Date(a.getFullYear(), a.getMonth(), a.getDate() + 6);
    title = a.getMonth() === b.getMonth() ? `${a.getDate()}–${b.toLocaleDateString(LOC[LANG], { day: 'numeric', month: 'long' })}` : `${a.getDate()} ${shortM(a)} – ${b.getDate()} ${shortM(b)}`;
    sub = `${tr('weekWord')} ${isoWeek(a)}`;
  } else if (V.view === 'year') { title = String(V.yearY); sub = tr('tabYear') }
  else { title = V.cur.toLocaleDateString(LOC[LANG], { month: 'long' }); sub = String(V.cur.getFullYear()) }
  if (V.view !== 'week') title = title.charAt(0).toUpperCase() + title.slice(1);
  const rot = useSharedValue(0);
  useEffect(() => { rot.value = springy(menuOpen ? 180 : 0, .6) }, [menuOpen]);
  const gear = useAnimatedStyle(() => ({ transform: [{ rotate: rot.value + 'deg' }] }));
  const known = A.acct && aiaOn(), pro = known && premiumOn();
  return <View style={{ flexDirection: 'row', alignItems: 'flex-end', gap: 8, marginTop: 2, marginBottom: 6 }}>
    <Animated.View key={V.view + title} entering={FadeIn.duration(180)} style={{ flex: 1, minWidth: 0 }}>
      <Muted size={12} style={{ letterSpacing: .5 }} lines={1}>{sub}</Muted>
      <T w="b" size={30} lines={1} adjustsFontSizeToFit minimumFontScale={.5} style={{ letterSpacing: -.6, lineHeight: 34 }}>{title}</T>
    </Animated.View>
    {V.view !== 'today' ? <View style={{ flexDirection: 'row', gap: 8 }}>
      <GlassBtn n="chevL" onPress={onPrev} /><GlassBtn n="chevR" onPress={onNext} />
    </View> : null}
    {A.acct ? <Press onPress={onAcc} style={{ alignItems: 'center' }}>
      <Avatar size={44} />
      {known ? <View style={{ position: 'absolute', bottom: -7, alignSelf: 'center', paddingHorizontal: 6, borderRadius: 999, backgroundColor: pro ? c.accent : c.card, borderWidth: 1, borderColor: pro ? c.accent : c.line }}>
        <T w="b" size={8.5} color={pro ? '#fff' : c.muted} style={{ lineHeight: 13 }}>{pro ? 'PRO' : 'Standard'}</T></View> : null}
    </Press> : null}
    <Press onPress={onMenu} style={{ width: 44, height: 44, borderRadius: 22, backgroundColor: menuOpen ? c.accentSoft : c.glass, borderWidth: 1, borderColor: menuOpen ? c.accent : c.glassB, alignItems: 'center', justifyContent: 'center' }}>
      <Animated.View style={gear}><Icon n="gear" size={22} /></Animated.View>
    </Press>
  </View>;
}
function GlassBtn({ n, onPress }) {
  const c = colors();
  return <Press onPress={onPress} hitSlop={4} style={{ width: 44, height: 44, borderRadius: 22, backgroundColor: c.glass, borderWidth: 1, borderColor: c.glassB, alignItems: 'center', justifyContent: 'center' }}>
    <Icon n={n} size={20} />
  </Press>;
}

/* ---------- нижние вкладки ---------- */
const TAB_ICONS = ['clock', 'list', 'calendar', 'chart'];
export function Tabs({ onTab }) {
  const c = colors();
  const [w, setW] = useState(0);
  const i = VIEWS.indexOf(V.view), x = useSharedValue(0);
  useEffect(() => { if (w) x.value = springy(i * ((w - 10) / 4)) }, [i, w]);
  const ind = useAnimatedStyle(() => ({ transform: [{ translateX: x.value }] }));
  const names = { today: tr('today'), week: tr('tabWeek'), month: tr('tabMonth'), year: tr('tabYear') };
  return <Glass radius={28} style={{ marginTop: 8, padding: 5 }}>
    <View onLayout={e => setW(e.nativeEvent.layout.width + 10)} style={{ flexDirection: 'row' }}>
      {w ? <Animated.View style={[{ position: 'absolute', top: 0, bottom: 0, left: 0, width: (w - 10) / 4, borderRadius: 22, backgroundColor: c.accentSoft }, ind]} /> : null}
      {VIEWS.map((v, k) => {
        const on = v === V.view;
        return <Press key={v} onPress={() => onTab(v)} style={{ flex: 1, alignItems: 'center', paddingTop: 7, paddingBottom: 6, gap: 2 }}>
          <Icon n={TAB_ICONS[k]} size={21} color={on ? c.accent : c.muted} />
          <T w="s" size={11} color={on ? c.accent : c.muted} lines={1}>{names[v]}</T>
        </Press>;
      })}
    </View>
  </Glass>;
}

/* ---------- сообщение внизу ---------- */
export function Toast() {
  const c = colors();
  const [t, setT] = useState(null);
  const tm = useRef(0);
  useEffect(() => {
    setToastHandler(x => { setT(x); clearTimeout(tm.current); tm.current = setTimeout(() => setT(null), x.ms) });
    return () => setToastHandler(null);
  }, []);
  if (!t) return null;
  return <View pointerEvents="box-none" style={[StyleSheet.absoluteFill, { justifyContent: 'flex-end', alignItems: 'center', paddingBottom: 96 }]}>
    <Animated.View key={t.at} entering={FadeInDown.springify().damping(SPR_IN.damping)} exiting={FadeOutDown.duration(200)}
      style={{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingLeft: 16, paddingRight: t.undo ? 6 : 16, paddingVertical: 10, borderRadius: 24, backgroundColor: c.text, maxWidth: '92%',
        shadowColor: '#000', shadowOpacity: .3, shadowRadius: 15, shadowOffset: { width: 0, height: 10 }, elevation: 10 }}>
      <T size={14} color={c.bg} style={{ flexShrink: 1 }}>{t.msg}</T>
      {t.undo && hist.length ? <Press onPress={() => { setT(null); undo() }} style={{ paddingHorizontal: 10, paddingVertical: 6 }}>
        <T w="b" size={14} color={c.dark ? '#3b54e0' : c.accent}>{tr('undo')}</T></Press> : null}
    </Animated.View>
  </View>;
}
