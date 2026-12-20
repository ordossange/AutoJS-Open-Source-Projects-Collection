// Бригадники: после конца смены — полоса «Смена закончилась в 16:00. Всё по плану?» над календарём.
import React from 'react';
import { View } from 'react-native';
import Animated, { FadeInUp, FadeOutUp } from 'react-native-reanimated';
import { colors } from '../ui/theme';
import { T, Press } from '../ui/kit';
import { hhmm } from '../core/store';
import { tr } from '../core/i18n';
import { isBrig, pendingConfirm, cfmConfirm } from '../core/brigade';
import { openDlg } from '../ui/nav';

export function CfmBar() {
  const c = colors();
  const p = isBrig() ? pendingConfirm() : null;
  if (!p) return null;
  return <Animated.View entering={FadeInUp} exiting={FadeOutUp} style={{ marginBottom: 8, backgroundColor: c.accentSoft, borderRadius: 18, paddingHorizontal: 12, paddingVertical: 9, flexDirection: 'row', alignItems: 'center', gap: 10 }}>
    <T size={13} style={{ flex: 1 }}><T w="s" size={13}>{tr('cfmEnded', { t: hhmm(p.b) })}</T> {tr('cfmAsk')}</T>
    <View style={{ flexDirection: 'row', gap: 6 }}>
      <Press onPress={() => cfmConfirm(p.k)} style={{ backgroundColor: c.accent, borderRadius: 99, paddingHorizontal: 14, paddingVertical: 6 }}><T w="s" size={12} color="#fff">{tr('cfmYes')}</T></Press>
      <Press onPress={() => openDlg('day', { k: p.k })} style={{ backgroundColor: c.card, borderRadius: 99, paddingHorizontal: 14, paddingVertical: 6, borderWidth: 1, borderColor: c.line }}><T w="m" size={12}>{tr('cfmEdit')}</T></Press>
    </View>
  </Animated.View>;
}
