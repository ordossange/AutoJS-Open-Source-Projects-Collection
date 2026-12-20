if (window.__pinstickLoaded) {
  throw new Error('pinstick already injected');
}
window.__pinstickLoaded = true;

let picking = false;

chrome.runtime.onMessage.addListener((msg, _sender, sendResponse) => {
  if (msg.type === 'pinstick:ping') { sendResponse({ ok: true }); return; }
  if (msg.type === 'pinstick:pick') { togglePick(); sendResponse({ ok: true }); return; }
  if (msg.type === 'pinstick:clear') { unpinAll(); sendResponse({ ok: true }); return; }
});

function togglePick() {
  if (picking) {
    stopPicker();
    picking = false;
    return;
  }
  picking = true;
  chrome.storage.sync.get({ scale: 1 }, ({ scale }) => {
    startPicker(
      (el) => {
        picking = false;
        pin(el, { scale });
      },
      {
        selector:
          'section, article, figure, table, pre, blockquote, [role="img"], div',
      }
    );
  });
}
