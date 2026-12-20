(() => {
  'use strict';
  const IO = SheetIO;
  const { numToCol, shiftFormula, translateFormula } = FormulaEngine;
  const ROW_H = 24;
  const MIN_W = 30;
  const PX = 1.2; // tamanho de fonte: pt -> px (11pt = 13,2px, o tamanho padrão da grade)
  const $ = (id) => document.getElementById(id);
  const el = {
    body: $('body'), sizer: $('sizer'), cells: $('cells'), editor: $('editor'),
    colHeaders: $('colHeaders'), colInner: $('colHeadersInner'),
    rowHeaders: $('rowHeaders'), rowInner: $('rowHeadersInner'),
    tabs: $('tabs'), empty: $('empty'), wrap: $('gridWrap'), fill: $('fillHandle'), fillBox: $('fillPreview'), clipBox: $('clipBox'),
    addr: $('cellAddr'), fbar: $('formulaInput'), fileName: $('fileName'), dirty: $('dirty'),
    msg: $('statusMsg'), selInfo: $('statusSel'), search: $('search'), fileInput: $('fileInput'), toast: $('toast'),
    fillMode: $('fillMode'),
  };

  const state = {
    sheets: [], active: 0, fileName: '', format: '', handle: null, dirty: false,
    undo: [], redo: [], sel: { r: 0, c: 0, r2: 0, c2: 0 }, extra: [], clip: null,
    editing: null, query: '', noteShown: false,
  };
  let colX = [];
  let rowY = [0];
  let dispRows = 0;
  let dispCols = 0;

  const cur = () => state.sheets[state.active];
  const addr = (r, c) => numToCol(c) + (r + 1);
  const esc = (s) => s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
  const clone = (x) => (x === undefined ? undefined : structuredClone(x));
  const colW = (sh, c) => (sh.hidC[c] ? 0 : sh.widths[c] || IO.DEF_W);
  const rowH = (sh, r) => (sh.hidR[r] ? 0 : sh.heights[r] || ROW_H);
  const bounds = () => {
    const s = state.sel;
    return { r1: Math.min(s.r, s.r2), r2: Math.max(s.r, s.r2), c1: Math.min(s.c, s.c2), c2: Math.max(s.c, s.c2) };
  };
  // todas as áreas selecionadas (Ctrl+clique adiciona áreas); a última é a principal
  const allRects = () => [...state.extra, bounds()];
  const inRects = (rects, r, c) => rects.some((b) => r >= b.r1 && r <= b.r2 && c >= b.c1 && c <= b.c2);
  const frozenRows = () => Math.min((cur() && cur().freeze && cur().freeze.rows) || 0, dispRows);
  const frozenCols = () => Math.min((cur() && cur().freeze && cur().freeze.cols) || 0, dispCols);

  let toastTimer;
  function toast(msg, isError) {
    el.toast.textContent = msg;
    el.toast.className = isError ? 'error' : '';
    el.toast.hidden = false;
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => (el.toast.hidden = true), isError ? 6000 : 3000);
  }

  // ---------- layout / render ----------
  function layout() {
    const sh = cur();
    if (!sh) return;
    dispRows = Math.max(sh.nrows + 20, sh.rows.length + 5, 60);
    dispCols = Math.max(sh.ncols + 3, 26);
    colX = [0];
    for (let c = 0; c < dispCols; c++) colX.push(colX[c] + colW(sh, c));
    rowY = [0];
    for (let r = 0; r < dispRows; r++) rowY.push(rowY[r] + rowH(sh, r));
    el.sizer.style.width = colX[dispCols] + 'px';
    el.sizer.style.height = rowY[dispRows] + 'px';
    el.colInner.style.width = colX[dispCols] + 40 + 'px';
    el.colInner.style.height = '24px';
    el.rowInner.style.height = rowY[dispRows] + 40 + 'px';
    el.rowInner.style.width = '50px';
  }

  // maior índice i com pos[i] <= x (linhas/colunas ocultas têm largura 0 e são puladas)
  function indexAt(pos, x, count) {
    let lo = 0;
    let hi = count - 1;
    while (lo < hi) {
      const mid = (lo + hi + 1) >> 1;
      if (pos[mid] <= x) lo = mid;
      else hi = mid - 1;
    }
    return lo;
  }
  const colAt = (x) => indexAt(colX, x, dispCols);
  const rowAt = (y) => indexAt(rowY, y, dispRows);

  // Cor de texto legível sobre um fundo escolhido (quando a cor da fonte não foi definida)
  function contrast(hex) {
    const n = parseInt(hex.slice(1), 16);
    const lum = (0.299 * (n >> 16) + 0.587 * ((n >> 8) & 255) + 0.114 * (n & 255)) / 255;
    return lum > 0.55 ? '#1f2933' : '#ffffff';
  }

  const BORDER_CSS = {
    thin: '1px solid', medium: '2px solid', thick: '3px solid', dashed: '1px dashed', mediumDashed: '2px dashed',
    dotted: '1px dotted', hair: '1px dotted', double: '3px double',
  };

  // CSS inline do estilo da célula; flex = precisa de layout próprio (quebra de texto / alinhamento vertical)
  function cellCss(cell, text, h) {
    const st = cell && cell.st;
    let css = '';
    let flex = false;
    let fontPx = 13.2;
    if (h !== ROW_H) css += `line-height:${Math.max(12, h - 1)}px;`;
    if (!st) return { css, flex, fontPx };
    if (st.b) css += 'font-weight:700;';
    if (st.i) css += 'font-style:italic;';
    const deco = (st.u ? 'underline ' : '') + (st.s ? 'line-through' : '');
    if (deco) css += `text-decoration:${deco};`;
    if (st.fn) css += `font-family:'${st.fn.replace(/'/g, '')}',sans-serif;`;
    if (st.sz) {
      fontPx = st.sz * PX;
      css += `font-size:${fontPx.toFixed(1)}px;`;
    }
    if (st.bg) css += `background:${st.bg};`;
    if (st.fc) css += `color:${st.fc};`;
    else if (st.bg) css += `color:${contrast(st.bg)};`;
    if (st.ha) css += `text-align:${st.ha};`;
    if (st.bd) {
      for (const [k, side] of [['t', 'top'], ['b', 'bottom'], ['l', 'left'], ['r', 'right']]) {
        if (st.bd[k]) css += `border-${side}:${BORDER_CSS[st.bd[k].s] || '1px solid'} ${st.bd[k].c || '#000'};`;
      }
    }
    if (st.wr || st.va || text.includes('\n')) {
      flex = true;
      const jc = st.va === 'top' ? 'flex-start' : st.va === 'center' ? 'center' : 'flex-end';
      css += `display:flex;flex-direction:column;justify-content:${jc};line-height:${Math.round(fontPx * 1.25)}px;`;
    }
    return { css, flex, fontPx };
  }

  function render() {
    const sh = cur();
    if (!sh) return;
    const sl = el.body.scrollLeft;
    const st = el.body.scrollTop;
    const fr = frozenRows();
    const fc = frozenCols();
    const r0 = Math.max(0, rowAt(st) - 1);
    const r1 = Math.min(dispRows - 1, rowAt(st + el.body.clientHeight) + 1);
    const c0 = Math.max(0, colAt(sl) - 1);
    const c1 = Math.min(dispCols - 1, colAt(sl + el.body.clientWidth) + 1);
    // linhas/colunas congeladas são sempre desenhadas, fixas na janela
    const rowsList = [];
    for (let r = 0; r < fr; r++) rowsList.push(r);
    for (let r = Math.max(r0, fr); r <= r1; r++) rowsList.push(r);
    const colsList = [];
    for (let c = 0; c < fc; c++) colsList.push(c);
    for (let c = Math.max(c0, fc); c <= c1; c++) colsList.push(c);
    const rects = allRects();
    const p = bounds();
    const q = state.query.toLowerCase();
    const filt = sh.filter;
    let html = '';
    for (const r of rowsList) {
      const row = sh.rows[r];
      const h = rowY[r + 1] - rowY[r];
      if (!h) continue;
      for (const c of colsList) {
        const w = colX[c + 1] - colX[c];
        if (!w) continue;
        const cell = row ? row[c] : undefined;
        const pinR = r < fr;
        const pinC = c < fc;
        let cls = 'c';
        let text = '';
        if (cell) {
          text = IO.displayText(cell);
          if (cell.t === 'n') cls += ' num';
          else if (cell.t === 'e') cls += ' err';
        }
        if (pinR || pinC) cls += pinR && pinC ? ' fz fzb' : ' fz';
        if (r === fr - 1 && fr) cls += ' fzr';
        if (c === fc - 1 && fc) cls += ' fzc';
        if (q && text && text.toLowerCase().includes(q)) cls += ' hit';
        if (inRects(rects, r, c)) cls += ' sel';
        if (r === state.sel.r && c === state.sel.c) cls += ' active';
        const { css, flex } = cellCss(cell, text, h);
        const isFilterHead = filt && r === filt.r0 && c >= filt.c1 && c <= filt.c2;
        const left = colX[c] + (pinC ? sl : 0);
        const top = rowY[r] + (pinR ? st : 0);
        const align = cell && cell.st && cell.st.ha ? cell.st.ha : cell && cell.t === 'n' ? 'right' : 'left';
        const inner = flex ? `<span style="width:100%;overflow:hidden;white-space:${cell.st.wr ? 'pre-wrap' : 'pre'};${cell.st.wr ? 'word-break:break-word;' : 'text-overflow:ellipsis;'}text-align:${align}">${esc(text)}</span>` : esc(text);
        const btn = isFilterHead ? `<span class="fbtn${filt.crit && filt.crit[c] ? ' on' : ''}" data-c="${c}">▾</span>` : '';
        html += `<div class="${cls}" style="left:${left}px;top:${top}px;width:${w}px;height:${h}px;${isFilterHead ? 'padding-right:20px;' : ''}${css}">${inner}${btn}</div>`;
      }
    }
    el.cells.innerHTML = html;

    let ch = '';
    for (const c of colsList) {
      const w = colX[c + 1] - colX[c];
      if (!w) continue;
      const sel = rects.some((b) => c >= b.c1 && c <= b.c2) ? ' sel' : '';
      const pin = c < fc ? ' fz' : '';
      ch += `<div class="ch${sel}${pin}" data-c="${c}" style="left:${colX[c] + (c < fc ? sl : 0)}px;top:0;width:${w}px;height:24px">${numToCol(c)}<span class="grip" data-c="${c}"></span></div>`;
    }
    el.colInner.innerHTML = ch;
    let rh = '';
    for (const r of rowsList) {
      const h = rowY[r + 1] - rowY[r];
      if (!h) continue;
      const sel = rects.some((b) => r >= b.r1 && r <= b.r2) ? ' sel' : '';
      const pin = r < fr ? ' fz' : '';
      rh += `<div class="rh${sel}${pin}" data-r="${r}" style="left:0;top:${rowY[r] + (r < fr ? st : 0)}px;width:50px;height:${h}px">${r + 1}<span class="rgrip" data-r="${r}"></span></div>`;
    }
    el.rowInner.innerHTML = rh;
    el.fill.hidden = !!state.editing;
    el.fill.style.left = colX[p.c2 + 1] - 5 + (p.c2 < fc ? sl : 0) + 'px';
    el.fill.style.top = rowY[p.r2 + 1] - 5 + (p.r2 < fr ? st : 0) + 'px';
    placeClipBox();
    el.colHeaders.scrollLeft = sl;
    el.rowHeaders.scrollTop = st;
  }

  // Contorno tracejado da área copiada/recortada
  function placeClipBox() {
    const k = state.clip;
    const box = el.clipBox;
    if (!k || k.si !== state.active) {
      box.hidden = true;
      return;
    }
    const b = k.rect;
    box.hidden = false;
    box.style.left = colX[b.c1] + 'px';
    box.style.top = rowY[b.r1] + 'px';
    box.style.width = colX[b.c2 + 1] - colX[b.c1] + 'px';
    box.style.height = rowY[b.r2 + 1] - rowY[b.r1] + 'px';
  }

  let raf = 0;
  const scheduleRender = () => {
    if (!raf) raf = requestAnimationFrame(() => ((raf = 0), render()));
  };
  const refresh = () => {
    layout();
    render();
    updateBar();
  };

  function updateBar() {
    const sh = cur();
    el.empty.hidden = !!sh;
    el.fileName.textContent = state.fileName || 'Nenhum arquivo';
    el.dirty.hidden = !state.dirty;
    $('btnUndo').disabled = !state.undo.length;
    $('btnRedo').disabled = !state.redo.length;
    ['btnSave', 'btnSaveAs', 'btnAddRow', 'btnAddCol', 'btnDelRow', 'btnDelCol'].forEach((id) => ($(id).disabled = !sh));
    renderTabs();
    if (!sh) {
      el.addr.value = '';
      el.fbar.value = '';
      el.msg.textContent = '';
      el.selInfo.textContent = '';
      return;
    }
    const { r1, r2, c1, c2 } = bounds();
    el.addr.value = r1 === r2 && c1 === c2 ? addr(r1, c1) : `${addr(r1, c1)}:${addr(r2, c2)}`;
    if (document.activeElement !== el.fbar && !state.editing) el.fbar.value = IO.editText(IO.getCell(sh, state.sel.r, state.sel.c));
    el.msg.textContent = `${sh.nrows} linhas × ${sh.ncols} colunas`;
    let count = 0;
    let sum = 0;
    let nums = 0;
    const rects = allRects();
    const total = rects.reduce((s, b) => s + (b.r2 - b.r1 + 1) * (b.c2 - b.c1 + 1), 0);
    if (total > 1) {
      for (const b of rects) {
        for (let r = b.r1; r <= Math.min(b.r2, sh.nrows - 1); r++) {
          for (let c = b.c1; c <= Math.min(b.c2, sh.ncols - 1); c++) {
            const cell = IO.getCell(sh, r, c);
            if (!cell || cell.v === undefined || cell.v === '') continue;
            count++;
            if (cell.t === 'n') {
              nums++;
              sum += cell.v;
            }
          }
        }
      }
      el.selInfo.textContent = `Contagem: ${count}` + (nums ? ` · Soma: ${+sum.toPrecision(12)} · Média: ${+(sum / nums).toPrecision(12)}` : '');
    } else el.selInfo.textContent = '';
    if (window.App && App.hooks.sel) App.hooks.sel();
  }

  function renderTabs() {
    let html = '';
    state.sheets.forEach((s, i) => {
      html += `<div class="tab${i === state.active ? ' active' : ''}" data-i="${i}">${esc(s.name)}${
        state.sheets.length > 1 ? '<span class="x" data-x="' + i + '" title="Excluir aba">✕</span>' : ''
      }</div>`;
    });
    if (state.sheets.length) html += '<div class="tab add" id="tabAdd" title="Nova aba">+</div>';
    el.tabs.innerHTML = html;
  }

  function ensureVisible(r, c) {
    const b = el.body;
    const fh = rowY[frozenRows()] || 0; // área congelada: a célula precisa ficar fora dela
    const fw = colX[frozenCols()] || 0;
    if (r >= frozenRows()) {
      const top = rowY[r];
      const bottom = rowY[r + 1];
      if (top < b.scrollTop + fh) b.scrollTop = top - fh;
      else if (bottom > b.scrollTop + b.clientHeight - 17) b.scrollTop = bottom - b.clientHeight + 17;
    }
    if (c >= frozenCols()) {
      const left = colX[c];
      const right = colX[c + 1];
      if (left < b.scrollLeft + fw) b.scrollLeft = left - fw;
      else if (right > b.scrollLeft + b.clientWidth - 17) b.scrollLeft = right - b.clientWidth + 17;
    }
  }

  // ---------- seleção ----------
  // extend: estende a área principal; add: começa outra área (Ctrl+clique) mantendo as anteriores
  function select(r, c, extend, add) {
    r = Math.max(0, Math.min(dispRows - 1, r));
    c = Math.max(0, Math.min(dispCols - 1, c));
    if (extend) {
      state.sel.r2 = r;
      state.sel.c2 = c;
    } else {
      if (add) state.extra.push(bounds());
      else state.extra = [];
      state.sel = { r, c, r2: r, c2: c };
    }
    ensureVisible(r, c);
    render();
    updateBar();
  }

  // ---------- altura de linhas / largura de colunas automáticas ----------
  const measureCtx = document.createElement('canvas').getContext('2d');
  const fontOf = (st) => `${st && st.i ? 'italic ' : ''}${st && st.b ? '700' : '400'} ${((st && st.sz) || 11) * PX}px ${(st && st.fn) || 'Segoe UI'}`;

  // quantidade de linhas de um texto, com ou sem quebra automática na largura w
  function countLines(text, w, wrap) {
    const paras = text.split('\n');
    if (!wrap) return paras.length;
    let lines = 0;
    for (const p of paras) {
      let line = '';
      let n = 1;
      for (const word of p.split(' ')) {
        const test = line ? line + ' ' + word : word;
        if (line && measureCtx.measureText(test).width > w) {
          n++;
          line = word;
        } else line = test;
      }
      lines += n;
    }
    return lines;
  }

  // Ajusta a altura da linha ao maior conteúdo (fonte grande, quebra de texto, várias linhas); alturas manuais não mudam
  function autofitRow(sh, r) {
    if (sh.manualH[r]) return;
    const row = sh.rows[r];
    let need = ROW_H;
    if (row) {
      row.forEach((cell, c) => {
        if (!cell || cell.t === 'z') return;
        const st = cell.st;
        const text = cell.v === undefined ? '' : IO.displayText(cell);
        const big = st && st.sz && st.sz * PX > 15;
        const multi = text.includes('\n');
        if (!big && !multi && !(st && st.wr)) return;
        measureCtx.font = fontOf(st);
        const fontPx = ((st && st.sz) || 11) * PX;
        const lines = countLines(text, Math.max(10, colW(sh, c) - 14), !!(st && st.wr));
        need = Math.max(need, Math.round(lines * Math.round(fontPx * 1.25) + 8));
      });
    }
    need = Math.min(need, 409);
    if (need === ROW_H) delete sh.heights[r];
    else sh.heights[r] = need;
  }

  function autofitCol(sh, c) {
    let max = 0;
    sh.rows.forEach((row) => {
      const cell = row && row[c];
      if (!cell || cell.t === 'z') return;
      const text = IO.displayText(cell);
      if (!text) return;
      measureCtx.font = fontOf(cell.st);
      for (const line of text.split('\n')) max = Math.max(max, measureCtx.measureText(line).width);
    });
    sh.widths[c] = Math.min(600, Math.max(MIN_W, Math.ceil(max) + 16));
  }

  // ---------- edição de células (com desfazer) ----------
  function setDirty(v) {
    state.dirty = v;
    el.dirty.hidden = !v;
  }

  function pushUndo(entry) {
    state.undo.push(entry);
    if (state.undo.length > 200) state.undo.shift();
    state.redo = [];
  }

  // list: [{ r, c, cell }]; si: aba (padrão: a ativa)
  function editCells(list, si = state.active) {
    const sh = state.sheets[si];
    const changes = [];
    for (const { r, c, cell } of list) {
      const before = IO.getCell(sh, r, c);
      if (JSON.stringify(before) === JSON.stringify(cell)) continue;
      changes.push({ r, c, before: clone(before), after: clone(cell) });
    }
    if (!changes.length) return false;
    pushUndo({ type: 'cells', si, changes });
    changes.forEach((ch) => IO.setCell(sh, ch.r, ch.c, clone(ch.after)));
    new Set(changes.map((ch) => ch.r)).forEach((r) => autofitRow(sh, r));
    afterChange();
    return true;
  }

  function afterChange() {
    IO.fitSheet(cur());
    IO.recalcAll(state.sheets);
    setDirty(true);
    refresh();
  }

  function structural(fn) {
    const si = state.active;
    pushUndo({ type: 'sheet', si, snap: clone(cur()) });
    fn(cur());
    afterChange();
  }

  function undoRedo(from, to) {
    const e = from.pop();
    if (!e) return;
    state.active = e.si;
    const sh = cur();
    if (e.type === 'cells') {
      const key = from === state.undo ? 'before' : 'after';
      e.changes.forEach((ch) => IO.setCell(sh, ch.r, ch.c, clone(ch[key])));
      new Set(e.changes.map((ch) => ch.r)).forEach((r) => autofitRow(sh, r));
    } else {
      const now = clone(sh);
      state.sheets[e.si] = e.snap;
      e.snap = now;
    }
    to.push(e);
    afterChange();
  }

  function commitEditor(text) {
    hideHints();
    const { r, c, initial } = state.editing;
    state.editing = null;
    el.editor.hidden = true;
    if (text === initial) return;
    editCells([{ r, c, cell: IO.parseInput(text, IO.getCell(cur(), r, c)) }]);
  }

  // Ajusta tamanho e posição do editor ao conteúdo (cresce enquanto o texto é digitado)
  function fitEditor() {
    const ed = el.editor;
    const sh = cur();
    const { r, c } = state.editing;
    const cs = getComputedStyle(ed);
    measureCtx.font = `${cs.fontStyle} ${cs.fontWeight} ${cs.fontSize} ${cs.fontFamily}`;
    const lines = ed.value.split('\n');
    const textW = Math.max(...lines.map((l) => measureCtx.measureText(l).width)) + 30; // padding, borda e espaço do cursor
    const b = el.body;
    const width = Math.min(Math.max(140, b.clientWidth - 24), Math.max(colX[c + 1] - colX[c], 140, textW));
    // células das linhas/colunas congeladas ficam fixas na janela
    let left = colX[c] + (c < frozenCols() ? b.scrollLeft : 0);
    const limit = b.scrollLeft + b.clientWidth - 20;
    if (left + width > limit) left = Math.max(b.scrollLeft, limit - width);
    const lh = parseFloat(cs.lineHeight) || 16;
    ed.style.left = left + 'px';
    ed.style.width = width + 'px';
    ed.style.height = Math.max(rowH(sh, r), Math.round(lines.length * lh + 8)) + 'px';
  }

  function startEdit(initial) {
    const sh = cur();
    if (!sh) return;
    const { r, c } = state.sel;
    const cell = IO.getCell(sh, r, c);
    const orig = IO.editText(cell);
    state.editing = { r, c, initial: orig };
    const ed = el.editor;
    ed.style.top = rowY[r] + (r < frozenRows() ? el.body.scrollTop : 0) + 'px';
    // o editor usa a mesma fonte da célula
    const st = (cell && cell.st) || {};
    ed.style.fontWeight = st.b ? '700' : '';
    ed.style.fontStyle = st.i ? 'italic' : '';
    ed.style.fontFamily = st.fn ? `'${st.fn.replace(/'/g, '')}', sans-serif` : '';
    ed.style.fontSize = st.sz ? (st.sz * PX).toFixed(1) + 'px' : '';
    ed.style.lineHeight = st.sz ? Math.round(st.sz * PX * 1.25) + 'px' : '';
    ed.value = initial === undefined ? orig : initial;
    ed.hidden = false;
    fitEditor();
    el.fill.hidden = true;
    ed.focus();
    // cursor no fim do conteúdo, já visível, pronto para continuar a edição
    const end = ed.value.length;
    ed.setSelectionRange(end, end);
    ed.scrollLeft = ed.scrollWidth;
    ed.scrollTop = ed.scrollHeight;
    el.fbar.value = ed.value;
  }

  function cancelEdit() {
    state.editing = null;
    el.editor.hidden = true;
    el.body.focus();
    render();
    updateBar();
  }

  // ---------- autocompletar funções (ex.: digitar =SU sugere SUM, SUMIF…) ----------
  const hints = { box: $('fnHints'), items: [], index: 0, nav: false, input: null, from: 0, to: 0 };
  const TOKEN_BEFORE = /(?:^=|[-+*/^&=<>(,; ])([\p{L}_][\p{L}\d_.]*)$/u;

  function hideHints() {
    hints.box.hidden = true;
    hints.items = [];
  }

  function renderHints() {
    hints.box.innerHTML = hints.items
      .map(
        (it, i) =>
          `<div class="fn${i === hints.index ? ' on' : ''}" data-i="${i}"><b>${esc(it.name)}</b>` +
          (it.alias ? `<small>${esc(it.alias)}</small>` : '') +
          `<span>(${esc(it.args)})</span><em>${esc(it.desc)}</em></div>`
      )
      .join('');
    hints.box.hidden = false;
    const rect = hints.input.getBoundingClientRect();
    const box = hints.box;
    box.style.left = Math.max(4, Math.min(rect.left, window.innerWidth - box.offsetWidth - 4)) + 'px';
    const below = rect.bottom + 2;
    box.style.top = (below + box.offsetHeight > window.innerHeight ? Math.max(4, rect.top - box.offsetHeight - 2) : below) + 'px';
  }

  function updateHints(input) {
    const v = input.value;
    const pos = input.selectionStart;
    if (v[0] !== '=' || pos !== input.selectionEnd || (v[pos] && /[\p{L}\d_.(]/u.test(v[pos]))) return hideHints();
    const before = v.slice(0, pos);
    if ((before.match(/"/g) || []).length % 2) return hideHints(); // dentro de um texto
    const m = TOKEN_BEFORE.exec(before);
    const items = m ? FormulaEngine.suggest(m[1]) : [];
    if (!items.length) return hideHints();
    Object.assign(hints, { items, index: 0, nav: false, input, from: pos - m[1].length, to: pos });
    renderHints();
  }

  function acceptHint(i) {
    const it = hints.items[i];
    const input = hints.input;
    if (!it || !input) return;
    const v = input.value;
    input.value = v.slice(0, hints.from) + it.name + '(' + v.slice(hints.to);
    const p = hints.from + it.name.length + 1;
    input.setSelectionRange(p, p);
    if (input === el.editor) el.fbar.value = input.value;
    hideHints();
    input.focus();
  }

  // Retorna true se a tecla foi usada pela lista de sugestões
  function hintKey(e) {
    if (hints.box.hidden) return false;
    const n = hints.items.length;
    switch (e.key) {
      case 'ArrowDown':
      case 'ArrowUp':
        e.preventDefault();
        hints.index = (hints.index + (e.key === 'ArrowDown' ? 1 : n - 1)) % n;
        hints.nav = true;
        renderHints();
        return true;
      case 'Tab':
        e.preventDefault();
        acceptHint(hints.index);
        return true;
      case 'Enter':
        if (!hints.nav) {
          hideHints();
          return false; // Enter confirma a célula normalmente
        }
        e.preventDefault();
        acceptHint(hints.index);
        return true;
      case 'Escape':
        e.preventDefault();
        hideHints();
        return true;
    }
    return false;
  }

  hints.box.addEventListener('mousedown', (e) => {
    e.preventDefault(); // mantém o foco no campo de edição
    const row = e.target.closest('.fn');
    if (row) acceptHint(+row.dataset.i);
  });
  for (const input of [el.editor, el.fbar]) {
    input.addEventListener('input', () => updateHints(input));
    input.addEventListener('click', () => updateHints(input));
    input.addEventListener('keyup', (e) => ['ArrowLeft', 'ArrowRight', 'Home', 'End'].includes(e.key) && updateHints(input));
    input.addEventListener('blur', hideHints);
  }
  el.body.addEventListener('scroll', hideHints);

  el.editor.addEventListener('input', () => {
    el.fbar.value = el.editor.value;
    if (state.editing) fitEditor();
  });
  el.editor.addEventListener('keydown', (e) => {
    if (hintKey(e)) return;
    if (!state.editing) return;
    const { r, c } = state.editing;
    if (e.key === 'Enter' && e.altKey) {
      // Alt+Enter: quebra de linha dentro da célula
      e.preventDefault();
      const ed = el.editor;
      ed.setRangeText('\n', ed.selectionStart, ed.selectionEnd, 'end');
      el.fbar.value = ed.value;
      fitEditor();
      return;
    }
    if (e.key === 'Escape') {
      e.preventDefault();
      cancelEdit();
    } else if (e.key === 'Enter' || e.key === 'Tab') {
      e.preventDefault();
      commitEditor(el.editor.value);
      el.body.focus();
      if (e.key === 'Enter') select(r + (e.shiftKey ? -1 : 1), c);
      else select(r, c + (e.shiftKey ? -1 : 1));
    }
  });
  el.editor.addEventListener('blur', () => {
    if (state.editing) commitEditor(el.editor.value);
  });

  el.fbar.addEventListener('keydown', (e) => {
    if (hintKey(e)) return;
    if (!cur()) return;
    if (e.key === 'Enter') {
      e.preventDefault();
      const { r, c } = state.sel;
      // a barra mostra o texto sem quebras de linha: se nada mudou, não regrava a célula
      const unchanged = el.fbar.value === IO.editText(IO.getCell(cur(), r, c)).replace(/[\r\n]/g, '');
      if (!unchanged) editCells([{ r, c, cell: IO.parseInput(el.fbar.value, IO.getCell(cur(), r, c)) }]);
      el.body.focus();
    } else if (e.key === 'Escape') {
      el.body.focus();
      updateBar();
    }
  });

  // ---------- mouse ----------
  function cellFromEvent(e) {
    const rect = el.body.getBoundingClientRect();
    const vx = Math.max(0, e.clientX - rect.left);
    const vy = Math.max(0, e.clientY - rect.top);
    const fr = frozenRows();
    const fc = frozenCols();
    // dentro da área congelada o ponteiro não considera a rolagem
    const x = fc && vx < colX[fc] ? vx : vx + el.body.scrollLeft;
    const y = fr && vy < rowY[fr] ? vy : vy + el.body.scrollTop;
    return { r: Math.min(dispRows - 1, rowAt(y)), c: Math.min(dispCols - 1, colAt(x)) };
  }

  // O ponteiro está na borda da seleção? (arrastar a borda move as células)
  function onSelectionBorder(e) {
    if (!cur() || state.editing) return false;
    const rect = el.body.getBoundingClientRect();
    const vx = e.clientX - rect.left;
    const vy = e.clientY - rect.top;
    if (vx < 0 || vy < 0 || vx > el.body.clientWidth || vy > el.body.clientHeight) return false;
    const b = bounds();
    const x1 = colX[b.c1] - el.body.scrollLeft;
    const x2 = colX[b.c2 + 1] - el.body.scrollLeft;
    const y1 = rowY[b.r1] - el.body.scrollTop;
    const y2 = rowY[b.r2 + 1] - el.body.scrollTop;
    const T = 3;
    if (vx < x1 - T || vx > x2 + T || vy < y1 - T || vy > y2 + T) return false;
    if (vx > x2 - 8 && vy > y2 - 8) return false; // alça de preenchimento
    return vx <= x1 + T || vx >= x2 - T || vy <= y1 + T || vy >= y2 - T;
  }

  function beginMove(e) {
    const src = bounds();
    const grab = cellFromEvent(e);
    const start = { x: e.clientX, y: e.clientY };
    const box = el.fillBox;
    let moved = false;
    let dr = 0;
    let dc = 0;
    const onMove = (ev) => {
      if (!moved && Math.hypot(ev.clientX - start.x, ev.clientY - start.y) < 4) return;
      moved = true;
      document.body.classList.add('filling');
      const t = cellFromEvent(ev);
      dr = Math.min(dispRows - 1 - src.r2, Math.max(-src.r1, t.r - grab.r));
      dc = Math.min(dispCols - 1 - src.c2, Math.max(-src.c1, t.c - grab.c));
      box.hidden = false;
      box.dataset.mode = 'move';
      box.style.left = colX[src.c1 + dc] + 'px';
      box.style.top = rowY[src.r1 + dr] + 'px';
      box.style.width = colX[src.c2 + dc + 1] - colX[src.c1 + dc] + 'px';
      box.style.height = rowY[src.r2 + dr + 1] - rowY[src.r1 + dr] + 'px';
    };
    const onUp = (ev) => {
      document.removeEventListener('mousemove', onMove);
      document.removeEventListener('mouseup', onUp);
      document.body.classList.remove('filling');
      box.hidden = true;
      if (!moved) {
        const { r, c } = cellFromEvent(e); // foi só um clique
        select(r, c);
      } else if (dr || dc) moveRange(src, dr, dc, ev.ctrlKey || ev.metaKey);
    };
    document.addEventListener('mousemove', onMove);
    document.addEventListener('mouseup', onUp);
  }

  let dragging = false;
  el.body.addEventListener('mousedown', (e) => {
    if (e.target === el.editor || e.button !== 0) return;
    const rect = el.body.getBoundingClientRect();
    if (e.clientX > rect.left + el.body.clientWidth || e.clientY > rect.top + el.body.clientHeight) return; // barras de rolagem
    if (e.target.classList && e.target.classList.contains('fbtn')) {
      e.preventDefault();
      if (App.hooks.filterButton) App.hooks.filterButton(+e.target.dataset.c, e.target.getBoundingClientRect());
      return;
    }
    e.preventDefault();
    el.body.focus();
    const additive = e.ctrlKey || e.metaKey;
    if (!additive && !e.shiftKey && e.detail < 2 && onSelectionBorder(e)) return beginMove(e);
    const { r, c } = cellFromEvent(e);
    select(r, c, e.shiftKey, additive);
    // A grade é redesenhada a cada clique, então o evento "dblclick" pode se perder; usa a contagem de cliques
    if (e.detail === 2 && !e.shiftKey && !additive && !state.editing) {
      dragging = false;
      startEdit();
      return;
    }
    dragging = true;
  });
  el.body.addEventListener('mousemove', (e) => {
    if (!dragging) el.body.style.cursor = onSelectionBorder(e) ? 'move' : '';
  });
  document.addEventListener('mousemove', (e) => {
    if (!dragging) return;
    const { r, c } = cellFromEvent(e);
    if (r !== state.sel.r2 || c !== state.sel.c2) select(r, c, true);
  });
  document.addEventListener('mouseup', () => (dragging = false));

  // ---------- alça de preenchimento (arrastar para replicar) ----------
  const mod = (n, m) => ((n % m) + m) % m;

  // Replica o bloco de origem (padrão repetido) nas células de dest que estão fora dele.
  // mode 'series': números (e textos terminados em número, ex. "Item 1") continuam a sequência.
  function fillList(src, dest, mode) {
    const sh = cur();
    const h = src.r2 - src.r1 + 1;
    const w = src.c2 - src.c1 + 1;
    const vertical = dest.r1 !== src.r1 || dest.r2 !== src.r2;
    const lines = new Map(); // cache da análise de cada coluna (vertical) ou linha (horizontal)
    const list = [];
    for (let r = dest.r1; r <= dest.r2; r++) {
      for (let c = dest.c1; c <= dest.c2; c++) {
        if (r >= src.r1 && r <= src.r2 && c >= src.c1 && c <= src.c2) continue;
        const sr = src.r1 + mod(r - src.r1, h);
        const sc = src.c1 + mod(c - src.c1, w);
        let cell;
        if (mode === 'series') {
          const key = vertical ? c : r;
          if (!lines.has(key)) lines.set(key, analyzeSeries(sh, src, vertical, key));
          const info = lines.get(key);
          cell = info && info.make(vertical ? r - src.r1 : c - src.c1);
        }
        if (cell === undefined || cell === null) {
          cell = clone(IO.getCell(sh, sr, sc));
          if (cell && cell.f !== undefined) {
            cell.f = translateFormula(cell.f, r - sr, c - sc);
            delete cell.w;
          }
        } else {
          const origin = IO.getCell(sh, sr, sc);
          if (origin && origin.st) cell.st = origin.st; // a sequência mantém o formato da célula de origem
        }
        list.push({ r, c, cell });
      }
    }
    return list;
  }

  // Analisa uma coluna (ou linha) de origem. Retorna { make(k) } se for uma série; senão null.
  // k = posição relativa ao início da origem (pode ser negativa ao arrastar para cima).
  function analyzeSeries(sh, src, vertical, key) {
    const n = vertical ? src.r2 - src.r1 + 1 : src.c2 - src.c1 + 1;
    const cells = [];
    for (let i = 0; i < n; i++) {
      cells.push(vertical ? IO.getCell(sh, src.r1 + i, key) : IO.getCell(sh, key, src.c1 + i));
    }
    const clean = (x) => +x.toPrecision(12);
    if (cells.every((x) => x && x.t === 'n' && x.f === undefined && typeof x.v === 'number')) {
      const step = n === 1 ? 1 : cells[1].v - cells[0].v;
      return {
        make: (k) => {
          const base = cells[mod(k, n)];
          const out = { t: 'n', v: clean(cells[0].v + step * k) };
          if (base.z !== undefined) out.z = base.z;
          return out;
        },
      };
    }
    const m = cells.map((x) => (x && x.t === 's' && x.f === undefined ? /^(.*?)(\d+)$/s.exec(x.v) : null));
    if (m.every(Boolean) && m.every((x) => x[1] === m[0][1])) {
      const nums = m.map((x) => parseInt(x[2], 10));
      const step = n === 1 ? 1 : nums[1] - nums[0];
      const width = m[0][2].length > 1 && m[0][2][0] === '0' ? m[0][2].length : 0;
      return {
        make: (k) => {
          const val = nums[0] + step * k;
          if (val < 0) return null;
          return { t: 's', v: m[0][1] + String(val).padStart(width, '0') };
        },
      };
    }
    // Termina em letras: "aba" -> "abb" -> "abc" (… "abz" -> "aca"; "z" -> "aa", como colunas do Excel)
    const lm = cells.map((x) => (x && x.t === 's' && x.f === undefined ? /^(.*?)([A-Za-z]{1,10})$/s.exec(x.v) : null));
    if (lm.every(Boolean) && lm.every((x) => x[1] === lm[0][1])) {
      const vals = lm.map((x) => lettersToNum(x[2]));
      const step = n === 1 ? 1 : vals[1] - vals[0];
      const upper = lm[0][2] === lm[0][2].toUpperCase();
      return {
        make: (k) => {
          const val = vals[0] + step * k;
          if (val < 1) return null;
          const letters = numToLetters(val);
          return { t: 's', v: lm[0][1] + (upper ? letters.toUpperCase() : letters) };
        },
      };
    }
    return null;
  }

  // Numeração bijetiva em base 26: a=1 … z=26, aa=27
  function lettersToNum(s) {
    let n = 0;
    for (const ch of s.toLowerCase()) n = n * 26 + (ch.charCodeAt(0) - 96);
    return n;
  }
  function numToLetters(n) {
    let s = '';
    while (n > 0) {
      const rem = (n - 1) % 26;
      s = String.fromCharCode(97 + rem) + s;
      n = Math.floor((n - 1) / 26);
    }
    return s;
  }

  // Área final do preenchimento conforme a célula alvo (eixo dominante: vertical ou horizontal).
  function fillDest(src, t) {
    const dy = t.r > src.r2 ? t.r - src.r2 : t.r < src.r1 ? t.r - src.r1 : 0;
    const dx = t.c > src.c2 ? t.c - src.c2 : t.c < src.c1 ? t.c - src.c1 : 0;
    if (!dy && !dx) return null;
    if (Math.abs(dy) >= Math.abs(dx)) return { ...src, r1: Math.min(src.r1, t.r), r2: Math.max(src.r2, t.r) };
    return { ...src, c1: Math.min(src.c1, t.c), c2: Math.max(src.c2, t.c) };
  }

  const fillMode = () => el.fillMode.value;

  function applyFill(src, dest, mode) {
    editCells(fillList(src, dest, mode));
    state.sel = { r: dest.r1, c: dest.c1, r2: dest.r2, c2: dest.c2 };
    render();
    updateBar();
  }

  el.fill.addEventListener('mousedown', (e) => {
    if (e.button !== 0 || !cur()) return;
    e.preventDefault();
    e.stopPropagation();
    if (state.editing) commitEditor(el.editor.value);
    const src = bounds();
    // Ctrl durante o arraste inverte o modo escolhido na barra
    const mode = (fillMode() === 'series') !== !!(e.ctrlKey || e.metaKey) ? 'series' : 'copy';
    el.fillBox.dataset.mode = mode;
    const rect = el.body.getBoundingClientRect();
    const toSizer = (ev) => ({ x: ev.clientX - rect.left + el.body.scrollLeft, y: ev.clientY - rect.top + el.body.scrollTop });
    // desloca o ponteiro para que o início do arraste fique dentro da última célula da seleção
    const start = toSizer(e);
    const grab = { x: start.x - colX[src.c2 + 1] + 1, y: start.y - rowY[src.r2 + 1] + 1 };
    let last = e;
    let dest = null;

    const update = () => {
      const p = toSizer(last);
      const x = Math.max(0, p.x - grab.x);
      const y = Math.max(0, p.y - grab.y);
      // ao chegar perto do fim, a planilha ganha mais linhas visíveis
      while (rowAt(y) >= dispRows - 2) {
        rowY.push(rowY[dispRows] + rowH(cur(), dispRows));
        dispRows++;
        el.sizer.style.height = rowY[dispRows] + 'px';
        el.rowInner.style.height = rowY[dispRows] + 40 + 'px';
      }
      const r = Math.min(rowAt(y), dispRows - 1);
      const c = Math.min(colAt(x), dispCols - 1);
      dest = fillDest(src, { r, c });
      const box = el.fillBox;
      box.hidden = !dest;
      if (dest) {
        box.style.left = colX[dest.c1] + 'px';
        box.style.top = rowY[dest.r1] + 'px';
        box.style.width = colX[dest.c2 + 1] - colX[dest.c1] + 'px';
        box.style.height = rowY[dest.r2 + 1] - rowY[dest.r1] + 'px';
      }
    };

    const scrollTimer = setInterval(() => {
      const edge = 24;
      if (last.clientY > rect.top + el.body.clientHeight - edge) el.body.scrollTop += 24;
      else if (last.clientY < rect.top + edge) el.body.scrollTop -= 24;
      if (last.clientX > rect.left + el.body.clientWidth - edge) el.body.scrollLeft += 30;
      else if (last.clientX < rect.left + edge) el.body.scrollLeft -= 30;
      update();
    }, 60);

    const move = (ev) => {
      last = ev;
      update();
    };
    const up = () => {
      document.removeEventListener('mousemove', move);
      document.removeEventListener('mouseup', up);
      clearInterval(scrollTimer);
      document.body.classList.remove('filling');
      el.fillBox.hidden = true;
      if (dest) applyFill(src, dest, mode);
      else render();
    };
    document.body.classList.add('filling');
    document.addEventListener('mousemove', move);
    document.addEventListener('mouseup', up);
  });
  el.body.addEventListener('dblclick', (e) => {
    if (e.target !== el.editor && e.target !== el.fill && !state.editing) startEdit();
  });
  el.body.addEventListener('scroll', scheduleRender);
  window.addEventListener('resize', scheduleRender);

  el.colHeaders.addEventListener('mousedown', (e) => {
    const sh = cur();
    if (!sh) return;
    const grip = e.target.closest('.grip');
    if (grip) {
      const c = +grip.dataset.c;
      e.preventDefault();
      if (e.detail === 2) {
        // duplo clique na borda: autoajusta a largura ao conteúdo
        autofitCol(sh, c);
        setDirty(true);
        return refresh();
      }
      const startX = e.clientX;
      const startW = colW(sh, c);
      const move = (ev) => {
        sh.widths[c] = Math.max(MIN_W, startW + ev.clientX - startX);
        layout();
        scheduleRender();
      };
      const up = () => {
        document.removeEventListener('mousemove', move);
        document.removeEventListener('mouseup', up);
        setDirty(true);
      };
      document.addEventListener('mousemove', move);
      document.addEventListener('mouseup', up);
      return;
    }
    const h = e.target.closest('.ch');
    if (!h) return;
    const c = +h.dataset.c;
    const last = Math.max(0, dispRows - 1);
    if (e.shiftKey) state.sel.c2 = c;
    else {
      if (e.ctrlKey || e.metaKey) state.extra.push(bounds());
      else state.extra = [];
      state.sel = { r: 0, c, r2: last, c2: c };
    }
    state.sel.r2 = last;
    el.body.focus();
    render();
    updateBar();
  });
  el.rowHeaders.addEventListener('mousedown', (e) => {
    const sh = cur();
    if (!sh) return;
    const grip = e.target.closest('.rgrip');
    if (grip) {
      const r = +grip.dataset.r;
      e.preventDefault();
      if (e.detail === 2) {
        // duplo clique na borda: autoajusta a altura (volta ao automático)
        sh.manualH[r] = false;
        autofitRow(sh, r);
        setDirty(true);
        return refresh();
      }
      const startY = e.clientY;
      const startH = rowH(sh, r);
      const move = (ev) => {
        sh.heights[r] = Math.max(6, Math.min(409, startH + ev.clientY - startY));
        sh.manualH[r] = true;
        layout();
        scheduleRender();
      };
      const up = () => {
        document.removeEventListener('mousemove', move);
        document.removeEventListener('mouseup', up);
        setDirty(true);
      };
      document.addEventListener('mousemove', move);
      document.addEventListener('mouseup', up);
      return;
    }
    const h = e.target.closest('.rh');
    if (!h) return;
    const r = +h.dataset.r;
    const last = Math.max(0, dispCols - 1);
    if (e.shiftKey) state.sel.r2 = r;
    else {
      if (e.ctrlKey || e.metaKey) state.extra.push(bounds());
      else state.extra = [];
      state.sel = { r, c: 0, r2: r, c2: last };
    }
    state.sel.c2 = last;
    el.body.focus();
    render();
    updateBar();
  });

  // ---------- abas ----------
  el.tabs.addEventListener('click', (e) => {
    if (e.target.id === 'tabAdd') return addSheet();
    const x = e.target.closest('[data-x]');
    if (x) return deleteSheet(+x.dataset.x);
    const t = e.target.closest('.tab');
    if (t && t.dataset.i !== undefined && +t.dataset.i !== state.active) switchSheet(+t.dataset.i);
  });
  el.tabs.addEventListener('dblclick', (e) => {
    const t = e.target.closest('.tab');
    if (!t || t.dataset.i === undefined) return;
    const sh = state.sheets[+t.dataset.i];
    // edição direta no nome da aba (prompt() não existe no Electron)
    const input = document.createElement('input');
    input.className = 'tabEdit';
    input.value = sh.name;
    t.textContent = '';
    t.appendChild(input);
    input.focus();
    input.select();
    let done = false;
    const finish = (ok) => {
      if (done) return;
      done = true;
      const name = input.value;
      if (!ok || name === sh.name) return renderTabs();
      const err = validateSheetName(name, sh);
      if (err) {
        toast(err, true);
        return renderTabs();
      }
      const oldName = sh.name;
      sh.name = name.trim();
      // mantém as fórmulas que apontam para esta aba
      state.sheets.forEach((s) =>
        s.rows.forEach((row) => row && row.forEach((cell) => cell && cell.f !== undefined && (cell.f = FormulaEngine.renameSheet(cell.f, oldName, sh.name))))
      );
      IO.recalcAll(state.sheets);
      setDirty(true);
      refresh();
    };
    input.addEventListener('keydown', (ev) => {
      ev.stopPropagation();
      if (ev.key === 'Enter') finish(true);
      else if (ev.key === 'Escape') finish(false);
    });
    input.addEventListener('blur', () => finish(true));
  });

  function validateSheetName(name, self) {
    const n = name.trim();
    if (!n || n.length > 31 || /[\[\]:*?/\\]/.test(n)) return 'Nome inválido (máx. 31 caracteres, sem [ ] : * ? / \\).';
    if (state.sheets.some((s) => s !== self && s.name.toLowerCase() === n.toLowerCase())) return 'Já existe uma aba com esse nome.';
    return null;
  }

  function switchSheet(i) {
    if (state.editing) commitEditor(el.editor.value);
    state.active = i;
    state.extra = [];
    state.sel = { r: 0, c: 0, r2: 0, c2: 0 };
    el.body.scrollTo(0, 0);
    refresh();
  }

  function addSheet() {
    let i = state.sheets.length + 1;
    while (state.sheets.some((s) => s.name === 'Planilha' + i)) i++;
    state.sheets.push(IO.newSheet('Planilha' + i));
    setDirty(true);
    switchSheet(state.sheets.length - 1);
  }

  function deleteSheet(i) {
    if (!confirm(`Excluir a aba "${state.sheets[i].name}"? Esta ação não pode ser desfeita.`)) return;
    state.sheets.splice(i, 1);
    IO.recalcAll(state.sheets); // referências à aba excluída viram #REF!
    state.undo = [];
    state.redo = [];
    setDirty(true);
    switchSheet(Math.min(state.active, state.sheets.length - 1));
  }

  // ---------- linhas / colunas ----------
  function shiftFormulas(sh, axis, op, at, n) {
    sh.rows.forEach((row) => row && row.forEach((cell) => cell && cell.f !== undefined && (cell.f = shiftFormula(cell.f, axis, op, at, n))));
  }
  function dropMerges(sh) {
    if (sh.merges) {
      sh.merges = null;
      toast('Células mescladas desta aba foram desfeitas ao alterar linhas/colunas.');
    }
  }

  function insertRows() {
    const { r1, r2 } = bounds();
    const n = r2 - r1 + 1;
    structural((sh) => {
      dropMerges(sh);
      sh.rows.splice(r1, 0, ...new Array(n).fill(undefined));
      for (const key of ['heights', 'manualH', 'hidR']) sh[key].splice(r1, 0, ...new Array(n).fill(undefined));
      sh.filter = null;
      sh.nrows += n;
      shiftFormulas(sh, 'r', 'insert', r1, n);
    });
  }
  function insertCols() {
    const { c1, c2 } = bounds();
    const n = c2 - c1 + 1;
    structural((sh) => {
      dropMerges(sh);
      sh.rows.forEach((row) => row && row.splice(c1, 0, ...new Array(n).fill(undefined)));
      sh.widths.splice(c1, 0, ...new Array(n).fill(undefined));
      sh.hidC.splice(c1, 0, ...new Array(n).fill(undefined));
      sh.filter = null;
      sh.ncols += n;
      shiftFormulas(sh, 'c', 'insert', c1, n);
    });
  }
  function deleteRows() {
    const { r1, r2 } = bounds();
    const n = r2 - r1 + 1;
    if (r1 >= cur().nrows) return;
    structural((sh) => {
      dropMerges(sh);
      sh.rows.splice(r1, n);
      for (const key of ['heights', 'manualH', 'hidR']) sh[key].splice(r1, n);
      sh.filter = null;
      sh.nrows = Math.max(0, sh.nrows - Math.min(n, sh.nrows - r1));
      shiftFormulas(sh, 'r', 'delete', r1, n);
    });
    select(r1, state.sel.c);
  }
  function deleteCols() {
    const { c1, c2 } = bounds();
    const n = c2 - c1 + 1;
    if (c1 >= cur().ncols) return;
    structural((sh) => {
      dropMerges(sh);
      sh.rows.forEach((row) => row && row.splice(c1, n));
      sh.widths.splice(c1, n);
      sh.hidC.splice(c1, n);
      sh.filter = null;
      sh.ncols = Math.max(0, sh.ncols - Math.min(n, sh.ncols - c1));
      shiftFormulas(sh, 'c', 'delete', c1, n);
    });
    select(state.sel.r, c1);
  }

  // ---------- copiar / recortar / colar ----------
  const tsvField = (t) => (/[\t\n\r"]/.test(t) ? '"' + t.replace(/"/g, '""') + '"' : t);
  function rectText(sh, b) {
    const lines = [];
    for (let r = b.r1; r <= b.r2; r++) {
      const cols = [];
      for (let c = b.c1; c <= b.c2; c++) cols.push(tsvField(IO.displayText(IO.getCell(sh, r, c))));
      lines.push(cols.join('\t'));
    }
    return lines.join('\r\n');
  }
  const norm = (t) => (t || '').replace(/\r\n/g, '\n').replace(/\n$/, '');

  // Área de transferência interna: guarda as células completas (valor, fórmula e formato) para colar sem perder nada
  function makeClip(b, cut) {
    const sh = cur();
    const cells = [];
    for (let r = b.r1; r <= b.r2; r++) {
      const row = [];
      for (let c = b.c1; c <= b.c2; c++) row.push(clone(IO.getCell(sh, r, c)));
      cells.push(row);
    }
    return { si: state.active, rect: { ...b }, cut: !!cut, cells, text: rectText(sh, b) };
  }

  // Copia/recorta a seleção principal; devolve o texto (para a área de transferência do sistema) ou null
  function doCopy(cut) {
    if (!cur() || state.editing) return null;
    if (state.extra.length) {
      toast('Não é possível copiar várias seleções ao mesmo tempo.', true);
      return null;
    }
    state.clip = makeClip(bounds(), cut);
    render();
    return state.clip.text;
  }

  // Monta a célula de destino conforme o modo de colagem
  function composeCell(src, prev, mode, cut, dr, dc) {
    if (mode === 'formats') {
      const base = prev ? { ...prev } : { t: 'z' };
      if (src && src.st) base.st = src.st;
      else delete base.st;
      if (src && src.z !== undefined) base.z = src.z;
      else delete base.z;
      delete base.w;
      return base.t === 'z' && !base.st && base.z === undefined ? undefined : base;
    }
    if (!src || src.t === 'z') return mode === 'all' || mode === 'transpose' ? clone(src) : IO.blankKeeping(prev);
    const out = clone(src);
    if (mode === 'values' || mode === 'formulas') {
      // mantém o formato do destino
      delete out.st;
      delete out.z;
      if (prev && prev.st) out.st = prev.st;
      if (prev && prev.z !== undefined) out.z = prev.z;
    }
    if (mode === 'values') {
      delete out.f;
      delete out.w;
    } else if (out.f !== undefined) {
      if (!cut) out.f = translateFormula(out.f, dr, dc);
      delete out.w;
    }
    return out;
  }

  // Cola o conteúdo de clip a partir de (r0, c0). mode: all | values | formulas | formats | transpose
  // opts.tile: repete o conteúdo para preencher uma seleção maior; opts.consume: recortes são limpos após colar
  function pasteClip(clip, r0, c0, mode, opts = {}) {
    const sh = cur();
    const h = clip.cells.length;
    const w = clip.cells[0].length;
    const tr = mode === 'transpose';
    const outH = tr ? w : h;
    const outW = tr ? h : w;
    let repR = 1;
    let repC = 1;
    if (opts.tile) {
      const b = bounds();
      const selH = b.r2 - b.r1 + 1;
      const selW = b.c2 - b.c1 + 1;
      if (selH % outH === 0 && selW % outW === 0) {
        repR = selH / outH;
        repC = selW / outW;
      }
    }
    const list = [];
    for (let a = 0; a < repR; a++) {
      for (let b = 0; b < repC; b++) {
        for (let i = 0; i < h; i++) {
          for (let j = 0; j < w; j++) {
            const r = r0 + a * outH + (tr ? j : i);
            const c = c0 + b * outW + (tr ? i : j);
            if (r >= 1048576 || c >= 16384) continue;
            list.push({ r, c, cell: composeCell(clip.cells[i][j], IO.getCell(sh, r, c), mode, clip.cut, r - (clip.rect.r1 + i), c - (clip.rect.c1 + j)) });
          }
        }
      }
    }
    // recorte: limpa a origem (exceto o que foi sobrescrito pelo destino)
    let clearOther = null;
    if (clip.cut && mode !== 'formats') {
      const covered = new Set(list.map((x) => x.r + ':' + x.c));
      const clears = [];
      for (let r = clip.rect.r1; r <= clip.rect.r2; r++) {
        for (let c = clip.rect.c1; c <= clip.rect.c2; c++) if (clip.si !== state.active || !covered.has(r + ':' + c)) clears.push({ r, c, cell: undefined });
      }
      if (clip.si === state.active) list.push(...clears);
      else clearOther = clears;
    }
    editCells(list);
    if (clearOther) editCells(clearOther, clip.si);
    if (opts.consume && clip.cut) state.clip = null;
    state.extra = [];
    state.sel = { r: r0, c: c0, r2: r0 + repR * outH - 1, c2: c0 + repC * outW - 1 };
    ensureVisible(r0, c0);
    render();
    updateBar();
  }

  function pasteInternal(mode) {
    const b = bounds();
    pasteClip(state.clip, b.r1, b.c1, mode, { tile: mode !== 'transpose', consume: true });
  }

  // Texto vindo de fora (Excel, navegador…): células de texto/número; o formato do destino é mantido
  function pasteText(text) {
    const grid = IO.parseDelimited(text.replace(/\r?\n$/, ''), '\t').map((row) => row.map((f) => f.s));
    const sh = cur();
    const { r1, r2, c1, c2 } = bounds();
    const single = grid.length === 1 && grid[0].length === 1;
    const rows = single ? r2 - r1 + 1 : grid.length;
    const cols = single ? c2 - c1 + 1 : Math.max(...grid.map((g) => g.length));
    const list = [];
    for (let i = 0; i < rows; i++) {
      for (let j = 0; j < cols; j++) {
        const t = single ? grid[0][0] : grid[i][j];
        if (t === undefined) continue;
        list.push({ r: r1 + i, c: c1 + j, cell: IO.parseInput(t, IO.getCell(sh, r1 + i, c1 + j)) });
      }
    }
    editCells(list);
    state.extra = [];
    state.sel = { r: r1, c: c1, r2: r1 + rows - 1, c2: c1 + cols - 1 };
    render();
    updateBar();
  }

  // Colar: usa o conteúdo interno quando o texto da área de transferência é o da última cópia feita aqui
  function pasteFrom(text, mode = 'all') {
    if (state.clip && (!text || norm(text) === norm(state.clip.text))) return pasteInternal(mode);
    if (text) pasteText(text);
  }

  // Mover (ou copiar, com Ctrl) a seleção arrastando a borda
  function moveRange(src, dr, dc, copy) {
    pasteClip(makeClip(src, !copy), src.r1 + dr, src.c1 + dc, 'all');
  }

  // Delete: limpa o conteúdo de todas as áreas selecionadas, mantendo o formato
  function clearSelection() {
    const sh = cur();
    const list = [];
    for (const b of allRects()) {
      for (let r = b.r1; r <= Math.min(b.r2, sh.rows.length - 1); r++) {
        for (let c = b.c1; c <= b.c2; c++) {
          const prev = IO.getCell(sh, r, c);
          if (prev) list.push({ r, c, cell: IO.blankKeeping(prev) });
        }
      }
    }
    editCells(list);
  }

  document.addEventListener('copy', (e) => {
    if (!cur() || isTyping(e.target)) return;
    const text = doCopy(false);
    if (text === null) return;
    e.clipboardData.setData('text/plain', text);
    e.preventDefault();
  });
  document.addEventListener('cut', (e) => {
    if (!cur() || isTyping(e.target)) return;
    const text = doCopy(true);
    if (text === null) return;
    e.clipboardData.setData('text/plain', text);
    e.preventDefault();
  });
  document.addEventListener('paste', (e) => {
    if (!cur() || isTyping(e.target)) return;
    e.preventDefault();
    pasteFrom(e.clipboardData.getData('text/plain'));
  });

  // ---------- teclado ----------
  const isTyping = (t) => t instanceof HTMLInputElement || t instanceof HTMLTextAreaElement || t instanceof HTMLSelectElement;

  document.addEventListener('keydown', (e) => {
    const mod = e.ctrlKey || e.metaKey;
    const k = e.key.toLowerCase();
    if (mod && k === 's') {
      e.preventDefault();
      return e.shiftKey ? saveAs() : save();
    }
    if (mod && k === 'o') {
      e.preventDefault();
      return openDialog();
    }
    if (isTyping(e.target) || !cur()) return;
    if (mod && k === 'z') return e.preventDefault(), undoRedo(state.undo, state.redo);
    if (mod && k === 'y') return e.preventDefault(), undoRedo(state.redo, state.undo);
    if (mod && k === 'd') {
      e.preventDefault();
      const b = bounds();
      if (b.r1 === b.r2 && b.r1 === 0) return;
      const keep = { ...state.sel };
      const src = b.r1 === b.r2 ? { ...b, r1: b.r1 - 1, r2: b.r1 - 1 } : { ...b, r2: b.r1 };
      editCells(fillList(src, { ...b, r1: src.r1 }));
      state.sel = keep;
      render();
      return updateBar();
    }
    if (mod && k === 'a') {
      e.preventDefault();
      state.sel = { r: 0, c: 0, r2: Math.max(0, cur().nrows - 1), c2: Math.max(0, cur().ncols - 1) };
      render();
      return updateBar();
    }
    if (mod && ['c', 'x', 'v'].includes(k)) return; // tratados pelos eventos copy/cut/paste
    const s = state.sel;
    const sh = cur();
    const move = (dr, dc) => {
      e.preventDefault();
      let r = s.r2;
      let c = s.c2;
      if (!e.shiftKey) {
        r = s.r;
        c = s.c;
      }
      if (mod) {
        if (dr) r = dr < 0 ? 0 : Math.max(0, sh.nrows - 1);
        if (dc) c = dc < 0 ? 0 : Math.max(0, sh.ncols - 1);
      } else {
        r += dr;
        c += dc;
        // pula linhas/colunas ocultas
        if (dr) while (sh.hidR[r] && r > 0 && r < dispRows - 1) r += Math.sign(dr);
        if (dc) while (sh.hidC[c] && c > 0 && c < dispCols - 1) c += Math.sign(dc);
      }
      select(r, c, e.shiftKey);
    };
    switch (e.key) {
      case 'Escape':
        if (state.clip) {
          state.clip = null;
          render();
        }
        return;
      case 'ArrowUp': return move(-1, 0);
      case 'ArrowDown': return move(1, 0);
      case 'ArrowLeft': return move(0, -1);
      case 'ArrowRight': return move(0, 1);
      case 'PageUp': return move(-Math.floor(el.body.clientHeight / ROW_H), 0);
      case 'PageDown': return move(Math.floor(el.body.clientHeight / ROW_H), 0);
      case 'Home':
        e.preventDefault();
        return select(mod ? 0 : s.r, 0, e.shiftKey);
      case 'End':
        e.preventDefault();
        return select(s.r, Math.max(0, sh.ncols - 1), e.shiftKey);
      case 'Tab':
        e.preventDefault();
        return select(s.r, s.c + (e.shiftKey ? -1 : 1));
      case 'Enter':
        e.preventDefault();
        return e.shiftKey ? select(s.r - 1, s.c) : startEdit();
      case 'F2':
        e.preventDefault();
        return startEdit();
      case 'Delete':
      case 'Backspace':
        e.preventDefault();
        return clearSelection();
    }
    if (e.key.length === 1 && !mod && !e.altKey) {
      e.preventDefault();
      startEdit(e.key);
    }
  });

  // ---------- busca ----------
  el.search.addEventListener('input', () => {
    state.query = el.search.value;
    render();
  });
  el.search.addEventListener('keydown', (e) => {
    if (e.key !== 'Enter' || !state.query || !cur()) return;
    e.preventDefault();
    const sh = cur();
    const q = state.query.toLowerCase();
    const total = sh.nrows * sh.ncols;
    const dir = e.shiftKey ? -1 : 1;
    let idx = state.sel.r * sh.ncols + state.sel.c;
    for (let i = 0; i < total; i++) {
      idx = (idx + dir + total) % total;
      const r = Math.floor(idx / sh.ncols);
      const c = idx % sh.ncols;
      if (IO.displayText(IO.getCell(sh, r, c)).toLowerCase().includes(q)) return select(r, c);
    }
    toast('Nenhum resultado encontrado.');
  });

  // ---------- abrir ----------
  const EXT_OK = ['xlsx', 'xlsm', 'xlsb', 'xls', 'ods', 'fods', 'csv', 'tsv', 'txt', 'html', 'htm'];
  const extOf = (name) => (name.split('.').pop() || '').toLowerCase();

  function confirmDiscard() {
    return !state.dirty || confirm('Há alterações não salvas. Deseja descartá-las?');
  }

  function loadSheets(sheets, name, format, handle) {
    IO.recalcAll(sheets);
    if (!sheets.length) sheets = [IO.newSheet('Planilha1')];
    sheets.forEach((sh) => sh.rows.forEach((row, r) => row && autofitRow(sh, r))); // linhas com fonte grande/quebra de texto
    Object.assign(state, { sheets, active: 0, fileName: name, format, handle: handle || null, undo: [], redo: [], query: '', editing: null, extra: [], clip: null });
    el.search.value = '';
    state.sel = { r: 0, c: 0, r2: 0, c2: 0 };
    setDirty(false);
    el.body.scrollTo(0, 0);
    document.title = name + ' – Visualizador de Planilhas';
    refresh();
    el.body.focus();
  }

  async function openFile(file, handle) {
    if (!confirmDiscard()) return;
    const ext = extOf(file.name);
    try {
      el.msg.textContent = 'Carregando…';
      const buf = new Uint8Array(await file.arrayBuffer());
      if (['csv', 'tsv', 'txt'].includes(ext)) {
        const sh = IO.csvToSheet(IO.decodeText(buf), file.name.replace(/\.[^.]+$/, '') || 'Planilha1', ext === 'tsv' ? '\t' : undefined);
        return loadSheets([sh], file.name, ext, handle);
      }
      loadSheets(await IO.readFile(buf, ext), file.name, ext, handle);
    } catch (err) {
      console.error(err);
      toast('Não foi possível abrir o arquivo: ' + err.message, true);
      updateBar();
    }
  }

  async function openDialog() {
    if (window.Native) {
      try {
        const r = await Native.open();
        if (r) openFile(new File([r.data], r.name), { path: r.path });
      } catch (e) {
        toast('Não foi possível abrir: ' + e.message, true);
      }
      return;
    }
    if (window.showOpenFilePicker) {
      try {
        const [h] = await showOpenFilePicker({
          types: [
            { description: 'Planilhas', accept: {
              'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet': ['.xlsx', '.xlsm'],
              'application/vnd.ms-excel': ['.xls'],
              'application/vnd.ms-excel.sheet.binary.macroEnabled.12': ['.xlsb'],
              'application/vnd.oasis.opendocument.spreadsheet': ['.ods', '.fods'],
              'text/csv': ['.csv'],
              'text/tab-separated-values': ['.tsv'],
              'text/plain': ['.txt'],
              'text/html': ['.html', '.htm'],
            } },
          ],
        });
        return openFile(await h.getFile(), h);
      } catch (e) {
        if (e.name === 'AbortError') return;
        console.error(e);
      }
    }
    el.fileInput.click();
  }

  el.fileInput.addEventListener('change', () => {
    const f = el.fileInput.files[0];
    el.fileInput.value = '';
    if (f) openFile(f, null);
  });

  el.wrap.addEventListener('dragover', (e) => {
    e.preventDefault();
    el.wrap.classList.add('dragover');
  });
  el.wrap.addEventListener('dragleave', () => el.wrap.classList.remove('dragover'));
  el.wrap.addEventListener('drop', async (e) => {
    e.preventDefault();
    el.wrap.classList.remove('dragover');
    if (window.Native) {
      const f = e.dataTransfer.files[0];
      if (!f) return;
      if (!EXT_OK.includes(extOf(f.name))) return toast('Formato não suportado: ' + f.name, true);
      return openFile(f, { path: Native.pathFor(f) });
    }
    const item = e.dataTransfer.items && e.dataTransfer.items[0];
    let handle = null;
    let file = e.dataTransfer.files[0];
    if (item && item.getAsFileSystemHandle) {
      try {
        const h = await item.getAsFileSystemHandle();
        if (h && h.kind === 'file') {
          handle = h;
          file = await h.getFile();
        }
      } catch (err) {
        /* usa o File simples */
      }
    }
    if (!file) return;
    if (!EXT_OK.includes(extOf(file.name))) return toast('Formato não suportado: ' + file.name, true);
    openFile(file, handle);
  });

  // ---------- salvar ----------
  const OVERWRITABLE = ['xlsx', 'xls', 'ods', 'csv', 'tsv', 'txt'];
  const MIME = {
    xlsx: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
    xls: 'application/vnd.ms-excel',
    ods: 'application/vnd.oasis.opendocument.spreadsheet',
    csv: 'text/csv',
    tsv: 'text/tab-separated-values',
    txt: 'text/plain',
  };

  function buildBlob(format) {
    if (state.editing) commitEditor(el.editor.value);
    if (['csv', 'tsv', 'txt'].includes(format) && state.sheets.length > 1 &&
      !confirm(`O formato ${format.toUpperCase()} guarda apenas uma aba. Será salva somente a aba "${cur().name}". Continuar?`)) return null;
    const data = IO.serialize(state.sheets, state.active, format);
    return new Blob([data], { type: MIME[format] || 'application/octet-stream' });
  }

  async function writeHandle(handle, blob) {
    if (handle.path) return Native.save(handle.path, new Uint8Array(await blob.arrayBuffer()));
    if (handle.queryPermission && (await handle.queryPermission({ mode: 'readwrite' })) !== 'granted') {
      if ((await handle.requestPermission({ mode: 'readwrite' })) !== 'granted') throw new Error('Permissão de escrita negada.');
    }
    const w = await handle.createWritable();
    await w.write(blob);
    await w.close();
  }

  function download(blob, name) {
    const a = document.createElement('a');
    a.href = URL.createObjectURL(blob);
    a.download = name;
    document.body.appendChild(a);
    a.click();
    a.remove();
    setTimeout(() => URL.revokeObjectURL(a.href), 10000);
  }

  function afterSave(name, format, handle) {
    state.fileName = name;
    state.format = format;
    state.handle = handle;
    setDirty(false);
    document.title = name + ' – Visualizador de Planilhas';
    updateBar();
    let msg = `Salvo: ${name}`;
    if (!state.noteShown && ['xls', 'ods'].includes(format)) {
      msg += ' (cores, bordas e fontes só são gravadas em .xlsx)';
      state.noteShown = true;
    }
    toast(msg);
  }

  async function save() {
    if (!cur()) return;
    if (!(state.handle && OVERWRITABLE.includes(state.format))) return saveAs();
    try {
      const blob = buildBlob(state.format);
      if (!blob) return;
      await writeHandle(state.handle, blob);
      afterSave(state.fileName, state.format, state.handle);
    } catch (err) {
      console.error(err);
      toast('Erro ao salvar: ' + err.message, true);
    }
  }

  async function saveAs() {
    if (!cur()) return;
    const base = state.fileName.replace(/\.[^.]+$/, '') || 'planilha';
    const suggestFmt = OVERWRITABLE.includes(state.format) ? state.format : 'xlsx';
    try {
      if (window.Native) {
        const path = await Native.saveAs(`${base}.${suggestFmt}`, suggestFmt);
        if (!path) return;
        const name = path.split(/[\\/]/).pop();
        const format = extOf(name);
        if (!OVERWRITABLE.includes(format)) return toast('Extensão não suportada. Use .xlsx, .xls, .ods, .csv ou .tsv.', true);
        const blob = buildBlob(format);
        if (!blob) return;
        await writeHandle({ path }, blob);
        return afterSave(name, format, { path });
      }
      if (window.showSaveFilePicker) {
        const types = ['xlsx', 'xls', 'ods', 'csv', 'tsv'].map((f) => ({ description: f.toUpperCase(), accept: { [MIME[f]]: ['.' + f] } }));
        types.sort((a, b) => (a.description === suggestFmt.toUpperCase() ? -1 : b.description === suggestFmt.toUpperCase() ? 1 : 0));
        const handle = await showSaveFilePicker({ suggestedName: `${base}.${suggestFmt}`, types });
        const format = extOf(handle.name);
        if (!OVERWRITABLE.includes(format)) throw new Error('Extensão não suportada. Use .xlsx, .xls, .ods, .csv ou .tsv.');
        const blob = buildBlob(format);
        if (!blob) return;
        await writeHandle(handle, blob);
        return afterSave(handle.name, format, handle);
      }
      const name = prompt('Nome do arquivo (.xlsx, .xls, .ods, .csv, .tsv):', `${base}.${suggestFmt}`);
      if (!name) return;
      const format = extOf(name);
      if (!OVERWRITABLE.includes(format)) return toast('Extensão não suportada.', true);
      const blob = buildBlob(format);
      if (!blob) return;
      download(blob, name);
      afterSave(name, format, null);
    } catch (err) {
      if (err.name === 'AbortError') return;
      console.error(err);
      toast('Erro ao salvar: ' + err.message, true);
    }
  }

  // ---------- gerador de dados ----------
  function generateData(type) {
    const def = DataGen.TYPES[type];
    if (!def) return;
    if (!cur()) loadSheets([IO.newSheet('Planilha1')], 'Nova planilha.xlsx', 'xlsx', null);
    if (state.editing) commitEditor(el.editor.value);
    const qty = Math.max(1, Math.min(2000, parseInt($('genQty').value, 10) || 1));
    $('genQty').value = qty;
    const opts = {
      mask: $('genMask').checked, gender: $('genGender').value, brand: $('genBrand').value,
      size: parseInt($('genSize').value, 10) || 5, start: $('genLoremStart').checked,
    };
    const b = bounds();
    const ncols = def.cols.length;
    const range = b.r2 > b.r1 || b.c2 > b.c1;
    const header = $('genHeader').checked;
    let rows;
    let cols;
    if (ncols === 1) {
      cols = b.c2 - b.c1 + 1;
      rows = range ? b.r2 - b.r1 + 1 : qty;
    } else {
      cols = ncols;
      rows = b.r2 > b.r1 ? b.r2 - b.r1 + 1 : qty;
    }
    rows = Math.min(rows, 2000);
    const list = [];
    const sh = cur();
    // os dados gerados mantêm o formato da célula que estavam substituindo
    const text = (r, c, v) => {
      const prev = IO.getCell(sh, r, c);
      const cell = { t: 's', v };
      if (prev && prev.st) cell.st = prev.st;
      list.push({ r, c, cell });
    };
    let r = b.r1;
    if (header) for (let j = 0; j < cols; j++) text(r, b.c1 + j, def.cols[ncols === 1 ? 0 : j]);
    if (header) r++;
    for (let i = 0; i < rows; i++, r++) {
      if (ncols > 1) {
        DataGen.generate(type, { ...opts, index: i }).forEach((v, j) => text(r, b.c1 + j, v));
      } else {
        for (let j = 0; j < cols; j++) text(r, b.c1 + j, DataGen.generate(type, { ...opts, index: i * cols + j })[0]);
      }
    }
    const need = new Map();
    list.forEach(({ c, cell }) => need.set(c, Math.max(need.get(c) || 0, cell.v.length)));
    need.forEach((len, c) => {
      const w = Math.min(320, len * 7.5 + 16);
      if (colW(sh, c) < w) sh.widths[c] = Math.round(w);
    });
    editCells(list);
    const last = r - 1;
    state.sel = { r: b.r1, c: b.c1, r2: last, c2: b.c1 + cols - 1 };
    ensureVisible(b.r1, b.c1);
    render();
    updateBar();
    toast(`${rows} ${def.label} gerado(s).`);
  }

  $('genbar').addEventListener('click', (e) => {
    const btn = e.target.closest('button[data-gen]');
    if (!btn) return;
    generateData(btn.dataset.gen);
    el.body.focus();
  });

  $('ribbonTabs').addEventListener('click', (e) => {
    const tab = e.target.closest('.rtab');
    if (!tab) return;
    document.querySelectorAll('.rtab').forEach((t) => t.classList.toggle('active', t === tab));
    document.querySelectorAll('.panel').forEach((p) => (p.hidden = p.dataset.panel !== tab.dataset.tab));
  });
  new ResizeObserver(scheduleRender).observe(el.body);

  // ---------- toolbar ----------
  $('btnOpen').onclick = openDialog;
  $('btnSave').onclick = save;
  $('btnSaveAs').onclick = saveAs;
  $('btnUndo').onclick = () => undoRedo(state.undo, state.redo);
  $('btnRedo').onclick = () => undoRedo(state.redo, state.undo);
  $('btnAddRow').onclick = insertRows;
  $('btnAddCol').onclick = insertCols;
  $('btnDelRow').onclick = deleteRows;
  $('btnDelCol').onclick = deleteCols;

  try {
    el.fillMode.value = localStorage.getItem('fillMode') === 'series' ? 'series' : 'copy';
  } catch (e) {
    /* localStorage indisponível */
  }
  el.fillMode.addEventListener('change', () => {
    try {
      localStorage.setItem('fillMode', el.fillMode.value);
    } catch (e) {
      /* ignora */
    }
    el.body.focus();
  });

  // ---------- tema claro/escuro ----------
  const themeToggle = $('themeToggle');
  function applyTheme(theme, persist) {
    document.documentElement.setAttribute('data-theme', theme);
    themeToggle.checked = theme === 'dark';
    $('themeLabel').textContent = theme === 'dark' ? '🌙 Modo escuro' : '☀️ Modo claro';
    if (persist) {
      try {
        localStorage.setItem('theme', theme);
      } catch (e) {
        /* localStorage indisponível */
      }
    }
  }
  applyTheme(document.documentElement.getAttribute('data-theme') === 'dark' ? 'dark' : 'light', false);
  themeToggle.addEventListener('change', () => applyTheme(themeToggle.checked ? 'dark' : 'light', true));
  // sem escolha salva, acompanha o tema do sistema
  matchMedia('(prefers-color-scheme: dark)').addEventListener('change', (e) => {
    let saved = null;
    try {
      saved = localStorage.getItem('theme');
    } catch (err) {
      /* ignora */
    }
    if (!saved) applyTheme(e.matches ? 'dark' : 'light', false);
  });

  window.addEventListener('beforeunload', (e) => {
    if (state.dirty) e.preventDefault();
  });

  // versão no navegador: avisa o servidor local que a página continua aberta (ele se encerra sozinho sem isso)
  if (!window.Native && location.protocol === 'http:') {
    const ping = () => fetch('/ping', { cache: 'no-store' }).catch(() => {});
    ping();
    setInterval(ping, 20000);
  }

  // executável: arquivo aberto por duplo clique / "Abrir com" / linha de comando
  if (window.Native) {
    Native.onOpen(async (p) => {
      try {
        const r = await Native.read(p);
        openFile(new File([r.data], r.name), { path: p });
      } catch (e) {
        toast('Não foi possível abrir: ' + e.message, true);
      }
    });
  }

  // ---------- área de transferência (botões da barra) ----------
  async function pasteButton() {
    if (!cur()) return;
    let text = null;
    if (navigator.clipboard && navigator.clipboard.readText) {
      try {
        text = await navigator.clipboard.readText();
      } catch (err) {
        /* sem permissão: usa a cópia interna, se houver */
      }
    }
    if (text && state.clip && norm(text) !== norm(state.clip.text)) pasteText(text); // copiado depois, em outro programa
    else if (state.clip) pasteInternal('all');
    else if (text) pasteText(text);
    else toast('Nada para colar. Copie algo (Ctrl+C) ou permita o acesso à área de transferência.', true);
    el.body.focus();
  }
  const copyButton = (cut) => () => {
    const text = doCopy(cut);
    if (text !== null && navigator.clipboard) navigator.clipboard.writeText(text).catch(() => {});
    el.body.focus();
  };
  $('btnCopy').onclick = copyButton(false);
  $('btnCut').onclick = copyButton(true);
  $('btnPaste').onclick = pasteButton;
  $('pasteSpecial').onchange = (e) => {
    const mode = e.target.value;
    e.target.value = '';
    if (!mode || !cur()) return;
    if (!state.clip) return toast('Copie algo (Ctrl+C) antes de usar Colar especial.', true);
    pasteInternal(mode);
    el.body.focus();
  };

  // API usada pelos módulos format.js e tools.js
  window.App = {
    state, el, IO, hooks: {}, ROW_H, PX,
    cur, bounds, allRects, inRects, esc, addr, clone, toast, setDirty,
    select, render, updateBar, ensureVisible, editCells, afterChange, startEdit,
    relayout: () => {
      layout();
      render();
    },
    refresh,
    autofitRow, autofitCol, rowH, colW,
    colX: () => colX, rowY: () => rowY, dispRows: () => dispRows, dispCols: () => dispCols,
  };

  updateBar();
})();
