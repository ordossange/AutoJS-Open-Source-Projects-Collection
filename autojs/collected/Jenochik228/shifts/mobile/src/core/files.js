// Файлы: сохранить/отправить (копия данных, календарь .ics) через системное «Поделиться» и выбрать файл для импорта.
import { Platform } from 'react-native';
import * as Sharing from 'expo-sharing';
import * as DocumentPicker from 'expo-document-picker';
import { File, Paths } from 'expo-file-system';

export async function saveFile(name, text, mime) {
  if (Platform.OS === 'web') {
    const url = URL.createObjectURL(new Blob([text], { type: mime })), a = document.createElement('a');
    a.href = url; a.download = name; document.body.appendChild(a); a.click(); a.remove(); setTimeout(() => URL.revokeObjectURL(url), 2000);
    return;
  }
  const f = new File(Paths.cache, name);
  try { if (f.exists) f.delete() } catch {}
  f.create(); f.write(text);
  await Sharing.shareAsync(f.uri, { mimeType: mime, dialogTitle: name, UTI: mime === 'text/calendar' ? 'public.calendar-event' : 'public.json' });
}
// выбрать файл и прочитать как текст; null — отменили
export async function pickTextFile() {
  const r = await DocumentPicker.getDocumentAsync({ type: ['application/json', 'text/plain', '*/*'], copyToCacheDirectory: true });
  if (r.canceled || !r.assets || !r.assets[0]) return null;
  const a = r.assets[0];
  if (Platform.OS === 'web') return a.file ? await a.file.text() : await (await fetch(a.uri)).text();
  return await new File(a.uri).text();
}
