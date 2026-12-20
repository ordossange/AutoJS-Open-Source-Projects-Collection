import { useEffect, useRef, useState, useCallback } from 'react';
import { derivAPI, type ConnectionStatus } from '@/lib/derivApi';
import { analyzeMarket } from '@/lib/analysis';
import type { MarketSymbol, Tick, MarketAnalysis } from '@/lib/derivTypes';

export function useDerivConnection() {
  const [status, setStatus] = useState<ConnectionStatus>('disconnected');
  const [balance, setBalance] = useState<number>(0);
  const [currency, setCurrency] = useState<string>('USD');

  useEffect(() => {
    derivAPI.connect();
    const offStatus = derivAPI.onStatus(setStatus);
    derivAPI.onBalance((b, c) => { setBalance(b); setCurrency(c); });
    return () => { offStatus(); };
  }, []);

  return { status, balance, currency };
}

export function useMarketAnalysis(symbol: MarketSymbol | null, autoSwitch: boolean, allSymbols: MarketSymbol[]) {
  const [analyses, setAnalyses] = useState<Map<MarketSymbol, MarketAnalysis>>(new Map());
  const [activeSymbol, setActiveSymbol] = useState<MarketSymbol | null>(symbol);
  const ticksRef = useRef<Map<MarketSymbol, Tick[]>>(new Map());

  const updateAnalysis = useCallback((sym: MarketSymbol) => {
    const ticks = ticksRef.current.get(sym) || [];
    if (ticks.length < 10) return;
    const analysis = analyzeMarket(sym, ticks);
    setAnalyses((prev) => {
      const next = new Map(prev);
      next.set(sym, analysis);
      return next;
    });
  }, []);

  useEffect(() => {
    const symbols = autoSwitch ? allSymbols : symbol ? [symbol] : [];
    if (!autoSwitch && symbol) setActiveSymbol(symbol);

    const unsubCallbacks: (() => void)[] = [];

    symbols.forEach(async (sym) => {
      if (!ticksRef.current.has(sym)) {
        ticksRef.current.set(sym, []);
        try {
          const history = await derivAPI.getTicksHistory(sym, 1000);
          ticksRef.current.set(sym, history);
          updateAnalysis(sym);
        } catch { /* ignore */ }
      }
      derivAPI.subscribeTicks(sym);
      const off = derivAPI.onTick(sym, (_s, tick) => {
        const arr = ticksRef.current.get(sym) || [];
        arr.push(tick);
        if (arr.length > 1500) arr.shift();
        ticksRef.current.set(sym, arr);
        updateAnalysis(sym);
      });
      unsubCallbacks.push(off);
    });

    return () => {
      unsubCallbacks.forEach((off) => off());
      symbols.forEach((sym) => derivAPI.unsubscribeTicks(sym));
    };
  }, [symbol, autoSwitch, allSymbols, updateAnalysis]);

  const getBestMarket = useCallback((): MarketAnalysis | null => {
    let best: MarketAnalysis | null = null;
    let bestScore = -1;
    analyses.forEach((a) => {
      const ou = a.overUnder;
      const score = ou.dominantPercent + (ou.isStrongSignal ? 20 : 0);
      if (score > bestScore) { bestScore = score; best = a; }
    });
    return best;
  }, [analyses]);

  return { analyses, activeSymbol, setActiveSymbol, getBestMarket };
}
