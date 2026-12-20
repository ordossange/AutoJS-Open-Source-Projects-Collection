const { contextBridge, ipcRenderer } = require('electron');

contextBridge.exposeInMainWorld('k50Electron', {
  isElectron: true,
  setAlwaysOnTop: (flag) => ipcRenderer.invoke('window:setAlwaysOnTop', !!flag),
  setOrientation: (landscape) => ipcRenderer.invoke('window:setOrientation', !!landscape),
  readClipboard: () => ipcRenderer.invoke('clipboard:read'),
  writeClipboard: (text) => ipcRenderer.invoke('clipboard:write', String(text ?? '')),
  pickFiles: () => ipcRenderer.invoke('dialog:pickFiles'),
  revealFile: (filePath) => ipcRenderer.invoke('shell:revealFile', filePath),
  openExternal: (url) => ipcRenderer.invoke('shell:openExternal', url),
  minimize: () => ipcRenderer.invoke('window:minimize'),
  close: () => ipcRenderer.invoke('window:close'),
});
