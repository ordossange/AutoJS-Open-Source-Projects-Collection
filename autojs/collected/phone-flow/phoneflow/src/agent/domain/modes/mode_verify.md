# mode_verify 配置 — 执行验证业务（占位）

## 一、基本信息

```yaml
id: verify
label: 执行验证业务（反向验证认知生效）
目标语义: 把已建立的元信息（L1）执行一遍，用 L2（uixml/vision/judge）反向校对认知是否真实生效；不符合 → 走元信息修改能力二次排查、生成修改。
状态: 占位 —— 配置已定义，真实链路待后续实现（依赖元信息修改能力）
```

## 二、业务字段

### goal_parser（S1 目标建模）
```
输入: goal（如"验证高德地图认知"）
解析规则: 提取"要验证的认知范围"（全部 or 指定 app/对象）
示例:
  goal="验证高德地图认知" → {范围: 高德全部 L1}
  goal="验证签到 fun 是否生效" → {范围: 指定 fun}
产出: {验证范围, 待验证 L1 清单}
```

### expect_source（S2 期望认知来源）
```
type: 已建立的元信息集（L1 全集）
口径: 遍历 L1 → 执行 → L2 反向校对 → 不符项（L1 失效）→ 修改/重建
输入: nav_map（认知存量）+ 已建 L1（app/page/fun/probe）+ profile（语义参考）
```

### convergence（S4 收敛判定）
```
done 判定: 全部 L1 验证通过，或问题已处理/记 issue
附加: 验证发现不符 → 元信息修改能力（update-fun/update-page/重建探针）修复 → 复验
```

### final_action（S5 收尾）
```
action: 问题报告（已修/待修/记 issue 汇总）
```

## 三、capability（本模式可派发执行单元，规划器唯一选择面）

> ⚠️ 以下能力为占位定义。其中"元信息修改"类能力（update-fun 等）尚未实现，是本模式链路的前置依赖。

### 3.1 消费认知（执行）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| funExecute | 执行预设 fun（验证 fun 是否生效） | `[#ExecuteService].[!funExecute device fun_id owner]`<br>例: `[!funExecute test0 32 owner1]` | 验证 fun L1 | `{ok, data, error}`；ok=true 生效 |

### 3.2 L2 校对类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| judge | 通用 XML 判定（验证页面/元素/探针命中） | `[#Judgment].[!judge device judge_condition background]` | L2 校对 | `{ok, matched, reason}` |
| vision_verify | 视觉复核（截图+XML 二次复查） | `[#Judgment].[!vision_verify device judge_question xml_judgment]` | L2 视觉校对 | `{match, vision_answer}` |
| verify_probe | 探针二次验证 | `[#Judgment].[!verify_probe device app page_id]` | 探针有效性 | `{ok}` |

### 3.3 元信息修改类（⚠️ 依赖未实现，占位）

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| update_fun | 修改 fun（l2_action/参数/描述/判据） | `[#Fun].[!update_fun fun_id '{修改项}']` | L1 不符需修 | `{ok}`（待实现） |
| update_page | 修改页面认知（探针/语义/状态） | `[#Page].[!update_page page_id '{修改项}']` | 页面认知不符 | `{ok}`（待实现） |
| rebuild_probe | 重建失效探针 | `[#Page].[!set_probe page page_id '{新探针}']` | 探针失效 | `{ok}` |

### 3.4 收尾类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| finalize_report | 问题报告（已修/待修/记 issue 汇总） | `[#ExecuteService].[!finalize_report session_id]` | 验证完成 | `{ok, report}` |

## 四、执行编排（VerifyApp 如何用此配置，待实现）

```
[#VerifyApp].[!run {device} {app} {goal}]   ← 待后续实现
  1. 规划: 载入 mode_verify 配置 → 遍历待验证 L1
  2. 循环: 逐个 L1 → funExecute/探针执行 → L2 校对（judge/vision）
     ├─ 相符 → 通过
     └─ 不符 → update_fun/rebuild_probe 修改 → 复验
  3. 收尾: 问题报告
```

## 五、前置依赖（未实现，独立任务）

| 依赖 | 说明 | 现状 |
|------|------|------|
| 元信息修改能力 | update-fun / update-page 命令 | ❌ 需补（对齐复盘 0819#2"meta-fun 补 update-fun"） |

## 六、测试用例（占位，链路实现后补）

| # | 场景 | 预期 |
|---|------|------|
| V1 | fun 失效 | funExecute ok=false → L2 确认不符 → update_fun → 复验通过 |
| V2 | 探针失效 | verify_probe 失败 → rebuild_probe → 复验 |
| V3 | 全部通过 | 遍历全部 L1 相符 → done |
