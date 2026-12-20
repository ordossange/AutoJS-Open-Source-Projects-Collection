# visibleToUser() 不可用的情况

## 问题

`visibleToUser()` 筛选器在某些页面结构下**不可靠**——元素在 DOM 中存在且肉眼可见，但 `visibleToUser()` 返回 false。

## 典型场景

### ScrollView / ViewPager 遮挡

当页面使用 ScrollView、ViewPager 或可滚动的容器时，部分可见区域的元素仍可能被 AutoJS 判定为不可见：

```javascript
// 高德地图首页的"推荐榜"文字
// 在 DOM 中存在 ✅
// 肉眼可见 ✅  
// visibleToUser() 返回 false ❌ (因被 ScrollView 遮挡判定)
```

### 多层级 Fragment 嵌套

应用使用多层 Fragment/ViewPager 嵌套时，子 Fragment 内的元素即使在前台显示，也可能被判定为不可见：

```javascript
// 高德地图首页结构:
// home_tab_container > ksad_view_pager > view_pager
//   ├─ root_container_parent (off-screen)
//   └─ visible fragment (当前显示的内容)
//
// 当前 fragment 的可见元素可能被父容器遮挡判定影响
```

## 结论

**页面探针不能依赖 `visibleToUser()`。** 

```javascript
// ❌ 不可靠 — 可能因容器层级返回 false
text("推荐榜").visibleToUser().findOne(3000) != null

// ✅ 可靠 — 直接用 findOne()
text("推荐榜").findOne(3000) != null
```

## Tab 页面区分探针（2026-08-10 哔哩哔哩实测）

同一底部Tab下的多个顶部Tab子页（如哔哩哔哩首页-推荐/直播/热门/动画/影视），探针必须能**区分**是哪个子页。实测教训：

- 内容文本（如"排行榜"）在 UI 树中存在但 `visibleToUser()=false` → 内容探针误报 NO
- 通用导航文本（"直播"/"推荐"等 Tab 名）`text()` 命中但所有子页都有 → 探针不互斥，多页误命中

**可靠模式：Tab 选中态 + 内容 exists() 组合**

```javascript
// ✅ 可靠 — Tab选中态(selected) + 子页特有内容 exists()(不用 visibleToUser)
(function(){
  var sel = text("动画").findOne(1000);
  if (sel == null || !sel.selected()) return false;   // Tab 选中态区分是哪个子页
  return text("排行榜").exists() || text("每周必看").exists();  // 子页特有内容
})()
```

要点：
- `text("Tab名").findOne(1000).selected()` 判断该 Tab 是否被选中（区分同底Tab下的子页）
- 子页特有内容用 `.exists()` 而非 `.visibleToUser().findOne()`（内容文本 visibleToUser 常为 false）
- 探针要**全量互斥验证**：在各子页上分别跑所有页探针，确保只有目标页命中

`visibleToUser()` 在以下场景仍有效：
- 单层布局、无滚动容器的页面
- 用于确认弹窗是否遮挡（弹窗在最上层时 visibleToUser=true）
- 区分前后台 Fragment（off-screen Fragment visibleToUser=false）

但在复杂嵌套页面（ViewPager + Fragment + ScrollView）中，**始终作为辅助参考而非唯一判断**。
