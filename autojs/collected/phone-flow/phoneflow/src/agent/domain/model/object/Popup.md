# Popup 对象能力定义

## 类声明
```
[#Popup]
```

## 键与聚合
- 键: `popup_id` (meta_popup 主键)
- **角色: 树枝 —— 特殊容器(需关闭的遮挡物)。** 关掉它 = 一个关闭 Fun(叶子)。Popup 本身不是功能,它挡着功能。
- 归属: scope_type=app → App级弹窗(全局);scope_type=page → 页级弹窗(仅某页)

## 属性(映射 meta_popup 列)
| 属性 | DB列 | 说明 |
|------|------|------|
| [.popup_id] | popup_id | 弹窗标识 |
| [.app_id] | app_id | 所属 App |
| [.name] | name | 弹窗名 |
| [.scope_type] | scope_type | app/page(弹窗层级) |
| [.trigger_type] | trigger_type | auto/fun(触发方式) |
| [.probe] | probe | 弹窗识别探针 |
| [.description] | description | 描述 |

## 类方法(静态)

### [!create_popup] 注册弹窗(核心)
```
[#Popup].[!create_popup device=设备 app=App名] → {popup_id 或 popup_found:false}
```
**执行序列**(LLM 按步骤逐条执行):
```
① 检测弹窗（建认知=探索态,必须 L2 盲检,不能只查已注册探针）:
   [#Recognition].[!detect_popup_l2 {device} {app} reason="create_popup建弹窗认知" > found]
   → 无弹窗 → 返回 {popup_found:false},结束
   → 有弹窗 → 继续
② 注册弹窗:
   [!cmd_meta.py add-popup '{app_id, name, scope_type, probe}'] > popup_id
③ 弹窗探针验证:
   [!cmd_meta.py probe-popup-line {device} {app} > r]  (期望命中该弹窗)
④ 生成关闭 Fun(调 Fun 对象方法,叶子能力):
   [#Fun].[!create_fun device={device} app={app_id} desc="关闭{name}弹窗" fun_type="operation" > close_fun_id]
⑤ 验证关闭（L1 探针复检,执行态信任探针;不用 L2 perceive）:
   [!cap_fun_execute.py {device} {close_fun_id} {owner}]
   [#Recognition].[!detect_popup_l1 {device} {app} > r2]  (期望不命中,弹窗已关)
→ 返回 {popup_id}
```

## 实例方法(针对具体对象 [@Popup:xxx])

| 方法 | 执行序列 |
|------|---------|
| [!detect] | [#Recognition].[!detect_popup_l1 {device} {app}] → 当前有已注册弹窗吗 |
| [!close] | [!cap_fun_execute.py {device} {close_fun_id} {owner}] → 关闭弹窗 |
| [!get] | [!cmd_meta.py get-popup {popup_id}] → 查弹窗状态 |
| [!get_close_funs] | [!cmd_meta.py get-funs-by-popup {popup_id}] → 查关闭方法 |
| [!set_probe] | [!cmd_meta.py set-probe popup {popup_id} '{probe}'] |

## 调用示例
```
[#Popup].[!create_popup device=test0 app=高德地图]   → {popup_found:true, popup_id:2}
[@Popup:2].[!detect test0]                          → 当前有弹窗吗
[@Popup:2].[!get_close_funs]                        → 怎么关闭
[@Popup:2].[!close test0]                           → 关闭
[@Popup:2].[.scope_type]                            → app/page
```

## 探索要点
- Popup 探索 = 检测 + 注册 + 关闭能力(委托 Fun.create,叶子)
- 无弹窗 → popup_found:false 快速结束
- 关闭能力也是 Fun(叶子),Popup 委托给 Fun 关闭
