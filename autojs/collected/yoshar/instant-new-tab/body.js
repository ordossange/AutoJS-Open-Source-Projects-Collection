// Runs before first paint: draw the saved copy of the page.
(function () {
  var html = localStorage.getItem('ntp.html');
  if (html === null) return;
  document.getElementById('root').outerHTML = html;
  try {
    var attrs = JSON.parse(localStorage.getItem('ntp.bodyAttrs') || '{}');
    for (var k in attrs) document.body.setAttribute(k, attrs[k]);
  } catch (e) {}
})();
