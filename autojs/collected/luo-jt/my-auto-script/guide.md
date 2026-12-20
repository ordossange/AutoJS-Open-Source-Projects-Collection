# 免打包远程热更新自动化脚本项目部署与操作指南

本向导将为您提供手把手的环境搭建、代码上传及 APK 一键打包说明，帮助您在真我（Realme）手机上快速跑通本项目。

---

## 📂 项目结构回顾

本地工作区中已生成了以下核心配置文件，您可以直接点击访问：
1. [project.json](file:///d:/auto_apk/project.json)：项目打包参数配置文件。
2. [main.js](file:///d:/auto_apk/main.js)：手机端运行的“壳程序”，包含无障碍权限强制校验、超时自动回滚至本地备份。
3. [backup_bot.js](file:///d:/auto_apk/backup_bot.js)：本地回滚滑动备份脚本。
4. [remote_video_bot.js](file:///d:/auto_apk/remote_video_bot.js)：部署到云端的动态脚本，包含自适应坐标、防风控随机滑动、发呆及多线程弹窗守护。

---

## 🛠️ 第一步：搭建联调与同步环境 (VS Code ↔ 手机)

无需安装 Android SDK。使用 VS Code 插件可以直接将电脑上的代码同步到手机端的 AutoX.js 中进行调试与打包。

1. **手机端安装 AutoX.js App**：
   - 从官方或开源渠道下载安装 `AutoX.js` 的 `universal` 版或对应真我手机架构的 APK。
2. **VS Code 安装插件**：
   - 在 VS Code 插件市场搜索并安装 `Autox.js-VSCodeExt`。
3. **建立局域网联调连接**：
   - 确保 **电脑与手机连接在同一个 Wi-Fi 网络** 下。
   - **在 VS Code 中启动服务**：在 VS Code 中按快捷键 `Ctrl+Shift+P` (Mac 为 `Cmd+Shift+P`)，输入并选择 `AutoX.js: Start Server`。右下角会提示“服务已开启”。
   - **获取电脑 IP**：按 `Ctrl+Shift+P` 输入 `AutoX.js: Show IP`，记录弹出的电脑局域网 IP 地址。
   - **在手机端连接**：打开手机上的 AutoX.js 客户端，侧边栏开启“连接电脑”功能，输入刚才获取的电脑 IP，点击确定。
   - 此时，VS Code 的输出控制台中会显示手机已成功连接。

---

## 🌐 第二步：上传云端脚本并获取 Raw CDN 直链

为了实现免翻墙的高速直连拉取，我们采用 **GitHub 托管 + jsDelivr 国内加速节点** 方案。

1. **上传文件**：
   - 在您的 GitHub 上创建一个公开仓库（如命名为 `my-auto-script`）。
   - 将 `remote_video_bot.js` 文件提交并推送到该仓库的 `main` 分支。
2. **生成高速免翻墙 CDN 链接**：
   - 按照以下格式拼接出您的国内加速直连 URL：
     ```text
     https://gcore.jsdelivr.net/gh/你的GitHub用户名/你的仓库名@分支名/remote_video_bot.js
     ```
     *例如：* 如果您的 GitHub 用户名为 `alex`，仓库名为 `video-tool`，分支为 `main`，则直链为：
     `https://gcore.jsdelivr.net/gh/alex/video-tool@main/remote_video_bot.js`
3. **修改壳程序配置**：
   - 打开本地的 [main.js](file:///d:/auto_apk/main.js)，将第 8 行的 `REMOTE_SCRIPT_URL` 替换为您拼接出的 CDN 链接并保存：
     ```javascript
     var REMOTE_SCRIPT_URL = "https://gcore.jsdelivr.net/gh/alex/video-tool@main/remote_video_bot.js";
     ```

---

## 📦 第三步：一键打包 APK 并安装

AutoX.js 的打包任务完全是在手机端执行的，电脑只负责同步文件。

1. **同步项目至手机**：
   - 在 VS Code 中打开本项目的文件夹 `auto_apk`。
   - 按快捷键 `Ctrl+Shift+P`，输入并选择 `AutoX.js: Save Project` (保存项目)。
   - 此时整个项目文件夹（包含 `project.json`, `main.js`, `backup_bot.js`）会被自动同步并保存在手机端 AutoX.js 的本地项目列表中。
2. **在手机上打包应用**：
   - 打开手机端的 AutoX.js App，点击底部的“项目”选项卡。
   - 找到名为 **“免打包自动化壳程序”** 的项目。
   - 点击该项目右侧的“三个点”菜单按钮，选择 **“打包应用” (Build APK)**。
   - **配置打包选项**：
     - **签名**：若无自定义签名，选择使用“默认签名”即可。
     - **CPU 架构**：真我手机一般为 arm64，建议勾选 `arm64-v8a`（如需兼容旧机型可以多选 `armeabi-v7a`）。
     - 确认无误后点击“打包/打包生成”。
   - 打包完成后，APP 会自动下载并保存 APK 到手机存储。在提示中直接点击“安装”即可将其安装到真我手机桌面。

---

## 🔒 第四步：真我手机（Android 11+）权限与保活配置（核心关键）

Android 系统（尤其是 Realme UI 系统的省电策略）会频繁杀掉后台服务和无障碍连接，必须按以下步骤设置以确保脚本稳定运行：

1. **开启无障碍服务**：
   - 启动安装好的“免打包自动化壳程序”App。
   - 程序会主动提示并跳转至系统无障碍设置。在“已下载的服务/无障碍快捷方式”中找到该应用并**开启无障碍服务**。
2. **开启悬浮窗权限**：
   - 程序会跳转或提示开启悬浮窗。在系统“显示在其他应用上”设置里，找到壳程序并勾选“允许”。
3. **设置电池无限制（白名单保活）**：
   - 长按桌面壳程序图标 -> 点击“应用信息” -> 进入“电池使用情况”（或“电池管理”）。
   - 开启 **“允许后台活动”** 和 **“允许完全后台行为”**。
   - 关闭“智能耗电保护”。
4. **锁定后台任务**：
   - 调出手机的“最近任务界面”（多任务卡片）。
   - 找到壳程序卡片，点击卡片右上角的“三个点”，选择 **“锁定” (Lock)**。被锁定后卡片上会有一个小锁图标，防止清理内存时被一键杀掉。
5. **开启自启动**：
   - 在手机“设置 -> 应用 -> 应用自启动管理”中，将本应用勾选为允许自启动。

完成上述所有配置后，启动您的“壳程序”应用，它将在 5 秒内连接网络拉取云端脚本并执行；若无网，则会自动启动本地的备份逻辑。
