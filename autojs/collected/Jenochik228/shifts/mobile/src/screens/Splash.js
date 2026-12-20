// Заставка: календарь с лицом выезжает, спит, просыпается, смотрит по сторонам и подмигивает; потом название — и всё плавно уходит.
// Касание пропускает заставку. Те же тексты на 8 языках, что у сайта.
import React, { useEffect, useRef } from 'react';
import { View, Pressable, StyleSheet, useWindowDimensions } from 'react-native';
import Svg, { G, Rect, Path, Circle, Ellipse, Text as SText, Defs, RadialGradient, Stop } from 'react-native-svg';
import Animated, { useSharedValue, useAnimatedStyle, useAnimatedProps, withTiming, withDelay, withSequence, withSpring, Easing, runOnJS, interpolate, useReducedMotion } from 'react-native-reanimated';
import { T } from '../ui/kit';
import { LANG } from '../core/i18n';
import { smooth, springy } from '../ui/motion';

const AG = Animated.createAnimatedComponent(G);
const D = { ru: ['Мои смены', 'график без хлопот'], uk: ['Мої зміни', 'графік без клопотів'], sk: ['Moje smeny', 'rozvrh bez starostí'], cs: ['Moje směny', 'rozvrh bez starostí'], hu: ['Műszakaim', 'beosztás gond nélkül'], pl: ['Moje zmiany', 'grafik bez kłopotów'], de: ['Meine Schichten', 'Dienstplan ohne Stress'], en: ['My Shifts', 'your schedule, sorted'] };

function Letter({ ch, i }) {
  const v = useSharedValue(0);
  useEffect(() => { v.value = withDelay(1635 + i * 20, springy(1, 1.1)) }, []);
  const st = useAnimatedStyle(() => ({ opacity: Math.min(1, v.value * 1.5), transform: [{ translateY: (1 - v.value) * 34 }] }));
  return <Animated.Text style={[{ fontFamily: 'Geologica_800ExtraBold', fontSize: 28, color: '#fff', letterSpacing: -.5 }, st]}>{ch === ' ' ? ' ' : ch}</Animated.Text>;
}

export function Splash({ onDone }) {
  const { width, height } = useWindowDimensions();
  const [ttl, sub] = D[LANG] || D.en;
  const pop = useSharedValue(0), awake = useSharedValue(0), look = useSharedValue(0), wink = useSharedValue(1), tilt = useSharedValue(0),
    spark = useSharedValue(0), z = useSharedValue(0), subV = useSharedValue(0), out = useSharedValue(0), rev = useSharedValue(0), shadow = useSharedValue(0), smile = useSharedValue(.2);
  const done = useRef(false), reduce = useReducedMotion();
  // запасной выход: если анимация не дошла до конца (например, телефон занят), заставка всё равно уходит
  const finish = () => { if (done.current) return; done.current = true; setTimeout(onDone, reduce ? 0 : 760); if (reduce) return; rev.value = withTiming(1, { duration: 225 }); out.value = withDelay(225, withTiming(1, { duration: 315 })) };
  useEffect(() => {
    if (reduce) { const q = setTimeout(finish, 50); return () => clearTimeout(q) }
    pop.value = withDelay(60, springy(1, .8));
    shadow.value = withDelay(225, withTiming(1, { duration: 338 }));
    z.value = withDelay(195, withTiming(1, { duration: 510 }));
    awake.value = withDelay(563, withTiming(1, { duration: 143 }));
    smile.value = withDelay(593, withTiming(1, { duration: 225 }));
    look.value = withDelay(705, withSequence(withTiming(-1, { duration: 128 }), withTiming(1, { duration: 180 }), withTiming(0, { duration: 203 })));
    tilt.value = withDelay(1290, withSequence(withTiming(1, { duration: 158 }), withDelay(158, withTiming(0, { duration: 135 }))));
    wink.value = withDelay(1380, withSequence(withTiming(.07, { duration: 95 }), withDelay(126, withTiming(1, { duration: 95 }))));
    spark.value = withDelay(1463, withTiming(1, { duration: 510 }));
    subV.value = withDelay(1875, withTiming(1, { duration: 338 }));
    const t = setTimeout(finish, 2325);
    return () => clearTimeout(t);
  }, []);
  const calSt = useAnimatedStyle(() => ({ opacity: 1 - rev.value, transform: [{ scale: pop.value * (1 + rev.value * .08) }, { rotate: (1 - Math.min(1, pop.value)) * -10 + tilt.value * -7 + 'deg' }, { translateY: -tilt.value * 2 - rev.value * 10 }] }));
  const wrapSt = useAnimatedStyle(() => ({ opacity: 1 - out.value }));
  const sleepP = useAnimatedProps(() => ({ opacity: awake.value > 0 ? 0 : 1 }));
  const eyeL = useAnimatedProps(() => ({ opacity: awake.value > 0 ? 1 : 0, transform: [{ translateY: 74 }, { scaleY: Math.max(.05, awake.value) }, { translateY: -74 }] }));
  const eyeR = useAnimatedProps(() => ({ opacity: awake.value > 0 ? 1 : 0, transform: [{ translateY: 74 }, { scaleY: Math.max(.05, awake.value) * wink.value }, { translateY: -74 }] }));
  const pupil = useAnimatedProps(() => ({ transform: [{ translateX: look.value * 3 }, { translateY: Math.abs(look.value) }] }));
  const mouth = useAnimatedProps(() => ({ transform: [{ translateY: 91 }, { scaleY: smile.value }, { translateY: -91 }] }));
  const sparkP = useAnimatedProps(() => ({ opacity: interpolate(spark.value, [0, .4, 1], [0, 1, 0]), transform: [{ translateX: 100 }, { translateY: 67 }, { scale: interpolate(spark.value, [0, .4, 1], [0, 1.25, .4]) }, { rotate: spark.value * 90 + 'deg' }, { translateX: -100 }, { translateY: -67 }] }));
  const zP = useAnimatedProps(() => ({ opacity: interpolate(z.value, [0, .4, 1], [0, 1, 0]), transform: [{ translateX: z.value * 8 }, { translateY: 6 - z.value * 20 }] }));
  const shSt = useAnimatedStyle(() => ({ opacity: shadow.value * (1 - rev.value) }));
  const subSt = useAnimatedStyle(() => ({ opacity: subV.value * .95 * (1 - rev.value), transform: [{ translateY: (1 - subV.value) * 10 }] }));
  const ttlSt = useAnimatedStyle(() => ({ opacity: 1 - rev.value }));
  return <Animated.View style={[StyleSheet.absoluteFill, { backgroundColor: '#080a1c', zIndex: 99 }, wrapSt]}>
    <Svg style={StyleSheet.absoluteFill} width={width} height={height}><Defs><RadialGradient id="sg" cx={width / 2} cy={height * .45} rx={width * .6} ry={height * .4} gradientUnits="userSpaceOnUse">
      <Stop offset="0" stopColor="rgb(139,123,255)" stopOpacity="0.35" /><Stop offset="0.7" stopColor="rgb(139,123,255)" stopOpacity="0" /></RadialGradient></Defs>
      <Rect width={width} height={height} fill="url(#sg)" /></Svg>
    <Pressable style={{ flex: 1, alignItems: 'center', justifyContent: 'center' }} onPress={finish}>
      <Animated.View style={calSt}>
        <Svg width={190} height={190} viewBox="0 0 120 120">
          <Rect x="14" y="22" width="92" height="88" rx="18" fill="#fff" />
          <Path d="M14 40a18 18 0 0 1 18-18h56a18 18 0 0 1 18 18v10H14z" fill="#ff9d3d" />
          <Rect x="34" y="10" width="9" height="22" rx="4.5" fill="#5b6cff" /><Rect x="77" y="10" width="9" height="22" rx="4.5" fill="#5b6cff" />
          <Circle cx="30" cy="36" r="3" fill="#fff" opacity="0.7" /><Circle cx="60" cy="36" r="3" fill="#fff" opacity="0.7" /><Circle cx="90" cy="36" r="3" fill="#fff" opacity="0.7" />
          <AG animatedProps={sleepP}><Path d="M36 74q8 7 16 0M68 74q8 7 16 0" fill="none" stroke="#1d1f3a" strokeWidth="4" strokeLinecap="round" /></AG>
          <AG animatedProps={eyeL}><Ellipse cx="44" cy="74" rx="8" ry="10" fill="#1d1f3a" /><AG animatedProps={pupil}><Circle cx="46" cy="72" r="3.4" fill="#fff" /></AG></AG>
          <AG animatedProps={eyeR}><Ellipse cx="76" cy="74" rx="8" ry="10" fill="#1d1f3a" /><AG animatedProps={pupil}><Circle cx="78" cy="72" r="3.4" fill="#fff" /></AG></AG>
          <Ellipse cx="32" cy="88" rx="6" ry="4" fill="#ff8fb1" opacity="0.55" /><Ellipse cx="88" cy="88" rx="6" ry="4" fill="#ff8fb1" opacity="0.55" />
          <AG animatedProps={mouth}><Path d="M44 91 Q60 108 76 91" fill="none" stroke="#1d1f3a" strokeWidth="4" strokeLinecap="round" /></AG>
          <AG animatedProps={sparkP}><Path d="M100 56 l3 8 8 3 -8 3 -3 8 -3 -8 -8 -3 8 -3z" fill="#ffd36b" /></AG>
          <AG animatedProps={zP}><SText x="92" y="52" fill="#9aa0c8" fontSize="16" fontWeight="700">z</SText></AG>
        </Svg>
      </Animated.View>
      <Animated.View style={[{ width: 140, height: 18, marginTop: 4, marginBottom: 16 }, shSt]}><Svg width={140} height={18}><Defs><RadialGradient id="sh" cx="70" cy="9" rx="70" ry="9" gradientUnits="userSpaceOnUse"><Stop offset="0" stopColor="#000" stopOpacity="0.5" /><Stop offset="1" stopColor="#000" stopOpacity="0" /></RadialGradient></Defs><Ellipse cx="70" cy="9" rx="70" ry="9" fill="url(#sh)" /></Svg></Animated.View>
      <Animated.View style={[{ flexDirection: 'row', minHeight: 36 }, ttlSt]}>{[...ttl].map((ch, i) => <Letter key={i} ch={ch} i={i} />)}</Animated.View>
      <Animated.View style={subSt}><T size={11} color="#9aa0c8" style={{ marginTop: 8, letterSpacing: 2.4, textTransform: 'uppercase' }}>{sub}</T></Animated.View>
    </Pressable>
  </Animated.View>;
}
