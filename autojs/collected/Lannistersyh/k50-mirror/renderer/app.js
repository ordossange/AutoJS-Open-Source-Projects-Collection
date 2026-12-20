/**
 * K50 Mirror Renderer Client
 * Handles WebSocket video frame decoding (createImageBitmap), mouse/touch/trackpad gestures,
 * keyboard shortcuts, Chinese IME bar, file drag-and-drop upload, and settings.
 */
(() => {
  const $ = (id) => document.getElementById(id);

  const canvas = $('phoneCanvas');
  const ctx = canvas.getContext('2d', { alpha: false });
  const phoneFrame = $('phoneFrame');
  const screenWrap = $('screenWrap');
  const touchRipple = $('touchRipple');
  const connectOverlay = $('connectOverlay');
  const dropOverlay = $('dropOverlay');

  const statusDot = $('statusDot');
  const deviceTitle = $('deviceTitle');
  const telemetryMeta = $('telemetryMeta');
  const discoveredList = $('discoveredList');
  const connectForm = $('connectForm');
  const inputHost = $('inputHost');
  const inputPort = $('inputPort');
  const inputPin = $('inputPin');

  const btnPin = $('btnPin');
  const btnQuality = $('btnQuality');
  const qualityLabel = $('qualityLabel');
  const btnConnPanel = $('btnConnPanel');
  const btnWakeLock = $('btnWakeLock');
  const wakeLockLabel = $('wakeLockLabel');

  const textBar = $('textBar');
  const imeInput = $('imeInput');
  const settingsModal = $('settingsModal');
  const phoneSetupUrl = $('phoneSetupUrl');
  const capsGrid = $('capsGrid');
  const toastEl = $('toast');

  const QUALITY_ORDER = ['smooth', 'hd', 'eco'];
  const QUALITY_NAMES = { smooth: '流畅', hd: '高清', eco: '极速' };

  let ws = null;
  let currentStatus = null;
  let currentConfig = {
    preset: 'smooth',
    alwaysOnTop: false,
    naturalScroll: true,
    showBezel: true,
    reverseListen: false,
  };
  let devW = 1440;
  let devH = 3200;
  let isLandscape = false;
  let isScreenOn = true;
  let decodingFrame = false;
  let pendingFrameBlob = null;
  let toastTimer = null;
  let lastToastPath = '';

  const electronApi = window.k50Electron || null;

  function showToast(msg, level = 'info', filePath = '') {
    lastToastPath = filePath || '';
    toastEl.textContent = msg;
    toastEl.style.borderColor =
      level === 'error' ? 'rgba(239,68,68,0.65)' : level === 'success' ? 'rgba(52,211,153,0.6)' : 'rgba(56,189,248,0.45)';
    toastEl.classList.remove('hidden');
    if (toastTimer) clearTimeout(toastTimer);
    toastTimer = setTimeout(() => toastEl.classList.add('hidden'), 3200);
  }

  toastEl.addEventListener('click', () => {
    if (lastToastPath && electronApi) {
      electronApi.revealFile(lastToastPath);
    }
    toastEl.classList.add('hidden');
  });

  function sendWs(obj) {
    if (ws && ws.readyState === WebSocket.OPEN) {
      ws.send(JSON.stringify(obj));
    }
  }

  function applyUiPrefs(cfg) {
    currentConfig = { ...currentConfig, ...cfg };
    if (cfg.lastHost && !inputHost.value) inputHost.value = cfg.lastHost;
    if (cfg.lastPort) inputPort.value = cfg.lastPort;
    if (cfg.lastPin && !inputPin.value) inputPin.value = cfg.lastPin;

    const preset = QUALITY_NAMES[currentConfig.preset] || '流畅';
    qualityLabel.textContent = preset;

    btnPin.classList.toggle('active', !!currentConfig.alwaysOnTop);
    phoneFrame.classList.toggle('with-bezel', currentConfig.showBezel !== false);

    $('chkNaturalScroll').checked = currentConfig.naturalScroll !== false;
    $('chkShowBezel').checked = currentConfig.showBezel !== false;
    $('chkReverseListen').checked = !!currentConfig.reverseListen;
  }

  function renderCaps(caps) {
    if (!caps) {
      capsGrid.innerHTML = '<span class="cap-badge">尚未连接设备</span>';
      return;
    }
    const items = [
      ['无障碍控制', caps.accessibility, true],
      ['截屏推流', caps.screenCapture, true],
      ['悬浮窗保活', caps.floaty, false],
      ['Shizuku 提权', caps.shizuku, false],
      ['Root 权限', caps.root, false],
      ['电池优化豁免', caps.batteryIgnored, false],
    ];
    capsGrid.innerHTML = items
      .map(([label, ok, req]) => {
        const cls = ok ? 'ok' : req ? 'warn' : '';
        return `<span class="cap-badge ${cls}">${ok ? '✓' : '○'} ${label}</span>`;
      })
      .join('');
  }

  function updateStatusUI(snap) {
    currentStatus = snap;
    const st = snap.state;
    statusDot.className = `status-dot ${st === 'connected' ? 'connected' : st === 'connecting' || st === 'authenticating' ? 'connecting' : ''}`;

    const connected = st === 'connected';
    connectOverlay.classList.toggle('hidden', connected);
    $('btnDisconnect').classList.toggle('hidden', !connected);
    $('btnStopOtherScripts').classList.toggle('hidden', !connected);

    if (snap.deviceInfo) {
      deviceTitle.textContent = snap.deviceInfo.model || 'Redmi K50';
      isScreenOn = snap.deviceInfo.screenOn !== false;
      wakeLockLabel.textContent = isScreenOn ? '锁屏' : '唤醒';
      renderCaps(snap.deviceInfo.capabilities);
    } else {
      deviceTitle.textContent = 'Redmi K50';
      renderCaps(null);
    }

    if (connected) {
      const fps = snap.stats?.fps || 0;
      const rtt = snap.stats?.rttMs || 0;
      const bat = snap.deviceInfo?.battery >= 0 ? ` · ${Math.round(snap.deviceInfo.battery)}%` : '';
      telemetryMeta.textContent = `${fps} fps · ${rtt} ms${bat}`;
    } else if (st === 'connecting' || st === 'authenticating') {
      telemetryMeta.textContent = '连接中...';
    } else {
      telemetryMeta.textContent = '未连接';
    }

    if (snap.lanIps?.length) {
      const port = snap.httpPort || location.port || 19530;
      phoneSetupUrl.textContent = `http://${snap.lanIps[0].address}:${port}/phone`;
    }

    if (snap.discovered) {
      renderDiscovered(snap.discovered);
    }
  }

  function renderDiscovered(list) {
    if (!list || list.length === 0) {
      discoveredList.innerHTML = '<div class="empty-hint">暂未发现设备，请确认手机 AutoJs6 已点“启动镜像服务”或手动输入 IP</div>';
      return;
    }
    discoveredList.innerHTML = '';
    for (const dev of list) {
      const btn = document.createElement('button');
      btn.type = 'button';
      btn.className = 'device-item';
      btn.innerHTML = `
        <div>
          <div class="device-item-name">${escapeHtml(dev.name || 'Redmi K50')}</div>
          <div class="device-item-ip">${escapeHtml(dev.ip)}:${dev.port}</div>
        </div>
        <span style="color:#38bdf8;font-size:12px;">点击连接 →</span>
      `;
      btn.addEventListener('click', () => {
        inputHost.value = dev.ip;
        inputPort.value = dev.port;
        if (inputPin.value.trim()) {
          connectOverlay.querySelector('form').requestSubmit();
        } else {
          inputPin.focus();
          showToast('请输入手机端显示的 6 位配对码');
        }
      });
      discoveredList.appendChild(btn);
    }
  }

  function escapeHtml(s) {
    return String(s).replace(/[&<>"']/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
  }

  async function renderFrameBlob(blob) {
    if (decodingFrame) {
      pendingFrameBlob = blob;
      return;
    }
    decodingFrame = true;
    try {
      const bmp = await createImageBitmap(blob);
      if (canvas.width !== bmp.width || canvas.height !== bmp.height) {
        canvas.width = bmp.width;
        canvas.height = bmp.height;
      }
      ctx.drawImage(bmp, 0, 0);
      bmp.close();
    } catch (_) {
    } finally {
      decodingFrame = false;
      if (pendingFrameBlob) {
        const next = pendingFrameBlob;
        pendingFrameBlob = null;
        renderFrameBlob(next);
      }
    }
  }

  function handleBinaryWsPacket(ab) {
    const view = new DataView(ab);
    if (ab.byteLength < 15 || view.getUint8(0) !== 0x01) return;

    const nextDevW = view.getUint16(1);
    const nextDevH = view.getUint16(3);
    if (nextDevW > 0 && nextDevH > 0) {
      devW = nextDevW;
      devH = nextDevH;
      const nextLandscape = devW > devH;
      if (nextLandscape !== isLandscape) {
        isLandscape = nextLandscape;
        phoneFrame.classList.toggle('landscape', isLandscape);
        if (electronApi) electronApi.setOrientation(isLandscape);
      }
    }

    const flags = view.getUint8(10);
    const screenActive = (flags & 1) !== 0;
    if (screenActive !== isScreenOn) {
      isScreenOn = screenActive;
      wakeLockLabel.textContent = isScreenOn ? '锁屏' : '唤醒';
    }

    const imgBytes = ab.slice(15);
    renderFrameBlob(new Blob([imgBytes]));
  }

  function connectWebSocket() {
    const proto = location.protocol === 'https:' ? 'wss:' : 'ws:';
    ws = new WebSocket(`${proto}//${location.host}/ws`);
    ws.binaryType = 'arraybuffer';

    ws.onopen = () => {
      sendWs({ type: 'discover' });
    };

    ws.onmessage = async (ev) => {
      if (typeof ev.data !== 'string') {
        handleBinaryWsPacket(ev.data);
        return;
      }
      let msg;
      try {
        msg = JSON.parse(ev.data);
      } catch (_) {
        return;
      }
      if (msg.type === 'init') {
        applyUiPrefs(msg.config || {});
        if (msg.status) {
          msg.status.httpPort = msg.httpPort;
          updateStatusUI(msg.status);
        }
      } else if (msg.type === 'state' || msg.type === 'telemetry') {
        updateStatusUI(msg.data);
      } else if (msg.type === 'discovered') {
        renderDiscovered(msg.data);
      } else if (msg.type === 'config') {
        applyUiPrefs(msg.data);
      } else if (msg.type === 'toast') {
        showToast(msg.message, msg.level || 'info', msg.path || '');
      } else if (msg.type === 'status_event') {
        if (msg.data?.deviceInfo && currentStatus) {
          currentStatus.deviceInfo = msg.data.deviceInfo;
          updateStatusUI(currentStatus);
        }
        if (msg.data?.message) showToast(msg.data.message, msg.data.level === 'error' ? 'error' : 'info');
      } else if (msg.type === 'clipboard') {
        if (msg.text != null) {
          if (electronApi) await electronApi.writeClipboard(msg.text);
          else await navigator.clipboard?.writeText(msg.text).catch(() => {});
          showToast('已同步手机剪贴板到 Mac', 'success');
        }
      } else if (msg.type === 'upload_progress') {
        const pct = Math.round((msg.progress || 0) * 100);
        showToast(`正在发送 ${msg.name}: ${pct}%`);
      }
    };

    ws.onclose = () => {
      setTimeout(connectWebSocket, 1200);
    };
  }

  // =========================================================================
  // Pointer, Drag & Trackpad Two-Finger Scroll -> Phone Touch Mapping
  // =========================================================================
  let pointerActive = false;
  let lastMoveSentAt = 0;

  function toNormalizedPoint(clientX, clientY) {
    const rect = canvas.getBoundingClientRect();
    const nx = Math.max(0, Math.min(1, (clientX - rect.left) / Math.max(1, rect.width)));
    const ny = Math.max(0, Math.min(1, (clientY - rect.top) / Math.max(1, rect.height)));
    return {
      nx,
      ny,
      x: Math.round(nx * devW),
      y: Math.round(ny * devH),
      devW,
      devH,
      localX: clientX - rect.left,
      localY: clientY - rect.top,
    };
  }

  function showRippleAt(localX, localY, stay = false) {
    touchRipple.style.left = `${localX}px`;
    touchRipple.style.top = `${localY}px`;
    touchRipple.classList.add('active');
    if (!stay) {
      setTimeout(() => touchRipple.classList.remove('active'), 160);
    }
  }

  canvas.addEventListener('pointerdown', (e) => {
    if (!currentStatus || currentStatus.state !== 'connected') return;
    if (e.button === 2) {
      e.preventDefault();
      sendWs({ type: 'nav', action: 'back' });
      return;
    }
    if (e.button !== 0) return;

    canvas.setPointerCapture(e.pointerId);
    pointerActive = true;
    const pt = toNormalizedPoint(e.clientX, e.clientY);
    showRippleAt(pt.localX, pt.localY, true);
    sendWs({ type: 'touch', data: { action: 'down', nx: pt.nx, ny: pt.ny, x: pt.x, y: pt.y, devW, devH } });
  });

  canvas.addEventListener('pointermove', (e) => {
    if (!pointerActive) return;
    const now = performance.now();
    if (now - lastMoveSentAt < 16) return;
    lastMoveSentAt = now;
    const pt = toNormalizedPoint(e.clientX, e.clientY);
    showRippleAt(pt.localX, pt.localY, true);
    sendWs({ type: 'touch', data: { action: 'move', nx: pt.nx, ny: pt.ny, x: pt.x, y: pt.y, devW, devH } });
  });

  function finishPointer(e, canceled = false) {
    if (!pointerActive) return;
    pointerActive = false;
    touchRipple.classList.remove('active');
    const pt = toNormalizedPoint(e.clientX, e.clientY);
    sendWs({
      type: 'touch',
      data: { action: canceled ? 'cancel' : 'up', nx: pt.nx, ny: pt.ny, x: pt.x, y: pt.y, devW, devH },
    });
  }

  canvas.addEventListener('pointerup', (e) => finishPointer(e, false));
  canvas.addEventListener('pointercancel', (e) => finishPointer(e, true));
  canvas.addEventListener('contextmenu', (e) => e.preventDefault());

  // Mac Trackpad two-finger scroll -> smooth phone swipe
  let wheelAccX = 0;
  let wheelAccY = 0;
  let wheelAnchor = null;
  let wheelTimer = null;

  function flushWheelSwipe() {
    wheelTimer = null;
    if (!wheelAnchor || (Math.abs(wheelAccX) < 8 && Math.abs(wheelAccY) < 8)) {
      wheelAccX = 0;
      wheelAccY = 0;
      return;
    }

    const dir = currentConfig.naturalScroll !== false ? -1 : 1;
    const dxNorm = Math.max(-0.42, Math.min(0.42, (wheelAccX * dir) / 520));
    const dyNorm = Math.max(-0.42, Math.min(0.42, (wheelAccY * dir) / 720));

    const nx1 = Math.max(0.1, Math.min(0.9, wheelAnchor.nx));
    const ny1 = Math.max(0.12, Math.min(0.88, wheelAnchor.ny));
    const nx2 = Math.max(0.05, Math.min(0.95, nx1 + dxNorm));
    const ny2 = Math.max(0.05, Math.min(0.95, ny1 + dyNorm));

    sendWs({
      type: 'touch',
      data: {
        action: 'swipe',
        nx: nx1,
        ny: ny1,
        nx2,
        ny2,
        devW,
        devH,
        duration: 180,
      },
    });
    wheelAccX = 0;
    wheelAccY = 0;
  }

  canvas.addEventListener(
    'wheel',
    (e) => {
      if (!currentStatus || currentStatus.state !== 'connected') return;
      e.preventDefault();
      wheelAnchor = toNormalizedPoint(e.clientX, e.clientY);
      wheelAccX += e.deltaX;
      wheelAccY += e.deltaY;

      if (Math.abs(wheelAccX) > 120 || Math.abs(wheelAccY) > 140) {
        if (wheelTimer) clearTimeout(wheelTimer);
        flushWheelSwipe();
      } else if (!wheelTimer) {
        wheelTimer = setTimeout(flushWheelSwipe, 85);
      }
    },
    { passive: false }
  );

  // =========================================================================
  // Keyboard Shortcuts & Direct Text / IME Input
  // =========================================================================
  let imeComposing = false;
  let lastClipboardPasteAt = 0;
  imeInput.addEventListener('compositionstart', () => { imeComposing = true; });
  imeInput.addEventListener('compositionend', () => { imeComposing = false; });

  function sendPasteToPhone(text) {
    const now = Date.now();
    if (!text || now - lastClipboardPasteAt < 150) return;
    lastClipboardPasteAt = now;
    sendWs({ type: 'text', data: { mode: 'paste', text } });
    showToast('已将 Mac 剪贴板发送到手机');
  }

  window.addEventListener('paste', async (e) => {
    const tag = document.activeElement?.tagName;
    if (tag === 'INPUT' || tag === 'TEXTAREA') return;
    if (!currentStatus || currentStatus.state !== 'connected') return;
    const pasted = e.clipboardData?.getData('text/plain') || (electronApi ? await electronApi.readClipboard() : '');
    if (pasted) {
      e.preventDefault();
      sendPasteToPhone(pasted);
    }
  });

  function submitImeBar() {
    const val = imeInput.value;
    if (!val) return;
    sendWs({ type: 'text', data: { mode: 'input', text: val } });
    imeInput.value = '';
    showToast('已发送文字到手机');
  }

  $('btnSendIme').addEventListener('click', submitImeBar);
  imeInput.addEventListener('keydown', (e) => {
    if (imeComposing) return;
    if (e.key === 'Enter') {
      e.preventDefault();
      if (imeInput.value) {
        submitImeBar();
      } else {
        sendWs({ type: 'text', data: { mode: 'key', keyCode: 'ENTER' } });
      }
    } else if (e.key === 'Escape') {
      textBar.classList.add('hidden');
    }
  });

  $('btnPasteMac').addEventListener('click', async () => {
    const txt = electronApi ? await electronApi.readClipboard() : await navigator.clipboard?.readText().catch(() => '');
    if (txt) {
      sendWs({ type: 'text', data: { mode: 'paste', text: txt } });
      showToast('已粘贴到手机当前输入框');
    } else {
      showToast('Mac 剪贴板为空', 'error');
    }
  });

  window.addEventListener('keydown', async (e) => {
    const isMeta = e.metaKey || e.ctrlKey;
    const activeTag = document.activeElement?.tagName;
    const typingInLocalInput = activeTag === 'INPUT' || activeTag === 'TEXTAREA';

    if (isMeta && e.key.toLowerCase() === 't') {
      e.preventDefault();
      const next = !currentConfig.alwaysOnTop;
      if (electronApi) await electronApi.setAlwaysOnTop(next);
      sendWs({ type: 'update_ui_prefs', prefs: { alwaysOnTop: next } });
      showToast(next ? '已开启窗口置顶' : '已取消窗口置顶');
      return;
    }

    if (isMeta && e.key.toLowerCase() === 's') {
      e.preventDefault();
      sendWs({ type: 'save_screenshot' });
      return;
    }

    if (isMeta && e.key.toLowerCase() === 'k') {
      e.preventDefault();
      textBar.classList.toggle('hidden');
      if (!textBar.classList.contains('hidden')) imeInput.focus();
      return;
    }

    if (!currentStatus || currentStatus.state !== 'connected' || typingInLocalInput) {
      return;
    }

    if (isMeta && e.key.toLowerCase() === 'h') {
      e.preventDefault();
      sendWs({ type: 'nav', action: 'home' });
    } else if (isMeta && e.key.toLowerCase() === 'b') {
      e.preventDefault();
      sendWs({ type: 'nav', action: 'back' });
    } else if (isMeta && e.shiftKey && e.key.toLowerCase() === 'm') {
      e.preventDefault();
      sendWs({ type: 'nav', action: 'recents' });
    } else if (isMeta && e.key.toLowerCase() === 'l') {
      e.preventDefault();
      sendWs({ type: 'nav', action: isScreenOn ? 'lock' : 'wake' });
    } else if (isMeta && e.key.toLowerCase() === 'v') {
      e.preventDefault();
      const txt = electronApi ? await electronApi.readClipboard() : await navigator.clipboard?.readText().catch(() => '');
      if (txt) {
        sendPasteToPhone(txt);
      }
    } else if (isMeta && e.key.toLowerCase() === 'c') {
      e.preventDefault();
      sendWs({ type: 'clipboard_get' });
    } else if (e.key === 'Escape') {
      e.preventDefault();
      sendWs({ type: 'nav', action: 'back' });
    } else if (e.key === 'Backspace') {
      e.preventDefault();
      sendWs({ type: 'text', data: { mode: 'key', keyCode: 'BACKSPACE' } });
    } else if (e.key === 'Enter') {
      e.preventDefault();
      sendWs({ type: 'text', data: { mode: 'key', keyCode: 'ENTER' } });
    } else if (e.key === 'Tab') {
      e.preventDefault();
      sendWs({ type: 'text', data: { mode: 'key', keyCode: 'TAB' } });
    } else if (!isMeta && !e.altKey && e.key.length === 1) {
      e.preventDefault();
      sendWs({ type: 'text', data: { mode: 'input', text: e.key } });
    }
  });

  // =========================================================================
  // Drag-and-drop & File Upload to Phone
  // =========================================================================
  async function uploadBrowserFiles(fileList) {
    if (!currentStatus || currentStatus.state !== 'connected') {
      showToast('请先连接 Redmi K50 再传文件', 'error');
      return;
    }
    for (const file of fileList) {
      showToast(`正在发送 ${file.name}...`);
      try {
        const res = await fetch('/api/upload', {
          method: 'POST',
          headers: { 'X-Filename': encodeURIComponent(file.name) },
          body: file,
        });
        const json = await res.json();
        if (json.ok) {
          showToast(`已发送到手机: ${json.data?.name || file.name}`, 'success');
        } else {
          showToast(json.error || '发送失败', 'error');
        }
      } catch (err) {
        showToast(`发送失败: ${err.message}`, 'error');
      }
    }
  }

  screenWrap.addEventListener('dragenter', (e) => {
    if (e.dataTransfer?.types?.includes('Files')) {
      e.preventDefault();
      dropOverlay.classList.remove('hidden');
    }
  });
  screenWrap.addEventListener('dragover', (e) => {
    if (e.dataTransfer?.types?.includes('Files')) {
      e.preventDefault();
    }
  });
  screenWrap.addEventListener('dragleave', (e) => {
    if (e.target === dropOverlay) dropOverlay.classList.add('hidden');
  });
  screenWrap.addEventListener('drop', (e) => {
    e.preventDefault();
    dropOverlay.classList.add('hidden');
    if (e.dataTransfer?.files?.length) {
      uploadBrowserFiles(Array.from(e.dataTransfer.files));
    }
  });

  // =========================================================================
  // UI Button Wiring
  // =========================================================================
  connectForm.addEventListener('submit', (e) => {
    e.preventDefault();
    const host = inputHost.value.trim();
    const port = Number(inputPort.value) || 19527;
    const pin = inputPin.value.trim();
    if (!host) return showToast('请填写手机 Wi-Fi IP', 'error');
    if (!pin) return showToast('请填写 6 位配对码', 'error');
    sendWs({ type: 'connect', host, port, pin });
  });

  $('btnScanLan').addEventListener('click', () => {
    sendWs({ type: 'discover' });
    showToast('正在扫描局域网...');
  });

  $('btnStartDemo').addEventListener('click', () => {
    sendWs({ type: 'start_demo' });
    showToast('正在启动虚拟 Redmi K50 演示...');
  });

  $('btnOpenSetupGuide').addEventListener('click', () => {
    settingsModal.classList.remove('hidden');
  });

  $('btnCloseModal').addEventListener('click', () => settingsModal.classList.add('hidden'));
  btnConnPanel.addEventListener('click', () => settingsModal.classList.toggle('hidden'));

  btnPin.addEventListener('click', async () => {
    const next = !currentConfig.alwaysOnTop;
    if (electronApi) await electronApi.setAlwaysOnTop(next);
    sendWs({ type: 'update_ui_prefs', prefs: { alwaysOnTop: next } });
  });

  btnQuality.addEventListener('click', () => {
    const idx = QUALITY_ORDER.indexOf(currentConfig.preset);
    const next = QUALITY_ORDER[(idx + 1) % QUALITY_ORDER.length];
    sendWs({ type: 'stream_cfg', preset: next });
    applyUiPrefs({ preset: next });
    showToast(`画质模式：${QUALITY_NAMES[next]}`);
  });

  document.querySelectorAll('[data-nav]').forEach((btn) => {
    btn.addEventListener('click', () => {
      sendWs({ type: 'nav', action: btn.dataset.nav });
    });
  });

  $('homeBarBtn').addEventListener('click', () => sendWs({ type: 'nav', action: 'home' }));

  btnWakeLock.addEventListener('click', () => {
    sendWs({ type: 'nav', action: isScreenOn ? 'lock' : 'wake' });
  });

  $('btnToggleIme').addEventListener('click', () => {
    textBar.classList.toggle('hidden');
    if (!textBar.classList.contains('hidden')) imeInput.focus();
  });

  $('btnScreenshot').addEventListener('click', () => {
    sendWs({ type: 'save_screenshot' });
  });

  $('btnSendFile').addEventListener('click', () => {
    $('fileInputHidden').click();
  });
  $('fileInputHidden').addEventListener('change', (e) => {
    if (e.target.files?.length) {
      uploadBrowserFiles(Array.from(e.target.files));
      e.target.value = '';
    }
  });

  $('btnCopySetupUrl').addEventListener('click', async () => {
    const url = phoneSetupUrl.textContent;
    if (electronApi) await electronApi.writeClipboard(url);
    else await navigator.clipboard?.writeText(url).catch(() => {});
    showToast('已复制安装页面链接，请在手机浏览器打开', 'success');
  });

  $('chkNaturalScroll').addEventListener('change', (e) => {
    sendWs({ type: 'update_ui_prefs', prefs: { naturalScroll: e.target.checked } });
  });
  $('chkShowBezel').addEventListener('change', (e) => {
    sendWs({ type: 'update_ui_prefs', prefs: { showBezel: e.target.checked } });
  });
  $('chkReverseListen').addEventListener('change', (e) => {
    sendWs({ type: 'update_ui_prefs', prefs: { reverseListen: e.target.checked } });
  });

  $('btnDisconnect').addEventListener('click', () => {
    sendWs({ type: 'disconnect' });
    settingsModal.classList.add('hidden');
  });

  $('btnStopOtherScripts').addEventListener('click', () => {
    sendWs({ type: 'script_cmd', action: 'stop_others' });
    showToast('已通知手机端停止其他 AutoJs6 脚本');
  });

  connectWebSocket();
})();
