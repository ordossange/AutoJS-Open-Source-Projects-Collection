// Шторка: выезжает снизу с пружинкой, фон затемняется. Закрывается кнопкой, касанием фона, жестом вниз и системной «Назад».
// Заблокированное окно (первый экран, PIN) закрыть нельзя.
import React, { useEffect, useState } from 'react';
import { View, Pressable, ScrollView, KeyboardAvoidingView, Platform, useWindowDimensions, StyleSheet } from 'react-native';
import Animated, { useSharedValue, useAnimatedStyle, withSpring, withTiming, runOnJS, interpolate, Easing } from 'react-native-reanimated';
import { Gesture, GestureDetector } from 'react-native-gesture-handler';
import { useSafeAreaInsets } from 'react-native-safe-area-context';
import { colors } from './theme';
import { closeDlg, removeDlg } from './nav';
import { alpha } from '../core/store';
import { T, IconBtn } from './kit';
import { tr } from '../core/i18n';
import { smooth, springy } from './motion';

export const SheetCtx = React.createContext({ close: () => {} });

// opaque — фон под окном непрозрачный (PIN-замок: под ним ничего не видно)
export function Sheet({ d, locked, children, full, noScroll, center, opaque }) {
  const c = colors(), { height } = useWindowDimensions(), ins = useSafeAreaInsets();
  const y = useSharedValue(height), drag = useSharedValue(0);
  const [h, setH] = useState(height);
  useEffect(() => { y.value = springy(0) }, []);
  useEffect(() => {
    if (d.closing) y.value = withTiming(h + 40, { duration: 180, easing: Easing.in(Easing.quad) }, f => { if (f) runOnJS(removeDlg)(d.key) });
  }, [d.closing]);
  const close = () => { if (!locked) closeDlg(d.name) };
  const pan = Gesture.Pan().enabled(!locked).activeOffsetY([12, 999]).failOffsetX([-20, 20])
    .onUpdate(e => { drag.value = Math.max(0, e.translationY) })
    .onEnd(e => {
      if (drag.value > 110 || e.velocityY > 900) { runOnJS(close)(); drag.value = withTiming(0, { duration: 230 }) }
      else drag.value = springy(0, 1.2);
    });
  const box = useAnimatedStyle(() => ({ transform: [{ translateY: y.value + drag.value }] }));
  const bd = useAnimatedStyle(() => ({ opacity: interpolate(y.value + drag.value, [0, h], [1, 0], 'clamp') }));
  const maxH = height * (full ? .96 : .92) - (full ? ins.top : 0);
  return <View style={StyleSheet.absoluteFill} pointerEvents={d.closing ? 'none' : 'auto'}>
    <Animated.View style={[StyleSheet.absoluteFill, { backgroundColor: opaque ? c.bg : c.backdrop }, bd]}><Pressable style={{ flex: 1 }} onPress={close} /></Animated.View>
    <KeyboardAvoidingView behavior={Platform.OS === 'ios' ? 'padding' : undefined} style={{ flex: 1, justifyContent: center ? 'center' : 'flex-end' }} pointerEvents="box-none">
      <Animated.View onLayout={e => setH(e.nativeEvent.layout.height)} style={[{ maxHeight: maxH, backgroundColor: c.card, borderTopLeftRadius: 28, borderTopRightRadius: 28,
        shadowColor: '#000', shadowOpacity: .35, shadowRadius: 30, shadowOffset: { width: 0, height: -6 }, elevation: 24, width: '100%', maxWidth: 560, alignSelf: 'center' },
        center && { borderRadius: 28, width: '94%' }, box]}>
        <SheetCtx.Provider value={{ close }}>
          <GestureDetector gesture={pan}>
            <View style={{ paddingTop: 10, paddingBottom: 4, alignItems: 'center' }}>
              <View style={{ width: 44, height: 5, borderRadius: 3, backgroundColor: alpha(c.muted, .45), opacity: locked ? 0 : 1 }} />
            </View>
          </GestureDetector>
          {noScroll ? <View style={{ paddingHorizontal: 18, paddingBottom: 18 + ins.bottom }}>{children}</View>
            : <ScrollView keyboardShouldPersistTaps="handled" contentContainerStyle={{ paddingHorizontal: 18, paddingBottom: 18 + ins.bottom }} bounces={false} showsVerticalScrollIndicator={false}>{children}</ScrollView>}
        </SheetCtx.Provider>
      </Animated.View>
    </KeyboardAvoidingView>
  </View>;
}
// заголовок окна: «назад» (если есть), название, крестик
export function DHead({ title, onBack, right, noClose }) {
  const { close } = React.useContext(SheetCtx);
  return <View style={{ flexDirection: 'row', alignItems: 'center', gap: 8, marginBottom: 14, marginTop: 2 }}>
    {onBack ? <IconBtn n="chevL" kind="ghost" onPress={onBack} iconSize={18} /> : null}
    <View style={{ flex: 1, minWidth: 0 }}>{typeof title === 'string' ? <T w="b" size={18} lines={2}>{title ? title[0].toUpperCase() + title.slice(1) : ''}</T> : title}</View>
    {right}
    {noClose ? null : <IconBtn n="x" kind="ghost" onPress={close} iconSize={18} />}
  </View>;
}
export const useSheet = () => React.useContext(SheetCtx);
export { tr };
