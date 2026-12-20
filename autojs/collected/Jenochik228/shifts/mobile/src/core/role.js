// Роль с первого экрана: бригадник (student) или обычный работник (regular). Отдельно, чтобы зарплата и режим бригадника не ссылались друг на друга.
const ROLEK = 'shiftcal.role';
export const R = { role: (() => { try { return localStorage.getItem(ROLEK) || '' } catch { return '' } })() };
export const setRole = r => { R.role = r; try { localStorage.setItem(ROLEK, r) } catch {} };
