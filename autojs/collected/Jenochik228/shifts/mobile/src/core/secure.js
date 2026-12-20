// Защищённое хранилище телефона (Keychain на iPhone, Keystore на Android) — для ключа входа и PIN-кода.
// В обычном хранилище приложения их мог бы достать тот, кто получил копию данных телефона; отсюда — нет.
// Запись привязана к этому устройству: в резервные копии и на другие устройства она не переносится.
import { Platform } from 'react-native';
import * as SecureStore from 'expo-secure-store';

const native = Platform.OS !== 'web';
const opt = native ? { keychainAccessible: SecureStore.AFTER_FIRST_UNLOCK_THIS_DEVICE_ONLY } : undefined;
export const sec = {
  get(k) {
    if (native) {
      try {
        let v = SecureStore.getItem(k, opt);
        if (v == null) {   // значение из прежней версии лежит в обычном хранилище — переносим один раз
          const old = localStorage.getItem(k);
          if (old != null) { SecureStore.setItem(k, old, opt); localStorage.removeItem(k); v = old }
        }
        return v;
      } catch { return null }
    }
    try { return localStorage.getItem(k) } catch { return null }
  },
  set(k, v) {
    if (native) { try { SecureStore.setItem(k, v, opt) } catch {} return }
    try { localStorage.setItem(k, v) } catch {}
  },
  del(k) {
    if (native) SecureStore.deleteItemAsync(k, opt).catch(() => {});
    try { localStorage.removeItem(k) } catch {}
  },
};
