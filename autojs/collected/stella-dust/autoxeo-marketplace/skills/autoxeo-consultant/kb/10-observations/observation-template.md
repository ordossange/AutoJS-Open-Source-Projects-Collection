---
title: "观察记录模板"
slug: "observation-template"
category: "observations"
status: "active"
---

# 观察记录模板

使用此模板创建新的实测观察记录。

## 模板

```markdown
---
title: "观察标题"
slug: "observation-slug"
category: "observations"
observation_date: "YYYY-MM-DD"
platform: "doubao | qwen | deepseek | kimi | xiaohongshu | baidu | tencent-yuanbao | weibo | zhihu | wechat"
observer: "观察者"
evidence_level: "D"
stability: "volatile"
status: "draft"
---

# 观察标题

## 观察背景

- **平台**：
- **日期**：
- **测试问题**：
- **测试次数**：

## 观察到的现象

[描述观察到的具体现象，包括截图路径（如有）]

## 关键数据

[如有量化数据，在此列出]

## 初步推测

[基于观察的初步假设，明确标注为推测]

## 验证方案

[如何进一步验证这个观察，建议的后续测试]

## 与已知结论的关系

[该观察是否支持、矛盾或补充了知识库中的已有结论]

## 关联文档

- [相关知识文档路径]
- [相关 source card 路径]
```

## 使用说明

1. 每次实测创建一个独立文件。
2. 文件名格式：`YYYY-MM-DD-platform-topic.md`。
3. `evidence_level` 默认为 D，除非有多次可复现的结果（可升为 C 或 B）。
4. 如果观察结论足够重要，应创建对应的 source card 并更新知识文档。
