import { store } from "../core/store.js";
import { escapeHtml, formatTime } from "../core/utils.js";
import { setTab } from "../ui/tabs.js";

export function initAutoLog(sendCommand) {
  $("#autorizhi").on("change", function () {
    if (this.checked) autoUpdate(true, sendCommand);
    else {
      clearTimeout(store.log.timer);
      store.log.timer = 0;
    }
  });
}

function autoUpdate(force, sendCommand) {
  if (store.log.timer || force === true) {
    clearTimeout(store.log.timer);

    if (store.log.can && store.log.need) sendCommand("getLog");
    if (store.log.lastDevice) buildLog(store.log.lastDevice);

    store.log.timer = setTimeout(() => autoUpdate(false, sendCommand), 1000);
  }
}

export function buildLog(device) {
  setTab("tab1");
  let needUp = false;

  const total = Math.round(device.totalMem / 1048576);
  const used = total - Math.round(device.availMem / 1048576);
  const percent = total ? Math.round((used * 100) / total) : 0;

  let html = "";
  html += `<div>电量: ${escapeHtml(device.battery)}% ${device.charging ? '<span class="muted">(充电中)</span>' : ""}</div>`;
  html += `<div>内存: ${used}mb/${total}mb <span class="muted">(${percent}%)</span></div>`;
  html += `<div>版本: ${escapeHtml(device.app_version)}</div>`;

  if (device.report) {
    store.log.lastDevice = device;
    const $t = device.report;
    const now = Date.now();

    if ($t.counts && $t.counts._beginTime) {
      html += `<div>运行: ${formatTime(now - $t.counts._beginTime)}</div>`;
    }

    if ($t.status) {
      for (const key in $t.status) {
        if (!key || !$t.status[key]) continue;

        if (key === "当前状态") {
          html += `<div>${escapeHtml(key)}: ${escapeHtml($t.curStatus.act)} <span class="muted">(${formatTime(now - $t.curStatus.time)})</span></div>`;
          continue;
        }
        if (key === "当前动作") {
          html += `<div>${escapeHtml(key)}: ${escapeHtml($t.status[key].value)} <span class="muted">(${formatTime(now - $t.status[key].t)})</span></div>`;
          continue;
        }

        let name = $t.status[key].name ? $t.status[key].name : key;
        let text = $t.status[key].value;

        if ($t.status[key].countdown) {
          let left = text - now;
          if (left < 1) { left = 0; needUp = true; }
          text = formatTime(left);
        }

        html += `<div>${escapeHtml(name)}: ${escapeHtml(text)}</div>`;
      }
    }

    if ($t.counts) {
      const chtml = [];
      for (const key in $t.counts) {
        if (!Object.prototype.hasOwnProperty.call($t.counts, key)) continue;
        if (key === "_beginTime") continue;
        chtml.push(`<div>${escapeHtml(key)}: ${escapeHtml($t.counts[key])}</div>`);
      }
      chtml.sort();
      html += chtml.join("");
    }
  }

  // ✅ fix: logs join 不能被分号截断
  const logs = (device.logs || "").split("\n").reverse().join("\n");
  html += `<pre>${escapeHtml(logs)}</pre>`;

  document.getElementById("rizhi").innerHTML = html;
  store.log.need = needUp;
}
