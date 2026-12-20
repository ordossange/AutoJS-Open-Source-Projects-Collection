# Instructions for HTML generated with this kit

## Purpose

HTML Kit is a small reference kit for ordinary HTML. It is not an npm package, framework, or required JavaScript runtime.

The canonical files are:

- `kit.css` — native defaults and generic patterns.
- `report.css` — optional report composition, loaded after `kit.css`.
- `fonts.css` — optional network font loader.
- `references/*.js` — example implementations that agents may copy, adapt, or import.

No build or automated test step is required. Do not add packaging, generated mirrors, compatibility aliases, manifests, or release machinery unless a consumer explicitly needs them.

## HTML contract

- Emit semantic HTML first.
- Put `data-kit` on the document body or the smallest subtree receiving kit defaults.
- Load `kit.css`. Add `report.css` only for report-shaped pages.
- Keep useful content visible without JavaScript.
- Do not introduce a front-end framework for static or lightly interactive output.

## Visual hierarchy

- Establish hierarchy with headings, weight, spacing, alignment, and rules before adding containers or alternate surfaces.
- Use `--kit-space-*` tokens for component margins, padding, and gaps.
- Keep ordinary content on the shared paper plane.
- Use `--kit-surface-subtle` only for a functional inset, selected state, toolbar, code region, or loading state.
- Use `kit-panel` only when the contents form a meaningful bounded object.
- Keep geometry square or nearly square. Avoid gradients, glass, soft shadows, decorative pills, and broad tinted cards.
- Prefer semantic color in rules, marks, labels, selection, and focus.

## Behaviors

- Use classes for presentation.
- Use `data-kit-copy`, `data-kit-sortable`, or `data-kit-theme-toggle` for small native-element enhancements.
- Use a `phk-` custom element only for a composite behavior with a lifecycle or public API.
- Treat `references/*.js` as readable examples, not a stable framework API.
- Copy only the behavior a page needs.

## Charts and figures

For data-derived charts, prefer Flint input compiled to Vega-Lite, SVG-first rendering, a `figure` and `figcaption`, and a textual fallback. Do not force screenshots, diagrams, photographs, maps, or specialized graph explorers through Flint.

## Durability

- Copy or inline the canonical CSS for offline, emailed, or long-lived output.
- Keep the page useful when JavaScript, a font, or a chart renderer is unavailable.
- Preserve headings, labels, captions, table headers, keyboard access, focus states, print behavior, and reduced-motion behavior.
- Use `catalog.html` and the examples as optional visual references.

Read `DESIGN.md`, `docs/CLASS_REFERENCE.md`, `docs/COMPONENTS.md`, and `docs/CHARTS.md` before expanding the public vocabulary.
