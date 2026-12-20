// auto.js — the "convenience" build for no-build / CDN / copy-source usage:
// imports everything like index.js + auto-inserts a <link> to the package's own chart.css
// (resolved via import.meta.url → correct wherever it lives). Re-exports the full API.
//
//   import { barChart } from 'purechart/auto';   // CSS comes along, nothing else to do
//
// Under a bundler prefer the main entry `purechart` + `import 'purechart/chart.css'`.

import './index.js';

const CSS_ID = 'purechart-css';
if (typeof document !== 'undefined' && !document.getElementById(CSS_ID)) {
  const link = document.createElement('link');
  link.id = CSS_ID;
  link.rel = 'stylesheet';
  link.href = new URL('./chart.css', import.meta.url).href;
  document.head.appendChild(link);
}

export * from './index.js';
