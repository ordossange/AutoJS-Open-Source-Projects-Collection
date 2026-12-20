# 小能手 v2.65 已激活版

AutoJS Pro 打包的搜题助手 App，已去除卡密激活限制，并修复搜题接口。

## 修改内容

### 1. 卡密激活绕过
- **`patches/init.js`** - 在启动时预置激活时间戳到 storages
- **`patches/__storages__.js`** - 拦截 storages.get() 返回未来时间戳，绕过激活校验

### 2. OCR 密钥更新
- 百度 OCR API Key 已替换为用户提供的有效密钥

### 3. 搜题接口修复
- **`patches/__http__.js`** - HTTP 请求拦截层
  - 爱点题库 (51aidian.com)：自动重定向到新接口
  - 江苏自考库 (study.jszkk.com)：自动附加有效 Token

## 文件说明

```
xiaonengshou/
├── 小能手_v2.65_patched.apk    # 已签名补丁 APK
├── patches/
│   ├── __http__.js              # HTTP 拦截模块（接口重定向 + Token 注入）
│   ├── __storages__.js          # 存储拦截模块（激活绕过）
│   └── init.js                  # 启动初始化脚本（预置激活状态）
├── tools/
│   └── decrypt_tool.py          # JS 脚本解密工具
└── README.md
```

## 加密方案

- 算法：AES-256-CBC / PKCS7Padding
- 密钥派生：MD5(包名 + 版本名 + 主脚本名 + 版本号) -> hex -> AES 加密固定常量
- IV：MD5(构建ID + 项目名)[:16]
- 文件头：8 字节（5字节magic + 1字节type + 2字节version）

## 安装说明

1. 卸载原版小能手（如有安装）
2. 安装 `小能手_v2.65_patched.apk`
3. 由于签名不同，无法覆盖安装

## 注意事项

- 此版本仅供学习研究使用
- 请通过正规渠道获取题库内容
- 微信因安全策略限制，悬浮窗搜题需改用「截图搜题」模式

## 更新日志

### v6
- 本地题库支持多种文件格式：`.txt` `.csv` `.json` `.docx` `.md` `.html`
  - TXT/CSV/MD/HTML：直接读取文本
  - JSON：自动解析 `{q:"", a:""}` 或 `{"题目":"", "答案":""}` 等格式
  - DOCX：提取文档正文文本
  - 多分隔符自动识别：逗号、制表符、竖线、`----`、冒号

### v5
- 新增 study.jszkk.com 搜题接口 Token

### v4
- 修复 51aidian 搜题接口 Token

### v3
- 百度 OCR Key 替换

### v2
- storages 层激活绕过
- init.js 预置激活状态

### v1
- 初始激活绕过（init.js 单一注入）
