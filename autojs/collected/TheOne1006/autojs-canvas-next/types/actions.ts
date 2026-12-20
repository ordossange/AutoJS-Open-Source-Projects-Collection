/**
 * AutoJS Canvas — 操作类型定义
 * 对齐 hero-no-flash/src/types/actions.ts
 */

/** 所有动作的公共基础接口 */
interface BaseAction {
  desc?: string;
}

/** 坐标点击动作 */
export interface ClickAction extends BaseAction {
  type: 'click';
  x: number;
  y: number;
}

/** 滑动动作 */
export interface SwipeAction extends BaseAction {
  type: 'swipe';
  from: [number, number];
  to: [number, number];
  duration?: number;
}

/** 等待动作 */
export interface WaitAction extends BaseAction {
  type: 'wait';
  ms: number;
}

/** 截屏动作 */
export interface ScreenshotAction extends BaseAction {
  type: 'screenshot';
  delay?: number;
}

/** 增加变量动作 */
export interface IncWithAction extends BaseAction {
  type: 'incWith';
  var: string;
  value?: number;
}

/** 设置变量动作 */
export interface SetWithAction extends BaseAction {
  type: 'setWith';
  var: string;
  value?: number;
}

/** 减少变量动作 */
export interface DecWithAction extends BaseAction {
  type: 'decWith';
  var: string;
  value?: number;
}

/** 启动应用动作 */
export interface LaunchAppAction extends BaseAction {
  type: 'launchApp';
  packageName: string;
}

/** 通知动作 */
export interface NotifyAction extends BaseAction {
  type: 'notify';
  message: string;
  remote?: boolean;
}

/** 游戏动作联合类型 */
export type GameAction =
  | ClickAction
  | SwipeAction
  | WaitAction
  | ScreenshotAction
  | IncWithAction
  | SetWithAction
  | DecWithAction
  | LaunchAppAction
  | NotifyAction;
