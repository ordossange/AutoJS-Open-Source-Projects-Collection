# Fun 对象能力定义

## 类声明
```
[#Fun]
```

## 键与聚合
- 键: `fun_id` (meta_fun 主键)
- **角色: 叶子 —— 真正可执行的"可用功能"。** 用户实际用的(点/输入/导航/搜索/关闭)全是 Fun。App/Page/Popup 是树枝,为 Fun 服务。
- 归属: 挂 Page(页级,page_id 非空)或 App(app级,page_id 空);靠 app_id 标识所属 App

## 属性(映射 meta_fun 列)
| 属性 | DB列 | 说明 |
|------|------|------|
| [.fun_id] | fun_id | 操作标识 |
| [.page_id] | page_id | 所属页(空=App级fun) |
| [.app_id] | app_id | 所属 App |
| [.l1_name] | l1_name | 操作名 |
| [.l1_description] | l1_description | 操作语义描述 |
| [.fun_type] | fun_type | operation/data/decision（navigation 已并入 operation，是否导航由 target_page 是否非空表明） |
| [.l2_action] | l2_action | AutoJS 动作(内置前后验证, 返回 {ok,data,error} 判断生效) |
| [.l2_target_page] | l2_target_page | navigation 到达页 |
| [.l2_params] | l2_params | 参数化 fun 参数 |
| [.l2_test_status] | l2_explore_status | 验证状态(verified/broken)——⚠️ 命令 `set-fun-test-status` 实际写 `l2_explore_status`，实现层以此为准；`l2_test_status` 字段存在但未使用（ 订正） |

## 类方法(静态)

### [!create_fun] 生成 Fun(核心,叶子产出)
```
[#Fun].[!create_fun device=设备 app=App名 page=页 desc=操作语义 ref_element=元素] → {ok, fun_id, data, error}
```
**执行序列**(LLM 按步骤逐条执行):
> **落库时机**：②先生成即落库(fun_type 生成时已定,target_page 与结果判据为 pending) → ③执行校准(判真实效果+修正判据) → ④⑤ 校准后用 update 回写 l2_action/target_page + explore_status=verified/broken（fun_type 不二次修改）。不直接 broken 收尾。
```
① 业务设计(产出完整设计包 {name, description, fun_type, action, params}):
   Step1 语义: LLM 从 desc+reason+page_semantics 生成业务能力名 name + 语义描述 description(业务能力视角, 非"点X进Y"技术动作)
   Step2 判定 fun_type(唯一判定源): 读数据返回候选→data; LLM推理决策→decision; 点击/输入/跳转→operation(navigation已并入, 是否跳转由执行后判新页补 target_page)
   Step3 定义 params: desc 含业务可变值→parameterized(提取[{name,desc,example}]); 否则 null
   Step4 生成 action(非 decision): [#Generation].[!gen_action {操作意图} {fun_type} {上下文:uixml/ref_element/params} > {ok,data,error}] → 读 data.script
     action 脚本内置: ①前置检查(可选→ok:false) ②核心操作 ③结果验证(生效→ok:true) ④返回 {ok,data,error};fun 不再有独立探针, 生效由 action 内置返回 ok 承载
   Step5 校验(T8落库前门): action 四段式齐全 + 坐标点击优先/禁硬编码像素/业务值参数化{{param}}/禁危险操作(recents/强停工具App/系统任务) → 不合规回 Step4 重生成
   Step6 组装返回 {name, description, fun_type, action, params}
② 落库:
   [!cmd_meta.py add-fun {page} '{name, description, action, fun_type, target_page, params, app_id, explore_status}'] > fun_id   # target_page 此时由 ③ 判出后回填, params 来自 data.params
③ 执行验证(采集前后双通道现场 + ui_diff 判定效果):
   执行前采集: 
     [!cmd_meta.py probe-plane {device} > before_xml_path]   # 操作前 XML
     [!Device:{device}].[!screenshot] > before_shot_path      # 操作前截图(双图对比用)
     → 记起点页(从 before_xml 识别 or recognize_page_l2) → before_page
   执行 action: [!cmd_action.py submit {device} '{data.action}' {owner}]
     ★ 该次 submit 即操作的正式执行（验证即执行）：验证通过 = 操作完成，调用方不二次 funExecute
   调基础能力 ui_diff 判定效果(两级对比):
     [#Judgment].[!ui_diff {device} {app} {before_xml_path} {before_shot_path} > {ok, data, error}]
     data = {level, effect_type, page_after, changes}
     > ⚠️ ui_diff 内部已按感知 L1/L2 拆分（judge_nav_l1 快判 + judge_new_page_l2 升 L2），
     >    对外契约（effect_type 四类）不变，本方法无感调用
   按效果四类分叉(核心,非预判,执行后真实):
     IF effect_type == no_change      → 操作未生效 → 进⑤重入(换策略)
     IF effect_type == page_local     → 页内操作生效（fun_type 保持生成时的值不变）; changes 作结果验证判据校准
     IF effect_type == nav_known      → 导航到已知页 → 补 target_page=page_after（fun_type 仍是 operation，跳页由 target_page 表明）
     IF effect_type == nav_unknown    → 导航到未知页：1. 先建页(create_page) 2. 补 target_page=新页
    ③b 新页互斥快检（nav_unknown 建页后, 2026-08-28 治理, 防 /）:
       [!cmd_meta.py probe-line {device} {app} > {hits}]  (当前页探针矩阵, O(1))
       - hits==[新页] → ✅ 互斥成立
       - multi_hit → ❌ 新页探针与已有页冲突（公共文本/ViewPager 缓存）→ 回建页重建探针(≤2次)
       [!cmd_log.py DIAGNOSE-DECISION "新页探针互斥快检" 新页={新页} hits={hits} 结果={互斥成立/重建}]
④ 判据校准(操作后真实特征, 回写 action):
   从 after 现场(page_after 或 changes)提取目标页独有特征 → 修正 action 的③结果验证判据(用真实特征,非生成时预判)
   → 更新已落库的 l2_action(重生成结果验证段)
⑤ 验证通过/重入(生成即验证,业务单元完整):
   效果判定生效(page_local/nav_known/nav_unknown) → 落库 explore_status = verified
   no_change/失败 → 携旧产物重入(≤3次, 重入回① 业务设计换策略, **限定控件定位**: id→class→text→父节点→结构定位; 坐标仅作受控验证不落库, 验证成功后必须重生成控件定位版落库)
   重入仍败 → **返回 failed(含失败原因/旧产物), 不直接 broken 收尾**
     → 探索编排判"未达成" → 升级 diagnose(排查: 查经验库 S2.5 + autojs-knowledge + 换方案)
     → diagnose 解决 → 修复/重新生成 fun → verified
     → diagnose 失败 → triage(记 issue), broken 落库
→ 返回 {ok, fun_id, data, error}
```
> data = 本次操作执行返回数据（探索能力协助执行场景，里程碑直接用它判定完成）。
> **Fun 生成 = 建叶子(可用功能)**,是所有探索的最终产出。App/Page/Popup 探索都是为了到达/承载 Fun。
> **create_fun 内含"生成并验证"**——规划器只需调一个 create_fun,不需要再拼 execute+verify 验证(业务单元封装在方法内)。**验证即执行**：验证通过即视为操作完成。

### fun_type 判定(业务语义)
> **权威判定在 create_fun ① 业务设计**（唯一判定源），本块仅作语义参考，不在此维护判定逻辑。
```
data      读操作(提取数据返回候选) → 脚本 $p.__result__.data 返回 candidates
decision  LLM 逻辑,不执行设备 → l2_action 存决策逻辑
operation 点/输入/跳转 → parameterized 时 params 由 create_fun ① 业务设计定义
          → **navigation 已并入 operation**：操作与导航脚本生成无区别，是否跳转由 create_fun 执行后判新页承载（跳转则补 target_page）
```

## 实例方法(针对具体对象 [@Fun:xxx])

| 方法 | 执行序列 |
|------|---------|
| [!execute] | [!cap_fun_execute.py {device} {fun_id} {owner}] → 执行, 按脚本内置验证返回 {ok,data,error} 判断生效(ok=true)。⚠️ **起点页校验（2026-08-28 治理）**: 导航 fun（target_page 非空）且声明 page_id 时, 执行前 probe-line 校验当前页=起点页; 不符 → ok=false reason=start_page_mismatch（触发调用方候选重排/回退） |
| [!verify] | 重新执行 fun → 按返回 ok 判断(可加 vision 增强) |
| [!get] | [!cmd_meta.py get-fun {fun_id}] → 查 fun 状态 |
| [!set_test_status] | [!cmd_meta.py set-fun-test-status {fun_id} verified/broken] |
| [!generate] | 重新调 create_fun,携旧产物+不符信息重入(修正) |

## 调用示例
```
[#Fun].[!create_fun device=test0 app=高德地图 page=amap_home desc="点路线进路线规划页" ref_element=grid_路线] → {fun_id:32}
[@Fun:32].[!execute test0]        → 执行(点路线)
[@Fun:32].[!verify test0]         → 重新执行, 按返回 ok 判断是否进路线页
[@Fun:32].[!set_test_status verified] → 写回DB
[@Fun:32].[.fun_type]             → operation（target_page=amap_drive 表明带导航）
```

## 探索要点
- **Fun 是探索核心产出**:探索 App/Page/Popup 都是为了建出可靠(验证过)的 Fun
- 二次探索/修正:执行失败 → 定位 Fun → [!generate](重入重生成)→ [!verify]
- 不硬编码业务值:业务可变值(如目的地)必须参数化(l2_params)
