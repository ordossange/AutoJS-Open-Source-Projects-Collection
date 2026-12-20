import { escapeHtml } from "../core/utils.js";

let lastX = 260, lastY = 140;

export function popupWin(title, contentHtml, width = "320px") {
  const popup = $(`
    <div class="popup" style="width:${width}; left:${lastX}px; top:${lastY}px;">
      <div class="popup-header">
        <div class="title">
          <span>${escapeHtml(title)}</span>
          <span class="hint">拖动标题栏 • 右下角可拖拽缩放</span>
        </div>
        <span class="close-btn" title="关闭">×</span>
      </div>
      <div class="popup-body">${contentHtml}</div>
    </div>
  `).appendTo("body");

  const header = popup.find(".popup-header");

  popup.close = function () {
    popup.trigger("beforeClose");
    popup.fadeOut(120, () => popup.remove());
  };

  popup.find(".close-btn").on("click", () => popup.close());

  let dragging = false, ox = 0, oy = 0;
  header.on("mousedown", (e) => {
    dragging = true;
    ox = e.clientX - popup[0].offsetLeft;
    oy = e.clientY - popup[0].offsetTop;
    header.css("cursor", "grabbing");

    $(document).on("mousemove.popupMove", (e2) => {
      if (!dragging) return;
      lastX = Math.max(6, e2.clientX - ox);
      lastY = Math.max(6, e2.clientY - oy);
      popup.css({ left: `${lastX}px`, top: `${lastY}px` });
    });

    $(document).on("mouseup.popupMove", () => {
      dragging = false;
      header.css("cursor", "grab");
      $(document).off(".popupMove");
    });
  });

  return popup;
}
