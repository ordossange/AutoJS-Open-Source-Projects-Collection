import { SECTIONS, FIELDS, defaults, sanitize } from './params.js';
import { initGeometry, buildHolder, validate, derive } from './geometry.js';
import { toBinarySTL } from './stl.js';
import { Viewer } from './viewer.js';
import { getLang, setLang, t, tr, num } from './i18n.js';
import { autoParams } from './auto.js';

const STORAGE_KEY = 'pcb-holder-params-v1';

const $ = (sel) => document.querySelector(sel);
const form = $('#params');
const inputs = new Map(); // key -> <input>/<select>
const rows = new Map();   // key -> wiersz formularza
const labels = [];        // [element, { pl, en }] – teksty formularza do tłumaczenia

let params = loadStored();
let result = null;
let viewer = null;
let ready = false;
let currentView = 'iso';
let rebuildTimer = 0;

// Parametry, z których powstaje model: w trybie auto dobrane automatycznie.
const isAuto = () => params.mode === 'auto';
const effective = () => (isAuto() ? autoParams(params) : params);

// ---------- Formularz ----------

function buildForm() {
  for (const section of SECTIONS) {
    const details = document.createElement('details');
    details.open = !section.collapsed;
    const summary = document.createElement('summary');
    const title = document.createElement('span');
    labels.push([title, section.title]);
    summary.append(title);
    // Sekcja bez pól wejściowych znika w trybie auto.
    if (section.fields.every((f) => !f.input)) details.classList.add('auto-only');
    const body = document.createElement('div');
    body.className = 'fields';
    for (const f of section.fields) body.append(buildField(f));
    details.append(summary, body);
    form.append(details);
  }
}

function buildField(f) {
  const row = document.createElement('label');
  row.className = 'field';
  const name = document.createElement('span');
  name.className = 'name';
  labels.push([name, f.label]);

  let input;
  if (f.type === 'bool') {
    input = document.createElement('input');
    input.type = 'checkbox';
    input.className = 'switch';
    row.append(name, input);
  } else if (f.type === 'select') {
    input = document.createElement('select');
    for (const [value, text] of f.options) {
      const option = new Option('', value);
      input.add(option);
      labels.push([option, text]);
    }
    row.append(name, input);
  } else {
    input = document.createElement('input');
    input.type = 'number';
    input.step = f.step ?? 'any';
    if (f.min !== undefined) input.min = f.min;
    if (f.max !== undefined) input.max = f.max;
    const box = document.createElement('div');
    box.className = 'num';
    box.append(input);
    if (f.unit) {
      const unit = document.createElement('em');
      unit.textContent = f.unit;
      box.append(unit);
    }
    row.append(name, box);
  }

  if (f.hint) {
    const hint = document.createElement('small');
    hint.className = 'hint';
    labels.push([hint, f.hint]);
    row.append(hint);
  }

  input.addEventListener(f.type ? 'change' : 'input', onFormChange);
  inputs.set(f.key, input);
  rows.set(f.key, row);
  return row;
}

// W trybie auto pola dobierane automatycznie są zablokowane i pokazują dobrane wartości.
function writeForm() {
  const eff = effective();
  form.classList.toggle('is-auto', isAuto());
  for (const f of FIELDS) {
    const input = inputs.get(f.key);
    const locked = isAuto() && !f.input;
    input.disabled = locked;
    rows.get(f.key).classList.toggle('auto', locked);
    if (input === document.activeElement) continue; // nie przeszkadzamy w trakcie pisania
    if (f.type === 'bool') input.checked = eff[f.key];
    else input.value = eff[f.key];
    rows.get(f.key).classList.remove('invalid');
  }
  updateVisibility(eff);
}

function readForm() {
  const next = { ...params };
  for (const f of FIELDS) {
    const input = inputs.get(f.key);
    if (input.disabled) continue;
    if (f.type === 'bool') {
      next[f.key] = input.checked;
    } else if (f.type === 'select') {
      next[f.key] = input.value;
    } else {
      const v = input.valueAsNumber;
      const ok = Number.isFinite(v) && (f.min === undefined || v >= f.min) && (f.max === undefined || v <= f.max);
      rows.get(f.key).classList.toggle('invalid', !ok);
      if (ok) next[f.key] = v; // przy błędnej wartości zostaje poprzednia
    }
  }
  return next;
}

function updateVisibility(eff) {
  for (const f of FIELDS) {
    if (!f.showIf) continue;
    const visible = typeof f.showIf === 'function' ? f.showIf(eff) : eff[f.showIf];
    rows.get(f.key).hidden = !visible;
  }
}

function onFormChange() {
  const wasAuto = isAuto();
  params = readForm();
  // Tryb ręczny zaczyna od wartości dobranych automatycznie.
  if (wasAuto && !isAuto()) params = { ...autoParams(params), mode: 'manual' };
  writeForm();
  store();
  clearTimeout(rebuildTimer);
  rebuildTimer = setTimeout(rebuild, 120);
}

// ---------- Język ----------

function applyLanguage() {
  const lang = getLang();
  document.documentElement.lang = lang;
  document.title = t('app.title');
  for (const el of document.querySelectorAll('[data-i18n]')) el.textContent = t(el.dataset.i18n);
  for (const [el, text] of labels) el.textContent = tr(text);
  for (const btn of document.querySelectorAll('[data-lang]')) btn.classList.toggle('active', btn.dataset.lang === lang);
}

// ---------- Model ----------

// Przy błędzie zostaje poprzedni model, ale eksport jest blokowany.
function fail(errors, warnings) {
  showMessages(errors, warnings);
  $('#info').classList.add('stale');
  $('#btn-stl').disabled = true;
}

function rebuild() {
  const p = effective();
  const { errors, warnings } = validate(p);
  if (errors.length) return fail(errors, warnings);

  try {
    result = buildHolder(p);
  } catch (err) {
    console.error(err);
    return fail([['err.geometry', { status: err.message || String(err) }]], warnings);
  }

  if (result.parts > 1) warnings.push(['warn.parts', { n: result.parts }]);
  const first = viewer.model.children.length === 0;
  viewer.setModel(result);
  viewer.setPcb(p, result.derived, $('#show-pcb').checked);
  if (first) viewer.setView(currentView);

  showMessages([], warnings);
  showInfo(p);
  $('#info').classList.remove('stale');
  $('#btn-stl').disabled = false;
}

// errors / warnings: pary [klucz tłumaczenia, zmienne]
function showMessages(errors, warnings) {
  $('#messages').replaceChildren(
    ...errors.map(([key, vars]) => msg(t(key, vars), 'error')),
    ...warnings.map(([key, vars]) => msg(t(key, vars), 'warn')),
  );
}

function msg(text, kind) {
  const el = document.createElement('div');
  el.className = `msg ${kind}`;
  el.textContent = text;
  return el;
}

function showInfo(p) {
  const d = result.derived;
  const cm3 = result.volume / 1000;
  const items = [
    [t('info.size'), `${num(d.baseW)} × ${num(d.baseH)} × ${num(d.height)} mm`],
  ];
  if (p.rails) items.push([t('info.railGap'), `${num(d.railGap)} mm`]);
  items.push(
    [t('info.pocket'), d.round ? `⌀ ${num(d.pw)} × ${num(d.depth)} mm` : `${num(d.pw)} × ${num(d.ph)} × ${num(d.depth)} mm`],
  );
  if (d.hasHole) items.push([t('info.hole'), d.round ? `⌀ ${num(d.holeW)} mm` : `${num(d.holeW)} × ${num(d.holeH)} mm`]);
  items.push(
    [t('info.volume'), `${num(cm3)} cm³ (${t('info.mass', { g: cm3 * 1.24 })})`],
    [t('info.triangles'), num(result.triangles)],
  );
  $('#info').replaceChildren(...items.flatMap(([k, v]) => {
    const dt = document.createElement('dt');
    dt.textContent = k;
    const dd = document.createElement('dd');
    dd.textContent = v;
    return [dt, dd];
  }));
}

// ---------- Pliki ----------

function download(blob, filename) {
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = filename;
  a.click();
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}

function baseName() {
  const n = (v) => String(+v.toFixed(2));
  const size = params.pcbShape === 'round' ? `fi${n(params.pcbD)}` : `${n(params.pcbW)}x${n(params.pcbH)}`;
  return `${t('file.prefix')}_${size}x${n(params.pcbT)}mm`;
}

function exportStl() {
  if (!result) return;
  download(toBinarySTL(result.positions, result.indices, baseName()), `${baseName()}.stl`);
}

function saveJson() {
  const blob = new Blob([JSON.stringify(effective(), null, 2)], { type: 'application/json' });
  download(blob, `${baseName()}.json`);
}

async function loadJson(file) {
  try {
    params = sanitize(JSON.parse(await file.text()));
  } catch {
    showMessages([['err.badJson']], []);
    return;
  }
  writeForm();
  store();
  rebuild();
}

function loadStored() {
  try {
    return sanitize(JSON.parse(localStorage.getItem(STORAGE_KEY)));
  } catch {
    return defaults();
  }
}

function store() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(params));
  } catch { /* brak dostępu do localStorage – trudno */ }
}

// ---------- Start ----------

function wireUi() {
  $('#btn-stl').addEventListener('click', exportStl);
  $('#btn-save').addEventListener('click', saveJson);
  $('#btn-load').addEventListener('click', () => $('#file-input').click());
  $('#file-input').addEventListener('change', (e) => {
    const file = e.target.files[0];
    if (file) loadJson(file);
    e.target.value = '';
  });
  $('#btn-reset').addEventListener('click', () => {
    params = defaults();
    writeForm();
    store();
    rebuild();
  });

  for (const btn of document.querySelectorAll('[data-lang]')) {
    btn.addEventListener('click', () => {
      setLang(btn.dataset.lang);
      applyLanguage();
      writeForm(); // format liczb w polach zależy od języka
      if (ready) rebuild(); // odświeża komunikaty i podsumowanie
    });
  }

  for (const btn of document.querySelectorAll('[data-view]')) {
    btn.addEventListener('click', () => {
      currentView = btn.dataset.view;
      document.querySelectorAll('[data-view]').forEach((b) => b.classList.toggle('active', b === btn));
      viewer.setView(currentView);
    });
  }

  $('#show-pcb').addEventListener('change', (e) => {
    const p = effective();
    if (result) viewer.setPcb(p, derive(p), e.target.checked);
  });
}

async function main() {
  buildForm();
  writeForm();
  applyLanguage();
  wireUi();
  viewer = new Viewer($('#viewport'));

  try {
    await initGeometry();
  } catch (err) {
    console.error(err);
    const loading = $('#loading');
    loading.classList.add('failed');
    loading.dataset.i18n = 'loadFailed';
    loading.textContent = t('loadFailed');
    return;
  }
  ready = true;
  $('#loading').hidden = true;
  rebuild();
}

main();
