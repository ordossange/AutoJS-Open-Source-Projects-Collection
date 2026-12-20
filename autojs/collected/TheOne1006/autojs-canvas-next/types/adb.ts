// types/adb.ts

/** ADB 设备信息 */
export interface AdbDevice {
  serial: string;
  state: 'device' | 'offline' | 'unauthorized' | 'unknown';
  model?: string;
  product?: string;
}

/** ADB 设备列表响应 */
export interface AdbDevicesResponse {
  devices: AdbDevice[];
}

/** ADB 截图请求 */
export interface AdbScreenshotRequest {
  projectId: string;
  serial: string;
  type: 'screenshot' | 'template' | 'refImage';
}

/** ADB 截图响应 */
export interface AdbScreenshotResponse {
  filename: string;
  type: string;
  path: string;
}

/** ADB 错误响应 */
export interface AdbErrorResponse {
  error: string;
}
