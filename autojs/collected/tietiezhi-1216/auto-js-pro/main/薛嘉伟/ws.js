const WebSocketManager = {
    ws: null,
    reconnectTimer: null,
    options: {
        url: "",
        deviceId: 1,// $device.getAndroidId(),
        deviceType: "mobile",
        reconnectInterval: 3000
    },
    messageHandler: null,

    init(options) {
        this.options = Object.assign({}, this.options, options);
        return this; // 链式
    },

    start() {
        console.info("🔌 尝试连接到", this.options.url);

        this.ws = $web.newWebSocket(this.options.url, {
            eventThread: 'io'
        });

        this.ws.on("open", () => {
            console.info("✅ WebSocket 已连接");
            this.reconnectTimer = null;

            this.ws.send(JSON.stringify({
                type: "auth",
                deviceId: this.options.deviceId,
                deviceType: this.options.deviceType
            }));
        });

        this.ws.on("text", (msg) => {
            console.info("📨 收到消息:", msg);
            try {
                const data = JSON.parse(msg);
                if (this.messageHandler) this.messageHandler(data, this.ws);
            } catch (e) {
                console.info("⚠️ 无法解析消息:", e);
            }
        });

        this.ws.on("failure", (err, res) => {
            console.info("❌ WebSocket 失败或中断，3秒后重连...");
            this.reconnect();
        });

        this.ws.on("closed", (code, reason) => {
            console.info("⚠️ WebSocket 已关闭: code = %s, reason = %s", code, reason);
            this.reconnect();
        });

        this.ws.on("closing", (code, reason) => {
            console.info("WebSocket 正在关闭...");
        });
    },

    reconnect() {
        if (this.reconnectTimer) return;
        this.reconnectTimer = setTimeout(() => {
            this.reconnectTimer = null;
            this.start();
        }, this.options.reconnectInterval);
    },

    send(data) {
        if (this.ws) {
            this.ws.send(typeof data === "string" ? data : JSON.stringify(data));
        } else {
            console.info("⚠️ 发送失败，WebSocket 未连接");
        }
    },

    onMessage(handler) {
        this.messageHandler = handler;
        return this
    },

    getSocket() {
        return this.ws;
    }
};

/**
 * dump 当前界面 → 返回解析后的 JSON 树
 * @returns {object} JSON 树
 */
const getUiHierarchyTree = () => {
    let path = `${files.cwd()}/xml/ui_dump.xml`;
    files.createWithDirs(path);

    // 1. dump
    shell(`su -c "uiautomator dump ${path}"`, true);

    let rawXml = files.read(path);

    // 2. 提取 hierarchy 内部
    let hierarchyRegex = /<hierarchy[^>]*>([\s\S]*)<\/hierarchy>/;
    let match = rawXml.match(hierarchyRegex);
    if (!match) throw new Error("❌ 无法找到 <hierarchy>");
    let body = match[1].trim();

    // 3. 属性解析
    let parseAttrs = (attrStr) => {
        let attrs = {};
        let attrRegex = /(\w+)="([^"]*)"/g;
        let attrMatch;
        while ((attrMatch = attrRegex.exec(attrStr)) !== null) {
            attrs[attrMatch[1]] = attrMatch[2];
        }
        return attrs;
    };

    // 4. 递归解析节点
    let parseNodes = (xml) => {
        let nodes = [];
        let nodeRegex = /<node\s+([^>]+?)(\/>|>([\s\S]*?)<\/node>)/g;
        let match;
        while ((match = nodeRegex.exec(xml)) !== null) {
            let attrs = parseAttrs(match[1]);
            if (match[3]) {
                attrs.children = parseNodes(match[3]);
            } else {
                attrs.children = [];
            }
            nodes.push(attrs);
        }
        return nodes;
    };

    return {
        hierarchy: parseNodes(body)
    };
};


const screenshotsToBase64 = () => {
    let path = `${files.cwd()}/img/screen.jpg`;
    files.createWithDirs(path);
    $shell(`su -c screencap -p ${path}`, true)
    let img = $images.read(path)
    let base64 = $images.toBase64(img)
    img.recycle()
    return base64
}


WebSocketManager
    .init({ url: "ws://192.168.10.179:8000" })
    .onMessage((data, ws) => {
        if (data.type === 'capturescreen') {

            WebSocketManager.send({
                type: 'capturescreen',
                data: {
                    width: $device.width,
                    height: $device.height,
                    img: screenshotsToBase64(),
                    xml: getUiHierarchyTree()
                }
            });
        }
    })
    .start();

setInterval(() => { }, 1000);