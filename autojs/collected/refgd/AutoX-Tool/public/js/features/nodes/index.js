import { store } from "../../core/store.js";
import { escapeHtml } from "../../core/utils.js";
import { setTab } from "../../ui/tabs.js";
import { renderNodes } from "./renderTree.js";

export function initNodesUI(sendCommand) {
  $(document).on("click", ".nodebox [data-act]", function () {
    const act = this.dataset.act;

    if (act === "refreshNode") return sendCommand("getnodes");

    if (act === "downloadNode") {
      const name = prompt("输入保存名称:", "screennode");
      if (name === null) return;

      const node = $("#screenNode").data("_data");
      const jsonText = JSON.stringify(node, null, 2);
      const blob = new Blob([jsonText], { type: "application/json" });
      const url = URL.createObjectURL(blob);

      const a = $("<a>").attr("href", url).attr("download", name + ".json").appendTo("body");
      a[0].click(); a.remove();
      return;
    }

    if (act === "loadNode") {
      const input = document.createElement("input");
      input.type = "file";
      input.accept=".json, application/json";
      input.style.position = "absolute";
      input.style.left = "-999px";
      document.body.appendChild(input);

      input.addEventListener("change", function (e) {
        const reader = new FileReader();
        reader.onload = function () {
          $('input[type="file"]').remove();
          buildNodesBox(JSON.parse(reader.result));
        };
        reader.readAsText(e.target.files[0]);
      });

      input.click();
      return;
    }
  });
}

export function buildNodesBox(data) {
  setTab("tab_nodes");

  store.nodes.objects = {};
  store.nodes.key = 0;
  store.nodes.selectedRow = null;
  store.nodes.selectedBox = null;

  const left = document.querySelector(".nodebox .left .node-preview");
  left.innerHTML = "";

  const wrap = document.createElement("div");
  wrap.style.position = "relative";
  left.appendChild(wrap);

  const cover = document.createElement("div");
  cover.className = "cover";
  cover.tabIndex = 0;
  wrap.appendChild(cover);

  const img = new Image();
  img.id = "screenNode";
  img.onload = function () {
    const rendered = renderNodes([data.nodes], img);
    cover.innerHTML = "";
    cover.appendChild(rendered.cover);

    // cover click
    cover.addEventListener("click", (e) => {
      const hit = e.target.closest(".node");
      if (!hit) return;
      e.stopPropagation();
      buildNodeAttr(store.nodes.objects[hit.dataset.ind], true);
    });

    // tree
    const treeRoot = document.querySelector(".nodebox .right .tree");
    treeRoot.innerHTML = "";
    treeRoot.appendChild(rendered.tree);
    treeRoot.addEventListener("click", (e) => {
      const main = e.target.closest(".tmain");
      if (!main) return;
      e.stopPropagation();
      buildNodeAttr(store.nodes.objects[main.dataset.ind], false);
    });
  };

  $(img).data("_data", data);
  wrap.appendChild(img);
  img.src = "data:image/png;base64," + data.base64;
}

function buildNodeAttr(obj, scroll) {
  let html = '<table class="attrTable">';
  html += `<tr><td class="n">id</td><td>${escapeHtml(obj.id ?? "")}</td></tr>`;
  html += `<tr><td class="n">className</td><td>${escapeHtml(obj.clz ?? "")}</td></tr>`;
  html += `<tr><td class="n">text</td><td>${escapeHtml(obj.text ?? "")}</td></tr>`;
  html += `<tr><td class="n">desc</td><td>${escapeHtml(obj.desc ?? "")}</td></tr>`;
  html += `<tr><td class="n">pkg</td><td>${escapeHtml(obj.pkg ?? "")}</td></tr>`;
  html += `<tr><td class="n">index</td><td>${escapeHtml(obj.index)}</td></tr>`;
  html += `<tr><td class="n">depth</td><td>${escapeHtml(obj.depth)}</td></tr>`;
  html += `<tr><td class="n">drawingOrder</td><td>${escapeHtml(obj.drawingOrder)}</td></tr>`;
  html += `<tr><td class="n">clickable</td><td>${obj.clickable ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">longClickable</td><td>${obj.longClickable ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">checkable</td><td>${obj.checkable ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">checked</td><td>${obj.checked ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">selected</td><td>${obj.selected ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">enabled</td><td>${obj.enabled ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">visibleToUser</td><td>${obj.visibleToUser ? "true" : "false"}</td></tr>`;
  html += `<tr><td class="n">Bounds</td><td>左:${obj.bounds.left}, 上:${obj.bounds.top}, 右:${obj.bounds.right}, 下:${obj.bounds.bottom}</td></tr>`;
  html += "</table>";

  $(".nodebox .mid .attrBox").html(html);

  if (store.nodes.selectedRow) store.nodes.selectedRow.classList.remove("selected");
  store.nodes.selectedRow = obj.trow;
  store.nodes.selectedRow.classList.add("selected");
  if (scroll) store.nodes.selectedRow.scrollIntoView({ block: "nearest" });

  if (store.nodes.selectedBox) store.nodes.selectedBox.classList.remove("selected");
  store.nodes.selectedBox = obj.tnode;
  store.nodes.selectedBox.classList.add("selected");
}
