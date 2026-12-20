/**
 * AutoJS Canvas — 检测配置类型定义
 * 对齐 hero-no-flash/src/types/checks.ts
 */

/** 像素区域坐标 [x, y, w, h] — [左上角x, 左上角y, 宽度, 高度] */
export type Region = [x: number, y: number, w: number, h: number];

/** 像素采样网格布局配置 */
export interface GridConfig {
  startX?: number;
  startY?: number;
  gapX?: number;
  gapY?: number;
  cols?: number;
  rows?: number;
}

// ─── 检测配置（xxxCheckConfig）──────────────────────────

/** OCR 检测公共字段 — OcrCheckConfig 和 OcrConsistentCheckConfig 共用 */
interface OcrBaseCheckConfig {
  region: Region;
  expects: string[];
  /** 可选正则表达式（字符串形式），与 expects 并列匹配，任一命中即通过 */
  regex?: string;
}

/** OCR 文字检测配置 */
export interface OcrCheckConfig extends OcrBaseCheckConfig {
  method: 'ocr';
}

/** OCR 稳定性检测配置 — 多次截图验证 OCR 结果一致性 */
export interface OcrConsistentCheckConfig extends OcrBaseCheckConfig {
  method: 'ocrConsistent';
  /** 两次截图间隔（毫秒），与通用 delay 字段区分 */
  consistentInterval: number;
  /** 校验次数（最小 2，总截图 = 1 + consistentCount） */
  consistentCount: number;
}

/** 图片模板检测配置 */
export interface ImageCheckConfig {
  method: 'image';
  region?: Region;
  template: string;
  threshold?: number;
}

/** 颜色检测配置 */
export interface ColorCheckConfig {
  method: 'color';
  targets: string[];
  grid: GridConfig;
}

/** 无需检测 — 直接通过 */
export interface NothingCheckConfig {
  method: 'nothing';
}

/** 变量条件检测配置 — 对运行时变量进行比较判断 */
export interface IfCheckConfig {
  method: 'if';
  condition: {
    var: string;
    op: '==' | '!=' | '>' | '>=' | '<' | '<=';
    value: number;
  };
}

/** 应用包名检测配置 */
export interface PackageCheckConfig {
  method: 'checkPackage';
  packageName: string;
}

// ─── 联合类型 ────────────────────────────────────────────

/** 检测配置联合类型（7种检测方法：ocr / ocrConsistent / image / color / nothing / if / checkPackage） */
export type CheckConfig =
  | OcrCheckConfig
  | OcrConsistentCheckConfig
  | ImageCheckConfig
  | ColorCheckConfig
  | NothingCheckConfig
  | IfCheckConfig
  | PackageCheckConfig;

/** 带重试的入场校验配置 — 基于检测配置，增加重试机制 */
export type RetryCheckConfig = CheckConfig & {
  delay?: number;
  retryInterval?: number;
  maxRetry?: number;
};
