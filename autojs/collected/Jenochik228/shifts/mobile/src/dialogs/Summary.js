// Шторка «Сводка» (все плитки карусели), настройка сводки со своими элементами, календарь друга на месяц.
import React, { useState } from 'react';
import { View } from 'react-native';
import Animated, { ZoomOut, LinearTransition, FadeIn, useSharedValue, useAnimatedStyle, withRepeat, withTiming, withDelay } from 'react-native-reanimated';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, IconBtn, Muted, Sec, Row, Input, Switch, Seg, Field } from '../ui/kit';
import { Sheet, DHead } from '../ui/Sheet';
import { openDlg, closeDlg } from '../ui/nav';
import { ask } from './Ask';
import { fmt, parse, alpha, nf } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { monthLabel } from '../core/view';
import { sumItems, fanCfg, fanRemove, fanRestore, fanBuiltins, fanHide, fanSaveItem, fanDelItem, countTxt, FAN_MAX, FAN_ICONS, FAN_COLORS } from '../core/stats';
import { paidOn } from '../core/sub';
import { F, friendInfo } from '../core/friends';

const col = (c, x) => x === 'accent' ? c.accent : x;
// действие плитки: раздел, к которому она относится
function act(a, k) {
  if (a === 'pay') { if (!paidOn()) openDlg('sub'); else openDlg('pay') }
  else if (a === 'goal') { if (!paidOn()) openDlg('sub'); else openDlg('menu', { page: 'goal' }) }
  else if (a === 'bal') openDlg('menu', { page: 'bal' });
  else if (a && a.startsWith('edit:')) openDlg('fan', { id: a.slice(5) });
}
function Wiggle({ on, i, children }) {
  const r = useSharedValue(0);
  React.useEffect(() => { r.value = on ? withDelay(i % 2 ? 250 : 0, withRepeat(withTiming(1, { duration: 500 }), -1, true)) : withTiming(0) }, [on]);
  const st = useAnimatedStyle(() => ({ transform: [{ rotate: (on ? -1.2 + r.value * 2.4 : 0) + 'deg' }] }));
  return <Animated.View style={st}>{children}</Animated.View>;
}
export function SumSheet({ d }) {
  const c = colors();
  const [edit, setEdit] = useState(false);
  const items = sumItems(), cfg = fanCfg();
  return <Sheet d={d}>
    <DHead title={tr('sumTitle')} right={<Row gap={4} wrap={false}>
      <Press onPress={() => setEdit(!edit)} style={{ paddingHorizontal: 14, paddingVertical: 6, borderRadius: 999, backgroundColor: edit ? c.accentSoft : c.bg2 }}><T w="m" size={13} color={edit ? c.accent : c.text}>{edit ? tr('done') : tr('edit')}</T></Press>
      <IconBtn n="gear" kind="ghost" iconSize={18} onPress={() => { closeDlg('sum'); setTimeout(() => openDlg('fan', { back: true }), 200) }} />
    </Row>} />
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 10 }}>
      {items.map((it, i) => <Animated.View key={it.id} exiting={ZoomOut.duration(260)} layout={LinearTransition.springify().damping(20)} style={{ flexBasis: '47%', flexGrow: 1 }}>
        <Wiggle on={edit} i={i}>
          <Press onPress={() => { if (edit) { if (it.custom) { closeDlg('sum'); setTimeout(() => openDlg('fan', { id: it.act.slice(5), back: true }), 200) } return } closeDlg('sum'); setTimeout(() => act(it.act), 200) }} scale={.97}
            style={{ backgroundColor: c.bg2, borderRadius: 18, padding: 12, minHeight: 92, justifyContent: 'space-between' }}>
            <View style={{ width: 28, height: 28, borderRadius: 14, backgroundColor: alpha(col(c, it.color), .18), alignItems: 'center', justifyContent: 'center' }}><Icon n={it.icon} size={16} color={col(c, it.color)} /></View>
            <View><Muted size={11} lines={1}>{it.label}</Muted><T w="s" size={17} lines={1} color={it.over ? c.red : c.text}>{it.value || '·'}</T></View>
          </Press>
          {edit ? <Press onPress={() => fanRemove(it.id)} style={{ position: 'absolute', top: -6, right: -6, width: 26, height: 26, borderRadius: 13, backgroundColor: '#e5484d', borderWidth: 2, borderColor: c.card, alignItems: 'center', justifyContent: 'center' }}><Icon n="x" size={12} color="#fff" sw={3} /></Press> : null}
        </Wiggle>
      </Animated.View>)}
      <Press disabled={cfg.items.length >= FAN_MAX} onPress={() => { closeDlg('sum'); setTimeout(() => openDlg('fan', { id: 'new', back: true }), 200) }} style={{ flexBasis: '47%', flexGrow: 1, minHeight: 92, borderRadius: 18, borderWidth: 1.5, borderColor: c.line, borderStyle: 'dashed', alignItems: 'center', justifyContent: 'center', gap: 4 }}>
        <Icon n="plus" size={18} color={c.muted} /><Muted size={12}>{tr('fanOwn')}</Muted></Press>
    </View>
    {edit && cfg.hide.length ? <Btn kind="ghost" title={`${tr('sumRestore')} (${cfg.hide.length})`} onPress={fanRestore} style={{ marginTop: 12, borderWidth: 1.5, borderColor: c.line }} /> : null}
  </Sheet>;
}

export function FanSheet({ d }) {
  const c = colors(), cfg = fanCfg(), id = d.props.id;
  const ex = id && id !== 'new' && cfg.items.find(x => x.id === id);
  const [form, setForm] = useState(ex ? { ...ex } : id === 'new' && cfg.items.length < FAN_MAX ? { id: '', kind: 'note', title: '', text: '', date: '', icon: 'star', color: FAN_COLORS[0] } : null);
  const [dt, setDt] = useState(form && form.date ? form.date.split('-').reverse().join('.') : '');
  const set = p => setForm({ ...form, ...p });
  const leave = () => { closeDlg('fan'); if (d.props.back) setTimeout(() => openDlg('sum'), 260) };
  if (form) {
    const okDate = /^\d{4}-\d{2}-\d{2}$/.test(form.date || '');
    return <Sheet d={d}>
      <DHead title={tr('fanEdit')} />
      <Seg value={form.kind} onChange={k => set({ kind: k })} options={[['note', tr('fanNote')], ['count', tr('fanCount')]]} />
      <Field label={tr('fanTitleLbl')}><Input value={form.title} onChangeText={v => set({ title: v })} maxLength={24} /></Field>
      {form.kind === 'note' ? <Field label={tr('fanTextLbl')}><Input value={form.text} onChangeText={v => set({ text: v })} maxLength={80} /></Field>
        : <Field label={tr('fanDateLbl')}><Input value={dt} keyboardType="number-pad" placeholder="31.12.2026" maxLength={10} onChangeText={v => {
          const dg = v.replace(/\D/g, '').slice(0, 8), f = dg.length > 4 ? dg.slice(0, 2) + '.' + dg.slice(2, 4) + '.' + dg.slice(4) : dg.length > 2 ? dg.slice(0, 2) + '.' + dg.slice(2) : dg;
          setDt(f); set({ date: dg.length === 8 ? `${dg.slice(4)}-${dg.slice(2, 4)}-${dg.slice(0, 2)}` : '' });
        }} />{okDate ? <Muted style={{ marginTop: 4 }}>{countTxt(form.date)}</Muted> : null}</Field>}
      <Sec title={tr('fanIcon')}><Row gap={8}>{FAN_ICONS.map(n => <Press key={n} onPress={() => set({ icon: n })} style={{ width: 42, height: 42, borderRadius: 21, alignItems: 'center', justifyContent: 'center', backgroundColor: form.icon === n ? c.accentSoft : c.bg2, borderWidth: 1, borderColor: form.icon === n ? c.accent : c.line }}><Icon n={n} size={20} /></Press>)}</Row></Sec>
      <Sec title={tr('fanColor')}><Row gap={10}>{FAN_COLORS.map(cc => <Press key={cc} onPress={() => set({ color: cc })} style={{ width: 38, height: 38, borderRadius: 19, backgroundColor: cc, alignItems: 'center', justifyContent: 'center', borderWidth: form.color === cc ? 3 : 0, borderColor: c.card }}>{form.color === cc ? <Icon n="check" size={16} color="#fff" sw={2.6} /> : null}</Press>)}</Row></Sec>
      <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
        <Btn title={tr('payBack')} onPress={() => ex || id === 'new' ? leave() : setForm(null)} />
        <Btn kind="primary" title={tr('fanSave')} disabled={!form.title.trim() || (form.kind === 'count' && !okDate)} onPress={() => { fanSaveItem(form); if (id) leave(); else setForm(null) }} />
      </View>
    </Sheet>;
  }
  return <Sheet d={d}>
    <DHead title={tr('fanEdit')} />
    <Muted>{tr('fanHint')}</Muted>
    <Sec title={tr('fanShow')}>{fanBuiltins().map(([bid, l]) => <View key={bid} style={{ flexDirection: 'row', alignItems: 'center', gap: 12, paddingVertical: 12, borderBottomWidth: 1, borderBottomColor: c.line }}>
      <T style={{ flex: 1 }}>{l}</T><Switch value={!cfg.hide.includes(bid)} onChange={v => fanHide(bid, !v)} /></View>)}</Sec>
    <Sec title={tr('fanMine')}>
      {cfg.items.length ? cfg.items.map(it => <View key={it.id} style={{ flexDirection: 'row', alignItems: 'center', gap: 10, paddingVertical: 12, borderBottomWidth: 1, borderBottomColor: c.line }}>
        <View style={{ width: 36, height: 36, borderRadius: 18, backgroundColor: alpha(it.color, .16), alignItems: 'center', justifyContent: 'center' }}><Icon n={it.icon} size={18} color={it.color} /></View>
        <View style={{ flex: 1 }}><T w="s" size={14}>{it.title}</T><Muted size={12} lines={1}>{it.kind === 'count' ? countTxt(it.date) : it.text}</Muted></View>
        <IconBtn n="edit" kind="ghost" iconSize={16} onPress={() => setForm({ ...it })} />
        <IconBtn n="trash" kind="ghost" iconSize={16} color={c.danger} onPress={async () => { if (await ask(tr('fanDelQ', { n: it.title }), { danger: true, ok: tr('delete') })) fanDelItem(it.id) }} />
      </View>) : <Muted>{tr('fanEmpty')}</Muted>}
      <Btn kind="primary" icon="plus" title={tr('fanAdd')} disabled={cfg.items.length >= FAN_MAX} style={{ marginTop: 10 }} onPress={() => setForm({ id: '', kind: 'note', title: '', text: '', date: '', icon: 'star', color: FAN_COLORS[0] })} />
    </Sec>
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
      <Btn title={tr('fanReset')} onPress={fanRestore} /><Btn kind="primary" title={tr('done')} onPress={leave} />
    </View>
  </Sheet>;
}

/* ---------- календарь друга ---------- */
export function FrCalSheet({ d }) {
  const c = colors(), f = F.list.find(x => x.id === d.props.id);
  const [m, setM] = useState(() => { const n = new Date(); return new Date(n.getFullYear(), n.getMonth(), 1) }), [sel, setSel] = useState(fmt(new Date()));
  if (!f) return <Sheet d={d}><Muted>—</Muted></Sheet>;
  const info = friendInfo(f), y = m.getFullYear(), mo = m.getMonth(), lead = (new Date(y, mo, 1).getDay() + 6) % 7, dim = new Date(y, mo + 1, 0).getDate(), tk = fmt(new Date());
  const used = new Map(), cells = [];
  for (let i = 0; i < lead; i++) cells.push(null);
  for (let dd = 1; dd <= dim; dd++) { const k = fmt(new Date(y, mo, dd)), x = info[k]; if (x && x.t) used.set(x.t.n + x.t.c, x.t); if (x) x.ot.forEach(o => used.set(o.t.n + o.t.c, o.t)); cells.push(k) }
  const s = sel && sel.startsWith(fmt(m).slice(0, 7)) ? sel : null, x = s && info[s];
  return <Sheet d={d}>
    <DHead title={<Row gap={8} wrap={false}><View style={{ width: 36, height: 36, borderRadius: 18, backgroundColor: c.accent, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={15} color="#fff">{([...f.n][0] || '?').toUpperCase()}</T></View><T w="b" size={18} lines={1} style={{ flex: 1 }}>{f.n}</T></Row>} />
    <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between', marginBottom: 10 }}>
      <IconBtn n="chevL" onPress={() => setM(new Date(y, mo - 1, 1))} /><T w="s" style={{ textTransform: 'capitalize' }}>{monthLabel(m)}</T><IconBtn n="chevR" onPress={() => setM(new Date(y, mo + 1, 1))} />
    </View>
    <Animated.View key={y + '-' + mo} entering={FadeIn.duration(250)} style={{ flexDirection: 'row', flexWrap: 'wrap' }}>
      {Array.from({ length: 7 }, (_, i) => <T key={'h' + i} size={10} muted style={{ width: `${100 / 7}%`, textAlign: 'center', textTransform: 'capitalize' }}>{new Date(2024, 0, 1 + i).toLocaleDateString(LOC[LANG], { weekday: 'short' })}</T>)}
      {cells.map((k, i) => {
        if (!k) return <View key={'e' + i} style={{ width: `${100 / 7}%` }} />;
        const xi = info[k], t = xi && xi.t, oh = xi ? xi.ot.reduce((a, o) => a + o.h, 0) : 0;
        return <View key={k} style={{ width: `${100 / 7}%`, padding: 3 }}>
          <Press onPress={() => setSel(k)} scale={.9} style={[{ aspectRatio: 1, borderRadius: 999, alignItems: 'center', justifyContent: 'center' },
            t ? (t.w ? { backgroundColor: t.c } : { backgroundColor: alpha(t.c, .16), borderWidth: 2, borderColor: t.c }) : null,
            k === sel && { borderWidth: 2, borderColor: c.text }, k === tk && !t && { borderWidth: 1.5, borderColor: c.muted }]}>
            <T w="m" size={13} color={t && t.w ? '#fff' : c.text}>{+k.slice(8)}</T>
            {oh ? <View style={{ position: 'absolute', right: -4, top: -4, paddingHorizontal: 3, borderRadius: 8, backgroundColor: xi.ot[0].t.c }}><T w="b" size={8} color="#fff">+{nf(oh)}</T></View> : null}
          </Press>
        </View>;
      })}
    </Animated.View>
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 6, columnGap: 14, marginTop: 10 }}>
      {[...used.values()].map(t => <Row key={t.n + t.c} gap={5} wrap={false}><View style={[{ width: 10, height: 10, borderRadius: 5 }, t.w || t.ov ? { backgroundColor: t.c } : { borderWidth: 2, borderColor: t.c }]} /><Muted size={12}>{t.n || t.s}</Muted></Row>)}
    </View>
    <Sec title={s ? parse(s).toLocaleDateString(LOC[LANG], { weekday: 'short', day: 'numeric', month: 'short' }) : tr('frCalPick')}>
      {s ? (x && (x.t || x.ot.length) ? <View style={{ gap: 6 }}>
        {x.t ? <Row wrap={false}><View style={{ width: 10, height: 10, borderRadius: 5, backgroundColor: x.t.c }} /><T w="s">{x.t.n || x.t.s}</T>{(x.s && x.e) || (x.t.a && x.t.b) ? <Muted>{x.s && x.e ? `${x.s}–${x.e}` : `${x.t.a}–${x.t.b}`}</Muted> : null}</Row> : null}
        {x.ot.map((o, i) => <Row key={i} wrap={false}><View style={{ width: 10, height: 10, borderRadius: 5, backgroundColor: o.t.c }} /><T w="s">{o.t.n || o.t.s}</T><Muted>+{nf(o.h)} {tr('h')}</Muted></Row>)}
      </View> : <Muted>{tr('frCalNone')}</Muted>) : null}
    </Sec>
    {f.live ? <Muted style={{ marginTop: 10 }}>{f.gone ? tr('frGone') : tr('frLiveTag')}</Muted> : null}
  </Sheet>;
}
