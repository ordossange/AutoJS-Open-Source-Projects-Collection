# PCB Stencil Holder Generator

Parametric web app that generates 3D-printable PCB holders for applying solder paste through a stencil. Runs in the browser, exports STL.

**Live app:** https://piotrsako.github.io/PCB-Stencil-Holder-Generator/

## Running locally

On Windows, double-click `uruchom.bat`, or run in this folder:

```bash
python -m http.server 8765
```

Then open http://localhost:8765/. A server is needed because browsers don't load JS modules opened directly from disk (`file://`). The libraries (three.js and manifold-3d) are loaded from a CDN, so an internet connection is required.

## Automatic and manual mode

In **Automatic** mode (default) you only enter the PCB shape, size and thickness, plus the stencil size. The generator picks the rest (ledge, cutouts, base thickness, rails, clearances), and those settings are hidden from the form. Values grow more slowly than linearly with size (curves in `js/auto.js`) and are clamped to the space available in the base. When space runs out, the edge notch disappears and the finger cutouts shrink or move to the top and bottom.

Switching to **Manual** mode starts from the automatically picked values, so you can fine-tune them.

## What it generates

- a base with a pocket for a rectangular or round PCB, as deep as the PCB is thick (the board sits flush with the surface),
- a through opening under the PCB with a support ledge around it,
- finger cutouts on the sides of the pocket,
- a semicircular notch on the edge of the base,
- rails at the top corners that position the stencil. You enter the stencil size and the base adapts so the stencil (with clearance) fits between the rails. Base height = stencil height.
- optional corner reliefs in the pocket (for sharp PCB corners).

The interface is in English and Polish (PL / EN switch in the header; defaults to the browser language). Parameters are saved automatically in the browser. The "Save" and "Load" buttons export them to a JSON file and back.

## Files

- `js/params.js` – parameter list and defaults (the form is generated from it),
- `js/auto.js` – automatic parameter selection (curve control points at the top of the file),
- `js/geometry.js` – solid modelling (manifold-3d boolean operations) and validation,
- `js/viewer.js` – 3D preview (three.js),
- `js/stl.js` – binary STL export,
- `js/i18n.js` – UI and message translations (PL / EN),
- `js/main.js` – user interface,
- `CLAUDE.md` – project context for Claude Code (loaded automatically; in Polish),
- `docs/HISTORIA.md` – history of design decisions, test results and ideas for next steps (in Polish),
- `docs/test-matrix.js` – auto-mode test on popular boards (instructions in the file),
- `docs/referencja/` – reference screenshots the holder's design is based on.

## License

MIT, see [LICENSE](LICENSE).
