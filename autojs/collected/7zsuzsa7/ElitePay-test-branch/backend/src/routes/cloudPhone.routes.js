const express = require('express');
const { getProvider, getProviderInfo } = require('../providers/cloud-phone');
const sanitizeProviderResponse = require('../utils/sanitizeProviderResponse');
const adminAuth = require('../middleware/adminAuth');

const router = express.Router();
router.use(adminAuth);

function getItems(result) {
  if (Array.isArray(result)) return result;
  const d = result?.data;
  if (!d) return result?.items || result?.list || result?.records || result?.dataList || [];
  if (Array.isArray(d)) return d;
  return d.dataList || d.items || d.list || d.records || [];
}

router.use((req, res, next) => {
  const originalOk = res.ok;
  res.ok = (data = null, message = 'ok') => originalOk.call(res, sanitizeProviderResponse(data), message);
  next();
});

router.get('/provider', (req, res, next) => {
  try {
    res.ok(getProviderInfo());
  } catch (err) {
    next(err);
  }
});

router.get('/devices', async (req, res, next) => {
  try {
    const provider = getProvider();
    const data = await provider.listDevices({ page: 1, pageSize: 100 });
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/profiles', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.createProfile !== 'function') return res.fail('createProfile is not supported by current provider', 501);
    const data = await provider.createProfile(req.body || {});
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.get('/devices/:id', async (req, res, next) => {
  try {
    const provider = getProvider();
    const data = await provider.getDevice(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/profile', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.updateProfile !== 'function') return res.fail('updateProfile is not supported by current provider', 501);
    const data = await provider.updateProfile(req.params.id, req.body || {});
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/delete', async (req, res, next) => {
  try {
    const { ids = [], phoneIds = [] } = req.body || {};
    const finalIds = Array.isArray(ids) && ids.length ? ids : phoneIds;
    if (!Array.isArray(finalIds) || !finalIds.length) return res.fail('ids is required');
    const provider = getProvider();
    if (typeof provider.deleteProfiles !== 'function') return res.fail('deleteProfiles is not supported by current provider', 501);
    const data = await provider.deleteProfiles(finalIds);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/start', async (req, res, next) => {
  try {
    const provider = getProvider();
    const data = await provider.startDevice(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/stop', async (req, res, next) => {
  try {
    const provider = getProvider();
    const data = await provider.stopDevice(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/running', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.running !== 'function') return res.fail('running is not supported by current provider', 501);
    const data = await provider.running(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/suspend', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.suspend !== 'function') return res.fail('suspend is not supported by current provider', 501);
    const data = await provider.suspend(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/shutdown', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.shutdown !== 'function') return res.fail('shutdown is not supported by current provider', 501);
    const data = await provider.shutdown(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/recover', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.recoverProfile !== 'function') return res.fail('recoverProfile is not supported by current provider', 501);
    const data = await provider.recoverProfile(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/root', async (req, res, next) => {
  try {
    const { enable = false } = req.body || {};
    const provider = getProvider();
    if (typeof provider.rootSwitch !== 'function') return res.fail('rootSwitch is not supported by current provider', 501);
    const data = await provider.rootSwitch(req.params.id, enable);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/screenshot', async (req, res, next) => {
  try {
    const provider = getProvider();
    const data = await provider.screenshot(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/files/upload', async (req, res, next) => {
  try {
    const { path = '', ids = [], phoneIds = [] } = req.body || {};
    const finalIds = Array.isArray(ids) && ids.length ? ids : phoneIds;
    if (!path) return res.fail('path is required');
    const provider = getProvider();
    if (typeof provider.uploadFile !== 'function') return res.fail('uploadFile is not supported by current provider', 501);
    const data = await provider.uploadFile(path, finalIds);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/files/clear-upload-cache', async (req, res, next) => {
  try {
    const { path = '' } = req.body || {};
    if (!path) return res.fail('path is required');
    const provider = getProvider();
    if (typeof provider.clearUploadCache !== 'function') return res.fail('clearUploadCache is not supported by current provider', 501);
    const data = await provider.clearUploadCache(path);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/adb/enable', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.enableAdb !== 'function') return res.fail('enableAdb is not supported by current provider', 501);
    const data = await provider.enableAdb(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/adb/enable', async (req, res, next) => {
  try {
    const { ids = [], phoneIds = [] } = req.body || {};
    const finalIds = Array.isArray(ids) && ids.length ? ids : phoneIds;
    if (!Array.isArray(finalIds) || !finalIds.length) return res.fail('ids is required');
    const provider = getProvider();
    if (typeof provider.enableAdb !== 'function') return res.fail('enableAdb is not supported by current provider', 501);
    const data = await provider.enableAdb(finalIds);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/adb/get', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.getAdb !== 'function') return res.fail('getAdb is not supported by current provider', 501);
    const data = await provider.getAdb(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/adb/disable', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.disableAdb !== 'function') return res.fail('disableAdb is not supported by current provider', 501);
    const data = await provider.disableAdb(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/adb/disable', async (req, res, next) => {
  try {
    const { ids = [], phoneIds = [] } = req.body || {};
    const finalIds = Array.isArray(ids) && ids.length ? ids : phoneIds;
    if (!Array.isArray(finalIds) || !finalIds.length) return res.fail('ids is required');
    const provider = getProvider();
    if (typeof provider.disableAdb !== 'function') return res.fail('disableAdb is not supported by current provider', 501);
    const data = await provider.disableAdb(finalIds);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/adb', async (req, res, next) => {
  try {
    const { command = '' } = req.body || {};
    if (!command) return res.fail('command is required');
    const provider = getProvider();
    const data = await provider.runAdb(req.params.id, command);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/launch-app', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.launchApp !== 'function') return res.fail('launchApp is not supported by current provider', 501);
    const data = await provider.launchApp(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/launch', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.launchApp !== 'function') return res.fail('launchApp is not supported by current provider', 501);
    const data = await provider.launchApp(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/close-app', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.closeApp !== 'function') return res.fail('closeApp is not supported by current provider', 501);
    const data = await provider.closeApp(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/close', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.closeApp !== 'function') return res.fail('closeApp is not supported by current provider', 501);
    const data = await provider.closeApp(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/restart', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.restart !== 'function') return res.fail('restart is not supported by current provider', 501);
    const data = await provider.restart(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/installed-apps', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.getInstalledAppList !== 'function') return res.fail('getInstalledAppList is not supported by current provider', 501);
    const data = await provider.getInstalledAppList(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/installed', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.getInstalledAppList !== 'function') return res.fail('getInstalledAppList is not supported by current provider', 501);
    const data = await provider.getInstalledAppList(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/install-apk', async (req, res, next) => {
  try {
    const { appIdOrPath = '', app_id = '', appId = '', path = '', url = '', apk_url = '' } = req.body || {};
    const value = appIdOrPath || app_id || appId || path || url || apk_url;
    if (!value) return res.fail('appIdOrPath is required');
    const provider = getProvider();
    const data = await provider.installApk(req.params.id, value);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/install', async (req, res, next) => {
  try {
    const { appId = '', app_id = '', appIdOrPath = '' } = req.body || {};
    const finalAppId = appId || app_id || appIdOrPath;
    if (!finalAppId) return res.fail('appId is required');
    const provider = getProvider();
    const fn = provider.installApp || provider.installApk;
    if (typeof fn !== 'function') return res.fail('installApp is not supported by current provider', 501);
    const data = await fn(req.params.id, finalAppId);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/uninstall', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.unInstallApp !== 'function') return res.fail('unInstallApp is not supported by current provider', 501);
    const data = await provider.unInstallApp(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/apps/clear-data', async (req, res, next) => {
  try {
    const { packageName = '', package_name = '' } = req.body || {};
    const finalPackageName = packageName || package_name;
    if (!finalPackageName) return res.fail('packageName is required');
    const provider = getProvider();
    if (typeof provider.clearAppData !== 'function') return res.fail('clearAppData is not supported by current provider', 501);
    const data = await provider.clearAppData(req.params.id, finalPackageName);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.get('/groups', async (req, res, next) => {
  try {
    const provider = getProvider();
    // Try GeeLark group list API first; fall back to deriving groups from device list
    // because /phone/group/list is not supported on all GeeLark account types.
    try {
      if (typeof provider.groupList === 'function') {
        const data = await provider.groupList(req.query || {});
        return res.ok({ provider: provider.name, result: data });
      }
    } catch { /* fall through to device-list derivation */ }

    // Derive unique groups from device list
    const result = await provider.listDevices({ page: 1, pageSize: 200 });
    const items = getItems(result);
    const seen = new Map();
    for (const item of items) {
      const group = item.group || {};
      const id   = item.groupId   || item.group_id   || group.id        || group.groupId   || null;
      const name = item.groupName || item.group_name || group.groupName || group.name      || null;
      if (name && !seen.has(name)) seen.set(name, id);
    }
    const groups = [...seen.entries()].map(([name, id]) => ({ groupId: id, groupName: name }));
    res.ok({ provider: provider.name, result: { dataList: groups } });
  } catch (err) {
    next(err);
  }
});

router.post('/groups', async (req, res, next) => {
  try {
    const { groupName = '', sortNum = 0 } = req.body || {};
    if (!groupName) return res.fail('groupName is required');
    const provider = getProvider();
    if (typeof provider.groupAdd !== 'function') return res.fail('groupAdd is not supported by current provider', 501);
    const data = await provider.groupAdd(groupName, sortNum);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/groups/:id', async (req, res, next) => {
  try {
    const { groupName = '', sortNum = 0 } = req.body || {};
    if (!groupName) return res.fail('groupName is required');
    const provider = getProvider();
    if (typeof provider.groupEdit !== 'function') return res.fail('groupEdit is not supported by current provider', 501);
    const data = await provider.groupEdit(req.params.id, groupName, sortNum);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/groups/:id/delete', async (req, res, next) => {
  try {
    const provider = getProvider();
    if (typeof provider.groupDelete !== 'function') return res.fail('groupDelete is not supported by current provider', 501);
    const data = await provider.groupDelete(req.params.id);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/batch/remark', async (req, res, next) => {
  try {
    const { phoneIds = [], remark = '', remarkType = '' } = req.body || {};
    if (!Array.isArray(phoneIds) || !phoneIds.length) return res.fail('phoneIds is required');
    const provider = getProvider();
    if (typeof provider.batchUpdateRemark !== 'function') return res.fail('batchUpdateRemark is not supported by current provider', 501);
    const data = await provider.batchUpdateRemark(phoneIds, remark, remarkType);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/batch/group', async (req, res, next) => {
  try {
    const { phoneIds = [], groupId = '' } = req.body || {};
    if (!Array.isArray(phoneIds) || !phoneIds.length) return res.fail('phoneIds is required');
    if (!groupId) return res.fail('groupId is required');
    const provider = getProvider();
    if (typeof provider.batchUpdateGroup !== 'function') return res.fail('batchUpdateGroup is not supported by current provider', 501);
    const data = await provider.batchUpdateGroup(phoneIds, groupId);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

router.post('/batch/proxy', async (req, res, next) => {
  try {
    const { phoneIds = [], ...proxyPayload } = req.body || {};
    if (!Array.isArray(phoneIds) || !phoneIds.length) return res.fail('phoneIds is required');
    const provider = getProvider();
    if (typeof provider.batchUpdateProxy !== 'function') return res.fail('batchUpdateProxy is not supported by current provider', 501);
    const data = await provider.batchUpdateProxy(phoneIds, proxyPayload);
    res.ok({ provider: provider.name, result: data });
  } catch (err) {
    next(err);
  }
});

module.exports = router;
