/**
 * AutoJS Canvas — 集中管理的运行时常量
 *
 * 所有字符串字面量标识符统一在此定义。
 * types/ 下的 TypeScript 字面量类型定义保持不变。
 */

/** React Flow 节点类型 */
export const NodeType = {
  State: 'state',
  Transition: 'transition',
  Group: 'group',
} as const;

/** 检测方法标识 */
export const DetectMethod = {
  Ocr: 'ocr',
  OcrConsistent: 'ocrConsistent',
  Image: 'image',
  Color: 'color',
  Nothing: 'nothing',
  If: 'if',
  CheckPackage: 'checkPackage',
} as const;

/** 动作类型标识 */
export const ActionType = {
  Click: 'click',
  Swipe: 'swipe',
  Wait: 'wait',
  Screenshot: 'screenshot',
  IncWith: 'incWith',
  SetWith: 'setWith',
  DecWith: 'decWith',
  LaunchApp: 'launchApp',
  Notify: 'notify',
} as const;

/** 标注类型 */
export const AnnotationType = {
  Region: 'region',
  Click: 'click',
  Swipe: 'swipe',
} as const;

/** ADB 设备状态 */
export const AdbDeviceState = {
  Device: 'device',
  Offline: 'offline',
  Unauthorized: 'unauthorized',
  Unknown: 'unknown',
} as const;

/** ADB 截图用途 */
export const AdbScreenshotType = {
  Screenshot: 'screenshot',
  Template: 'template',
  RefImage: 'refImage',
} as const;

/** 坐标选择器模式 */
export const SelectorMode = {
  Region: 'region',
  Click: 'click',
} as const;

/** React Flow 变更类型 */
export const ChangeType = {
  Select: 'select',
} as const;

/** Group 节点布局常量 */
export const GROUP_PADDING = 20;
export const GROUP_TITLE_HEIGHT = 28;

/** 节点默认尺寸（measured 和 style 均不可用时的回退值） */
export const DEFAULT_NODE_DIMENSIONS = {
  [NodeType.State]: { width: 200, height: 120 },
  [NodeType.Transition]: { width: 140, height: 80 },
  [NodeType.Group]: { width: 300, height: 200 },
} as const;
