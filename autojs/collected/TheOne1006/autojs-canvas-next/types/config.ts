/**
 * AutoJS Canvas — 顶层配置类型定义
 * 对齐 hero-no-flash/src/types/config.ts，保留 autojs-canvas-next 扩展字段
 */

import type { CheckConfig, RetryCheckConfig } from './checks';
import type { GameAction } from './actions';

export type { Region } from './checks';

/** 应用信息配置 */
export interface AppConfig {
  name?: string;
  packageName?: string;
}

/** 通知渠道配置（本地通知栏 / PushPlus 微信推送 / Webhook） */
export interface NotifyConfig {
  local?: { enabled?: boolean; sound?: boolean; vibrate?: boolean };
  pushplus?: { enabled?: boolean; token?: string; template?: string };
  webhook?: { enabled?: boolean; url?: string; method?: string };
}

/** 转移规则配置 */
export interface TransitionConfig {
  name: string;
  checks: CheckConfig[];
  actions?: GameAction[];
  nextState: string;
}

/** 状态机单个状态配置 */
export interface StateConfig {
  name: string;
  desc: string;
  checks: RetryCheckConfig[];
  transitions: TransitionConfig[];
  /** 是否为终止态 */
  isTerminal?: boolean;
}

/** 游戏配置顶层结构 */
export interface GameConfig {
  name: string;
  displayName: string;
  desc?: string;
  app: AppConfig;
  notify: NotifyConfig;
  vars: Record<string, number>;
  states: StateConfig[];
  refImages?: string[];
}
