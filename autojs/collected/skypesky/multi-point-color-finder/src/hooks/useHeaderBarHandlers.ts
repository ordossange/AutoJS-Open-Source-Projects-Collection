import { useCallback } from 'react';

interface UseHeaderBarHandlersProps {
  state: {
    showWelcomeManually: boolean;
    showSettings: boolean;
  };
}

export function useHeaderBarHandlers({ state }: UseHeaderBarHandlersProps) {
  const handleShowWelcome = useCallback(() => {
    state.showWelcomeManually = true;
  }, [state]);

  const handleShowSettings = useCallback(() => {
    state.showSettings = true;
  }, [state]);

  return {
    handleShowWelcome,
    handleShowSettings,
  };
}
