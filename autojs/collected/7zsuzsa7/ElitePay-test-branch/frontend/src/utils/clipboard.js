'use strict';

/**
 * 剪贴板复制(带降级)。
 * navigator.clipboard 只在安全上下文(HTTPS / localhost)存在——用 HTTP/IP 访问后台时
 * 它是 undefined,直接调用会让全站复制按钮统统失败。这里先试新 API,不可用或被拒时
 * 降级为 隐藏 textarea + document.execCommand('copy')(HTTP 下仍可用)。
 *
 * @param {string} text
 * @returns {Promise<boolean>} 是否复制成功
 */
export async function copyText(text) {
  const s = String(text ?? '');
  if (!s) return false;
  if (navigator.clipboard?.writeText) {
    try { await navigator.clipboard.writeText(s); return true; } catch (_) { /* 降级 */ }
  }
  try {
    const ta = document.createElement('textarea');
    ta.value = s;
    ta.setAttribute('readonly', '');
    ta.style.position = 'fixed';
    ta.style.top = '-1000px';
    ta.style.opacity = '0';
    document.body.appendChild(ta);
    ta.select();
    ta.setSelectionRange(0, s.length);
    const ok = document.execCommand('copy');
    document.body.removeChild(ta);
    return ok;
  } catch (_) {
    return false;
  }
}
