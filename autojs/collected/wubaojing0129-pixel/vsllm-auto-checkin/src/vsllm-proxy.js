import net from 'node:net';
import { spawn } from 'node:child_process';

function normalizeProxyServer(value) {
  const text = String(value || '').trim();
  if (!text) {
    return '';
  }
  if (/^[a-z][a-z0-9+.-]*:\/\//i.test(text)) {
    return text;
  }
  if (text.includes('=')) {
    const byScheme = new Map(
      text
        .split(';')
        .map((part) => part.trim())
        .filter(Boolean)
        .map((part) => {
          const index = part.indexOf('=');
          return [part.slice(0, index).toLowerCase(), part.slice(index + 1)];
        })
    );
    const chosen = byScheme.get('https') || byScheme.get('http') || byScheme.get('socks') || '';
    return normalizeProxyServer(chosen);
  }
  if (/^socks:/i.test(text)) {
    return text.replace(/^socks:/i, 'socks5://');
  }
  return `http://${text}`;
}

function readRegistryValue(valueName) {
  return new Promise((resolve) => {
    const child = spawn('reg', [
      'query',
      'HKCU\\Software\\Microsoft\\Windows\\CurrentVersion\\Internet Settings',
      '/v',
      valueName
    ], { stdio: ['ignore', 'pipe', 'ignore'] });
    let output = '';
    child.stdout.on('data', (chunk) => {
      output += String(chunk);
    });
    child.on('error', () => resolve(''));
    child.on('close', () => resolve(output));
  });
}

async function readWindowsSystemProxy() {
  if (process.platform !== 'win32') {
    return '';
  }

  const [enableOutput, serverOutput] = await Promise.all([
    readRegistryValue('ProxyEnable'),
    readRegistryValue('ProxyServer')
  ]);
  if (!/0x1\b/.test(enableOutput)) {
    return '';
  }

  const match = serverOutput.match(/ProxyServer\s+REG_SZ\s+(.+)/i);
  return match ? match[1].trim() : '';
}

async function isProxyReachable(proxyServer) {
  try {
    const url = new URL(proxyServer);
    const port = Number(url.port) || (url.protocol === 'https:' ? 443 : 80);
    return await new Promise((resolve) => {
      const socket = net.connect({ host: url.hostname, port, timeout: 2000 }, () => {
        socket.destroy();
        resolve(true);
      });
      socket.on('timeout', () => {
        socket.destroy();
        resolve(false);
      });
      socket.on('error', () => resolve(false));
    });
  } catch {
    return false;
  }
}

function readBooleanFlag(value, fallback) {
  if (value == null || value === '') {
    return fallback;
  }
  return !/^(0|false|off|no)$/i.test(String(value).trim());
}

// 解析顺序：VSLLM_PROXY 强制指定 > Windows 系统代理；VSLLM_NO_PROXY=1 强制直连。
// 代理不可达时返回空串（直连），避免代理进程已退出时整个工具不可用。
export async function resolveProxyServer(onNotice = () => {}) {
  const forced = normalizeProxyServer(process.env.VSLLM_PROXY || '');
  if (forced) {
    return (await isProxyReachable(forced)) ? forced : '';
  }
  if (readBooleanFlag(process.env.VSLLM_NO_PROXY, false)) {
    return '';
  }

  const candidate = normalizeProxyServer(await readWindowsSystemProxy());
  if (!candidate) {
    return '';
  }
  if (!(await isProxyReachable(candidate))) {
    onNotice(`系统代理 ${candidate} 当前不可达，改为直连。`);
    return '';
  }
  return candidate;
}

export function browserProxyOption(proxyServer) {
  return proxyServer ? { proxy: { server: proxyServer } } : {};
}
