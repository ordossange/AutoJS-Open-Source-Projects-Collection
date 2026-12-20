// Движение в приложении. Два вида:
// smooth — плавно доезжает и останавливается (перемещения, где отскок мешал бы);
// springy — лёгкая пружина: один небольшой «доезд» за цель (около 5 %) и сразу на место, без раскачивания.
import { withTiming, withSpring, Easing } from 'react-native-reanimated';
export const EASE = Easing.bezier(.2, .9, .3, 1);
export const smooth = (v, ms = 260) => { 'worklet'; return withTiming(v, { duration: ms, easing: EASE }) };
// мягкость пружины в одном месте: больше damping — меньше отскок, больше stiffness — быстрее
export const SPRING = { damping: 20, stiffness: 240, mass: 1 };
export const springy = (v, k = 1) => { 'worklet'; return withSpring(v, { damping: SPRING.damping, stiffness: SPRING.stiffness * k, mass: SPRING.mass }) };
// для появления элементов (entering): та же пружина
export const SPR_IN = { damping: 16 };
