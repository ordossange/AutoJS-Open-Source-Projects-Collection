// index.js — entry point of purechart (safe for every bundler).
//
// Importing this file: gives you every render function + REGISTERS <purechart-chart>. Does NOT load CSS
// itself (avoids a 404 under a bundler when pointing into node_modules). The consumer loads CSS once:
//   - with a bundler:  import 'purechart/chart.css'
//   - no build:        import 'purechart/auto'  (auto-inserts a <link>), or add a <link> yourself
//
// Note: ./purechart-chart.js touches customElements (browser-only). When testing with node:test,
// import ./core.js, ./bar.js, … directly (all pure, no DOM access).

import './purechart-chart.js';
import './tooltip.js'; // instant tooltip (CSS handles highlight/hover)

export { barChart } from './bar.js';
export { lineChart } from './line.js';
export { comboChart } from './combo.js';
export { heatmapChart, matrixToCells } from './heatmap.js';
export { pieChart } from './pie.js';
export { hbarChart } from './hbar.js';
export { sparkline } from './sparkline.js';
export { gaugeChart } from './gauge.js';
export { scatterChart } from './scatter.js';
export { deliveryBarChart, chartLegend, DELIVERY_SERIES } from './presets.js';
export * as chartCore from './core.js';
