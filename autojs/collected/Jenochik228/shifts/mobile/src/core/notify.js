// Напоминания: родные уведомления телефона. Расписание на месяц вперёд ставится прямо на телефоне —
// без сервера и интернета, поэтому работает и при закрытом приложении. Пересчитывается после каждой правки графика.
import { Platform } from 'react-native';
import * as Notifications from 'expo-notifications';
import { fmt, onSave, toast } from './store';
import { tr } from './i18n';
import { getRem, reminderItems, RL } from './shifts';

const native = Platform.OS !== 'web';
if (native) Notifications.setNotificationHandler({ handleNotification: async () => ({ shouldShowBanner: true, shouldShowList: true, shouldPlaySound: true, shouldSetBadge: false }) });

export async function notifPerm(ask) {
  if (!native) return 'denied';
  try {
    let s = await Notifications.getPermissionsAsync();
    if (s.status !== 'granted' && ask && s.canAskAgain !== false) s = await Notifications.requestPermissionsAsync();
    return s.status;
  } catch { return 'denied' }
}
// что напомнить на месяц вперёд: накануне смены в выбранное время
function items() {
  const [hh, mm] = getRem().time.split(':').map(Number), now = Date.now(), out = [];
  for (let i = 1; i <= 31; i++) {
    const d = new Date(); d.setHours(0, 0, 0, 0); d.setDate(d.getDate() + i);
    const list = reminderItems(fmt(d)); if (!list.length) continue;
    const at = new Date(d.getFullYear(), d.getMonth(), d.getDate() - 1, hh, mm);
    if (at.getTime() > now) out.push({ at, title: tr('remNotifTitle'), body: tr('remTomorrow', { list: list.join(' · ') }) });
  }
  return out;
}
let busy = false, again = false, t0;
export async function notifSync() {
  if (!native) return;
  if (busy) { again = true; return }
  busy = true;
  try {
    if ((await notifPerm(false)) !== 'granted') return;
    await Notifications.cancelAllScheduledNotificationsAsync();
    if (Platform.OS === 'android') await Notifications.setNotificationChannelAsync('shifts', { name: tr('remTitle'), importance: Notifications.AndroidImportance.HIGH });
    for (const x of items()) {
      await Notifications.scheduleNotificationAsync({
        content: { title: x.title, body: x.body },
        trigger: { type: Notifications.SchedulableTriggerInputTypes.DATE, date: x.at, channelId: 'shifts' },
      });
    }
  } catch {} finally { busy = false; if (again) { again = false; notifSync() } }
}
onSave(() => { clearTimeout(t0); t0 = setTimeout(notifSync, 3000) });
// при открытии приложения: если напоминание на завтра уже пора показать — сообщение внизу (как на сайте)
export function checkReminders() {
  const now = new Date(), [hh, mm] = getRem().time.split(':').map(Number);
  if (now < new Date(now.getFullYear(), now.getMonth(), now.getDate(), hh, mm)) return;
  const k = fmt(new Date(now.getFullYear(), now.getMonth(), now.getDate() + 1));
  let last; try { last = localStorage.getItem(RL) } catch {}
  if (last === k) return;
  const list = reminderItems(k); if (!list.length) return;
  try { localStorage.setItem(RL, k) } catch {}
  toast(tr('remTomorrow', { list: list.join(' · ') }), false, 9000);
}
