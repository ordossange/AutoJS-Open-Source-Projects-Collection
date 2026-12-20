import { popupWin } from "../../ui/popup.js";
import { store } from "../../core/store.js";

export function openPoints2New(sendCommand) {
  let content = `<div class="column">
    <div class="row"><span class="muted" style="width:74px;">主色</span><input name="maincolor" value="#000000"></div>
    <div class="row"><span class="muted" style="width:74px;">起点坐标</span><input name="startp" value="" placeholder="x,y"></div>
    <div class="row"><span class="muted" style="width:74px;">终点坐标</span><input name="endp" value="" placeholder="x,y"></div>
    <div class="row"><button class="btn primary" data-act="submit">提交</button></div>
  </div>`;

  const popup = popupWin("生成搜索点", content, "360px");
  popup.on("beforeClose", () => (store.screenshot.insertHook = null));

  popup.find('[name=maincolor]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (data) => (t.value = data.color);
  });

  popup.find('[name=startp]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (data) => (t.value = `${data.x},${data.y}`);
  });

  popup.find('[name=endp]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (data) => (t.value = `${data.x},${data.y}`);
  });

  popup.find("[data-act]").on("click", function () {
    if (this.dataset.act !== "submit") return;
    store.screenshot.insertHook = null;

    const p1 = popup.find('[name=startp]').val().split(",");
    const p2 = popup.find('[name=endp]').val().split(",");

    sendCommand("getpoints2", [
      "new",
      popup.find('[name=maincolor]').val().trim(),
      parseInt(p1[0]), parseInt(p1[1]),
      parseInt(p2[0]), parseInt(p2[1]),
    ]);

    popup.close();
  });
}

export function openPoints2Next(data, sendCommand, onGen) {
  let content = `<div class="column">
    <div class="row"><span class="muted" style="width:90px;">主色</span>
      <input style="background:${data.data[0]}" name="maincolor" value="${data.data[0]}" readonly>
    </div>
    <div class="row"><span class="muted" style="width:90px;">颜色数量</span>${data.data[1]}</div>
    <div class="row"><span class="muted" style="width:90px;">新起点坐标</span><input name="startp" value="" placeholder="x,y"></div>
    <div class="row">
      <button class="btn" data-act="gen">生成搜索点</button>
      <button class="btn primary" data-act="submit">提交</button>
    </div>
  </div>`;

  const popup = popupWin("生成搜索点", content, "420px");
  popup.on("beforeClose", () => (store.screenshot.insertHook = null));

  popup.find('[name=startp]').on("click", function () {
    const t = this;
    store.screenshot.insertHook = (d) => (t.value = `${d.x},${d.y}`);
  });

  popup.find("[data-act]").on("click", function () {
    const act = this.dataset.act;
    store.screenshot.insertHook = null;

    if (act === "submit") {
      const p1 = popup.find('[name=startp]').val().split(",");
      sendCommand("getpoints2", ["next", data.data[0], parseInt(p1[0]), parseInt(p1[1]), 0, 0]);
      popup.close();
      return;
    }

    if (act === "gen") {
      onGen?.(data);
      return;
    }
  });
}
