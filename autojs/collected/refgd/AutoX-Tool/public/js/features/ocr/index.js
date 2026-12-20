import { store } from "../../core/store.js";
import { escapeHtml, syntaxHighlight, copyToClipboard } from "../../core/utils.js";
import { popupWin } from "../../ui/popup.js";

export function openOCR(sendCommand) {
  let content = '<div class="panelbox" style="gap:12px; align-items:stretch;">';
  content += '<div class="column" style="flex:1;min-width:0;">';
  content += `  <div class="row"><span class="muted" style="width:54px;">主色</span><input name="maincolor" value="${escapeHtml(document.querySelector('[name=maincolor]')?.value?.trim() || "#000000")}"></div>`;
  content += `  <div class="row"><span class="muted" style="width:54px;">区域</span><input name="range" value="${escapeHtml(document.querySelector('[name=area]')?.value?.trim() || "")}"></div>`;
  content += '  <div class="row"><button class="btn primary" data-act="submit">获取</button> <button class="btn" data-act="getparam">获取参数</button></div>';
  content += '  <div id="OCR"></div>';
  content += "</div>";

  content += '<div class="column" style="width:340px;">';
  content += '  <div class="row" style="justify-content:space-between;">';
  content += '    <button class="btn" data-act="copyparam">复制参数</button>';
  content += '    <button class="btn danger" data-act="cleanparam">清空参数</button>';
  content += "  </div>";
  content += '  <div id="ocrParam"></div>';
  content += "</div>";
  content += "</div>";

  const popup = popupWin("OCR", content, "980px");
  popup.on("beforeClose", () => (store.screenshot.insertHook = null));

  popup.find('[name=maincolor]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (data) => (t.value = data.color);
  });

  popup.find('[name=range]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (data) => (t.value = data.join(","));
  });

  popup.find("[data-act]").on("click", function () {
    const act = this.dataset.act;
    store.screenshot.insertHook = null;

    if (act === "submit") {
      const area = popup.find('[name=range]').val().trim().split(",");
      if (area.length === 4) {
        const range = [area[0], area[1], area[2], area[3], popup.find('[name=maincolor]').val().trim(), store.ocr.params];
        sendCommand("getOCR", range);
      } else alert("请指定区域");
      return;
    }

    if (act === "getparam") return sendCommand("getOCRParam");

    if (act === "copyparam") {
      const paramStr = JSON.stringify(store.ocr.params).replace(/\[/g, "\n[").replace(/\]\]/g, "]\n]").trim();
      copyToClipboard(paramStr);
      return;
    }

    if (act === "cleanparam") {
      store.ocr.params = [];
      buildOCRParam({ data: store.ocr.params });
      return;
    }
  });

  buildOCRParam({ data: store.ocr.params });
}

export function buildOCRParam(data) {
  if (!(data && data.data)) return;

  // 去重 & 排序
  store.ocr.params = Array.from(
    new Map(
      data.data
        .sort((a, b) => a[0] - b[0])
        .map((item) => [item[1], item])
    ).values()
  );

  let html = '<table class="infoTable" style="width:100%;">';
  html += '<thead><tr><th width="40px">#</th><th>Hash</th><th width="70px">操作</th></tr></thead>';
  html += "<tbody>";
  store.ocr.params.forEach((item, index) => {
    html += "<tr>";
    html += "<td>" + escapeHtml(item[0]) + "</td>";
    html += '<td style="word-break:break-all;">' + escapeHtml(item[1]) + "</td>";
    html += `<td><button class="btn sbtn danger" data-act="delete" data-index="${index}">X</button></td>`;
    html += "</tr>";
  });
  html += "</tbody></table>";

  $("#ocrParam").html(html).find("button").on("click", function () {
    const act = this.dataset.act;
    const index = parseInt(this.dataset.index);
    if (act === "delete") {
      store.ocr.params.splice(index, 1);
      buildOCRParam({ data: store.ocr.params });
    }
  });
}

export function buildOCR(data) {
  if (!(data && data.data)) return;

  let html = "";
  html += new Date().toLocaleString() + "<br>";

  if (data.data.clip) {
    html += `<img style="max-width:100%;border-radius:12px;border:1px solid rgba(255,255,255,.12);" src="data:image/png;base64,${data.data.clip}" />`;
    delete data.data.clip;
    html += `<pre class="json">${syntaxHighlight(JSON.stringify(data.data, undefined, 4))}</pre>`;
  } else if (data.data.clips) {
    data.data.clips.forEach((clip, index) => {
      html += `<div class="ocr-item" style="display:flex; gap:12px; align-items:flex-start; border:1px solid rgba(255,255,255,.10); border-radius:14px; padding:10px; margin-top:10px;">`;
      html += `  <div class="ocr-img" style="width:34%;">`;
      html += `    <img style="width:100%; border-radius:12px; border:1px solid rgba(255,255,255,.12);" src="data:image/png;base64,${clip.data}" />`;
      html += `  </div>`;

      delete clip.data;

      html += `  <div style="flex:1; min-width:0;">`;
      html += `    <pre class="json" style="margin:0;">${syntaxHighlight(JSON.stringify(clip, undefined, 4))}</pre>`;
      html += `    <div style="margin-top:8px;"><button class="btn" data-act="add" data-index="${index}">Add</button></div>`;
      html += `  </div>`;
      html += `</div>`;
    });
  }

  $("#OCR").html(html).find("button").on("click", function () {
    const act = this.dataset.act;
    const index = parseInt(this.dataset.index);

    if (act === "add") {
      const input = prompt("对应字符:");
      const number = Number(input);
      if (Number.isNaN(number)) return alert("Please enter a valid number");
      store.ocr.params.push([number, data.data.clips[index].hash]);
      buildOCRParam({ data: store.ocr.params });
    }
  });
}
