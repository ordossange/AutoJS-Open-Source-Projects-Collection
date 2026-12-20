"ui";
/**
 * K50 Mirror - AutoJs6 Phone Agent
 * Runs on Redmi K50 (MIUI / HyperOS) inside AutoJs6.
 */

var ServerSocket = java.net.ServerSocket;
var Socket = java.net.Socket;
var InetSocketAddress = java.net.InetSocketAddress;
var DatagramSocket = java.net.DatagramSocket;
var DatagramPacket = java.net.DatagramPacket;
var InetAddress = java.net.InetAddress;
var NetworkInterface = java.net.NetworkInterface;
var DataInputStream = java.io.DataInputStream;
var DataOutputStream = java.io.DataOutputStream;
var BufferedInputStream = java.io.BufferedInputStream;
var BufferedOutputStream = java.io.BufferedOutputStream;
var Context = android.content.Context;
var PowerManager = android.os.PowerManager;
var WifiManager = android.net.wifi.WifiManager;
var Build = android.os.Build;

var Proto = (typeof K50Protocol !== "undefined") ? K50Protocol : require("./lib/protocol.js");
var Caps = (typeof K50Capabilities !== "undefined") ? K50Capabilities : require("./lib/capabilities.js");
var StreamerMod = (typeof K50Streamer !== "undefined") ? K50Streamer : require("./lib/streamer.js");
var TouchMod = (typeof K50TouchInput !== "undefined") ? K50TouchInput : require("./lib/touch_input.js");
var FileRecvMod = (typeof K50FileReceiver !== "undefined") ? K50FileReceiver : require("./lib/file_receiver.js");

var PACKET = Proto.PACKET;
var storage = storages.create("k50_mirror_cfg_v1");

function generatePin() {
  return String(Math.floor(100000 + Math.random() * 900000));
}

var cfg = {
  port: Number(storage.get("port", Proto.DEFAULT_TCP_PORT)) || Proto.DEFAULT_TCP_PORT,
  pin: String(storage.get("pin", "")) || generatePin(),
  autoStart: !!storage.get("autoStart", false),
  showPill: storage.get("showPill", true) !== false,
  reverseMacIp: String(storage.get("reverseMacIp", ""))
};
storage.put("pin", cfg.pin);

var streamer = StreamerMod.createStreamer(Caps);
var touchInput = TouchMod.createTouchInput(Caps);
var fileReceiver = FileRecvMod.createFileReceiver();

var serviceRunning = false;
var tcpServerSocket = null;
var udpSocket = null;
var activeSocket = null;
var activeWriter = null;
var wakeLock = null;
var wifiLock = null;
var pillWindow = null;
var connectedMacName = "";
var lastStatusText = "未启动服务";

function getWlanIp() {
  try {
    var ifaces = NetworkInterface.getNetworkInterfaces();
    var fallback = "";
    while (ifaces && ifaces.hasMoreElements()) {
      var iface = ifaces.nextElement();
      if (!iface || iface.isLoopback() || !iface.isUp()) continue;
      var name = String(iface.getName() || "").toLowerCase();
      var addrs = iface.getInetAddresses();
      while (addrs && addrs.hasMoreElements()) {
        var addr = addrs.nextElement();
        if (addr instanceof java.net.Inet4Address && !addr.isLoopbackAddress()) {
          var host = String(addr.getHostAddress() || "");
          if (name.indexOf("wlan") === 0 || name.indexOf("ap") === 0) {
            return host;
          }
          if (!fallback) fallback = host;
        }
      }
    }
    if (fallback) return fallback;
  } catch (e) {}

  try {
    var wm = context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
    if (wm) {
      var ipInt = wm.getConnectionInfo().getIpAddress();
      if (ipInt !== 0) {
        return (ipInt & 0xff) + "." + ((ipInt >> 8) & 0xff) + "." + ((ipInt >> 16) & 0xff) + "." + ((ipInt >> 24) & 0xff);
      }
    }
  } catch (e2) {}
  return "0.0.0.0";
}

function getBatteryInfo() {
  var level = -1;
  var charging = false;
  try {
    level = device.getBattery();
  } catch (e) {}
  try {
    charging = !!device.isCharging();
  } catch (e2) {}
  return { battery: level, charging: charging };
}

function acquireLocks() {
  try {
    var pm = context.getSystemService(Context.POWER_SERVICE);
    if (pm && !wakeLock) {
      wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "K50Mirror:WakeLock");
      wakeLock.setReferenceCounted(false);
      wakeLock.acquire();
    }
  } catch (e) {}
  try {
    var wm = context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
    if (wm && !wifiLock) {
      var mode = WifiManager.WIFI_MODE_FULL_HIGH_PERF || WifiManager.WIFI_MODE_FULL;
      wifiLock = wm.createWifiLock(mode, "K50Mirror:WifiLock");
      wifiLock.setReferenceCounted(false);
      wifiLock.acquire();
    }
  } catch (e2) {}
}

function releaseLocks() {
  try { if (wakeLock && wakeLock.isHeld()) wakeLock.release(); } catch (e) {}
  wakeLock = null;
  try { if (wifiLock && wifiLock.isHeld()) wifiLock.release(); } catch (e2) {}
  wifiLock = null;
}

function updatePill(text, colorHex) {
  ui.run(function () {
    if (pillWindow && pillWindow.pillText) {
      pillWindow.pillText.setText(text);
      if (colorHex) pillWindow.pillDot.setTextColor(colors.parseColor(colorHex));
    }
  });
}

function ensurePill() {
  if (!cfg.showPill || !Caps.hasOverlayPermission() || pillWindow) return;
  try {
    pillWindow = floaty.rawWindow(
      <horizontal id="pillBox" bg="#CC111622" padding="10 5" gravity="center_vertical">
        <text id="pillDot" text="● " textColor="#38BDF8" textSize="11sp" />
        <text id="pillText" text="K50 镜像待机" textColor="#E2E8F0" textSize="11sp" />
      </horizontal>
    );
    pillWindow.setPosition(24, 160);
    pillWindow.setTouchable(true);
    pillWindow.pillBox.setOnClickListener(function () {
      toast("K50 镜像状态: " + lastStatusText);
    });
  } catch (e) {
    pillWindow = null;
  }
}

function closePill() {
  if (pillWindow) {
    try { pillWindow.close(); } catch (e) {}
    pillWindow = null;
  }
}

function buildDeviceInfo() {
  var capSummary = Caps.getSummary(streamer.isCaptureReady());
  var bat = getBatteryInfo();
  return {
    model: String(Build.MODEL || "Redmi K50"),
    brand: String(Build.BRAND || "Redmi"),
    androidVersion: capSummary.androidVersion,
    sdkInt: capSummary.sdkInt,
    width: Number(device.width) || 1440,
    height: Number(device.height) || 3200,
    rotation: 0,
    appVersion: "1.0.0",
    battery: bat.battery,
    charging: bat.charging,
    ip: getWlanIp(),
    port: cfg.port,
    capabilities: capSummary
  };
}

function closeActiveClient() {
  streamer.stop();
  touchInput.resetDragState();
  fileReceiver.abort();
  connectedMacName = "";
  activeWriter = null;
  if (activeSocket) {
    try { activeSocket.close(); } catch (e) {}
    activeSocket = null;
  }
}

function handleAuthorizedSession(socket) {
  closeActiveClient();
  activeSocket = socket;
  try {
    socket.setTcpNoDelay(true);
    socket.setSoTimeout(30000);
  } catch (e) {}

  var dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
  var dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
  var writer = Proto.createPacketWriter(dos);
  activeWriter = writer;

  var authed = false;

  try {
    while (serviceRunning && !socket.isClosed()) {
      var pkt = Proto.readNextPacket(dis);
      var type = pkt.type;

      if (!authed) {
        if (type !== PACKET.AUTH_REQ) {
          writer.sendJson(PACKET.AUTH_RES, { ok: false, reason: "Authentication required" });
          break;
        }
        var authBody = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        if (String(authBody.token || "") !== cfg.pin) {
          writer.sendJson(PACKET.AUTH_RES, { ok: false, reason: "配对码 (PIN) 不匹配" });
          break;
        }
        authed = true;
        connectedMacName = String(authBody.clientName || "Mac");
        lastStatusText = "已连接 " + connectedMacName;
        updatePill("镜像中 · " + connectedMacName, "#34D399");
        refreshUiStatus();

        writer.sendJson(PACKET.AUTH_RES, {
          ok: true,
          deviceInfo: buildDeviceInfo()
        });

        streamer.start(
          writer,
          function (level, message) {
            try {
              writer.sendJson(PACKET.STATUS_EVENT, {
                level: level,
                message: message,
                deviceInfo: buildDeviceInfo()
              });
            } catch (eSend) {}
          },
          function () {
            try { socket.close(); } catch (eClose) {}
          }
        );
        continue;
      }

      if (type === PACKET.PING) {
        var pingObj = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var bat = getBatteryInfo();
        writer.sendJson(PACKET.PONG, {
          t: pingObj.t || Date.now(),
          battery: bat.battery,
          charging: bat.charging,
          screenOn: !!device.isScreenOn(),
          fps: streamer.getFps(),
          capabilities: Caps.getSummary(streamer.isCaptureReady())
        });
      } else if (type === PACKET.TOUCH) {
        touchInput.handleTouch(JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}"));
      } else if (type === PACKET.NAV) {
        var navMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var navOk = touchInput.handleNav(navMsg);
        writer.sendJson(PACKET.ACK, { id: navMsg.id, ok: navOk, action: "nav:" + navMsg.action });
      } else if (type === PACKET.TEXT) {
        var textMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var txtOk = touchInput.handleText(textMsg);
        writer.sendJson(PACKET.ACK, { id: textMsg.id, ok: txtOk, action: "text" });
      } else if (type === PACKET.STREAM_CFG) {
        var scfg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        streamer.updateConfig(scfg);
        writer.sendJson(PACKET.ACK, { ok: true, action: "stream_cfg", data: streamer.getConfig() });
      } else if (type === PACKET.CLIPBOARD) {
        var clipMsg = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        if (clipMsg.action === "set" && clipMsg.text != null) {
          try { setClip(String(clipMsg.text)); } catch (eClip) {}
          writer.sendJson(PACKET.ACK, { id: clipMsg.id, ok: true, action: "clipboard_set" });
        } else if (clipMsg.action === "get") {
          var curClip = "";
          try { curClip = String(getClip() || ""); } catch (eGetClip) {}
          writer.sendJson(PACKET.CLIPBOARD_PUSH, { text: curClip });
        }
      } else if (type === PACKET.FILE_START) {
        var fStart = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var fRes = fileReceiver.start(fStart);
        writer.sendJson(PACKET.ACK, { id: fStart.id, ok: fRes.ok, action: "file_start", data: fRes });
      } else if (type === PACKET.FILE_CHUNK) {
        fileReceiver.writeChunk(pkt.payload);
      } else if (type === PACKET.FILE_END) {
        var fEnd = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        var endRes = fileReceiver.finish();
        if (endRes.ok) {
          toast("已收到文件: " + endRes.name);
        }
        writer.sendJson(PACKET.ACK, { id: fEnd.id, ok: endRes.ok, action: "file_end", data: endRes });
      } else if (type === PACKET.SCRIPT_CMD) {
        var cmdObj = JSON.parse(Proto.bytesToUtf8(pkt.payload) || "{}");
        handleScriptCmd(cmdObj, writer);
      }
    }
  } catch (err) {
    // Connection closed or timeout
  } finally {
    if (activeSocket === socket) {
      closeActiveClient();
      lastStatusText = serviceRunning ? "等待 Mac 连接 (" + getWlanIp() + ":" + cfg.port + ")" : "未启动服务";
      updatePill(serviceRunning ? "K50 镜像待机" : "已停止", serviceRunning ? "#38BDF8" : "#94A3B8");
      refreshUiStatus();
    } else {
      try { socket.close(); } catch (eClose2) {}
    }
  }
}

function handleScriptCmd(cmdObj, writer) {
  var action = String(cmdObj.action || "");
  if (action === "status") {
    writer.sendJson(PACKET.ACK, {
      id: cmdObj.id,
      ok: true,
      action: "script_status",
      data: {
        runningCount: engines.all().length,
        deviceInfo: buildDeviceInfo()
      }
    });
  } else if (action === "stop_others") {
    var me = engines.myEngine();
    var all = engines.all();
    var stopped = 0;
    for (var i = 0; i < all.length; i++) {
      if (all[i].getId() !== me.getId()) {
        all[i].forceStop();
        stopped++;
      }
    }
    writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: true, action: "stop_others", data: { stopped: stopped } });
  } else if (action === "exec" && cmdObj.code) {
    try {
      engines.execScript("K50MirrorRemoteTask", String(cmdObj.code));
      writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: true, action: "exec" });
    } catch (e) {
      writer.sendJson(PACKET.ACK, { id: cmdObj.id, ok: false, action: "exec", message: String(e) });
    }
  }
}

function startUdpDiscoveryLoop() {
  threads.start(function () {
    try {
      udpSocket = new DatagramSocket(Proto.DEFAULT_UDP_PORT);
      udpSocket.setBroadcast(true);
      udpSocket.setSoTimeout(3000);
      var buf = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 1024);

      while (serviceRunning) {
        try {
          var pkt = new DatagramPacket(buf, buf.length);
          udpSocket.receive(pkt);
          var msg = String(new java.lang.String(pkt.getData(), 0, pkt.getLength(), "UTF-8")).trim();
          if (msg.indexOf(Proto.DISCOVERY_MAGIC) === 0) {
            var replyObj = {
              magic: Proto.DISCOVERY_MAGIC,
              name: String(Build.MODEL || "Redmi K50"),
              brand: String(Build.BRAND || "Redmi"),
              ip: getWlanIp(),
              port: cfg.port,
              width: Number(device.width) || 1440,
              height: Number(device.height) || 3200,
              busy: !!activeSocket
            };
            var replyBytes = Proto.utf8Bytes(JSON.stringify(replyObj));
            var replyPkt = new DatagramPacket(replyBytes, replyBytes.length, pkt.getAddress(), pkt.getPort());
            udpSocket.send(replyPkt);
          }
        } catch (timeoutOrErr) {}
      }
    } catch (e) {
      console.error("UDP discovery error: " + e);
    } finally {
      if (udpSocket) {
        try { udpSocket.close(); } catch (eClose) {}
        udpSocket = null;
      }
    }
  });
}

function startTcpServerLoop() {
  threads.start(function () {
    try {
      tcpServerSocket = new ServerSocket();
      tcpServerSocket.setReuseAddress(true);
      tcpServerSocket.bind(new InetSocketAddress(cfg.port));
      lastStatusText = "等待 Mac 连接 (" + getWlanIp() + ":" + cfg.port + ")";
      updatePill("K50 镜像待机", "#38BDF8");
      refreshUiStatus();

      while (serviceRunning) {
        try {
          var client = tcpServerSocket.accept();
          threads.start(function () {
            handleAuthorizedSession(client);
          });
        } catch (acceptErr) {
          if (serviceRunning) sleep(200);
        }
      }
    } catch (err) {
      lastStatusText = "端口监听失败: " + err;
      serviceRunning = false;
      refreshUiStatus();
    } finally {
      if (tcpServerSocket) {
        try { tcpServerSocket.close(); } catch (eClose) {}
        tcpServerSocket = null;
      }
    }
  });
}

function connectReverseToMac(macIp) {
  if (!macIp) {
    toast("请先填写 Mac 的局域网 IP");
    return;
  }
  storage.put("reverseMacIp", macIp);
  threads.start(function () {
    try {
      if (!serviceRunning) {
        startService();
        sleep(300);
      }
      var sock = new Socket();
      sock.connect(new InetSocketAddress(macIp, Proto.DEFAULT_REVERSE_TCP_PORT), 5000);
      handleAuthorizedSession(sock);
    } catch (e) {
      toast("连接 Mac 失败: " + e);
    }
  });
}

function startService() {
  if (serviceRunning) return;
  serviceRunning = true;
  acquireLocks();
  ensurePill();
  startUdpDiscoveryLoop();
  startTcpServerLoop();
  refreshUiStatus();
}

function stopService() {
  serviceRunning = false;
  closeActiveClient();
  if (tcpServerSocket) {
    try { tcpServerSocket.close(); } catch (e) {}
    tcpServerSocket = null;
  }
  if (udpSocket) {
    try { udpSocket.close(); } catch (e2) {}
    udpSocket = null;
  }
  releaseLocks();
  closePill();
  lastStatusText = "未启动服务";
  refreshUiStatus();
}

// =========================================================================
// AutoJs6 Material Dark Dashboard UI
// =========================================================================
ui.statusBarColor("#0B0F19");
ui.layout(
  <scroll bg="#0B0F19">
    <vertical padding="16">
      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <horizontal gravity="center_vertical">
          <vertical layout_weight="1">
            <text text="K50 手机镜像服务" textColor="#F8FAFC" textSize="20sp" textStyle="bold" />
            <text id="subtitleText" text="基于 AutoJs6 · Wi-Fi 远程控制" textColor="#94A3B8" textSize="12sp" marginTop="2" />
          </vertical>
          <text id="statusBadge" text="待机" textColor="#38BDF8" bg="#1E293B" padding="10 4" textSize="12sp" />
        </horizontal>

        <text id="connInfoText" text="Wi-Fi IP: 读取中..." textColor="#E2E8F0" textSize="14sp" marginTop="12" />
        <text id="pinDisplayText" text="配对码 PIN: ------" textColor="#34D399" textSize="16sp" textStyle="bold" marginTop="4" />

        <horizontal marginTop="12">
          <button id="btnToggleService" text="启动镜像服务" layout_weight="1" bg="#2563EB" textColor="#FFFFFF" marginRight="6" />
          <button id="btnRegenPin" text="刷新配对码" bg="#1E293B" textColor="#E2E8F0" />
        </horizontal>
      </vertical>

      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <text text="权限与提权状态（建议全部开启）" textColor="#F8FAFC" textSize="15sp" textStyle="bold" marginBottom="10" />

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permAcc" text="○ 无障碍服务：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnAcc" text="去开启" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permFloaty" text="○ 悬浮窗权限：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnFloaty" text="去开启" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permCap" text="○ 截屏投影权限：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnCap" text="授权截屏" bg="#1E293B" textColor="#38BDF8" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical" marginBottom="8">
          <text id="permShizuku" text="○ Shizuku / Root 提权：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnShizuku" text="检测并提权" bg="#1E293B" textColor="#34D399" textSize="12sp" h="36" />
        </horizontal>

        <horizontal gravity="center_vertical">
          <text id="permBattery" text="○ MIUI 电池优化：检测中" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <button id="btnBattery" text="后台保活" bg="#1E293B" textColor="#FBBF24" textSize="12sp" h="36" />
        </horizontal>
      </vertical>

      <vertical bg="#131A2A" padding="16" marginBottom="12">
        <text text="高级与反向连接（可选）" textColor="#F8FAFC" textSize="15sp" textStyle="bold" marginBottom="8" />
        <horizontal gravity="center_vertical" marginBottom="8">
          <text text="悬浮状态胶囊" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <switch id="swPill" checked="true" />
        </horizontal>
        <horizontal gravity="center_vertical" marginBottom="8">
          <text text="打开脚本即自动启动服务" textColor="#CBD5E1" textSize="13sp" layout_weight="1" />
          <switch id="swAutoStart" checked="false" />
        </horizontal>
        <horizontal gravity="center_vertical">
          <input id="inputMacIp" hint="Mac 局域网 IP（仅反向连接需要）" textColor="#F8FAFC" textColorHint="#64748B" textSize="13sp" layout_weight="1" />
          <button id="btnReverseConnect" text="主动连 Mac" bg="#1E293B" textColor="#E2E8F0" textSize="12sp" h="38" />
        </horizontal>
      </vertical>

      <vertical bg="#0F172A" padding="14">
        <text text="Redmi K50 提示：在系统最近任务长按锁定 AutoJs6，省电策略设为“无限制”，即可长连 Wi-Fi 随时从 Mac 镜像唤醒操控；若已安装 Shizuku，点击“检测并提权”还可免除每次截屏弹窗。" textColor="#94A3B8" textSize="12sp" />
      </vertical>
    </vertical>
  </scroll>
);

function refreshUiStatus() {
  ui.run(function () {
    var ip = getWlanIp();
    var sum = Caps.getSummary(streamer.isCaptureReady());

    ui.connInfoText.setText("Wi-Fi 地址: " + ip + ":" + cfg.port + "   (" + lastStatusText + ")");
    ui.pinDisplayText.setText("配对码 PIN: " + cfg.pin);

    if (connectedMacName) {
      ui.statusBadge.setText("镜像中");
      ui.statusBadge.setTextColor(colors.parseColor("#34D399"));
    } else if (serviceRunning) {
      ui.statusBadge.setText("监听中");
      ui.statusBadge.setTextColor(colors.parseColor("#38BDF8"));
    } else {
      ui.statusBadge.setText("未启动");
      ui.statusBadge.setTextColor(colors.parseColor("#94A3B8"));
    }

    ui.btnToggleService.setText(serviceRunning ? "停止镜像服务" : "启动镜像服务");
    ui.btnToggleService.setBackgroundColor(colors.parseColor(serviceRunning ? "#DC2626" : "#2563EB"));

    ui.permAcc.setText((sum.accessibility ? "● 已开启 " : "○ 未开启 ") + "无障碍服务（必需）");
    ui.permAcc.setTextColor(colors.parseColor(sum.accessibility ? "#34D399" : "#F87171"));

    ui.permFloaty.setText((sum.floaty ? "● 已开启 " : "○ 未开启 ") + "悬浮窗权限（建议）");
    ui.permFloaty.setTextColor(colors.parseColor(sum.floaty ? "#34D399" : "#FBBF24"));

    ui.permCap.setText((sum.screenCapture ? "● 已就绪 " : "○ 待授权 ") + "截屏投影权限（必需）");
    ui.permCap.setTextColor(colors.parseColor(sum.screenCapture ? "#34D399" : "#FBBF24"));

    var privLabel = sum.root ? "Root 已就绪" : (sum.shizuku ? "Shizuku 已就绪" : "标准权限（未检测到 Shizuku）");
    ui.permShizuku.setText(((sum.shizuku || sum.root) ? "● " : "○ ") + privLabel);
    ui.permShizuku.setTextColor(colors.parseColor((sum.shizuku || sum.root) ? "#34D399" : "#94A3B8"));

    ui.permBattery.setText((sum.batteryIgnored ? "● 已忽略 " : "○ 未豁免 ") + "MIUI 电池优化（防断连）");
    ui.permBattery.setTextColor(colors.parseColor(sum.batteryIgnored ? "#34D399" : "#FBBF24"));
  });
}

ui.swPill.setChecked(cfg.showPill);
ui.swAutoStart.setChecked(cfg.autoStart);
ui.inputMacIp.setText(cfg.reverseMacIp);

ui.swPill.on("check", function (checked) {
  cfg.showPill = !!checked;
  storage.put("showPill", cfg.showPill);
  if (cfg.showPill && serviceRunning) ensurePill();
  else closePill();
});

ui.swAutoStart.on("check", function (checked) {
  cfg.autoStart = !!checked;
  storage.put("autoStart", cfg.autoStart);
});

ui.btnRegenPin.on("click", function () {
  cfg.pin = generatePin();
  storage.put("pin", cfg.pin);
  refreshUiStatus();
  toast("已刷新配对码: " + cfg.pin);
});

ui.btnAcc.on("click", function () {
  Caps.openAccessibilitySettings();
});

ui.btnFloaty.on("click", function () {
  try {
    floaty.requestPermission();
  } catch (e) {
    Caps.openAppDetailsSettings();
  }
});

ui.btnCap.on("click", function () {
  threads.start(function () {
    var sum = Caps.getSummary(false);
    if (sum.shizuku || sum.root) {
      Caps.grantPersistentMediaProjection(sum);
    }
    var ok = streamer.ensureScreenCapture();
    toast(ok ? "截屏权限已就绪" : "截屏权限申请失败或被取消");
    refreshUiStatus();
  });
});

ui.btnShizuku.on("click", function () {
  threads.start(function () {
    var sum = Caps.getSummary(streamer.isCaptureReady());
    if (sum.shizuku || sum.root) {
      var res = Caps.grantPersistentMediaProjection(sum);
      toast(res.ok ? "提权成功：已授予持久化截屏权限" : ("已检测到最高权限，appops: " + res.error));
    } else {
      toast("未检测到 Shizuku 运行或授权。如需免弹窗/物理按键，请先启动 Shizuku 并授权 AutoJs6。");
    }
    refreshUiStatus();
  });
});

ui.btnBattery.on("click", function () {
  Caps.openBatteryOptimizationSettings();
});

ui.btnToggleService.on("click", function () {
  if (serviceRunning) {
    stopService();
  } else {
    threads.start(function () {
      var sum = Caps.getSummary(streamer.isCaptureReady());
      if ((sum.shizuku || sum.root) && !streamer.isCaptureReady()) {
        Caps.grantPersistentMediaProjection(sum);
      }
      if (!streamer.isCaptureReady()) {
        streamer.ensureScreenCapture();
      }
      startService();
    });
  }
});

ui.btnReverseConnect.on("click", function () {
  connectReverseToMac(String(ui.inputMacIp.getText() || "").trim());
});

ui.emitter.on("resume", function () {
  refreshUiStatus();
});

events.on("exit", function () {
  stopService();
});

refreshUiStatus();
if (cfg.autoStart) {
  threads.start(function () {
    var sum = Caps.getSummary(false);
    if (sum.shizuku || sum.root) {
      Caps.grantPersistentMediaProjection(sum);
    }
    streamer.ensureScreenCapture();
    startService();
  });
}
