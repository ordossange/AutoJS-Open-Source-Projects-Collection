// Runs before first paint. With no saved page yet, go to the setup page instead.
(function () {
  if (localStorage.getItem('ntp.html') === null) {
    location.replace('setup.html');
    return;
  }
  var s = document.createElement('style');
  s.textContent = localStorage.getItem('ntp.css') || '';
  document.head.appendChild(s);
  document.title = localStorage.getItem('ntp.title') || 'New Tab';
})();
