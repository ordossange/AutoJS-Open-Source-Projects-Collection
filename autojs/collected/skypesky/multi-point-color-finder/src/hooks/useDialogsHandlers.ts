import { useCallback } from 'react';
import { AppSettings } from '../types';

interface UseDialogsHandlersProps {
  state: {
    showWelcome: boolean;
    showWelcomeManually: boolean;
    showSettings: boolean;
  };
  updateSetting: <K extends keyof AppSettings>(key: K, value: AppSettings[K]) => void;
  loadSettings?: () => Promise<void>;
}

export function useDialogsHandlers({
  state,
  updateSetting,
}: UseDialogsHandlersProps) {
  const handleWelcomeClose = useCallback(() => {
    state.showWelcome = false;
    state.showWelcomeManually = false;
  }, [state]);

  const handleWelcomeDontShowAgain = useCallback(() => {
    updateSetting('show_welcome_on_launch', false);
  }, [updateSetting]);

  const handleSettingsClose = useCallback(() => {
    state.showSettings = false;
  }, [state]);

  return {
    handleWelcomeClose,
    handleWelcomeDontShowAgain,
    handleSettingsClose,
  };
}
