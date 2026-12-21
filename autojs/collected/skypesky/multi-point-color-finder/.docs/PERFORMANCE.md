# Performance Optimization

## 性能优化清单

### 高优先级

| # | 问题 | 位置 | 说明 | 状态 |
|---|------|------|------|------|
| 1 | `colorColumns` 每次渲染重建 | `App.tsx:1766` | Table columns 应该用 `useMemo` 缓存 | ✅ 已完成 |
| 2 | `find_multi_color_wrapper` 暴力遍历 | `color.rs:127-145` | 全图遍历找色，考虑步长采样或多线程 | ✅ 已完成 |
| 11 | 截图传输 Base64 编解码开销 | `adb_screenshot` | 截图传 Base64，导入图片传 RGBA | ✅ 已完成 |

### 中优先级

| # | 问题 | 位置 | 说明 | 状态 |
|---|------|------|------|------|
| 3 | `contextMenuItems` 每次重建 | `App.tsx:1900` | 用 `useMemo` 缓存 | 待优化 |
| 4 | `Tabs items` 每次重建 | `App.tsx:2502` | 用 `useMemo` 缓存 | 待优化 |
| 5 | `Table dataSource` 每次重建 | `App.tsx:2807` | 用 `useMemo` 缓存 | 待优化 |
| 6 | `get_pixel` 边界检查冗余 | `color.rs:4-11` | 循环内重复边界检查 | 待优化 |
| 7 | `updateSetting` 每次都 IPC 保存 | `useSettings.ts:42-52` | 考虑 debounce | 待优化 |

### 低优先级

| # | 问题 | 位置 | 说明 | 状态 |
|---|------|------|------|------|
| 8 | `handleMouseMove` 依赖 `state` | `App.tsx:963` | `state` 代理对象导致频繁重建 | 待优化 |
| 9 | 键盘快捷键 useEffect 依赖过多 | `App.tsx:1929` | 任何依赖变化都重新注册监听器 | 待优化 |
| 10 | Resize 事件监听器清理问题 | `App.tsx:605` | 使用 `useRef` 存储 `resizing` 状态 | 待优化 |

---

## 优化记录

### 2026-03-31

#### 高优先级

3. **`adb_screenshot_raw` 原始 RGBA 传输** - `lib.rs:384-400`
   - 问题：
     - 截图使用 Base64 编码传输，体积增加 33%
     - 导入图片使用传统 Image + drawImage 渲染方式
     - 旋转需要后端处理，涉及 PNG 编解码，质量有损失
   - 方案：
     - 新增 `adb_screenshot_raw` 命令返回原始 RGBA 数据
     - 前端存储 RGBA 数据，使用 `putImageData` 直接渲染
     - 显示旋转通过 Canvas transform 实现，无需重新编码
   - 效果：
     - 截图传输：去掉 Base64 编解码，预计节省 ~50ms
     - 渲染：putImageData 比创建 Image 对象更快
     - 旋转：显示旋转变换，毫秒级响应，完全无损
   - 限制：
     - Tab 切换时 RGBA 数据不保留（Uint8Array 较大），会回退到 Image 模式
     - 导入本地图片没有 RGBA 数据，会回退到 Image 模式

### 2026-03-30

#### 高优先级

1. **`colorColumns` useMemo 缓存** - `App.tsx:1766`
   - 问题：每次渲染都创建新的 columns 数组和 render 函数，导致 Table 组件认为列配置变化而重渲染
   - 方案：使用 `useMemo` 缓存 columns 数组，依赖项为 `t`（翻译函数）
   - 效果：Table columns 引用稳定，减少不必要的重渲染

2. **`find_multi_color_wrapper` 算法优化** - `color.rs:127-145`
   - 问题：
     - 每次调用 `get_pixel` 都有函数调用和边界检查开销
     - 每次比较偏移颜色都要重新解析 `color_string`
     - 对于 1920x1080 图片，遍历全部 200+ 万像素
   - 方案：
     - 使用 `img.as_rgba8()` 获取原始像素数据，直接用字节偏移访问（避免 `get_pixel` 函数调用）
     - 预计算所有偏移颜色的绝对坐标和 RGB 值（避免重复解析）
     - 将偏移颜色比较内联到主循环（避免调用 `compare_color_ex`）
   - 效果：大幅减少函数调用开销，特别是在搜索范围大或颜色点多时效果显著
