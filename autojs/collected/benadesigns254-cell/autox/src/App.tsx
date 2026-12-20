import { useEffect, useState } from 'react';
import { derivAPI } from '@/lib/derivApi';
import { TradingEngine } from '@/components/trading/TradingEngine';
import { useTheme } from '@/hooks/useTheme';

function getAuthToken(): string | null {
  const url = new URL(window.location.href);
  const fromQuery = url.searchParams.get('token');
  if (fromQuery) return fromQuery;

  const fromHash = url.hash.match(/token=([^&]+)/);
  if (fromHash) return fromHash[1];

  try {
    const stored = sessionStorage.getItem('deriv_token');
    if (stored) return stored;
  } catch { /* ignore */ }

  return null;
}

function App() {
  const [authToken, setAuthToken] = useState<string | null>(null);
  const { theme, toggleTheme } = useTheme();

  useEffect(() => {
    const token = getAuthToken();
    setAuthToken(token);
    derivAPI.setAuthToken(token);
    if (token) {
      try { sessionStorage.setItem('deriv_token', token); } catch { /* ignore */ }
    }
  }, []);

  useEffect(() => {
    const handler = (event: MessageEvent) => {
      if (event.data && typeof event.data === 'object' && event.data.type === 'deriv_token') {
        const token = event.data.token;
        if (token && typeof token === 'string') {
          setAuthToken(token);
          derivAPI.setAuthToken(token);
          try { sessionStorage.setItem('deriv_token', token); } catch { /* ignore */ }
        }
      }
    };
    window.addEventListener('message', handler);
    return () => window.removeEventListener('message', handler);
  }, []);

  return <TradingEngine authToken={authToken} theme={theme} onToggleTheme={toggleTheme} />;
}

export default App;
