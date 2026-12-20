// Deriv API types

export type Digit = 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9;

export interface Tick {
  epoch: number;
  quote: number;
  pip_size: number;
  digit: Digit;
}

export type StrategyType =
  | 'OVER_UNDER'
  | 'EVEN_ODD'
  | 'DIFFERS'
  | 'MATCHES'
  | 'RISE_FALL'
  | 'HIGH_LOW';

export interface StrategyInfo {
  id: StrategyType;
  label: string;
  description: string;
  icon: string;
}

export const STRATEGIES: StrategyInfo[] = [
  {
    id: 'OVER_UNDER',
    label: 'Over / Under',
    description: 'Analyzes digits 0-4 (Under) vs 5-9 (Over)',
    icon: 'ArrowUpDown',
  },
  {
    id: 'EVEN_ODD',
    label: 'Even / Odd',
    description: 'Even vs Odd digit dominance (>=7% deviation)',
    icon: 'Divide',
  },
  {
    id: 'DIFFERS',
    label: 'Differs',
    description: 'Identifies the coldest (least frequent) digit',
    icon: 'Diff',
  },
  {
    id: 'MATCHES',
    label: 'Matches',
    description: 'Identifies the hottest (most frequent) digit',
    icon: 'Target',
  },
  {
    id: 'RISE_FALL',
    label: 'Rise / Fall',
    description: 'Tick-by-tick price movement (>=8% deviation)',
    icon: 'TrendingUp',
  },
  {
    id: 'HIGH_LOW',
    label: 'High / Low',
    description: 'Highest and lowest tick in a window',
    icon: 'ChevronsUpDown',
  },
];

export type MarketSymbol =
  | 'R_10'
  | 'R_25'
  | 'R_50'
  | 'R_75'
  | 'R_100'
  | 'BOOM_500'
  | 'BOOM_1000'
  | 'CRASH_500'
  | 'CRASH_1000'
  | 'stpRNG'
  | '1HZ10'
  | '1HZ25'
  | '1HZ50'
  | '1HZ75'
  | '1HZ100';

export interface MarketInfo {
  symbol: MarketSymbol;
  name: string;
  category: 'Synthetic Index' | 'Crash/Boom' | 'Count' | 'Volatility';
  display_name: string;
}

export const MARKETS: MarketInfo[] = [
  { symbol: 'R_10', name: 'Volatility 10 Index', category: 'Volatility', display_name: 'Vol 10' },
  { symbol: 'R_25', name: 'Volatility 25 Index', category: 'Volatility', display_name: 'Vol 25' },
  { symbol: 'R_50', name: 'Volatility 50 Index', category: 'Volatility', display_name: 'Vol 50' },
  { symbol: 'R_75', name: 'Volatility 75 Index', category: 'Volatility', display_name: 'Vol 75' },
  { symbol: 'R_100', name: 'Volatility 100 Index', category: 'Volatility', display_name: 'Vol 100' },
  { symbol: 'BOOM_500', name: 'Boom 500 Index', category: 'Crash/Boom', display_name: 'Boom 500' },
  { symbol: 'BOOM_1000', name: 'Boom 1000 Index', category: 'Crash/Boom', display_name: 'Boom 1000' },
  { symbol: 'CRASH_500', name: 'Crash 500 Index', category: 'Crash/Boom', display_name: 'Crash 500' },
  { symbol: 'CRASH_1000', name: 'Crash 1000 Index', category: 'Crash/Boom', display_name: 'Crash 1000' },
  { symbol: 'stpRNG', name: 'Stp RNG Index', category: 'Synthetic Index', display_name: 'StpRNG' },
  { symbol: '1HZ10', name: 'Volatility 10 (1s)', category: 'Volatility', display_name: 'Vol 10 (1s)' },
  { symbol: '1HZ25', name: 'Volatility 25 (1s)', category: 'Volatility', display_name: 'Vol 25 (1s)' },
  { symbol: '1HZ50', name: 'Volatility 50 (1s)', category: 'Volatility', display_name: 'Vol 50 (1s)' },
  { symbol: '1HZ75', name: 'Volatility 75 (1s)', category: 'Volatility', display_name: 'Vol 75 (1s)' },
  { symbol: '1HZ100', name: 'Volatility 100 (1s)', category: 'Volatility', display_name: 'Vol 100 (1s)' },
];

export const DIGIT_COLORS: Record<Digit, string> = {
  0: '#ef4444',
  1: '#f97316',
  2: '#eab308',
  3: '#22c55e',
  4: '#10b981',
  5: '#06b6d4',
  6: '#3b82f6',
  7: '#6366f1',
  8: '#a855f7',
  9: '#ec4899',
};

export interface DigitStat {
  digit: Digit;
  count: number;
  percentage: number;
  power: number;
}

export interface OverUnderAnalysis {
  underPercent: number;
  overPercent: number;
  underCount: number;
  overCount: number;
  highestUnderDigit: Digit;
  highestOverDigit: Digit;
  dominantSide: 'OVER' | 'UNDER' | 'NEUTRAL';
  dominantPercent: number;
  isStrongSignal: boolean;
  warningDigit: Digit | null;
  warningMessage: string;
  entryDigit: Digit | null;
  skipTicks: number;
  last15PriceFavor: 'OVER' | 'UNDER' | 'NEUTRAL';
  suggestion: string;
  suggestionRange: '500-60' | 'none';
  suggestionFavor: 'OVER' | 'UNDER' | 'NEUTRAL';
}

export interface EvenOddAnalysis {
  evenPercent: number;
  oddPercent: number;
  deviation: number;
  dominantSide: 'EVEN' | 'ODD' | 'NEUTRAL';
  isSignal: boolean;
}

export interface RiseFallAnalysis {
  risePercent: number;
  fallPercent: number;
  deviation: number;
  dominantSide: 'RISE' | 'FALL' | 'NEUTRAL';
  isSignal: boolean;
}

export interface DiffersAnalysis {
  coldestDigit: Digit;
  coldestPercent: number;
  isSignal: boolean;
}

export interface MatchesAnalysis {
  hottestDigit: Digit;
  hottestPercent: number;
  powerScore: number;
  isSignal: boolean;
}

export interface HighLowAnalysis {
  highestTick: number;
  lowestTick: number;
  highestDigit: Digit;
  lowestDigit: Digit;
}

export interface MarketAnalysis {
  symbol: MarketSymbol;
  ticks: Tick[];
  digitDistribution: DigitStat[];
  lastDigits: Digit[];
  last7Digits: Digit[];
  overUnder: OverUnderAnalysis;
  evenOdd: EvenOddAnalysis;
  riseFall: RiseFallAnalysis;
  differs: DiffersAnalysis;
  matches: MatchesAnalysis;
  highLow: HighLowAnalysis;
  lastUpdated: number;
}

export interface TradeSignal {
  strategy: StrategyType;
  market: MarketSymbol;
  side: string;
  digit: Digit | null;
  confidence: number;
  entryDigit: Digit | null;
  skipTicks: number;
  reason: string;
  timestamp: number;
}

export interface TradeRecord {
  id: string;
  market: MarketSymbol;
  strategy: StrategyType;
  contractType: string;
  entryDigit: number | null;
  stake: number;
  payout: number;
  result: 'WIN' | 'LOSS' | 'RUN';
  profit: number;
  timestamp: number;
  referenceId?: string;
}

export interface TradingConfig {
  market: MarketSymbol;
  strategy: StrategyType;
  contractType: string;
  ticks: number;
  entryPoint: number | null;
  stake: number;
  martingale: boolean;
  martingaleMultiplier: number;
  takeProfit: number;
  stopLoss: number;
  autoTrade: boolean;
}
