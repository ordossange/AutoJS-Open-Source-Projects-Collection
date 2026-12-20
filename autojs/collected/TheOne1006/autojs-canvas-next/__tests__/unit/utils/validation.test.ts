import { describe, it, expect } from 'vitest';
import {
  validateCheckConfig,
  validateRetryCheckConfig,
  validateGameAction,
  validatePutBody,
  validateProjectData,
  validateProjectName,
  validateDisplayName,
} from '@/utils/validation';
import type { FlowNode } from '@/types/editor';
import type { ProjectData } from '@/types/project';

// ===== Helpers =====

function makeStateNode(
  entryChecks: Array<Record<string, unknown>> = [],
  name = 'TEST',
  id = 'state-1',
): FlowNode {
  return {
    id,
    type: 'state',
    position: { x: 0, y: 0 },
    data: {
      name,
      desc: '',
      isTerminal: false,
      entryChecks,
      refImages: [],
    },
  } as unknown as FlowNode;
}

function makeTransitionNode(
  checks: Array<Record<string, unknown>> = [],
  actions: Array<Record<string, unknown>> = [],
  name = 'TRANS',
  id = 'trans-1',
): FlowNode {
  return {
    id,
    type: 'transition',
    position: { x: 0, y: 0 },
    data: {
      name,
      checks,
      actions,
      priority: 1,
    },
  } as unknown as FlowNode;
}

function makeGroupNode(id = 'group-1'): FlowNode {
  return {
    id,
    type: 'group',
    position: { x: 0, y: 0 },
    data: { name: 'GROUP' },
  } as FlowNode;
}

function makeProjectData(
  nodes: FlowNode[] = [],
  edges: Array<{ source: string; target: string }> = [],
): ProjectData {
  return {
    id: 'proj-1',
    name: 'Test Project',
    desc: '',
    app: {},
    notify: {},
    vars: {},
    createdAt: new Date().toISOString(),
    updatedAt: new Date().toISOString(),
    nodes,
    edges,
  } as ProjectData;
}

// ===== validateCheckConfig =====

describe('validateCheckConfig', () => {
  it('valid OCR config passes', () => {
    const config = { method: 'ocr', region: [0, 0, 100, 100], expects: ['GO'] };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(true);
    expect(result.error).toBeUndefined();
  });

  it('invalid method fails', () => {
    const config = { method: 'invalid', region: [0, 0, 100, 100] };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('检测配置格式错误');
  });

  it('missing region for OCR fails', () => {
    const config = { method: 'ocr', expects: ['GO'] };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('检测配置格式错误');
  });

  it('valid image config passes', () => {
    const config = { method: 'image', region: [0, 0, 100, 100], template: 'img.png' };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(true);
  });

  it('valid nothing config passes', () => {
    const config = { method: 'nothing' };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(true);
  });

  it('valid checkPackage config passes', () => {
    const config = { method: 'checkPackage', packageName: 'com.example.app' };
    const result = validateCheckConfig(config);
    expect(result.valid).toBe(true);
  });

  it('non-object input fails', () => {
    const result = validateCheckConfig('not an object');
    expect(result.valid).toBe(false);
  });
});

// ===== validateRetryCheckConfig =====

describe('validateRetryCheckConfig', () => {
  it('valid check config (nothing) passes', () => {
    const config = { method: 'nothing', delay: 100, retryInterval: 200, maxRetry: 3 };
    const result = validateRetryCheckConfig(config);
    expect(result.valid).toBe(true);
  });

  it('missing method fails', () => {
    const config = { delay: 100 };
    const result = validateRetryCheckConfig(config);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('检查配置格式错误');
  });

  it('valid OCR check config passes', () => {
    const config = {
      method: 'ocr',
      region: [0, 0, 100, 100],
      expects: ['START'],
      retryInterval: 500,
    };
    const result = validateRetryCheckConfig(config);
    expect(result.valid).toBe(true);
  });

  it('null input fails', () => {
    const result = validateRetryCheckConfig(null);
    expect(result.valid).toBe(false);
  });
});

// ===== validateGameAction =====

describe('validateGameAction', () => {
  it('valid click action passes', () => {
    const action = { type: 'click', x: 100, y: 200, desc: 'tap button' };
    const result = validateGameAction(action);
    expect(result.valid).toBe(true);
  });

  it('invalid type fails', () => {
    const action = { type: 'invalid', x: 100, y: 200 };
    const result = validateGameAction(action);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('操作配置格式错误');
  });

  it('valid swipe action passes', () => {
    const action = { type: 'swipe', from: [100, 200], to: [300, 400] };
    const result = validateGameAction(action);
    expect(result.valid).toBe(true);
  });

  it('valid wait action passes', () => {
    const action = { type: 'wait', ms: 1000 };
    const result = validateGameAction(action);
    expect(result.valid).toBe(true);
  });

  it('valid notify action passes', () => {
    const action = { type: 'notify', message: 'Done', remote: true };
    const result = validateGameAction(action);
    expect(result.valid).toBe(true);
  });

  it('click action missing x fails', () => {
    const action = { type: 'click', y: 200 };
    const result = validateGameAction(action);
    expect(result.valid).toBe(false);
  });

  it('non-object input fails', () => {
    const result = validateGameAction(42);
    expect(result.valid).toBe(false);
  });
});

// ===== validatePutBody =====

describe('validatePutBody', () => {
  it('normal body with nodes and edges passes', () => {
    const body = { nodes: [{ id: '1' }], edges: [{ source: '1', target: '2' }] };
    expect(validatePutBody(body).valid).toBe(true);
  });

  it('body with no nodes/edges field passes', () => {
    const body = { name: 'Test' };
    expect(validatePutBody(body).valid).toBe(true);
  });

  it('body with nodes: [] passes', () => {
    const body = { nodes: [] };
    expect(validatePutBody(body).valid).toBe(true);
  });

  it('body with edges: [] passes', () => {
    const body = { edges: [] };
    expect(validatePutBody(body).valid).toBe(true);
  });

  it('nodes: null fails', () => {
    const body = { nodes: null };
    const result = validatePutBody(body);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('请求体格式错误');
  });

  it('edges: null fails', () => {
    const body = { edges: null };
    const result = validatePutBody(body);
    expect(result.valid).toBe(false);
    expect(result.error).toContain('请求体格式错误');
  });

  it('both nodes and edges null fails', () => {
    const body = { nodes: null, edges: null };
    const result = validatePutBody(body);
    expect(result.valid).toBe(false);
  });

  it('passthrough allows extra fields', () => {
    const body = { nodes: [], edges: [], name: 'Extra', desc: 'fields' };
    expect(validatePutBody(body).valid).toBe(true);
  });

  it('non-object input fails', () => {
    expect(validatePutBody('string').valid).toBe(false);
  });

  it('null input fails', () => {
    expect(validatePutBody(null).valid).toBe(false);
  });
});

// ===== validateProjectData =====

describe('validateProjectData', () => {
  // --- OCR rules ---

  describe('OCR rules', () => {
    it('OCR with expects passes', () => {
      const nodes = [
        makeStateNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: ['GO'] }]),
        makeStateNode([], 'ERROR', 'error-1'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });

    it('OCR with regex passes', () => {
      const nodes = [
        makeStateNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: [], regex: '^\\d+$' }]),
        makeStateNode([], 'ERROR', 'error-1'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });

    it('OCR with both empty fails', () => {
      const nodes = [
        makeStateNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: [] }]),
        makeStateNode([], 'ERROR', 'error-1'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('expects 和 regex 不能同时为空');
    });

    it('OCR with invalid regex fails', () => {
      const nodes = [
        makeStateNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: [], regex: '[invalid' }]),
        makeStateNode([], 'ERROR', 'error-1'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('无效的正则表达式');
    });

    it('transition OCR with both empty fails', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 'error-1'),
        makeTransitionNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: [] }]),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('expects 和 regex 不能同时为空');
    });

    it('group node with no checks passes OCR rules', () => {
      const nodes = [
        makeGroupNode(),
        makeStateNode([], 'ERROR', 'error-1'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });
  });

  // --- State name uniqueness ---

  describe('state name uniqueness', () => {
    it('unique state names pass', () => {
      const nodes = [
        makeStateNode([], 'IDLE', 's1'),
        makeStateNode([], 'RUNNING', 's2'),
        makeStateNode([], 'ERROR', 's3'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });

    it('duplicate state names fail', () => {
      const nodes = [
        makeStateNode([], 'IDLE', 's1'),
        makeStateNode([], 'IDLE', 's2'),
        makeStateNode([], 'ERROR', 's3'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('状态名 "IDLE" 重复');
    });

    it('transition names can duplicate (not checked)', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 'error-1'),
        makeTransitionNode([], [], 'T1', 't1'),
        makeTransitionNode([], [], 'T1', 't2'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });
  });

  // --- ERROR state ---

  describe('ERROR state', () => {
    it('exactly one ERROR passes', () => {
      const nodes = [
        makeStateNode([], 'IDLE', 's1'),
        makeStateNode([], 'ERROR', 's2'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });

    it('zero ERROR states fails', () => {
      const nodes = [
        makeStateNode([], 'IDLE', 's1'),
        makeStateNode([], 'RUNNING', 's2'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('缺少 ERROR 状态节点');
    });

    it('multiple ERROR states fails (duplicate name detected first)', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
        makeStateNode([], 'ERROR', 's2'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      // Name uniqueness check runs before ERROR count check
      expect(result.error).toContain('状态名 "ERROR" 重复');
    });

    // NOTE: The "multiple ERROR states" (count > 1) check is a safety net that is
    // unreachable in practice -- multiple ERROR nodes always share the name "ERROR",
    // so the state-name-uniqueness check catches them first. The "multiple ERROR
    // states fails (duplicate name detected first)" test above already covers this.
  });

  // --- Edge references ---

  describe('edge references', () => {
    it('valid edges pass', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
        makeTransitionNode([], [], 'T1', 't1'),
      ];
      const edges = [{ source: 's1', target: 't1' }];
      const data = makeProjectData(nodes, edges);
      expect(validateProjectData(data).valid).toBe(true);
    });

    it('missing source node fails', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
      ];
      const edges = [{ source: 'nonexistent', target: 's1' }];
      const data = makeProjectData(nodes, edges);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('边引用了不存在的源节点: nonexistent');
    });

    it('missing target node fails', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
      ];
      const edges = [{ source: 's1', target: 'nonexistent' }];
      const data = makeProjectData(nodes, edges);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('边引用了不存在的目标节点: nonexistent');
    });

    it('empty edges pass', () => {
      const nodes = [makeStateNode([], 'ERROR', 's1')];
      const data = makeProjectData(nodes, []);
      expect(validateProjectData(data).valid).toBe(true);
    });
  });

  // --- Fast fail ---

  describe('fast fail behavior', () => {
    it('multiple errors returns only the first (OCR before name check)', () => {
      // Both OCR empty and duplicate names exist
      const nodes = [
        makeStateNode([{ method: 'ocr', region: [0, 0, 100, 100], expects: [] }], 'BAD', 's1'),
        makeStateNode([], 'BAD', 's2'), // duplicate name + no ERROR
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      // OCR check runs before name uniqueness
      expect(result.error).toContain('expects 和 regex 不能同时为空');
    });

    it('invalid DetectConfig in transition fails before business rules', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
        makeTransitionNode([{ method: 'invalid_method' }], [], 'T1', 't1'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('检测配置格式错误');
    });

    it('invalid GameAction in transition fails before business rules', () => {
      const nodes = [
        makeStateNode([], 'ERROR', 's1'),
        makeTransitionNode([], [{ type: 'invalid_action' }], 'T1', 't1'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('操作配置格式错误');
    });

    it('invalid CheckConfig in state fails before business rules', () => {
      const nodes = [
        makeStateNode([{ method: 'invalid_method' }], 'IDLE', 's1'),
        makeStateNode([], 'ERROR', 's2'),
      ];
      const data = makeProjectData(nodes);
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('检查配置格式错误');
    });
  });

  // --- Empty/edge cases ---

  describe('edge cases', () => {
    it('empty nodes and edges passes', () => {
      const data = makeProjectData([], []);
      // No ERROR state -> should fail
      const result = validateProjectData(data);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('缺少 ERROR 状态节点');
    });

    it('nodes undefined defaults to empty array', () => {
      const data = makeProjectData(undefined as unknown as FlowNode[], []);
      // Override nodes to undefined
      const result = validateProjectData({ ...data, nodes: undefined } as unknown as ProjectData);
      expect(result.valid).toBe(false);
      expect(result.error).toContain('缺少 ERROR 状态节点');
    });

    it('group nodes are skipped in all checks', () => {
      const nodes = [
        makeGroupNode('g1'),
        makeStateNode([], 'ERROR', 's1'),
      ];
      const data = makeProjectData(nodes);
      expect(validateProjectData(data).valid).toBe(true);
    });
  });
});

// ===== validateProjectName =====

describe('validateProjectName', () => {
  it('valid English name passes', () => {
    expect(validateProjectName('zudui_shilian').valid).toBe(true);
  });

  it('empty string fails', () => {
    expect(validateProjectName('').valid).toBe(false);
  });

  it('whitespace-only fails', () => {
    expect(validateProjectName('   ').valid).toBe(false);
  });

  it('null fails', () => {
    expect(validateProjectName(null).valid).toBe(false);
  });

  it('undefined fails', () => {
    expect(validateProjectName(undefined).valid).toBe(false);
  });

  it('Chinese characters fail', () => {
    expect(validateProjectName('组队试炼').valid).toBe(false);
  });

  it('special characters fail', () => {
    expect(validateProjectName('test-project').valid).toBe(false);
    expect(validateProjectName('test project').valid).toBe(false);
    expect(validateProjectName('test@project').valid).toBe(false);
  });

  it('numbers only pass', () => {
    expect(validateProjectName('12345').valid).toBe(true);
  });

  it('underscores only pass', () => {
    expect(validateProjectName('___').valid).toBe(true);
  });

  it('mixed alphanumeric and underscores pass', () => {
    expect(validateProjectName('test_123_abc').valid).toBe(true);
  });
});

// ===== validateDisplayName =====

describe('validateDisplayName', () => {
  it('valid Chinese name passes', () => {
    expect(validateDisplayName('组队试炼').valid).toBe(true);
  });

  it('valid English name passes', () => {
    expect(validateDisplayName('Test Project').valid).toBe(true);
  });

  it('empty string fails', () => {
    expect(validateDisplayName('').valid).toBe(false);
  });

  it('whitespace-only fails', () => {
    expect(validateDisplayName('   ').valid).toBe(false);
  });

  it('null fails', () => {
    expect(validateDisplayName(null).valid).toBe(false);
  });

  it('undefined fails', () => {
    expect(validateDisplayName(undefined).valid).toBe(false);
  });
});
