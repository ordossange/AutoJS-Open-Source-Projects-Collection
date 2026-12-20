const pickBtn = document.getElementById('pick');
const clearBtn = document.getElementById('clear');
const scaleInput = document.getElementById('scale');

chrome.storage.sync.get({ scale: 1 }, ({ scale }) => {
  scaleInput.value = scale;
});

scaleInput.addEventListener('change', async () => {
  await chrome.storage.sync.set({ scale: Number(scaleInput.value) || 1 });
});

async function withActiveTab(fn) {
  const [tab] = await chrome.tabs.query({ active: true, currentWindow: true });
  if (!tab?.id) return;
  await chrome.runtime.sendMessage({ type: 'pinstick:ensure' }).catch(() => {});
  fn(tab.id);
}

pickBtn.addEventListener('click', () => {
  window.close();
  withActiveTab((id) => chrome.tabs.sendMessage(id, { type: 'pinstick:pick' }));
});

clearBtn.addEventListener('click', () => {
  withActiveTab((id) => chrome.tabs.sendMessage(id, { type: 'pinstick:clear' }));
});
