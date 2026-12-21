import { useEffect } from 'react';
import { AppSettings } from '../types';
import { SCALE_OPTIONS } from '../utils/constants';

interface UseSyncStateFromSettingsProps {
  settings: AppSettings;
  settingsLoading: boolean;
  settingsLoadedRef: React.MutableRefObject<boolean>;
  state: {
    scaleIndex: number;
    scale: number;
    showWelcome: boolean;
  };
  updateSetting: <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => void;
  i18n: { changeLanguage: (lang: string) => void };
}

export function useSyncStateFromSettings({
  settings,
  settingsLoading,
  settingsLoadedRef,
  state,
  updateSetting,
  i18n,
}: UseSyncStateFromSettingsProps) {
  // 初始化时同步所有设置
  useEffect(() => {
    if (!settingsLoading) {
      const scaleIndex = settings.scale_index ?? 7;
      state.scaleIndex = scaleIndex;
      state.scale = SCALE_OPTIONS[scaleIndex];
      updateSetting('sim_index', settings.sim_index ?? 0);
      updateSetting('format_mode', settings.format_mode ?? 'AutoJs找色');
      updateSetting('loupe_refresh_interval', settings.loupe_refresh_interval ?? 200);
      updateSetting('theme', settings.theme ?? 'system');
      if (settings.language) {
        i18n.changeLanguage(settings.language);
      }
      if (!settingsLoadedRef.current) {
        settingsLoadedRef.current = true;
        state.showWelcome = settings.show_welcome_on_launch ?? true;
      }
    }
  }, [settingsLoading]);

  // scale_index 变化时同步 scale
  useEffect(() => {
    if (!settingsLoading) {
      const scaleIndex = settings.scale_index ?? 7;
      state.scaleIndex = scaleIndex;
      state.scale = SCALE_OPTIONS[scaleIndex];
    }
  }, [settings.scale_index, settingsLoading, state]);
}
