import { resolve } from 'path';

/** E2E 测试使用项目内 data/test 目录，与 data/dev 完全隔离 */
export const E2E_DATA_DIR = resolve(process.cwd(), 'data', 'test');
