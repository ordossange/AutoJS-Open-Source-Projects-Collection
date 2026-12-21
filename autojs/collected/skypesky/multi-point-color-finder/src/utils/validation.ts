import { z } from 'zod';

/**
 * 校验规则文档（前后端统一）
 *
 * ## AppSettings 校验规则
 *
 * | 字段 | 类型 | 约束 | 默认值 |
 * |------|------|------|--------|
 * | last_ip | string \| null | - | null |
 * | last_port | string \| null | - | null |
 * | last_selected_device_id | string \| null | - | null |
 * | scale_index | number | 0-12 的整数 | 7 |
 * | sim_index | number | 0-10 的整数 | 0 |
 * | format_mode | string | ['AutoJs找色','AutoJs比色','大漠找色','锚点找色','锚点比色'] 之一 | 'AutoJs找色' |
 * | loupe_refresh_interval | number | 50-2000 的整数 | 200 |
 * | language | string | 'zh' \| 'en' | 'zh' |
 * | theme | string | 'system' \| 'light' \| 'dark' | 'dark' |
 * | shortcuts | ShortcutConfig | 见下方 | DEFAULT_SHORTCUTS |
 * | show_welcome_on_launch | boolean | - | true |
 * | successful_connections | ConnectionRecord[] | 见下方 | [] |
 *
 * ## ShortcutConfig 校验规则
 *
 * | 字段 | 类型 | 约束 |
 * |------|------|------|
 * | addLeftAnchor | string | 单字符或功能键 |
 * | addCenterAnchor | string | 单字符或功能键 |
 * | addRightAnchor | string | 单字符或功能键 |
 * | clearList | string | 单字符或功能键 |
 * | zoomIn | string | 单字符或功能键 |
 * | zoomOut | string | 单字符或功能键 |
 * | screenshot | string | 单字符或功能键 |
 * | import | string | 单字符或功能键 |
 * | test | string | 单字符或功能键 |
 * | generate | string | 单字符或功能键 |
 * | copy | string | 单字符或功能键 |
 * | clear | string | 单字符或功能键 |
 * | settings | string | 单字符或功能键 |
 * | rotate | string | 单字符或功能键 |
 * | reset | string | 单字符或功能键 |
 *
 * ## ConnectionRecord 校验规则
 *
 * | 字段 | 类型 | 约束 |
 * |------|------|------|
 * | ip | string | 非空字符串 |
 * | port | string | 非空字符串 |
 */

// ============ Zod Schemas ============

/** 连接记录校验 schema */
export const connectionRecordSchema = z.object({
  ip: z.string().min(1, 'IP 地址不能为空'),
  port: z.string().min(1, '端口不能为空'),
});

/** 快捷键配置校验 schema */
export const shortcutConfigSchema = z.object({
  addLeftAnchor: z.string(),
  addCenterAnchor: z.string(),
  addRightAnchor: z.string(),
  clearList: z.string(),
  zoomIn: z.string(),
  zoomOut: z.string(),
  screenshot: z.string(),
  import: z.string(),
  test: z.string(),
  generate: z.string(),
  copy: z.string(),
  clear: z.string(),
  settings: z.string(),
  rotate: z.string(),
  reset: z.string(),
});

/** 应用设置校验 schema */
export const appSettingsSchema = z.object({
  last_ip: z.string().optional().nullable(),
  last_port: z.string().optional().nullable(),
  last_selected_device_id: z.string().optional().nullable(),
  scale_index: z.number().int().min(0).max(12).default(7),
  sim_index: z.number().int().min(0).max(10).default(0),
  format_mode: z
    .enum(['锚点找色测试', '锚点比色测试', 'AJ找色', 'AJ比色', '自定义找色'])
    .default('锚点找色测试'),
  loupe_refresh_interval: z.number().int().min(50).max(2000).default(200),
  language: z.enum(['zh', 'en']).default('zh'),
  theme: z.enum(['system', 'light', 'dark']).default('dark'),
  shortcuts: shortcutConfigSchema.default(() => ({
    addLeftAnchor: 'Q',
    addCenterAnchor: 'W',
    addRightAnchor: 'E',
    clearList: 'F1',
    zoomIn: '+',
    zoomOut: '-',
    screenshot: 'S',
    import: 'I',
    test: 'T',
    generate: 'G',
    copy: 'C',
    clear: 'D',
    settings: '',
    rotate: 'R',
    reset: '0',
  })),
  show_welcome_on_launch: z.boolean().default(true),
  successful_connections: z.array(connectionRecordSchema).default([]),
});

/** 类型推导 */
export type ValidatedAppSettings = z.infer<typeof appSettingsSchema>;

/**
 * 校验并补全导入的设置
 * @param raw 原始导入数据
 * @returns 校验后的设置，如果校验失败则返回 null
 */
export function validateAndMigrateSettings(raw: unknown): ValidatedAppSettings | null {
  const result = appSettingsSchema.safeParse(raw);
  if (!result.success) {
    const errors = result.error.issues.map((e) => `${e.path.join('.')}: ${e.message}`).join('; ');
    console.error('设置校验失败:', errors);
    return null;
  }
  return result.data;
}
