# resource-id 探针 — 替代 currentPackage()

## 背景

2026-07-03 验证：荣耀设备上 `currentPackage()` 和 `currentActivity()` 均不可靠，
返回桌面包名而非当前 App 包名。需要用 resource-id 做 App 级探针。

## 原理

Android App 的 resource-id 格式为 `{packageName}:id/{resourceName}`（如 `com.autonavi.minimap:id/fragment_container`）。
这是编译时由 `aapt` 自动分配的，不可能与其他 App 的 resource-id 重复。

resource-id 来自 AccessibilityService 的 View 树，不受 `currentPackage()` 的荣耀限制影响。

## 实测数据（高德地图）

### 候选 ID 全量测试

| ID | 结果 | 说明 |
|----|------|------|
| `com.autonavi.minimap:id/fragment_container` | ✅ | 根 Fragment 容器，所有页面存在 |
| `com.autonavi.minimap:id/ksad_fragment_container` | ✅ | 广告/内容 Fragment 容器 |
| `com.autonavi.minimap:id/ksad_tab_strip` | ✅ | 底部 Tab 栏（所有含 Tab 页面存在） |
| `com.autonavi.minimap:id/select_tab_text` | ✅ | 选中 Tab 的文字标签 |
| `com.autonavi.minimap:id/home_tab_container` | ✅ | 首页 Tab 容器 |
| `com.autonavi.minimap:id/ksad_view_pager` | ✅ | ViewPager 内容容器 |

所有 ID 在多页面下仍全量命中（App 框架级 ID）。

## 推荐探针（2-factor IIFE 格式）

```javascript
(function(){
  var e1 = id("com.autonavi.minimap:id/fragment_container").findOne(2000);
  var e2 = id("com.autonavi.minimap:id/ksad_tab_strip").findOne(2000);
  return e1 != null && e2 != null;
})()
```

| 因子 | 区域 | 理由 |
|------|------|------|
| `fragment_container` | 根容器 | 所有 Activity/Fragment 都存在 |
| `ksad_tab_strip` | 底部Tab栏 | 大多数页面存在（全屏播放页面可能无Tab） |
| AND 组合 | 跨区域 | 降低误判 |

## PhoneFlow 系统集成

App 探针可通过 `meta.py set-probe app` 写入 PhoneFlow 数据库：

```bash
# 写入
meta.py set-probe app 高德地图 '{iife_probe}'

# 读取
meta.py get-probe app 高德地图

# 执行（自动包装 ReturnResult）
meta.py run-probe 58 app 高德地图
# → {"ok": true, "result": "YES", ...}
```

数据存储：
- DB: `meta_app.l2_app_probe` 字段（`set-probe app` 写入位置）
- 知识笔记: `data/knowledge/{app}/knowledge/app探针.md`

## 手动执行（action.py submit）

```javascript
var _r = (function(){
  var e1 = id("com.autonavi.minimap:id/fragment_container").findOne(2000);
  var e2 = id("com.autonavi.minimap:id/ksad_tab_strip").findOne(2000);
  return e1 != null && e2 != null;
})();
console.log("PROBE_RESULT=" + (_r ? "YES" : "NO"));
console.log("Result:" + JSON.stringify({ok: _r}));
```

## 与其他 API 的对比

| 方法 | 荣耀可靠性 | 说明 |
|------|-----------|------|
| `currentPackage()` | ❌ 不可靠 | 始终返回桌面 |
| `currentActivity()` | ❌ 不可靠 | 始终返回桌面 |
| `getRunningAppProcesses()` | ❌ 未定义 | 标准版 AutoJS 没有 |
| `app.getAppName(pkg)` | ✅ 可用 | 查已知包名的 App 名 |
| `app.getPackageName(name)` | ✅ 可用 | 需完整 App 名（如"高德地图"） |
| **resource-id** | ✅ **可靠** | **推荐方案** |
| XML `packageName` | ✅ 可靠 | 从 perceive 拿 layout.xml 解析 |

## 构建通用 App 探针的步骤

对其他 App 可复用此方法：

1. perceive 获取 layout.xml
2. 在 XML 中搜索 `packageName="{目标包名}"` 的节点
3. 提取其 `id` 属性（如 `com.example.app:id/root_view`）
4. 选 2 个不同区域的 ID（根容器 + 导航栏/标题栏）
5. 组合成 IIFE AND 探针
6. 用 `meta.py set-probe app {app_id} '{probe}'` 写入
7. 用 `meta.py run-probe {device} app {app_id}` 验证
