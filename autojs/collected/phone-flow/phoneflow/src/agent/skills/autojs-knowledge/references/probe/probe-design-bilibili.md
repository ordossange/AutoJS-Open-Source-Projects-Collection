# 探针设计：内容文本 visibleToUser 不可靠（2026-08-10 哔哩哔哩实测）

> **⚠️ 强制规则标注（2026-08-28 治理）**：本文档是**实测记录**，其中沉淀的以下规则为**强制约束**，探针生成/修改必须遵守：
> 1. 页面探针**不依赖 `visibleToUser()`**（内容文本 visibleToUser=false 会漏检）
> 2. 页面探针 = **Tab 选中态 + 该页特有内容 `exists()`**（跨页互斥关键）
> 3. **通用导航文本（Tab 名）禁作页面区分因子**（多页共存 → multi_hit）
> 4. content-desc 点击可作辅助，但**不作探针因子**
> 完整强制约束见 `spec/guidelines.md`「探针生成/修改规范」。

## 症状

页面探针返回 NO，但设备明明在该页（probe-plane 的 XML 根节点 packageName 正确、页面特有内容文本都在）。

## 根因

内容区文本（如哔哩哔哩动画页的"排行榜/每周必看/入站必刷"）在 UI 树中存在，但 `visibleToUser()` 返回 **false**——它们是列表/滚动区域/被覆盖的节点。探针里写 `text("排行榜").visibleToUser().findOne(500)` 永远拿不到 → 探针 NO。

诊断脚本（区分 find / visibleToUser / selected / exists）：

```javascript
var r={};
try{
  var d=text("动画").findOne(2000); r.find = d!=null;
  var dv=text("动画").visibleToUser().findOne(2000); r.vis = dv!=null;
  var a=text("动画").findOne(2000); r.selected = a? a.selected(): "na";
  var b=text("排行榜").exists(); r.exists = b;
}catch(e){r.err=String(e);}
console.log("Result:"+JSON.stringify(r));
```

## 正确探针模式

页面探针 = **Tab 选中态** + **特有内容 exists()**（不强制 visibleToUser）：

```javascript
(function(){
  try{
    var sel = text("动画").findOne(1000);
    if (sel == null || !sel.selected()) return false;      // Tab 选中态
    var content = text("排行榜").exists()                  // 特有内容 exists() 即可
                || text("每周必看").exists()
                || text("入站必刷").exists();
    return content;
  } catch(e){ return false; }
})()
```

- `text("Tab名").findOne(1000).selected()`：选中态是页面级的强特征（跨页面互斥的关键）
- `text("特有内容").exists()`：内容存在性判断，不强制 visibleToUser
- 对比：`text("动画").visibleToUser().findOne(800)` 在部分布局会命中（顶部Tab文本），但内容文本 visibleToUser 不可靠

## App 探针教训

- **勿只依赖顶部Tab文本**：哔哩哔哩"关注"页没有顶部Tab栏（只有标题+内容），基于 `text("直播")||text("推荐")` 的 app 探针 app_hit=false。
- **`currentPackage()` 标准版不可靠**：probe-plane 显示 packageName=tv.danmaku.bili（在哔哩哔哩内）时，`currentPackage()` 返回 `com.hihonor.android.launcher`。页面判定以 **probe-plane 根节点 packageName** 为准。
- 探针表达式用页面可见元素/选中态，不用 currentPackage 单因子。

## 探针互斥（multi_hit）

多个页面探针同时命中（如 bili_home_recommend 与 bili_home_live 都基于通用导航文本"直播/推荐"）→ probe-line 返回 multi_hit。页面探针必须用**该页选中态 Tab + 该页特有内容**才能互斥；通用导航文本只能做 app 级判断，不能做页面区分。

## 哔哩哔哩导航点击：content-desc 是可靠选择器（2026-08-10 pi agent 实测）

**text 点击在哔哩哔哩不生效**（底部/顶部Tab文本节点 clickable=false、visibleToUser=false，直接 text().click() 点了没反应）。可靠方式：

- **底部Tab**：content-desc 形如 `"关注,5之2,标签"` / `"我的,5之5,标签"` / `"会员购,5之4,标签"`（N 之 M = 第N个Tab第M个？格式），点击用：
  ```javascript
  desc("关注,5之2,标签").clickable().visibleToUser().findOne(3000).click(); sleep(2500);
  ```
- **顶部Tab**：content-desc 形如 `"直播,6之1,标签"` / `"热门,6之3,标签"`（6=顶部Tab总数，N=位置）
- **功能按钮**：`desc("搜索栏，按钮")` / `desc("消息,按钮")` / `desc("游戏中心,按钮")`
- **禁止 click(x,y) 绝对坐标**做 action（换分辨率失效）；用 desc()/text() 定位

导航 fun 的 action 用 desc() 定位（见 probe-design 同批实测）；探针判断仍用 text() 目标页特征（两者一致即可）。

## 探索深度教训（pi agent 实测，2026-08-10）

"探索哔哩哔哩app"这种宽泛意图，pi agent 只做了**导航层**（首页→各Tab页导航 fun），各目标页 0 fun 0 元素就收敛了（自评"认知内核已建立"）。根因：algo_explore_planning 只规划了一次，长会话每轮"继续探索"是自由发挥，**没有把新建的 discovered 页面重新规划为 explore_page（页内探索）**。修复方向：每批探索后重规划，把 discovered 页纳入页内探索里程碑。
