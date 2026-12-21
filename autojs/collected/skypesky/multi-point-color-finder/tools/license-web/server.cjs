/**
 * License Generator Web Server
 *
 * 图形化许可证生成工具 - Web 版本
 *
 * 运行: node server.cjs
 * 访问: http://localhost:3000
 */

const express = require('express');
const crypto = require('crypto');
const fs = require('fs');
const path = require('path');
const multer = require('multer');
const dayjs = require('dayjs');

const app = express();
const PORT = 3000;

// 配置文件上传
const upload = multer({ dest: 'uploads/' });
if (!fs.existsSync('uploads')) {
    fs.mkdirSync('uploads');
}

// 密钥文件保存在项目根目录
const PROJECT_ROOT = path.join(__dirname, '..', '..');
const PRIVATE_KEY_PATH = path.join(PROJECT_ROOT, 'private.pem');
const PUBLIC_KEY_PATH = path.join(PROJECT_ROOT, 'public.pem');
// Rust 使用的公钥
const RUST_PUBLIC_KEY_PATH = path.join(PROJECT_ROOT, 'src-tauri', 'keys', 'public.pem');

// 中间件
app.use(express.json());
app.use(express.urlencoded({ extended: true }));
app.use(express.static(__dirname));
// 提供 node_modules 中的 dayjs
app.use('/node_modules', express.static(path.join(PROJECT_ROOT, 'node_modules')));

// 获取密钥文件路径
const getPrivateKeyPath = () => PRIVATE_KEY_PATH;
const getPublicKeyPath = () => PUBLIC_KEY_PATH;
const getRustPublicKeyPath = () => RUST_PUBLIC_KEY_PATH;

// 加载私钥
function loadPrivateKey(customPath = null) {
    const keyPath = customPath || getPrivateKeyPath();
    if (fs.existsSync(keyPath)) {
        return fs.readFileSync(keyPath, 'utf8');
    }
    return null;
}

// 加载公钥
function loadPublicKey(customPath = null) {
    const keyPath = customPath || getPublicKeyPath();
    if (fs.existsSync(keyPath)) {
        return fs.readFileSync(keyPath, 'utf8');
    }
    return null;
}

// 确保 Rust 公钥目录存在
function ensureRustKeysDir() {
    const rustKeysDir = path.join(PROJECT_ROOT, 'src-tauri', 'keys');
    if (!fs.existsSync(rustKeysDir)) {
        fs.mkdirSync(rustKeysDir, { recursive: true });
    }
    return rustKeysDir;
}

// 上传私钥
app.post('/api/upload-private-key', upload.single('privateKey'), (req, res) => {
    try {
        if (!req.file) {
            return res.status(400).json({ success: false, error: '没有上传文件' });
        }

        const destPath = getPrivateKeyPath();

        // 如果目标文件已存在，不覆盖
        if (fs.existsSync(destPath)) {
            return res.status(400).json({
                success: false,
                error: '私钥已存在，上传会覆盖已有文件。请先删除现有私钥。',
                path: destPath
            });
        }

        fs.renameSync(req.file.path, destPath);

        res.json({
            success: true,
            message: '私钥上传成功',
            path: destPath
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

// 生成密钥对（同时生成私钥和公钥）
app.post('/api/generate-keys', (req, res) => {
    try {
        const privateKeyPath = getPrivateKeyPath();
        const publicKeyPath = getPublicKeyPath();

        // 检查是否已存在密钥对 - 不得覆盖已有密钥对！
        if (fs.existsSync(privateKeyPath)) {
            return res.status(400).json({
                success: false,
                error: '私钥已存在，不能覆盖。如需重新生成，请先删除现有私钥文件。',
                privateKeyPath: privateKeyPath,
                publicKeyPath: publicKeyPath,
                hint: '请手动删除 ' + privateKeyPath + ' 后再试'
            });
        }

        // 生成新的密钥对
        const { privateKey, publicKey } = crypto.generateKeyPairSync('rsa', {
            modulusLength: 2048,
            publicKeyEncoding: { type: 'spki', format: 'pem' },
            privateKeyEncoding: { type: 'pkcs8', format: 'pem' },
        });

        // 保存到项目根目录
        fs.writeFileSync(privateKeyPath, privateKey);
        fs.writeFileSync(publicKeyPath, publicKey);

        // 同时更新 Rust 公钥
        ensureRustKeysDir();
        fs.writeFileSync(getRustPublicKeyPath(), publicKey);

        res.json({
            success: true,
            privateKey,
            publicKey,
            privateKeyPath,
            publicKeyPath,
            rustPublicKeyPath: getRustPublicKeyPath(),
            message: '密钥对已生成并保存到项目根目录，Rust 公钥已更新'
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

// 派生/更新公钥（基于已有私钥）
app.post('/api/derive-public-key', (req, res) => {
    try {
        const privateKeyPath = getPrivateKeyPath();
        const publicKeyPath = getPublicKeyPath();

        // 必须有私钥才能派生公钥
        if (!fs.existsSync(privateKeyPath)) {
            return res.status(400).json({
                success: false,
                error: '私钥不存在，无法派生公钥。请先生成密钥对。',
                privateKeyPath: privateKeyPath,
                publicKeyPath: publicKeyPath
            });
        }

        // 读取私钥
        const privateKeyPem = fs.readFileSync(privateKeyPath, 'utf8');
        const privateKeyObj = crypto.createPrivateKey(privateKeyPem);

        // 从私钥派生公钥
        const publicKeyObj = crypto.createPublicKey(privateKeyObj);
        const publicKey = publicKeyObj.export({ type: 'spki', format: 'pem' });

        // 保存公钥到项目根目录（覆盖）
        fs.writeFileSync(publicKeyPath, publicKey);

        // 更新 Rust 公钥（覆盖）
        ensureRustKeysDir();
        fs.writeFileSync(getRustPublicKeyPath(), publicKey);

        res.json({
            success: true,
            publicKey,
            publicKeyPath,
            rustPublicKeyPath: getRustPublicKeyPath(),
            message: '公钥已重新派生并保存到项目根目录，Rust 公钥已更新'
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

// 生成许可证
app.post('/api/generate-license', (req, res) => {
    try {
        const { deviceId, duration } = req.body;

        if (!deviceId || !duration) {
            return res.status(400).json({
                success: false,
                error: '缺少必要参数: deviceId, duration'
            });
        }

        // 解析有效期（秒）
        const durationSeconds = {
            '1min': 60,              // 1分钟
            '1hour': 3600,           // 1小时
            '1day': 86400,           // 1天
            '3days': 3 * 86400,      // 3天
            '1month': 30 * 86400,   // 1个月
            '1quarter': 90 * 86400,  // 3个月（季度）
            '6months': 180 * 86400, // 6个月
            '1year': 365 * 86400    // 1年
        }[duration] || 86400; // 默认1天

        // 加载私钥
        const privateKeyPem = loadPrivateKey();
        if (!privateKeyPem) {
            return res.status(400).json({
                success: false,
                error: '未找到私钥文件，请上传或生成密钥对'
            });
        }

        // 创建时间戳（如果提供了自定义时间则使用，否则使用当前时间）
        const createTimestamp = req.body.createTimestamp
            ? req.body.createTimestamp
            : Math.floor(Date.now() / 1000);

        // 构造签名字符串
        const message = `${deviceId}:${createTimestamp}:${durationSeconds}`;

        // 签名
        const sign = crypto.createSign('RSA-SHA256');
        sign.update(message);
        const signature = sign.sign(privateKeyPem, 'base64');

        // 构造许可证 JSON
        const licenseData = {
            device_id: deviceId,
            create_timestamp: createTimestamp,
            duration: durationSeconds,
            signature: signature
        };

        // Base64 编码整个 JSON
        const license = Buffer.from(JSON.stringify(licenseData)).toString('base64');

        // 计算过期时间
        const expireTimestamp = createTimestamp + durationSeconds;

        res.json({
            success: true,
            license: license,
            message: message,
            signature: signature,
            createTime: new Date(createTimestamp * 1000).toISOString(),
            expireTime: new Date(expireTimestamp * 1000).toISOString(),
            durationSeconds: durationSeconds
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

// 验证许可证
app.post('/api/verify-license', (req, res) => {
    try {
        const { deviceId, license } = req.body;

        if (!deviceId || !license) {
            return res.status(400).json({
                success: false,
                error: '缺少必要参数: deviceId, license'
            });
        }

        // 获取公钥
        const pubKey = loadPublicKey();
        if (!pubKey) {
            return res.status(400).json({
                success: false,
                error: '未找到公钥'
            });
        }

        // Base64 解码许可证
        let licenseData;
        try {
            const jsonStr = Buffer.from(license, 'base64').toString('utf8');
            licenseData = JSON.parse(jsonStr);
        } catch (e) {
            return res.json({
                success: true,
                valid: false,
                error: '许可证格式无效'
            });
        }

        // 提取数据
        const { device_id, create_timestamp, duration, signature } = licenseData;

        // 验证 device_id 是否匹配
        if (device_id !== deviceId) {
            return res.json({
                success: true,
                valid: false,
                error: '设备ID不匹配'
            });
        }

        // 验证签名
        const message = `${device_id}:${create_timestamp}:${duration}`;
        try {
            const verify = crypto.createVerify('RSA-SHA256');
            verify.update(message);
            if (!verify.verify(pubKey, signature, 'base64')) {
                return res.json({
                    success: true,
                    valid: false,
                    error: '签名验证失败'
                });
            }
        } catch (e) {
            return res.json({
                success: true,
                valid: false,
                error: '签名验证失败'
            });
        }

        // 检查是否过期
        const now = Math.floor(Date.now() / 1000);
        const expiryTimestamp = create_timestamp + duration;
        const isExpired = expiryTimestamp <= now;

        // 将过期时间转换为中国格式显示
        const localExpireTime = dayjs(expiryTimestamp * 1000).format('YYYY/MM/DD HH:mm:ss');

        res.json({
            success: true,
            valid: !isExpired,
            deviceId: device_id,
            message: message,
            signature: signature,
            createTime: new Date(create_timestamp * 1000).toISOString(),
            expireTime: new Date(expiryTimestamp * 1000).toISOString(),
            durationSeconds: duration,
            isExpired: isExpired,
            remainingSeconds: isExpired ? 0 : expiryTimestamp - now,
            error: isExpired ? `许可证已过期（过期时间：${localExpireTime}）` : undefined
        });
    } catch (error) {
        res.status(500).json({ success: false, error: error.message });
    }
});

// 获取状态
app.get('/api/status', (req, res) => {
    const privateKeyPath = getPrivateKeyPath();
    const publicKeyPath = getPublicKeyPath();
    const rustPublicKeyPath = getRustPublicKeyPath();

    res.json({
        hasPrivateKey: fs.existsSync(privateKeyPath),
        hasPublicKey: fs.existsSync(publicKeyPath),
        hasRustPublicKey: fs.existsSync(rustPublicKeyPath),
        privateKeyPath: privateKeyPath,
        publicKeyPath: publicKeyPath,
        rustPublicKeyPath: rustPublicKeyPath,
        projectRoot: PROJECT_ROOT
    });
});

// 主页
app.get('/', (req, res) => {
    res.send(`
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>许可证生成工具</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }
        .container {
            max-width: 95vw;
            height: 95vh;
            margin: 0 auto;
            display: flex;
            flex-direction: column;
        }
        .card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.15);
            overflow: hidden;
            flex: 1;
            display: flex;
            flex-direction: column;
        }
        .card-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px 25px;
            flex-shrink: 0;
        }
        .card-header h1 {
            font-size: 22px;
            margin-bottom: 4px;
        }
        .card-header p {
            opacity: 0.9;
            font-size: 14px;
        }
        .card-body {
            padding: 20px;
            flex: 1;
            overflow-y: auto;
            display: flex;
            flex-direction: column;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            font-weight: 600;
            margin-bottom: 6px;
            color: #333;
            font-size: 14px;
        }
        .form-group input, .form-group select {
            width: 100%;
            padding: 10px 14px;
            border: 2px solid #e0e0e0;
            border-radius: 8px;
            font-size: 14px;
            transition: border-color 0.3s;
        }
        .form-group input:focus, .form-group select:focus {
            outline: none;
            border-color: #667eea;
        }
        .btn {
            padding: 12px 24px;
            border: none;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
        }
        .btn-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 20px rgba(102, 126, 234, 0.4);
        }
        .btn-success {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            color: white;
        }
        .btn-success:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 20px rgba(56, 239, 125, 0.4);
        }
        .btn-upload {
            background: #6c757d;
            color: white;
        }
        .btn-upload:hover {
            background: #5a6268;
        }
        .result {
            margin-top: 12px;
            padding: 12px;
            border-radius: 8px;
            display: none;
            font-size: 12px;
        }
        .result.success {
            background: #d4edda;
            border: 1px solid #c3e6cb;
            color: #155724;
        }
        .result.error {
            background: #f8d7da;
            border: 1px solid #f5c6cb;
            color: #721c24;
        }
        .license-output {
            background: #f8f9fa;
            border: 1px solid #dee2e6;
            border-radius: 6px;
            padding: 12px;
            margin-top: 8px;
            word-break: break-all;
            font-family: monospace;
            font-size: 12px;
            max-height: 80px;
            overflow-y: auto;
        }
        .info-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 12px;
            margin-top: 12px;
        }
        .info-item {
            background: #f8f9fa;
            padding: 12px 14px;
            border-radius: 8px;
        }
        .info-item .label {
            font-size: 12px;
            color: #666;
            margin-bottom: 4px;
        }
        .info-item .value {
            font-weight: 600;
            color: #333;
            word-break: break-all;
            font-size: 12px;
        }
        .tabs {
            display: flex;
            border-bottom: 2px solid #e0e0e0;
            margin-bottom: 15px;
            flex-shrink: 0;
        }
        .tab {
            padding: 10px 24px;
            cursor: pointer;
            border-bottom: 2px solid transparent;
            margin-bottom: -2px;
            transition: all 0.3s;
            font-size: 14px;
        }
        .tab:hover {
            color: #667eea;
        }
        .tab.active {
            color: #667eea;
            border-bottom-color: #667eea;
        }
        .tab-content {
            display: none;
            flex: 1;
            overflow-y: auto;
        }
        .tab-content.active {
            display: flex;
            flex-direction: column;
        }
        .key-path-box {
            background: #e9ecef;
            border: 1px solid #dee2e6;
            border-radius: 8px;
            padding: 12px 15px;
            margin-bottom: 15px;
            flex-shrink: 0;
        }
        .key-path-box h4 {
            margin-bottom: 10px;
            color: #495057;
            font-size: 14px;
        }
        .key-path-items {
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
        }
        .key-path-item {
            display: flex;
            align-items: center;
            padding: 8px 12px;
            background: white;
            border-radius: 6px;
            font-size: 13px;
        }
        .key-path-item:last-child {
            margin-bottom: 0;
        }
        .key-path-label {
            font-weight: 600;
            min-width: 80px;
            color: #667eea;
        }
        .key-path-value {
            font-family: monospace;
            font-size: 13px;
            color: #333;
            word-break: break-all;
        }
        .status-badge, .key-badge {
            display: inline-block;
            padding: 4px 10px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: 600;
        }
        .status-badge.success, .key-badge.success {
            background: #d4edda;
            color: #155724;
        }
        .status-badge.danger, .key-badge.danger {
            background: #f8d7da;
            color: #721c24;
        }
        .upload-area {
            border: 2px dashed #dee2e6;
            border-radius: 8px;
            padding: 20px;
            text-align: center;
            margin-bottom: 15px;
        }
        .upload-area input[type="file"] {
            margin: 10px 0;
        }
        .file-input-wrapper {
            display: inline-block;
            padding: 10px 20px;
            background: #f8f9fa;
            border-radius: 6px;
            cursor: pointer;
        }
        .file-input-wrapper:hover {
            background: #e9ecef;
        }
        .path-display {
            font-family: monospace;
            font-size: 13px;
            background: #f8f9fa;
            padding: 10px;
            border-radius: 6px;
            word-break: break-all;
            margin-top: 10px;
        }
        /* Toast 提示样式 */
        .toast {
            position: fixed;
            top: 20px;
            right: 20px;
            padding: 14px 24px;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 500;
            z-index: 10000;
            opacity: 0;
            transform: translateY(-20px);
            transition: all 0.3s ease;
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }
        .toast.show {
            opacity: 1;
            transform: translateY(0);
        }
        .toast.success {
            background: #10b981;
            color: white;
        }
        .toast.error {
            background: #ef4444;
            color: white;
        }
        /* 许可证输出容器 */
        .license-container {
            position: relative;
            margin-top: 15px;
        }
        .license-container .license-output {
            margin: 0;
        }
        .license-container .copy-btn {
            position: absolute;
            top: 0;
            right: 0;
            padding: 8px 14px;
            background: #667eea;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 13px;
        }
        .license-container .copy-btn:hover {
            background: #5a6fd6;
        }
    </style>
</head>
<body>
    <!-- Toast 容器 -->
    <div id="toast" class="toast"></div>

    <div class="container">
        <div class="card">
            <div class="card-header">
                <h1>🔐 许可证生成工具</h1>
                <p>RSA-2048 密钥对生成与许可证管理</p>
            </div>
            <div class="card-body">
                <!-- 密钥文件路径显示 -->
                <div class="key-path-box" id="keyPathBox">
                    <h4>📁 密钥文件路径</h4>
                    <div class="key-path-items">
                        <div class="key-path-item">
                            <span class="key-badge success" id="privateKeyStatus" style="margin-right:8px;">⚠️</span>
                            <span class="key-path-value" id="privateKeyPath">-</span>
                        </div>
                        <div class="key-path-item">
                            <span class="key-badge success" id="publicKeyStatus" style="margin-right:8px;">⚠️</span>
                            <span class="key-path-value" id="publicKeyPath">-</span>
                        </div>
                        <div class="key-path-item">
                            <span class="key-badge success" id="rustPublicKeyStatus" style="margin-right:8px;">⚠️</span>
                            <span class="key-path-value" id="rustPublicKeyPath">-</span>
                        </div>
                    </div>
                </div>

                <!-- 选项卡 -->
                <div class="tabs">
                    <div class="tab active" data-tab="generate">生成许可证</div>
                    <div class="tab" data-tab="verify">验证许可证</div>
                    <div class="tab" data-tab="keys">密钥管理</div>
                </div>

                <!-- Tab 1: 生成许可证 -->
                <div class="tab-content active" id="tab-generate">
                    <div style="display:flex;gap:12px;flex-wrap:wrap;align-items:flex-end;">
                        <div class="form-group" style="flex:2;min-width:200px;margin-bottom:0;">
                            <label>设备ID (64字符)</label>
                            <input type="text" id="deviceId" placeholder="输入设备ID" maxlength="64">
                        </div>
                        <div class="form-group" style="flex:1;min-width:100px;margin-bottom:0;">
                            <label>有效期</label>
                            <select id="duration">
                                <option value="1min">1 分钟</option>
                                <option value="1hour">1 小时</option>
                                <option value="1day" selected>1 天</option>
                                <option value="3days">3 天</option>
                                <option value="1month">1 个月</option>
                                <option value="1quarter">3 个月（季度）</option>
                                <option value="6months">6 个月</option>
                                <option value="1year">1 年</option>
                            </select>
                        </div>
                        <div class="form-group" style="flex:1.5;min-width:180px;margin-bottom:0;">
                            <label>创建时间</label>
                            <input type="datetime-local" id="createTime" placeholder="留空用当前时间">
                        </div>
                        <button class="btn btn-primary" onclick="generateLicense()" style="flex-shrink:0;">生成许可证</button>
                    </div>

                    <div class="result" id="generateResult"></div>
                </div>

                <!-- Tab 2: 验证许可证 -->
                <div class="tab-content" id="tab-verify">
                    <div style="display:flex;gap:12px;flex-wrap:wrap;align-items:flex-end;">
                        <div class="form-group" style="flex:1;min-width:200px;margin-bottom:0;">
                            <label>设备ID (64字符)</label>
                            <input type="text" id="verifyDeviceId" placeholder="输入设备ID" maxlength="64">
                        </div>
                        <div class="form-group" style="flex:2;min-width:300px;margin-bottom:0;">
                            <label>许可证</label>
                            <textarea id="verifyLicense" rows="2" placeholder="粘贴许可证字符串" style="width:100%;padding:10px;border:2px solid #e0e0e0;border-radius:8px;font-family:monospace;font-size:13px;resize:none;"></textarea>
                        </div>
                        <button class="btn btn-success" onclick="verifyLicense()" style="flex-shrink:0;">验证许可证</button>
                    </div>

                    <div class="result" id="verifyResult"></div>
                </div>

                <!-- Tab 3: 密钥管理 -->
                <div class="tab-content" id="tab-keys">
                    <div class="upload-area" style="padding:15px;margin-bottom:12px;">
                        <p style="margin-bottom:8px;">📤 上传私钥文件 (PEM 格式)</p>
                        <input type="file" id="privateKeyFile" accept=".pem" onchange="uploadPrivateKey()" style="font-size:13px;">
                        <div class="path-display" id="uploadStatus" style="margin-top:8px;padding:6px;font-size:12px;"></div>
                    </div>

                    <div style="display:flex;gap:12px;flex-wrap:wrap;">
                        <button class="btn btn-primary" onclick="generateKeys()" style="flex:1;">🔑 生成新密钥对</button>
                        <button class="btn btn-success" onclick="derivePublicKey()" style="flex:1;">🔐 派生公钥</button>
                    </div>
                    <p style="font-size: 12px; color: #666; margin-top: 8px; margin-bottom: 12px;">⚠️ 生成仅在私钥不存在时可用，派生基于已有私钥</p>

                    <div class="result" id="keysResult"></div>
                </div>
            </div>
        </div>
    </div>

    <script src="/node_modules/dayjs/dayjs.min.js"></script>
    <script>
        // 格式化秒数为人类可读字符串
        function formatDurationSeconds(seconds) {
            if (seconds < 60) return seconds + ' 秒';
            if (seconds < 3600) return Math.floor(seconds / 60) + ' 分钟';
            if (seconds < 86400) return Math.floor(seconds / 3600) + ' 小时';
            if (seconds < 86400 * 30) return Math.floor(seconds / 86400) + ' 天';
            if (seconds < 86400 * 365) return Math.floor(seconds / (86400 * 30)) + ' 个月';
            return Math.floor(seconds / (86400 * 365)) + ' 年';
        }

        // 检查密钥状态
        async function checkKeyStatus() {
            try {
                const res = await fetch('/api/status');
                const data = await res.json();

                document.getElementById('privateKeyPath').textContent = data.privateKeyPath;
                document.getElementById('publicKeyPath').textContent = data.publicKeyPath;
                document.getElementById('rustPublicKeyPath').textContent = data.rustPublicKeyPath;

                const privateStatus = document.getElementById('privateKeyStatus');
                const publicStatus = document.getElementById('publicKeyStatus');
                const rustPublicStatus = document.getElementById('rustPublicKeyStatus');

                if (data.hasPrivateKey) {
                    privateStatus.textContent = '✅ 已就绪';
                    privateStatus.className = 'key-badge success';
                } else {
                    privateStatus.textContent = '❌ 未找到';
                    privateStatus.className = 'key-badge danger';
                }

                if (data.hasPublicKey) {
                    publicStatus.textContent = '✅ 已就绪';
                    publicStatus.className = 'key-badge success';
                } else {
                    publicStatus.textContent = '❌ 未找到';
                    publicStatus.className = 'key-badge danger';
                }

                if (data.hasRustPublicKey) {
                    rustPublicStatus.textContent = '✅ 已就绪';
                    rustPublicStatus.className = 'key-badge success';
                } else {
                    rustPublicStatus.textContent = '❌ 未找到';
                    rustPublicStatus.className = 'key-badge danger';
                }
            } catch (e) {
                console.error(e);
            }
        }

        // 上传私钥
        async function uploadPrivateKey() {
            const fileInput = document.getElementById('privateKeyFile');
            const file = fileInput.files[0];
            if (!file) return;

            const formData = new FormData();
            formData.append('privateKey', file);

            try {
                const res = await fetch('/api/upload-private-key', {
                    method: 'POST',
                    body: formData
                });
                const data = await res.json();

                const statusEl = document.getElementById('uploadStatus');
                if (data.success) {
                    statusEl.innerHTML = '<span style="color: green;">✅ ' + data.message + '</span><br>路径: ' + data.path;
                    checkKeyStatus();
                } else {
                    statusEl.innerHTML = '<span style="color: red;">❌ ' + data.error + '</span>';
                }
            } catch (e) {
                showToast('上传失败: ' + e.message, 'error');
            }
        }

        // 显示 Toast 提示
        function showToast(message, type = 'success') {
            const toast = document.getElementById('toast');
            toast.textContent = message;
            toast.className = 'toast ' + type + ' show';
            setTimeout(() => {
                toast.className = 'toast ' + type;
            }, 3000);
        }

        // 选项卡切换
        document.querySelectorAll('.tab').forEach(tab => {
            tab.addEventListener('click', () => {
                document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
                document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));
                tab.classList.add('active');
                document.getElementById('tab-' + tab.dataset.tab).classList.add('active');
            });
        });

        // 生成密钥对
        async function generateKeys() {
            try {
                const res = await fetch('/api/generate-keys', { method: 'POST' });
                const data = await res.json();

                const resultEl = document.getElementById('keysResult');
                if (data.success) {
                    resultEl.className = 'result success';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = \`
                        <strong>✅ 密钥对生成成功！</strong><br><br>
                        <strong>私钥已保存到:</strong><br>
                        <div class="license-output">\${data.privateKeyPath}</div>
                        <br>
                        <strong>公钥已保存到:</strong><br>
                        <div class="license-output">\${data.publicKeyPath}</div>
                        <br>
                        <strong>Rust 公钥已更新:</strong><br>
                        <div class="license-output">\${data.rustPublicKeyPath}</div>
                    \`;
                    checkKeyStatus();
                } else {
                    resultEl.className = 'result error';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = '<strong>❌ 失败：</strong>' + data.error + (data.hint ? '<br><small>' + data.hint + '</small>' : '');
                }
            } catch (e) {
                showToast('请求失败: ' + e.message, 'error');
            }
        }

        // 派生公钥
        async function derivePublicKey() {
            try {
                const res = await fetch('/api/derive-public-key', { method: 'POST' });
                const data = await res.json();

                const resultEl = document.getElementById('keysResult');
                if (data.success) {
                    resultEl.className = 'result success';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = \`
                        <strong>✅ 公钥派生成功！</strong><br><br>
                        <strong>公钥已保存到:</strong><br>
                        <div class="license-output">\${data.publicKeyPath}</div>
                        <br>
                        <strong>Rust 公钥已更新:</strong><br>
                        <div class="license-output">\${data.rustPublicKeyPath}</div>
                    \`;
                    checkKeyStatus();
                } else {
                    resultEl.className = 'result error';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = '<strong>❌ 失败：</strong>' + data.error;
                }
            } catch (e) {
                showToast('请求失败: ' + e.message, 'error');
            }
        }

        // 生成许可证
        async function generateLicense() {
            const deviceId = document.getElementById('deviceId').value.trim();
            const duration = document.getElementById('duration').value;
            const createTimeInput = document.getElementById('createTime').value;

            if (!deviceId) {
                showToast('请输入设备ID', 'error');
                return;
            }

            // 如果填写了自定义时间，转换为时间戳
            let createTimestamp = null;
            if (createTimeInput) {
                createTimestamp = Math.floor(new Date(createTimeInput).getTime() / 1000);
            }

            try {
                const res = await fetch('/api/generate-license', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ deviceId, duration, createTimestamp })
                });
                const data = await res.json();

                const resultEl = document.getElementById('generateResult');
                if (data.success) {
                    resultEl.className = 'result success';
                    resultEl.style.display = 'block';
                    // 自动填充验证页面的设备ID
                    document.getElementById('verifyDeviceId').value = deviceId;
                    // 自动填充验证页面的许可证
                    document.getElementById('verifyLicense').value = data.license;
                    resultEl.innerHTML = \`
                        <strong>✅ 许可证生成成功！</strong>
                        <div class="license-container">
                            <div class="license-output">\${data.license}</div>
                            <button class="copy-btn" onclick="copyToClipboard('\${data.license}')">📋 复制</button>
                        </div>
                        <div class="info-grid">
                            <div class="info-item">
                                <div class="label">签名消息</div>
                                <div class="value" style="word-break:break-all;">\${data.message}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">签名</div>
                                <div class="value" style="word-break:break-all;font-family:monospace;font-size:10px;">\${data.signature}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">创建时间</div>
                                <div class="value">\${dayjs(data.createTime).format('YYYY/MM/DD HH:mm:ss')}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">过期时间</div>
                                <div class="value">\${dayjs(data.expireTime).format('YYYY/MM/DD HH:mm:ss')}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">有效期</div>
                                <div class="value">\${formatDurationSeconds(data.durationSeconds)}</div>
                            </div>
                        </div>
                    \`;
                } else {
                    resultEl.className = 'result error';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = '<strong>❌ 失败：</strong>' + data.error;
                }
            } catch (e) {
                showToast('请求失败: ' + e.message, 'error');
            }
        }

        // 验证许可证
        async function verifyLicense() {
            const deviceId = document.getElementById('verifyDeviceId').value.trim();
            const license = document.getElementById('verifyLicense').value.trim();

            if (!deviceId || !license) {
                showToast('请输入设备ID和许可证', 'error');
                return;
            }

            try {
                const res = await fetch('/api/verify-license', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ deviceId, license })
                });
                const data = await res.json();

                const resultEl = document.getElementById('verifyResult');
                if (data.success && data.valid) {
                    resultEl.className = 'result success';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = \`
                        <strong>✅ 验证成功！</strong>
                        <div class="info-grid">
                            <div class="info-item">
                                <div class="label">签名消息</div>
                                <div class="value" style="word-break:break-all;">\${data.message}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">签名</div>
                                <div class="value" style="word-break:break-all;font-family:monospace;font-size:10px;">\${data.signature}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">创建时间</div>
                                <div class="value">\${dayjs(data.createTime).format('YYYY/MM/DD HH:mm:ss')}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">过期时间</div>
                                <div class="value">\${dayjs(data.expireTime).format('YYYY/MM/DD HH:mm:ss')}</div>
                            </div>
                            <div class="info-item">
                                <div class="label">有效期</div>
                                <div class="value">\${formatDurationSeconds(data.durationSeconds)}</div>
                            </div>
                        </div>
                    \`;
                } else {
                    resultEl.className = 'result error';
                    resultEl.style.display = 'block';
                    resultEl.innerHTML = '<strong>❌ 验证失败：</strong>' + (data.error || '许可证无效');
                }
            } catch (e) {
                showToast('请求失败: ' + e.message, 'error');
            }
        }

        // 复制到剪贴板
        function copyToClipboard(text) {
            navigator.clipboard.writeText(text).then(() => {
                showToast('已复制到剪贴板！');
            }).catch(e => {
                showToast('复制失败: ' + e.message, 'error');
            });
        }

        // 初始化
        checkKeyStatus();
    </script>
</body>
</html>
    `);
});

// 启动服务器
app.listen(PORT, () => {
    console.log(`
╔══════════════════════════════════════════════════════════════╗
║                                                              ║
║         🔐 许可证生成工具 Web 版                            ║
║                                                              ║
║         访问地址: http://localhost:${PORT}                        ║
║                                                              ║
║         密钥保存目录: ${PROJECT_ROOT}                 ║
║                                                              ║
║         按 Ctrl+C 停止服务器                                 ║
║                                                              ║
╚══════════════════════════════════════════════════════════════╝
    `);
});
