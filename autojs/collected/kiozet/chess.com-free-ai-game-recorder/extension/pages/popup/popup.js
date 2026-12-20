const $ = (id) => document.getElementById(id);
const t = (...a) => I18n.t(...a);

async function loadSettings() {
  const { settings } = await chrome.storage.local.get('settings');
  return Object.assign({ username: '', syncAll: false, lastSync: null, lang: 'auto' }, settings || {});
}

async function saveSettings() {
  const s = await loadSettings();
  s.username = $('username').value.trim();
  s.syncAll = $('all').checked;
  s.lang = $('lang').value;
  await chrome.storage.local.set({ settings: s });
}

async function refresh() {
  const all = await chrome.storage.local.get(null);
  const count = Object.keys(all).filter((k) => k.startsWith('g:')).length;
  const s = Object.assign({ lastSync: null }, all.settings || {});
  $('count').textContent = count;
  $('last').textContent = s.lastSync ? new Date(s.lastSync).toLocaleString(I18n.locale()) : t('popupNever');
  const st = all.syncStatus;
  if (st) {
    $('status').textContent = st.text || '';
    $('sync').disabled = !!st.running;
  }
}

async function init() {
  await I18n.init();
  I18n.apply();
  const s = await loadSettings();
  $('username').value = s.username;
  $('all').checked = !!s.syncAll;
  $('lang').value = s.lang || 'auto';
  await refresh();
  I18n.onChange(async () => { I18n.apply(); $('lang').value = (await loadSettings()).lang || 'auto'; refresh(); });
  $('username').addEventListener('change', saveSettings);
  $('all').addEventListener('change', saveSettings);
  $('lang').addEventListener('change', saveSettings);
  $('sync').addEventListener('click', async () => {
    await saveSettings();
    $('sync').disabled = true;
    $('status').textContent = t('popupSyncing');
    const res = await chrome.runtime.sendMessage({ type: 'sync' });
    $('sync').disabled = false;
    $('status').textContent = res && (res.text || res.error) || '';
    refresh();
  });
  $('open').addEventListener('click', () => {
    chrome.tabs.create({ url: chrome.runtime.getURL('pages/games/games.html') });
  });
  chrome.storage.onChanged.addListener(refresh);
}
init();
