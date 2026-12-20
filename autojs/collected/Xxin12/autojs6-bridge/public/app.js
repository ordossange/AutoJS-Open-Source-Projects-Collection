'use strict';

const state = { devices: [], scriptsDir: '', selected: null };

const $ = (id) => document.getElementById(id);

function esc(s) {
  return String(s == null ? '' : s).replace(/[&<>"']/g, (c) =>
    ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
}

async function api(path, opts) {
  const res = await fetch(path, opts);
  return res.json();
}

// ---------------- 设备 ----------------
async function loadDevices() {
  try {
    const d = await api('/api/devices');
    state.devices = d.devices || [];
    renderDevices();
    updateConn();
  } catch (e) {}
}

function renderDevices() {
  const ul = $('deviceList');
  ul.innerHTML = '';
  if (state.devices.length === 0) {
    ul.innerHTML = '<li class="empty">暂无设备。请在手机 AutoJs6 → 客户端模式 连接 电脑IP:6347</li>';
  } else {
    for (const d of state.devices) {
      const li = document.createElement('li');
      li.className = 'device online';
      li.innerHTML = '<span class="dot"></span><div>' +
        '<div class="dname">' + esc(d.name) + '</div>' +
        '<div class="dmeta">' + esc(d.version || '') + ' · ' + esc(d.id || '') + '</div></div>';
      ul.appendChild(li);
    }
  }
  $('devCount').textContent = state.devices.length;
  populateLogDevices();
}

function populateLogDevices() {
  const sel = $('logDevice');
  const cur = sel.value;
  sel.innerHTML = '<option value="">全部</option>';
  for (const d of state.devices) {
    const o = document.createElement('option');
    o.value = d.name; o.textContent = d.name;
    sel.appendChild(o);
  }
  sel.value = cur;
}

function updateConn() {
  const el = $('connStat');
  if (state.devices.length) { el.textContent = '已连接'; el.className = 'on'; }
  else { el.textContent = '未连接'; el.className = 'off'; }
}

// ---------------- 脚本 ----------------
async function loadScripts(rel) {
  state.scriptsDir = rel || '';
  const d = await api('/api/scripts?path=' + encodeURIComponent(state.scriptsDir));
  if (!d.ok) { alert(d.error); return; }
  $('rootPath').textContent = d.root;
  renderBreadcrumb(d.current);
  const ul = $('scriptList');
  ul.innerHTML = '';
  if (!d.items || d.items.length === 0) {
    ul.innerHTML = '<li class="empty">该目录无 .js 文件或子目录</li>';
    return;
  }
  if (d.current) {
    const up = document.createElement('li');
    up.className = 'dir';
    up.textContent = '📁 ..';
    const parent = d.current.split('/').slice(0, -1).join('/');
    up.onclick = () => loadScripts(parent);
    ul.appendChild(up);
  }
  for (const it of d.items) {
    const li = document.createElement('li');
    li.className = 'script-item ' + (it.type === 'dir' ? 'dir' : 'file');
    li.textContent = (it.type === 'dir' ? '📁 ' : '📄 ') + it.name;
    li.dataset.rel = it.rel;
    li.onclick = () => {
      if (it.type === 'dir') loadScripts(it.rel);
      else selectScript(it.rel, li);
    };
    ul.appendChild(li);
  }
}

function renderBreadcrumb(cur) {
  const bc = $('breadcrumb');
  bc.innerHTML = '';
  const parts = (cur || '').split('/').filter(Boolean);
  const mk = (label, rel) => {
    const s = document.createElement('span');
    s.className = 'crumb';
    s.textContent = label;
    s.onclick = () => loadScripts(rel);
    bc.appendChild(s);
  };
  mk('根目录', '');
  let acc = '';
  for (const p of parts) {
    acc = acc ? acc + '/' + p : p;
    bc.appendChild(document.createTextNode(' / '));
    mk(p, acc);
  }
}

function selectScript(rel, li) {
  state.selected = rel;
  document.querySelectorAll('.script-item.file').forEach((e) => e.classList.remove('selected'));
  li.classList.add('selected');
  $('runBtn').disabled = false;
}

async function runSelected() {
  if (!state.selected) return;
  $('runBtn').disabled = true;
  try {
    const r = await api('/api/run', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ file: state.selected })
    });
    addLogLocal('[操作] ' + (r.ok
      ? ('已下发 ' + state.selected + ' 到 ' + r.sent + ' 台设备')
      : ('失败: ' + r.error)));
  } catch (e) {
    addLogLocal('[操作] 请求失败 ' + e.message);
  } finally {
    $('runBtn').disabled = false;
  }
}

async function stopAll() {
  try {
    await api('/api/stop', { method: 'POST' });
    addLogLocal('[操作] 已发送停止指令');
  } catch (e) {}
}

// ---------------- 日志 ----------------
function addLogLocal(text) {
  appendLogLine({ ts: Date.now(), device: 'local', log: text });
}

function appendLogLine(e) {
  const filter = $('logDevice').value;
  if (filter && e.device !== filter) return;
  const div = document.createElement('div');
  const t = new Date(e.ts).toLocaleTimeString('zh-CN', { hour12: false });
  div.className = 'log-line';
  div.innerHTML = '<span class="lt">' + t + '</span> <span class="ld">[' + esc(e.device) + ']</span> ' + esc(e.log);
  const view = $('logView');
  view.appendChild(div);
  while (view.childElementCount > 1000) view.removeChild(view.firstChild);
  view.scrollTop = view.scrollHeight;
}

function connectSSE() {
  const es = new EventSource('/api/logs/stream');
  es.onmessage = (ev) => {
    try { appendLogLine(JSON.parse(ev.data)); } catch (e) {}
  };
  es.onerror = () => { /* 浏览器会自动重连 */ };
}

async function loadRecentLogs() {
  try {
    const d = await api('/api/logs?n=200');
    $('logView').innerHTML = '';
    for (const e of (d.logs || [])) appendLogLine(e);
  } catch (e) {}
}

// ---------------- 事件绑定 ----------------
$('refreshDev').onclick = loadDevices;
$('runBtn').onclick = runSelected;
$('stopBtn').onclick = stopAll;
$('clearLog').onclick = () => { $('logView').innerHTML = ''; };
$('downloadLog').onclick = () => {
  const blob = new Blob([$('logView').innerText], { type: 'text/plain' });
  const a = document.createElement('a');
  a.href = URL.createObjectURL(blob);
  a.download = 'autojs-bridge-logs.txt';
  a.click();
};
$('logDevice').onchange = () => { $('logView').innerHTML = ''; loadRecentLogs(); };

// ---------------- 初始化 ----------------
loadDevices();
loadScripts('');
loadRecentLogs();
connectSSE();
setInterval(loadDevices, 3000);
