// Вопрос «Да / Нет» и ввод строки — в стиле приложения (вместо системных confirm/prompt).
import React, { useState } from 'react';
import { View } from 'react-native';
import { T, Btn, Input, Rich } from '../ui/kit';
import { Sheet } from '../ui/Sheet';
import { openDlg, closeDlg } from '../ui/nav';
import { tr } from '../core/i18n';

// ask('Удалить?', {ok:'Удалить', danger:true}) → Promise<boolean>
export const ask = (text, o = {}) => new Promise(res => openDlg('ask', { text, ...o, res, onClosed: () => res(false) }));
export const promptText = (title, value = '', o = {}) => new Promise(res => openDlg('prompt', { title, value, ...o, res, onClosed: () => res(null) }));

export function AskSheet({ d }) {
  const p = d.props, done = v => { p.res(v); closeDlg('ask') };
  return <Sheet d={d} locked={!!p.locked}>
    {p.title ? <T w="b" size={18} style={{ marginBottom: 8 }}>{p.title}</T> : null}
    <Rich text={p.text} size={15} />
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end', flexWrap: 'wrap' }}>
      <Btn title={p.cancel || tr('cancel')} onPress={() => done(false)} />
      <Btn kind="primary" color={p.danger ? '#ef4444' : undefined} title={p.ok || 'OK'} onPress={() => done(true)} />
    </View>
  </Sheet>;
}
export function PromptSheet({ d }) {
  const p = d.props, [v, setV] = useState(p.value || '');
  const done = x => { p.res(x); closeDlg('prompt') };
  return <Sheet d={d}>
    <T w="b" size={18} style={{ marginBottom: 12 }}>{p.title}</T>
    <Input value={v} onChangeText={setV} autoFocus maxLength={p.max || 40} onSubmitEditing={() => done(v)} />
    <View style={{ flexDirection: 'row', gap: 8, marginTop: 20, justifyContent: 'flex-end' }}>
      <Btn title={tr('cancel')} onPress={() => done(null)} /><Btn kind="primary" title={p.ok || tr('save')} onPress={() => done(v)} />
    </View>
  </Sheet>;
}
