# 脚本框架细节（script-framework）

> AutoJS 脚本与系统配合的**结果协议**细节。任何生成的脚本必须遵守，否则系统无法判断执行结果。

## $p.__result__ 协议（系统配合核心）

脚本执行完毕后设置变量，**不再自己写 console.log**（cmd_action 自动追加输出包装）：

```javascript
$p.__result__ = {
    status: "success | failed | error",  // 必填：执行状态
    summary: "打开App ✅",                // 可选：人类可读摘要
    error: "",                           // 可选：失败原因
    data: { ... }                        // 可选：结构化业务数据（探针结果等）
};
```

## cmd_action 自动注入三步

| 步骤 | 函数 | 说明 |
|------|------|------|
| ① 注入变量 | `_inject_vars(script, params)` | **总是注入 `if(typeof $p==="undefined"){$p={};}`**（即使无参数，保证 `$p.__result__` 可用）+ 有 inject 时注入 `$p.{key}` + `$params` |
| ② 追加包装 | `_build_output_wrapper(mode)` | 在脚本末尾追加根据 mode 选择输出格式的包装器 |
| ③ 执行 | — | 提交到设备执行 |

> **🚫 $p 统一初始化（2026-08-20）**：`_inject_vars` **无论是否有参数都初始化 $p**（消除无参数时 `$p` 未定义 → 包装器检查 `$p.__result__` 抛错 → Result 丢失）。脚本统一用 `$p.__result__` 赋值，**禁止 `var p={}` 替代**。

## 统一执行返回契约（2026-08-20，接口层规范）

所有设备脚本执行（action/探针/其他）经统一接口层，返回标准结构，上层读 data/status 适配：

```
{ok, action_id, executed, status, data, error, raw}
  ok       = 是否成功下发并可判结果
  executed = 脚本是否实际在设备执行(超时时查 device_log 确认)   ← 区分"超时但执行了" vs "真失败"
  status   = success/failed/error/timeout (来自脚本 $p.__result__)
```

**超时处理**：submit 超时 → 查 device_log（确认是否"开始运行"/Result）→ `executed=true` 表示脚本已执行仅回传超时（上层查 Result 或重试），`false` 才是真失败（下发未达）。**禁止超时直接判失败**。

## 探针统一封装

探针执行（probe-point/probe-line）统一返回 `{ok, result:true/false/null, error}`，上层（页面识别/judge）读 result 适配，不各自拼 Boolean。超时同样以 executed 区分。

- 旧协议：脚本末尾手动 `console.log("Result:" + JSON.stringify(result))`
- **新协议（推荐，2026-07-29 起统一）**：脚本设置 `$p.__result__`，包装器自动追加输出

## 参数注入（$params / $p.{key}）

- `params` 可选 JSON 字符串，含 `{"inject": {key: value}}` 注入到脚本的 `$p.{key}` 和 `$params`
- fun 参数化：`l2_params` 定义参数，`cap_fun_execute` 的 `_resolve_params` 替换 `{{param}}` 占位符（缺必填参数报错）

## 探针脚本框架

探针是**独立 IIFE**（不设 $p.__result__，返回值即判定）：

```javascript
(function(){
  var el = id("稳定id").findOne(3000);
  return el != null && el.text() == "目标值";
})()
```

## 调试工作流（手动单步调试，2026-08-17 高德实测沉淀）

- **先生成脚本 → 用户确认 → 再执行**（不连写多步）
- **每步先感知（probe-plane）再操作**，确认页面真实状态
- **probe-plane 缓存陷阱**：连续感知可能返回同一 localPath（旧 XML 缓存），脚本执行成功但感知"没变化"——记录感知前后 `data/probe/*.xml` 的 getmtime，新文件=页面真变；localPath 不变=缓存
- **单变量隔离**：多个候选操作（setText vs input）禁止同时执行，分别测明确哪个生效
- **聚焦判定**：submit 点击后感知 XML 查目标控件 `focused=` 属性（不是看返回 ok）——focused=true 才聚焦成功
