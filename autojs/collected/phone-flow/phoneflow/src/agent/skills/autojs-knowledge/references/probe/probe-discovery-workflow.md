# 探针发现流程（diff → probe）

## 核心思想

```
before = perceive（XML → 提取可见文字）
执行操作（click / navigate / submit）
after = perceive（XML → 提取可见文字）
diff = {added: after有before没有的, removed: before有after没有的}

LLM分析diff：
  ├─ 有实质变化 → 操作有效 → 从added中选最独特的特征 → 生成probe
  └─ 无变化 → 操作无效 → 跳过（不记录）
```

## 探针生成规则

| diff类型 | 探针 | 示例 |
|----------|------|------|
| 新文字出现 | `textContains("新文字").findOne(timeout) != null` | 推荐榜→进小说页 |
| 旧文字消失 | `!textContains("旧文字").exists()` | 展开消失→已展开 |
| 多个新文字 | 选最独特、最长、最不可能出现在其他页的 | 点在追→选"在追"不选"全部" |
| Tab选中变化 | `text("Tab名").findOne()?.selected()` | 首页Tab高亮 |

## 探针选择原则

1. 选 `findOne(timeout)` 带超时的，不选 `exists()`（立即返回可能漏判）
2. 选diff中added的第一个独特特征
3. 避免选共用特征（"首页"同时在多个页面出现）
4. 优先选新出现的长文字（更独特）

## 超时规则

- 操作后`sleep(3000)`先等UI稳定
- 循环检查3次，每次间隔`sleep(2000)`
- 总超时约9秒

## 探针模板

```javascript
// 操作+探针一次下发
操作代码...

sleep(3000);
var passed = false;
for (var i = 0; i < 3; i++) {
    passed = textContains("关键特征").findOne(1000) != null;
    if (passed) break;
    sleep(2000);
}
console.log("PROBE_RESULT:" + JSON.stringify({passed: passed}));
```

## 降级链路

探针失败（超时/报错）→ 降级到perceive全量文本+LLM分析 → 记录但不阻塞
