import { store } from "../../core/store.js";
import { copyToClipboard } from "../../core/utils.js";
import { genCmp, genCmp2, genSearch, toRgbColor, toAnJianColor } from "./codegen.js";
import { openPoints2New, openPoints2Next } from "./points2.js";

function getRows() {
    const rows = [];
    $(".drawbox .right tbody tr").each((_, tr) => {
        rows.push($(tr).data("data"));
    });
    return rows;
}

export function insertPoint(data, pos) {
    const tr = $("<tr>" + getTRHtml(data) + "</tr>").data("data", data);
    const tbody = $(".drawbox .right tbody");
    if (pos === 0) tbody.prepend(tr);
    else tbody.append(tr);
}

function getTRHtml(data) {
    return `
    <td class="p">${data.x}, ${data.y}</td>
    <td class="c"><span class="cbg" style="display:inline-block;width:12px;height:12px;border-radius:4px;margin-right:3px;border:1px solid rgba(255,255,255,.18);background:${data.color}"></span>${data.color}</td>
    <td><button class="btn sbtn danger">X</button></td>
  `;
}

export function bindPointTableUI() {
    // remove
    $(".drawbox .right").off("click.removePoint").on("click.removePoint", "button", function () {
        $(this).closest("tr").remove();
    });

    // click copy
    $(".drawbox .right").off("click.copyCell").on("click.copyCell", ".p,.c", function () {
        $(".drawbox .right")
            .off("click.copyCell")
            .on("click.copyCell", ".p,.c", async function () {
                const $right = $(".drawbox .right");

                // 清理上一次高亮
                $right.find("td.copied-cell").removeClass("copied-cell flash");
                $right.find("tr.copied-row").removeClass("copied-row");

                // 当前单元格 + 当前行
                const $cell = $(this);
                const $row = $cell.closest("tr");

                $cell.addClass("copied-cell flash");
                $row.addClass("copied-row");

                // 执行复制
                copyToClipboard(this.innerText);

                // flash 动画结束后移除 flash class（保留 copied-cell 高亮，直到下一次点击）
                setTimeout(() => $cell.removeClass("flash"), 600);
            });
    });
}

export function refreshPointColors() {
    const imgObj = store.screenshot.imgObj;
    if (!imgObj) return;
    const items = $(".drawbox .right tbody tr");
    items.each((_, v) => {
        const d = $(v).data("data");
        d.color = imgObj.getPixels(d.x, d.y);
        $(v).html(getTRHtml(d)).data("data", d);
    });
}

export function importCmp(code) {
    $(".drawbox .right tbody").html("");
    const colors = code.trim().replace(/^"+|"+$/g, "").split(",");
    colors.forEach(c => {
        const ps = c.split("|");
        insertPoint({ x: ps[0], y: ps[1], color: toRgbColor(ps[2]) }, 1);
    });
}

export function importCmp2(code) {
    const its = code.trim().replace(/^"+|"+$/g, "").split('","');
    if (its.length !== 2) return alert("格式不对");

    const items = $(".drawbox .right tbody tr");
    if (items.length === 0) return alert("先添加第一个点");

    const first = items.eq(0).data("data");
    $(".drawbox .right tbody").html("");

    insertPoint({ x: first.x, y: first.y, color: toRgbColor(its[0]) }, 1);

    its[1].split(",").forEach(c => {
        const ps = c.split("|");
        insertPoint({
            x: parseInt(ps[0]) + first.x,
            y: parseInt(ps[1]) + first.y,
            color: toRgbColor(ps[2]),
        }, 1);
    });
}

export function bindScreenshotActions(sendCommand, openOCR) {
    $(document).off("click.drawboxAct").on("click.drawboxAct", ".drawbox [data-act]", function () {
        const act = this.dataset.act;

        if (act === "refresh") return sendCommand("screenshot");
        if (act === "getOCR") return openOCR();
        if (act === "getpoints2") return openPoints2New(sendCommand);

        if (act === "load") {
            const input = document.createElement("input");
            input.type = "file";
            input.accept = "image/*";
            input.style.position = "absolute";
            input.style.left = "-999px";
            document.body.appendChild(input);

            input.addEventListener("change", function (e) {
                const reader = new FileReader();
                reader.onload = function () {
                    $('input[type="file"]').remove();
                    // main 会在 ws 回包里 buildImgBox，本地加载这里直接复用 buildImgBox，在 screenshot/index.js 里处理
                    window.__buildImgBoxFromLocal?.(reader.result.toString());
                };
                reader.readAsDataURL(e.target.files[0]);
            });

            input.click();
            return;
        }

        if (act === "download") {
            const name = prompt("输入图片名称:", "screenshot");
            if (name === null) return;
            const a = $("<a>").attr("href", $("#screenJieTu").attr("src")).attr("download", name + ".png").appendTo("body");
            a[0].click(); a.remove();
            return;
        }

        if (act === "copy") {
            $('[name=code]').parent().addClass('copied-badge');
            return copyToClipboard($('[name=code]').val().trim());
        }
        if (act === "copyarea") return copyToClipboard($('[name=area]').val().trim());

        if (act === "empty") {
            $('[name=code]').val("").trigger('input.codeEdit');
            $(".drawbox .right tbody").html("");
            return;
        }

        if (act === "refresh2") return refreshPointColors();

        if (act === "getpoints") {
            const area = $('[name=area]').val().trim().split(",");
            if (area.length === 4) {
                const range = [area[0], area[1], area[2], area[3], $('[name=maincolor]').val().trim(), "#ffffff"];
                sendCommand("getpoints", range);
            } else alert("请指定区域");
            return;
        }

        if (act === "gencode") {
            const mode = $('[name=mode]').val();
            const rows = getRows();
            if (mode === "比色") $('[name=code]').val(genCmp(rows)).trigger('input.codeEdit');
            else if (mode === "比色2") $('[name=code]').val(genCmp2(rows).code).trigger('input.codeEdit');
            else if (mode === "找色") $('[name=code]').val(genSearch(rows)).trigger('input.codeEdit');
            return;
        }

        if (act === "import") {
            const mode = $('[name=mode]').val();
            const oldCode = $('[name=code]').val().trim();
            if (mode === "比色") importCmp(oldCode);
            else importCmp2(oldCode);
            return;
        }

        if (act === "totest" || act === "totest2") {
            doToTest(act, sendCommand);
            return;
        }
    });

    $('[name=code]').off("input.codeEdit").on("input.codeEdit", function () {
        $(this).parent().removeClass('copied-badge');
    });
}

export function buildPoints(payload) {
    if (!(payload && payload.data)) return;
    $(".drawbox .right tbody").html("");
    payload.data.split(",").forEach(c => {
        const ps = c.split("|");
        insertPoint({ x: ps[0], y: ps[1], color: toRgbColor(ps[2]) }, 1);
    });
}

export function buildPoints2(data, onGen, sendCommand) {
    // data: { data: [...] } 结构来自你原协议
    openPoints2Next(data, sendCommand, onGen);
}

function doToTest(act, sendCommand) {
    const mode = $('[name=mode]').val();
    const rows = getRows();

    let code = "";
    let area = "0,0,0,0";

    if (mode === "比色") {
        code = genCmp(rows);
    } else if (mode === "比色2") {
        const d = genCmp2(rows);
        area = d.pos + ",0,0";
        code = d.code;
    } else if (mode === "找色") {
        area = $('[name=area]').val().trim();
        code = genSearch(rows);
    }

    const a = area.split(",");
    if (a.length === 4) {
        const oldCode = $('[name=code]').val().trim();
        if (act === "totest" || oldCode === "") $('[name=code]').val(code).trigger('input.codeEdit');
        else code = oldCode;

        sendCommand("totest", { area: a, mode, code, sim: 0.9 });
    } else {
        alert("请指定区域");
    }
}
