export function escapeHtml(str) {
  return String(str ?? "")
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#39;");
}

export function formatTime(msec) {
  const dur = Math.ceil(msec / 1000);
  const hour = Math.floor(dur / 3600);
  const min = Math.floor((dur - hour * 3600) / 60);
  const sec = dur - hour * 3600 - min * 60;

  if (hour > 0) return `${String(hour).padStart(2, "0")}:${String(min).padStart(2, "0")}:${String(sec).padStart(2, "0")}`;
  if (min > 0) return `${String(min).padStart(2, "0")}:${String(sec).padStart(2, "0")}`;
  return `:${String(sec).padStart(2, "0")}`;
}

export function getFolderPath(path) {
  return /\.[^\/.]+$/.test(path) ? path.replace(/\/[^\/]+$/, "") : path.replace(/\/$/, "");
}

export async function copyToClipboard(text) {
  if (navigator.clipboard && window.isSecureContext) {
    await navigator.clipboard.writeText(text);
    return;
  }
  const ta = document.createElement("textarea");
  ta.value = text;
  ta.style.position = "fixed";
  ta.style.left = "-999999px";
  ta.style.top = "-999999px";
  document.body.appendChild(ta);
  ta.focus();
  ta.select();
  document.execCommand("copy");
  ta.remove();
}

export function syntaxHighlight(json) {
  json = json
    .replace(/\[\s*([^\[\]{}]+?)\s*\]/g, (m) => m.replace(/\s+/g, " "))
    .replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");

  return json.replace(
    /("(\\u[a-zA-Z0-9]{4}|\\[^u]|[^\\"])*"(\s*:)?|\b(true|false|null)\b|-?\d+(?:\.\d*)?(?:[eE][+\-]?\d+)?)/g,
    (match) => {
      let cls = "number";
      if (/^"/.test(match)) cls = /:$/.test(match) ? "key" : "string";
      else if (/true|false/.test(match)) cls = "boolean";
      else if (/null/.test(match)) cls = "null";
      return `<span class="${cls}">${match}</span>`;
    }
  );
}
