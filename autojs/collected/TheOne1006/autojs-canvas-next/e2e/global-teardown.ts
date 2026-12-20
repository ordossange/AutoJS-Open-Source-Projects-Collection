import { existsSync, rmSync } from 'fs';
import { E2E_DATA_DIR } from './constants';

/**
 * Playwright globalTeardown: 所有测试运行后删除 data/test 目录。
 * 调试时可注释掉此文件以保留数据进行检查（下次运行时 globalSetup 会清理）。
 */
export default function globalTeardown() {
  if (existsSync(E2E_DATA_DIR)) {
    rmSync(E2E_DATA_DIR, { recursive: true, force: true });
  }
}
