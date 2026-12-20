import { app, BrowserWindow, Menu, clipboard, dialog, ipcMain, screen, shell } from 'electron';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { DEFAULT_HTTP_PORT } from './shared/protocol.mjs';
import { startMirrorServer } from './server/main.mjs';

const __dirname = path.dirname(fileURLToPath(import.meta.url));
const isSmoke = process.argv.includes('--smoke');
const isDemo = process.argv.includes('--demo');

let mainWindow = null;
let bridgeServer = null;
let lastLandscape = false;

async function startBackendWithFallback() {
  try {
    return await startMirrorServer({ httpPort: DEFAULT_HTTP_PORT, demo: isDemo });
  } catch (err) {
    if (err && err.code === 'EADDRINUSE') {
      return await startMirrorServer({ httpPort: 0, demo: isDemo });
    }
    throw err;
  }
}

function fitWindowToAspect(isLandscape) {
  if (!mainWindow || mainWindow.isDestroyed()) return;
  if (lastLandscape === isLandscape) return;
  lastLandscape = isLandscape;

  const display = screen.getDisplayMatching(mainWindow.getBounds());
  const work = display.workArea;
  const targetW = isLandscape ? Math.min(880, work.width - 60) : 454;
  const targetH = isLandscape ? 490 : Math.min(864, work.height - 40);

  const bounds = mainWindow.getBounds();
  const centerX = bounds.x + Math.round(bounds.width / 2);
  const centerY = bounds.y + Math.round(bounds.height / 2);
  const nextX = Math.max(work.x + 12, Math.min(work.x + work.width - targetW - 12, centerX - Math.round(targetW / 2)));
  const nextY = Math.max(work.y + 12, Math.min(work.y + work.height - targetH - 12, centerY - Math.round(targetH / 2)));

  mainWindow.setBounds({ x: nextX, y: nextY, width: targetW, height: targetH }, true);
}

function buildAppMenu() {
  const template = [
    {
      label: app.name,
      submenu: [
        { role: 'about', label: '关于 K50 手机镜像' },
        { type: 'separator' },
        { role: 'hide', label: '隐藏窗口' },
        { role: 'hideOthers', label: '隐藏其他' },
        { type: 'separator' },
        { role: 'quit', label: '退出 K50 手机镜像', accelerator: 'CommandOrControl+Q' },
      ],
    },
    {
      label: '编辑',
      submenu: [
        { role: 'undo', label: '撤销' },
        { role: 'redo', label: '重做' },
        { type: 'separator' },
        { role: 'cut', label: '剪切' },
        { role: 'copy', label: '复制' },
        { role: 'paste', label: '粘贴' },
        { role: 'selectAll', label: '全选' },
      ],
    },
    {
      label: '窗口',
      submenu: [
        { role: 'minimize', label: '最小化' },
        { role: 'reload', label: '重新加载界面' },
        { role: 'toggleDevTools', label: '开发者工具' },
      ],
    },
  ];
  Menu.setApplicationMenu(Menu.buildFromTemplate(template));
}

function registerIpc() {
  ipcMain.handle('window:setAlwaysOnTop', (_ev, flag) => {
    if (mainWindow && !mainWindow.isDestroyed()) {
      mainWindow.setAlwaysOnTop(!!flag, 'floating');
      return mainWindow.isAlwaysOnTop();
    }
    return false;
  });

  ipcMain.handle('window:setOrientation', (_ev, landscape) => {
    fitWindowToAspect(!!landscape);
    return true;
  });

  ipcMain.handle('clipboard:read', () => clipboard.readText());
  ipcMain.handle('clipboard:write', (_ev, text) => {
    clipboard.writeText(String(text ?? ''));
    return true;
  });

  ipcMain.handle('dialog:pickFiles', async () => {
    if (!mainWindow || mainWindow.isDestroyed()) return [];
    const res = await dialog.showOpenDialog(mainWindow, {
      title: '选择要发送到 Redmi K50 的文件',
      properties: ['openFile', 'multiSelections'],
    });
    return res.canceled ? [] : res.filePaths;
  });

  ipcMain.handle('shell:revealFile', (_ev, filePath) => {
    if (filePath) shell.showItemInFolder(filePath);
    return true;
  });

  ipcMain.handle('shell:openExternal', (_ev, url) => {
    if (url && /^https?:\/\//i.test(url)) {
      shell.openExternal(url);
    }
    return true;
  });

  ipcMain.handle('window:minimize', () => {
    if (mainWindow && !mainWindow.isDestroyed()) mainWindow.minimize();
  });

  ipcMain.handle('window:close', () => {
    if (mainWindow && !mainWindow.isDestroyed()) mainWindow.close();
  });
}

async function createWindow() {
  bridgeServer = await startBackendWithFallback();
  buildAppMenu();
  registerIpc();

  const display = screen.getPrimaryDisplay();
  const work = display.workArea;
  const initH = Math.min(864, work.height - 40);
  const initW = 454;

  mainWindow = new BrowserWindow({
    width: initW,
    height: initH,
    minWidth: 340,
    minHeight: 540,
    show: !isSmoke,
    title: 'K50 手机镜像',
    backgroundColor: '#090b10',
    titleBarStyle: 'hiddenInset',
    trafficLightPosition: { x: 14, y: 14 },
    hasShadow: true,
    webPreferences: {
      preload: path.join(__dirname, 'preload.mjs'),
      contextIsolation: true,
      nodeIntegration: false,
    },
  });

  if (bridgeServer.config?.alwaysOnTop) {
    mainWindow.setAlwaysOnTop(true, 'floating');
  }

  await mainWindow.loadURL(`http://127.0.0.1:${bridgeServer.port}/`);

  if (isSmoke) {
    const title = await mainWindow.webContents.executeJavaScript('document.title');
    console.log('Electron smoke check OK:', { title, port: bridgeServer.port });
    await cleanupAndExit(0);
  }
}

async function cleanupAndExit(code = 0) {
  if (bridgeServer) {
    try {
      await bridgeServer.close();
    } catch (_) {}
    bridgeServer = null;
  }
  app.exit(code);
}

app.whenReady().then(createWindow).catch(async (err) => {
  console.error('Failed to start K50 Mirror:', err);
  await cleanupAndExit(1);
});

app.on('window-all-closed', async () => {
  await cleanupAndExit(0);
});

app.on('before-quit', async () => {
  if (bridgeServer) {
    try {
      await bridgeServer.close();
    } catch (_) {}
    bridgeServer = null;
  }
});
