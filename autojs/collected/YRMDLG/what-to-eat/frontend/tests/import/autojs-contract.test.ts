// @vitest-environment node

import { describe, expect, it } from 'vitest';

import fixture from '../../../contracts/capture-v1.fixture.json';
import { assessReviewBatch } from '@/lib/domain/review-risk';
import {
  decodeCaptureCode,
  decodeCaptureImportUrl,
  encodeCaptureCode,
} from '@/lib/import/capture-codec';

describe('AutoJs6 与 PWA 采集协议契约', () => {
  it('PWA Zod 解码器接受 AutoJs6 生成的固定采集码和 URL', () => {
    const fromCode = decodeCaptureCode(fixture.captureCode);
    const fromUrl = decodeCaptureImportUrl(fixture.importUrl);

    expect(fromCode).toEqual(fixture.envelope);
    expect(fromUrl).toEqual(fixture.envelope);
    expect(encodeCaptureCode(fromCode)).toBe(fixture.captureCode);
  });

  it('PWA 与 AutoJs6 对同一评论批次生成相同可疑度和样例', () => {
    const result = assessReviewBatch(fixture.source.reviews);

    expect({ score: result.score, level: result.level, signals: result.signals }).toEqual(
      fixture.envelope.risk,
    );
    expect(result.samples).toEqual(fixture.envelope.samples);
    expect(result.analyzedReviewCount).toBe(fixture.envelope.reviewCount);
  });
});
