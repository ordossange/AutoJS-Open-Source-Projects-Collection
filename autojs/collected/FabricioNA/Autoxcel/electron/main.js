// Processo principal do executável (Electron): janela, diálogos de arquivo e leitura/gravação em disco.
const { app, BrowserWindow, Menu, dialog, ipcMain, session } = require('electron');
const fs = require('fs');
const path = require('path');

const EXTS = ['xlsx', 'xlsm', 'xlsb', 'xls', 'ods', 'fods', 'csv', 'tsv', 'txt', 'html', 'htm'];
const SAVE_EXTS = ['xlsx', 'xls', 'ods', 'csv', 'tsv'];
const SAVE_NAMES = { xlsx: 'Excel (.xlsx)', xls: 'Excel 97-2003 (.xls)', ods: 'OpenDocument (.ods)', csv: 'CSV (.csv)', tsv: 'TSV (.tsv)' };

const extOf = (p) => path.extname(p).slice(1).toLowerCase();
const fileArg = (argv) => argv.slice(1).find((a) => !a.startsWith('-') && EXTS.includes(extOf(a)) && fs.existsSync(a));

let win = null;
let pendingOpen = fileArg(process.argv);

function sendOpen(p) {
  if (!win || win.webContents.isLoading()) {
    pendingOpen = p;
    return;
  }
  if (win.isMinimized()) win.restore();
  win.focus();
  win.webContents.send('open-path', p);
}

function createWindow() {
  win = new BrowserWindow({
    width: 1280,
    height: 800,
    minWidth: 760,
    minHeight: 480,
    backgroundColor: '#14171a',
    icon: path.join(__dirname, '..', 'build', 'icon.ico'),
    show: false,
    webPreferences: {
      preload: path.join(__dirname, 'preload.js'),
      contextIsolation: true,
      sandbox: true,
      nodeIntegration: false,
      spellcheck: false,
    },
  });
  Menu.setApplicationMenu(null);
  win.once('ready-to-show', () => win.show());
  win.loadFile(path.join(__dirname, '..', 'public', 'index.html'));
  win.webContents.on('did-finish-load', () => {
    if (pendingOpen) {
      win.webContents.send('open-path', pendingOpen);
      pendingOpen = null;
    }
  });
  win.webContents.setWindowOpenHandler(() => ({ action: 'deny' }));
  win.webContents.on('will-navigate', (e) => e.preventDefault());
  // a página bloqueia o fechamento quando há alterações não salvas
  win.webContents.on('will-prevent-unload', (e) => {
    const choice = dialog.showMessageBoxSync(win, {
      type: 'warning',
      buttons: ['Fechar sem salvar', 'Cancelar'],
      defaultId: 1,
      cancelId: 1,
      title: 'Alterações não salvas',
      message: 'Há alterações não salvas. Deseja fechar mesmo assim?',
    });
    if (choice === 0) e.preventDefault();
  });
  win.on('closed', () => (win = null));
}

function readFile(p) {
  if (!EXTS.includes(extOf(p))) throw new Error('Formato não suportado: ' + path.basename(p));
  return { path: p, name: path.basename(p), data: fs.readFileSync(p) };
}

ipcMain.handle('file:open', async () => {
  const r = await dialog.showOpenDialog(win, {
    title: 'Abrir planilha',
    properties: ['openFile'],
    filters: [
      { name: 'Planilhas', extensions: EXTS },
      { name: 'Todos os arquivos', extensions: ['*'] },
    ],
  });
  if (r.canceled || !r.filePaths.length) return null;
  return readFile(r.filePaths[0]);
});

ipcMain.handle('file:read', (e, p) => readFile(String(p)));

ipcMain.handle('file:save', (e, p, data) => {
  p = String(p);
  if (!SAVE_EXTS.includes(extOf(p))) throw new Error('Extensão não suportada: ' + path.basename(p));
  fs.writeFileSync(p, Buffer.from(data));
});

ipcMain.handle('file:saveAs', async (e, suggestedName, fmt) => {
  const order = [fmt, ...SAVE_EXTS.filter((x) => x !== fmt)].filter((x) => SAVE_EXTS.includes(x));
  const r = await dialog.showSaveDialog(win, {
    title: 'Salvar como',
    defaultPath: String(suggestedName),
    filters: order.map((x) => ({ name: SAVE_NAMES[x], extensions: [x] })),
  });
  return r.canceled ? null : r.filePath;
});

if (!app.requestSingleInstanceLock()) app.quit();
else {
  app.on('second-instance', (e, argv) => {
    const p = fileArg(argv);
    if (p) sendOpen(p);
    else if (win) {
      if (win.isMinimized()) win.restore();
      win.focus();
    }
  });
  app.whenReady().then(() => {
    // permite ler/escrever a área de transferência pelos botões Copiar/Colar
    session.defaultSession.setPermissionRequestHandler((wc, permission, cb) =>
      cb(['clipboard-read', 'clipboard-sanitized-write'].includes(permission))
    );
    createWindow();
  });
  app.on('window-all-closed', () => app.quit());
}
