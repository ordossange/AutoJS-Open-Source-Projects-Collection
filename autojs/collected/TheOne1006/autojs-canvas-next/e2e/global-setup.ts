import { existsSync, mkdirSync, rmSync } from 'fs';
import { E2E_DATA_DIR } from './constants';

/**
 * Playwright globalSetup: 在所有测试运行前创建干净的 data/test 目录。
 * 删除上次运行残留的数据（处理上次崩溃的情况），然后创建全新空目录。
 */
export default function globalSetup() {
  if (existsSync(E2E_DATA_DIR)) {
    rmSync(E2E_DATA_DIR, { recursive: true, force: true });
  }
  mkdirSync(E2E_DATA_DIR, { recursive: true });
}
