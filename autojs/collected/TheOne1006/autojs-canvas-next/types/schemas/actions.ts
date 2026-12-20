/**
 * AutoJS Canvas — 操作类型 Zod Schemas
 * 对应 types/actions.ts
 */

import { z } from 'zod';

// ============ 公共基础 ============

const BaseActionSchema = z.object({
  desc: z.string().optional(),
});

// ============ 9 种操作类型 ============

const ClickActionSchema = z.object({
  type: z.literal('click'),
  x: z.number(),
  y: z.number(),
}).extend(BaseActionSchema.shape);

const SwipeActionSchema = z.object({
  type: z.literal('swipe'),
  from: z.tuple([z.number(), z.number()]),
  to: z.tuple([z.number(), z.number()]),
  duration: z.number().optional(),
}).extend(BaseActionSchema.shape);

const WaitActionSchema = z.object({
  type: z.literal('wait'),
  ms: z.number(),
}).extend(BaseActionSchema.shape);

const ScreenshotActionSchema = z.object({
  type: z.literal('screenshot'),
  delay: z.number().optional(),
}).extend(BaseActionSchema.shape);

const IncWithActionSchema = z.object({
  type: z.literal('incWith'),
  var: z.string(),
  value: z.number().optional(),
}).extend(BaseActionSchema.shape);

const SetWithActionSchema = z.object({
  type: z.literal('setWith'),
  var: z.string(),
  value: z.number().optional(),
}).extend(BaseActionSchema.shape);

const DecWithActionSchema = z.object({
  type: z.literal('decWith'),
  var: z.string(),
  value: z.number().optional(),
}).extend(BaseActionSchema.shape);

const LaunchAppActionSchema = z.object({
  type: z.literal('launchApp'),
  packageName: z.string(),
}).extend(BaseActionSchema.shape);

const NotifyActionSchema = z.object({
  type: z.literal('notify'),
  message: z.string(),
  remote: z.boolean().optional(),
}).extend(BaseActionSchema.shape);

/** 游戏动作联合类型 */
export const GameActionSchema = z.discriminatedUnion('type', [
  ClickActionSchema,
  SwipeActionSchema,
  WaitActionSchema,
  ScreenshotActionSchema,
  IncWithActionSchema,
  SetWithActionSchema,
  DecWithActionSchema,
  LaunchAppActionSchema,
  NotifyActionSchema,
]);
