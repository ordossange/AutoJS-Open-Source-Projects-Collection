/**
 * 将 RGB 分量转换为两位的十六进制字符串
 */
function componentToHex(c: number): string {
  const hex = Math.max(0, Math.min(255, c)).toString(16);
  return hex.length === 1 ? '0' + hex : hex;
}

/**
 * 将 RGB 颜色值转换为十六进制格式 (#RRGGBB)
 * @param r 红色分量 (0-255)
 * @param g 绿色分量 (0-255)
 * @param b 蓝色分量 (0-255)
 * @returns 十六进制颜色字符串，如 #FABC00
 */
export function rgbToHex(r: number, g: number, b: number): string {
  return '#' + (componentToHex(r) + componentToHex(g) + componentToHex(b)).toUpperCase();
}

/**
 * 判断颜色是否明亮
 */
export function isLightColor(hex: string): boolean {
  try {
    const r = parseInt(hex.slice(1, 3), 16);
    const g = parseInt(hex.slice(3, 5), 16);
    const b = parseInt(hex.slice(5, 7), 16);
    const brightness = (r * 299 + g * 587 + b * 114) / 1000;
    return brightness > 128;
  } catch {
    return false;
  }
}
