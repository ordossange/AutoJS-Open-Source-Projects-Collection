const { contextBridge, ipcRenderer, webUtils } = require('electron');

contextBridge.exposeInMainWorld('Native', {
  open: () => ipcRenderer.invoke('file:open'),
  read: (p) => ipcRenderer.invoke('file:read', p),
  save: (p, data) => ipcRenderer.invoke('file:save', p, data),
  saveAs: (suggestedName, fmt) => ipcRenderer.invoke('file:saveAs', suggestedName, fmt),
  pathFor: (file) => webUtils.getPathForFile(file),
  onOpen: (cb) => ipcRenderer.on('open-path', (e, p) => cb(p)),
});
