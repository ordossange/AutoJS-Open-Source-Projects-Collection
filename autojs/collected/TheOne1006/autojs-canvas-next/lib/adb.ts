// lib/adb.ts
import { execFile } from 'child_process';
import { promisify } from 'util';
import type { AdbDevice } from '@/types/adb';

const execFileAsync = promisify(execFile);

const ADB_TIMEOUT = 10_000; // 10 秒超时

/**
 * 检查 ADB 是否可用
 */
export async function checkAdbAvailable(): Promise<boolean> {
  try {
    await execFileAsync('which', ['adb'], { timeout: 5000 });
    return true;
  } catch {
    return false;
  }
}

/**
 * 解析 adb devices -l 输出
 *
 * 示例输出:
 * List of devices attached
 * ABC123DEF456       device usb:1-1 product:pixel6 model:Pixel_6 transport_id:1
 * XYZ789             offline usb:2-1 transport_id:2
 */
function parseDevicesOutput(output: string): AdbDevice[] {
  const lines = output.trim().split('\n');
  const devices: AdbDevice[] = [];

  // 跳过第一行 "List of devices attached"
  for (let i = 1; i < lines.length; i++) {
    const line = lines[i].trim();
    if (!line) continue;

    const parts = line.split(/\s+/);
    const serial = parts[0];
    const state = parts[1] as AdbDevice['state'] || 'unknown';

    const modelMatch = line.match(/model:(\S+)/);
    const productMatch = line.match(/product:(\S+)/);

    devices.push({
      serial,
      state,
      model: modelMatch?.[1]?.replace(/_/g, ' '),
      product: productMatch?.[1],
    });
  }

  return devices;
}

/**
 * 获取已连接的 ADB 设备列表
 */
export async function getConnectedDevices(): Promise<AdbDevice[]> {
  const isAvailable = await checkAdbAvailable();
  if (!isAvailable) {
    throw new Error('ADB 未安装，请先安装 Android SDK Platform Tools');
  }

  const { stdout } = await execFileAsync('adb', ['devices', '-l'], {
    timeout: ADB_TIMEOUT,
  });

  return parseDevicesOutput(stdout);
}

/**
 * 截取设备截图，返回 PNG Buffer
 */
export async function captureScreenshot(serial: string): Promise<Buffer> {
  const isAvailable = await checkAdbAvailable();
  if (!isAvailable) {
    throw new Error('ADB 未安装');
  }

  try {
    const { stdout } = await execFileAsync(
      'adb',
      ['-s', serial, 'exec-out', 'screencap', '-p'],
      {
        timeout: ADB_TIMEOUT,
        encoding: 'buffer' as BufferEncoding,
        maxBuffer: 50 * 1024 * 1024, // 50MB max
      },
    );

    // stdout 在 encoding: 'buffer' 时已经是 Buffer
    const buffer = Buffer.isBuffer(stdout) ? stdout : Buffer.from(stdout);

    if (buffer.length === 0) {
      throw new Error('截图数据为空');
    }

    // 验证 PNG 头 (89 50 4E 47)
    if (buffer[0] !== 0x89 || buffer[1] !== 0x50 || buffer[2] !== 0x4e || buffer[3] !== 0x47) {
      throw new Error('截图数据不是有效的 PNG 格式');
    }

    return buffer;
  } catch (error) {
    if (error instanceof Error) {
      if (error.message.includes('device not found') || error.message.includes('no devices')) {
        throw new Error('设备未找到，请检查 USB 连接');
      }
      if (error.message.includes('unauthorized')) {
        throw new Error('设备未授权，请在手机上确认 USB 调试授权');
      }
      if (error.message.includes('offline')) {
        throw new Error('设备离线，请重新连接 USB');
      }
      throw error;
    }
    throw new Error('截图失败：未知错误');
  }
}
