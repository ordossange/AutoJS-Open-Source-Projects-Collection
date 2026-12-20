# HTML Kit design principles

HTML Kit is a reference standard for ordinary HTML, not a framework or a catalogue of every possible widget.

Its job is to make semantic HTML look intentional across generated reports, documentation, static pages, notebooks, and small applications.

## 1. Native HTML is the foundation

Headings, paragraphs, lists, tables, figures, forms, disclosures, and code blocks remain native elements.

Styles are scoped below `[data-kit]` so a full document and an embedded region use the same contract. Useful content must remain understandable without CSS or JavaScript.

## 2. CSS is the source of truth

`kit.css` is canonical and directly loadable. `report.css` is an optional additive layer. `fonts.css` is an explicit network choice.

There is no required compilation, generated distribution, package manifest, or release process. A consumer may add those downstream when it has a concrete need.

## 3. Classes express presentation

Use classes for appearance and composition:

```html
<div class="kit-stack">...</div>
<section class="kit-panel">...</section>
<aside class="kit-callout">...</aside>
```

Keep the generic vocabulary small. Domain-specific styling belongs with the producer that owns it.

## 4. Behavior is progressive

Choose the least powerful enhancement that fits:

1. Native HTML.
2. A class for presentation.
3. A data attribute for a small behavior on an existing element.
4. A light-DOM custom element for a composite object with a real lifecycle.

The JavaScript under `references/` demonstrates these patterns. It is readable material for agents and producers, not a required framework API.

## 5. The visual hierarchy is flat and hard

Prefer, in order:

1. Correct semantic headings and labels.
2. Type size, weight, case, or numeric treatment.
3. Spacing.
4. Alignment.
5. A rule.
6. The single secondary wash for a real inset or selected region.
7. A full perimeter for a meaningful bounded object.

Avoid decorative card stacks, gradients, glass, broad pastel fills, pill-heavy interfaces, and resting shadows.

## 6. Spacing follows one rhythm

Public margins, padding, and gaps use:

```text
2px · 4px · 6px · 8px · 12px · 16px · 24px · 32px · 48px
```

Responsive layouts remove unnecessary outer space before shrinking readable content.

## 7. Reports are an optional layer

`report.css` contains report header, section, and footer composition. Metrics, panels, callouts, tables, figures, toolbars, and layouts remain generic.

## 8. Fonts are explicit

The preferred stacks begin with Source Sans Pro / Source Sans 3 and JetBrains Mono. `kit.css` never requests them. Load `fonts.css` only when a network dependency is acceptable.

## 9. Charts have a semantic boundary

For data-derived charts:

1. Prepare the data before chart assembly.
2. Express chart intent with Flint when it fits.
3. Compile to Vega-Lite.
4. Prefer SVG for durable output.
5. Include a caption and textual fallback.

Screenshots, diagrams, photographs, maps, and specialized explorers remain ordinary semantic figures.

## 10. Components must earn their place

Before adding a component, ask:

- Is native HTML already sufficient?
- Is this only presentation or layout?
- Does it recur across producers?
- Does it have meaningful state, lifecycle, events, or methods?
- Does useful content render before JavaScript?
- Is its public vocabulary smaller than the problem it replaces?

Consistency and restraint matter more than component count.
