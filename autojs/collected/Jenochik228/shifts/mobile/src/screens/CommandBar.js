// Строка «скажи, что поставить» и окно предпросмотра над ней: что и на какие дни поставится (или выбор дней).
import React, { useState } from 'react';
import { View, TextInput, Keyboard } from 'react-native';
import Animated, { FadeIn, FadeInDown, FadeOutDown, ZoomIn, SlideInRight, SlideInLeft } from 'react-native-reanimated';
import { SPR_IN } from '../ui/motion';
import { colors, FONT } from '../ui/theme';
import { T, Icon, Press, tap } from '../ui/kit';
import { Glass } from './Chrome';
import { S, type, fmt, parse, toast } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { cmdPrepare, cmdTitle, cmdWorth, cmdApply, hasShift } from '../core/command';

export function CommandBar() {
  const c = colors();
  const [txt, setTxt] = useState(''), [p, setP] = useState(null), [dir, setDir] = useState(0), [n, setN] = useState(0);
  const submit = () => {
    if (!txt.trim()) return;
    const r = cmdPrepare(txt);
    if (r.err) { toast(tr(r.err), false); return }
    Keyboard.dismiss(); setDir(0); setP(r.p);
  };
  const ok = () => { if (cmdApply(p)) { setTxt(''); setP(null) } };
  const close = () => setP(null);
  let preview = null;
  if (p) {
    const count = p.needPick ? p.sel.size : p.keys.length, w = cmdWorth(p), red = p.clear;
    const title = w > 0 ? cmdTitle(p).replace(/:?\s*$/, ` (≈ +${w} €):`) : cmdTitle(p);
    const col = red ? '#ef4444' : p.t.color;
    let body;
    if (p.needPick) {
      const y = p.pm.y, m = p.pm.m, first = new Date(y, m, 1), lead = (first.getDay() + 6) % 7, dim = new Date(y, m + 1, 0).getDate(), tk = fmt(new Date());
      const cells = [];
      for (let i = 0; i < lead; i++) cells.push(null);
      for (let d = 1; d <= dim; d++) cells.push(fmt(new Date(y, m, d)));
      const flip = d => { const o = new Date(y, m + d, 1); setDir(d); setP({ ...p, pm: { y: o.getFullYear(), m: o.getMonth() } }) };
      body = <View>
        <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between', marginBottom: 6 }}>
          <Press onPress={() => flip(-1)} style={navB}><Icon n="chevL" size={16} color="#fff" /></Press>
          <T w="s" size={13} color="#fff" style={{ textTransform: 'capitalize' }}>{first.toLocaleDateString(LOC[LANG], { month: 'long', year: 'numeric' })}</T>
          <Press onPress={() => flip(1)} style={navB}><Icon n="chevR" size={16} color="#fff" /></Press>
        </View>
        <Animated.View key={y + '-' + m} entering={dir > 0 ? SlideInRight.duration(240) : dir < 0 ? SlideInLeft.duration(240) : undefined} style={{ flexDirection: 'row', flexWrap: 'wrap' }}>
          {Array.from({ length: 7 }, (_, i) => <T key={'h' + i} size={10} color="rgba(255,255,255,.7)" style={{ width: `${100 / 7}%`, textAlign: 'center', textTransform: 'capitalize' }}>{new Date(2024, 0, 1 + i).toLocaleDateString(LOC[LANG], { weekday: 'short' })}</T>)}
          {cells.map((k, i) => {
            if (!k) return <View key={'e' + i} style={{ width: `${100 / 7}%` }} />;
            const on = p.sel.has(k), e = S.days[k], ex = e && e.t && type(e.t), dis = p.clear && !hasShift(k);
            return <View key={k} style={{ width: `${100 / 7}%`, padding: 2 }}>
              <Animated.View entering={dir === 0 ? ZoomIn.delay(60 + i * 8).springify().damping(SPR_IN.damping) : undefined}>
                <Press disabled={dis} onPress={() => { const s = new Set(p.sel); s.has(k) ? s.delete(k) : s.add(k); setP({ ...p, sel: s }); setN(x => x + 1) }} scale={.88}
                  style={{ aspectRatio: 1, borderRadius: 999, alignItems: 'center', justifyContent: 'center', backgroundColor: on ? col : 'rgba(255,255,255,.14)', transform: [{ scale: on ? 1.12 : 1 }],
                    borderWidth: on ? 2 : k === tk ? 1.5 : 0, borderColor: on ? '#fff' : 'rgba(255,255,255,.7)', borderStyle: !on && k === tk ? 'dashed' : 'solid', opacity: dis ? .28 : 1 }}>
                  <T w="s" size={13} color="#fff">{+k.slice(8)}</T>
                  {ex ? <View style={{ position: 'absolute', bottom: 3, width: 5, height: 5, borderRadius: 3, backgroundColor: ex.color }} /> : null}
                </Press>
              </Animated.View>
            </View>;
          })}
        </Animated.View>
      </View>;
    } else body = <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 6 }}>
      {p.keys.map((k, i) => <Animated.View key={k} entering={ZoomIn.delay(60 + i * 30).springify().damping(SPR_IN.damping)} style={{ paddingHorizontal: 10, paddingVertical: 3, borderRadius: 99, backgroundColor: col }}>
        <T w="s" size={12} color="#fff">{parse(k).toLocaleDateString(LOC[LANG], { day: 'numeric', month: 'short' })}</T></Animated.View>)}
    </View>;
    preview = <Animated.View entering={FadeInDown.springify().damping(SPR_IN.damping + 2)} exiting={FadeOutDown.duration(200)}
      style={{ position: 'absolute', left: 0, right: 0, bottom: 64, backgroundColor: 'rgba(20,22,40,.9)', borderRadius: 22, padding: 14, borderWidth: 1, borderColor: red ? 'rgba(239,68,68,.55)' : 'rgba(255,255,255,.2)',
        shadowColor: '#0a0a28', shadowOpacity: .4, shadowRadius: 20, shadowOffset: { width: 0, height: 20 }, elevation: 12 }}>
      <T w="s" size={13} color="#fff" style={{ marginBottom: 8 }}>{title}</T>
      {body}
      <View style={{ flexDirection: 'row', gap: 8, marginTop: 10 }}>
        <Animated.View>
          <Press disabled={!count} onPress={ok} style={[pbtn, { backgroundColor: red ? '#ef4444' : c.accent }]}><T w="s" size={13} color="#fff">{tr(red ? 'cmdClrOk' : 'cmdOk')}{p.needPick ? ` (${count})` : ''}</T></Press>
        </Animated.View>
        <Press onPress={close} style={[pbtn, { backgroundColor: 'rgba(255,255,255,.16)' }]}><T w="s" size={13} color="#fff">{tr('cmdNo')}</T></Press>
      </View>
    </Animated.View>;
  }
  return <View>
    {preview}
    <Glass radius={22} style={{ marginTop: 8, flexDirection: 'row', alignItems: 'center', gap: 8, paddingVertical: 5, paddingRight: 5, paddingLeft: 14 }}>
      <Icon n="sparkles" size={18} color={c.accent} />
      <TextInput value={txt} onChangeText={setTxt} onSubmitEditing={submit} placeholder={tr('cmdPh')} placeholderTextColor={c.muted} returnKeyType="go" maxLength={120}
        style={{ flex: 1, fontFamily: FONT.r, fontSize: 15, color: c.text, paddingVertical: 8 }} />
      <Press onPress={submit} disabled={!txt.trim()} style={{ width: 38, height: 38, borderRadius: 19, alignItems: 'center', justifyContent: 'center', backgroundColor: txt.trim() ? c.accent : c.accentSoft }}>
        <Icon n="arrowUp" size={18} color={txt.trim() ? '#fff' : c.accent} /></Press>
    </Glass>
  </View>;
}
const navB = { width: 30, height: 30, borderRadius: 15, alignItems: 'center', justifyContent: 'center', backgroundColor: 'rgba(255,255,255,.16)' };
const pbtn = { borderRadius: 99, paddingHorizontal: 16, paddingVertical: 9 };
