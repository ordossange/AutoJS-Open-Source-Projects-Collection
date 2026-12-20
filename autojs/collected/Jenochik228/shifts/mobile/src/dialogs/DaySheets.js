// Шторка дня (выбрал категорию — готово), окно «Подробнее» (время, nadčas, заметка) и выбор эмодзи.
import React, { useState, useRef } from 'react';
import { View } from 'react-native';
import Animated, { FadeIn, FadeOut, LinearTransition } from 'react-native-reanimated';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, IconBtn, Muted, Sec, Row, Input, TimeInput, NumInput, Check, Seg, Line, LRow } from '../ui/kit';
import { Sheet, DHead, useSheet } from '../ui/Sheet';
import { openDlg, closeDlg } from '../ui/nav';
import { S, type, nm, sh, parse, nf, times, dayHours, typeNet, isWork, alpha, hhmm, timeInfo, toast } from '../core/store';
import { tr, LOC, LANG } from '../core/i18n';
import { holidayOf } from '../core/holidays';
import { otSpan, otDefaultStart } from '../core/shifts';
import { isBrig, brigHides, isLong, tplList, tplLabel, tplNet, tplApply, tplAddTimes, tplDelete, toggleBusy, MAX_SHIFT } from '../core/brigade';
import { earnOn, payWhatIf, dayWith, dayWithout } from '../core/pay';
import { setCat, setCatTime, clearShift, setTime, resetTime, setOverlay, delOverlay, setNote, EMOJIS, EMO, setEmoji, addCustomEmoji, delMyEmoji } from '../core/day';
import { friendsDay } from '../core/friends';
import { span } from '../core/store';

const dayTitle = k => parse(k).toLocaleDateString(LOC[LANG], { weekday: 'long', day: 'numeric', month: 'long' });
function HolNote({ k }) { const h = holidayOf(k); return h ? <T w="m" size={13} color="#e5484d" style={{ marginTop: -6, marginBottom: 12 }}>{tr('holiday')}: {h}</T> : null }
function CurShift({ color, title, sub }) {
  const c = colors();
  return <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, marginBottom: 12, paddingHorizontal: 14, paddingVertical: 9, borderRadius: 18, backgroundColor: c.accentSoft }}>
    <View style={{ width: 10, height: 10, borderRadius: 5, backgroundColor: color }} /><T w="b">{title}</T><Muted style={{ marginLeft: 'auto' }}>{sub}</Muted>
  </View>;
}
// кнопка эмодзи дня: сами эмодзи — в отдельной шторке
function EmoBtn({ k, e }) {
  const c = colors();
  return <LRow check={false} onPress={() => openDlg('emo', { k })} codeBg={c.bg2} codeEl={e.emo ? <T size={22}>{e.emo}</T> : <Icon n="smile" size={22} color={c.accent} />}
    title={tr('emoTitle')} sub={e.emo ? tr('emoChange') : tr('emoNone')} right={<Icon n="chevR" size={16} color={c.muted} />} style={{ marginTop: 10 }} />;
}
function FriendsDay({ k }) {
  const c = colors(), x = friendsDay(k); if (!x) return null;
  return <View style={{ flexDirection: 'row', gap: 8, marginBottom: 12, padding: 10, borderRadius: 16, backgroundColor: c.bg2 }}>
    <Icon n="users" size={16} color={c.muted} />
    <View style={{ flex: 1, gap: 4 }}>
      {x.free.length ? <T size={13}><T w="b" size={13}>{tr('frFreeDay')}:</T> {x.free.join(', ')}</T> : null}
      {x.busy.length ? <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 6, alignItems: 'center' }}><T w="b" size={13}>{tr('frBusyDay')}:</T>
        {x.busy.map((b, i) => <View key={i} style={{ flexDirection: 'row', alignItems: 'center', gap: 4 }}><T size={13}>{b.n}</T><View style={{ minWidth: 24, height: 22, borderRadius: 11, paddingHorizontal: 5, backgroundColor: b.c, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={11} color="#fff">{b.l}</T></View></View>)}</View> : null}
    </View>
  </View>;
}

/* ---------- шторка дня ---------- */
export function CatSheet({ d }) {
  const c = colors(), k = d.props.k, e = S.days[k] || {};
  const [qt, setQt] = useState(null), [qs, setQs] = useState(''), [qe, setQe] = useState(''), [tplEdit, setTplEdit] = useState(false), [ta, setTa] = useState('08:00'), [tb, setTb] = useState('16:00');
  const close = () => closeDlg('cat');
  const main = S.types.filter(t => !t.overlay && !brigHides(t));
  const extra = !!e.note || !!(e.ov && Object.keys(e.ov).length);
  const ct = e.t && type(e.t), cur = ct && !ct.overlay ? { t: ct, tm: times(e, ct), h: dayHours(e, ct) } : null;
  const otl = Object.keys(e.ov || {}).map(id => { const t2 = type(id), sp = t2 && otSpan(k, e, id); return sp ? { t: t2, a: sp[0], b: sp[1], h: +e.ov[id] } : null }).filter(Boolean);
  const wi = earnOn(), base = wi ? payWhatIf({ [k]: dayWithout(k) }) : 0;
  const openQt = t => {
    if (qt === t.id) { setQt(null); return }
    const tm = e.t === t.id ? times(e, t) : (t.start && t.end ? [t.start, t.end] : ['', '']);
    setQs(tm[0] || ''); setQe(tm[1] || ''); setQt(t.id);
  };
  const qType = qt && type(qt);
  return <Sheet d={d}>
    <DHead title={dayTitle(k)} />
    <HolNote k={k} />
    {cur ? <CurShift color={cur.t.color} title={cur.tm ? `${cur.tm[0]}–${cur.tm[1]}` : nm(cur.t)} sub={`${cur.h ? nf(cur.h) + ' ' + tr('h') : tr('noHours')}${e.auto ? ' · ' + tr('autoTag') : ''}`} /> : null}
    {otl.map((o, i) => <CurShift key={i} color={o.t.color} title={`${hhmm(o.a)}–${hhmm(o.b)}`} sub={`${nm(o.t)} · ${nf(o.h)} ${tr('h')}`} />)}
    <FriendsDay k={k} />
    <View style={{ flexDirection: 'row', flexWrap: 'wrap', gap: 8 }}>
      {main.map(t => {
        const worth = wi && isWork(t) ? Math.round(payWhatIf({ [k]: dayWith(k, t) }) - base) : 0;
        const on = e.t === t.id, tm = on ? times(e, t) : (t.start && t.end ? [t.start, t.end] : null), hh = on ? dayHours(e, t) : typeNet(t);
        const dots = isWork(t);
        return <View key={t.id} style={{ flexBasis: '47%', flexGrow: 1 }}>
          <Press onPress={() => { setCat(k, t.id); close() }} scale={.97} style={{ flexDirection: 'row', alignItems: 'center', gap: 8, paddingVertical: 10, paddingLeft: 12, paddingRight: dots ? 36 : 12, borderRadius: 20,
            borderWidth: 1.5, borderColor: on && !e.auto ? t.color : alpha(t.color, .4), backgroundColor: alpha(t.color, on && !e.auto ? .22 : .1) }}>
            <View style={{ minWidth: 30, height: 30, paddingHorizontal: 4, borderRadius: 15, backgroundColor: t.color, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={13} color="#fff">{sh(t)}</T></View>
            <View style={{ flex: 1, minWidth: 0 }}>
              <T w="m" size={14} lines={1}>{nm(t)}</T>
              <Muted size={12} lines={2}>{tm ? tm[0] + '–' + tm[1] + ' · ' : ''}{hh ? nf(hh) + ' ' + tr('h') : tr('noHours')}{worth > 0 ? <T w="s" size={12} color={c.accent}> · ≈ {worth} €</T> : null}</Muted>
            </View>
          </Press>
          {dots ? <Press onPress={() => openQt(t)} hitSlop={6} style={{ position: 'absolute', top: 4, right: 4, width: 30, height: 30, borderRadius: 15, alignItems: 'center', justifyContent: 'center', backgroundColor: qt === t.id ? t.color : 'transparent' }}>
            <Icon n="dotsv" size={18} color={qt === t.id ? '#fff' : c.muted} /></Press> : null}
        </View>;
      })}
    </View>
    {qType ? <Animated.View entering={FadeIn.duration(260)} exiting={FadeOut.duration(160)} layout={LinearTransition} style={{ marginTop: 10, paddingHorizontal: 14, paddingVertical: 12, borderRadius: 20, backgroundColor: c.bg2, borderWidth: 1, borderColor: alpha(qType.color, .45) }}>
      <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, marginBottom: 10 }}>
        <View style={{ minWidth: 28, height: 28, borderRadius: 14, paddingHorizontal: 4, backgroundColor: qType.color, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={12} color="#fff">{sh(qType)}</T></View>
        <T w="s" style={{ flex: 1 }}>{tr('qtTitle', { c: nm(qType) })}</T>
      </View>
      {isBrig() ? <Row style={{ marginBottom: 10 }} gap={6}>{tplList().map((x, i) => <Press key={i} onPress={() => { setQs(x.s); setQe(x.e) }} style={{ paddingHorizontal: 12, paddingVertical: 6, borderRadius: 99, backgroundColor: c.card, borderWidth: 1, borderColor: c.line }}><T size={13}>{tplLabel(x)}</T></Press>)}</Row> : null}
      <Row wrap={false}><TimeInput value={qs} onChange={setQs} /><T>–</T><TimeInput value={qe} onChange={setQe} /><Muted style={{ flexShrink: 1 }}>{qs && qe ? timeInfo(qs, qe, qType) : ''}</Muted></Row>
      {qs && qe && isLong(qs, qe) ? <Line>{tr('maxShift')}</Line> : null}
      <Row style={{ marginTop: 10 }}>
        <Btn kind="primary" icon="check" title={tr('qtSet')} onPress={() => { if (setCatTime(k, qt, qs, qe)) close() }} disabled={!qs || !qe} />
        <Btn kind="ghost" title={tr('cancel')} onPress={() => setQt(null)} />
      </Row>
    </Animated.View> : null}
    {isBrig() ? <View style={{ marginTop: 10 }}>
      <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between' }}><Muted>{tr('tplTitle')}</Muted>
        <IconBtn n="edit" size={36} iconSize={16} kind={tplEdit ? 'soft' : 'ghost'} onPress={() => setTplEdit(!tplEdit)} /></View>
      <Row gap={6} style={{ marginTop: 4 }}>
        {tplList().map((x, i) => <View key={i}>
          <Press onPress={() => { if (tplApply(k, i)) close() }} style={{ paddingHorizontal: 14, paddingVertical: 6, borderRadius: 99, backgroundColor: c.bg2, borderWidth: 1, borderColor: c.line }}>
            <T w="s" size={14}>{span(x.s, x.e) > MAX_SHIFT ? '⚠ ' : ''}{tplLabel(x)}</T><Muted size={11}>{nf(tplNet(x))} {tr('h')}</Muted>
          </Press>
          {tplEdit ? <Press onPress={() => tplDelete(i)} style={{ position: 'absolute', right: -4, top: -4, width: 20, height: 20, borderRadius: 10, backgroundColor: c.card, borderWidth: 1, borderColor: c.line, alignItems: 'center', justifyContent: 'center' }}><Icon n="x" size={10} /></Press> : null}
        </View>)}
        <Press onPress={() => { if (toggleBusy(k)) close() }} style={{ flexDirection: 'row', alignItems: 'center', gap: 4, paddingHorizontal: 14, paddingVertical: 10, borderRadius: 99, backgroundColor: e.busy ? c.accentSoft : c.bg2, borderWidth: 1, borderColor: e.busy ? c.accent : c.line }}>
          <Icon n="ban" size={16} /><T size={14}>{tr('tplBusy')}</T></Press>
      </Row>
      {tplEdit ? <Row wrap={false} style={{ marginTop: 6 }}><TimeInput value={ta} onChange={setTa} /><T>–</T><TimeInput value={tb} onChange={setTb} />
        <Btn kind="primary" title={tr('tplAdd')} onPress={() => { if (!tplAddTimes(ta, tb)) toast(tr('tplExists'), false) }} /></Row> : null}
    </View> : null}
    <EmoBtn k={k} e={e} />
    <View style={{ flexDirection: 'row', justifyContent: 'space-between', gap: 8, marginTop: 20 }}>
      <Btn icon="more" title={tr('moreBtn') + (extra ? ' ●' : '')} onPress={() => { close(); setTimeout(() => openDlg('day', { k }), 160) }} />
      {e.t ? <Btn kind="danger" title={tr('clearShift')} onPress={() => { clearShift(k); close() }} /> : null}
    </View>
  </Sheet>;
}

/* ---------- «Подробнее» ---------- */
function OvRow({ k, e, t }) {
  const c = colors(), has = e.ov && e.ov[t.id] !== undefined;
  const [h, setH] = useState(has ? e.ov[t.id] : t.hours), [per, setPer] = useState((e.ovp && e.ovp[t.id]) || (e.t === 'n' ? 'n' : 'd'));
  const [st, setSt] = useState((e.ovs && e.ovs[t.id]) || hhmm(otDefaultStart(k, e, t.id))), [rem, setRem] = useState(!!(e.ovr && e.ovr[t.id]));
  return <View style={{ marginTop: 8, padding: 10, borderRadius: 20, backgroundColor: c.bg2, gap: 8 }}>
    <Row>
      <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, flex: 1, minWidth: 130, paddingHorizontal: 10, paddingVertical: 8, borderRadius: 18, borderWidth: 1.5, borderColor: alpha(t.color, .4), backgroundColor: alpha(t.color, .1) }}>
        <View style={{ minWidth: 30, height: 30, borderRadius: 15, paddingHorizontal: 4, backgroundColor: t.color, alignItems: 'center', justifyContent: 'center' }}><T w="b" size={13} color="#fff">{sh(t)}</T></View><T w="m">{nm(t)}</T>
      </View>
      <NumInput value={h} onCommit={v => setH(v)} style={{ width: 76 }} /><Muted>{tr('h')}</Muted>
    </Row>
    <Row><Muted>{tr('otStart')}</Muted><TimeInput value={st} onChange={setSt} /></Row>
    <Seg value={per} onChange={setPer} options={[['d', tr('pDay'), 'sun'], ['n', tr('pNight'), 'moon']]} />
    <Check value={rem} onChange={setRem} label={tr('remOt')} />
    <Row>
      <Btn kind="primary" title={has ? tr('update') : tr('add')} onPress={() => { setOverlay(k, t.id, { h, per, start: st, rem }); closeDlg('day') }} />
      {has ? <IconBtn n="x" kind="danger" onPress={() => delOverlay(k, t.id)} /> : null}
    </Row>
  </View>;
}
export function DaySheet({ d }) {
  const c = colors(), k = d.props.k, e = S.days[k] || {}, ct = e.t && type(e.t);
  const ovs = S.types.filter(t => t.overlay && !isBrig());
  const tm = ct && !ct.overlay ? times(e, ct) || ['', ''] : null;
  const [a, setA] = useState(tm ? tm[0] : ''), [b, setB] = useState(tm ? tm[1] : '');
  const noteFirst = useRef(true);
  const changeTime = (na, nb) => { setA(na); setB(nb); if (na && nb && (na !== (tm && tm[0]) || nb !== (tm && tm[1]))) setTime(k, na, nb) };
  return <Sheet d={d}>
    <DHead title={dayTitle(k)} />
    <HolNote k={k} />
    <LRow check={false} onPress={() => openDlg('cat', { k })} codeBg={ct ? ct.color : c.accentSoft} codeEl={<T w="b" size={13} color={ct ? '#fff' : c.accent}>{ct ? sh(ct) : '+'}</T>}
      title={ct ? nm(ct) : tr('pickCat')} sub={ct ? `${tm && tm[0] && tm[1] ? tm[0] + '–' + tm[1] + ' · ' : ''}${dayHours(e, ct) ? nf(dayHours(e, ct)) + ' ' + tr('h') : tr('noHours')}${e.auto ? ' · ' + tr('autoTag') : ''}` : null}
      right={<Icon n="chevR" size={16} color={c.muted} />} style={ct ? { borderColor: alpha(ct.color, .45), backgroundColor: alpha(ct.color, .1) } : null} />
    {tm ? <Sec title={tr('timeTitle')}>
      <Row><TimeInput value={a} onChange={v => changeTime(v, b)} /><T>–</T><TimeInput value={b} onChange={v => changeTime(a, v)} />
        <Muted>{a && b ? timeInfo(a, b, ct) : ''}</Muted></Row>
      <Row style={{ marginTop: 8 }}>
        {e.s ? <Btn small title={tr('reset')} onPress={() => { resetTime(k); const t2 = ct; setA(t2.start || ''); setB(t2.end || '') }} /> : null}
        {isBrig() && a && b ? <Btn small icon="save" title={tr('tplSave')} onPress={() => toast(tplAddTimes(a, b) === true ? tr('tplSaved') : tr('tplExists'), false)} /> : null}
      </Row>
      {isLong(a, b) ? <Line icon="alert">{tr('maxShift')}</Line> : null}
    </Sec> : null}
    {ovs.length ? <Sec title={tr('overlayTitle')}>{ovs.map(t => <OvRow key={t.id + JSON.stringify(e.ov || {})} k={k} e={e} t={t} />)}</Sec> : null}
    <Sec><EmoBtn k={k} e={e} /></Sec>
    <Sec title={tr('noteTitle')}>
      <Input multiline defaultValue={e.note || ''} placeholder={tr('notePh')} onChangeText={v => { setNote(k, v, noteFirst.current); noteFirst.current = false }} />
    </Sec>
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
      {e.t ? <Btn kind="danger" title={tr('clearShift')} onPress={() => clearShift(k)} style={{ marginRight: 'auto' }} /> : null}
      <Btn kind="primary" title={tr('done')} onPress={() => closeDlg('day')} />
    </View>
  </Sheet>;
}

/* ---------- эмодзи ---------- */
export function EmoSheet({ d }) {
  const c = colors(), k = d.props.k, e = S.days[k] || {};
  const [txt, setTxt] = useState('');
  const pick = v => { setEmoji(k, v); closeDlg('emo') };
  const Em = ({ m, onDel }) => <View>
    <Press onPress={() => pick(m)} style={{ width: 44, height: 44, borderRadius: 22, alignItems: 'center', justifyContent: 'center', backgroundColor: e.emo === m ? c.accentSoft : c.bg2, borderWidth: 1, borderColor: e.emo === m ? c.accent : c.line }}><T size={21}>{m}</T></Press>
    {onDel ? <Press onPress={onDel} style={{ position: 'absolute', right: -4, top: -4, width: 20, height: 20, borderRadius: 10, backgroundColor: c.card, borderWidth: 1, borderColor: c.line, alignItems: 'center', justifyContent: 'center' }}><Icon n="x" size={10} /></Press> : null}
  </View>;
  return <Sheet d={d}>
    <DHead title={tr('emoTitle')} />
    <Row gap={6}>{EMOJIS.map(m => <Em key={m} m={m} />)}</Row>
    {EMO.mine.length ? <Sec title={tr('emoMy')}><Row gap={6}>{EMO.mine.map(m => <Em key={m} m={m} onDel={() => delMyEmoji(m)} />)}</Row></Sec> : null}
    <Sec title={tr('emoCustom')}>
      <Row wrap={false}><Input value={txt} onChangeText={setTxt} placeholder={tr('emoPh')} maxLength={12} style={{ flex: 1 }} onSubmitEditing={() => { if (addCustomEmoji(k, txt)) closeDlg('emo'); else toast(tr('emoBad'), false) }} />
        <Btn kind="primary" title={tr('emoAdd')} onPress={() => { if (addCustomEmoji(k, txt)) closeDlg('emo'); else toast(tr('emoBad'), false) }} /></Row>
    </Sec>
    {e.emo ? <View style={{ marginTop: 20 }}><Btn kind="danger" title={tr('emoRemove')} onPress={() => pick(e.emo)} style={{ alignSelf: 'flex-start' }} /></View> : null}
  </Sheet>;
}
