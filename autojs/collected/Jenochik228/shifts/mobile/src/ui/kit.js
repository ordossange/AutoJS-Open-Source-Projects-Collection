// Базовые элементы интерфейса в стиле сайта: текст, иконки, кнопки, переключатели, поля, строки списков.
import React, { useState, useEffect, useRef } from 'react';
import { Text, View, Pressable, TextInput, StyleSheet, Platform } from 'react-native';
import Animated, { useSharedValue, useAnimatedStyle, withTiming } from 'react-native-reanimated';
import { smooth, springy } from './motion';
import { SvgXml } from 'react-native-svg';
import * as Haptics from 'expo-haptics';
import { ICONS } from './icons';
import { colors, FONT } from './theme';
import { alpha } from '../core/store';

export const tap = () => { if (Platform.OS !== 'web') Haptics.selectionAsync().catch(() => {}) };

/* ---------- текст ---------- */
// w: r — обычный, m — средний, s — полужирный, b — жирный, x — очень жирный
export function T({ w = 'r', size = 15, color, muted, style, children, lines, center, ...p }) {
  const c = colors();
  const fam = { r: FONT.r, m: FONT.m, s: 'Geologica_600SemiBold', b: FONT.b, x: 'Geologica_800ExtraBold' }[w];
  return <Text {...p} numberOfLines={lines} style={[{ fontFamily: fam, fontSize: size, color: color || (muted ? c.muted : c.text), lineHeight: Math.round(size * 1.38) }, center && { textAlign: 'center' }, style]}>{children}</Text>;
}
export const Muted = ({ style, ...p }) => <T size={13} muted style={style} {...p} />;
// текст перевода с разметкой сайта: <b>жирное</b> и списки <ol><li>…</li></ol>
export function Rich({ text, size = 15, muted, style, center }) {
  const c = colors();
  const s = String(text || '');
  const parts = [];
  const re = /<ol>([\s\S]*?)<\/ol>/g; let last = 0, m;
  while ((m = re.exec(s))) { if (m.index > last) parts.push({ t: s.slice(last, m.index) }); parts.push({ ol: [...m[1].matchAll(/<li>([\s\S]*?)<\/li>/g)].map(x => x[1]) }); last = re.lastIndex }
  if (last < s.length) parts.push({ t: s.slice(last) });
  const inline = (txt, key) => {
    const bits = txt.split(/(<b>[\s\S]*?<\/b>)/g).filter(Boolean);
    return <T key={key} size={size} muted={muted} center={center} style={style}>{bits.map((b, i) => b.startsWith('<b>') ? <T key={i} w="s" size={size}>{b.slice(3, -4)}</T> : b.replace(/<br\s*\/?>/g, '\n'))}</T>;
  };
  return <View>{parts.map((p, i) => p.ol
    ? <View key={i} style={{ marginTop: 6 }}>{p.ol.map((li, j) => <View key={j} style={{ flexDirection: 'row', gap: 6, marginVertical: 2 }}><T size={size - 1} muted>{j + 1}.</T><View style={{ flex: 1 }}>{inline(li, j)}</View></View>)}</View>
    : inline(p.t, i))}</View>;
}

/* ---------- иконка ---------- */
export function Icon({ n, size = 20, color, sw = 1.9 }) {
  const c = color || colors().text;
  const xml = `<svg viewBox="0 0 24 24" width="${size}" height="${size}" fill="none" stroke="${c}" stroke-width="${sw}" stroke-linecap="round" stroke-linejoin="round">${(ICONS[n] || '').replace(/currentColor/g, c)}</svg>`;
  return <SvgXml xml={xml} width={size} height={size} />;
}

/* ---------- нажимаемое с лёгким «вдавливанием» ---------- */
const APress = Animated.createAnimatedComponent(Pressable);
export function Press({ onPress, onLongPress, disabled, style, children, scale = .96, haptic = true, hitSlop, ...p }) {
  const v = useSharedValue(1);
  const st = useAnimatedStyle(() => ({ transform: [{ scale: v.value }] }));
  // стиль целиком на самом нажимаемом элементе: flex, размеры и отступы работают как у обычного View
  const flat = StyleSheet.flatten(style) || {};
  const { transform, ...rest } = flat;
  return <APress {...p} hitSlop={hitSlop} disabled={disabled} onLongPress={onLongPress}
    onPressIn={() => { v.value = withTiming(scale, { duration: 90 }) }} onPressOut={() => { v.value = springy(1, 1.4) }}
    onPress={e => { if (haptic) tap(); onPress && onPress(e) }}
    style={[rest, transform ? { transform } : null, st, disabled && { opacity: .45 }]}>{children}</APress>;
}

/* ---------- кнопки ---------- */
// kind: primary | danger | ghost | soft | (обычная)
export function Btn({ title, icon, onPress, kind, disabled, style, full, small, color, textStyle }) {
  const c = colors();
  const bg = kind === 'primary' ? (color || c.accent) : kind === 'ghost' ? 'transparent' : kind === 'soft' ? c.accentSoft : c.card;
  const fg = kind === 'primary' ? '#fff' : kind === 'danger' ? c.danger : kind === 'soft' ? c.accent : c.text;
  return <Press onPress={onPress} disabled={disabled} style={[{ flexDirection: 'row', alignItems: 'center', justifyContent: 'center', gap: 6, minHeight: small ? 34 : 44,
    paddingHorizontal: small ? 12 : 16, borderRadius: 999, backgroundColor: bg, borderWidth: 1, borderColor: kind === 'primary' ? bg : kind === 'ghost' || kind === 'soft' ? 'transparent' : c.line },
    kind === 'primary' && { shadowColor: bg, shadowOpacity: .3, shadowRadius: 10, shadowOffset: { width: 0, height: 4 }, elevation: 3 }, full && { alignSelf: 'stretch' }, style]}>
    {icon ? <Icon n={icon} size={16} color={fg} /> : null}
    {title != null ? <T w={kind === 'primary' ? 's' : 'm'} size={small ? 13 : 15} color={fg} style={textStyle}>{title}</T> : null}
  </Press>;
}
export function IconBtn({ n, onPress, size = 44, kind, color, style, iconSize = 20, disabled }) {
  const c = colors();
  const bg = kind === 'ghost' ? 'transparent' : kind === 'primary' ? c.accent : kind === 'soft' ? c.accentSoft : c.card;
  return <Press onPress={onPress} disabled={disabled} hitSlop={6} style={[{ width: size, height: size, borderRadius: size / 2, alignItems: 'center', justifyContent: 'center', backgroundColor: bg,
    borderWidth: kind === 'ghost' || kind === 'soft' ? 0 : 1, borderColor: c.line }, style]}>
    <Icon n={n} size={iconSize} color={color || (kind === 'primary' ? '#fff' : kind === 'danger' ? c.danger : c.text)} />
  </Press>;
}

/* ---------- переключатели ---------- */
export function Switch({ value, onChange, disabled }) {
  const c = colors();
  const x = useSharedValue(value ? 18 : 0);
  useEffect(() => { x.value = springy(value ? 18 : 0, 1.2) }, [value]);
  const knob = useAnimatedStyle(() => ({ transform: [{ translateX: x.value }] }));
  return <Pressable disabled={disabled} hitSlop={8} onPress={() => { tap(); onChange(!value) }}
    style={{ width: 46, height: 28, borderRadius: 14, backgroundColor: value ? c.accent : alpha(c.muted, .4), opacity: disabled ? .4 : 1 }}>
    <Animated.View style={[{ position: 'absolute', left: 3, top: 3, width: 22, height: 22, borderRadius: 11, backgroundColor: '#fff', shadowColor: '#000', shadowOpacity: .3, shadowRadius: 2, shadowOffset: { width: 0, height: 1 }, elevation: 2 }, knob]} />
  </Pressable>;
}
// круглая галочка
export function Check({ value, onChange, label, sub, style }) {
  const c = colors();
  return <Press onPress={() => onChange(!value)} scale={.98} style={[{ flexDirection: 'row', gap: 10, alignItems: 'flex-start' }, style]}>
    <View style={{ width: 22, height: 22, borderRadius: 11, borderWidth: 2, borderColor: value ? c.accent : alpha(c.muted, .55), backgroundColor: value ? c.accent : 'transparent', alignItems: 'center', justifyContent: 'center', marginTop: 1 }}>
      {value ? <Icon n="check" size={14} color="#fff" sw={3} /> : null}
    </View>
    {label != null ? <View style={{ flex: 1 }}><T size={14}>{label}</T>{sub ? <Muted>{sub}</Muted> : null}</View> : null}
  </Press>;
}
// сегменты: options — [[значение, подпись, иконка?]]
export function Seg({ value, options, onChange, style }) {
  const c = colors();
  return <View style={[{ flexDirection: 'row', flexWrap: 'wrap', alignSelf: 'flex-start', backgroundColor: c.bg2, borderWidth: 1, borderColor: c.line, borderRadius: 999, padding: 3 }, style]}>
    {options.map(([v, l, ic]) => {
      const on = v === value;
      return <Press key={String(v)} onPress={() => onChange(v)} style={[{ flexDirection: 'row', alignItems: 'center', gap: 5, paddingHorizontal: 13, minHeight: 36, borderRadius: 999 },
        on && { backgroundColor: c.card, shadowColor: '#141e3c', shadowOpacity: .1, shadowRadius: 6, shadowOffset: { width: 0, height: 2 }, elevation: 2 }]}>
        {ic ? <Icon n={ic} size={15} color={on ? c.text : c.muted} /> : null}
        <T w={on ? 's' : 'm'} size={13} color={on ? c.text : c.muted}>{l}</T>
      </Press>;
    })}
  </View>;
}

/* ---------- поля ввода ---------- */
export function Input({ value, onChangeText, style, numeric, multiline, ...p }) {
  const c = colors();
  const [focus, setFocus] = useState(false);
  return <TextInput value={value == null ? '' : String(value)} onChangeText={onChangeText} placeholderTextColor={alpha(c.muted, .8) || c.muted}
    keyboardType={numeric ? 'decimal-pad' : p.keyboardType} multiline={multiline} onFocus={e => { setFocus(true); p.onFocus && p.onFocus(e) }} onBlur={e => { setFocus(false); p.onBlur && p.onBlur(e) }}
    {...p} style={[{ fontFamily: FONT.r, fontSize: 16, color: c.text, backgroundColor: c.bg2, borderWidth: 1, borderColor: focus ? c.accent : c.line, borderRadius: 16,
      paddingHorizontal: 12, paddingVertical: Platform.OS === 'ios' ? 11 : 8, minHeight: 44 }, multiline && { minHeight: 80, textAlignVertical: 'top' }, style]} />;
}
// число: показываем с запятой, сохраняем по окончании ввода
export function NumInput({ value, onCommit, placeholder, style, step }) {
  const [t, setT] = useState(value == null || value === '' ? '' : String(value).replace('.', ','));
  const last = useRef(value);
  useEffect(() => { if (value !== last.current) { last.current = value; setT(value == null || value === '' ? '' : String(value).replace('.', ',')) } }, [value]);
  const commit = () => { const v = parseFloat(String(t).replace(',', '.')); const val = isNaN(v) ? '' : v; last.current = val; onCommit(val) };
  return <Input value={t} onChangeText={setT} onEndEditing={commit} onBlur={commit} numeric placeholder={placeholder} style={style} returnKeyType="done" />;
}
// время ЧЧ:ММ: цифры вводятся подряд, двоеточие ставится само
export function TimeInput({ value, onChange, style, placeholder = '--:--' }) {
  const [t, setT] = useState(value || '');
  const last = useRef(value);
  useEffect(() => { if (value !== last.current) { last.current = value; setT(value || '') } }, [value]);
  const set = raw => {
    const d = raw.replace(/\D/g, '').slice(0, 4);
    const v = d.length > 2 ? d.slice(0, 2) + ':' + d.slice(2) : d;
    setT(v);
    if (d.length === 4) { const h = +d.slice(0, 2), m = +d.slice(2); if (h < 24 && m < 60) { last.current = v; onChange(v) } }
    else if (!d.length) { last.current = ''; onChange('') }
  };
  return <Input value={t} onChangeText={set} keyboardType="number-pad" placeholder={placeholder} maxLength={5} style={[{ width: 84, textAlign: 'center' }, style]} />;
}
export function Field({ label, tip, children, style }) {
  return <View style={[{ marginTop: 12 }, style]}>
    <View style={{ flexDirection: 'row', alignItems: 'center', marginBottom: 4 }}><T w="s" size={12} muted style={{ flexShrink: 1 }}>{label}</T>{tip}</View>
    {children}
  </View>;
}

/* ---------- блоки ---------- */
export function Sec({ title, first, children, style, right }) {
  return <View style={[{ marginTop: first ? 0 : 18 }, style]}>
    {title ? <View style={{ flexDirection: 'row', alignItems: 'center', marginBottom: 8 }}><T w="s" size={12} muted style={{ flex: 1, letterSpacing: .7, textTransform: 'uppercase' }}>{title}</T>{right}</View> : null}
    {children}
  </View>;
}
export const Row = ({ style, children, wrap = true, gap = 8 }) => <View style={[{ flexDirection: 'row', alignItems: 'center', gap, flexWrap: wrap ? 'wrap' : 'nowrap' }, style]}>{children}</View>;
export function Line({ kind = 'warn', icon, children, style }) {
  const c = colors();
  const bg = kind === 'ok' ? alpha('#10b981', .18) : alpha('#f59e0b', .18);
  return <View style={[{ marginTop: 8, paddingHorizontal: 12, paddingVertical: 8, borderRadius: 16, backgroundColor: bg, flexDirection: 'row', gap: 6 }, style]}>
    {icon ? <View style={{ marginTop: 1 }}><Icon n={icon} size={16} /></View> : null}
    <View style={{ flex: 1 }}>{typeof children === 'string' ? <T size={13}>{children}</T> : children}</View>
  </View>;
}
// строка-раздел меню: значок в кружке, название, подсказка, стрелка
export function NavRow({ icon, label, hint, lock, onPress, style }) {
  const c = colors();
  return <Press onPress={onPress} scale={.98} style={[{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 22, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }, style]}>
    <View style={{ width: 38, height: 38, borderRadius: 19, backgroundColor: c.accentSoft, alignItems: 'center', justifyContent: 'center' }}><Icon n={icon} size={20} color={c.accent} /></View>
    <T w="s" style={{ flex: 1 }} lines={1}>{label}</T>
    {lock ? <ProTag lock /> : hint ? <Muted lines={1} style={{ maxWidth: '40%' }}>{hint}</Muted> : null}
    <Icon n="chevR" size={16} color={c.muted} />
  </Press>;
}
export function ProTag({ lock, text = 'PRO' }) {
  const c = colors();
  return <View style={{ flexDirection: 'row', alignItems: 'center', gap: 3, backgroundColor: c.accentSoft, borderRadius: 999, paddingHorizontal: 8, paddingVertical: 2 }}>
    {lock ? <Icon n="lock" size={11} color={c.accent} /> : null}<T w="b" size={11} color={c.accent}>{text}</T>
  </View>;
}
// строка выбора: круглый код слева, название и подпись, галочка у выбранного
export function LRow({ code, codeEl, title, sub, on, onPress, right, codeBg, codeColor, style, check = true }) {
  const c = colors();
  return <Press onPress={onPress} scale={.98} style={[{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 22,
    backgroundColor: on ? c.accentSoft : c.card, borderWidth: 1, borderColor: on ? c.accent : c.line }, style]}>
    <View style={{ width: 40, height: 40, borderRadius: 20, backgroundColor: codeBg || c.accentSoft, alignItems: 'center', justifyContent: 'center' }}>
      {codeEl || <T w="b" size={12} color={codeColor || c.accent}>{code}</T>}
    </View>
    <View style={{ flex: 1, minWidth: 0 }}><T w="s" lines={1}>{title}</T>{sub ? <Muted size={12} lines={2}>{sub}</Muted> : null}</View>
    {right}
    {check && on ? <View style={{ width: 24, height: 24, borderRadius: 12, backgroundColor: c.accent, alignItems: 'center', justifyContent: 'center' }}><Icon n="check" size={14} color="#fff" sw={2.6} /></View> : null}
  </Press>;
}
export function Chip({ label, on, dot, onPress, style }) {
  const c = colors();
  return <Press onPress={onPress} style={[{ flexDirection: 'row', alignItems: 'center', gap: 6, paddingHorizontal: 12, minHeight: 36, borderRadius: 999,
    backgroundColor: on ? c.accentSoft : c.bg2, borderWidth: 1, borderColor: on ? c.accent : c.line }, style]}>
    {dot ? <View style={{ width: 9, height: 9, borderRadius: 5, backgroundColor: dot }} /> : null}
    <T w="m" size={13} color={on ? c.accent : c.text}>{label}</T>
  </Press>;
}
export function Dot({ color, label, size = 30 }) {
  return <View style={{ minWidth: size, height: size, borderRadius: 999, paddingHorizontal: 4, backgroundColor: color, alignItems: 'center', justifyContent: 'center' }}>
    <T w="b" size={13} color="#fff">{label}</T>
  </View>;
}
// строка «название … значение» (расчёт зарплаты, статистика)
export function PR({ l, sub, v, tot, neg, style }) {
  const c = colors();
  return <View style={[{ flexDirection: 'row', justifyContent: 'space-between', gap: 12, paddingVertical: 8, paddingHorizontal: 4, borderBottomWidth: tot ? 0 : StyleSheet.hairlineWidth * 2, borderBottomColor: c.line }, style]}>
    <T size={14} w={tot ? 'b' : 'r'} style={{ flex: 1 }}>{l}{sub ? <T size={12} muted>{'  ' + sub}</T> : null}</T>
    <T size={14} w={tot ? 'b' : 's'} color={neg ? c.red : c.text}>{v}</T>
  </View>;
}
export const Stat = ({ v, l, color, big, sub }) => {
  const c = colors();
  return <View style={{ flexGrow: 1, flexBasis: '45%', backgroundColor: big ? c.accentSoft : c.bg2, borderRadius: 20, paddingHorizontal: 12, paddingVertical: 10 }}>
    <T w="b" size={22} color={color}>{v}</T><Muted>{l}</Muted>{sub ? <Muted size={12}>{sub}</Muted> : null}
  </View>;
};
// «i» с подсказкой: нажали — под полем раскрылся текст
export function Tip({ k, open, onToggle }) {
  const c = colors();
  return <Press onPress={onToggle} hitSlop={12} style={{ width: 20, height: 20, borderRadius: 10, marginLeft: 6, backgroundColor: open ? c.accent : c.accentSoft, alignItems: 'center', justifyContent: 'center' }}>
    <T w="b" size={12} color={open ? '#fff' : c.accent} style={{ lineHeight: 14 }}>i</T>
  </Press>;
}
export function TipBox({ title, text }) {
  const c = colors();
  return <View style={{ marginTop: 8, paddingHorizontal: 14, paddingVertical: 11, borderRadius: 18, backgroundColor: c.accentSoft }}>
    <T w="b" size={11} color={c.accent} style={{ letterSpacing: .6, textTransform: 'uppercase' }}>{title}</T><T size={13}>{text}</T>
  </View>;
}
