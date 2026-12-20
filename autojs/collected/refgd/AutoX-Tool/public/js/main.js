import { store } from "./core/store.js";
import { initContextMenu } from "./ui/contextMenu.js";
import { connectWS, sendCommand, setStatus } from "./net/ws.js";

import { buildLog, initAutoLog } from "./features/log.js";
import { initScreenshot, buildImgBox, buildPoints, buildPoints2 } from "./features/screenshot/index.js";
import { buildNodesBox, initNodesUI } from "./features/nodes/index.js";
import { openOCR, buildOCR, buildOCRParam } from "./features/ocr/index.js";
import { buildList, buildShots, buildJsonLog, buildResults } from "./features/misc.js";
import { initTools } from "./features/tools/hashdraw.js";

import { applyI18n, getLang, setLang } from "./i18n.js";

// 让 ws.js 在重连时能拿到统一 handler
window.__onWSMessage = onWSMessage;

function onWSMessage(msg) {
    try { console.timeEnd(msg.command); } catch { }

    switch (msg.command) {
        case "getLog":
            buildLog(msg.data);
            store.log.can = true;
            break;

        case "cleanLog":
            document.getElementById("tab1").checked = true;
            document.getElementById("rizhi").innerHTML = "";
            break;

        case "screenshot":
            buildImgBox("data:image/png;base64," + msg.data.base64, sendCommand, () => openOCR(sendCommand));
            break;

        case "getnodes":
            buildNodesBox(msg.data);
            break;

        case "getList":
            buildList(msg.msg);
            break;

        case "listShots":
            buildShots(msg.data.data, sendCommand);
            break;

        case "getShot":
            if (msg.data?.base64) {
                buildImgBox("data:image/png;base64," + msg.data.base64, sendCommand, () => openOCR(sendCommand));
            }
            break;

        case "getpoints":
            buildPoints(msg.data);
            break;

        case "getpoints2":
            // gen callback：生成点/写入右侧表&code
            buildPoints2(
                msg.data,
                (data) => {
                    // data.data[2] 格式：你原协议
                    if (data.data?.[2]?.length > 1) {
                        $(".drawbox .right tbody").html("");
                        $('[name=mode]').val("找色");

                        const first = data.data[2][0];
                        const its = [];
                        data.data[2].forEach((d, k) => {
                            if (k > 0) its.push((d[0] - first[0]) + "|" + (d[1] - first[1]) + "|" + d[3]);
                            // insertPoint 由 points.js 内部使用（此处直接复用 UI：模拟 click 注入也行）
                            // 这里直接复用 screenshot 的点击插入逻辑：手动触发
                            const color = "#" + d[3].substr(4, 2) + d[3].substr(2, 2) + d[3].substr(0, 2);
                            $(".drawbox .right tbody").append(
                                $("<tr></tr>").html(`
                  <td class="p">${d[4]}, ${d[5]}</td>
                  <td class="c"><span class="cbg" style="display:inline-block;width:12px;height:12px;border-radius:4px;margin-right:6px;border:1px solid rgba(255,255,255,.18);background:${color}"></span>${color}</td>
                  <td><button class="btn sbtn danger">X</button></td>
                `).data("data", { x: d[4], y: d[5], color })
                            );
                        });

                        $('[name=code]').val('"' + first[3] + '","' + its.join(",") + '"');
                    }
                },
                sendCommand
            );
            break;

        case "getOCR":
            buildOCR(msg.data);
            break;

        case "getOCRParam":
            buildOCRParam(msg.data);
            break;

        case "totest":
            buildResults(msg.data);
            break;

        case "test":
            buildJsonLog(msg.data);
            break;

        case "error":
            alert(msg.msg);
            break;
    }
}

function bindTopbar() {
    document.getElementById("btnGetLog")?.addEventListener("click", () => sendCommand("getLog"));
    document.getElementById("btnCleanLog")?.addEventListener("click", () => sendCommand("cleanLog"));
    document.getElementById("btnShot")?.addEventListener("click", () => sendCommand("screenshot"));
    document.getElementById("btnList")?.addEventListener("click", () => sendCommand("getList"));
    document.getElementById("btnListShots")?.addEventListener("click", () => sendCommand("listShots"));

    document.getElementById("btnRunCode")?.addEventListener("click", () => {
        const code = document.getElementById("testcode").value.trim();
        sendCommand("test", { code });
    });
}

function boot() {
    // hash -> device id
    if (location.hash.length > 5) {
        const dev = document.getElementById("target_device");
        if (dev) dev.value = location.hash.substring(1);
    }

    applyI18n(getLang());

    document.getElementById("btnLang")?.addEventListener("click", () => {
        const cur = getLang();
        setLang(cur === "zh" ? "en" : "zh");
    });

    initContextMenu();
    initAutoLog(sendCommand);
    initScreenshot(sendCommand, () => openOCR(sendCommand));
    initNodesUI(sendCommand);
    initTools();

    bindTopbar();

    setStatus(false, "未连接");
    connectWS(onWSMessage);
}

boot();
