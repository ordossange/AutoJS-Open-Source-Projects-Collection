// Leitor de formatos de arquivos .xlsx: fonte, tamanho, cores, preenchimento, bordas e alinhamento de cada célula.
// A biblioteca de leitura (SheetJS) não traz esses dados, então o zip e o styles.xml são lidos aqui.
(function (root) {
  const dec = new TextDecoder('utf-8');

  // ---------- zip ----------
  function listZip(bytes) {
    const dv = new DataView(bytes.buffer, bytes.byteOffset, bytes.byteLength);
    let eocd = -1;
    for (let p = bytes.length - 22; p >= Math.max(0, bytes.length - 66000); p--) {
      if (dv.getUint32(p, true) === 0x06054b50) {
        eocd = p;
        break;
      }
    }
    if (eocd < 0) throw new Error('zip inválido');
    const count = dv.getUint16(eocd + 10, true);
    let p = dv.getUint32(eocd + 16, true);
    const files = new Map();
    for (let i = 0; i < count; i++) {
      if (dv.getUint32(p, true) !== 0x02014b50) break;
      const method = dv.getUint16(p + 10, true);
      const csize = dv.getUint32(p + 20, true);
      const nameLen = dv.getUint16(p + 28, true);
      const extraLen = dv.getUint16(p + 30, true);
      const commentLen = dv.getUint16(p + 32, true);
      const offset = dv.getUint32(p + 42, true);
      const name = dec.decode(bytes.subarray(p + 46, p + 46 + nameLen));
      files.set(name, { method, csize, offset });
      p += 46 + nameLen + extraLen + commentLen;
    }
    return files;
  }

  async function inflate(raw) {
    const stream = new Blob([raw]).stream().pipeThrough(new DecompressionStream('deflate-raw'));
    return new Uint8Array(await new Response(stream).arrayBuffer());
  }

  async function extract(bytes, entry) {
    const dv = new DataView(bytes.buffer, bytes.byteOffset, bytes.byteLength);
    const nameLen = dv.getUint16(entry.offset + 26, true);
    const extraLen = dv.getUint16(entry.offset + 28, true);
    const start = entry.offset + 30 + nameLen + extraLen;
    const data = bytes.subarray(start, start + entry.csize);
    if (entry.method === 0) return data;
    if (entry.method === 8) return inflate(data);
    throw new Error('compressão não suportada: ' + entry.method);
  }

  // ---------- cores ----------
  const INDEXED = ('000000 FFFFFF FF0000 00FF00 0000FF FFFF00 FF00FF 00FFFF 000000 FFFFFF FF0000 00FF00 0000FF FFFF00 FF00FF 00FFFF ' +
    '800000 008000 000080 808000 800080 008080 C0C0C0 808080 9999FF 993366 FFFFCC CCFFFF 660066 FF8080 0066CC CCCCFF ' +
    '000080 FF00FF FFFF00 00FFFF 800080 800000 008080 0000FF 00CCFF CCFFFF CCFFCC FFFF99 99CCFF FF99CC CC99FF FFCC99 ' +
    '3366FF 33CCCC 99CC00 FFCC00 FF9900 FF6600 666699 969696 003366 339966 003300 333300 993300 993366 333399 333333').split(' ');
  const DEFAULT_THEME = ['FFFFFF', '000000', 'E7E6E6', '44546A', '4472C4', 'ED7D31', 'A5A5A5', 'FFC000', '5B9BD5', '70AD47', '0563C1', '954F72'];

  function parseTheme(xml) {
    if (!xml) return DEFAULT_THEME;
    const doc = new DOMParser().parseFromString(xml, 'application/xml');
    const scheme = doc.querySelector('clrScheme');
    if (!scheme) return DEFAULT_THEME;
    const hex = {};
    for (const node of scheme.children) {
      const c = node.firstElementChild;
      if (c) hex[node.localName] = ((c.localName === 'sysClr' ? c.getAttribute('lastClr') : c.getAttribute('val')) || '').toUpperCase();
    }
    // ordem usada pelos índices "theme" do SpreadsheetML
    const order = ['lt1', 'dk1', 'lt2', 'dk2', 'accent1', 'accent2', 'accent3', 'accent4', 'accent5', 'accent6', 'hlink', 'folHlink'];
    return order.map((k, i) => (/^[0-9A-F]{6}$/.test(hex[k] || '') ? hex[k] : DEFAULT_THEME[i]));
  }

  function applyTint(hex, tint) {
    if (!tint) return hex;
    const r = parseInt(hex.slice(0, 2), 16) / 255;
    const g = parseInt(hex.slice(2, 4), 16) / 255;
    const b = parseInt(hex.slice(4, 6), 16) / 255;
    const max = Math.max(r, g, b);
    const min = Math.min(r, g, b);
    let h = 0;
    let s = 0;
    let l = (max + min) / 2;
    if (max !== min) {
      const d = max - min;
      s = l > 0.5 ? d / (2 - max - min) : d / (max + min);
      h = max === r ? (g - b) / d + (g < b ? 6 : 0) : max === g ? (b - r) / d + 2 : (r - g) / d + 4;
      h /= 6;
    }
    l = tint < 0 ? l * (1 + tint) : l * (1 - tint) + tint;
    const f = (p, q, t) => {
      t = (t + 1) % 1;
      if (t < 1 / 6) return p + (q - p) * 6 * t;
      if (t < 1 / 2) return q;
      if (t < 2 / 3) return p + (q - p) * (2 / 3 - t) * 6;
      return p;
    };
    let rgb;
    if (s === 0) rgb = [l, l, l];
    else {
      const q = l < 0.5 ? l * (1 + s) : l + s - l * s;
      const p = 2 * l - q;
      rgb = [f(p, q, h + 1 / 3), f(p, q, h), f(p, q, h - 1 / 3)];
    }
    return rgb.map((x) => Math.round(Math.min(1, Math.max(0, x)) * 255).toString(16).padStart(2, '0')).join('').toUpperCase();
  }

  // <color rgb|theme|indexed|auto> -> "#RRGGBB" (undefined = cor automática/padrão)
  function color(el, palette) {
    if (!el) return undefined;
    const rgb = el.getAttribute('rgb');
    if (rgb) return '#' + rgb.slice(-6).toUpperCase();
    const theme = el.getAttribute('theme');
    if (theme !== null && palette[+theme]) return '#' + applyTint(palette[+theme], parseFloat(el.getAttribute('tint') || '0'));
    const idx = el.getAttribute('indexed');
    if (idx !== null && +idx < 64) return '#' + INDEXED[+idx];
    return undefined;
  }

  // ---------- styles.xml ----------
  const flag = (el) => !!el && el.getAttribute('val') !== '0' && el.getAttribute('val') !== 'false';
  const child = (el, name) => (el ? [...el.children].find((c) => c.localName === name) : undefined);

  function parseStyles(xml, palette) {
    const doc = new DOMParser().parseFromString(xml, 'application/xml');
    const list = (parent) => [...((doc.querySelector(parent) || { children: [] }).children)];
    const fonts = list('fonts').map((f) => {
      const u = child(f, 'u');
      return {
        b: flag(child(f, 'b')),
        i: flag(child(f, 'i')),
        u: !!u && u.getAttribute('val') !== 'none',
        s: flag(child(f, 'strike')),
        sz: parseFloat((child(f, 'sz') || { getAttribute: () => '' }).getAttribute('val')) || undefined,
        name: (child(f, 'name') || { getAttribute: () => '' }).getAttribute('val') || undefined,
        color: color(child(f, 'color'), palette),
      };
    });
    const def = fonts[0] || {};
    const fills = list('fills').map((f) => {
      const p = child(f, 'patternFill');
      if (!p || p.getAttribute('patternType') !== 'solid') return undefined;
      return color(child(p, 'fgColor'), palette);
    });
    const borders = list('borders').map((b) => {
      const out = {};
      for (const [side, key] of [['top', 't'], ['bottom', 'b'], ['left', 'l'], ['right', 'r']]) {
        const el = child(b, side);
        const style = el && el.getAttribute('style');
        if (style) out[key] = { s: style, c: color(child(el, 'color'), palette) || '#000000' };
      }
      return Object.keys(out).length ? out : undefined;
    });
    return list('cellXfs').map((xf) => {
      const st = {};
      const font = fonts[+xf.getAttribute('fontId')];
      if (font) {
        if (font.b) st.b = true;
        if (font.i) st.i = true;
        if (font.u) st.u = true;
        if (font.s) st.s = true;
        if (font.name && font.name !== def.name) st.fn = font.name;
        if (font.sz && font.sz !== def.sz) st.sz = font.sz;
        if (font.color && font.color !== def.color) st.fc = font.color;
      }
      const bg = fills[+xf.getAttribute('fillId')];
      if (bg) st.bg = bg;
      const bd = borders[+xf.getAttribute('borderId')];
      if (bd) st.bd = bd;
      const al = child(xf, 'alignment');
      if (al) {
        const h = al.getAttribute('horizontal');
        if (h === 'left' || h === 'justify') st.ha = 'left';
        else if (h === 'center' || h === 'centerContinuous') st.ha = 'center';
        else if (h === 'right') st.ha = 'right';
        const v = al.getAttribute('vertical');
        if (v === 'top' || v === 'center' || v === 'bottom') st.va = v;
        if (al.getAttribute('wrapText') === '1' || al.getAttribute('wrapText') === 'true') st.wr = true;
      }
      return Object.keys(st).length ? st : undefined;
    });
  }

  // ---------- abas ----------
  const attr = (tag, name) => {
    const m = new RegExp('\\b' + name + '="([^"]*)"').exec(tag);
    return m ? m[1] : null;
  };
  const unxml = (s) => s.replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"').replace(/&apos;/g, "'").replace(/&amp;/g, '&');
  const colIndex = (letters) => {
    let n = 0;
    for (const ch of letters) n = n * 26 + (ch.charCodeAt(0) - 64);
    return n - 1;
  };

  function scanSheet(xml, xfs) {
    const out = [];
    const re = /<c\b([^>]*?)\/?>/g;
    let m;
    while ((m = re.exec(xml))) {
      const s = attr(m[1], 's');
      if (!s || s === '0') continue;
      const st = xfs[+s];
      if (!st) continue;
      const ref = /\br="([A-Z]+)(\d+)"/.exec(m[1]);
      if (ref) out.push([+ref[2] - 1, colIndex(ref[1]), st]);
    }
    return out;
  }

  // Devolve Map nomeDaAba -> [[linha, coluna, estilo], …]
  async function read(buf) {
    const bytes = buf instanceof Uint8Array ? buf : new Uint8Array(buf);
    const zip = listZip(bytes);
    const text = async (name) => {
      const e = zip.get(name);
      return e ? dec.decode(await extract(bytes, e)) : null;
    };
    const stylesXml = await text('xl/styles.xml');
    const result = new Map();
    if (!stylesXml) return result;
    const xfs = parseStyles(stylesXml, parseTheme(await text('xl/theme/theme1.xml')));
    const wbXml = await text('xl/workbook.xml');
    const relsXml = await text('xl/_rels/workbook.xml.rels');
    if (!wbXml || !relsXml) return result;
    const rels = new Map();
    for (const m of relsXml.matchAll(/<Relationship\b[^>]*>/g)) rels.set(attr(m[0], 'Id'), attr(m[0], 'Target'));
    for (const m of wbXml.matchAll(/<sheet\b[^>]*>/g)) {
      const name = unxml(attr(m[0], 'name') || '');
      const target = rels.get(attr(m[0], 'r:id'));
      if (!target) continue;
      const xml = await text(target[0] === '/' ? target.slice(1) : 'xl/' + target);
      if (xml) result.set(name, scanSheet(xml, xfs));
    }
    return result;
  }

  root.XlsxStyles = { read };
})(typeof globalThis !== 'undefined' ? globalThis : self);
