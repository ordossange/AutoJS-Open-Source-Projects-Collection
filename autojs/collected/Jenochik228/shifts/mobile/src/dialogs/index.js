// Все окна приложения по именам: openDlg('cat', {k}) открывает шторку дня и т. д.
import { CatSheet, DaySheet, EmoSheet } from './DaySheets';
import { AskSheet, PromptSheet } from './Ask';
import { MenuSheet } from './Menu';
import { LockSheet, LangSheet, CountrySheet, SubSheet, TypeSheet } from './Misc';
import { SumSheet, FanSheet, FrCalSheet } from './Summary';
import { RoleSheet, HelpSheet } from './Onboarding';
import { PaySheet } from './Pay';

export const DIALOGS = { cat: CatSheet, day: DaySheet, emo: EmoSheet, ask: AskSheet, prompt: PromptSheet, menu: MenuSheet, lock: LockSheet, lang: LangSheet,
  country: CountrySheet, sub: SubSheet, type: TypeSheet, sum: SumSheet, fan: FanSheet, frcal: FrCalSheet, role: RoleSheet, help: HelpSheet, pay: PaySheet };
// окна, которые нельзя закрыть жестом или «Назад» (обучение — только при первом запуске)
export const LOCKED = new Set(['role', 'lock', 'help']);
