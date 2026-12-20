# Page 对象能力定义

## 类声明
```
[#Page]
```

## 键与聚合
- 键: `page_id` (meta_page 主键)
- 角色: 树枝——承载 Fun 的容器(一个页面上有哪些可操作功能)。页本身不执行设备操作,靠其下的 Fun。
- 承载: 属于某 App(app_id);拥有多个 Fun(页级)+ Element

## 属性(映射 meta_page 列)
| 属性 | DB列 | 说明 |
|------|------|------|
| [.page_id] | page_id | 页面标识 |
| [.app_id] | app_id | 所属 App |
| [.l1_name] | l1_name | 页面名称 |
| [.l1_description] | l1_description | 页面描述 |
| [.l1_funs_desc] | l1_funs_desc | 页面 fun 功能列表 |
| [.l2_explore_status] | l2_explore_status | 探索状态(discovered/done) |
| [.l2_probe] | l2_probe | 页面探针 |
| [.l2_sample_dir] | l2_sample_dir | L3 样本目录 |

## 类方法(静态)

### [!create_page] 建页(核心)
```
[#Page].[!create_page device=设备 app=App名] → {page_id}
```

### [!explore_page] 全量探索页(页内功能,核心)
```
[@Page:xxx].[!explore_page device=设备 app=App名] → {page_id, page_funs:[fun_id...]}
```
**封装页内完整探索流程**(提取元素→识别候选→生成funs→验证→标状态):
```
① 确认在目标页:
   [!cmd_meta.py probe-point {device} {app} page {page_id} > r] (期望 YES)
② 提取页内元素 + 差异筛选:
   感知: [!cmd_meta.py probe-plane {device}] 拿 uixml(完整 layout.xml)
   机械解析: 按区域分组(底部Tab/顶部Tab筛选/内容区), 提取 text/bounds/resource-id/clickable/visibleToUser
   LLM 标注 Pn(规则权威, 探索只触发 P1):
     P1(必探索)=可交互核心入口(底部Tab/顶部Tab/功能按钮/搜索框/列表入口);P2(记录)=标题/描述/图标/筛选;P3(跳过)=纯数字/广告/动态金额/屏幕外
     element_id 唯一命名(区域前缀+业务语义, 禁用 XML resource-id 当 element_id, 同页判重)
   对比: [!cmd_meta.py get-elements {page_id}] 只留新增
   入库: [!cmd_meta.py add-element {page_id} '{element_json}'] 批量(按 page_id+element_id 判重)
②.5 感知页面语义理解(能力画像, understand_page, 纯感知只返回):
   [#Recognition].[!understand_page device={device} page={page_id} xml={uixml} screenshot={截图} > {ok, data, error}]
   IF ok == true → 上层写入(感知不落库): UPDATE meta_page SET l1_description=? WHERE page_id=? (data.page_semantics 业务语义)
③ 识别 fun 候选(LLM 结合 uixml+P1元素+页面能力画像, 业务驱动):
   产出 fun_candidates:[{desc, ref_element, reason}]  # 是否参数化/类型由 create_fun ① 业务设计基于 desc 内部判定,不在此预判
④ 生成页内 fun(调 Fun 对象方法,叶子产出):
   对每个候选 → [#Fun].[!create_fun device={device} app={app} page={page_id} desc=候选.desc ref_element=候选.ref_element]
   → 收集 fun_id 列表 page_funs
⑤ 验证 + 标 verified(至少 1 个 verified fun):
   [!cmd_meta.py set-explore-status {page_id} verified]
→ 返回 {page_id, page_funs}
```
> **规划器只需调一个 explore_page,不用拼 extract_elements+generate_funs。** 页内"提取→候选→生成→验证→标状态"全流程封装在此方法内。
**执行序列**(LLM 按步骤逐条执行):
```
① 识别当前页(确认为新页):
   [@Page] 识别(调用 Recognition.recognize_page_l2 页面识别,探索必用L2): [#Recognition].[!recognize_page_l2 {device} {app} reason="create_page建页"] > current
   → 若 current 命中已有页 → 不是新页,返回已有 page_id
② 落库自身:
   [!cmd_meta.py add-page '{page_id, app_id, name, desc}']
③ 页面探针:
   [#Generation].[!gen_probe page {page_id} {页面上下文} > {ok, data, error}]   # data.script = 纯 JS 表达式字符串(IIFE)，非 JSON 对象
   [!cmd_meta.py set-probe page {page_id} '{data.script}']   # 直接传 data.script 字符串，禁止 JSON 包装
④ 单页命中验证:
   [!cmd_meta.py probe-point {device} {app} page {page_id} > r1]  (期望 YES)
   [#Judgment].[!judge {device} '是否确在{page_id}页' > judge]  (独立校验)
④b 生成时互斥快检（2026-08-28 治理，防 / multi_hit）:
   [!cmd_meta.py probe-line {device} {app} > {hits}]  (当前页全页探针矩阵, O(1) 不遍历全页)
   - hits==[page_id] → ✅ 互斥成立,继续
   - hits 含多个页（multi_hit）→ ❌ 因子不互斥（公共文本/ViewPager 缓存残留）→ 回 ③ 重建探针(≤2次)
   - hits 空且无 page_id → ❌ 因子未命中 → 回 ③ 重建探针
   [!cmd_log.py DIAGNOSE-DECISION "探针生成互斥快检" page_id={page_id} hits={hits} 结果={互斥成立/重建}]
⑤ 标 discovered:
   [!cmd_meta.py set-explore-status {page_id} discovered]
→ 返回 {page_id}
```
> 页的"建" = 建立容器 + 探针;页内功能探索(Fun)是 generate_funs 的事(见探索规则)。
> ⚠️ 互斥分工：④b 是**生成时当前页快检**（当场抓 multi_hit）；收尾 final_verify 仍是全量互斥终验（页数×1），两者不冲突。

## 实例方法(针对具体对象 [@Page:xxx])

| 方法 | 执行序列 |
|------|---------|
| [!recognize] | [#Recognition].[!recognize_page_l2 {device} {app} reason="page.recognize"] → 全量感知识别"当前在哪个页"（L2，探索态；不用 L1 缓存信任） |
| [!get] | [!cmd_meta.py get-page {page_id}] → 查页面状态 |
| [!get_funs] | [!cmd_meta.py get-funs {page_id}] → 查页内操作列表 |
| [!get_elements] | [!cmd_meta.py get-elements {page_id}] → 查页内元素 |
| [!extract_elements] | 见 explore_page ②: probe-plane → 解析分组 → LLM 标注 Pn → add-element 批量入库 |
| [!add_element] | [!cmd_meta.py add-element {page_id} '{element_json}'] |
| [!generate_funs] | 见探索规则:LLM 从元素识别候选 → 逐个 [#Fun].[!create_fun] |
| [!set_probe] | [!cmd_meta.py set-probe page {page_id} '{probe}'] |
| [!set_status] | [!cmd_meta.py set-explore-status {page_id} {status}] |

## 调用示例
```
[#Page].[!create_page device=test0 app=高德地图]   → {page_id:"amap_home"}
[@Page:amap_home].[!recognize]                    → 在哪页
[@Page:amap_home].[!get_funs]                     → 页内操作
[@Page:amap_home].[!extract_elements]             → 提取元素
[@Page:amap_home].[!generate_funs]                → 生成页内操作(Fun.create)
```

## 探索要点
- Page 探索边界 = "建容器 + 探针"(识别新页/落库/探针/标状态),页内功能(Fun)交给 generate_funs
- 页不执行设备操作,其下 Fun 才执行
- 页探针互斥验证推迟到收尾 final_verify,建页时只做单页命中
