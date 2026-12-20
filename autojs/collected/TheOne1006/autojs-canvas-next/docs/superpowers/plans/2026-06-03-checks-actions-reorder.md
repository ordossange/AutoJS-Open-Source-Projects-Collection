# Checks & Actions 排序功能实现计划

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** 为编辑器属性面板中的 Checks 和 Actions 列表添加上移/下移排序按钮。

**Architecture:** 在 Zustand store 新增 3 个 move 方法（数组元素交换），在 UI 组件中为每行添加始终可见的 ↑↓ 按钮，使用 disabled 控制边界状态。

**Tech Stack:** Next.js, React, Zustand + Immer, Tailwind CSS

---

### Task 1: Store — 新增 move 方法

**Files:**
- Modify: `stores/editorStore.ts`

- [ ] **Step 1: 在 EditorState interface 中添加 3 个方法签名**

在 `removeEntryCheck` 之后添加：

```typescript
moveEntryCheck: (nodeId: string, fromIndex: number, toIndex: number) => void;
```

在 `removeTransitionCheck` 之后添加：

```typescript
moveTransitionCheck: (nodeId: string, fromIndex: number, toIndex: number) => void;
```

在 `removeAction` 之后添加：

```typescript
moveAction: (nodeId: string, fromIndex: number, toIndex: number) => void;
```

- [ ] **Step 2: 实现 moveEntryCheck**

在 `removeEntryCheck` 实现之后添加：

```typescript
/**
 * Swaps two entry checks at the given indices in a state node.
 *
 * @param nodeId - The state node ID.
 * @param fromIndex - The index of the check to move.
 * @param toIndex - The index to swap with.
 */
moveEntryCheck: (nodeId, fromIndex, toIndex) => {
  set(produce((draft: EditorState) => {
    const node = findStateNode(draft, nodeId);
    if (!node) return;
    const checks = node.data.entryChecks;
    if (fromIndex < 0 || fromIndex >= checks.length || toIndex < 0 || toIndex >= checks.length) return;
    [checks[fromIndex], checks[toIndex]] = [checks[toIndex], checks[fromIndex]];
    draft.isDirty = true;
  }));
},
```

- [ ] **Step 3: 实现 moveTransitionCheck**

在 `removeTransitionCheck` 实现之后添加：

```typescript
/**
 * Swaps two detection checks at the given indices in a transition node.
 *
 * @param nodeId - The transition node ID.
 * @param fromIndex - The index of the check to move.
 * @param toIndex - The index to swap with.
 */
moveTransitionCheck: (nodeId, fromIndex, toIndex) => {
  set(produce((draft: EditorState) => {
    const node = findTransitionNode(draft, nodeId);
    if (!node) return;
    const checks = node.data.checks;
    if (fromIndex < 0 || fromIndex >= checks.length || toIndex < 0 || toIndex >= checks.length) return;
    [checks[fromIndex], checks[toIndex]] = [checks[toIndex], checks[fromIndex]];
    draft.isDirty = true;
  }));
},
```

- [ ] **Step 4: 实现 moveAction**

在 `removeAction` 实现之后添加：

```typescript
/**
 * Swaps two actions at the given indices in a transition node.
 *
 * @param nodeId - The transition node ID.
 * @param fromIndex - The index of the action to move.
 * @param toIndex - The index to swap with.
 */
moveAction: (nodeId, fromIndex, toIndex) => {
  set(produce((draft: EditorState) => {
    const node = findTransitionNode(draft, nodeId);
    if (!node) return;
    const actions = node.data.actions;
    if (fromIndex < 0 || fromIndex >= actions.length || toIndex < 0 || toIndex >= actions.length) return;
    [actions[fromIndex], actions[toIndex]] = [actions[toIndex], actions[fromIndex]];
    draft.isDirty = true;
  }));
},
```

- [ ] **Step 5: 验证编译通过**

Run: `pnpm build`
Expected: 编译成功，无 TypeScript 错误

- [ ] **Step 6: Commit**

```bash
git add stores/editorStore.ts
git commit -m "feat: add move methods for checks/actions reordering"
```

---

### Task 2: UI — TransitionNodeProperties 添加排序按钮

**Files:**
- Modify: `components/properties/TransitionNodeProperties.tsx`

- [ ] **Step 1: 从 store 解构新方法**

修改现有的 useEditorStore 解构，添加 `moveTransitionCheck` 和 `moveAction`：

```typescript
const {
  selectedNodeId,
  nodes,
  edges,
  updateTransitionNodeData,
  addTransitionCheck,
  updateTransitionCheck,
  removeTransitionCheck,
  moveTransitionCheck,   // 新增
  addAction,
  updateAction,
  removeAction,
  moveAction,            // 新增
  deleteNode,
} = useEditorStore();
```

- [ ] **Step 2: 为 Checks 列表行添加 ↑↓ 按钮**

找到 checks 的 `.map` 渲染块（约第 230-257 行），将每行的删除按钮替换为排序按钮 + 删除按钮的组合：

```tsx
{data.checks.map((check, i) => (
  <div
    key={i}
    onClick={() => {
      setEditingCheckIndex(i);
      setEditingCheckDraft({ ...data.checks[i] });
    }}
    className="bg-slate-900 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer flex justify-between items-center"
  >
    <div className="flex-1 min-w-0">
      <span className="text-violet-400 text-[10px] font-bold">
        #{i + 1}{' '}
      </span>
      <span className="text-slate-400 text-[10px] overflow-hidden text-ellipsis whitespace-nowrap">
        {checkSummary(check)}
      </span>
    </div>
    <div className="flex items-center gap-0.5 shrink-0">
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveTransitionCheck(node.id, i, i - 1);
        }}
        disabled={i === 0}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▲
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveTransitionCheck(node.id, i, i + 1);
        }}
        disabled={i === data.checks.length - 1}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▼
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          removeTransitionCheck(node.id, i);
        }}
        className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
      >
        x
      </button>
    </div>
  </div>
))}
```

- [ ] **Step 3: 为 Actions 列表行添加 ↑↓ 按钮**

找到 actions 的 `.map` 渲染块（约第 272-299 行），同样替换：

```tsx
{(data.actions || []).map((action, i) => (
  <div
    key={i}
    onClick={() => {
      setEditingActionIndex(i);
      setEditingActionDraft({ ...(data.actions || [])[i] });
    }}
    className="bg-slate-900 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer flex justify-between items-center"
  >
    <div className="flex-1 min-w-0">
      <span className="text-emerald-400 text-[10px] font-bold">
        #{i + 1}{' '}
      </span>
      <span className="text-slate-400 text-[10px] overflow-hidden text-ellipsis whitespace-nowrap">
        {actionSummary(action)}
      </span>
    </div>
    <div className="flex items-center gap-0.5 shrink-0">
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveAction(node.id, i, i - 1);
        }}
        disabled={i === 0}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▲
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveAction(node.id, i, i + 1);
        }}
        disabled={i === (data.actions || []).length - 1}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▼
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          removeAction(node.id, i);
        }}
        className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
      >
        x
      </button>
    </div>
  </div>
))}
```

- [ ] **Step 4: 验证编译通过**

Run: `pnpm build`
Expected: 编译成功

- [ ] **Step 5: Commit**

```bash
git add components/properties/TransitionNodeProperties.tsx
git commit -m "feat: add reorder buttons to transition checks and actions"
```

---

### Task 3: UI — StateNodeProperties 添加排序按钮

**Files:**
- Modify: `components/properties/StateNodeProperties.tsx`

- [ ] **Step 1: 从 store 解构新方法**

修改现有的 useEditorStore 解构，添加 `moveEntryCheck`：

```typescript
const {
  nodes,
  edges,
  selectedNodeId,
  updateNodeData,
  addEntryCheck,
  updateEntryCheck,
  removeEntryCheck,
  moveEntryCheck,   // 新增
  deleteNode,
  selectNode,
  selectEdge,
  addRefImage,
  removeRefImage,
} = useEditorStore();
```

- [ ] **Step 2: 为 Entry Checks 列表行添加 ↑↓ 按钮**

找到 entryChecks 的 `.map` 渲染块（约第 184-211 行），替换每行内容：

```tsx
{(data.entryChecks || []).map((check, i) => (
  <div
    key={i}
    onClick={() => {
      setEditingCheckIndex(i);
      setEditingCheckDraft({ ...(data.entryChecks || [])[i] });
    }}
    className="bg-slate-900 border border-slate-600 rounded-md px-2 py-1.5 mb-1 cursor-pointer flex justify-between items-center"
  >
    <div className="flex-1 min-w-0">
      <span className="text-violet-400 text-[10px] font-bold">
        #{i + 1}{' '}
      </span>
      <span className="text-slate-400 text-[10px] overflow-hidden text-ellipsis whitespace-nowrap">
        {checkSummary(check)}
      </span>
    </div>
    <div className="flex items-center gap-0.5 shrink-0">
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveEntryCheck(node.id, i, i - 1);
        }}
        disabled={i === 0}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▲
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          moveEntryCheck(node.id, i, i + 1);
        }}
        disabled={i === (data.entryChecks || []).length - 1}
        className="bg-transparent border-none text-slate-400 cursor-pointer text-[10px] disabled:text-slate-700 disabled:cursor-default"
      >
        ▼
      </button>
      <button
        onClick={(e) => {
          e.stopPropagation();
          removeEntryCheck(node.id, i);
        }}
        className="bg-transparent border-none text-red-400 cursor-pointer text-[10px]"
      >
        x
      </button>
    </div>
  </div>
))}
```

- [ ] **Step 3: 验证编译通过**

Run: `pnpm build`
Expected: 编译成功

- [ ] **Step 4: Commit**

```bash
git add components/properties/StateNodeProperties.tsx
git commit -m "feat: add reorder buttons to state entry checks"
```

---

### Task 4: 更新 PRD.md

**Files:**
- Modify: `docs/PRD.md`

- [ ] **Step 1: 在 PRD.md 功能列表中添加排序功能描述**

在 PRD.md 的功能特性部分，添加关于 checks/actions 排序的说明：

```markdown
- **Check/Action 排序**: Checks 和 Actions 列表支持上移/下移排序，排序顺序影响导出 JSON 的执行顺序
```

- [ ] **Step 2: Commit**

```bash
git add docs/PRD.md
git commit -m "docs: update PRD with checks/actions reorder feature"
```
