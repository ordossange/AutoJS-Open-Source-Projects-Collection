# Checks & Actions 排序功能设计

## 概述

在编辑器属性面板中，为 Checks 和 Actions 列表添加上移/下移排序功能。排序顺序直接影响导出 JSON 的执行顺序，是核心功能。

## 动机

当前 Checks 和 Actions 只能通过添加顺序排列，无法调整。运行时引擎按数组顺序执行 checks 和 actions，顺序至关重要（例如：先 `screenshot` 再 `ocr`，先 `click` 再 `wait`）。用户需要能自由调整顺序。

## 范围

三个有序列表需要支持排序：

| 位置 | 列表 | 组件 |
|---|---|---|
| Transition 节点属性面板 | `data.checks` (CheckConfig[]) | `TransitionNodeProperties` |
| Transition 节点属性面板 | `data.actions` (GameAction[]) | `TransitionNodeProperties` |
| State 节点属性面板 | `data.entryChecks` (RetryCheckConfig[]) | `StateNodeProperties` |

## UI 设计

### 交互方式

上移/下移按钮，**始终显示**。

### 行布局变更

现有布局：
```
[#1] [摘要文字]                          [x删除]
```

新布局：
```
[#1] [摘要文字]                    [↑] [↓] [x删除]
```

### 按钮行为

- **始终可见**，使用 HTML `disabled` 属性控制边界状态
- 第一项：↑ disabled（不能再上移）
- 最后一项：↓ disabled（不能再下移）
- 点击时调用 `e.stopPropagation()`，防止触发行点击打开编辑 Modal
- 按钮样式与现有删除按钮保持一致，使用 `▲` / `▼` 字符

## 数据层设计

### Store 新增方法

在 `stores/editorStore.ts` 新增三个方法：

```typescript
// 重排 Transition 的 checks
moveTransitionCheck: (nodeId: string, fromIndex: number, toIndex: number) => void

// 重排 Transition 的 actions
moveAction: (nodeId: string, fromIndex: number, toIndex: number) => void

// 重排 State 的 entryChecks
moveEntryCheck: (nodeId: string, fromIndex: number, toIndex: number) => void
```

### 实现方式

使用 Immer `produce` + 数组元素交换：

```typescript
moveTransitionCheck: (nodeId, fromIndex, toIndex) =>
  set((state) => ({
    nodes: produce(state.nodes, (draft) => {
      const node = draft.find((n) => n.id === nodeId)
      if (node && node.type === 'transition') {
        const checks = (node.data as TransitionNodeData).checks
        ;[checks[fromIndex], checks[toIndex]] = [checks[toIndex], checks[fromIndex]]
      }
    }),
  }))
```

三个方法结构相同，仅目标数组不同。

## 改动文件清单

| 文件 | 改动 |
|---|---|
| `stores/editorStore.ts` | 新增 3 个 move 方法 |
| `components/properties/TransitionNodeProperties.tsx` | checks 和 actions 行加 ↑↓ 按钮 |
| `components/properties/StateNodeProperties.tsx` | entryChecks 行加 ↑↓ 按钮 |
| `docs/PRD.md` | 同步更新功能描述 |

## 约束

- 无新依赖
- 无类型/schema 变更
- 不涉及导出/导入逻辑变更（数组顺序已天然保留）
