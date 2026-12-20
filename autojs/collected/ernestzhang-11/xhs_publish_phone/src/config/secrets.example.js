/**
 * 飞书凭据配置（示例文件）
 *
 * 使用方法：
 *   1. 复制本文件为 secrets.js（与 secrets.example.js 同目录）
 *   2. 填入真实的 appId / appSecret 等敏感信息
 *   3. secrets.js 已被 .gitignore 忽略，不会提交到仓库
 */

var secrets = {
    feishu: {
        appId: "cli_xxxxxxxxxxxx",
        appSecret: "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx",
        appToken: "xxxxxxxxxxxxxxxxxxxxxxxxxx",
        tableId: "tblxxxxxxxxxxxxxx",
        baseUrl: "https://open.feishu.cn",
        notifyChatId: "oc_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx"
    }
};

module.exports = secrets;
