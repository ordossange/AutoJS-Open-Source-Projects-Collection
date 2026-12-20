import { describe, it, expect } from 'vitest';
import {
  OcrCheckSchema,
  OcrConsistentCheckSchema,
  ImageCheckSchema,
  ColorCheckSchema,
  NothingCheckSchema,
  IfCheckSchema,
  PackageCheckSchema,
  CheckConfigSchema,
  GameActionSchema,
  GameConfigSchema,
} from '@/types/schemas';

describe('CheckConfigSchema — 7 种检测方法', () => {
  it('ocr: 合法数据通过', () => {
    const result = OcrCheckSchema.safeParse({
      method: 'ocr',
      region: [10, 20, 100, 50],
      expects: ['开始', '暂停'],
    });
    expect(result.success).toBe(true);
  });

  it('ocr: 缺失 region 失败', () => {
    const result = OcrCheckSchema.safeParse({
      method: 'ocr',
      expects: ['文字'],
    });
    expect(result.success).toBe(false);
  });

  it('ocr: 带 regex 字段通过', () => {
    const result = OcrCheckSchema.safeParse({
      method: 'ocr',
      region: [10, 20, 100, 50],
      expects: [],
      regex: '^\\d+$',
    });
    expect(result.success).toBe(true);
  });

  it('ocr: regex 和 expects 同时存在通过', () => {
    const result = OcrCheckSchema.safeParse({
      method: 'ocr',
      region: [10, 20, 100, 50],
      expects: ['start'],
      regex: '.*go.*',
    });
    expect(result.success).toBe(true);
  });

  it('ocr: 无 regex 向后兼容通过', () => {
    const result = OcrCheckSchema.safeParse({
      method: 'ocr',
      region: [10, 20, 100, 50],
      expects: ['start'],
    });
    expect(result.success).toBe(true);
  });

  it('ocrConsistent: 合法数据通过', () => {
    const result = OcrConsistentCheckSchema.safeParse({
      method: 'ocrConsistent',
      region: [10, 20, 100, 50],
      expects: ['开始'],
      consistentInterval: 500,
      consistentCount: 3,
    });
    expect(result.success).toBe(true);
  });

  it('ocrConsistent: 缺失 consistentInterval 失败', () => {
    const result = OcrConsistentCheckSchema.safeParse({
      method: 'ocrConsistent',
      region: [10, 20, 100, 50],
      expects: ['开始'],
      consistentCount: 3,
    });
    expect(result.success).toBe(false);
  });

  it('image: 合法数据通过（无 region）', () => {
    const result = ImageCheckSchema.safeParse({
      method: 'image',
      template: 'templates/btn_start.png',
    });
    expect(result.success).toBe(true);
  });

  it('image: 带 region 通过', () => {
    const result = ImageCheckSchema.safeParse({
      method: 'image',
      region: [0, 0, 200, 100],
      template: 'templates/btn_start.png',
    });
    expect(result.success).toBe(true);
  });

  it('image: 带 threshold 通过', () => {
    const result = ImageCheckSchema.safeParse({
      method: 'image',
      region: [0, 0, 200, 100],
      template: 'templates/btn.png',
      threshold: 0.8,
    });
    expect(result.success).toBe(true);
  });

  it('color: 合法数据通过', () => {
    const result = ColorCheckSchema.safeParse({
      method: 'color',
      targets: ['#ff0000', '#00ff00'],
      grid: { startX: 0, startY: 0, gapX: 10, gapY: 10, cols: 3, rows: 3 },
    });
    expect(result.success).toBe(true);
  });

  it('nothing: 合法数据通过', () => {
    const result = NothingCheckSchema.safeParse({ method: 'nothing' });
    expect(result.success).toBe(true);
  });

  it('if: 合法数据通过', () => {
    const result = IfCheckSchema.safeParse({
      method: 'if',
      condition: { var: 'count', op: '>=', value: 10 },
    });
    expect(result.success).toBe(true);
  });

  it('if: 非法 op 失败', () => {
    const result = IfCheckSchema.safeParse({
      method: 'if',
      condition: { var: 'count', op: '??', value: 10 },
    });
    expect(result.success).toBe(false);
  });

  it('checkPackage: 合法数据通过', () => {
    const result = PackageCheckSchema.safeParse({
      method: 'checkPackage',
      packageName: 'com.example.app',
    });
    expect(result.success).toBe(true);
  });

  it('discriminatedUnion: 非法 method 失败', () => {
    const result = CheckConfigSchema.safeParse({
      method: 'unknown',
    });
    expect(result.success).toBe(false);
  });
});

describe('GameActionSchema — 9 种操作类型', () => {
  it('click: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'click',
      x: 100,
      y: 200,
    });
    expect(result.success).toBe(true);
  });

  it('click: 缺失 x/y 失败', () => {
    const result = GameActionSchema.safeParse({
      type: 'click',
    });
    expect(result.success).toBe(false);
  });

  it('swipe: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'swipe',
      from: [0, 0],
      to: [100, 100],
    });
    expect(result.success).toBe(true);
  });

  it('wait: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'wait',
      ms: 1000,
    });
    expect(result.success).toBe(true);
  });

  it('screenshot: 无额外必填字段通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'screenshot',
    });
    expect(result.success).toBe(true);
  });

  it('incWith: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'incWith',
      var: 'counter',
    });
    expect(result.success).toBe(true);
  });

  it('setWith: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'setWith',
      var: 'level',
      value: 5,
    });
    expect(result.success).toBe(true);
  });

  it('decWith: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'decWith',
      var: 'lives',
    });
    expect(result.success).toBe(true);
  });

  it('launchApp: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'launchApp',
      packageName: 'com.example.app',
    });
    expect(result.success).toBe(true);
  });

  it('notify: 合法数据通过', () => {
    const result = GameActionSchema.safeParse({
      type: 'notify',
      message: '任务完成',
    });
    expect(result.success).toBe(true);
  });

  it('discriminatedUnion: 非法 type 失败', () => {
    const result = GameActionSchema.safeParse({
      type: 'unknown',
      x: 0,
    });
    expect(result.success).toBe(false);
  });
});

describe('GameConfigSchema', () => {
  it('完整合法数据通过', () => {
    const result = GameConfigSchema.safeParse({
      desc: '测试配置',
      app: { name: '测试App', packageName: 'com.test' },
      notify: { local: { enabled: true } },
      vars: { count: 0 },
      states: [
        {
          name: 'IDLE',
          desc: '初始状态',
          checks: [{ method: 'nothing' }],
          transitions: [
            {
              name: '开始',
              checks: [{ method: 'ocr', region: [0, 0, 100, 50], expects: ['开始'] }],
              actions: [{ type: 'click', x: 100, y: 200 }],
              nextState: 'RUNNING',
            },
          ],
        },
      ],
    });
    expect(result.success).toBe(true);
  });

  it('缺失 states 字段失败', () => {
    const result = GameConfigSchema.safeParse({
      app: {},
      notify: {},
      vars: {},
    });
    expect(result.success).toBe(false);
  });

  it('缺失 state name 字段失败', () => {
    const result = GameConfigSchema.safeParse({
      app: {},
      notify: {},
      vars: {},
      states: [{ desc: '无名称状态', checks: [], transitions: [] }],
    });
    expect(result.success).toBe(false);
  });

  it('可选字段缺失时通过', () => {
    const result = GameConfigSchema.safeParse({
      app: {},
      notify: {},
      vars: {},
      states: [],
    });
    expect(result.success).toBe(true);
  });

  it('带 isTerminal 通过', () => {
    const result = GameConfigSchema.safeParse({
      app: {},
      notify: {},
      vars: {},
      states: [
        { name: 'ERROR', desc: '错误', checks: [], transitions: [], isTerminal: true },
      ],
    });
    expect(result.success).toBe(true);
  });
});
