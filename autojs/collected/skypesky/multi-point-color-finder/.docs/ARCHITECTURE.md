# 项目架构

## 技术栈

- **前端**: React 18 + TypeScript + Vite 7 + Ant Design 5 + ahooks
- **后端**: Rust + Tauri 2

## 目录结构

```
├── src/                      # React 前端源码
│   ├── main.tsx             # 前端入口
│   ├── App.tsx              # 主应用组件
│   ├── components/          # React 组件
│   │   ├── AppShell.tsx    # 应用外壳布局
│   │   ├── HeaderBar.tsx   # 顶部栏
│   │   ├── LeftSider.tsx   # 左侧面板容器
│   │   ├── LeftPanelTop.tsx    # 左侧面板（截图、导入等按钮）
│   │   ├── LeftPanelBottom.tsx # 左侧面板底部
│   │   ├── RightSider.tsx  # 右侧面板容器
│   │   ├── ColorTable.tsx   # 颜色信息表格
│   │   ├── ImageDisplay.tsx    # 图像显示区域
│   │   ├── ImageTabs.tsx   # Tab 标签栏
│   │   ├── ImagePlaceholder.tsx   # 图像占位符
│   │   ├── LoupeCanvas.tsx # 放大镜画布
│   │   ├── ContextMenu.tsx # 右键菜单
│   │   ├── StatusBar.tsx   # 状态栏
│   │   ├── MainContent.tsx # 主内容区
│   │   ├── Dialogs.tsx     # 对话框容器
│   │   ├── ThemeProvider.tsx  # 主题提供者
│   │   ├── WelcomeGuide.tsx  # 欢迎指南
│   │   ├── LicenseDialog.tsx # 许可证对话框
│   │   ├── Settings.tsx   # 设置面板
│   │   ├── IpInputDialog.tsx  # IP 输入对话框
│   │   ├── UnlicensedView.tsx   # 未授权视图
│   │   └── SettingsPanels/   # 设置面板子组件
│   │       ├── GeneralTab.tsx
│   │       ├── ImportExportTab.tsx
│   │       └── ShortcutsTab.tsx
│   ├── contexts/            # React Context
│   │   ├── DeviceContext.tsx   # 设备连接状态管理
│   │   ├── ImageContext.tsx   # 图像和 Tab 状态管理
│   │   └── SettingsContext.tsx   # 设置状态管理
│   ├── hooks/              # React Hooks（约 40+ 个）
│   │   ├── useScreenshot.ts     # 截图功能
│   │   ├── useImportImage.ts    # 导入图片
│   │   ├── useDropImage.ts      # 拖放图片
│   │   ├── useTabManagement.ts  # Tab 管理
│   │   ├── useDeviceConnection.ts   # 设备连接
│   │   ├── useColorActions.ts   # 颜色操作
│   │   ├── useCodeOperations.ts # 代码生成操作
│   │   ├── useImageRotation.ts  # 图像旋转
│   │   ├── useClipboardImport.ts    # 剪贴板导入
│   │   ├── useLoupe.ts      # 放大镜功能
│   │   ├── useMouseMove.ts  # 鼠标移动
│   │   ├── useMouseDown.ts  # 鼠标按下
│   │   ├── useMouseUp.ts    # 鼠标释放
│   │   ├── useKeyboardShortcuts.ts  # 键盘快捷键
│   │   ├── useClearAll.ts   # 清除所有
│   │   ├── useSaveImage.ts  # 保存图片
│   │   ├── useSettings.ts   # 设置管理
│   │   ├── useLicense.ts    # 许可证
│   │   └── ...              # 更多 hooks
│   ├── types/              # TypeScript 类型定义
│   │   └── index.ts        # 所有类型定义
│   ├── i18n/               # 国际化
│   │   └── index.ts        # 中英文翻译
│   ├── theme/              # Ant Design 主题
│   │   └── index.ts        # 主题配置
│   └── utils/              # 工具函数
│       ├── canvas.ts       # Canvas 相关工具
│       ├── color.ts        # 颜色工具
│       ├── constants.ts    # 常量定义
│       └── logger.ts       # 日志工具
├── src-tauri/              # Rust 后端源码
│   └── src/
│       ├── main.rs         # 后端入口
│       ├── lib.rs          # 主库文件（Tauri 命令）
│       ├── adb.rs          # ADB 通信
│       ├── color.rs        # 颜色比较/查找算法
│       ├── license.rs      # RSA-2048 许可证验证
│       ├── settings.rs     # 设置存储
│       ├── screenshot.rs   # 截图功能
│       ├── aj_helper.rs    # AutoJs 辅助函数
│       ├── image_utils.rs  # 图像处理工具
│       └── commands/       # Tauri 命令模块
│           ├── mod.rs
│           └── window.rs
└── docs/                   # VitePress 文档
```

## 前端核心概念

### Context 架构

三个主要的 Context 管理不同领域的状态：

| Context | 职责 | 状态管理方式 |
|---------|------|-------------|
| `DeviceContext` | 设备连接、IP 配置 | React Context + useState |
| `ImageContext` | 图像、Tab、颜色、画布 | ahooks useReactive |
| `SettingsContext` | 应用设置 | React Context + useState |

### 图像和 Tab 管理

- `ImageContext` 使用 `useReactive` 管理全局状态
- 每个 Tab 存储独立的 `OffscreenCanvas` 图像和颜色信息
- Tab 切换时自动保存/恢复状态
- `useTabManagement.ts` 处理 Tab 的切换和关闭

### 颜色系统

- `ColorInfo` 类型定义颜色点信息（坐标、颜色值、选中状态）
- 颜色操作通过 `useColorActions.ts` 管理
- 支持 5 种代码格式：AutoJs 找色/比色、大漠找色、锚点找色/比色

## 后端架构

### 核心模块

| 模块 | 功能 |
|------|------|
| `adb.rs` | Android Debug Bridge 通信、连接管理 |
| `color.rs` | 颜色比较/查找算法、代码生成 |
| `license.rs` | RSA-2048 许可证验证（设备绑定） |
| `settings.rs` | JSON 文件持久化设置存储 |
| `screenshot.rs` | 屏幕截图功能 |
| `image_utils.rs` | 图像处理工具（旋转等） |
| `aj_helper.rs` | AutoJs 格式辅助函数 |

### Tauri 命令

所有命令通过 `generate_handler![]` 在 `lib.rs::run()` 中注册。

## 支持的颜色格式（仅 5 种）

1. AutoJs 找色
2. AutoJs 比色
3. 大漠 找色
4. 锚点 找色
5. 锚点 比色

## Rust 后端命令对照表

| 功能 | 命令 | 说明 |
|------|------|------|
| 设置屏幕图像 | `set_screen_image` | 设置当前屏幕图像 |
| 获取屏幕尺寸 | `get_screen_size` | 获取屏幕宽高 |
| 获取像素颜色 | `get_pixel` | 获取指定坐标像素颜色 |
| 获取区域像素 | `get_rect_data` | 获取区域像素数据 |
| 多点比色 | `compare_color` | 多点颜色比较 |
| 多点找色 | `find_multi_color` | 多点颜色查找 |
| 锚点比色 | `anchors_compare_color` | 锚点颜色比较 |
| 锚点找色 | `anchors_find_color` | 锚点颜色查找 |
| 生成 AutoJS 找色代码 | `create_autojs_find_code` | 生成 AutoJS 找色代码 |
| 生成 AutoJS 比色代码 | `create_autojs_cmp_code` | 生成 AutoJS 比色代码 |
| 旋转图像 | `rotate_image` / `rotate_screen_image` | 图像旋转90° |
| 放大镜数据 | `get_loupe_data` | 获取放大镜数据 |
| 剪贴板导入 | `import_color_infos` | 从剪贴板导入颜色 |
| ADB 截图 | `adb_screenshot` / `adb_screenshot_raw` | ADB 截图 |
| ADB 连接设备 | `adb_connect` / `adb_get_devices` | ADB 连接管理 |

## 许可证系统

应用需要绑定设备 ID 的 RSA-2048 许可证。未注册用户：
- 无法关闭许可证对话框
- 无法访问主应用
- 只能输入许可证密钥或退出应用

后端许可证命令：`get_license_status`、`save_license`、`get_device_id`、`exit_app`
