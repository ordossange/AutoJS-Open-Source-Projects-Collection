// Тема (светлая, тёмная, OLED, как в системе) и акцентный цвет — те же цвета, что у сайта (css/base.css, screens.css).
import { Appearance } from 'react-native';
import { bump } from '../core/store';

const TK = 'shiftcal.theme', ACK = 'shiftcal.accent';
export const ACCENTS = { blue: ['#4f6bff', '#7b93ff'], green: ['#0ea371', '#34d399'], orange: ['#f97316', '#fb923c'], pink: ['#ec4899', '#f472b6'], purple: ['#8b5cf6', '#a78bfa'], graphite: ['#475569', '#94a3b8'] };
export const P = {
  mode: (() => { try { return localStorage.getItem(TK) || 'auto' } catch { return 'auto' } })(),
  acc: (() => { try { const a = localStorage.getItem(ACK); return ACCENTS[a] ? a : 'blue' } catch { return 'blue' } })(),
};
const rgba = (hex, a) => { const n = parseInt(hex.slice(1), 16); return `rgba(${n >> 16},${(n >> 8) & 255},${n & 255},${a})` };
const LIGHT = { bg: '#f4f5f9', bg2: '#eceef5', card: '#ffffff', text: '#151a27', muted: '#7b8397', line: '#e5e8f0',
  glass: 'rgba(255,255,255,.62)', glassB: 'rgba(255,255,255,.8)', hi: 'rgba(255,255,255,.75)', gsh: 'rgba(40,40,110,.12)' };
const DARK = { bg: '#0e1118', bg2: '#141822', card: '#181d29', text: '#eaedf5', muted: '#8a93a8', line: '#262d3d',
  glass: 'rgba(30,36,56,.55)', glassB: 'rgba(255,255,255,.12)', hi: 'rgba(255,255,255,.12)', gsh: 'rgba(0,0,0,.35)' };
export function resolveDark(mode = P.mode) { return mode === 'oled' || mode === 'dark' || (mode === 'auto' && Appearance.getColorScheme() === 'dark') }
// все цвета текущей темы
export function colors() {
  const dark = resolveDark(), oled = P.mode === 'oled';
  const base = dark ? { ...DARK } : { ...LIGHT };
  if (oled) Object.assign(base, { bg: '#000000', glass: 'rgba(24,28,40,.5)', glassB: 'rgba(255,255,255,.09)', hi: 'rgba(255,255,255,.08)' });
  const accent = ACCENTS[P.acc][dark ? 1 : 0];
  return { ...base, dark, oled, accent, accentSoft: rgba(accent, dark ? .16 : .12), red: '#e5484d', danger: '#ef4444', backdrop: 'rgba(10,14,25,.5)' };
}
export function setTheme(m) { P.mode = m; try { localStorage.setItem(TK, m) } catch {} bump() }
export function setAccent(a) { if (!ACCENTS[a]) return; P.acc = a; try { localStorage.setItem(ACK, a) } catch {} bump() }
Appearance.addChangeListener(() => { if (P.mode === 'auto') bump() });
export const FONT = { r: 'Geologica_400Regular', m: 'Geologica_500Medium', b: 'Geologica_700Bold' };
