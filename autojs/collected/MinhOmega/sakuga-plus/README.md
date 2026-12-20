# Sakuga Plus

A set of 75 framework-free web components (`<sakuga-*>` custom elements) in a flat manga / sakuga style, with built-in VFX: speed lines, impact frames, halftone, lettering. These are the components behind [Buy or Bye](https://buyorbye.minhvo.site), a community "should I buy it?" voting app.

- **Live demo:** https://buyorbye.minhvo.site/ui/
- **shadcn registry:** https://buyorbye.minhvo.site/r/registry.json

## Install

**With the shadcn CLI.** Items are universal `registry:item`s, so no `components.json` is needed:

```sh
npx shadcn@latest add https://buyorbye.minhvo.site/r/vote.json
npx shadcn@latest add https://buyorbye.minhvo.site/r/sakuga-plus.json   # every component, loaded on demand
```

**Or with plain script tags.** Copy the `sakuga/` folder into your public dir, then:

```html
<script src="/sakuga/sakuga.js"></script>
<script src="/sakuga/plus/auto.js" defer></script>
<!-- every <sakuga-*> tag now loads its own file -->
<sakuga-vote meter yes="41" no="23" value="0"></sakuga-vote>
```

Each component ships with a Markdown doc next to it (`sakuga/plus/<name>.md`) listing its attributes, events and an example.

## Credits and licences

- **Core** (`sakuga/sakuga.js`, `sakuga/toggle.js`): [Sakuga VFX](https://github.com/finktheartist/sakuga-vfx) by Justin Finkelman, MIT. See `sakuga/LICENSE.txt`. Two small local changes, each marked in the code, are listed in `sakuga/PATCHES.md` (the `WORDS` export, and a cap on the effects canvas so 4K/8K screens don't allocate up to ~530 MB).
- **Plus components** (`sakuga/plus/`): © 2026 Buy or Bye, MIT. See `LICENSE` and `sakuga/plus/LICENSE.txt`.
- **Icon path data:** Phosphor Icons, MIT. See `sakuga/plus/ICONS_LICENSE.txt`.
- **Katakana lettering glyphs** in `fx-extra.js`: Dela Gothic One, SIL OFL 1.1. See `sakuga/plus/LICENSE-DelaGothicOne-OFL.txt`.

This repository contains the UI kit only. The Buy or Bye application itself is not open source.
