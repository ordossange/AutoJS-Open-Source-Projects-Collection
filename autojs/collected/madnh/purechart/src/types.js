// types.js — shared type definitions for the chart library (JSDoc only, NO runtime).
// Cross-reference from other files with: import('./types.js').Series, etc.
// Helps the editor (VS Code / TS server) suggest types & autocomplete instead of "any".

export {}; // so the file is a valid module

/**
 * Input data for a chart (depends on the type).
 * @typedef {Bucket[] | HeatCell[] | PieSlice[] | HBarItem[] | ScatterPoint[] | number[] | number} ChartData
 */

/**
 * Options for a chart (depends on the type).
 * @typedef {BarOpts | LineOpts | ComboOpts | HeatmapOpts | PieOpts | HBarOpts | SparkOpts | GaugeOpts | ScatterOpts} ChartOpts
 */

/**
 * An item of a horizontal/ranked bar.
 * @typedef {Object} HBarItem
 * @property {string} label
 * @property {number} value
 * @property {string} [color]
 * @property {string} [className]
 * @property {string} [tip]
 */

/**
 * A point of a scatter chart.
 * @typedef {Object} ScatterPoint
 * @property {number} x
 * @property {number} y
 * @property {string} [label]
 * @property {string} [color]
 * @property {string} [className]
 * @property {number} [r]      point radius (px)
 * @property {string} [tip]
 */

/**
 * @typedef {Object} HBarOpts
 * @property {number} [max]            force the scale (default = max value)
 * @property {string} [emptyText]
 * @property {string} [label]
 * @property {string} [unit]
 * @property {(item: HBarItem) => string} [valueFmt]  format the number at the end of the bar
 */

/**
 * @typedef {Object} SparkOpts
 * @property {number} [width=120]
 * @property {number} [height=28]
 * @property {string} [color]         line color (default --purechart-ok)
 * @property {boolean} [area=false]   fill the area below
 * @property {boolean} [dot=true]     dot at the last point
 * @property {number} [min] @property {number} [max]
 */

/**
 * @typedef {Object} GaugeOpts
 * @property {number} [max=100]
 * @property {number} [height=160]
 * @property {string} [emptyText]
 * @property {string} [label]
 * @property {string} [unit]
 * @property {string} [color]         progress arc color (default --purechart-ok)
 * @property {string} [center]        center text (default value+unit)
 * @property {Array<{upTo:number, color:string}>} [thresholds]  pick color by value
 */

/**
 * @typedef {Object} ScatterOpts
 * @property {number} [height=200]
 * @property {number} [xMin] @property {number} [xMax]
 * @property {number} [yMin] @property {number} [yMax]
 * @property {string} [xLabel] @property {string} [yLabel]
 * @property {string} [emptyText]
 * @property {string} [label]
 * @property {number} [r=1.2]         default point radius (in % units)
 */

/**
 * A data series (bar/line). Color comes from className (CSS, themeable) or color (inline).
 * @typedef {Object} Series
 * @property {string} key                 key to read the value from each bucket (b[key])
 * @property {string} [label]             display label (default = key)
 * @property {string} [className]         CSS class that decides the color (e.g. 'purechart-series--ok')
 * @property {string} [color]             inline color overriding className
 * @property {number} [opacity]           opacity (0..1) for a bar segment
 */

/**
 * A time bucket: { t: epochSeconds, [key]: number, ... }.
 * (t is epoch seconds; the remaining keys are numeric values per Series.)
 * @typedef {Object<string, number>} Bucket
 */

/**
 * A cell of a heatmap.
 * @typedef {Object} HeatCell
 * @property {number} x        column index (0..cols-1)
 * @property {number} y        row index (0..rows-1)
 * @property {number} value    value (decides color intensity)
 * @property {string} [tip]    per-cell tooltip (overrides default/opts.tip)
 */

/**
 * A slice of a pie/donut.
 * @typedef {Object} PieSlice
 * @property {number} value          value
 * @property {string|number} [label] label
 * @property {string} [key]          identifier key (for data-slice)
 * @property {string} [color]        inline color (default taken from --purechart-cat-*)
 * @property {string} [tip]          per-slice tooltip
 */

/**
 * @typedef {Object} BarOpts
 * @property {number} [height=120]
 * @property {string} [emptyText]
 * @property {boolean} [axis=true]              show the time axis
 * @property {number} [stepSecs]               bucket width (seconds)
 * @property {boolean} [grouped=false]         sub-bars side by side instead of stacked
 * @property {boolean|((b: Bucket, ctx: {index:number, total:number, series:Series[]}) => string)} [valueLabel]
 *   true → column total; or a function returning the label content for each column
 * @property {boolean} [guide=true]            value guide line on hover
 * @property {boolean} [emphasis=true]         emphasize a series when hovering a segment
 * @property {string} [label]                  aria-label
 */

/**
 * @typedef {Object} LineOpts
 * @property {number} [height=120]
 * @property {string} [emptyText]
 * @property {boolean} [axis=true]
 * @property {number} [stepSecs]
 * @property {boolean} [area=false]   fill the area below the line
 * @property {string} [label]
 */

/**
 * @typedef {Object} ComboOpts
 * @property {Series[]} [bars]        bars (left axis)
 * @property {Series[]} [lines]       lines (right axis if dualAxis)
 * @property {boolean} [grouped=false]
 * @property {boolean} [dualAxis=false]  lines use their own scale on the right
 * @property {number} [leftMax]       force the left scale
 * @property {number} [rightMax]      force the right scale (e.g. 100 for %)
 * @property {number} [height=120]
 * @property {string} [emptyText]
 * @property {boolean} [axis=true]
 * @property {number} [stepSecs]
 * @property {string} [label]
 */

/**
 * @typedef {Object} HeatmapOpts
 * @property {number} [rows]
 * @property {number} [cols]
 * @property {string[]} [rowLabels]
 * @property {Array<string|number>} [colLabels]
 * @property {number} [min=0]
 * @property {number} [max]
 * @property {number} [height=160]
 * @property {string} [emptyText]
 * @property {string} [label]
 * @property {string} [unit]
 * @property {(cell: HeatCell, ctx: {rowLabel:(string|number), colLabel:(string|number), value:number, rowIndex:number, colIndex:number}) => string} [tip]
 * @property {number} [colLabelEvery]  step at which a column label is major
 * @property {number} [rowLabelEvery]  step at which a row label is major
 */

/**
 * @typedef {Object} PieOpts
 * @property {number} [height=200]
 * @property {string} [emptyText]
 * @property {string} [label]
 * @property {number} [donut=0]    hole ratio (0..0.95)
 * @property {boolean} [legend=true]
 * @property {string} [unit]
 * @property {string} [center]     center text of the donut
 */
