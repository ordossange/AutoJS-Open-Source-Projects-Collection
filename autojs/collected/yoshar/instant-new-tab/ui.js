// Shared by the setup page and the settings popup.
(function () {
  var input = document.getElementById('url');
  var status = document.getElementById('status');
  var info = document.getElementById('info');
  var refreshBtn = document.getElementById('refresh');
  var done = document.getElementById('done');
  var buttons = document.querySelectorAll('button');
  input.value = NTP.getUrl();

  function say(msg, kind) { status.textContent = msg; status.className = kind || ''; }
  function busy(b) { buttons.forEach(function (x) { x.disabled = b; }); }
  function showInfo() {
    if (!info) return;
    var t = +localStorage.getItem('ntp.checked');
    info.textContent = !NTP.getUrl() ? 'No page set yet.' :
      t ? 'Saved copy last checked ' + new Date(t).toLocaleString() : 'No saved copy yet. Click Refresh now.';
  }
  function fail(e) { say((e && e.message) || String(e), 'err'); }
  function finish() { busy(false); showInfo(); }
  showInfo();

  // Arrived here from a new tab because a link was saved but the page never downloaded.
  if (!info && NTP.getUrl() && localStorage.getItem('ntp.html') === null) {
    say('The page could not be downloaded last time. Check the link and try again.', 'err');
  }

  document.getElementById('form').addEventListener('submit', function (ev) {
    ev.preventDefault();
    var href;
    try { href = NTP.parseUrl(input.value); } catch (e) { return fail(e); }
    input.value = href;
    say('Downloading…'); busy(true);
    NTP.setUrl(href).then(function () {
      say(done ? 'All set. New tabs will show this page.' : 'Saved. New tabs will show this page.', 'ok');
      if (done) done.classList.add('show');
    }).catch(function (e) {
      fail(/fetch|returned/i.test(e.message) ? new Error('Could not download that page (' + e.message + ').') : e);
    }).then(finish);
  });

  if (refreshBtn) refreshBtn.addEventListener('click', function () {
    if (!NTP.getUrl()) return say('Save a link first.', 'err');
    say('Downloading…'); busy(true);
    NTP.refresh().then(function (r) {
      say(r.changed ? 'Updated. New tabs will show the latest version.' : 'Already up to date.', 'ok');
    }).catch(function (e) {
      fail(new Error('Could not download the page (' + e.message + '). Still using the last saved copy.'));
    }).then(finish);
  });
})();
