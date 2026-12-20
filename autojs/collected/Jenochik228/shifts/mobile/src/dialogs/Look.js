// Оформление: тема, акцентный цвет, язык. Показывается в меню и в разделе «Аккаунт».
import React from 'react';
import { View } from 'react-native';
import { colors, P, ACCENTS, setTheme, setAccent } from '../ui/theme';
import { Icon, Press, Sec, Row, Seg, LRow } from '../ui/kit';
import { openDlg } from '../ui/nav';
import { tr, LANGS, LANG } from '../core/i18n';

/* ---------- оформление: тема, акцент, язык (и в меню пользователя) ---------- */
export function LookPage({ first }) {
  const c = colors();
  return <View>
    <Sec title={tr('theme')} first={first}>
      <Seg value={P.mode} onChange={setTheme} options={[['light', tr('light'), 'sun'], ['auto', tr('themeAuto')], ['dark', tr('dark'), 'moon'], ['oled', 'OLED']]} />
    </Sec>
    <Sec title={tr('accentTitle')}>
      <Row gap={10}>{Object.entries(ACCENTS).map(([id, cc]) => { const col = cc[c.dark ? 1 : 0]; return <Press key={id} onPress={() => setAccent(id)} style={{ width: 40, height: 40, borderRadius: 20, backgroundColor: col, alignItems: 'center', justifyContent: 'center', borderWidth: id === P.acc ? 3 : 0, borderColor: c.card }}>
        {id === P.acc ? <Icon n="check" size={18} color="#fff" sw={2.6} /> : null}</Press> })}</Row>
    </Sec>
    <Sec title={tr('language')}>
      <LRow check={false} code={LANG.toUpperCase()} title={LANGS.find(l => l[0] === LANG)[1]} onPress={() => openDlg('lang')} right={<Icon n="chevR" size={16} color={c.muted} />} />
    </Sec>
  </View>;
}

