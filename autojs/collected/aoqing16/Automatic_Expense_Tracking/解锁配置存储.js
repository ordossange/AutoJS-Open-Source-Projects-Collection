/**
 * 解锁配置加密存储
 * 密码字段使用 AES 加密后落盘，不以明文保存。
 * 密钥由本机 ANDROID_ID 派生（换机后无法解密旧文件，需重新配置）。
 */

importClass(javax.crypto.Cipher);
importClass(javax.crypto.spec.SecretKeySpec);
importClass(javax.crypto.spec.IvParameterSpec);
importClass(java.security.MessageDigest);
importClass(java.security.SecureRandom);
importClass(android.util.Base64);
importClass(android.provider.Settings);

var 配置文件名 = "解锁配置.enc.json";
var 派生盐 = "自动化操作记账.unlock.v1";

function 解析项目根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

function 配置文件路径() {
    return files.join(解析项目根目录(), 配置文件名);
}

function 获取设备派生密钥字节() {
    var androidId = "";
    try {
        androidId = String(Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ANDROID_ID) || "");
    } catch (ignored) { }
    var material = 派生盐 + "|" + androidId + "|" + String(device.fingerprint || device.model || "");
    var md = MessageDigest.getInstance("SHA-256");
    var digest = md.digest(new java.lang.String(material).getBytes("UTF-8"));
    // AES-128：取前 16 字节
    var keyBytes = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 16);
    java.lang.System.arraycopy(digest, 0, keyBytes, 0, 16);
    return keyBytes;
}

function 加密文本(plain) {
    if (plain == null || plain === "") return "";
    var key = new SecretKeySpec(获取设备派生密钥字节(), "AES");
    var iv = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 16);
    new SecureRandom().nextBytes(iv);
    var cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
    cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
    var encrypted = cipher.doFinal(new java.lang.String(String(plain)).getBytes("UTF-8"));
    var packed = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, iv.length + encrypted.length);
    java.lang.System.arraycopy(iv, 0, packed, 0, iv.length);
    java.lang.System.arraycopy(encrypted, 0, packed, iv.length, encrypted.length);
    return String(Base64.encodeToString(packed, Base64.NO_WRAP));
}

function 解密文本(cipherText) {
    if (!cipherText) return "";
    try {
        var packed = Base64.decode(String(cipherText), Base64.NO_WRAP);
        if (!packed || packed.length <= 16) return "";
        var iv = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 16);
        var data = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, packed.length - 16);
        java.lang.System.arraycopy(packed, 0, iv, 0, 16);
        java.lang.System.arraycopy(packed, 16, data, 0, data.length);
        var key = new SecretKeySpec(获取设备派生密钥字节(), "AES");
        var cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        var plain = cipher.doFinal(data);
        return String(new java.lang.String(plain, "UTF-8"));
    } catch (e) {
        log("解密失败: " + e);
        return "";
    }
}

function 默认公开配置() {
    return {
        类型: "pin",
        上滑次数: 1,
        按键间隔: 120,
        步骤间隔: 600,
        数字密码密文: "",
        混合密码密文: "",
        已配置数字密码: false,
        已配置混合密码: false,
    };
}

function 读取存储() {
    var path = 配置文件路径();
    var data = 默认公开配置();
    try {
        if (files.exists(path)) {
            var parsed = JSON.parse(files.read(path));
            for (var k in parsed) {
                if (Object.prototype.hasOwnProperty.call(parsed, k)) {
                    data[k] = parsed[k];
                }
            }
        }
    } catch (e) {
        log("读取解锁配置失败: " + e);
    }
    return data;
}

/**
 * 保存配置。
 * options.newPin / options.newPassword：若传入非空字符串则重新加密覆盖；
 * 若为 null/undefined 表示保持原密文；若为 "" 表示清空该密码。
 */
function 保存存储(publicCfg, options) {
    options = options || {};
    var current = 读取存储();
    var next = 默认公开配置();
    next.类型 = publicCfg.类型 || current.类型 || "pin";
    next.上滑次数 = Number(publicCfg.上滑次数) || 1;
    next.按键间隔 = Number(publicCfg.按键间隔) || 120;
    next.步骤间隔 = Number(publicCfg.步骤间隔) || 600;

    if (options.newPin === undefined || options.newPin === null) {
        next.数字密码密文 = current.数字密码密文 || "";
    } else if (options.newPin === "") {
        next.数字密码密文 = "";
    } else {
        next.数字密码密文 = 加密文本(options.newPin);
    }

    if (options.newPassword === undefined || options.newPassword === null) {
        next.混合密码密文 = current.混合密码密文 || "";
    } else if (options.newPassword === "") {
        next.混合密码密文 = "";
    } else {
        next.混合密码密文 = 加密文本(options.newPassword);
    }

    next.已配置数字密码 = !!next.数字密码密文;
    next.已配置混合密码 = !!next.混合密码密文;

    var path = 配置文件路径();
    files.write(path, JSON.stringify(next, null, 2));
    log("✅ 解锁配置已加密保存: " + path);
    return next;
}

/** 供解锁脚本使用：返回含明文密码的运行时配置（仅内存） */
function 加载运行时配置() {
    var stored = 读取存储();
    return {
        类型: stored.类型 || "pin",
        数字密码: 解密文本(stored.数字密码密文),
        混合密码: 解密文本(stored.混合密码密文),
        上滑次数: stored.上滑次数 || 1,
        按键间隔: stored.按键间隔 || 120,
        步骤间隔: stored.步骤间隔 || 600,
        已配置数字密码: !!stored.已配置数字密码,
        已配置混合密码: !!stored.已配置混合密码,
    };
}

module.exports = {
    配置文件路径: 配置文件路径,
    读取存储: 读取存储,
    保存存储: 保存存储,
    加载运行时配置: 加载运行时配置,
    加密文本: 加密文本,
    解密文本: 解密文本,
};
