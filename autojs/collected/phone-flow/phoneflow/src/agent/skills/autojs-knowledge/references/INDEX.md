# references 分类索引（2026-08-17 分类整理）

> autojs-knowledge 的设备操作能力知识库，按内容主题分类组织。文件移动后，SKILL.md 参考路径已更新，此处为全量索引。

## 根级文件

| 文件 | 作用 |
|------|------|
| `capability.md` | 能力 API 全量细节（8 类 API 详细参数/用法）——主文件"一、能力概览"的深读扩展 |

## 子目录分类

| 子目录 | 作用 | 文件 |
|--------|------|------|
| `operation/` | 设备操作能力（点击/输入/滑动/导航/感知）| operation-catalog, input-operations, kill-app, tab-navigation, perceive-click, popup-timing-pattern, page-analysis-methodology, gaode-input-settext-enter 等 11 |
| `probe/` | 探针设计/生成 | probe-scripts, probe-design-*, probe-discovery-workflow, probe-line-mutex-verification, resource-id-probe |
| `spec/` | 操作规范约束 | guidelines, script-framework, script-generation-constraints, action-design-principles, diff-based-verification, explore-recursive-algorithm, operation-alternatives |
| `examples/` | 示例库 | examples, generate-script-template |
| `boundary/` | 能力边界（受限/不可靠）| currentpackage-unreliable, honor-device-compatibility, visibleToUser-pitfall |
| `vision/` | 视觉增强/截图 | web-screenshot-ws, vision-enhancement |
| `bottom-tab/` | 底部Tab专项 | bottom-tab-detection, bottom-tab-discovery, bottom-tab-navigation |
| `flows/` | 领域流程 | app-flows |
| `fun-design/` | fun 类型体系 | fun-type-system |
| `testing/` | 测试方法 | testing-workflow |

## 冲突文件说明

- **bottom-tab-***：既涉及"操作能力"（Tab 点击）又涉及"探针"（Tab 选中态因子），单独建 `bottom-tab/` 子目录，避免归任一类丢失语义
- **currentpackage-unreliable**：既在"探针"（app 探针判定）又在"能力边界"（标准版不可靠）——归 `boundary/`（能力边界是主属性，探针引用时按需查）
- **operation-alternatives**：操作备选方式，既是"规范"也是"经验"——归 `spec/`（主属性规范）
- **popup-timing-pattern**：弹窗时机，涉及"操作"（关弹窗）和"探针"（弹窗检测）——归 `operation/`

## 后续处理

- `business/` 已迁移：24 个高德地图业务经验文件移至 `data/高德地图/`（2026-08-17），autojs-knowledge 只保留 AutoJS 设备操作能力通用知识

