/**
 * risk-history.js — 每日整體風險評分／TAIEX 收盤 歷史序列
 * ------------------------------------------------------------------
 * 每日更新流程在寫完 dashboard.js 之後，於此檔案 points 陣列尾端
 * 追加當天一筆（見 README「每日更新流程」）。不倒序、不覆寫舊資料；
 * 若當天官方數字事後更正，比照 dashboard.js 的原則在 note 裡註記，
 * 不可靜默覆蓋歷史值。
 *
 * date   : 該筆評分所依據的「資料交易日」（非發布日），格式 M/D
 * v      : 對應 dashboard.js 的 meta.version
 * score  : scores.overall.score
 * signal : scores.overall.signal（'g'/'y'/'r'）
 * taiex  : taiex.close（去除千分位的數字）
 * chg    : taiex.change（數字，含正負號意義以正負數表示）
 */
window.RISK_HISTORY = {
  note: "本站可追溯的最早版本為 v4.2（8/26 收盤），更早的版本未留存歷史資料。",
  points: [
    { date: "8/26", v: "v4.2", score: 6.5, signal: "y", taiex: 45832.62, chg: 663.16 },
    { date: "8/27", v: "v4.3", score: 6.3, signal: "y", taiex: 45975.22, chg: 142.60 },
    { date: "8/28", v: "v4.4", score: 5.0, signal: "y", taiex: 46331.45, chg: 356.23 },
    { date: "8/31", v: "v4.5", score: 4.7, signal: "r", taiex: 46128.47, chg: -202.98 },
    { date: "9/1",  v: "v4.7", score: 4.6, signal: "r", taiex: 46948.72, chg: 820.25 },
    { date: "9/2",  v: "v4.9", score: 4.6, signal: "r", taiex: 46164.72, chg: -784.00 },
    { date: "9/3",  v: "v5.0", score: 4.9, signal: "r", taiex: 45857.66, chg: -307.06 },
    { date: "9/4",  v: "v5.1", score: 5.0, signal: "r", taiex: 46551.13, chg: 693.47 },
    { date: "9/7",  v: "v5.2", score: 5.3, signal: "y", taiex: 47326.27, chg: 775.14 },
    { date: "9/8",  v: "v5.3", score: 4.9, signal: "r", taiex: 47105.78, chg: -220.49 },
    { date: "9/9",  v: "v5.4", score: 4.5, signal: "r", taiex: 47183.36, chg: 77.58 },
    { date: "9/10", v: "v5.5", score: 3.5, signal: "r", taiex: 46940.49, chg: -242.87 },
    { date: "9/11", v: "v5.6", score: 3.9, signal: "r", taiex: 46184.85, chg: -755.64 },
    { date: "9/14", v: "v5.7", score: 3.1, signal: "r", taiex: 45862.52, chg: -322.33 },
    { date: "9/15", v: "v5.8", score: 2.7, signal: "r", taiex: 45511.49, chg: -351.03 },
    { date: "9/16", v: "v5.9", score: 3.0, signal: "r", taiex: 45848.90, chg: 337.41 },
    { date: "9/17", v: "v6.0", score: 4.4, signal: "y", taiex: 46288.00, chg: 439.10 },
    { date: "9/18", v: "v6.1", score: 4.7, signal: "y", taiex: 47180.75, chg: 892.75 },
    { date: "9/21", v: "v6.2", score: 5.1, signal: "y", taiex: 47718.84, chg: 538.09 },
    { date: "9/22", v: "v6.3", score: 5.2, signal: "y", taiex: 47800.17, chg: 81.33 },
    { date: "9/23", v: "v6.4", score: 4.4, signal: "y", taiex: 48157.29, chg: 357.12 },
    { date: "9/24", v: "v6.5", score: 3.82, signal: "r", taiex: 48024.60, chg: -132.69 },
    { date: "9/29", v: "v6.8", score: 3.50, signal: "r", taiex: 47631.96, chg: -392.64 },
    { date: "9/30", v: "v6.9", score: 3.74, signal: "r", taiex: 47940.13, chg: 308.17 },
    { date: "10/1", v: "v6.10", score: 4.06, signal: "y", taiex: 48353.49, chg: 413.36 },
    { date: "10/2", v: "v6.11", score: 4.40, signal: "y", taiex: 48475.74, chg: 122.25 },
    { date: "10/5", v: "v6.12", score: 4.68, signal: "y", taiex: 49712.04, chg: 1236.30 },
    { date: "10/6", v: "v6.13", score: 4.74, signal: "y", taiex: 49822.55, chg: 110.51 },
    { date: "10/7", v: "v6.14", score: 4.28, signal: "y", taiex: 49806.37, chg: -16.18 },
    { date: "10/8", v: "v6.15", score: 3.60, signal: "r", taiex: 49313.44, chg: -492.93 },
    { date: "10/12", v: "v6.17", score: 3.42, signal: "r", taiex: 49301.96, chg: -11.48 },
    { date: "10/13", v: "v6.18", score: 3.12, signal: "r", taiex: 48341.31, chg: -960.65 },
    { date: "10/14", v: "v6.19", score: 2.80, signal: "r", taiex: 48625.83, chg: 284.52 },
    { date: "10/15", v: "v6.20", score: 2.92, signal: "r", taiex: 46969.87, chg: -1655.96 },
    { date: "10/16", v: "v6.21", score: 2.66, signal: "r", taiex: 47111.26, chg: 141.39 },
    { date: "10/19", v: "v6.22", score: 2.74, signal: "r", taiex: 46822.08, chg: -289.18 },
    { date: "10/20", v: "v6.23", score: 2.72, signal: "r", taiex: 46292.93, chg: -529.15 },
    { date: "10/21", v: "v6.24", score: 2.92, signal: "r", taiex: 46887.77, chg: 594.84 },
    { date: "10/22", v: "v6.25", score: 2.42, signal: "r", taiex: 46041.43, chg: -846.34 },
    { date: "10/27", v: "v6.28", score: 2.88, signal: "r", taiex: 46096.23, chg: 54.80 },
    { date: "10/28", v: "v6.29", score: 3.10, signal: "r", taiex: 47035.58, chg: 939.35 },
    { date: "10/29", v: "v6.30", score: 2.94, signal: "r", taiex: 46368.33, chg: -667.25 },
    { date: "10/30", v: "v6.31", score: 2.34, signal: "r", taiex: 45211.83, chg: -1156.50 },
    { date: "11/2", v: "v6.32", score: 2.44, signal: "r", taiex: 44920.14, chg: -291.69 },
    { date: "11/3", v: "v6.33", score: 2.26, signal: "r", taiex: 43307.54, chg: -1612.60 },
    { date: "11/4", v: "v6.34", score: 2.46, signal: "r", taiex: 42948.91, chg: -358.63 },
    { date: "11/5", v: "v6.35", score: 1.80, signal: "r", taiex: 41574.72, chg: -1374.19 },
    { date: "11/6", v: "v6.36", score: 1.88, signal: "r", taiex: 39701.64, chg: -1873.08 },
    { date: "11/9", v: "v6.37", score: 2.54, signal: "r", taiex: 41661.70, chg: 1960.06 },
    { date: "11/10", v: "v6.38", score: 2.20, signal: "r", taiex: 42711.92, chg: 1050.22 },
    { date: "11/11", v: "v6.39", score: 2.30, signal: "r", taiex: 44257.15, chg: 1545.23 },
    { date: "11/12", v: "v6.40", score: 2.02, signal: "r", taiex: 43091.87, chg: -1165.28 },
    { date: "11/13", v: "v6.41", score: 2.30, signal: "r", taiex: 43675.12, chg: 583.25 },
    { date: "11/16", v: "v6.42", score: 1.70, signal: "r", taiex: 41040.08, chg: -2635.04 },
    { date: "11/17", v: "v6.43", score: 2.10, signal: "r", taiex: 40092.11, chg: -947.97 },
    { date: "11/18", v: "v6.44", score: 2.12, signal: "r", taiex: 40194.91, chg: 102.80 },
    { date: "11/19", v: "v6.45", score: 1.86, signal: "r", taiex: 38426.89, chg: -1768.02 },
    { date: "11/20", v: "v6.46", score: 1.22, signal: "r", taiex: 36033.29, chg: -2393.60 },
    { date: "11/23", v: "v6.47", score: 1.90, signal: "r", taiex: 36811.89, chg: 778.60 },
    { date: "11/24", v: "v6.48", score: 2.24, signal: "r", taiex: 40122.35, chg: 3310.46 },
    { date: "11/25", v: "v6.49", score: 1.96, signal: "r", taiex: 38195.43, chg: -1926.92 },
    { date: "11/26", v: "v6.50", score: 2.12, signal: "r", taiex: 39151.81, chg: 956.38 },
    { date: "11/27", v: "v6.51", score: 2.20, signal: "r", taiex: 39308.08, chg: 156.27 },
    { date: "11/30", v: "v6.52", score: 2.38, signal: "r", taiex: 41119.55, chg: 1811.47 },
    { date: "12/1", v: "v6.53", score: 2.38, signal: "r", taiex: 41540.04, chg: 420.49 },
    { date: "12/2", v: "v6.54", score: 2.34, signal: "r", taiex: 41252.01, chg: -288.03 },
    { date: "12/3", v: "v6.55", score: 2.38, signal: "r", taiex: 42043.09, chg: 791.08 },
    { date: "12/4", v: "v6.56", score: 1.82, signal: "r", taiex: 40963.46, chg: -1079.63 },
    { date: "12/7", v: "v6.57", score: 1.68, signal: "r", taiex: 38886.28, chg: -2077.18 },
    { date: "12/8", v: "v6.58", score: 1.68, signal: "r", taiex: 38976.81, chg: 90.53 },
    { date: "12/9", v: "v6.59", score: 1.80, signal: "r", taiex: 38633.29, chg: -343.52 },
    { date: "12/10", v: "v6.60", score: 1.90, signal: "r", taiex: 38880.12, chg: 246.83, note: "v6.60補發：session中斷，12/14才回溯補上" },
    { date: "12/11", v: "v6.60", score: 1.40, signal: "r", taiex: 36814.39, chg: -2065.73, note: "v6.60補發：session中斷，12/14才回溯補上" },
    { date: "12/14", v: "v6.61", score: 1.52, signal: "r", taiex: 37028.17, chg: 213.78 },
    { date: "12/15", v: "v6.62", score: 1.46, signal: "r", taiex: 36102.06, chg: -926.11 },
    { date: "12/16", v: "v6.63", score: 1.52, signal: "r", taiex: 36866.52, chg: 764.46 },
    { date: "12/17", v: "v6.64", score: 1.74, signal: "r", taiex: 38267.23, chg: 1400.71 }
  ]
};
