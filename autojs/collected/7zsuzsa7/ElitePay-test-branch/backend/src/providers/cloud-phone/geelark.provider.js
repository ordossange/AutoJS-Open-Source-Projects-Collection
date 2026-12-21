const crypto = require('crypto');

const DEFAULT_TIMEOUT_MS = 30000;
const DEFAULT_API_BASE = 'https://openapi.geelark.cn/open/v1';

const GEELARK_PATHS = {
  listDevices: process.env.GEELARK_PATH_LIST_DEVICES || '/phone/list',
  getDevice: process.env.GEELARK_PATH_GET_DEVICE || '/phone/detail',
  createProfile: process.env.GEELARK_PATH_CREATE_PROFILE || '/phone/profile/add',
  updateProfile: process.env.GEELARK_PATH_UPDATE_PROFILE || '/phone/profile/update',
  deleteProfiles: process.env.GEELARK_PATH_DELETE_PROFILES || '/phone/delete',
  startDevice: process.env.GEELARK_PATH_START_DEVICE || '/phone/start',
  stopDevice: process.env.GEELARK_PATH_STOP_DEVICE || '/phone/stop',
  queryStatus: process.env.GEELARK_PATH_QUERY_STATUS || '/phone/status',
  getGps: process.env.GEELARK_PATH_GET_GPS || '/phone/gps/get',
  running: process.env.GEELARK_PATH_RUNNING || '/phone/running',
  suspend: process.env.GEELARK_PATH_SUSPEND || '/phone/suspend',
  shutdown: process.env.GEELARK_PATH_SHUTDOWN || '/phone/shutdown',
  rootSwitch: process.env.GEELARK_PATH_ROOT_SWITCH || '/phone/root/switch',
  uploadFile: process.env.GEELARK_PATH_UPLOAD_FILE || '/phone/uploadFile',
  clearUploadCache: process.env.GEELARK_PATH_CLEAR_UPLOAD_CACHE || '/phone/clearUploadCache',
  clearAppData: process.env.GEELARK_PATH_CLEAR_APP_DATA || '/phone/clearAppData',
  recoverProfile: process.env.GEELARK_PATH_RECOVER_PROFILE || '/phone/profile/recover',
  enableAdb: process.env.GEELARK_PATH_ENABLE_ADB || '/phone/adb/enable',
  getAdb: process.env.GEELARK_PATH_GET_ADB || '/phone/adb/get',
  disableAdb: process.env.GEELARK_PATH_DISABLE_ADB || '/phone/adb/disable',
  screenshot: process.env.GEELARK_PATH_SCREENSHOT || '/phone/screenshot',
  // Run a shell command on the cloud phone. GeeLark's current endpoint is
  // /shell/execute with body { id, cmd }; the response is { data: { status, output } }.
  // (The old /phone/adb path 404s on the live API.)
  shellExecute: process.env.GEELARK_PATH_SHELL_EXECUTE || '/shell/execute',
  installApk: process.env.GEELARK_PATH_INSTALL_APK || '/phone/installApp',
  unInstallApp: process.env.GEELARK_PATH_UNINSTALL_APP || '/phone/unInstallApp',
  launchApp: process.env.GEELARK_PATH_LAUNCH_APP || '/phone/launchApp',
  closeApp: process.env.GEELARK_PATH_CLOSE_APP || '/phone/closeApp',
  restart: process.env.GEELARK_PATH_RESTART || '/phone/restart',
  getInstalledAppList: process.env.GEELARK_PATH_GET_INSTALLED_APP_LIST || '/phone/getInstalledAppList',
  groupList: process.env.GEELARK_PATH_GROUP_LIST || '/phone/group/list',
  groupAdd: process.env.GEELARK_PATH_GROUP_ADD || '/phone/group/add',
  groupEdit: process.env.GEELARK_PATH_GROUP_EDIT || '/phone/group/edit',
  groupDelete: process.env.GEELARK_PATH_GROUP_DELETE || '/phone/group/delete',
  batchUpdateRemark: process.env.GEELARK_PATH_BATCH_UPDATE_REMARK || '/phone/batchUpdate/remark',
  batchUpdateGroup: process.env.GEELARK_PATH_BATCH_UPDATE_GROUP || '/phone/batchUpdate/group',
  batchUpdateProxy: process.env.GEELARK_PATH_BATCH_UPDATE_PROXY || '/phone/batchUpdate/proxy'
};

function getConfig() {
  const baseUrl = String(process.env.GEELARK_API_BASE || DEFAULT_API_BASE).trim().replace(/\/+$/, '');
  const appId = String(process.env.GEELARK_APP_ID || '').trim();
  const apiKey = String(process.env.GEELARK_API_KEY || '').trim();
  const bearerToken = String(process.env.GEELARK_BEARER_TOKEN || '').trim();
  if (!bearerToken && (!appId || !apiKey)) {
    const err = new Error('GEELARK_BEARER_TOKEN or GEELARK_APP_ID + GEELARK_API_KEY is required');
    err.status = 500;
    throw err;
  }
  return { baseUrl, appId, apiKey, bearerToken };
}

function buildUrl(path) {
  const { baseUrl } = getConfig();
  return new URL(`${baseUrl}${path.startsWith('/') ? path : `/${path}`}`);
}

function createTraceId() {
  return crypto.randomUUID().replace(/-/g, '').toUpperCase();
}

function createSignedHeaders(appId, apiKey, traceId) {
  const ts = String(Date.now());
  const nonce = traceId.slice(0, 6);
  const signRaw = `${appId}${traceId}${ts}${nonce}${apiKey}`;
  const sign = crypto.createHash('sha256').update(signRaw).digest('hex').toUpperCase();
  return { appId, traceId, ts, nonce, sign };
}

function createAuthHeaders(config) {
  const traceId = createTraceId();
  const headers = {
    Accept: 'application/json',
    'Content-Type': 'application/json',
    traceId
  };

  if (config.bearerToken) {
    headers.Authorization = `Bearer ${config.bearerToken}`;
    return headers;
  }

  return {
    ...headers,
    ...createSignedHeaders(config.appId, config.apiKey, traceId)
  };
}

async function post(path, payload = {}) {
  const config = getConfig();
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), DEFAULT_TIMEOUT_MS);

  try {
    const response = await fetch(buildUrl(path), {
      method: 'POST',
      headers: createAuthHeaders(config),
      body: JSON.stringify(payload || {}),
      signal: controller.signal
    });

    const contentType = response.headers.get('content-type') || '';
    const data = contentType.includes('application/json') ? await response.json() : await response.text();
    if (!response.ok) {
      const err = new Error(typeof data === 'object' ? data.message || data.error || 'GeeLark API request failed' : data);
      err.status = response.status;
      err.data = data;
      throw err;
    }
    return data;
  } finally {
    clearTimeout(timer);
  }
}

function listDevices(params = {}) {
  return post(GEELARK_PATHS.listDevices, {
    page: 1,
    pageSize: 20,
    ...params
  });
}

function getDevice(id) {
  return post(GEELARK_PATHS.getDevice, { id });
}

function createProfile(payload) {
  return post(GEELARK_PATHS.createProfile, payload);
}

function updateProfile(id, payload) {
  return post(GEELARK_PATHS.updateProfile, { id, ...payload });
}

function deleteProfiles(ids) {
  return post(GEELARK_PATHS.deleteProfiles, { ids });
}

function startDevice(id) {
  return post(GEELARK_PATHS.startDevice, { ids: [id] });
}

function stopDevice(id) {
  return post(GEELARK_PATHS.stopDevice, { ids: [id] });
}

function running(id) {
  return post(GEELARK_PATHS.running, { id });
}

// Get the cloud phone's assigned GPS location.
// Response: data.list[].{ id, latitude, longitude }.
function getGps(ids) {
  return post(GEELARK_PATHS.getGps, { ids: Array.isArray(ids) ? ids : [ids] });
}

// Query running state for one or more cloud phones.
// Response: data.successDetails[].status — 0 Started, 1 Starting, 2 Shut down, 3 Expired.
function queryStatus(ids) {
  return post(GEELARK_PATHS.queryStatus, { ids: Array.isArray(ids) ? ids : [ids] });
}

function suspend(id) {
  return post(GEELARK_PATHS.suspend, { id });
}

function shutdown(id) {
  return post(GEELARK_PATHS.shutdown, { id });
}

function rootSwitch(id, enable) {
  return post(GEELARK_PATHS.rootSwitch, { id, enable: Boolean(enable) });
}

function uploadFile(path, ids) {
  return post(GEELARK_PATHS.uploadFile, { path, ids });
}

function clearUploadCache(path) {
  return post(GEELARK_PATHS.clearUploadCache, { path });
}

function clearAppData(id, packageName) {
  return post(GEELARK_PATHS.clearAppData, { id, packageName });
}

function recoverProfile(id) {
  return post(GEELARK_PATHS.recoverProfile, { id });
}

function enableAdb(ids) {
  return post(GEELARK_PATHS.enableAdb, { ids: Array.isArray(ids) ? ids : [ids] });
}

function getAdb(id) {
  return post(GEELARK_PATHS.getAdb, { id });
}

function disableAdb(ids) {
  return post(GEELARK_PATHS.disableAdb, { ids: Array.isArray(ids) ? ids : [ids] });
}

function screenshot(id) {
  return post(GEELARK_PATHS.screenshot, { id });
}

// Execute a shell command on the cloud phone (device must be running).
// Returns { code, data: { status, output } }.
function shellExecute(id, cmd) {
  return post(GEELARK_PATHS.shellExecute, { id, cmd });
}

// Backward-compatible alias. Older callers pass a command string and read
// res.data.output — both still hold via /shell/execute.
function runAdb(id, command) {
  return shellExecute(id, command);
}

function installApk(id, appIdOrPath) {
  return post(GEELARK_PATHS.installApk, { id, appIdOrPath });
}

function installApp(id, appId) {
  return post(GEELARK_PATHS.installApk, { id, appId });
}

function unInstallApp(id, packageName) {
  return post(GEELARK_PATHS.unInstallApp || '/phone/unInstallApp', { id, packageName });
}

function launchApp(id, packageName) {
  return post(GEELARK_PATHS.launchApp, { id, packageName });
}

function closeApp(id, packageName) {
  return post(GEELARK_PATHS.closeApp, { id, packageName });
}

function restart(id) {
  return post(GEELARK_PATHS.restart, { id });
}

function getInstalledAppList(id) {
  return post(GEELARK_PATHS.getInstalledAppList, { id });
}

function groupList(params = {}) {
  return post(GEELARK_PATHS.groupList, params);
}

function groupAdd(groupName, sortNum) {
  return post(GEELARK_PATHS.groupAdd, { groupName, sortNum });
}

function groupEdit(id, groupName, sortNum) {
  return post(GEELARK_PATHS.groupEdit, { id, groupName, sortNum });
}

function groupDelete(id) {
  return post(GEELARK_PATHS.groupDelete, { id });
}

function batchUpdateRemark(phoneIds, remark, remarkType) {
  return post(GEELARK_PATHS.batchUpdateRemark, { phoneIds, remark, remarkType });
}

function batchUpdateGroup(phoneIds, groupId) {
  return post(GEELARK_PATHS.batchUpdateGroup, { phoneIds, groupId });
}

function batchUpdateProxy(phoneIds, proxyPayload) {
  return post(GEELARK_PATHS.batchUpdateProxy, { phoneIds, ...proxyPayload });
}

module.exports = {
  name: 'geelark',
  paths: GEELARK_PATHS,
  listDevices,
  getDevice,
  createProfile,
  updateProfile,
  deleteProfiles,
  startDevice,
  stopDevice,
  queryStatus,
  getGps,
  running,
  suspend,
  shutdown,
  rootSwitch,
  uploadFile,
  clearUploadCache,
  clearAppData,
  recoverProfile,
  enableAdb,
  getAdb,
  disableAdb,
  screenshot,
  shellExecute,
  runAdb,
  installApk,
  installApp,
  unInstallApp,
  launchApp,
  closeApp,
  restart,
  getInstalledAppList,
  groupList,
  groupAdd,
  groupEdit,
  groupDelete,
  batchUpdateRemark,
  batchUpdateGroup,
  batchUpdateProxy
};
