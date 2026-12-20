import { getFolderPath } from "../core/utils.js";
import { store } from "../core/store.js";
import { t, getLang } from "../i18n.js";

export function setStatus(ok, textKey) {
  const st = document.getElementById("statusText");
  if (st){
    st.textContent = t(textKey);
    st.setAttribute('data-i18n', textKey)
  }

  const dot = document.getElementById("dotLog");
  if (dot) {
    dot.classList.remove("ok", "bad");
    dot.classList.add(ok ? "ok" : "bad");
  }
}

export function connectWS(onMessage) {
  const endpoint =
    (location.protocol === "https:" ? "wss" : "ws") +
    "://" +
    location.host +
    getFolderPath(location.pathname) +
    "/gs";

  if (store.ws.socket) {
    try { store.ws.socket.close(); } catch {}
  }

  const ws = new WebSocket(endpoint);
  ws.binaryType = "arraybuffer";
  store.ws.socket = ws;

  setStatus(false, 'status.connecting' + endpoint);

  ws.onopen = () => {
    $("#main_plane").addClass("active");
    store.ws.connecting = true;
    store.ws.successed = true;
    setStatus(true, 'status.connected');

    if (store.ws.lastCmd) {
      const c = store.ws.lastCmd;
      store.ws.lastCmd = null;
      setTimeout(() => sendCommand(c.cmd, c.data, onMessage), 250);
    }
  };

  ws.onclose = () => {
    store.ws.connecting = false;
    setStatus(false, 'status.disconnected');
  };

  ws.onerror = () => {
    store.ws.connecting = false;
    setStatus(false, 'status.error');
  };

  ws.onmessage = (event) => {
    if (event.data instanceof ArrayBuffer) return;

    let data = JSON.parse(event.data);
    if (data.type === "Buffer") {
      const msg = new TextDecoder().decode(new Uint8Array(data.data).buffer);
      data = JSON.parse(msg);
    }

    onMessage?.(data);
  };
}

export function sendCommand(cmd, data, onMessage = window.__onWSMessage) {
  if (cmd === "getLog") store.log.can = false;

  if (!store.ws.connecting) {
    if (store.ws.successed) {
      store.ws.lastCmd = { cmd, data };
      connectWS(onMessage);
    }
    return;
  }

  let target = document.getElementById("target_device")?.value;
  if (cmd === "getList") target = "xxxx";
  if (!target) return;

  console.time(cmd);
  store.ws.socket.send(JSON.stringify({ command: cmd, target_id: target, data }));

  if (target !== "xxxx") window.location.hash = target;
}
