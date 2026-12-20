/**
 * HTML Kit reference: optional Vega-Lite bridge.
 * Copy, adapt, or import this file when the integration is useful.
 * Vega, Vega-Lite, Vega-Embed, and Flint are not included.
 */

function isElement(value) {
  return Boolean(value && value.nodeType === 1);
}

function resolveElement(target, document = globalThis.document) {
  if (isElement(target)) return target;
  if (typeof target === "string") {
    try {
      return document?.querySelector(target) || null;
    } catch {
      return null;
    }
  }
  return null;
}

function resolveTokenRoot(element, document = globalThis.document) {
  return element?.closest?.("[data-kit]") || document?.querySelector("[data-kit]") || document?.documentElement;
}

function readToken(styles, name, fallback) {
  const value = styles.getPropertyValue(name).trim();
  return value || fallback;
}

function mergeObjects(base, override) {
  const result = { ...base };
  Object.entries(override || {}).forEach(([key, value]) => {
    if (
      value &&
      typeof value === "object" &&
      !Array.isArray(value) &&
      base[key] &&
      typeof base[key] === "object" &&
      !Array.isArray(base[key])
    ) {
      result[key] = mergeObjects(base[key], value);
    } else {
      result[key] = value;
    }
  });
  return result;
}

export function vegaConfig(target, { document = globalThis.document } = {}) {
  const element = resolveElement(target, document) || document?.documentElement;
  if (!element || !globalThis.getComputedStyle) return {};
  const styles = globalThis.getComputedStyle(resolveTokenRoot(element, document));

  const font = readToken(styles, "--kit-font-chart", '"Source Sans Pro", "Source Sans 3", sans-serif');
  const text = readToken(styles, "--kit-chart-title", "#1b1b18");
  const label = readToken(styles, "--kit-chart-label", "#4d4c46");
  const muted = readToken(styles, "--kit-text-muted", "#706e66");
  const borderStrong = readToken(styles, "--kit-border-strong", "#1b1b18");
  const grid = readToken(styles, "--kit-chart-grid", "#d8d4ca");
  const category = Array.from({ length: 8 }, (_, index) =>
    readToken(styles, `--kit-chart-${index + 1}`, "#3869da")
  );

  return {
    background: null,
    font,
    view: { stroke: null },
    axis: {
      labelFont: font,
      titleFont: font,
      labelColor: label,
      titleColor: text,
      domainColor: borderStrong,
      tickColor: borderStrong,
      gridColor: grid,
      gridOpacity: 0.65,
      domainWidth: 1.25,
      tickWidth: 1,
      labelFontSize: 11,
      titleFontSize: 12,
      titleFontWeight: 700,
      labelPadding: 4,
      titlePadding: 8,
      tickSize: 4
    },
    legend: {
      labelFont: font,
      titleFont: font,
      labelColor: label,
      titleColor: text,
      labelFontSize: 11,
      titleFontSize: 11,
      titleFontWeight: 700,
      symbolStrokeColor: borderStrong
    },
    title: {
      font,
      color: text,
      subtitleColor: muted,
      fontSize: 14,
      fontWeight: 700,
      subtitleFontSize: 11,
      anchor: "start"
    },
    header: {
      labelFont: font,
      titleFont: font,
      labelColor: label,
      titleColor: text,
      labelFontSize: 11,
      titleFontSize: 12
    },
    range: { category }
  };
}

export function embedVegaLite(target, spec, options = {}) {
  const document = options.document || globalThis.document;
  const element = resolveElement(target, document);
  if (!element) return Promise.reject(new Error("HTML Kit could not find the chart host."));

  const embed = options.vegaEmbed || globalThis.vegaEmbed;
  if (typeof embed !== "function") {
    return Promise.reject(new Error("Vega, Vega-Lite, and Vega-Embed must be loaded before embedding."));
  }

  const suppliedConfig = options.config || {};
  const embedOptions = {
    mode: "vega-lite",
    renderer: "svg",
    actions: false,
    ...options,
    config: mergeObjects(vegaConfig(element, { document }), suppliedConfig)
  };
  delete embedOptions.vegaEmbed;
  delete embedOptions.document;

  element.setAttribute("aria-busy", "true");
  element.dataset.kitChartState = "loading";

  return Promise.resolve()
    .then(() => embed(element, spec, embedOptions))
    .then((result) => {
      element.removeAttribute("aria-busy");
      element.dataset.kitChartState = "ready";
      return result;
    })
    .catch((error) => {
      element.removeAttribute("aria-busy");
      element.dataset.kitChartState = "error";
      throw error;
    });
}

export const embed = embedVegaLite;

export function installVegaGlobal(global = globalThis) {
  global.HTMLKitVega = Object.freeze({
    config: vegaConfig,
    embed: embedVegaLite
  });
  return global.HTMLKitVega;
}
