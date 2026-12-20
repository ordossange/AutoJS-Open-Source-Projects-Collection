"ui";
/**
 * Auto.js HTTP Bridge
 * 提供HTTP API访问无障碍功能
 * 
 * 启动后访问: http://localhost:8080
 */

// 配置
const PORT = 8080;
const SERVER_NAME = "AutoJS-Bridge";

// 确保无障碍权限
auto.waitFor();

// 显示悬浮窗（保活）
let window = floaty.window(
    <frame gravity="center" bg="#80000000">
        <text id="text" text="Bridge Running" textColor="white" textSize="14sp" padding="10"/>
    </frame>
);
window.setPosition(100, 100);

// 更新状态
function updateStatus(msg) {
    ui.run(() => {
        window.text.setText(msg);
    });
}

// HTTP服务器
importClass(java.net.ServerSocket);
importClass(java.io.BufferedReader);
importClass(java.io.InputStreamReader);
importClass(java.io.PrintWriter);

let server = null;
let running = true;

// 响应模板
function jsonResponse(data) {
    return {
        statusCode: 200,
        headers: {
            "Content-Type": "application/json",
            "Access-Control-Allow-Origin": "*"
        },
        body: JSON.stringify(data)
    };
}

function errorResponse(msg) {
    return jsonResponse({error: msg});
}

// 路由处理
function handleRequest(path, params) {
    log("请求: " + path);
    
    switch(path) {
        case "/ping":
            return jsonResponse({status: "ok", service: SERVER_NAME});
            
        case "/dump":
            return handleDump();
            
        case "/tap":
            return handleTap(params);
            
        case "/swipe":
            return handleSwipe(params);
            
        case "/back":
            back();
            sleep(300);
            return jsonResponse({success: true});
            
        case "/home":
            home();
            sleep(300);
            return jsonResponse({success: true});
            
        case "/wake":
            device.wakeUp();
            sleep(500);
            return jsonResponse({success: true});
            
        case "/input":
            return handleInput(params);
            
        default:
            return errorResponse("Unknown endpoint: " + path);
    }
}

// 获取UI树
function handleDump() {
    try {
        let root = auto.root;
        if (!root) {
            return errorResponse("Cannot get root node");
        }
        
        let elements = [];
        
        function traverse(node) {
            if (!node) return;
            
            let bounds = node.bounds();
            elements.push({
                text: node.text() || "",
                desc: node.desc() || "",
                id: node.id() || "",
                class: node.className() || "",
                package: node.packageName() || "",
                clickable: node.clickable(),
                bounds: "[" + bounds.left + "," + bounds.top + "][" + bounds.right + "," + bounds.bottom + "]",
                cx: Math.floor((bounds.left + bounds.right) / 2),
                cy: Math.floor((bounds.top + bounds.bottom) / 2)
            });
            
            node.children().forEach(traverse);
        }
        
        traverse(root);
        
        return jsonResponse({
            package: root.packageName() || "",
            class: root.className() || "",
            elements: elements
        });
    } catch(e) {
        return errorResponse("Error: " + e.message);
    }
}

// 点击
function handleTap(params) {
    let x = parseInt(params.x);
    let y = parseInt(params.y);
    
    if (isNaN(x) || isNaN(y)) {
        return errorResponse("Missing params: x, y");
    }
    
    click(x, y);
    sleep(300);
    return jsonResponse({success: true, x: x, y: y});
}

// 滑动
function handleSwipe(params) {
    let x1 = parseInt(params.x1);
    let y1 = parseInt(params.y1);
    let x2 = parseInt(params.x2);
    let y2 = parseInt(params.y2);
    let duration = parseInt(params.duration) || 300;
    
    if (isNaN(x1) || isNaN(y1) || isNaN(x2) || isNaN(y2)) {
        return errorResponse("Missing params: x1, y1, x2, y2");
    }
    
    swipe(x1, y1, x2, y2, duration);
    sleep(300);
    return jsonResponse({success: true});
}

// 输入文本
function handleInput(params) {
    let text = params.text;
    if (!text) {
        return errorResponse("Missing param: text");
    }
    
    // 需要先聚焦输入框
    // 这里简化处理，直接输入
    input(text);
    return jsonResponse({success: true, text: text});
}

// 启动HTTP服务器
function startServer() {
    threads.start(function() {
        try {
            server = new ServerSocket(PORT);
            log("HTTP Server started on port " + PORT);
            updateStatus("Bridge: " + PORT);
            
            while(running) {
                try {
                    let client = server.accept();
                    threads.start(function() {
                        handleClient(client);
                    });
                } catch(e) {
                    if (running) log("Accept error: " + e);
                }
            }
        } catch(e) {
            log("Server error: " + e);
            updateStatus("Error!");
        }
    });
}

// 处理客户端连接
function handleClient(client) {
    try {
        let reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
        let writer = new PrintWriter(client.getOutputStream(), true);
        
        // 读取请求行
        let line = reader.readLine();
        if (!line) {
            client.close();
            return;
        }
        
        // 解析请求
        let parts = line.split(" ");
        let method = parts[0];
        let fullPath = parts[1];
        
        // 解析路径和参数
        let path = fullPath.split("?")[0];
        let queryString = fullPath.split("?")[1] || "";
        let params = {};
        
        queryString.split("&").forEach(function(pair) {
            let kv = pair.split("=");
            if (kv.length === 2) {
                params[decodeURIComponent(kv[0])] = decodeURIComponent(kv[1]);
            }
        });
        
        // 读取header（简单处理，只读到空行）
        while(true) {
            let headerLine = reader.readLine();
            if (!headerLine || headerLine.length() === 0) break;
        }
        
        // 处理请求
        let response = handleRequest(path, params);
        
        // 发送响应
        writer.println("HTTP/1.1 " + response.statusCode + " OK");
        for (let key in response.headers) {
            writer.println(key + ": " + response.headers[key]);
        }
        writer.println();
        writer.println(response.body);
        writer.flush();
        
        client.close();
    } catch(e) {
        log("Client error: " + e);
        try { client.close(); } catch(ee) {}
    }
}

// 启动服务器
startServer();

// UI提示
toast("Auto.js Bridge 已启动，端口: " + PORT);
log("访问 http://localhost:" + PORT + "/ping 测试");

// 保持脚本运行
setInterval(() => {
    if (!running) return;
    // 心跳保活
}, 5000);

// 退出时清理
events.on("exit", function() {
    running = false;
    if (server) {
        try { server.close(); } catch(e) {}
    }
    if (window) {
        window.close();
    }
});
