import type { CheckConfig } from '@/types/checks';
import { DetectMethod } from '@/constants';

/** 生成检测配置的可读摘要 */
export function checkSummary(check: CheckConfig): string {
  const m = check.method;
  if (m === DetectMethod.Ocr) {
    const match = check.regex?.trim() ? `regex:${check.regex}` : (check.expects.join(',') || '...');
    return `ocr [${check.region.join(',')}] -> ${match}`;
  }
  if (m === 'ocrConsistent') return `ocrConsistent [${check.region.join(',')}] -> ${check.expects.join(',') || '...'}`;
  if (m === DetectMethod.Image) return `image ${check.template || '...'}`;
  if (m === DetectMethod.Color) return `color ${check.targets.join(',') || '...'}`;
  if (m === DetectMethod.If) return `if ${check.condition.var} ${check.condition.op} ${check.condition.value}`;
  if (m === DetectMethod.CheckPackage) return `package ${check.packageName || '...'}`;
  return 'nothing (always passes)';
}
