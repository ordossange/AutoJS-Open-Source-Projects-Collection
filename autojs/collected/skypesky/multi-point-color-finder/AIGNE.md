# 迁移笔记

## 项目状态

**项目**: Rust + Tauri 2 + React + TypeScript

## 重要原则

⚠️ **功能和界面必须 1:1 移植** - 所有功能和界面必须严格按照原有设计实现

## 移植原则

1. **界面布局**: 参考现有的 React + Ant Design 组件
2. **功能逻辑**: 参考 Rust 后端的图像处理算法
3. **样式细节**: 参考现有的样式和布局参数 (宽度、高度、边距等)
4. **验证方式**: 使用 `npm run tauri dev` 验证

## 技术栈

| 层级 | 方案 |
|------|------|
| UI 框架 | Tauri 2 + React |
| 图像处理 | image crate (Rust) |
| 网络 | tokio + std::net |
| 序列化 | serde_json |
| 日志 | tracing |

## 当前进度

### 已完成 ✅

#### Rust 后端
- [x] `set_screen_image` - 设置屏幕图像
- [x] `get_screen_size` - 获取屏幕尺寸
- [x] `get_pixel` - 获取像素颜色
- [x] `get_rect_data` - 获取区域像素数据
- [x] `compare_color` - 多点比色算法
- [x] `find_multi_color` - 多点找色算法
- [x] `anchors_compare_color` - 锚点比色算法
- [x] `anchors_find_color` - 锚点找色算法
- [x] `create_autojs_find_code` - 生成 AutoJS 找色代码
- [x] `create_autojs_cmp_code` - 生成 AutoJS 比色代码
- [x] `create_diy_code` - 生成自定义找色代码
- [x] `create_anchors_cmp_code` - 生成锚点比色代码
- [x] `create_anchors_find_code` - 生成锚点找色代码
- [x] `import_color_infos` - 从剪贴板导入颜色
- [x] `rotate_image` - 旋转图像 90°
- [x] `load_image_file` - 加载图片文件
- [x] `save_image_file` - 保存图片文件
- [x] `connect_aj` - 连接 AJ 设备
- [x] `get_aj_status` - 获取连接状态
- [x] `disconnect_aj` - 断开连接
- [x] `get_local_ips` - 获取本机 IP
- [x] `capture_screen` - 截图
- [x] `get_loupe_data` - 获取放大镜数据

#### React 前端
- [x] 图像显示与缩放 (30%-200%)
- [x] 放大镜 (120x120)
- [x] 颜色列表 (添加/删除/勾选)
- [x] 矩形选择
- [x] 格式选项: AJ找色/AJ比色/自定义找色/锚点找色测试/锚点比色测试
- [x] 测试结果显示 + 找到位置指示器
- [x] 剪贴板导入
- [x] 颜色项右键菜单
- [x] 拖放图片
- [x] 状态栏

### 未完成 ❌

#### 前端界面差异
1. **左侧面板布局不同** - 左侧包含: 模式选择下拉框、截图/加载/保存/旋转/测试按钮、精度下拉框、测试结果文本框、格式下拉框、缩放下拉框、范围文本框(右键菜单)、区域裁剪按钮、生成代码按钮、代码输出文本框、复制按钮、清空按钮
2. **右侧面板缺少放大镜刷新间隔设置**
3. **锚点列** - ColorInfos 在锚点模式下显示额外的"锚点"列
4. **设置窗口** - 有独立的配置窗口
5. **Tab 多图支持** - 支持多图片 Tab 切换
6. **设置持久化** - 使用 JSON 配置文件保存设置

#### 缺少的格式支持
- AT找色/AT比色/AT锚点找色/AT锚点比色
- 大漠找色
- 按键找色/按键比色
- EC找色/EC比色
- 触动找色/触动比色
- 自定义找色/自定义比色 (JSON 格式)

#### Rust 后端待完成
- [ ] AJ 连接完整实现 (发送 init/cap/send 脚本)
- [ ] 截图自动推送到前端
- [ ] 更多格式的代码生成

## 注意事项

1. 确保 TCP 协议与 AutoJS 兼容 (端口 9317 控制, 5678 截图)
2. **验证方式**: 开发过程中使用 `npm run tauri dev` 验证
3. **代码检查**: 每次修改 Rust 代码后，必须先执行 `cargo check` 确认编译通过，再启动开发服务器

## 开发流程

1. 修改 Rust 代码
2. 执行 `cargo check` 确认编译通过
3. 执行 `npm run tauri dev` 启动开发服务器
4. 在浏览器中验证功能
