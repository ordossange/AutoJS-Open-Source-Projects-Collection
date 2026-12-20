// Открытые окна (шторки): стопка, верхнее окно — последнее. Окно открывается по имени, содержимое регистрируется в App.
let stack = [], seq = 0;
const subs = new Set();
const emit = () => subs.forEach(f => f(stack));
export const onDialogs = f => { subs.add(f); return () => subs.delete(f) };
export const dialogs = () => stack;
// PIN-замок: окна, которые хотели открыться под замком, ждут разблокировки
let lockCheck = () => false; const queue = [];
export const setLockCheck = f => { lockCheck = f };
export function openDlg(name, props = {}) {
  if (name !== 'lock' && lockCheck()) { queue.push([name, props]); return }
  const ex = stack.find(d => d.name === name && !d.closing);
  if (ex) { ex.props = { ...ex.props, ...props }; ex.v = ++seq; emit(); return }
  stack = [...stack.filter(d => d.name !== name), { name, props, key: name + ++seq, v: seq }];
  emit();
}
export const flushQueue = () => { const q = queue.splice(0); q.forEach(([n, p]) => openDlg(n, p)) };
// закрыть: окно доигрывает анимацию и само уходит из стопки (removeDlg)
export function closeDlg(name) {
  let hit = false;
  stack = stack.map(d => d.name === name && !d.closing ? (hit = true, { ...d, closing: true }) : d);
  if (hit) emit();
}
export function removeDlg(key) {
  const d = stack.find(x => x.key === key);
  stack = stack.filter(x => x.key !== key); emit();
  if (d && d.props && d.props.onClosed) d.props.onClosed();
}
export const isOpen = name => stack.some(d => d.name === name && !d.closing);
export const topDlg = () => { for (let i = stack.length - 1; i >= 0; i--) if (!stack[i].closing) return stack[i]; return null };
export function setDlgProps(name, patch) { const d = stack.find(x => x.name === name); if (d) { d.props = { ...d.props, ...patch }; d.v = ++seq; emit() } }
