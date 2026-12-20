# OHC 插件市场官方源 (ohc-plugins)

本仓库是 [AutoX / OHC](https://github.com/cho-qiu/AutoX) 插件扩展中心的官方推荐市场源。

---

## 插件清单文件

- **核心清单**：[`market.json`](./market.json)
- **原始源地址 (Raw URL)**：
  ```text
  https://raw.githubusercontent.com/cho-qiu/ohc-plugins/main/market.json
  ```
- **国内加速镜像 (自动轮询支持)**：
  - `https://ghproxy.net/https://raw.githubusercontent.com/cho-qiu/ohc-plugins/main/market.json`
  - `https://testingcf.jsdelivr.net/gh/cho-qiu/ohc-plugins@main/market.json`

---

## 已拆分可选 OCR 插件使用说明

### 1. Tesseract OCR 插件 (`org.autojs.plugin.tesseract`)
- **全局自动注入变量**：`tesseract`（启用插件后无需手动 `$plugins.load`，也可通过 `plugins.load("org.autojs.plugin.tesseract")` 显式加载）
- **脚本示例**：
  ```js
  // tessdataPath 为包含 tessdata/ 子目录的父目录路径
  let text = tesseract.ocr(captureScreen(), "/sdcard/tesseract", "chi_sim+eng");
  log(text);

  // 或获取底层 TessBaseAPI 进行高级配置
  let api = tesseract.create("/sdcard/tesseract", "eng");
  api.setImage(captureScreen().bitmap);
  log(api.getUTF8Text());
  api.recycle();
  ```

### 2. Google MLKit 日韩梵文扩展插件 (`org.autojs.plugin.mlkit.extra`)
- **全局自动注入变量**：`mlkit_extra`（启用后直接使用，支持 `ja` 日文、`ko` 韩文、`sa`/`hi` 梵文）
- **脚本示例**：
  ```js
  let img = captureScreen();
  let res = mlkit_extra.ocr(img, "ja");
  log(res.text);

  // 仅获取纯文本
  let plain = mlkit_extra.ocrText(img, "ko");
  log(plain);
  ```

---

## 构建与发布至 GitHub (`cho-qiu/ohc-plugins`)

1. 在项目根目录构建两个独立插件 APK：
   ```powershell
   .\gradlew.bat :plugins:tesseract:assembleRelease :plugins:mlkit-extra:assembleRelease
   ```
2. 使用脚本一键推送 `market.json`、`README.md` 与 `plugins/release/*.apk` 至 GitHub Release：
   ```powershell
   $env:GITHUB_TOKEN = "你的_GitHub_PAT"
   .\plugins\publish-release.ps1
   ```

---

## 插件规范格式说明

在 `market.json` 中，每个插件项包含以下字段：

```json
{
  "id": "插件唯一英文标识",
  "packageName": "org.autojs.plugin.xxxx",
  "name": "插件中文展示名称",
  "version": "v1.0.0",
  "description": "插件详细功能描述与特性说明",
  "downloadUrl": "APK下载直链 (支持 GitHub Releases 直链或自建CDN直链)",
  "author": "作者或团队名称",
  "tags": ["标签1", "标签2"],
  "isBuiltIn": false
}
```
