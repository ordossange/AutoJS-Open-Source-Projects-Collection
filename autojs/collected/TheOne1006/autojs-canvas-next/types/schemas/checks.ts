/**
 * AutoJS Canvas — 检测配置 Zod Schemas
 * 对应 types/checks.ts
 */

import { z } from 'zod';

// ============ 基础类型 ============

/** 像素区域坐标 [x, y, w, h] */
export const RegionSchema = z.tuple([z.number(), z.number(), z.number(), z.number()]);

/** 像素采样网格布局配置 */
export const GridConfigSchema = z.object({
  startX: z.number().optional(),
  startY: z.number().optional(),
  gapX: z.number().optional(),
  gapY: z.number().optional(),
  cols: z.number().optional(),
  rows: z.number().optional(),
});

// ============ 7 种检测方法 ============

export const OcrCheckSchema = z.object({
  method: z.literal('ocr'),
  region: RegionSchema,
  expects: z.array(z.string()),
  regex: z.string().optional(),
});

export const OcrConsistentCheckSchema = z.object({
  method: z.literal('ocrConsistent'),
  region: RegionSchema,
  expects: z.array(z.string()),
  regex: z.string().optional(),
  consistentInterval: z.number(),
  consistentCount: z.number(),
});

export const ImageCheckSchema = z.object({
  method: z.literal('image'),
  region: RegionSchema.optional(),
  template: z.string(),
  threshold: z.number().optional(),
});

export const ColorCheckSchema = z.object({
  method: z.literal('color'),
  targets: z.array(z.string()),
  grid: GridConfigSchema,
});

export const NothingCheckSchema = z.object({
  method: z.literal('nothing'),
});

export const IfCheckSchema = z.object({
  method: z.literal('if'),
  condition: z.object({
    var: z.string(),
    op: z.enum(['==', '!=', '>', '>=', '<', '<=']),
    value: z.number(),
  }),
});

export const PackageCheckSchema = z.object({
  method: z.literal('checkPackage'),
  packageName: z.string(),
});

/** 检测配置联合类型（7种检测方法） */
export const CheckConfigSchema = z.discriminatedUnion('method', [
  OcrCheckSchema,
  OcrConsistentCheckSchema,
  ImageCheckSchema,
  ColorCheckSchema,
  NothingCheckSchema,
  IfCheckSchema,
  PackageCheckSchema,
]);

// ============ RetryCheckConfig ============

/** 带重试的入场校验配置 */
export const RetryCheckConfigSchema = CheckConfigSchema.and(
  z.object({
    delay: z.number().optional(),
    retryInterval: z.number().optional(),
    maxRetry: z.number().optional(),
  }),
);
