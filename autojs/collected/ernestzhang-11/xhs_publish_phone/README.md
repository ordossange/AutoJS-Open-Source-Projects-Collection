# 小红书自动发布系统

基于飞书多维表格和Auto.js的小红书笔记自动发布系统，采用分布式架构设计，每个手机独立运行处理对应账号的任务。

## 🌟 系统特点

- ✅ **分布式架构**：无需服务器，每个手机独立运行
- ✅ **智能任务分配**：基于账号名称自动分配任务
- ✅ **实时通知**：飞书消息通知发布状态
- ✅ **错误处理**：完善的重试机制和错误恢复
- ✅ **即插即用**：新增设备只需配置账号名称
- ✅ **支持视频**：支持图片和视频内容发布

## 📋 环境要求

### 手机端
- Android 7.0+ 系统
- Auto.js Pro 应用
- 小红书 App（已登录对应账号）
- 稳定的网络连接

### 权限要求
- 无障碍服务权限
- 存储权限
- 截图权限（可选，用于错误记录）

## 🚀 快速开始

### 1. 飞书准备工作

#### 创建飞书应用
1. 登录[飞书开放平台](https://open.feishu.cn/)
2. 创建企业自建应用
3. 获取 App ID 和 App Secret
4. 配置权限：多维表格（bitable）、云文档（drive）

#### 准备飞书多维表格
创建多维表格，包含以下字段：

| 字段名 | 类型 | 说明 | 示例 |
|--------|------|------|------|
| 品 | 单行文本 | 商品名称 | "手机贴" |
| 发布账号 | 单行文本 | 小红书账号名称 | "账号A" |
| 视频 | 附件 | 视频文件 | video.mp4 |
| 标题 | 多行文本 | 笔记标题 | "秋日穿搭分享" |
| 正文 | 多行文本 | 笔记正文 | "今天分享一套超美的秋装..." |
| 话题 | 多选/文本 | 话题标签 | ["#秋日穿搭", "#OOTD"] |
| 发布时间 | 日期时间 | 计划发布时间 | 2024-01-01 12:00:00 |
| status | 单选 | 发布状态 | "待发布/发布中/已发布/发布失败" |
| error_message | 多行文本 | 错误信息 | "图片上传失败" |

#### 创建飞书Webhook机器人
1. 在飞书群中添加"自定义机器人"
2. 设置机器人名称："小红书发布助手"
3. 复制生成的 Webhook URL

### 2. 安装部署

#### 下载Auto.js Pro
从官方渠道下载并安装Auto.js Pro应用

#### 导入项目
1. 将整个项目文件夹导入到Auto.js中
2. 确保所有文件结构完整

#### 配置系统
编辑 `src/config.js` 文件：

```javascript
module.exports = {
    // 当前手机对应的小红书账号配置
    account: {
        name: "账号A",           // 每个手机设置不同的账号名
        deviceName: "手机A"      // 可选，用于日志区分
    },

    // 飞书配置
    feishu: {
        appId: "your_app_id",                    // 替换为实际的App ID
        appSecret: "hSROo4WwzjbVCdqg1aZIffLhFAGUbT0O", // 已配置
        appToken: "Pyw7bsxDiaSkKXsBwUqc9DH4n5c",        // 已配置
        tableId: "tblm8VXL99Bt9lcK",                     // 已配置
        baseUrl: "https://open.feishu.cn"
    },

    // 飞书通知配置
    notification: {
        webhook: {
            url: "https://open.feishu.cn/open-apis/bot/v2/hook/your_webhook_url" // 替换为实际的Webhook URL
        }
    },

    // 其他配置保持默认即可
};
```

#### 多设备部署
为每个设备进行独立配置：

**设备A配置：**
```javascript
account: {
    name: "账号A",
    deviceName: "手机A"
}
```

**设备B配置：**
```javascript
account: {
    name: "账号B",
    deviceName: "手机B"
}
```

### 3. 运行系统

#### 方式一：使用新的模块化系统（推荐）

**启动系统**
在Auto.js中运行 `src/main_new.js` 脚本

**配置系统**
编辑 `src/config/` 目录下的配置文件：
- `account.js`: 设置账号名称和设备名称
- `feishu.js`: 配置飞书应用信息
- `notification.js`: 配置Webhook URL

**测试功能**
```javascript
// 在Auto.js中运行测试脚本
require('./src/test/XhsUploadTest');

// 或运行示例脚本
require('./src/examples/BasicUpload');
require('./src/examples/ConfigDemo');
require('./src/examples/SystemStatus');
```

#### 方式二：使用原始系统

**启动系统**
在Auto.js中运行 `src/main.js` 脚本

**配置系统**
编辑 `src/config.js` 文件

#### 添加发布任务
在飞书多维表格中添加记录：
1. 设置"发布账号"为对应设备账号名
2. 填写"标题"、"正文"等内容
3. 上传视频或图片文件
4. 设置状态为"待发布"

#### 监控发布
系统会自动：
- 轮询飞书表格获取待发布任务
- 下载媒体文件到本地
- 在小红书中执行发布操作
- 更新发布状态到表格
- 发送通知到飞书群

## 📁 项目结构

```
xhs_publish_phone/
├── src/                          # 源代码目录
│   ├── config/                   # 配置文件目录
│   │   ├── index.js             # 配置主入口
│   │   ├── account.js           # 账号配置
│   │   ├── feishu.js            # 飞书配置
│   │   ├── polling.js           # 轮询配置
│   │   ├── notification.js      # 通知配置
│   │   ├── xhs.js               # 小红书配置
│   │   ├── files.js             # 文件配置
│   │   └── logging.js           # 日志配置
│   ├── core/                     # 核心模块目录
│   │   ├── AutoPublisher.js     # 系统核心类
│   │   └── XiaohongshuUploader.js # 基础上传器类
│   ├── services/                # 服务模块目录
│   │   ├── feishu_service.js    # 飞书API服务
│   │   ├── xhs_service.js       # 小红书自动化服务
│   │   ├── notification_service.js # 消息通知服务
│   │   ├── file_service.js      # 文件操作服务
│   │   └── XhsIntegratedService.js # 集成服务
│   ├── utils/                    # 工具模块目录
│   │   ├── logger.js             # 日志工具
│   │   └── utils.js              # 通用工具函数
│   ├── test/                     # 测试文件目录
│   │   └── XhsUploadTest.js     # 上传功能测试
│   ├── examples/                 # 示例文件目录
│   │   ├── BasicUpload.js        # 基础上传示例
│   │   ├── ConfigDemo.js         # 配置演示示例
│   │   └── SystemStatus.js       # 系统状态监控示例
│   ├── main.js                   # 原主程序入口（保留）
│   ├── main_new.js               # 新主程序入口（推荐）
│   └── config.js                 # 原配置文件（保留）
├── docs/                         # 文档目录
│   ├── ProjectStructure.md       # 项目结构说明
│   └── README.md                 # 文档说明
├── 小红书上传功能.js             # 原上传脚本（保留）
├── project.json                  # Auto.js 项目配置
├── package.json                  # Node.js 项目配置
├── 小红书自动发布技术文档.md       # 详细技术文档
└── README.md                     # 项目说明文档
```

## 🔧 功能特性

### 自动化发布流程
1. **任务获取**：定期检查飞书表格中的待发布任务
2. **媒体下载**：自动下载视频/图片文件到本地缓存
3. **应用启动**：自动启动小红书应用
4. **内容填写**：自动填写标题、正文、话题标签
5. **商品关联**：自动添加商品链接（如果有）
6. **发布确认**：自动确认发布操作
7. **状态更新**：更新发布状态到飞书表格

### 智能错误处理
- **重试机制**：失败自动重试，智能退避
- **错误分类**：区分不同类型的错误并针对性处理
- **现场保存**：自动截图保存错误现场
- **实时通知**：失败时立即发送飞书通知

### 任务分配机制
- **账号隔离**：每个设备只处理对应账号的任务
- **状态锁定**：发布中的任务不会被重复获取
- **负载均衡**：任务按创建时间顺序处理

## ⚙️ 配置说明

### 轮询配置
```javascript
polling: {
    interval: 30000,        // 30秒检查一次
    errorInterval: 60000,   // 错误时等待1分钟
    maxRetries: 3,          // 最大重试次数
    timeout: 10000          // 请求超时时间
}
```

### 通知配置
```javascript
notification: {
    settings: {
        enableSuccess: false,    // 是否通知成功
        enableFailure: true,     // 是否通知失败
        enableWarning: true,     // 是否通知警告
        includeScreenshot: true  // 是否包含截图
    }
}
```

### 文件配置
```javascript
files: {
    imageCacheDir: "/storage/emulated/0/Android/data/com.xingin.xhs/cache/xhs_auto",
    maxImageSize: 1920,        // 最大图片尺寸
    compressQuality: 85        // 压缩质量
}
```

## 🔍 故障排除

### 常见问题

**1. 飞书API调用失败**
- 检查飞书应用权限配置
- 验证App ID、App Secret等凭证
- 确认网络连接状态

**2. 获取不到待发布任务**
- 确认表格中的"发布账号"字段配置正确
- 检查status字段是否为"待发布"
- 验证飞书多维表格权限

**3. 小红书UI元素找不到**
- 更新UI选择器适配新版本
- 检查小红书App版本兼容性
- 通过飞书通知及时发现问题

**4. 消息通知失败**
- 验证Webhook URL配置
- 检查飞书机器人是否被禁用
- 确认网络连接状态

### 调试方法

**1. 查看日志**
- 日志位置：`/sdcard/xhs_auto_logs/`
- 日志级别：可在config.js中调整为DEBUG

**2. 独立测试**
运行 `小红书上传功能.js` 进行独立功能测试

**3. 飞书通知监控**
通过飞书群消息实时监控系统状态

## 🛡️ 安全注意事项

1. **专用账号**：使用专用的小红书测试账号
2. **频率控制**：通过轮询间隔控制发布频率
3. **权限最小化**：只申请必要的飞书API权限
4. **配置保护**：妥善保管敏感配置信息
5. **合规使用**：遵守小红书和飞书平台用户协议

## 📖 详细文档

- [技术文档](./小红书自动发布技术文档.md) - 完整的技术实现文档

## 🤝 技术支持

如遇到问题，请提供：
1. 错误日志文件
2. 飞书通知截图
3. 配置文件信息（隐藏敏感信息）
4. 具体的操作步骤

## 📄 许可证

本项目仅供学习和研究使用，请遵守相关平台的使用条款。

## ⚠️ 免责声明

本项目仅用于学习和研究目的，请遵守相关平台的服务条款和法律法规。使用本系统所产生的任何后果由用户自行承担。

---

**开发者提醒**：请确保在合法合规的前提下使用本系统，尊重平台规则，避免过度自动化操作。