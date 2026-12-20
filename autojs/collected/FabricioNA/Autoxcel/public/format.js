// Aba "Formatar": fonte, tamanho, negrito/itálico/sublinhado/tachado, cores, alinhamento, formato numérico, bordas e linhas/colunas.
(() => {
  const A = window.App;
  const { state, IO } = A;
  const $ = (id) => document.getElementById(id);
  const cur = A.cur;

  // célula vazia sem formato não precisa existir
  const tidy = (c) => (c && c.t === 'z' && !c.st && c.z === undefined ? undefined : c);
  const MAX_CELLS = 250000;

  // Aplica fn(célula anterior, r, c) a todas as células das áreas selecionadas (uma única ação de desfazer)
  function applyCells(fn) {
    const sh = cur();
    if (!sh) return;
    const list = [];
    let n = 0;
    for (const b of A.allRects()) {
      for (let r = b.r1; r <= b.r2; r++) {
        for (let c = b.c1; c <= b.c2; c++) {
          if (++n > MAX_CELLS) return A.toast('Seleção grande demais para formatar de uma vez.', true);
          list.push({ r, c, cell: tidy(fn(IO.getCell(sh, r, c), r, c)) });
        }
      }
    }
    A.editCells(list);
  }
  // patch: objeto parcial do estilo (valor undefined remove a propriedade) ou função (célula, r, c) -> patch
  const applyStyle = (patch) => applyCells((prev, r, c) => IO.withStyle(prev, typeof patch === 'function' ? patch(prev, r, c) : patch));

  const active = () => {
    const sh = cur();
    return sh ? IO.getCell(sh, state.sel.r, state.sel.c) : undefined;
  };
  const activeStyle = () => (active() && active().st) || {};

  // ---------- fonte ----------
  function toggle(key) {
    const on = !activeStyle()[key];
    applyStyle({ [key]: on ? true : undefined });
  }
  $('fmtBold').onclick = () => toggle('b');
  $('fmtItalic').onclick = () => toggle('i');
  $('fmtUnder').onclick = () => toggle('u');
  $('fmtStrike').onclick = () => toggle('s');
  $('fmtFont').onchange = (e) => {
    applyStyle({ fn: e.target.value || undefined });
    A.el.body.focus();
  };
  $('fmtSize').onchange = (e) => {
    applyStyle({ sz: e.target.value ? +e.target.value : undefined });
    A.el.body.focus();
  };

  // Cores: o seletor só aplica ao fechar ("change"), para não gerar dezenas de ações de desfazer
  function colorInput(id, swatchId, key) {
    $(id).addEventListener('change', (e) => {
      $(swatchId).style.setProperty('--sw', e.target.value);
      applyStyle({ [key]: e.target.value });
      A.el.body.focus();
    });
  }
  colorInput('fmtFontColor', 'swFont', 'fc');
  colorInput('fmtFillColor', 'swFill', 'bg');
  $('fmtNoFill').onclick = () => applyStyle({ bg: undefined });

  // ---------- alinhamento ----------
  function align(key, value) {
    const on = activeStyle()[key] !== value;
    applyStyle({ [key]: on ? value : undefined });
  }
  $('fmtLeft').onclick = () => align('ha', 'left');
  $('fmtCenter').onclick = () => align('ha', 'center');
  $('fmtRight').onclick = () => align('ha', 'right');
  $('fmtTop').onclick = () => align('va', 'top');
  $('fmtMiddle').onclick = () => align('va', 'center');
  $('fmtBottom').onclick = () => align('va', 'bottom');
  $('fmtWrap').onclick = () => toggle('wr');

  // ---------- número ----------
  function setNumberFormat(z) {
    applyCells((prev) => {
      const base = prev ? { ...prev } : { t: 'z' };
      if (!z || z === 'General') delete base.z;
      else base.z = z;
      delete base.w; // texto formatado em cache do arquivo ficaria desatualizado
      return base;
    });
  }
  $('fmtNumber').onchange = (e) => {
    const z = e.target.value;
    e.target.value = '';
    if (z) setNumberFormat(z);
    A.el.body.focus();
  };

  // +,0 / −,0: altera as casas decimais do formato de cada célula
  function changeDecimals(cell, inc) {
    const z = cell && cell.z && cell.z !== 'General' ? cell.z : null;
    if (z && IO.isDateFmt(z)) return z;
    if (!z) {
      const dec = cell && typeof cell.v === 'number' ? (String(cell.v).split('.')[1] || '').length : 0;
      const n = Math.max(0, dec + (inc ? 1 : -1));
      return n ? '0.' + '0'.repeat(n) : '0';
    }
    const m = /\.(0+)/.exec(z);
    if (m) return z.replace(m[0], inc ? '.' + m[1] + '0' : m[1].length > 1 ? '.' + m[1].slice(1) : '');
    if (!inc) return z;
    const i = z.lastIndexOf('0');
    return i < 0 ? '0.0' : z.slice(0, i + 1) + '.0' + z.slice(i + 1);
  }
  const decimals = (inc) => () =>
    applyCells((prev) => {
      if (!prev || prev.t === 'z' || typeof prev.v !== 'number') return prev;
      const out = { ...prev, z: changeDecimals(prev, inc) };
      delete out.w;
      return out;
    });
  $('fmtDecInc').onclick = decimals(true);
  $('fmtDecDec').onclick = decimals(false);

  // ---------- bordas ----------
  $('fmtBorderColor').addEventListener('change', (e) => $('swBorder').style.setProperty('--sw', e.target.value));
  $('fmtBorder').onchange = (e) => {
    const mode = e.target.value;
    e.target.value = '';
    if (!mode) return;
    const line = { s: $('fmtBorderStyle').value, c: $('fmtBorderColor').value };
    // lados a aplicar em cada célula, conforme a posição dela dentro da área selecionada
    const edges = new Map();
    for (const b of A.allRects()) {
      for (let r = b.r1; r <= b.r2; r++) {
        for (let c = b.c1; c <= b.c2; c++) {
          const sides = {};
          const top = r === b.r1;
          const bottom = r === b.r2;
          const left = c === b.c1;
          const right = c === b.c2;
          if (mode === 'all') Object.assign(sides, { t: line, b: line, l: line, r: line });
          if (mode === 'outer' || mode === 'top') if (top) sides.t = line;
          if (mode === 'outer' || mode === 'bottom') if (bottom) sides.b = line;
          if (mode === 'outer' || mode === 'left') if (left) sides.l = line;
          if (mode === 'outer' || mode === 'right') if (right) sides.r = line;
          edges.set(r + ':' + c, sides);
        }
      }
    }
    applyStyle((prev, r, c) => {
      if (mode === 'none') return { bd: undefined };
      const sides = edges.get(r + ':' + c) || {};
      return Object.keys(sides).length ? { bd: { ...((prev && prev.st && prev.st.bd) || {}), ...sides } } : {};
    });
    A.el.body.focus();
  };

  // ---------- limpar formatação ----------
  $('fmtClear').onclick = () =>
    applyCells((prev) => {
      if (!prev) return prev;
      const out = { ...prev };
      delete out.st;
      delete out.z;
      delete out.w;
      return out;
    });

  // ---------- linhas e colunas ----------
  function touchLayout() {
    A.setDirty(true);
    A.relayout();
    A.updateBar();
  }
  const selectedRows = () => [...new Set(A.allRects().flatMap((b) => Array.from({ length: b.r2 - b.r1 + 1 }, (_, i) => b.r1 + i)))];
  const selectedCols = () => [...new Set(A.allRects().flatMap((b) => Array.from({ length: b.c2 - b.c1 + 1 }, (_, i) => b.c1 + i)))];

  $('fmtFitCol').onclick = () => {
    const sh = cur();
    if (!sh) return;
    selectedCols().forEach((c) => A.autofitCol(sh, c));
    touchLayout();
  };
  $('fmtFitRow').onclick = () => {
    const sh = cur();
    if (!sh) return;
    selectedRows().forEach((r) => {
      sh.manualH[r] = false;
      A.autofitRow(sh, r);
    });
    touchLayout();
  };
  function hide(kind, on) {
    const sh = cur();
    if (!sh) return;
    const rows = kind === 'row';
    const idx = rows ? selectedRows() : selectedCols();
    const flags = rows ? sh.hidR : sh.hidC;
    const total = rows ? A.dispRows() : A.dispCols();
    if (on && idx.length >= total) return A.toast('Não é possível ocultar tudo.', true);
    let changed = 0;
    for (const i of idx) {
      if (on && !flags[i]) {
        flags[i] = 'm';
        changed++;
      } else if (!on && flags[i] === 'm') {
        delete flags[i];
        changed++;
      }
    }
    if (!on && !changed) {
      // nenhuma oculta na seleção: reexibe todas as ocultas da planilha
      flags.forEach((v, i) => {
        if (v === 'm') {
          delete flags[i];
          changed++;
        }
      });
      if (!changed) return A.toast(rows ? 'Não há linhas ocultas.' : 'Não há colunas ocultas.');
    }
    if (on) {
      // a célula ativa não pode ficar em linha/coluna oculta
      const b = A.bounds();
      A.select(rows ? Math.min(A.dispRows() - 1, b.r2 + 1) : b.r1, rows ? b.c1 : Math.min(A.dispCols() - 1, b.c2 + 1));
    }
    touchLayout();
  }
  $('fmtHideRows').onclick = () => hide('row', true);
  $('fmtShowRows').onclick = () => hide('row', false);
  $('fmtHideCols').onclick = () => hide('col', true);
  $('fmtShowCols').onclick = () => hide('col', false);

  // ---------- estado dos botões conforme a célula ativa ----------
  function updateUi() {
    const st = activeStyle();
    const set = (id, on) => $(id).classList.toggle('on', !!on);
    set('fmtBold', st.b);
    set('fmtItalic', st.i);
    set('fmtUnder', st.u);
    set('fmtStrike', st.s);
    set('fmtWrap', st.wr);
    set('fmtLeft', st.ha === 'left');
    set('fmtCenter', st.ha === 'center');
    set('fmtRight', st.ha === 'right');
    set('fmtTop', st.va === 'top');
    set('fmtMiddle', st.va === 'center');
    set('fmtBottom', st.va === 'bottom');
    const font = $('fmtFont');
    font.value = st.fn && [...font.options].some((o) => o.value === st.fn || o.text === st.fn) ? st.fn : '';
    const size = $('fmtSize');
    size.value = st.sz && [...size.options].some((o) => o.value === String(st.sz)) ? String(st.sz) : '';
  }
  A.hooks.sel = updateUi;

  // atalhos: Ctrl+B / Ctrl+I / Ctrl+U
  document.addEventListener('keydown', (e) => {
    if (!(e.ctrlKey || e.metaKey) || e.altKey || e.shiftKey || !cur() || state.editing) return;
    if (e.target instanceof HTMLInputElement || e.target instanceof HTMLTextAreaElement || e.target instanceof HTMLSelectElement) return;
    const key = { b: 'b', i: 'i', u: 'u' }[e.key.toLowerCase()];
    if (!key) return;
    e.preventDefault();
    toggle(key);
  });
})();
