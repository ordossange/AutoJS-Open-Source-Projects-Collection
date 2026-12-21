/**
 * ROR_JS 私有儲存庫更新模組 (Updater.js)
 * 支援透過 GitHub Personal Access Token 下載私有儲存庫內容
 */
var Updater = {
    config: {
        owner: "w8s3suimin",
        repo: "ROR_JS",
        branch: "main",
        token: "" // 預留位置，待使用者於 UI 填入或設定
    },

    /**
     * 獲取內置混淆 Token (Base64 反轉)
     */
    _getInternalToken: function() {
        try {
            // 使用權限已更新的 Fine-grained Token (Contents: Read-only)
            let secret = "N1lRMmpxWUVaNFpQWjdCUjhlUGtPMFowZmpTT1dRN1c2bm81bFFJN2ZsWDRQUjM4MDNuckg1QmxNeWxfQlJvMlNCQkFBWnRaMElORkE0QkExMV90YXBfYnVodGln";
            let decoded = java.lang.String(android.util.Base64.decode(secret, 0), "UTF-8");
            return String(decoded).split("").reverse().join("");
        } catch (e) {
            return "";
        }
    },

    /**
     * 初始化配置
     */
    init: function(token) {
        this.config.token = token || this._getInternalToken();
    },

    /**
     * 透過 GitHub API 獲取檔案內容 (支援 Private Repo)
     */
    fetchRaw: function(path) {
        if (!this.config.token) {
            console.error("Updater: 未設定 Token，無法存取私有儲存庫");
            return null;
        }
        // 正規化路徑斜線，避免反斜線造成 GitHub API 404
        path = String(path).replace(/\\/g, "/");
        // 使用 GitHub API 的 raw 格式請求，並修正目錄路徑為 App/
        let url = "https://api.github.com/repos/" + this.config.owner + "/" + this.config.repo + "/contents/App/" + path + "?ref=" + this.config.branch + "&t=" + new Date().getTime();
        try {
            let res = http.get(url, {
                headers: {
                    "Authorization": "token " + this.config.token,
                    "Accept": "application/vnd.github.v3.raw",
                    "Cache-Control": "no-cache",
                    "Pragma": "no-cache"
                },
                timeout: 10000
            });
            if (res.statusCode == 200) {
                return res.body.bytes();
            } else {
                console.error("Updater: 獲取檔案失敗 [" + path + "] HTTP " + res.statusCode);
                return null;
            }
        } catch (e) {
            console.error("Updater: 請求異常 [" + path + "] " + e);
            return null;
        }
    },

    /**
     * 檢查遠端版本資訊
     */
    checkVersion: function() {
        let bytes = this.fetchRaw("version.json");
        if (!bytes) return { success: false, msg: "獲取版本資訊失敗 (請檢查網路或 Token)" };
        try {
            let json = JSON.parse(new java.lang.String(bytes, "UTF-8"));
            return { success: true, data: json };
        } catch (e) {
            return { success: false, msg: "解析 version.json 失敗" };
        }
    },

    /**
     * 取得本地檔案的 MD5 雜湊值
     */
    getFileMD5: function(filePath) {
        if (!files.exists(filePath) || !files.isFile(filePath)) return null;
        try {
            let md = java.security.MessageDigest.getInstance("MD5");
            let ext = filePath.substring(filePath.lastIndexOf(".")).toLowerCase();
            if (ext === ".js" || ext === ".json" || ext === ".md") {
                let content = files.read(filePath);
                content = content.replace(/\r\n/g, '\n');
                let bytes = new java.lang.String(content).getBytes("UTF-8");
                md.update(bytes);
            } else {
                let is = new java.io.FileInputStream(filePath);
                let buffer = util.java.array('byte', 8192);
                let read;
                while ((read = is.read(buffer)) != -1) {
                    md.update(buffer, 0, read);
                }
                is.close();
            }
            let digest = md.digest();
            let hexString = "";
            for (let i = 0; i < digest.length; i++) {
                let hex = java.lang.Integer.toHexString(0xFF & digest[i]);
                if (hex.length == 1) hexString += "0";
                hexString += hex;
            }
            return hexString;
        } catch (e) {
            console.error("Updater MD5 Error: " + e);
            return null;
        }
    },

    /**
     * 執行更新下載並覆蓋
     */
    doUpdate: function(fileList, rootDir, onProgress, fileHashes) {
        let successCount = 0;
        for (let i = 0; i < fileList.length; i++) {
            let filePath = fileList[i];
            let fullPath = files.join(rootDir, filePath);
            
            // 檢查是否需要增量下載
            let needDownload = true;
            if (fileHashes && fileHashes[filePath]) {
                let localHash = this.getFileMD5(fullPath);
                if (localHash === fileHashes[filePath]) {
                    needDownload = false;
                }
            }
            
            if (onProgress) onProgress(filePath, i + 1, fileList.length, !needDownload);
            
            if (!needDownload) {
                successCount++;
                continue;
            }
            
            let bytes = this.fetchRaw(filePath);
            if (bytes) {
                // 確保目錄存在
                files.ensureDir(fullPath);
                // 寫入檔案
                files.writeBytes(fullPath, bytes);
                successCount++;
            } else {
                console.error("Updater: 下載檔案中斷 -> " + filePath);
                break; 
            }
        }
        return successCount === fileList.length;
    }
};

module.exports = Updater;
