import { store } from "../../core/store.js";
import { setTab } from "../../ui/tabs.js";
import { showContextMenu, setContextMenuHandler } from "../../ui/contextMenu.js";
import { magnify } from "../../vendor/magnifier/magnifier.js";

import { insertPoint, bindPointTableUI, bindScreenshotActions, buildPoints, buildPoints2 } from "./points.js";
import { toRgbColor } from "./codegen.js";

export function initScreenshot(sendCommand, openOCR) {
    // context menu: insert point actions
    setContextMenuHandler((act, data) => {
        if (act === "insert1") insertPoint(data, 0);
        if (act === "insert2") insertPoint(data, 1);
    });

    bindPointTableUI();
    bindScreenshotActions(sendCommand, openOCR);

    // local load bridge (used by points.js)
    window.__buildImgBoxFromLocal = (imgData) => buildImgBox(imgData, sendCommand, openOCR);
}

export function buildImgBox(imgData, sendCommand, openOCR) {
    setTab("tab2");

    const root = document.querySelector(".drawbox .mid .shot-preview");
    root.innerHTML = `<div class="cover" tabindex="0"></div><img id="screenJieTu" src="${imgData}" />`;

    const cover = root.querySelector(".cover");
    const img = root.querySelector("#screenJieTu");

    store.screenshot.imgObj = magnify({
        img,
        handle: cover,
        events: {
            click(_e, data) {
                if (store.screenshot.insertHook) { store.screenshot.insertHook(data); return; }
                insertPoint(data, 1);
            },
            area(x1, y1, x2, y2) {
                if (store.screenshot.insertHook) { store.screenshot.insertHook([x1, y1, x2, y2]); return; }
                document.querySelector('[name=area]').value = `${x1},${y1},${x2},${y2}`;
            },
            menu(e, data) {
                store.screenshot.lastData = data;
                showContextMenu(e.clientX, e.clientY);
            }
        }
    });

    // ensure bindings available even when screenshot replaces DOM
    bindPointTableUI();
    bindScreenshotActions(sendCommand, openOCR);
}

export { buildPoints, buildPoints2 };
