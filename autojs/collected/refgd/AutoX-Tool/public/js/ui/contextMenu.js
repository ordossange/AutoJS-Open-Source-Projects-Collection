import { copyToClipboard } from "../core/utils.js";
import { store } from "../core/store.js";

let handler = null; // (act, data) => void

export function setContextMenuHandler(fn) {
  handler = fn;
}

export function initContextMenu() {
  const menu = document.getElementById("context-menu");
  if (!menu) return;

  document.body.addEventListener("click", (e) => {
    if (e.target.offsetParent !== menu) menu.classList.remove("visible");
  });

  menu.addEventListener("click", async (e) => {
    const item = e.target.closest(".item");
    if (!item) return;

    const act = item.dataset.act;
    const d = store.screenshot.lastData;
    if (!d) return;

    // 默认行为
    if (act === "copyx") await copyToClipboard(`x: ${d.x}, y: ${d.y}`);
    else if (act === "copyc") await copyToClipboard(d.color);
    else handler?.(act, d); // insert1/insert2 等交给 feature 处理

    menu.classList.remove("visible");
  });
}

export function showContextMenu(x, y) {
  const menu = document.getElementById("context-menu");
  if (!menu) return;
  menu.classList.remove("visible");
  menu.style.left = `${x}px`;
  menu.style.top = `${y}px`;
  setTimeout(() => menu.classList.add("visible"));
}
