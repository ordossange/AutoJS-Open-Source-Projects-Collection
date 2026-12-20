// Build sin dependencias: sitio.config.mjs + src/  →  dist/ (100 % estático).
// Uso: node build.mjs
import { readFileSync, writeFileSync, mkdirSync, rmSync, cpSync, existsSync, readdirSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';

const raiz = dirname(fileURLToPath(import.meta.url));
const src = join(raiz, 'src');
const dist = join(raiz, 'dist');
const { default: config } = await import(pathToFileURL(join(raiz, 'sitio.config.mjs')).href + '?' + Date.now());
const { renderPagina, LOGO_SVG, CUADROS } = await import(pathToFileURL(join(src, 'pagina.mjs')).href);

const c = { ...config, url: (config.url || '').replace(/\/+$/, '') };

// Avisos de datos faltantes
const faltan = [
  !c.whatsapp && 'WHATSAPP (los botones llevan a Instagram mientras tanto)',
  !c.url && 'URL del sitio (Open Graph y Schema.org quedan con rutas relativas)',
  !c.direccion && 'DIRECCION',
  !c.horarios.length && 'HORARIOS',
  !c.precio && 'PRECIO (se muestra "consultanos")',
  !c.marcas.length && 'MARCAS',
  !c.comoLlegar.length && 'Cómo llegar desde la Terminal',
];
for (const f of faltan.filter(Boolean)) console.warn('  ⚠ Falta completar en sitio.config.mjs:', f);
if (c.whatsapp && !/^\d{10,15}$/.test(c.whatsapp)) throw new Error('WHATSAPP debe tener solo números con código de país, ej.: 5493624123456');

const nFrames = existsSync(join(src, 'frames')) ? readdirSync(join(src, 'frames')).filter((f) => f.endsWith('.webp')).length : 0;
if (nFrames !== CUADROS) console.warn(`  ⚠ Hay ${nFrames} cuadros en src/frames y se esperaban ${CUADROS}. Corré: node tools/render.mjs`);

// CSS en línea (evita una petición que bloquea el render), minificado simple
const css = readFileSync(join(src, 'css/estilos.css'), 'utf8')
  .replace(/\/\*[\s\S]*?\*\//g, '')
  .replace(/\s*\n\s*/g, '')
  .replace(/\s*([{};,>])\s*/g, '$1')
  .replace(/;}/g, '}')
  .replaceAll('../fonts/', 'fonts/');

rmSync(dist, { recursive: true, force: true });
mkdirSync(dist, { recursive: true });
for (const carpeta of ['js', 'vendor', 'fonts', 'frames', 'img']) {
  if (existsSync(join(src, carpeta))) cpSync(join(src, carpeta), join(dist, carpeta), { recursive: true, filter: (f) => !f.endsWith('logo-original.jpg') });
}
writeFileSync(join(dist, 'img/logo-mm.svg'), LOGO_SVG.replace('<svg ', '<svg xmlns="http://www.w3.org/2000/svg" '));
writeFileSync(join(dist, 'index.html'), renderPagina(c, css));
writeFileSync(join(dist, 'robots.txt'), `User-agent: *\nAllow: /\n${c.url ? `Sitemap: ${c.url}/sitemap.xml\n` : ''}`);
if (c.url) writeFileSync(join(dist, 'sitemap.xml'), `<?xml version="1.0" encoding="UTF-8"?>\n<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9"><url><loc>${c.url}/</loc></url></urlset>\n`);
// Caché larga para recursos estáticos (Netlify y Cloudflare Pages leen _headers; Vercel usa vercel.json)
writeFileSync(join(dist, '_headers'), `/fonts/*\n  Cache-Control: public, max-age=31536000, immutable\n/vendor/*\n  Cache-Control: public, max-age=31536000, immutable\n/frames/*\n  Cache-Control: public, max-age=2592000\n/img/*\n  Cache-Control: public, max-age=2592000\n`);

console.log(`Listo: dist/ (${(readFileSync(join(dist, 'index.html')).length / 1024).toFixed(1)} KB de HTML, ${nFrames} cuadros)`);
