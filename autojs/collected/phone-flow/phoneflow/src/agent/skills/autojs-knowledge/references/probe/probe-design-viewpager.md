# Probe Design with ViewPager Caching

> **⚠️ 强制规则标注（2026-08-28 治理）**：本文档是**实测记录**，其中沉淀的以下规则为**强制约束**，探针生成/修改必须遵守：
> 1. ViewPager/Fragment 缓存页节点**跨页仍在 DOM**，`text()` 可能命中缓存残留 → **假阳性**
> 2. 页面探针必须用**选中态 + 反向排除**（排除他页独有特征）确认当前页，不能只靠裸文本命中
> 3. 无法纯 JS 区分时降级：`probe-line` multi_hit → `probe-plane` + LLM 判定（非硬编造因子）
> 4. 探针**零坐标零 bounds**（结构化因子，见 `spec/guidelines.md`）
> 完整强制约束见 `spec/guidelines.md`「探针生成/修改规范」。

> 来源：2026-07-10 高德地图App二次验证
> 问题：底部Tab用ViewPager实现，导致探针跨页假阳性

## 现象

当App底部Tab用ViewPager/FragmentStatePagerAdapter实现时，所有Tab的UI树同时保留在内存中。这意味着：

- 切到小说Tab时，首页的"热播榜TOP"元素仍在DOM中
- `textStartsWith("热播榜TOP").findOne(3000)` 在任何页面都能找到缓存内容
- home_recommend 探针在小说页/我的页上也能返回YES（假阳性）

## 探针设计策略

### 策略A：反向排除（优先用）

在探针return条件中，排除其他页面独有的特征元素。

```javascript
// home_recommend探针 + 排除福利页
(function(){
  var st = id("com.autonavi.minimap:id/select_tab_text").findOne(1000);
  var e1 = textStartsWith("热播榜TOP").findOne(3000);
  var not_hot = textContains("热剧").selected().findOne(1000);
  var not_search = textContains("找剧").selected().findOne(1000);
  var not_home = textContains("推荐榜单").visibleToUser().findOne(500);
  return st != null && e1 != null && not_hot == null && not_search == null && not_home == null;
})()
```

**限制：** 排除项的元素必须在当前页**绝不会出现**。例如"推荐榜单"只在首页有，不会在详情页出现。但"帮助与反馈"在我的页有，却可能因ViewPager缓存在首页也出现。

### 策略B：selected态（底部Tab有效）

检查底部Tab的选中态，不同Tab的selected元素互斥。

```javascript
var home_sel = text("首页").selected().findOne(1000);  // 首页Tab选中？
```

**限制：** 顶部Tab（如推荐/热剧/找剧）的selected态可能也被ViewPager缓存，不单独可靠。

### 策略C：接收多匹配 + LLM降级（兜底）

当 probe-line 检测到 `multi_hit=true` 时（多个探头同时匹配），不尝试纯JS区分，而是降级：

```
probe-line 返回 multi_hit=true
  → 降级 probe-plane（全量感知）
  → LLM看页面文本判断当前是哪个页面
  → 已在 sub/explore.md 异常处理中定义
```

## 验证方法

```bash
# 在页面A上验证页面A的探针（期望YES）
python3 cmd_meta.py probe-point {device} {app} page {pageA_id}

# 在页面A上验证页面B的探针（期望NO，无假阳性）
python3 cmd_meta.py probe-point {device} {app} page {pageB_id}

# 对每个已知页面做同样的交叉验证
```

## 高德地图App验证记录

| 页面 | 探针策略 | 结果 |
|------|---------|------|
| home_recommend | 原始 + 排除福利页(A) | ✅ 推荐页YES，福利页NO |
| welfare_center | visibleToUser + 独特元素 | ✅ 仅福利页YES |
| novel_recommend | visibleToUser + 独特元素 | ✅ 仅小说页YES |
| my_profile | visibleToUser + 独特元素 | ✅ 仅我的页YES |
