# App 对象能力定义

## 类声明
```
[#App]
```

## 键与聚合
- 键: `app_id` (meta_app 主键)
- 角色: 树枝(树干)——容器/入口,本身不是功能。真正可用的功能(Fun)是叶子。
- 承载: App → Page → Fun;App → Popup(scope=app);App级 fun(page_id 空)
- **核心洞察:App 的能力 = 委托给 Fun**(打开/关闭是 Fun,App 不自己操作设备)

## 属性(映射 meta_app 列)
| 属性 | DB列 | 说明 |
|------|------|------|
| [.l1_name] | l1_name | App 名称 |
| [.l1_description] | l1_description | 详细描述 |
| [.l1_profile] | l1_profile | App 画像(核心功能/操作步骤) |
| [.l2_package] | l2_package | Android 包名 |
| [.l2_default_page_id] | l2_default_page_id | 默认首页 page_id |
| [.l2_app_probe] | l2_app_probe | App 探针(是否在app内) |
| [.l2_explore_status] | l2_explore_status | 探索阶段 |
| [.l1_nav_map] | l1_nav_map | 导航图 |

## 类方法(静态,探索顶层第一步)

### [!create_app] 建 App 认知(核心,复合)
```
[#App].[!create_app device=设备 app_name=App名 profile=画像] → {app_id, home_page_id, ...}
```
**执行序列**(LLM 按步骤逐条执行,数据内化,调子对象方法):
```
① 识别身份(防重复 + 识别 package):
   查存量: [!cmd_meta.py get-apps > apps] → 命中 app_name → 已存在,返回 {app_id, package},跳过创建
   识别 package(固定系统操作,不调 gen_action):
     [!cmd_action.py submit {device} 'var pkg=app.getPackageName("{app_name}"); $p.__result__={status:"success",data:{pkg:pkg}};' {owner} > r]
     若 pkg=null → PackageManager 遍历已安装应用按名称包含匹配兜底(context.getPackageManager;禁 shell 无 root;禁 app.getInstalledApps)
   推导 app_id = app_name(中文权威键);launch(package) 校验在 app 内;识别不到 → 快速失败 {ok:false}
② 生成描述:
   LLM 结合 profile(画像) 生成 l1_description(≤30字一句话简介,nav_map 头部显示) > desc
③ 落库自身(唯一落地入口):
   [!cmd_meta.py add-app '{app_id, l2_package, l1_description:desc, l1_profile:profile}']
④ 生成打开 Fun(调 Fun 对象方法,叶子能力):
   [#Fun].[!create_fun device={device} app={app_id} desc="打开{app_name}进入首页" fun_type="app_open" > open_fun_id]
⑤ 生成 App 探针 + 三态验证(依赖 open/close fun):
   [#Generation].[!gen_probe app {app_id} > {ok, data, error}]   # data.script = 纯 JS 表达式字符串(IIFE)，非 JSON 对象
   [!cmd_meta.py set-probe app {app_id} '{data.script}']  # 直接传 data.script 字符串，禁止 JSON 包装
   # 三态验证(需 open fun):
   [!cmd_meta.py probe-point {device} {app_id} app > r1]  (期望 NO,当前未开)
   [@App:{app_id} open  → cap_fun_execute]  (打开)
   [!cmd_meta.py probe-point {device} {app_id} app > r2]  (期望 YES)
   [@App:{app_id} close]  (关闭)
   [!cmd_meta.py probe-point {device} {app_id} app > r3]  (期望 NO)
⑥ 建首页(调 Page 对象方法):
   [#Page].[!create_page device={device} app={app_id} > home_page_id]
   [!cmd_meta.py set-app-default-page {app_id} {home_page_id}]
⑦ 生成关闭 Fun(调 Fun 对象方法):
   [#Fun].[!create_fun device={device} app={app_id} desc="关闭{app_name}回桌面" fun_type="app_close" > close_fun_id]
⑧ 检测弹窗(调 Popup 对象方法):
   [#Popup].[!create_popup device={device} app={app_id}]
⑨ 标记探索完成:
   [!cmd_meta.py set-app-stage {app_id} done]
→ 返回 {app_id, home_page_id}
```
> **对象协作**:App 不内联 Fun/Page/Popup 逻辑,只调它们自己的 create_fun/create_page/create_popup。Fun 是叶子(真正功能),App 委托给它。

### [!gen_profile] 生成先验草稿（类方法,app未生成时用）
```
[#App].[!gen_profile app_name app_desc] → {profile_text}
```
**逻辑**：App 对象还不存在（先验在 create_app 前生成，供用户门禁确认）。LLM 结合 app 描述/通用知识生成先验草稿，围绕核心业务分层（基础功能/延伸功能/界面结构/环境约束）。
> 门禁：created(全新) 或 profile_pending → 先生成草稿展示用户确认 → 确认后才 create_app。

### [!exists] 判断是否新
```
[#App].[!exists app_name] → {exists:true/false}
```
```
执行: [!cmd_meta.py get-apps > apps]  → 查 meta_app 有无该 app_name
```

### [!list] 列出已有 app
```
[#App].[!list] → {apps:[...]}
```
```
执行: [!cmd_meta.py get-apps > apps]
```

## 实例方法(针对具体对象 [@App:xxx])

| 方法 | 执行序列 |
|------|---------|
| [!open] | [!cap_fun_execute.py {device} {open_fun_id} {owner}] → 打开进入首页 |
| [!close] | [!cap_fun_execute.py {device} {close_fun_id} {owner}] → 关闭回桌面 |
| [!recognize] | [!cmd_meta.py probe-point {device} {app_id} app] → 是否在app内(YES/NO) |
| [!get] | [!cmd_meta.py get-app {app_id}] → 读认知状态 |
| [!get_nav_map] | [!cmd_meta.py get-nav-map {app_id}] > {ok, nav_map}（ok=读取成功/nav_map 有效） |
| [!load_meta_info] | 读认知全貌(无device,纯DB): `{app_exists, nav_map, explore_status, prior}`<br>内部: get-apps + get-nav-map + get-explore-status + get-profile → 组装返回 |
| [!get_profile] | [!cmd_meta.py get-profile {app_id}] |
| [!set_profile] | [!cmd_meta.py set-profile {app_id} '{profile}'] |
| [!set_desc] | [!cmd_meta.py set-app-desc {app_id} '{desc}'](触发nav_map重建) |
| [!set_stage] | [!cmd_meta.py set-app-stage {app_id} {stage}] |
| [!final_verify] | **探针互斥终验(收尾)**：[#Judgment].[!verify_probe {device} {app_id}] → 遍历所有页+每页probe-line，验证互斥(本页YES其他页NO)；冲突重建探针≤2次仍冲突记issue。无待探索、即将 done 前调用 |

## 调用示例
```
[#App].[!exists 高德地图]        → {exists:false} (新app)
[#App].[!create_app device=test0 app_name=高德地图 profile="..."] → {app_id:"高德地图", home_page_id:"amap_home"}
[@App:高德地图].[!open]          → 打开
[@App:高德地图].[!recognize]     → 是否在app内
[@App:高德地图].[!get_nav_map]   → 读导航图
```

## 探索要点
- App 探索边界 = "建壳"(身份/画像/注册/打开/关闭/首页/弹窗/探针/阶段),不探索页内功能(那是 Page 的事)
- 打开/关闭能力 = 委托 Fun(叶子),App 不自己操作设备
- 二次探索: [!exists] 判断 → 已存在走增量(看缺啥补啥),不存在走 create_app
