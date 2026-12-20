# 🛒 京东微信群自动领券系统

![Python](https://img.shields.io/badge/Python-3.7%2B-blue?logo=python)
![Flask](https://img.shields.io/badge/Flask-API-green?logo=flask)
![Auto.js](https://img.shields.io/badge/Auto.js-6-orange)
![License](https://img.shields.io/badge/license-MIT-lightgrey)

---

> **一站式解决微信群京东券自动识别与自动领券，支持多格式券链接，日志可查，手机+PC全自动！**

---

- [功能简介](#功能简介)
- [项目结构](#项目结构)
- [环境依赖](#环境依赖)
- [快速开始](#快速开始)
- [参数说明](#参数说明)
- [日志说明](#日志说明)
- [Auto.js 6 脚本说明](#autojs-6-脚本说明)
- [系统流程图](#系统流程图)
- [常见问题排查](#常见问题排查)
- [进阶玩法](#进阶玩法)
- [贡献与反馈](#贡献与反馈)
- [免责声明](#免责声明)

---

## 功能简介

- **微信群出现京东券链接，自动用指定京东CK自动领券**
- **支持多种券链接格式**：
  - `https://coupon.m.jd.com/coupons/show.action?key=xxx&roleId=yyy`
  - `https://coupon.m.jd.com/coupons/show.action?linkKey=zzz`
- **自动识别券类型，自动拼接参数，自动请求正确的京东接口**
- **日志持久化**，所有领券请求和结果写入 `jd_coupon.log`
- **手机端Auto.js监听微信消息，自动请求API**
- **无需人工干预，全自动领券**

---

## 项目结构

| 文件/目录              | 说明                                 |
|----------------------|--------------------------------------|
| `api_server.py`      | Flask API服务，自动识别券链接并领券   |
| `jd_coupon.py`       | 京东领券核心逻辑                     |
| `requirements.txt`   | Python依赖列表                       |
| `README.md`          | 项目说明文档                         |
| `jd_coupon.log`      | 领券日志，自动生成                   |
| `autojs_jd_coupon.js`| Auto.js 6监听脚本（需手动复制到手机） |

---

## 环境依赖
- Python 3.7+
- requests
- flask
- 推荐使用虚拟环境

安装依赖：
```bash
pip install -r requirements.txt
```

---

## 快速开始

### 1. 配置京东CK
在 `api_server.py` 中填写你的京东 pt_key/pt_pin：
```python
JD_CK = "pt_key=xxx; pt_pin=xxx;"
```
> ⚠️ **安全提示：CK请妥善保管，勿泄露给他人。**

### 2. 启动 Flask API 服务
```bash
python api_server.py
```
确保终端显示 `Running on http://你的IP:5000`。

### 3. 手机端部署 Auto.js 脚本
- 将 `autojs_jd_coupon.js` 复制到手机，使用 Auto.js 6 打开并运行。
- 保证手机和电脑在同一局域网，API地址填写电脑实际IP。
- 允许Auto.js通知栏监听和网络权限。

### 4. 微信群发京东券链接
- 群内出现券链接时，Auto.js 自动监听并请求API，电脑端自动领券。
- 领券结果可在 `jd_coupon.log` 查看。

---

## 参数说明
- **京东CK**：在 `api_server.py` 里配置，格式为 `pt_key=xxx; pt_pin=xxx;`，可用 F12 或抓包工具获取。
- **API端口**：默认5000，如需更改请同步修改Auto.js脚本中的API地址。
- **券链接格式**：支持key/roleId和linkKey两种主流格式，自动识别。

---

## 日志说明
- 所有领券请求和结果会自动写入 `jd_coupon.log`，包含时间戳、券链接、接口返回内容。
- 可用于后续统计、排查、追溯。

---

## Auto.js 6 脚本说明
详见 `autojs_jd_coupon.js` 文件，核心逻辑：
- 监听通知栏消息，自动识别所有京东券链接格式。
- 自动请求电脑API，无需人工干预。
- 支持多格式券链接，兼容性强。
- 运行时会弹出Toast提示，便于调试。

**脚本片段示例：**
```javascript
// 监听通知栏消息
events.observeNotification();
toast("京东自动领券助手已启动");

events.on("notification", function(n) {
    var text = n.getText();
    if (!text) return;
    var match = text.match(/https?:\/\/coupon\.m\.jd\.com\/coupons\/show\.action\?[^\s]+/);
    if (match) {
        var url = match[0];
        toast("检测到京东券链接，自动请求API");
        var api = "http://你的电脑IP:5000/auto_coupon?url=" + encodeURIComponent(url);
        threads.start(function(){
            try {
                var r = http.get(api);
                toast("API返回: " + r.statusCode);
            } catch(e) {
                toast("API请求失败: " + e);
            }
        });
    }
});
```

---

## 系统流程图

```mermaid
flowchart TD
    subgraph 手机端
        A[微信群出现京东券链接] --> B[Auto.js监听到通知栏消息]
        B --> C[识别券链接并请求API]
    end
    subgraph 电脑端
        C --> D[Flask API接收请求]
        D --> E[自动识别券类型/参数]
        E --> F[请求京东领券接口]
        F --> G[写入日志/返回结果]
    end
    G --> H[用户查收券/日志]
```

---

## 常见问题排查

<details>
<summary>API无法访问</summary>

- 检查手机和电脑是否同一WiFi。
- 电脑防火墙是否放行5000端口。
- 用手机浏览器访问 `http://电脑IP:5000/auto_coupon?url=test` 测试连通性。
</details>

<details>
<summary>未领到券</summary>

- 检查CK是否有效，接口参数是否和微信内抓包一致。
- 券已被抢光、限领、风控等也可能导致无法领取。
</details>

<details>
<summary>日志无记录</summary>

- 确认Flask服务和Auto.js脚本均在运行。
</details>

<details>
<summary>券类型不支持</summary>

- 可抓包补充新接口，联系开发者优化。
</details>

<details>
<summary>Auto.js无反应</summary>

- 检查通知栏监听权限、网络权限是否开启。
- 检查脚本是否在运行。
</details>

---

## 进阶玩法
- **多账号支持**：可扩展支持多京东账号自动切换。
- **推送结果**：可将领券结果通过微信/企业微信/Bark等推送到手机，实时提醒。
- **日志分析**：可用Excel等工具分析 `jd_coupon.log`，统计领券成功率。
- **支持更多券类型**：如遇到新券格式，抓包补充参数即可。

---

## 贡献与反馈

- 欢迎提交 Issue 或 PR 贡献代码、补充文档、反馈新券类型！
- 如需定制开发、遇到疑难问题可在 Issue 区留言。

---

## 免责声明

> 本项目仅供学习交流，请勿用于任何商业或非法用途。使用过程中造成的任何后果由使用者自行承担。 