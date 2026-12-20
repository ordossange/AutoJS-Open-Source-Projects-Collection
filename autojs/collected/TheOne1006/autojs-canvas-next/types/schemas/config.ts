/**
 * AutoJS Canvas — 顶层配置 Zod Schemas
 * 对应 types/config.ts
 */

import { z } from 'zod';
import { CheckConfigSchema, RetryCheckConfigSchema } from './checks';
import { GameActionSchema } from './actions';

/** 转移规则配置 */
export const TransitionConfigSchema = z.object({
  name: z.string(),
  checks: z.array(CheckConfigSchema),
  actions: z.array(GameActionSchema).optional(),
  nextState: z.string(),
});

/** 状态配置 */
export const StateConfigSchema = z.object({
  name: z.string(),
  desc: z.string(),
  checks: z.array(RetryCheckConfigSchema),
  transitions: z.array(TransitionConfigSchema),
  isTerminal: z.boolean().optional(),
});

/** 游戏配置顶层结构 */
export const GameConfigSchema = z.object({
  desc: z.string().optional(),
  app: z.object({
    name: z.string().optional(),
    packageName: z.string().optional(),
  }),
  notify: z.object({
    local: z.object({
      enabled: z.boolean().optional(),
      sound: z.boolean().optional(),
      vibrate: z.boolean().optional(),
    }).optional(),
    pushplus: z.object({
      enabled: z.boolean().optional(),
      token: z.string().optional(),
      template: z.string().optional(),
    }).optional(),
    webhook: z.object({
      enabled: z.boolean().optional(),
      url: z.string().optional(),
      method: z.string().optional(),
    }).optional(),
  }),
  vars: z.record(z.string(), z.number()),
  states: z.array(StateConfigSchema),
  refImages: z.array(z.string()).optional(),
});
