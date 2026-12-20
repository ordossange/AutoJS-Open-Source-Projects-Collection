import type {
  MarketSymbol,
  Tick,
  Digit,
  DigitStat,
  MarketAnalysis,
  OverUnderAnalysis,
  EvenOddAnalysis,
  RiseFallAnalysis,
  DiffersAnalysis,
  MatchesAnalysis,
  HighLowAnalysis,
} from './derivTypes';

export function extractDigit(quote: number, pipSize: number = 2): Digit {
  const str = quote.toFixed(pipSize);
  const lastChar = str[str.length - 1];
  const d = parseInt(lastChar, 10);
  if (isNaN(d) || d < 0 || d > 9) return 0;
  return d as Digit;
}

export function computeDigitDistribution(ticks: Tick[]): DigitStat[] {
  const counts = new Array(10).fill(0) as number[];
  for (const t of ticks) {
    counts[t.digit]++;
  }
  const total = ticks.length || 1;
  return Array.from({ length: 10 }, (_, d) => {
    const count = counts[d];
    const percentage = (count / total) * 100;
    const power = percentage - 10;
    return { digit: d as Digit, count, percentage, power };
  });
}

function isOver(d: Digit): boolean {
  return d >= 5;
}
function isUnder(d: Digit): boolean {
  return d <= 4;
}
function isEven(d: Digit): boolean {
  return d % 2 === 0;
}

export function analyzeOverUnder(ticks: Tick[]): OverUnderAnalysis {
  const recent = ticks.slice(-100);
  const overCount = recent.filter((t) => isOver(t.digit)).length;
  const underCount = recent.length - overCount;
  const total = recent.length || 1;
  const overPercent = (overCount / total) * 100;
  const underPercent = (underCount / total) * 100;

  const dist = computeDigitDistribution(recent);
  const underDigits = dist.filter((d) => d.digit <= 4).sort((a, b) => b.count - a.count);
  const overDigits = dist.filter((d) => d.digit >= 5).sort((a, b) => b.count - a.count);
  const highestUnderDigit = underDigits[0]?.digit ?? 0;
  const highestOverDigit = overDigits[0]?.digit ?? 5;

  const dominantSide: 'OVER' | 'UNDER' | 'NEUTRAL' =
    overPercent > underPercent ? 'OVER' : underPercent > overPercent ? 'UNDER' : 'NEUTRAL';
  const dominantPercent = Math.max(overPercent, underPercent);

  const strongUnderDigits = underDigits.filter((d) => d.percentage >= 12).length;
  const strongOverDigits = overDigits.filter((d) => d.percentage >= 12).length;
  const isStrongSignal =
    (dominantSide === 'UNDER' && underPercent >= 55 && strongUnderDigits >= 2) ||
    (dominantSide === 'OVER' && overPercent >= 55 && strongOverDigits >= 2);

  const last15 = ticks.slice(-15);
  const last15Over = last15.filter((t) => isOver(t.digit)).length;
  const last15PriceFavor: 'OVER' | 'UNDER' | 'NEUTRAL' =
    last15Over > 8 ? 'OVER' : last15Over < 7 ? 'UNDER' : 'NEUTRAL';

  let warningDigit: Digit | null = null;
  let warningMessage = '';
  if (dominantSide === 'UNDER' && underPercent >= 55) {
    const overIntrusion = recent.slice(-5).filter((t) => isOver(t.digit));
    if (overIntrusion.length >= 2) {
      const overPower = overDigits[0];
      if (overPower && overPower.power > 0) {
        warningDigit = overPower.digit;
        warningMessage = `Over digit ${overPower.digit} power increasing - under dominance disturbed`;
      }
    }
  } else if (dominantSide === 'OVER' && overPercent >= 55) {
    const underIntrusion = recent.slice(-5).filter((t) => isUnder(t.digit));
    if (underIntrusion.length >= 2) {
      const underPower = underDigits[0];
      if (underPower && underPower.power > 0) {
        warningDigit = underPower.digit;
        warningMessage = `Under digit ${underPower.digit} power increasing - over dominance disturbed`;
      }
    }
  }

  let entryDigit: Digit | null = null;
  if (dominantSide === 'UNDER' && isStrongSignal) entryDigit = highestUnderDigit;
  else if (dominantSide === 'OVER' && isStrongSignal) entryDigit = highestOverDigit;

  let skipTicks = 0;
  if (entryDigit !== null) {
    const last5 = ticks.slice(-5).map((t) => t.digit);
    const opposite = dominantSide === 'UNDER' ? isOver : isUnder;
    for (let i = last5.length - 1; i >= 0; i--) {
      if (opposite(last5[i])) skipTicks++;
      else break;
    }
    skipTicks = Math.min(skipTicks, 5);
  }

  const suggestionRange = '500-60' as const;
  const longWindow = ticks.slice(-500, -60);
  if (longWindow.length > 0) {
    const longOver = longWindow.filter((t) => isOver(t.digit)).length;
    const longUnder = longWindow.length - longOver;
    const suggestionFavor: 'OVER' | 'UNDER' | 'NEUTRAL' =
      longOver > longUnder ? 'OVER' : longUnder > longOver ? 'UNDER' : 'NEUTRAL';
    const suggestion =
      suggestionFavor === dominantSide
        ? `Market has been favoring ${suggestionFavor} in 500-60 window - aligned with current`
        : `Market favoring ${suggestionFavor} in 500-60 window - caution: diverges from current`;
    return {
      underPercent,
      overPercent,
      underCount,
      overCount,
      highestUnderDigit,
      highestOverDigit,
      dominantSide,
      dominantPercent,
      isStrongSignal,
      warningDigit,
      warningMessage,
      entryDigit,
      skipTicks,
      last15PriceFavor,
      suggestion,
      suggestionRange,
      suggestionFavor,
    };
  }

  return {
    underPercent,
    overPercent,
    underCount,
    overCount,
    highestUnderDigit,
    highestOverDigit,
    dominantSide,
    dominantPercent,
    isStrongSignal,
    warningDigit,
    warningMessage,
    entryDigit,
    skipTicks,
    last15PriceFavor,
    suggestion: 'Insufficient data for 500-60 suggestion',
    suggestionRange: 'none',
    suggestionFavor: 'NEUTRAL',
  };
}

export function analyzeEvenOdd(ticks: Tick[]): EvenOddAnalysis {
  const recent = ticks.slice(-100);
  const evenCount = recent.filter((t) => isEven(t.digit)).length;
  const oddCount = recent.length - evenCount;
  const total = recent.length || 1;
  const evenPercent = (evenCount / total) * 100;
  const oddPercent = (oddCount / total) * 100;
  const deviation = Math.abs(evenPercent - oddPercent);
  const dominantSide: 'EVEN' | 'ODD' | 'NEUTRAL' =
    evenPercent > oddPercent ? 'EVEN' : oddPercent > evenPercent ? 'ODD' : 'NEUTRAL';
  return {
    evenPercent,
    oddPercent,
    deviation,
    dominantSide,
    isSignal: deviation >= 7,
  };
}

export function analyzeRiseFall(ticks: Tick[]): RiseFallAnalysis {
  const recent = ticks.slice(-100);
  let riseCount = 0;
  let fallCount = 0;
  for (let i = 1; i < recent.length; i++) {
    if (recent[i].quote > recent[i - 1].quote) riseCount++;
    else if (recent[i].quote < recent[i - 1].quote) fallCount++;
  }
  const total = riseCount + fallCount || 1;
  const risePercent = (riseCount / total) * 100;
  const fallPercent = (fallCount / total) * 100;
  const deviation = Math.abs(risePercent - fallPercent);
  const dominantSide: 'RISE' | 'FALL' | 'NEUTRAL' =
    risePercent > fallPercent ? 'RISE' : fallPercent > risePercent ? 'FALL' : 'NEUTRAL';
  return {
    risePercent,
    fallPercent,
    deviation,
    dominantSide,
    isSignal: deviation >= 8,
  };
}

export function analyzeDiffers(ticks: Tick[]): DiffersAnalysis {
  const recent = ticks.slice(-100);
  const dist = computeDigitDistribution(recent);
  const sorted = [...dist].sort((a, b) => a.count - b.count);
  const coldest = sorted[0];
  return {
    coldestDigit: coldest.digit,
    coldestPercent: coldest.percentage,
    isSignal: coldest.percentage < 8,
  };
}

export function analyzeMatches(ticks: Tick[]): MatchesAnalysis {
  const recent = ticks.slice(-100);
  const dist = computeDigitDistribution(recent);
  const sorted = [...dist].sort((a, b) => b.count - a.count);
  const hottest = sorted[0];
  return {
    hottestDigit: hottest.digit,
    hottestPercent: hottest.percentage,
    powerScore: hottest.power,
    isSignal: hottest.percentage >= 14,
  };
}

export function analyzeHighLow(ticks: Tick[]): HighLowAnalysis {
  const recent = ticks.slice(-100);
  if (recent.length === 0) {
    return { highestTick: 0, lowestTick: 0, highestDigit: 0, lowestDigit: 0 };
  }
  let highestTick = recent[0].quote;
  let lowestTick = recent[0].quote;
  for (const t of recent) {
    if (t.quote > highestTick) highestTick = t.quote;
    if (t.quote < lowestTick) lowestTick = t.quote;
  }
  return {
    highestTick,
    lowestTick,
    highestDigit: extractDigit(highestTick, recent[0].pip_size),
    lowestDigit: extractDigit(lowestTick, recent[0].pip_size),
  };
}

export function analyzeMarket(symbol: MarketSymbol, ticks: Tick[]): MarketAnalysis {
  const lastDigits = ticks.slice(-20).map((t) => t.digit).reverse();
  const last7Digits = ticks.slice(-7).map((t) => t.digit).reverse();
  return {
    symbol,
    ticks,
    digitDistribution: computeDigitDistribution(ticks),
    lastDigits,
    last7Digits,
    overUnder: analyzeOverUnder(ticks),
    evenOdd: analyzeEvenOdd(ticks),
    riseFall: analyzeRiseFall(ticks),
    differs: analyzeDiffers(ticks),
    matches: analyzeMatches(ticks),
    highLow: analyzeHighLow(ticks),
    lastUpdated: Date.now(),
  };
}
