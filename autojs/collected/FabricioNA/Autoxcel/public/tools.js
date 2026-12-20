// Aba "Dados": ordenar, filtrar, localizar e substituir, congelar painéis.
(() => {
  const A = window.App;
  const { state, IO } = A;
  const $ = (id) => document.getElementById(id);
  const cur = A.cur;
  const esc = A.esc;

  // ---------- área de dados ao redor da célula ativa (como Ctrl+*) ----------
  function dataRegion(sh) {
    const b = A.bounds();
    if ((b.r2 - b.r1 + 1) * (b.c2 - b.c1 + 1) > 1) return b; // seleção explícita
    let { r1, r2, c1, c2 } = b;
    const has = (r, c) => r >= 0 && c >= 0 && IO.hasContent(IO.getCell(sh, r, c));
    const rowHas = (r, a, z) => {
      for (let c = Math.max(0, a); c <= z; c++) if (has(r, c)) return true;
      return false;
    };
    const colHas = (c, a, z) => {
      for (let r = Math.max(0, a); r <= z; r++) if (has(r, c)) return true;
      return false;
    };
    if (!has(r1, c1)) return b;
    for (let changed = true; changed; ) {
      changed = false;
      if (r1 > 0 && rowHas(r1 - 1, c1 - 1, c2 + 1)) (r1--, (changed = true));
      if (r2 + 1 < sh.nrows && rowHas(r2 + 1, c1 - 1, c2 + 1)) (r2++, (changed = true));
      if (c1 > 0 && colHas(c1 - 1, r1 - 1, r2 + 1)) (c1--, (changed = true));
      if (c2 + 1 < sh.ncols && colHas(c2 + 1, r1 - 1, r2 + 1)) (c2++, (changed = true));
    }
    return { r1, r2, c1, c2 };
  }

  // ---------- ordenar ----------
  const typeRank = (cell) => (cell.t === 'n' ? 0 : cell.t === 'b' ? 2 : cell.t === 'e' ? 3 : 1);
  const isBlank = (cell) => !cell || cell.v === undefined || cell.v === '';

  // Ordena as linhas da região pela coluna keyCol. Vazios ficam sempre no fim.
  function sortBy(keyCol, dir) {
    const sh = cur();
    if (!sh) return;
    const reg = dataRegion(sh);
    const key = Math.min(Math.max(keyCol, reg.c1), reg.c2);
    const header = $('sortHeader').checked && reg.r2 > reg.r1 ? 1 : 0;
    const r0 = reg.r1 + header;
    const n = reg.r2 - r0 + 1;
    if (n < 2) return A.toast('Há menos de duas linhas para ordenar.', true);
    const rows = Array.from({ length: n }, (_, i) => {
      const r = r0 + i;
      return { r, k: IO.getCell(sh, r, key), cells: Array.from({ length: reg.c2 - reg.c1 + 1 }, (_, j) => A.clone(IO.getCell(sh, r, reg.c1 + j))) };
    });
    rows.sort((x, y) => {
      const bx = isBlank(x.k);
      const by = isBlank(y.k);
      if (bx || by) return bx === by ? 0 : bx ? 1 : -1;
      const tx = typeRank(x.k);
      const ty = typeRank(y.k);
      let c;
      if (tx !== ty) c = tx - ty;
      else if (tx === 0) c = x.k.v - y.k.v;
      else if (tx === 2) c = (x.k.v ? 1 : 0) - (y.k.v ? 1 : 0);
      else c = String(x.k.v).localeCompare(String(y.k.v), 'pt-BR', { sensitivity: 'base', numeric: true });
      return dir * c;
    });
    const list = [];
    rows.forEach((row, i) => {
      const dest = r0 + i;
      row.cells.forEach((cell, j) => {
        if (cell && cell.f !== undefined) {
          cell.f = FormulaEngine.translateFormula(cell.f, dest - row.r, 0); // referências relativas acompanham a linha
          delete cell.w;
        }
        list.push({ r: dest, c: reg.c1 + j, cell });
      });
    });
    A.editCells(list);
    if (sh.filter) applyFilter(sh);
    A.toast(`${n} linhas ordenadas por ${A.addr(0, key).replace(/\d+/, '')} (${dir > 0 ? 'A→Z' : 'Z→A'}).`);
  }
  $('sortAsc').onclick = () => sortBy(state.sel.c, 1);
  $('sortDesc').onclick = () => sortBy(state.sel.c, -1);

  // ---------- filtro ----------
  function applyFilter(sh) {
    const f = sh.filter;
    if (!f) return;
    const allowed = {};
    for (const c of Object.keys(f.crit || {})) allowed[c] = new Set(f.crit[c]);
    for (let r = f.r0 + 1; r <= f.r2; r++) {
      let show = true;
      for (const c of Object.keys(allowed)) if (!allowed[c].has(IO.displayText(IO.getCell(sh, r, +c)))) show = false;
      if (!show) sh.hidR[r] = sh.hidR[r] || 'f';
      else if (sh.hidR[r] === 'f') delete sh.hidR[r];
    }
    A.setDirty(true);
    A.relayout();
  }

  function removeFilter(sh) {
    if (!sh.filter) return;
    sh.filter.crit = {};
    applyFilter(sh);
    sh.filter = null;
    A.relayout();
  }

  $('btnFilter').onclick = () => {
    const sh = cur();
    if (!sh) return;
    if (sh.filter) removeFilter(sh);
    else {
      const reg = dataRegion(sh);
      sh.filter = { r0: reg.r1, c1: reg.c1, c2: reg.c2, r2: reg.r2, crit: {} };
      A.setDirty(true);
      A.relayout();
    }
    syncUi();
  };
  $('btnFilterClear').onclick = () => {
    const sh = cur();
    if (!sh || !sh.filter) return;
    sh.filter.crit = {};
    applyFilter(sh);
  };

  // Menu da seta do filtro: ordenar, pesquisar e marcar valores
  const menu = $('filterMenu');
  function closeMenu() {
    menu.hidden = true;
  }
  A.hooks.filterButton = (c, rect) => {
    const sh = cur();
    const f = sh && sh.filter;
    if (!f) return;
    const counts = new Map();
    for (let r = f.r0 + 1; r <= f.r2; r++) {
      const t = IO.displayText(IO.getCell(sh, r, c));
      counts.set(t, (counts.get(t) || 0) + 1);
    }
    const values = [...counts.keys()].sort((a, b) => a.localeCompare(b, 'pt-BR', { numeric: true, sensitivity: 'base' }));
    const current = f.crit[c] ? new Set(f.crit[c]) : null;
    const shown = values.slice(0, 1000);
    menu.innerHTML =
      `<div class="fm-row"><button data-act="asc" style="flex:1">↑ A→Z</button><button data-act="desc" style="flex:1">↓ Z→A</button></div>` +
      `<input type="search" id="fmSearch" placeholder="Pesquisar…" />` +
      `<div class="fm-list"><label><input type="checkbox" id="fmAll" /> (Selecionar tudo)</label>` +
      shown.map((v, i) => `<label><input type="checkbox" class="fmv" data-i="${i}" ${!current || current.has(v) ? 'checked' : ''} /> ${v === '' ? '(Vazias)' : esc(v)}</label>`).join('') +
      `</div>${values.length > shown.length ? `<div class="fd-info">Mostrando 1000 de ${values.length} valores.</div>` : ''}` +
      `<div class="fm-btns"><button data-act="clear">Limpar</button><button data-act="ok">OK</button></div>`;
    menu.style.left = Math.min(rect.left, window.innerWidth - 270) + 'px';
    menu.style.top = rect.bottom + 4 + 'px';
    menu.hidden = false;
    const boxes = () => [...menu.querySelectorAll('.fmv')];
    const syncAll = () => ($('fmAll').checked = boxes().every((b) => b.checked));
    syncAll();
    $('fmAll').onchange = (e) => boxes().forEach((b) => !b.closest('label').hidden && (b.checked = e.target.checked));
    menu.querySelectorAll('.fmv').forEach((b) => (b.onchange = syncAll));
    $('fmSearch').oninput = (e) => {
      const q = e.target.value.toLowerCase();
      boxes().forEach((b) => (b.closest('label').hidden = !!q && !shown[+b.dataset.i].toLowerCase().includes(q)));
    };
    menu.onclick = (ev) => {
      const act = ev.target.dataset && ev.target.dataset.act;
      if (!act) return;
      if (act === 'asc' || act === 'desc') {
        closeMenu();
        // ordena os dados do filtro por esta coluna
        A.select(f.r0 + 1, c);
        const hdr = $('sortHeader').checked;
        $('sortHeader').checked = true;
        sortBy(c, act === 'asc' ? 1 : -1);
        $('sortHeader').checked = hdr;
        return;
      }
      if (act === 'clear') delete f.crit[c];
      else {
        const checked = boxes().filter((b) => b.checked).map((b) => shown[+b.dataset.i]);
        if (checked.length === shown.length && shown.length === values.length) delete f.crit[c];
        else f.crit[c] = checked;
      }
      closeMenu();
      applyFilter(sh);
    };
    setTimeout(() => $('fmSearch').focus(), 0);
  };
  document.addEventListener('mousedown', (e) => {
    if (!menu.hidden && !menu.contains(e.target) && !(e.target.classList && e.target.classList.contains('fbtn'))) closeMenu();
  });

  // ---------- congelar painéis ----------
  $('freezeMode').onchange = (e) => {
    const sh = cur();
    if (!sh) return;
    const mode = e.target.value;
    if (mode === 'none') sh.freeze = null;
    else if (mode === 'row') sh.freeze = { rows: 1, cols: 0 };
    else if (mode === 'col') sh.freeze = { rows: 0, cols: 1 };
    else {
      const rows = state.sel.r;
      const cols = state.sel.c;
      if (!rows && !cols) {
        e.target.value = 'none';
        return A.toast('Selecione uma célula abaixo e à direita do que deve ficar fixo.', true);
      }
      sh.freeze = { rows, cols };
    }
    A.el.body.scrollTo(0, 0);
    A.relayout();
  };

  // ---------- localizar e substituir ----------
  const dlg = $('findDlg');
  const textOf = (cell, formulas) => {
    if (!cell) return '';
    if (formulas && cell.f !== undefined) return '=' + cell.f;
    if (cell.t === 'n' && cell.f === undefined && cell.v !== undefined) return String(Number(cell.v.toPrecision(15))); // valor bruto
    return IO.displayText(cell);
  };
  function matcher() {
    const needle = $('fdFind').value;
    const cs = $('fdCase').checked;
    const whole = $('fdWhole').checked;
    if (!needle) return null;
    const n = cs ? needle : needle.toLowerCase();
    return {
      test: (t) => {
        const x = cs ? t : t.toLowerCase();
        return whole ? x === n : x.includes(n);
      },
      replace: (t, by) => {
        if (whole) return by;
        return t.replace(new RegExp(needle.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), cs ? 'g' : 'gi'), () => by);
      },
    };
  }
  function allMatches(sh) {
    const m = matcher();
    const formulas = $('fdFormulas').checked;
    const out = [];
    if (!m) return out;
    sh.rows.forEach((row, r) => row && row.forEach((cell, c) => cell && cell.t !== 'z' && m.test(textOf(cell, formulas)) && out.push({ r, c })));
    return out;
  }
  function info(msg) {
    $('fdInfo').textContent = msg;
  }
  function findNext(dir) {
    const sh = cur();
    if (!sh) return;
    const list = allMatches(sh);
    if (!list.length) {
      info(matcher() ? 'Nenhum resultado.' : '');
      return false;
    }
    const pos = (r, c) => r * 20000 + c;
    const here = pos(state.sel.r, state.sel.c);
    const next = dir > 0 ? list.find((x) => pos(x.r, x.c) > here) || list[0] : [...list].reverse().find((x) => pos(x.r, x.c) < here) || list[list.length - 1];
    A.select(next.r, next.c);
    info(`${list.length} resultado(s) encontrado(s).`);
    return true;
  }

  function replacementFor(cell, formulas) {
    const m = matcher();
    const text = textOf(cell, formulas);
    if (!m || !m.test(text)) return undefined;
    if (cell.f !== undefined && !formulas) return undefined; // fórmulas só são alteradas no modo "dentro das fórmulas"
    return IO.parseInput(m.replace(text, $('fdRepl').value), cell);
  }
  function replaceHere() {
    const sh = cur();
    const cell = IO.getCell(sh, state.sel.r, state.sel.c);
    const formulas = $('fdFormulas').checked;
    const out = cell && cell.t !== 'z' ? replacementFor(cell, formulas) : undefined;
    if (out !== undefined) A.editCells([{ r: state.sel.r, c: state.sel.c, cell: out }]);
    return findNext(1);
  }
  function replaceAll() {
    const sh = cur();
    const formulas = $('fdFormulas').checked;
    const list = [];
    for (const { r, c } of allMatches(sh)) {
      const out = replacementFor(IO.getCell(sh, r, c), formulas);
      if (out !== undefined) list.push({ r, c, cell: out });
    }
    if (!list.length) return info('Nada para substituir.');
    A.editCells(list);
    info(`${list.length} substituição(ões) feita(s).`);
  }

  function openFind() {
    if (!cur()) return;
    dlg.hidden = false;
    const cell = IO.getCell(cur(), state.sel.r, state.sel.c);
    const t = cell && cell.t !== 'z' ? textOf(cell, false) : '';
    if (t && t.length < 80 && !t.includes('\n') && !$('fdFind').value) $('fdFind').value = t;
    $('fdFind').focus();
    $('fdFind').select();
  }
  $('btnFind').onclick = openFind;
  $('fdClose').onclick = () => {
    dlg.hidden = true;
    A.el.body.focus();
  };
  $('fdNext').onclick = () => findNext(1);
  $('fdPrev').onclick = () => findNext(-1);
  $('fdReplace').onclick = replaceHere;
  $('fdAll').onclick = replaceAll;
  $('fdFind').addEventListener('keydown', (e) => {
    if (e.key === 'Enter') {
      e.preventDefault();
      findNext(e.shiftKey ? -1 : 1);
    }
  });
  dlg.addEventListener('keydown', (e) => {
    if (e.key === 'Escape') $('fdClose').onclick();
  });
  document.addEventListener('keydown', (e) => {
    if ((e.ctrlKey || e.metaKey) && !e.altKey && ['f', 'h'].includes(e.key.toLowerCase()) && cur()) {
      e.preventDefault();
      openFind();
    }
  });

  // ---------- estado da interface ----------
  function syncUi() {
    const sh = cur();
    $('btnFilter').classList.toggle('on', !!(sh && sh.filter));
    const f = sh && sh.freeze;
    $('freezeMode').value = !f ? 'none' : f.rows === 1 && !f.cols ? 'row' : f.cols === 1 && !f.rows ? 'col' : 'sel';
  }
  const previous = A.hooks.sel;
  A.hooks.sel = () => {
    if (previous) previous();
    syncUi();
  };
})();
