# 接口契约与 data 提取链路（interface-contract-and-data-extraction）

> 2026-08-17 R2 完整调试沉淀。**当 data 型 fun 执行后 return_data 为 null 时，按本排查路径定位**。核心教训：**能力层接口返回字段必须与消费方读取字段一致**——接口契约不一致是隐性 bug 高发点。

## 背景症状

- data 型 fun（读操作，`$p.__result__.data` 返回候选列表）执行成功，脚本内 candidates 正常，但 `cap_fun_execute` 返回 `return_data: null`
- 探索时曾因此把 data 型 fun 降级为 operation（放弃数据返回），实为接口 bug 而非能力问题

## 完整排查路径（按序）

### Step1: 确认 data 链路三段（action 导出 → raw 承载 → 提取解析）

```
action 脚本末尾 → console.log("Result:"+JSON.stringify($p.__result__))   # ① 导出（含 data）
cmd_action 返回  → result.raw 里含 Result:{json}                          # ② raw 承载
cap_fun_execute  → re.search(r'Result:\s*(\{[\s\S]*\})', raw) 提取 data   # ③ 解析
```

**关键事实**：
- `cmd_action` 返回 `result.raw` 含 `Result:{"status":"success","data":{...}}`；**`_result_detail.data` 为空是正常的**（不是 bug）——data 必须从 raw 字符串解析
- data 型 action **必须让 `$p.__result__` 被导出**：显式 `console.log("Result:"+JSON.stringify($p.__result__))`，或靠 cap_fun_execute 自动补导出（2026-08-17 已加：data 型若用 `__result__` 但未显式导出，自动补 `console.log("Result:"+JSON.stringify($p.__result__))`）
- 自动拼接的旧逻辑只输出 `{ok:true}`（无 data）→ 已修复为输出 `$p.__result__`

### Step2: 检查接口字段契约（R2 真正根因）

**症状**：脚本内 candidates 正常、raw 里 Result 也有 candidates，但 cap_fun_execute 提取还是 null。

**根因**：`get-funs` 返回字段名与消费方读取字段名不一致：
```
get-funs 返回:      {'fun_id','name','type','action','params'}   ← 短字段
cap_fun_execute 读: target_fun.get("fun_type") / get("l2_action") / get("l2_probe") / get("l2_params")
→ 读不到 fun_type → fallback "operation" → data 型 return_data 提取逻辑（if fun_type=="data"）不执行 → null
```

**修复**（已落地）：get-funs 返回**同时带标准字段 + 短字段**：
```
item = {"fun_id", "name", "type", "fun_type", "action", "l2_action", "probe", "l2_probe", "params", "l2_params", "return_schema"}
```

### Step3: 自绘控件树的可靠读取（数据本身提取不到时）

高德 POI 结果页实测：
- `textMatches(".+").find()` 对自绘控件树可能返回 0（结果用自定义 ViewGroup/View 绘制文本，AutoJS 控件树与 uiautomator dump 不一致）
- **可靠方式**：`className("android.widget.FrameLayout").findOne(1000)` 取根 → 递归 collect 子节点文本 → 去 html 标签 `<[^>]*>` → 按 y 排序 → 过滤特征（POI 用 `机场|景区|区|路|号|市` 等）
- 候选配对：名称(短) + 地址(长,含"区/路/号/机场/市") 相邻（y 差 <30）→ `{id: 名称, content: 名称+地址}`

## 通用原则（适用于所有能力层接口）

1. **接口返回字段名要稳定且与消费方一致**——返回方用短字段（type/action/params）、消费方读标准字段（fun_type/l2_action/l2_params），必然隐性失效
2. 接口改动时**同时检查所有消费方**（grep 谁在读这个字段）
3. data 型 action 必须显式导出 `$p.__result__`（含 data），不要依赖隐式

## 验证方法（回归）

```bash
# 1. 落库 data 型 fun（fun_type=data + return_schema）
python3 cmd_meta.py add-fun {page_id} '{"name":"读候选","fun_type":"data","action":"<脚本>","return_schema":[{"name":"candidates","type":"list"}]}'
# 2. 执行（需先 lock 设备）
python3 cap_fun_execute.py {device} {fun_id} {owner}
# 3. 断言 return_data 是 list 且含 candidates（非 null）
```
