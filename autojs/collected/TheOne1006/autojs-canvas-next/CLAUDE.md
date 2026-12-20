# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

AutoJS Canvas Editor -- a visual web-based editor for designing automation flow configurations for AutoJS (Android automation framework). Users build state machine graphs on a canvas, configure detection checks and actions, and export JSON configs that drive an AutoJS automation engine.

This is a **multi-project rewrite** of the single-project [autojs-canvas](../autojs-canvas/) (Vite + React). The key addition is project management -- users can create and manage multiple automation projects instead of a single one.

## Tech Stack

- **Framework**: Next.js 16 (App Router) -- see AGENTS.md for breaking changes warning
- **Language**: TypeScript (strict mode)
- **Styling**: Tailwind CSS v4 (`@import "tailwindcss"` syntax, CSS-first config via `@theme inline`)
- **Package Manager**: pnpm
- **Linting**: ESLint 9 (flat config)

## Commands

```bash
pnpm dev          # Start dev server
pnpm build        # Production build
pnpm start        # Start production server
pnpm lint         # Run ESLint
```

## Core Domain Model

The business logic is a **state machine** with two node types connected in triplets: **State -> Transition -> State**.

**State Node**: A screen/phase in the automation flow.
- `name`, `desc`, `isTerminal`
- `entryChecks[]` -- conditions that must ALL pass to enter this state (with retry config)

**Transition Node**: A conditional transition between states.
- `name`, `priority`
- `checks[]` (DetectConfig) -- conditions that must ALL pass for transition to fire
- `actions[]` (GameAction) -- operations to execute when transition fires

**7 Detection Methods**: `ocr`, `image`, `color`, `if`, `timeout`, `nothing`, `checkPackage`

**9 Action Types**: `click`, `swipe`, `wait`, `screenshot`, `incWith`, `setWith`, `decWith`, `launchApp`, `notify`

Edges between nodes are purely structural (no data). Connection validation enforces only State<->Transition connections.

## Source Project Reference

The original single-project implementation lives at `../autojs-canvas/`. Key files for understanding the domain:

- `src/types/config.ts` -- canonical data model schema (the "single source of truth")
- `src/types/editor.ts` -- editor-specific types (StateNodeData, TransitionNodeData, FlowNode, FlowEdge)
- `src/stores/editorStore.ts` -- main Zustand store for flow graph state
- `src/utils/jsonExporter.ts` / `jsonImporter.ts` -- JSON serialization logic
- `src/utils/layoutEngine.ts` -- dagre auto-layout (LR direction)
- `config.json` -- sample working AutoJS config for reference

## Architecture Notes

- **Server-side API routes**: Next.js App Router API routes handle project CRUD, image management, and ADB integration. Data persists to filesystem (`~/autojs-projects/`).
- **Chinese UI**: All user-facing text is in Chinese.
- **Node components use React.memo** for canvas rendering performance.
- The original uses inline styles; this rewrite uses Tailwind CSS v4.
- **Import validation铁律**: 导入数据必须严格符合指定格式（types/config.ts、types/editor.ts），不满足直接拒绝返回错误，**无需考虑向后兼容性**。不要用 `as` 裸类型转换跳过校验，必须逐字段验证。

## Key Features

- **3 Node Types**: State, Transition, Group (React Flow subflow)
- **Lock/Unlock**: Nodes can be locked (`L` key) to prevent drag/select/delete
- **Group/Ungroup**: Multi-select nodes → `Ctrl+G` to group
- **ADB Integration**: Capture screenshots from connected Android devices via USB
- **Image Editors**: CoordinateSelector (modal) and InlineImageSelector (inline) for region/point selection
- **Default Project Init**: New projects start with IDLE + ERROR states; ERROR is locked with a self-loop notify transition
- **Save Validation**: Requires exactly one ERROR state node; duplicate name check; edge validity check
