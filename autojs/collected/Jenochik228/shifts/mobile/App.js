// «Мои смены» — приложение. Главный экран: шапка, четыре вкладки, строка команд; поверх — шторки (src/ui/nav.js).
import React, { useEffect, useReducer, useRef, useState } from 'react';
import { View, StyleSheet, BackHandler, AppState, Platform, KeyboardAvoidingView } from 'react-native';
import { StatusBar } from 'expo-status-bar';
import * as Linking from 'expo-linking';
import * as SystemUI from 'expo-system-ui';
import { GestureHandlerRootView } from 'react-native-gesture-handler';
import { SafeAreaProvider, useSafeAreaInsets } from 'react-native-safe-area-context';
import { useFonts, Geologica_400Regular, Geologica_500Medium, Geologica_600SemiBold, Geologica_700Bold, Geologica_800ExtraBold } from '@expo-google-fonts/geologica';
import Animated, { SlideInRight, SlideInLeft, SlideOutLeft, SlideOutRight } from 'react-native-reanimated';
import { subscribe, bump, S } from './src/core/store';
import { V, VIEWS, saveView, mondayOf, monthAt } from './src/core/view';
import { A, cloudSync, setCloudAsk } from './src/core/account';
import { aiaOn, aiaLoadMe } from './src/core/sub';
import { checkReminders, notifSync } from './src/core/notify';
import { liveRefresh, livePublish, unpackShare, addFriend } from './src/core/friends';
import { ask } from './src/dialogs/Ask';
import { toast } from './src/core/store';
import { tr } from './src/core/i18n';
import { colors } from './src/ui/theme';
import { onDialogs, dialogs, openDlg, closeDlg, topDlg, isOpen, setLockCheck } from './src/ui/nav';
import { Background, Header, Tabs, Toast } from './src/screens/Chrome';
import { TodayView } from './src/screens/TodayView';
import { MonthView, monthNav } from './src/screens/MonthView';
import { WeekView, YearView } from './src/screens/WeekYear';
import { CommandBar } from './src/screens/CommandBar';
import { DIALOGS, LOCKED } from './src/dialogs';
import { Splash } from './src/screens/Splash';
import { startFlow } from './src/dialogs/Onboarding';
// веб-сборка: доступ для проверочных снимков (tools/shot.mjs)
if (Platform.OS === 'web' && typeof window !== 'undefined') window.__app = { openDlg, closeDlg, V, bump };
// облако и устройство разошлись: «OK» — взять данные из облака, «Отмена» — оставить данные этого устройства (как confirm на сайте)
setCloudAsk(text => ask(text, { ok: 'OK', locked: true }));

function Main() {
  const [, force] = useReducer(x => x + 1, 0);
  const [dl, setDl] = useState(dialogs());
  const [splash, setSplash] = useState(true);
  const [anim, setAnim] = useState(0);
  const ins = useSafeAreaInsets(), c = colors();
  const menuOpen = useRef(false);
  useEffect(() => subscribe(force), []);
  useEffect(() => onDialogs(s => { setDl([...s]); menuOpen.current = s.some(d => !d.closing) }), []);
  useEffect(() => { SystemUI.setBackgroundColorAsync(c.bg).catch(() => {}) }, [c.bg]);
  // системная «Назад»: закрывает верхнее окно; если окон нет — обычное поведение (выход)
  useEffect(() => {
    const h = BackHandler.addEventListener('hardwareBackPress', () => { const t = topDlg(); if (!t) return false; if (t.props.locked) return true; if (!LOCKED.has(t.name) || (t.name === 'help' && !t.props.first)) closeDlg(t.name); return true });
    return () => h.remove();
  }, []);
  // PIN-замок: приложение свернули больше чем на минуту — при возврате снова спрашиваем код
  useEffect(() => {
    setLockCheck(() => A.locked);
    let hid = 0;
    const s = AppState.addEventListener('change', st => {
      if (st !== 'active') { hid = Date.now(); return }
      checkReminders(); liveRefresh();
      if (A.pin && !A.locked && hid && Date.now() - hid > 60000) { A.locked = true; openDlg('lock', { mode: 'unlock' }) } else cloudSync();
    });
    return () => s.remove();
  }, []);
  const afterSplash = () => {
    setSplash(false);
    if (A.pin) { A.locked = true; openDlg('lock', { mode: 'unlock' }) } else cloudSync();
    checkReminders(); notifSync();
    if (A.acct && aiaOn()) setTimeout(() => aiaLoadMe(), 1500);
    if (A.acct) setTimeout(() => { liveRefresh(true); livePublish() }, 3000);
    startFlow();
    Linking.getInitialURL().then(onLink).catch(() => {});
  };
  // ссылка на график друга (…#f=…): предлагаем добавить его в «График друзей»
  const onLink = async url => {
    if (!url || !/[#&?]f=/.test(url)) return;
    try {
      const o = await unpackShare(url);
      if (!(await ask(tr('frAddQ', { n: o.n || tr('frNoName') }), { ok: tr('frAdd') }))) return;
      addFriend(o); openDlg('menu', { page: 'friends' });
    } catch { toast(tr('frBad'), false) }
  };
  useEffect(() => { const s = Linking.addEventListener('url', e => onLink(e.url)); return () => s.remove() }, []);
  const setView = v => {
    if (!VIEWS.includes(v)) return;
    const prev = V.view;
    if (prev === v) {            // повторное нажатие на вкладку — к текущему периоду
      if (v === 'week') V.weekStart = mondayOf(new Date()); else if (v === 'year') V.yearY = new Date().getFullYear(); else if (v === 'month') { const t = new Date(); t.setDate(1); t.setHours(0, 0, 0, 0); V.cur = t }
    }
    setAnim(VIEWS.indexOf(v) > VIEWS.indexOf(prev) ? 1 : VIEWS.indexOf(v) < VIEWS.indexOf(prev) ? -1 : 0);
    V.view = v; saveView(); bump();
  };
  const goPeriod = dir => {
    if (V.view === 'month' && monthNav.go) { monthNav.go(dir); return }
    if (V.view === 'month') V.cur = monthAt(dir);
    else if (V.view === 'week') V.weekStart = new Date(V.weekStart.getFullYear(), V.weekStart.getMonth(), V.weekStart.getDate() + 7 * dir);
    else if (V.view === 'year') V.yearY += dir;
    bump();
  };
  const openDay = k => openDlg('cat', { k });
  const view = V.view === 'today' ? <TodayView onDay={openDay} onOpenSum={() => openDlg('sum')} menuOpen={menuOpen} />
    : V.view === 'week' ? <WeekView onDay={openDay} />
    : V.view === 'year' ? <YearView onMonth={m => { V.cur = new Date(V.yearY, m, 1); setView('month') }} />
    : <MonthView onDay={openDay} />;
  const showCmd = V.view === 'today' || V.view === 'month';
  return <View style={{ flex: 1 }}>
    <Background />
    <StatusBar style={c.dark ? 'light' : 'dark'} />
    <KeyboardAvoidingView behavior={Platform.OS === 'ios' ? 'padding' : undefined} style={{ flex: 1 }}>
    <View style={{ flex: 1, paddingTop: Math.max(16, ins.top), paddingBottom: Math.max(12, ins.bottom), paddingHorizontal: 12, width: '100%', maxWidth: 560, alignSelf: 'center' }}>
      <Header onPrev={() => goPeriod(-1)} onNext={() => goPeriod(1)} onMenu={() => openDlg('menu', { page: null })} onAcc={() => openDlg('menu', { page: 'acc' })} menuOpen={isOpen('menu')} />
      <CfmBarSlot />
      <View style={{ flex: 1, overflow: 'hidden' }}>
        <Animated.View key={V.view} style={{ flex: 1 }} entering={anim > 0 ? SlideInRight.duration(250) : anim < 0 ? SlideInLeft.duration(250) : undefined}>{view}</Animated.View>
      </View>
      {showCmd ? <CommandBar /> : null}
      <Tabs onTab={setView} />
    </View>
    </KeyboardAvoidingView>
    {dl.map(d => { const C = DIALOGS[d.name]; return C ? <C key={d.key} d={d} /> : null })}
    <Toast />
    {splash ? <Splash onDone={afterSplash} /> : null}
  </View>;
}
import { CfmBar } from './src/screens/CfmBar';
const CfmBarSlot = () => <CfmBar />;

export default function App() {
  const [ok] = useFonts({ Geologica_400Regular, Geologica_500Medium, Geologica_600SemiBold, Geologica_700Bold, Geologica_800ExtraBold });
  if (!ok) return <View style={{ flex: 1, backgroundColor: '#080a1c' }} />;
  return <GestureHandlerRootView style={{ flex: 1 }}><SafeAreaProvider><Main /></SafeAreaProvider></GestureHandlerRootView>;
}
