// js/vendor/magnifier/magnifier.js
// ✅ single-glass: reuse one glass DOM across all magnify() calls
let _glassSingleton = null; // { glass, infoBox, glassCanvas, glassCtx, glassData, pixelCount, scale }

export function magnify(opt) {
    let pixelCount = 15;
    let scale = 12;

    let canvas, canvasCtx;
    let naturalWidth, naturalHeight;
    let inited = false;

    let halfCount = Math.floor(pixelCount / 2);
    let options = opt;
    let processing = false;

    // ----- create/reuse glass singleton -----
    const G = getOrCreateGlass(pixelCount, scale);
    const glass = G.glass;
    const infoBox = G.infoBox;

    // if pixelCount/scale changed, rebuild canvas buffer once
    if (G.pixelCount !== pixelCount || G.scale !== scale) {
        rebuildGlass(G, pixelCount, scale);
    }

    const functions = {
        getPixels(x, y) {
            try {
                const pixelData = canvasCtx.getImageData(x, y, 1, 1).data;
                return getColor(pixelData);
            } catch {
                return "#000000";
            }
        },
    };

    if (!options.events) options.events = {};

    const loader = new Image();
    loader.onload = () => imgLoaded(options.img, loader);
    loader.src = options.img.src;

    return functions;

    function imgLoaded(img, loader) {
        if (inited) return;
        inited = true;

        naturalWidth = loader.naturalWidth;
        naturalHeight = loader.naturalHeight;

        // full-resolution canvas for sampling pixels
        canvas = document.createElement("canvas");
        canvas.width = naturalWidth;
        canvas.height = naturalHeight;
        canvasCtx = canvas.getContext("2d", { willReadFrequently: true });
        canvasCtx.drawImage(loader, 0, 0, naturalWidth, naturalHeight);

        // selection/draw state
        let drawbox = null;
        let point1 = null;
        let lastEPos = null;

        // --- pointer robustness: capture + window fallback ---
        let activePointerId = null;
        let onWinUp = null;
        let onWinCancel = null;

        function cleanupGlobalPointer() {
            if (onWinUp) window.removeEventListener("pointerup", onWinUp, true);
            if (onWinCancel) window.removeEventListener("pointercancel", onWinCancel, true);
            onWinUp = null;
            onWinCancel = null;
            activePointerId = null;
        }

        function ensureDrawbox() {
            if (drawbox) return;
            const host = options.handle.parentElement; // typically .shot-preview
            drawbox = $('<div class="img-magnifier-draw"></div>').appendTo(host);
        }

        // --- events ---
        options.handle.addEventListener("pointerenter", (e) => {
            options.handle.focus?.();
            updatePos(e);
        });

        options.handle.addEventListener("pointerleave", () => {
            if (processing) return; // do not end selection on fast leave
            options.handle.blur?.();
            glass.className = "img-magnifier-glass";
            lastEPos = null;
        });

        options.handle.addEventListener("pointerdown", (e) => {
            activePointerId = e.pointerId;

            if (options.handle.setPointerCapture) {
                try { options.handle.setPointerCapture(e.pointerId); } catch { }
            }

            cleanupGlobalPointer();
            onWinUp = (ev) => {
                if (activePointerId !== ev.pointerId) return;

                if (options.handle.releasePointerCapture) {
                    try { options.handle.releasePointerCapture(ev.pointerId); } catch { }
                }

                mouseUp(ev);
                cleanupGlobalPointer();
            };
            onWinCancel = (ev) => {
                if (activePointerId !== ev.pointerId) return;

                processing = false;
                if (drawbox) { drawbox.remove(); drawbox = null; }
                glass.className = "img-magnifier-glass";
                cleanupGlobalPointer();
            };

            window.addEventListener("pointerup", onWinUp, true);
            window.addEventListener("pointercancel", onWinCancel, true);

            processing = true;

            if (!lastEPos) lastEPos = makePosFromEvent(e);
            point1 = { x: lastEPos.x, y: lastEPos.y, rx: lastEPos.rx, ry: lastEPos.ry };

            e.preventDefault();
        });

        options.handle.addEventListener("pointerup", (e) => {
            if (options.handle.releasePointerCapture) {
                try { options.handle.releasePointerCapture(e.pointerId); } catch { }
            }
            mouseUp(e);
            cleanupGlobalPointer();
        });

        options.handle.addEventListener("pointercancel", (e) => {
            if (activePointerId !== null && e.pointerId !== activePointerId) return;
            processing = false;
            if (drawbox) { drawbox.remove(); drawbox = null; }
            glass.className = "img-magnifier-glass";
            cleanupGlobalPointer();
        });

        options.handle.addEventListener("lostpointercapture", () => {
            // no-op; window fallback will close
        });

        options.handle.addEventListener("pointermove", (e) => mouseMove(e));
        options.handle.addEventListener("keyup", (e) => keyUp(e));

        options.handle.addEventListener("contextmenu", (e) => {
            e.preventDefault();
            if (options.events.menu && lastEPos) imgClick(lastEPos, options.events.menu);
            return false;
        });

        window.addEventListener("keydown", (e) => {
            if (lastEPos && [32, 37, 38, 39, 40].includes(e.keyCode)) e.preventDefault();
        }, false);

        // --- behaviors ---
        function mouseUp(e) {
            processing = false;

            if (drawbox) {
                drawbox.remove();
                drawbox = null;

                if (options.events.area && lastEPos && point1) {
                    const pos = lastEPos;
                    options.events.area(
                        Math.min(point1.x, pos.x),
                        Math.min(point1.y, pos.y),
                        Math.max(point1.x, pos.x),
                        Math.max(point1.y, pos.y),
                    );
                }
            } else {
                if (options.events.click && lastEPos) imgClick(lastEPos, options.events.click);
            }

            updatePos(e);
        }

        function mouseMove(e) {
            if (processing) e.preventDefault();

            lastEPos = makePosFromEvent(e);
            updatePos(e);

            if (drawbox) drawGlass(point1.x, point1.y, lastEPos.x, lastEPos.y);
            else drawGlass(-1, -1, lastEPos.x, lastEPos.y);

            if (processing && options.events.area && point1) areaMove(lastEPos);
        }

        function keyUp(e) {
            e.preventDefault();
            if (!lastEPos) return;

            switch (e.keyCode) {
                case 37: lastEPos.x -= 1; break;
                case 38: lastEPos.y -= 1; break;
                case 39: lastEPos.x += 1; break;
                case 40: lastEPos.y += 1; break;
                case 32:
                    if (options.events.click) imgClick(lastEPos, options.events.click);
                    return;
            }

            if (drawbox) drawGlass(point1.x, point1.y, lastEPos.x, lastEPos.y);
            else drawGlass(-1, -1, lastEPos.x, lastEPos.y);

            if (drawbox && point1) areaMove(lastEPos);
        }

        function makePosFromEvent(e) {
            const pos = getCursorPos(e);
            return {
                clientX: e.clientX,
                clientY: e.clientY,
                x: pos.x,
                y: pos.y,
                rx: pos.rx,
                ry: pos.ry,
            };
        }

        // limit draw box to image edge (display coords)
        function areaMove(pos) {
            if (!point1) return;

            const rect = options.img.getBoundingClientRect();
            const maxX = rect.width;
            const maxY = rect.height;

            let left = Math.min(point1.rx, pos.rx);
            let top = Math.min(point1.ry, pos.ry);
            let right = Math.max(point1.rx, pos.rx);
            let bottom = Math.max(point1.ry, pos.ry);

            left = clamp(left, 0, maxX);
            top = clamp(top, 0, maxY);
            right = clamp(right, 0, maxX);
            bottom = clamp(bottom, 0, maxY);

            const w = Math.max(0, right - left);
            const h = Math.max(0, bottom - top);

            const dx = pos.rx - point1.rx;
            const dy = pos.ry - point1.ry;
            if (!drawbox && Math.abs(dx) <= 5 && Math.abs(dy) <= 5) return;

            ensureDrawbox();
            drawbox.css({ left: left + "px", top: top + "px", width: w + "px", height: h + "px" });
        }

        function updatePos(e) {
            let x = e.clientX + 10;
            let y = e.clientY + 10;

            const gw = glass.offsetWidth || (pixelCount * scale);
            const gh = glass.offsetHeight || (pixelCount * scale + 28);

            if (x + gw > window.innerWidth) x = e.clientX - 10 - gw;
            if (y + gh > window.innerHeight) y = e.clientY - 10 - gh;

            glass.style.left = x + "px";
            glass.style.top = y + "px";
            glass.className = "img-magnifier-glass show";
        }

        function drawGlass(sx, sy, dx, dy) {
            let info;
            if (sx >= 0) {
                info =
                    `x1: ${sx}, y1: ${sy}` +
                    `<br>x2: ${dx}, y2: ${dy}` +
                    `<br>w: ${Math.abs(dx - sx)}, h: ${Math.abs(dy - sy)}`;
            } else {
                info = `x: ${dx}, y: ${dy}`;
            }

            let tx = dx - halfCount;
            let ty = dy - halfCount;

            let fx1 = 0, fy1 = 0, fx2 = pixelCount, fy2 = pixelCount;

            if (tx < 0) { tx = 0; fx1 = halfCount - dx; }
            else if (dx + halfCount > naturalWidth) { fx2 = naturalWidth - dx + halfCount; }

            if (ty < 0) { ty = 0; fy1 = halfCount - dy; }
            else if (dy + halfCount > naturalHeight) { fy2 = naturalHeight - dy + halfCount; }

            if (fx2 < 1 || fy2 < 1) {
                infoBox.innerHTML = info + '<br><span class="cbg" style="background:#000000"></span>#000000';
                return;
            }

            let pixelData;
            try {
                pixelData = canvasCtx.getImageData(tx, ty, fx2, fy2).data;
            } catch {
                infoBox.innerHTML = info + '<br><span class="cbg" style="background:#000000"></span>#000000';
                return;
            }

            let colorData = [0, 0, 0, 0];
            const glassData = G.glassData; // singleton buffer

            for (let row = 0; row < pixelCount; row++) {
                for (let col = 0; col < pixelCount; col++) {
                    const c = col - fx1;
                    const r = row - fy1;

                    let sourcePixel;
                    if (r >= 0 && c >= 0 && r <= fy2 && c <= fx2) {
                        sourcePixel = [
                            pixelData[(r * fx2 + c) * 4 + 0],
                            pixelData[(r * fx2 + c) * 4 + 1],
                            pixelData[(r * fx2 + c) * 4 + 2],
                            pixelData[(r * fx2 + c) * 4 + 3],
                        ];
                    } else {
                        sourcePixel = [0, 0, 0, 0];
                    }

                    if (col === halfCount && row === halfCount) colorData = sourcePixel;

                    for (let yy = 0; yy < scale; yy++) {
                        const destRow = row * scale + yy;
                        for (let xx = 0; xx < scale; xx++) {
                            const destCol = col * scale + xx;
                            const base = (destRow * glassData.width + destCol) * 4;
                            glassData.data[base + 0] = sourcePixel[0];
                            glassData.data[base + 1] = sourcePixel[1];
                            glassData.data[base + 2] = sourcePixel[2];
                            glassData.data[base + 3] = sourcePixel[3];
                        }
                    }
                }
            }

            G.glassCtx.putImageData(glassData, 0, 0);

            requestAnimationFrame(() => {
                const c = getColor(colorData);
                infoBox.innerHTML = info + `<br><span class="cbg" style="background:${c}"></span>${c}`;
            });
        }

        function getCursorPos(e) {
            const rect = options.img.getBoundingClientRect();

            const x = e.clientX - rect.left;
            const y = e.clientY - rect.top;

            let nx = Math.round(naturalWidth * (x / rect.width));
            let ny = Math.round(naturalHeight * (y / rect.height));

            nx = clamp(nx, 0, naturalWidth - 1);
            ny = clamp(ny, 0, naturalHeight - 1);

            return {
                x: nx,
                y: ny,
                rx: clamp(x, 0, rect.width),
                ry: clamp(y, 0, rect.height),
            };
        }

        function imgClick(pos, cb) {
            cb(pos, { x: pos.x, y: pos.y, color: functions.getPixels(pos.x, pos.y) });
        }
    }
}

// ---------- singleton helpers ----------
function getOrCreateGlass(pixelCount, scale) {
    if (_glassSingleton) return _glassSingleton;

    const glass = document.createElement("div");
    glass.className = "img-magnifier-glass";

    const container = document.createElement("div");
    container.className = "img-magnifier-container";

    const point = document.createElement("div");
    point.className = "img-magnifier-point";
    point.style.cssText = `width:${scale}px;height:${scale}px;`;
    container.appendChild(point);

    const glassCanvas = document.createElement("canvas");
    glassCanvas.width = pixelCount * scale;
    glassCanvas.height = pixelCount * scale;
    container.appendChild(glassCanvas);

    glass.appendChild(container);

    const infoBox = document.createElement("div");
    infoBox.className = "img-magnifier-info";
    infoBox.innerHTML = "x: , y:";
    glass.appendChild(infoBox);

    document.body.appendChild(glass);

    const glassCtx = glassCanvas.getContext("2d", { willReadFrequently: true });
    const glassData = glassCtx.getImageData(0, 0, glassCanvas.width, glassCanvas.height);

    _glassSingleton = { glass, infoBox, glassCanvas, glassCtx, glassData, pixelCount, scale };
    return _glassSingleton;
}

function rebuildGlass(G, pixelCount, scale) {
    // update center point size
    const point = G.glass.querySelector(".img-magnifier-point");
    if (point) point.style.cssText = `width:${scale}px;height:${scale}px;`;

    // resize canvas
    G.glassCanvas.width = pixelCount * scale;
    G.glassCanvas.height = pixelCount * scale;

    // refresh ctx + buffer
    G.glassCtx = G.glassCanvas.getContext("2d", { willReadFrequently: true });
    G.glassData = G.glassCtx.getImageData(0, 0, G.glassCanvas.width, G.glassCanvas.height);

    G.pixelCount = pixelCount;
    G.scale = scale;
}

// ---------- utils ----------
function clamp(v, min, max) {
    return v < min ? min : (v > max ? max : v);
}

function getColor(p) {
    const c = ((p[0] << 16) | (p[1] << 8) | p[2]).toString(16);
    return "#" + ("000000" + c).slice(-6);
}
