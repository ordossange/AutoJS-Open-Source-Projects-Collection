import { store } from "../core/store.js";
import { escapeHtml, syntaxHighlight } from "../core/utils.js";
import { setTab } from "../ui/tabs.js";

export function buildList(list) {
  setTab("tab4");

  let html = "";
  html += `<div class="muted">总共: ${Object.keys(list).length}</div>`;

  const users = [];
  for (const key in list) {
    if (!Object.prototype.hasOwnProperty.call(list, key)) continue;
    const id = list[key];
    users.push(
      `<span class="ditem" data-id="${escapeHtml(id)}">${escapeHtml(id)} <span class="muted">[${escapeHtml(store.known[id] || "")}]</span></span>`
    );
  }

  html += `<div style="display:flex;flex-wrap:wrap;gap:8px;margin-top:10px;">${users.join("")}</div>`;
  document.getElementById("other").innerHTML = html;

  document.querySelectorAll(".ditem[data-id]").forEach((el) => {
    el.addEventListener("click", () => {
      document.getElementById("target_device").value = el.dataset.id;
    });
  });
}

export function buildShots(list, sendCommand) {
  setTab("tab4");

  let html = "";
  html += `<div class="muted">总共: ${list.length}</div>`;

  if (list.length > 0) {
    list.sort();
    html += `<div style="margin:10px 0;"><button class="btn danger" id="btnCleanShots">清理所有截图</button></div>`;
    const files = list.map(p => `<span class="ditem" data-path="${escapeHtml(p)}">${escapeHtml(p.split("/").pop())}</span>`);
    html += `<div style="display:flex;flex-wrap:wrap;gap:8px;">${files.join("")}</div>`;
  }

  document.getElementById("other").innerHTML = html;

  document.getElementById("btnCleanShots")?.addEventListener("click", () => sendCommand("cleanShots"));

  const items = document.querySelectorAll(".ditem[data-path]");
  items.forEach((el) => {
    el.addEventListener("click", () => {
      items.forEach(x => x.classList.remove("selected"));
      el.classList.add("selected");
      sendCommand("getShot", { filePath: el.dataset.path });
    });
  });
}

export function buildJsonLog(data) {
  setTab("tab3");
  let html = "";
  html += new Date().toLocaleString() + "<br>";

  if (data.data) {
    if (data.data.test1?.result?.clip) {
      html += `<img style="max-width:100%;border-radius:12px;border:1px solid rgba(255,255,255,.12);" src="data:image/png;base64,${data.data.test1.result.clip}" /><br/>`;
      delete data.data.test1.result.clip;
    }
    if (data.data.test1?.result?.clips) {
      data.data.test1.result.clips.forEach(clip => {
        html += `<img style="max-width:100%;border-radius:12px;border:1px solid rgba(255,255,255,.12);" src="data:image/png;base64,${clip.data}" /><br/>`;
        delete clip.data;
      });
    }
    html += `<pre class="json">${syntaxHighlight(JSON.stringify(data.data, undefined, 4))}</pre>`;
  }

  document.getElementById("testResult").innerHTML = html;
}

export function buildResults(data) {
  if (data && data.data) alert(JSON.stringify(data.data, null, 3));
  else alert("失败");
}
