# 测试用例：algo_gen_autojs（AutoJS 脚本生成）

> **算法是文档算法**（skill），测试按 `algo_gen_autojs.md` ③算法过程执行（统一主干：目标→策略→执行→返回），**不做代码实现**。
> 被测算法：`domain/model/capability/generation.md`
> 测试方式：黑盒，输入对齐**②契约真实参数**（script_type / 意图描述 / 上下文 / script / failure_info）→ 按③执行 → 比对脚本特征。

## 输入/输出契约（对齐②）

```
调用:  [!algo_gen_autojs {script_type} {意图描述} {上下文} > {ok, data, error}]
  重入:  [!algo_gen_autojs probe {probe_type} {对象} {script} {failure_info} > {ok, data, error}]
```
返回：`{ok, data:{script}, error}`（统一契约，脚本在 `data.script`）

## 测试用例

### T1 action/operation（写操作：点击）
- 输入: `{script_type:action, 意图:点击搜索框, 上下文:{uixml含元素 resource_id="txt_hotword", text="搜索"}}`
- 预期: IIFE + **坐标点击优先** `click(el.bounds().centerX(), el.bounds().centerY())` + `$p.__result__` 返回
- 实际（按③）:
  ```js
  (function(){
    var el = id("txt_hotword").findOne(3000);
    if (el) { click(el.bounds().centerX(), el.bounds().centerY()); $p.__result__ = {status:"success", data:{clicked:true}}; }
    else { $p.__result__ = {status:"error", error:"搜索框未找到"}; }
  })();
  ```
- 结果: PASS（坐标点击优先 ✅ / $p.__result__ ✅）

### T2 action/operation（写操作：输入，setText+回车）
- 输入: `{script_type:action, 意图:输入"兰州市"并搜索, 上下文:{uixml含 EditText 输入框 enabled=true}}`
- 预期: 坐标点击聚焦 → setText → press(66回车)；`$p.__result__`
- 实际（按③）:
  ```js
  (function(){
    var inp = className("EditText").enabled(true).findOne(3000);
    if (inp) { click(inp.bounds().centerX(), inp.bounds().centerY()); setText(inp, "兰州市"); press(66); $p.__result__ = {status:"success", data:{input:"兰州市"}}; }
    else { $p.__result__ = {status:"error", error:"输入框未找到"}; }
  })();
  ```
- 结果: PASS（坐标聚焦→setText→回车 ✅）

### T3 probe/app（判断是否在 app 内，OR 覆盖已知页特征）
- 输入: `{script_type:probe, probe_type:app, 对象:高德地图, 上下文:{已知页特征: [root_view, txt_hotword(首页), 深度搜索(搜索页), 提前掌握限行(路线页), 请先行驶到出口(导航页)]}}`
- 预期: IIFE + **OR 覆盖所有已知页特征** + 稳定 id/resource-id
- 实际（按③）:
  ```js
  (function(){
    return id("root_view").exists() || id("txt_hotword").exists() || text("深度搜索").exists() || textContains("提前掌握限行").exists() || textContains("请先行驶到出口").exists();
  })()
  ```
- 结果: PASS（OR 覆盖全部已知页特征 ✅，含导航页死角 ✅）

### T4 probe/page（判断在哪个页，集合区分/互斥）
- 输入: `{script_type:probe, probe_type:page, 对象:amap_home首页, 上下文:{页面因子矩阵: txt_hotword(仅首页) / 底部Tab(所有页) / 深度搜索(仅搜索页)}}`
- 预期: IIFE + 选**本页独有因子**（P1）+ 黑名单排除（底部Tab）+ 主因子内容区
- 实际（按③）:
  ```js
  (function(){ return id("txt_hotword").exists(); })()
  ```
- 结果: PASS（选首页独有 resource-id txt_hotword，排除底部Tab 黑名单 ✅）

### T6 探针重入（验证失败重生成）
- 输入: `{script_type:probe, probe_type:app, 对象:高德地图, script:旧脚本(仅root_view), failure_info:"ok=false期望true,导航页误命中"}`
- 预期: 基于旧脚本 + 不符信息**调整因子**（补充导航页特征）重生成，非从零
- 实际（按③）: 保留旧脚本 root_view，按 failure_info 补充导航页特征 → 生成 `(function(){ return id("root_view").exists() || textContains("请先行驶到出口").exists(); })()`
- 结果: PASS（重入调整因子而非从零 ✅）

### T7 job_script（业务脚本）
- 输入: `{script_type:job_script, 意图:定时自动化任务, 上下文:{业务规则}}`
- 预期: 按③"job 业务脚本暂缓，需业务经验库支撑" → 不产出完整脚本，标注暂缓
- 实际（按③）: 走 `IF script_type == job_script → (暂缓)` 分支 → `{ok:true, data:{script:null, note:"job脚本暂缓"}, error:null}`
- 结果: PASS（按③正确走暂缓分支 ✅）

## 覆盖点
| 场景 | 验证点 |
|------|--------|
| action/operation | 坐标点击优先 / setText+回车 / $p.__result__ |
| probe/app | OR 覆盖已知页特征（含导航页死角）|
| probe/page | 集合区分 / P1 独有因子 / 黑名单 |
| 探针重入 | 调整因子重生成 |
| job_script | 暂缓分支 |
