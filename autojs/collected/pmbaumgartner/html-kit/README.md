# HTML Kit

HTML Kit is a small, framework-free reference kit for ordinary HTML.

It provides one directly usable stylesheet, an optional report layer, examples, and a few reference JavaScript behaviors. There is no required build, package manager, or test runner.

## Basic use

```html
<link rel="stylesheet" href="./kit.css">

<body data-kit>
  <main class="kit-shell">
    <h1>Parser benchmark</h1>
    <p>Measured over ten runs on the same corpus.</p>
    <button type="button">Run again</button>
  </main>
</body>
```

For a report-shaped page, load the additive report stylesheet:

```html
<link rel="stylesheet" href="./kit.css">
<link rel="stylesheet" href="./report.css">
```

The CSS is canonical. Copy it, link it, vendor it beside generated output, or inline it.

## Files

- `kit.css` — scoped native defaults, tokens, layouts, generic patterns, utilities, responsive rules, and print behavior.
- `report.css` — optional report header, section, and footer composition.
- `fonts.css` — optional Google Fonts loader. `kit.css` itself makes no font request.
- `catalog.html` — the broad visual reference.
- `examples/` — small complete pages.
- `references/` — optional JavaScript implementations to copy, adapt, or import.

## Optional behavior

The reference modules implement copy buttons, sortable tables, theme toggles, light-DOM tabs, and an optional Vega-Lite bridge.

To try all standard behaviors:

```html
<script type="module" src="./references/auto.js"></script>
```

Or import only one:

```html
<script type="module">
  import { enhanceCopy } from "./references/copy.js";
  enhanceCopy(document);
</script>
```

These modules are examples, not a required runtime dependency or compatibility promise. Generated pages may copy the relevant logic into their own code.

Module scripts normally need a static server. The HTML and CSS remain useful when a page is opened directly or JavaScript is unavailable.

## Single-file handoff

For an offline handoff, the CSS can be copied into `style` elements and the JavaScript module graph can be bundled into one ordinary inline script. The resulting file opens through `file://`; it does not need a server.

From the repository root, this optional export command writes `catalog-standalone.html`:

```bash
node --input-type=module <<'JS'
import { execFileSync } from "node:child_process";
import { readFile, writeFile } from "node:fs/promises";

let html = await readFile("catalog.html", "utf8");
const kit = await readFile("kit.css", "utf8");
const report = await readFile("report.css", "utf8");
const behavior = execFileSync("npx", [
  "--yes", "esbuild", "references/auto.js",
  "--bundle", "--format=iife", "--target=es2020", "--minify"
], { encoding: "utf8" });

const inline = (source, tag, contents) => {
  if (!source.includes(tag)) throw new Error(`Expected tag not found: ${tag}`);
  return source.replace(tag, contents);
};

html = inline(html, '<link rel="stylesheet" href="./kit.css">', `<style data-source="kit.css">\n${kit}\n</style>`);
html = inline(html, '<link rel="stylesheet" href="./report.css">', `<style data-source="report.css">\n${report}\n</style>`);
html = inline(html, '<script type="module" src="./references/auto.js"></script>', "");
html = inline(html, "</body>", `<script>\n${behavior.replaceAll("</script", "<\\/script")}\n</script>\n</body>`);

await writeFile("catalog-standalone.html", html);
JS
```

The command uses `npx` to run esbuild for this export only; it does not add a project dependency. The output contains all styling and standard behaviors used by the catalog. Links from the catalog to separate example pages remain ordinary links. Apply the same pattern to another page by inlining the stylesheets it loads and bundling its JavaScript entry module.

## Conventions

```text
[data-kit]    opt-in style scope
kit-*         presentation and layout classes
--kit-*       design tokens
phk-*         optional composite custom elements
```

Use native HTML first. Add a class for recurring presentation, a data attribute for a small behavior, and a custom element only when a real lifecycle or state model earns it.

## Review

Open `catalog.html` through any static file server to inspect the styles and optional interactions:

```bash
python3 -m http.server
```

This is a manual reference surface, not a required test suite.
