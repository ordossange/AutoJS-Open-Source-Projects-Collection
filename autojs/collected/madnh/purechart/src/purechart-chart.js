// purechart-chart.js — thin web-component wrapping the pure renderers.
// Lets you use it declaratively anywhere:
//   <purechart-chart type="bar"></purechart-chart>   then  el.series = [...]; el.data = buckets;
//   <purechart-chart type="heatmap"></purechart-chart> then el.config = {...}; el.data = cells;
// The real renderers live in bar.js/heatmap.js (testable, no DOM needed); the component only
// handles the lifecycle + injecting HTML. Ready to grow interaction later (click/hover) without
// touching the pure part.

import { barChart } from './bar.js';
import { lineChart } from './line.js';
import { comboChart } from './combo.js';
import { heatmapChart } from './heatmap.js';
import { pieChart } from './pie.js';
import { hbarChart } from './hbar.js';
import { sparkline } from './sparkline.js';
import { gaugeChart } from './gauge.js';
import { scatterChart } from './scatter.js';

/** @typedef {import('./types.js').Bucket} Bucket */
/** @typedef {import('./types.js').HeatCell} HeatCell */
/** @typedef {import('./types.js').PieSlice} PieSlice */
/** @typedef {import('./types.js').HBarItem} HBarItem */
/** @typedef {import('./types.js').ScatterPoint} ScatterPoint */
/** @typedef {import('./types.js').Series} Series */
/** @typedef {import('./types.js').ChartData} ChartData */
/** @typedef {import('./types.js').ChartOpts} ChartOpts */

/**
 * <purechart-chart type="bar|line|combo|heatmap|pie|hbar|sparkline|gauge|scatter">
 * Wraps the pure renderers. Feed data in one of 3 ways (priority: property > attribute > content):
 *
 * 1) Declarative via CONTENT (renders itself once the component is defined, no JS needed):
 *    <purechart-chart type="bar">
 *      <script type="application/json">{ "series":[…], "config":{…}, "data":[…] }</script>
 *    </purechart-chart>
 *
 * 2) `payload` attribute (one combined JSON blob, for small data):
 *    <purechart-chart type="gauge" payload='{"data":58,"config":{"max":100,"unit":"%"}}'></purechart-chart>
 *
 * 3) Property (dynamic/realtime):
 *    el.series = [...]; el.config = {...}; el.data = buckets;  // set .data last
 */
class UiChart extends HTMLElement {
  static get observedAttributes() { return ['type', 'payload']; }

  /** @type {ChartData=} */ _data;
  /** @type {Series[]=} */ _series;
  /** @type {ChartOpts=} */ _config;
  /** @type {boolean} received data from a JS property → ignore the declarative source */
  _fromProp = false;

  /** @param {ChartData} v */
  set data(v) { this._data = v; this._fromProp = true; this._render(); }
  /** @returns {ChartData=} */
  get data() { return this._data; }

  /** @param {Series[]} v  (bar/line; combo uses config.bars/lines) */
  set series(v) { this._series = v; this._fromProp = true; this._render(); }
  /** @returns {Series[]=} */
  get series() { return this._series; }

  /** @param {ChartOpts} v */
  set config(v) { this._config = v; this._fromProp = true; this._render(); }
  /** @returns {ChartOpts=} */
  get config() { return this._config; }

  connectedCallback() {
    // If there's no data yet and the DOM is still parsing, the child <script> may not be ready → wait, then hydrate.
    if (this._data == null && !this._fromProp && this._readDeclarative() == null
        && this.ownerDocument.readyState === 'loading') {
      const on = () => { this.ownerDocument.removeEventListener('DOMContentLoaded', on); this._hydrate(); this._render(); };
      this.ownerDocument.addEventListener('DOMContentLoaded', on);
      return;
    }
    this._hydrate();
    this._render();
  }

  attributeChangedCallback() {
    if (this.isConnected) { this._hydrate(); this._render(); }
  }

  // Read the declarative source: prefer the child <script type="application/json">, then the payload attribute.
  /** @returns {string | null} */
  _readDeclarative() {
    const s = this.querySelector(':scope > script[type="application/json"]');
    const txt = s && s.textContent;
    if (txt && txt.trim()) return txt;
    return this.getAttribute('payload');
  }

  // Load { series, config, data } from content/attribute (do NOT override values already set via property).
  _hydrate() {
    if (this._fromProp) return;
    const raw = this._readDeclarative();
    if (!raw) return;
    let obj;
    try { obj = JSON.parse(raw); } catch { return; } // JSON.parse (not eval) → safe
    if (!obj || typeof obj !== 'object' || Array.isArray(obj)) return;
    if (obj.series != null) this._series = obj.series;
    if (obj.config != null) this._config = obj.config;
    if (obj.data != null) this._data = obj.data;
  }

  _render() {
    if (!this.isConnected) return;
    const data = this._data;
    if (data == null) { this.innerHTML = ''; return; }
    const type = this.getAttribute('type') || 'bar';
    const series = this._series || [];
    const cfg = this._config || {};
    this.innerHTML = this._html(type, data, series, cfg);
  }

  /**
   * @param {string} type
   * @param {ChartData} data
   * @param {Series[]} series
   * @param {ChartOpts} cfg
   * @returns {string}
   */
  _html(type, data, series, cfg) {
    switch (type) {
      case 'bar':
        return barChart(/** @type {Bucket[]} */ (data), series, /** @type {import('./types.js').BarOpts} */ (cfg));
      case 'line':
        return lineChart(/** @type {Bucket[]} */ (data), series, /** @type {import('./types.js').LineOpts} */ (cfg));
      case 'combo':
        return comboChart(/** @type {Bucket[]} */ (data), /** @type {import('./types.js').ComboOpts} */ (cfg));
      case 'heatmap':
        return heatmapChart(/** @type {HeatCell[]} */ (data), /** @type {import('./types.js').HeatmapOpts} */ (cfg));
      case 'pie':
        return pieChart(/** @type {PieSlice[]} */ (data), /** @type {import('./types.js').PieOpts} */ (cfg));
      case 'hbar':
        return hbarChart(/** @type {HBarItem[]} */ (data), /** @type {import('./types.js').HBarOpts} */ (cfg));
      case 'sparkline':
        return sparkline(/** @type {number[]} */ (data), /** @type {import('./types.js').SparkOpts} */ (cfg));
      case 'gauge':
        return gaugeChart(/** @type {number} */ (data), /** @type {import('./types.js').GaugeOpts} */ (cfg));
      case 'scatter':
        return scatterChart(/** @type {ScatterPoint[]} */ (data), /** @type {import('./types.js').ScatterOpts} */ (cfg));
      default:
        return '';
    }
  }
}

if (!customElements.get('purechart-chart')) customElements.define('purechart-chart', UiChart);
