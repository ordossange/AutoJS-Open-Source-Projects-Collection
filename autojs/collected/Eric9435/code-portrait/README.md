# Code Portrait

A browser experiment that renders a photograph through dense text and adjusts typography using image dimensions and brightness.

## Implementation

- `index.html` — text generation and canvas-based image analysis.
- `style.css` — portrait presentation.
- `auto.js` — image aspect-ratio and text-density adjustments.
- `face.jpg` — source photograph.

The inline script estimates average luminance and adapts contrast, brightness, font size, line height, and letter spacing.

## Run locally

Clone the repository and serve its root with Python 3:

```bash
git clone https://github.com/Eric9435/code-portrait.git
cd code-portrait
python3 -m http.server 5500
```

Open http://localhost:5500. A static host can serve the same files; no application build is required.

## Customization

Replace `face.jpg` with your own image or update its path in the HTML, JavaScript, and CSS. Modify the base text and repetition count in `index.html` to change the portrait texture.

## Current limitations

This is an experimental page. The current HTML contains a malformed external-script closing tag (`<script src="auto.js"><script>`); correct that markup before relying on the inline canvas workflow. This documentation update does not change the implementation.

No build system or automated tests are included.

## Maintainer

[Aung Phone Myat (Eric)](https://github.com/Eric9435)
