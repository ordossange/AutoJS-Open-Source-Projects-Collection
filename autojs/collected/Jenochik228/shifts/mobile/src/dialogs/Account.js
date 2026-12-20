// Раздел «Аккаунт»: вход/регистрация, профиль (имя, аватар), подписка, синхронизация, PIN, выход.
import React, { useState } from 'react';
import { View, Linking } from 'react-native';
import * as ImagePicker from 'expo-image-picker';
import * as ImageManipulator from 'expo-image-manipulator';
import { colors } from '../ui/theme';
import { T, Icon, Press, Btn, Muted, Sec, Row, Input, Seg } from '../ui/kit';
import { openDlg } from '../ui/nav';
import { ask } from './Ask';
import { SWATCH, toast } from '../core/store';
import { tr } from '../core/i18n';
import { A, cloudOn, cloudStatus, cloudSync, acctSubmit, acctForgot, acctDrop, acctDelete, profName, profAv, profSet, profAvSet, AV_ICONS, pinClear } from '../core/account';
import { SITE } from '../core/config';
import { aiaOn, premiumOn, SUB, subPriceText, subUntilText } from '../core/sub';
import { Avatar } from '../screens/Avatar';
import { LookPage } from './Look';

function LoginForm() {
  const c = colors();
  const [mode, setMode] = useState('in'), [email, setEmail] = useState(''), [pass, setPass] = useState(''), [err, setErr] = useState(''), [busy, setBusy] = useState(false);
  const up = mode === 'up';
  const go = async () => { setBusy(true); setErr(''); try { await acctSubmit(mode, email.trim(), pass) } catch (e) { setErr(e.text || '?') } setBusy(false) };
  return <View>
    <Seg value={mode} onChange={setMode} options={[['in', tr('accIn')], ['up', tr('accUp')]]} />
    <T w="s" size={12} muted style={{ marginTop: 12, marginBottom: 4 }}>{tr('accEmail')}</T>
    <Input value={email} onChangeText={setEmail} keyboardType="email-address" autoCapitalize="none" autoComplete="email" textContentType="username" />
    <T w="s" size={12} muted style={{ marginTop: 12, marginBottom: 4 }}>{tr('accPass')}</T>
    <Input value={pass} onChangeText={setPass} secureTextEntry autoComplete={up ? 'new-password' : 'current-password'} textContentType={up ? 'newPassword' : 'password'} onSubmitEditing={go} />
    {up ? <Muted style={{ marginTop: 6 }}>{tr('accPassHint')}</Muted> : null}
    {err ? <T size={13} color={c.red} style={{ marginTop: 8 }}>{err}</T> : null}
    <Btn kind="primary" title={tr(up ? 'accSignUp' : 'accSignIn')} onPress={go} disabled={busy} style={{ marginTop: 12 }} />
    {!up ? <Btn kind="ghost" title={tr('accForgot')} style={{ marginTop: 6 }} onPress={async () => { setErr(''); try { await acctForgot(email.trim()) } catch (e) { setErr(e.text || '?') } }} /> : null}
    <Muted style={{ marginTop: 14 }}>{tr('accWhy')}</Muted>
    <Muted style={{ marginTop: 10 }}>{tr('legalAgree')}</Muted>
    <Legal />
  </View>;
}
// документы лежат на сайте: политика конфиденциальности и условия использования
export function Legal() {
  return <Row style={{ marginTop: 8 }}>
    <Btn small title={tr('legalPrivacy')} onPress={() => Linking.openURL(SITE + 'privacy.html')} />
    <Btn small title={tr('legalTerms')} onPress={() => Linking.openURL(SITE + 'terms.html')} />
  </Row>;
}
function DeleteAccount() {
  const c = colors();
  const [pass, setPass] = useState(''), [err, setErr] = useState(''), [busy, setBusy] = useState(false);
  const go = async () => {
    if (!pass) return;
    if (!(await ask(tr('accDelQ', { e: A.acct.email }), { danger: true, ok: tr('accDelGo') }))) return;
    setBusy(true); setErr('');
    try { await acctDelete(pass) } catch (e) { setErr(e.text || '?'); setBusy(false) }
  };
  return <Sec title={tr('accDel')}>
    <Muted>{tr('accDelHint')}</Muted>
    {premiumOn() ? <View style={{ marginTop: 8, padding: 10, borderRadius: 16, backgroundColor: 'rgba(245,158,11,.18)' }}><T size={13}>{tr('accDelSub', { d: subUntilText() })}</T></View> : null}
    <Input value={pass} onChangeText={setPass} secureTextEntry placeholder={tr('accDelPass')} autoComplete="current-password" textContentType="password" style={{ marginTop: 10 }} />
    {err ? <T size={13} color={c.red} style={{ marginTop: 8 }}>{err}</T> : null}
    <Btn kind="danger" icon="trash" title={tr('accDelGo')} disabled={busy || !pass} onPress={go} style={{ marginTop: 8 }} />
  </Sec>;
}
// фото обрезается по центру до квадрата 160×160 и сжимается — так оно весит около 10 КБ и спокойно синхронизируется
async function pickPhoto() {
  const r = await ImagePicker.launchImageLibraryAsync({ mediaTypes: ['images'], allowsEditing: true, aspect: [1, 1], quality: 1 });
  if (r.canceled || !r.assets || !r.assets[0]) return;
  try {
    const a = r.assets[0], s = Math.min(a.width, a.height);
    const ctx = ImageManipulator.ImageManipulator.manipulate(a.uri);
    ctx.crop({ originX: (a.width - s) / 2, originY: (a.height - s) / 2, width: s, height: s }).resize({ width: 160, height: 160 });
    const img = await (await ctx.renderAsync()).saveAsync({ base64: true, compress: .82, format: ImageManipulator.SaveFormat.JPEG });
    profAvSet({ k: 'p', p: 'data:image/jpeg;base64,' + img.base64 });
  } catch { toast(tr('pfBadPhoto'), false) }
}
function Profile() {
  const c = colors(), a = profAv();
  const [name, setName] = useState(profName());
  return <View>
    <Sec title={tr('pfTitle')}>
      <T w="s" size={12} muted style={{ marginBottom: 4 }}>{tr('pfName')}</T>
      <Input value={name} onChangeText={setName} maxLength={30} placeholder={tr('pfNamePh')} onEndEditing={() => profSet({ name: name.trim().slice(0, 30) })} onBlur={() => profSet({ name: name.trim().slice(0, 30) })} />
    </Sec>
    <Sec title={tr('pfAvatar')}>
      <Seg value={a.k} onChange={k => profAvSet({ k })} options={[['l', tr('pfLetter')], ['i', tr('pfIcon')], ['p', tr('pfPhoto')]]} />
      {a.k === 'i' ? <Row gap={8} style={{ marginTop: 12 }}>{AV_ICONS.map(i => <Press key={i} onPress={() => profAvSet({ k: 'i', i })} style={{ width: 44, height: 44, borderRadius: 22, alignItems: 'center', justifyContent: 'center', backgroundColor: a.i === i ? c.accentSoft : c.bg2, borderWidth: 1, borderColor: a.i === i ? c.accent : c.line }}><Icon n={i} size={20} /></Press>)}</Row> : null}
      {a.k === 'p' ? <Row style={{ marginTop: 12 }}><Btn icon="camera" title={tr('pfUpload')} onPress={pickPhoto} />{a.p ? <Btn kind="danger" title={tr('pfDelPhoto')} onPress={() => profAvSet({ k: 'l', p: '' })} /> : null}</Row>
        : <Row gap={10} style={{ marginTop: 12 }}>{['', ...SWATCH].map(col => <Press key={col || 'acc'} onPress={() => profAvSet({ c: col })} style={{ width: 36, height: 36, borderRadius: 18, backgroundColor: col || c.accent, alignItems: 'center', justifyContent: 'center', borderWidth: a.c === col ? 3 : 0, borderColor: c.card }}>
          {a.c === col ? <Icon n="check" size={16} color="#fff" sw={2.6} /> : null}</Press>)}</Row>}
      <Muted style={{ marginTop: 10 }}>{tr('pfNote')}</Muted>
    </Sec>
  </View>;
}
export function AccountPage() {
  const c = colors();
  if (!cloudOn()) return <Muted>{tr('accNoCfg')}</Muted>;
  if (!A.acct) return <LoginForm />;
  const pro = premiumOn();
  return <View>
    <View style={{ flexDirection: 'row', alignItems: 'center', gap: 14, padding: 14, borderRadius: 24, backgroundColor: c.bg2 }}>
      <Avatar size={56} />
      <View style={{ flex: 1, minWidth: 0 }}>
        <T w="b" size={16} lines={1}>{profName() || A.acct.email}</T>
        {profName() ? <Muted lines={1}>{A.acct.email}</Muted> : null}
        <Muted lines={2}>{cloudStatus()}</Muted>
      </View>
    </View>
    {aiaOn() ? <Press onPress={() => openDlg('sub')} scale={.98} style={{ flexDirection: 'row', alignItems: 'center', gap: 12, padding: 12, borderRadius: 22, backgroundColor: c.accentSoft, marginTop: 10 }}>
      <View style={{ width: 38, height: 38, borderRadius: 19, backgroundColor: c.accent, alignItems: 'center', justifyContent: 'center' }}><Icon n="sparkles" size={20} color="#fff" /></View>
      <View style={{ flex: 1 }}><T w="b">{tr('subTitle')}</T><Muted size={12}>{pro ? tr(SUB.cache.plan === 'trial' ? 'subTrialActive' : 'subActive', { d: subUntilText() }) : subPriceText()}</Muted></View>
      <Icon n="chevR" size={16} color={c.accent} />
    </Press> : null}
    <Profile />
    <LookPage />
    <Sec title={tr('accSyncTitle')}><Btn icon="cloud" title={tr('accSyncNow')} disabled={A.state === 'busy'} onPress={cloudSync} /></Sec>
    <Sec title={tr('pinTitle')}>
      {A.pin ? <Row><Muted style={{ flex: 1 }}>✓ {tr('pinOn')}</Muted><Btn small title={tr('pinChange')} onPress={() => openDlg('lock', { mode: 'check', then: 'new' })} /><Btn small kind="danger" title={tr('pinRemove')} onPress={() => openDlg('lock', { mode: 'check', then: 'off' })} /></Row>
        : <Btn icon="lock" title={tr('pinSet')} onPress={() => openDlg('lock', { mode: 'new' })} />}
      <Muted style={{ marginTop: 8 }}>{tr('pinHint')}</Muted>
    </Sec>
    <Sec>
      <Btn kind="danger" title={tr('accOut')} onPress={async () => { if (await ask(tr('accOutQ'), { danger: true, ok: tr('accOut') })) acctDrop() }} />
      <Muted style={{ marginTop: 8 }}>{tr('accWhy')}</Muted>
    </Sec>
    <Sec title={tr('legalTitle')}><Legal /></Sec>
    <DeleteAccount />
  </View>;
}
