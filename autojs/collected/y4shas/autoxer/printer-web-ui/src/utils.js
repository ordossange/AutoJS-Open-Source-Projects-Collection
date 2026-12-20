export function formatSeconds(d) {
  d = Number(d);
  var h = Math.floor(d / 3600);
  var m = Math.floor((d % 3600) / 60);
  var s = Math.floor((d % 3600) % 60);

  var hDisplay = h > 0 ? h + (h == 1 ? "hr " : "hrs ") : "";
  var mDisplay = m > 0 ? m + (m == 1 ? "min " : "min ") : "";
  var sDisplay = s > 0 ? s + (s == 1 ? "s" : "s") : "";
  return hDisplay + mDisplay + sDisplay;
}
export function formatTime(s) {
  let t = new Date();
  t.setSeconds(t.getSeconds() + s);

  let hours = t.getHours().toString().padStart(2, "0");
  let minutes = t.getMinutes().toString().padStart(2, "0");

  return `${hours}:${minutes}`;
}
export function roundDown(number) {
  return number - (number % 60);
}

