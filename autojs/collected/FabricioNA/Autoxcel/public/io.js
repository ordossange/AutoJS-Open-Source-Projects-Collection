// Modelo de dados, leitura e gravação das planilhas (independente de DOM).
(function (root, factory) {
  if (typeof module === 'object' && module.exports) {
    module.exports = factory(require('./vendor/xlsx.full.min.js'), require('./formula.js'));
  } else root.SheetIO = factory(root.XLSX, root.FormulaEngine);
})(typeof self !== 'undefined' ? self : this, function (XLSX, FE) {
  const DEF_W = 100;
  const G = typeof globalThis !== 'undefined' ? globalThis : self;
  FE.setFormatter((fmt, v) => XLSX.SSF.format(fmt, v));
  const ERR_CODES = { '#NULL!': 0, '#DIV/0!': 7, '#VALUE!': 15, '#REF!': 23, '#NAME?': 29, '#NUM!': 36, '#N/A': 42 };

  // Modelo: sheet = { name, rows: Cell[][] (esparso), nrows, ncols, widths: [], heights: [], manualH: [], hidR: [], hidC: [],
  //                   freeze: {rows, cols}|null, filter: {r0, c1, c2, r2, crit}|null, merges, delimiter }
  // Cell = { t: 'n'|'s'|'b'|'e'|'z', v, f?, z?, w?, st? }  (t 'z' = célula vazia que só guarda formato)
  // st (estilo, imutável - copie ao alterar): { b, i, u, s: negrito/itálico/sublinhado/tachado, fn: fonte, sz: tamanho em pt,
  //   fc: cor da fonte, bg: cor de fundo ("#RRGGBB"), ha: left|center|right, va: top|center|bottom, wr: quebra de texto,
  //   bd: { t, b, l, r: { s: estilo, c: cor } } }
  function newSheet(name) {
    return {
      name, rows: [], nrows: 0, ncols: 0, widths: [], heights: [], manualH: [], hidR: [], hidC: [],
      freeze: null, filter: null, merges: null, delimiter: null,
    };
  }

  function setCell(sh, r, c, cell) {
    if (cell === undefined) {
      if (sh.rows[r]) delete sh.rows[r][c];
      return;
    }
    (sh.rows[r] || (sh.rows[r] = []))[c] = cell;
    if (hasContent(cell)) {
      if (r >= sh.nrows) sh.nrows = r + 1;
      if (c >= sh.ncols) sh.ncols = c + 1;
    }
  }
  const getCell = (sh, r, c) => (sh.rows[r] ? sh.rows[r][c] : undefined);
  const hasContent = (cell) => !!cell && (cell.f !== undefined || (cell.v !== undefined && cell.v !== ''));

  // Recalcula linhas × colunas a partir do conteúdo (para o contador encolher ao apagar dados).
  // Células só com formato (vazias) não contam, mas continuam existindo.
  function fitSheet(sh) {
    let nr = 0;
    let nc = 0;
    let lastRow = -1;
    sh.rows.forEach((row, r) => {
      if (!row) return;
      row.forEach((cell, c) => {
        if (!cell) return;
        if (r > lastRow) lastRow = r;
        if (!hasContent(cell)) return;
        if (r + 1 > nr) nr = r + 1;
        if (c + 1 > nc) nc = c + 1;
      });
    });
    sh.nrows = nr;
    sh.ncols = nc;
    sh.rows.length = lastRow + 1;
  }

  // ---------- estilos ----------
  const hex6 = (c) => String(c).replace('#', '').toUpperCase();
  const styleKeys = (st) => Object.keys(st || {}).filter((k) => st[k] !== undefined && st[k] !== false);

  // Remove chaves vazias; devolve undefined se não sobrar nada
  function cleanStyle(st) {
    const out = {};
    for (const k of styleKeys(st)) {
      if (k === 'bd') {
        const bd = {};
        for (const side of ['t', 'b', 'l', 'r']) if (st.bd[side] && st.bd[side].s) bd[side] = st.bd[side];
        if (Object.keys(bd).length) out.bd = bd;
      } else out[k] = st[k];
    }
    return Object.keys(out).length ? out : undefined;
  }

  // Cópia da célula com um estilo alterado (patch = objeto parcial; chave com valor undefined remove)
  function withStyle(cell, patch) {
    const base = cell ? { ...cell } : { t: 'z' };
    const st = cleanStyle({ ...(cell && cell.st), ...patch });
    if (st) base.st = st;
    else delete base.st;
    return base;
  }

  // Célula "vazia" (sem valor) que só guarda formato; undefined se não há formato
  function blankKeeping(cell) {
    if (!cell || (!cell.st && cell.z === undefined)) return undefined;
    const b = { t: 'z' };
    if (cell.st) b.st = cell.st;
    if (cell.z !== undefined) b.z = cell.z;
    return b;
  }

  // Estilo no formato da biblioteca de gravação (xlsx-js-style)
  function toSJS(st) {
    const s = {};
    const font = {};
    if (st.b) font.bold = true;
    if (st.i) font.italic = true;
    if (st.u) font.underline = true;
    if (st.s) font.strike = true;
    if (st.fc) font.color = { rgb: hex6(st.fc) };
    if (Object.keys(font).length || st.fn || st.sz) {
      font.name = st.fn || 'Calibri';
      font.sz = st.sz || 11;
      s.font = font;
    }
    if (st.bg) s.fill = { patternType: 'solid', fgColor: { rgb: hex6(st.bg) } };
    const al = {};
    if (st.ha) al.horizontal = st.ha;
    if (st.va) al.vertical = st.va;
    if (st.wr) al.wrapText = true;
    if (Object.keys(al).length) s.alignment = al;
    if (st.bd) {
      const names = { t: 'top', b: 'bottom', l: 'left', r: 'right' };
      s.border = {};
      for (const k of Object.keys(st.bd)) s.border[names[k]] = { style: st.bd[k].s, color: { rgb: hex6(st.bd[k].c || '#000000') } };
    }
    return s;
  }

  // ---------- texto ----------
  const isDateFmt = (z) => {
    try {
      return !!z && XLSX.SSF.is_date(z);
    } catch (e) {
      return false;
    }
  };

  function displayText(cell) {
    if (!cell) return '';
    if (cell.w !== undefined) return String(cell.w);
    switch (cell.t) {
      case 'n':
        if (cell.v === undefined) return '';
        if (cell.z) {
          try {
            return XLSX.SSF.format(cell.z, cell.v);
          } catch (e) {
            /* usa o formato padrão */
          }
        }
        return String(Number(cell.v.toPrecision(15)));
      case 'b':
        return cell.v ? 'TRUE' : 'FALSE';
      case 'e':
        return '#ERROR!';
      default:
        return cell.v === undefined || cell.v === null ? '' : String(cell.v);
    }
  }

  // Texto mostrado ao editar a célula: fórmula, valor bruto (ou data formatada).
  function editText(cell) {
    if (!cell) return '';
    if (cell.f !== undefined) return '=' + cell.f;
    if (cell.t === 'n' && cell.v !== undefined) return isDateFmt(cell.z) ? displayText(cell) : String(Number(cell.v.toPrecision(15)));
    return displayText(cell);
  }

  const NUM_RE = /^[-+]?(\d+([.,]\d+)?|[.,]\d+)$/;

  // Interpreta o que o usuário digitou. O formato (estilo e formato numérico) da célula anterior é mantido.
  function parseInput(text, prev) {
    const keep = (cell) => {
      if (prev && prev.st) cell.st = prev.st;
      return cell;
    };
    if (text === '') return blankKeeping(prev);
    if (text.length > 1 && text[0] === '=') {
      const cell = { t: 'n', f: FE.normalizeFormula(text.slice(1).trim()) };
      if (prev && prev.z) cell.z = prev.z;
      return keep(cell);
    }
    if (/^(true|false)$/i.test(text)) return keep({ t: 'b', v: text.toLowerCase() === 'true' });
    if (NUM_RE.test(text) && !/^[-+]?0\d/.test(text) && !(prev && prev.z === '@')) {
      const cell = { t: 'n', v: parseFloat(text.replace(',', '.')) };
      if (prev && prev.z && !isDateFmt(prev.z)) cell.z = prev.z;
      return keep(cell);
    }
    const cell = { t: 's', v: text };
    if (prev && prev.z === '@') cell.z = '@';
    return keep(cell);
  }

  // ---------- fórmulas ----------
  function cellValue(cell) {
    if (!cell) return null;
    if (cell.t === 'e') throw new FE.FormulaError(cell.w || '#VALUE!');
    return cell.v === undefined ? null : cell.v;
  }

  // Recalcula as fórmulas de todas as abas (as fórmulas podem referenciar outras abas).
  // Funções não suportadas mantêm o valor em cache do arquivo.
  function recalcAll(sheets) {
    const byName = new Map(sheets.map((s, i) => [s.name.toLowerCase(), i]));
    const done = new Set();
    const visiting = new Set();
    const fatal = (code) => Object.assign(new FE.FormulaError(code), { fatal: true });

    function compute(si, r, c, cell) {
      const key = `${si}:${r}:${c}`;
      if (done.has(key)) return;
      if (visiting.has(key)) throw fatal('#REF!'); // referência circular
      visiting.add(key);
      try {
        const res = FE.evaluate(
          cell.f,
          (rr, cc, sheetName) => {
            let sj = si;
            if (sheetName) {
              sj = byName.get(sheetName.toLowerCase());
              if (sj === undefined) throw fatal('#REF!');
            }
            const dep = getCell(sheets[sj], rr, cc);
            if (dep && dep.f !== undefined) compute(sj, rr, cc, dep);
            return cellValue(dep);
          },
          (sheetName) => {
            const sj = sheetName ? byName.get(sheetName.toLowerCase()) : si;
            if (sj === undefined) throw fatal('#REF!');
            return { nrows: sheets[sj].nrows, ncols: sheets[sj].ncols };
          }
        );
        const hadValue = cell.v !== undefined && cell.t !== 'e';
        if (res.error) {
          if (res.error === '#NAME?' && hadValue) return;
          cell.t = 'e';
          cell.v = ERR_CODES[res.error] ?? 15;
          cell.w = res.error;
        } else {
          const v = res.value === null || res.value === undefined ? 0 : res.value;
          const t = typeof v === 'number' ? 'n' : typeof v === 'boolean' ? 'b' : 's';
          if (cell.t !== t || cell.v !== v) delete cell.w;
          cell.t = t;
          cell.v = v;
          if (res.fmt && cell.z === undefined) cell.z = res.fmt;
        }
      } finally {
        visiting.delete(key);
        done.add(key);
      }
    }

    sheets.forEach((sh, si) =>
      sh.rows.forEach((row, r) => {
        if (!row) return;
        row.forEach((cell, c) => {
          if (!cell || cell.f === undefined) return;
          try {
            compute(si, r, c, cell);
          } catch (e) {
            if (!(e instanceof FE.FormulaError)) throw e;
            cell.t = 'e';
            cell.v = ERR_CODES[e.code] ?? 15;
            cell.w = e.code;
          }
        });
      })
    );
  }

  // ---------- CSV ----------
  function decodeText(buf) {
    const bytes = buf instanceof Uint8Array ? buf : new Uint8Array(buf);
    try {
      return new TextDecoder('utf-8', { fatal: true }).decode(bytes).replace(/^\uFEFF/, '');
    } catch (e) {
      return new TextDecoder('windows-1252').decode(bytes);
    }
  }

  function detectDelimiter(text) {
    const counts = { ',': 0, ';': 0, '\t': 0, '|': 0 };
    let inQ = false;
    for (let i = 0; i < text.length && i < 20000; i++) {
      const ch = text[i];
      if (ch === '"') inQ = !inQ;
      else if (!inQ && (ch === '\n' || ch === '\r')) break;
      else if (!inQ && ch in counts) counts[ch]++;
    }
    return Object.keys(counts).reduce((best, k) => (counts[k] > counts[best] ? k : best), ',');
  }

  function parseDelimited(text, delimiter) {
    const rows = [];
    let row = [];
    let field = '';
    let inQ = false;
    let quoted = false;
    const pushField = () => {
      row.push({ s: field, quoted });
      field = '';
      quoted = false;
    };
    for (let i = 0; i < text.length; i++) {
      const ch = text[i];
      if (inQ) {
        if (ch === '"') {
          if (text[i + 1] === '"') {
            field += '"';
            i++;
          } else inQ = false;
        } else field += ch;
      } else if (ch === '"' && field === '') {
        inQ = true;
        quoted = true;
      } else if (ch === delimiter) pushField();
      else if (ch === '\n' || ch === '\r') {
        if (ch === '\r' && text[i + 1] === '\n') i++;
        pushField();
        rows.push(row);
        row = [];
      } else field += ch;
    }
    if (field !== '' || quoted || row.length) {
      pushField();
      rows.push(row);
    }
    return rows;
  }

  function csvToSheet(text, name, delimiter) {
    delimiter = delimiter || detectDelimiter(text);
    const sh = newSheet(name);
    sh.delimiter = delimiter;
    parseDelimited(text, delimiter).forEach((row, r) => {
      row.forEach((f, c) => {
        if (f.s === '') return;
        const s = f.s;
        // Com ";" ou tab a vírgula é decimal (padrão pt-BR); w preserva o texto original ao salvar.
        const strict = delimiter === ',' ? /^[-+]?\d+(\.\d+)?$/ : /^[-+]?\d+([.,]\d+)?$/;
        if (!f.quoted && strict.test(s) && !/^[-+]?0\d/.test(s)) {
          setCell(sh, r, c, { t: 'n', v: parseFloat(s.replace(',', '.')), w: s });
        } else setCell(sh, r, c, { t: 's', v: s });
      });
    });
    return sh;
  }

  // ---------- Workbook <-> modelo ----------
  // styleMaps (opcional): Map nomeDaAba -> [[r, c, estilo], …] vindo do leitor de estilos do .xlsx
  function workbookToSheets(wb, styleMaps) {
    return wb.SheetNames.map((name) => {
      const ws = wb.Sheets[name];
      const sh = newSheet(name);
      if (ws['!ref']) {
        const range = XLSX.utils.decode_range(ws['!ref']);
        sh.nrows = range.e.r + 1;
        sh.ncols = range.e.c + 1;
      }
      for (const key of Object.keys(ws)) {
        if (key[0] === '!') continue;
        const src = ws[key];
        if (!src || src.t === 'z') continue;
        const { r, c } = XLSX.utils.decode_cell(key);
        const cell = { t: src.t, v: src.v };
        if (src.f !== undefined) cell.f = src.f;
        if (src.z !== undefined && src.z !== 'General') cell.z = src.z;
        if (src.w !== undefined) cell.w = src.w;
        setCell(sh, r, c, cell);
      }
      // formatos lidos do arquivo (fonte, cor, bordas, alinhamento…)
      const styles = styleMaps && styleMaps.get(name);
      if (styles) {
        for (const [r, c, st] of styles) {
          const cell = getCell(sh, r, c);
          if (cell) cell.st = st;
          else setCell(sh, r, c, { t: 'z', st });
        }
      }
      (ws['!cols'] || []).forEach((col, c) => {
        if (!col) return;
        if (col.hidden) sh.hidC[c] = true;
        const px = col.wpx || (col.wch && col.wch * 7 + 5) || (col.width && col.width * 7 + 5);
        if (px) sh.widths[c] = Math.min(600, Math.max(30, Math.round(px)));
      });
      (ws['!rows'] || []).forEach((row, r) => {
        if (!row) return;
        if (row.hidden) sh.hidR[r] = 'm';
        const px = row.hpx || (row.hpt && (row.hpt * 4) / 3);
        // 20px é a altura padrão do Excel: só guarda alturas personalizadas
        if (px && Math.abs(px - 20) > 1.5) {
          sh.heights[r] = Math.min(409, Math.max(4, Math.round(px)));
          sh.manualH[r] = true;
        }
      });
      sh.merges = ws['!merges'] && ws['!merges'].length ? ws['!merges'] : null;
      if (ws['!autofilter'] && ws['!autofilter'].ref) {
        const rg = XLSX.utils.decode_range(ws['!autofilter'].ref);
        sh.filter = { r0: rg.s.r, c1: rg.s.c, c2: rg.e.c, r2: rg.e.r, crit: {} };
      }
      return sh;
    });
  }

  function sheetToWorksheet(sh) {
    const ws = {};
    let maxR = -1;
    let maxC = -1;
    sh.rows.forEach((row, r) => {
      if (!row) return;
      row.forEach((cell, c) => {
        if (!cell) return;
        let o;
        if (cell.t === 'z' || (cell.v === undefined && cell.f === undefined)) {
          if (!cell.st && cell.z === undefined) return;
          o = { t: 's', v: '' }; // célula vazia só com formato
        } else {
          o = { t: cell.t, v: cell.v };
          if (cell.f !== undefined) o.f = cell.f;
          if (cell.w !== undefined) o.w = cell.w;
        }
        if (cell.z !== undefined) o.z = cell.z;
        if (cell.st) o.s = toSJS(cell.st);
        ws[XLSX.utils.encode_cell({ r, c })] = o;
        if (r > maxR) maxR = r;
        if (c > maxC) maxC = c;
      });
    });
    ws['!ref'] = maxR < 0 ? 'A1' : XLSX.utils.encode_range({ s: { r: 0, c: 0 }, e: { r: maxR, c: maxC } });
    if (sh.widths.some((w) => w) || sh.hidC.some(Boolean)) {
      const n = Math.max(sh.widths.length, sh.hidC.length);
      ws['!cols'] = Array.from({ length: n }, (_, c) => {
        const col = {};
        if (sh.widths[c]) col.wpx = sh.widths[c];
        if (sh.hidC[c]) col.hidden = true;
        return col;
      });
    }
    if (sh.heights.some(Boolean) || sh.hidR.some(Boolean)) {
      const n = Math.max(sh.heights.length, sh.hidR.length);
      ws['!rows'] = Array.from({ length: n }, (_, r) => {
        const row = {};
        if (sh.heights[r]) row.hpx = sh.heights[r];
        if (sh.hidR[r]) row.hidden = true;
        return row;
      });
    }
    if (sh.merges) ws['!merges'] = sh.merges;
    if (sh.filter) ws['!autofilter'] = { ref: XLSX.utils.encode_range({ s: { r: sh.filter.r0, c: sh.filter.c1 }, e: { r: sh.filter.r2, c: sh.filter.c2 } }) };
    return ws;
  }

  function sheetsToWorkbook(sheets) {
    const wb = XLSX.utils.book_new();
    sheets.forEach((sh) => XLSX.utils.book_append_sheet(wb, sheetToWorksheet(sh), sh.name));
    wb.Workbook = { CalcPr: { fullCalcOnLoad: true } };
    return wb;
  }

  const BOOK_TYPES = { xlsx: 'xlsx', xlsm: 'xlsx', xls: 'xls', ods: 'ods' };
  const TEXT_FORMATS = { csv: ',', tsv: '\t', txt: null };

  // Gera o conteúdo do arquivo. Formatos de texto gravam apenas a aba indicada.
  function serialize(sheets, activeIndex, format) {
    if (format in TEXT_FORMATS) {
      const sh = sheets[activeIndex];
      const fs = format === 'tsv' ? '\t' : format === 'csv' ? (sh.delimiter && sh.delimiter !== '\t' ? sh.delimiter : ',') : sh.delimiter || '\t';
      const csv = XLSX.utils.sheet_to_csv(sheetToWorksheet(sh), { FS: fs, RS: '\r\n', blankrows: true });
      return '\uFEFF' + csv;
    }
    const bookType = BOOK_TYPES[format];
    if (!bookType) throw new Error('Formato não suportado para gravação: ' + format);
    // Só a biblioteca com suporte a estilos (xlsx-js-style) grava formatação, e apenas em .xlsx
    const writer = bookType === 'xlsx' && G.XLSXW ? G.XLSXW : XLSX;
    return writer.write(sheetsToWorkbook(sheets), { type: 'array', bookType, compression: true });
  }

  function readBinary(buf, styleMaps) {
    const wb = XLSX.read(buf, { type: 'array', cellFormula: true, cellNF: true, cellText: true, cellStyles: true });
    return workbookToSheets(wb, styleMaps);
  }

  // Lê o arquivo; em .xlsx/.xlsm também lê os formatos (fonte, cores, bordas…) com leitor próprio
  async function readFile(buf, ext) {
    let styleMaps = null;
    if ((ext === 'xlsx' || ext === 'xlsm') && G.XlsxStyles) {
      try {
        styleMaps = await G.XlsxStyles.read(buf);
      } catch (e) {
        console.warn('Formatos do arquivo não puderam ser lidos:', e);
      }
    }
    return readBinary(buf, styleMaps);
  }

  return {
    DEF_W, newSheet, setCell, getCell, fitSheet, hasContent, displayText, editText, parseInput, recalcAll,
    cleanStyle, withStyle, blankKeeping,
    decodeText, detectDelimiter, parseDelimited, csvToSheet, readBinary, readFile, serialize,
    sheetsToWorkbook, isDateFmt,
  };
});
