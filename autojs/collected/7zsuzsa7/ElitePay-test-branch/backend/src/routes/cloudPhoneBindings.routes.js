const express = require('express');
const crypto  = require('crypto');
const pool = require('../config/db');
const { getProvider, getProviderInfo } = require('../providers/cloud-phone');
const { getGpoCredentials } = require('../utils/gpoManagementApi');
const vault = require('../services/gateway/credentialVault.service');
const adminAuth = require('../middleware/adminAuth');
const { clearSession } = require('../services/gpoProtocol.service');
const { releaseProxy } = require('../utils/proxyResolver');

// Generate a deterministic 16-char hex Android ID from a stable device identifier.
// Uses HMAC-SHA256 so the result is consistent for the same device every time.
function deriveAndroidId(cloudPhoneId) {
  const secret = process.env.ANDROID_ID_SEED || 'gpo-gateway-device-seed';
  return crypto.createHmac('sha256', secret).update(String(cloudPhoneId)).digest('hex').slice(0, 16);
}

// Convert SIM phone (+639xxxxxxxxx) to GPO mobile_no (09xxxxxxxxx)
function simToMobile(simPhone) {
  if (!simPhone) return null;
  const s = simPhone.trim().replace(/\s+/g, '');
  if (s.startsWith('+63')) return '0' + s.slice(3);
  if (/^63\d{10}$/.test(s)) return '0' + s.slice(2);
  if (s.startsWith('0')) return s;
  return '0' + s;
}

const router = express.Router();
router.use(adminAuth);

// cloud_phone_bindings device fields (joined with gpo_protocol_accounts for account info)
// gpo_session_token intentionally excluded — server-side only, never sent to frontend
const BINDING_COLS = `
  b.id, b.provider, b.cloud_phone_id, b.serial_no, b.device_name,
  b.group_id, b.group_name, b.sim_phone,
  b.proxy_host, b.proxy_port, b.proxy_username, b.country_name, b.time_zone, b.language,
  b.device_brand, b.device_model, b.os_version, b.business_type,
  b.protocol_account_id, b.dispatch_mode, b.gpo_device_id, b.gpo_lat, b.gpo_lng, b.gpo_app_version,
  b.status, b.remark,
  b.last_sync_at, b.last_online_at, b.last_heartbeat_at, b.created_at, b.updated_at,
  pa.mobile_no  AS gpo_account_mobile,
  pa.gpo_code,
  pa.gpo_session_at
`;

const toDb = (v) => v === undefined ? null : v;

function getItems(result) {
  if (Array.isArray(result)) return result;
  const d = result?.data;
  if (!d) return result?.items || result?.list || result?.records || result?.dataList || [];
  if (Array.isArray(d)) return d;
  return d.dataList || d.items || d.list || d.records || [];
}

// GeeLark group list uses a different nesting than device list
function getGroupItems(result) {
  if (Array.isArray(result)) return result;
  const d = result?.data;
  if (!d) return result?.dataList || result?.items || result?.list || [];
  if (Array.isArray(d)) return d;
  return d.dataList || d.items || d.list || d.records || [];
}

function pickProxy(item) {
  const proxy = item.proxy || {};
  const port = Number(proxy.port || proxy.proxyPort || proxy.proxyip_port || item.proxyPort);
  return {
    host: proxy.host || proxy.server || proxy.proxyHost || proxy.ip || proxy.proxyIp || proxy.proxyip || proxy.address || item.proxyHost || null,
    port: Number.isFinite(port) ? port : null,
    username: proxy.proxyUserName || proxy.username || proxy.user || proxy.proxyUser || item.proxyUserName || null
  };
}

function mapProviderItem(provider, item) {
  const equipment = item.equipmentInfo || {};
  const group = item.group || {};
  const proxy = pickProxy(item);
  const fp = item.cloudPhonesFingerPrint || item.fingerprint || {};
  return {
    provider,
    cloud_phone_id: String(item.id || item.phoneId || item.deviceId || ''),
    serial_no: item.serialNo || item.serial_no || null,
    device_name: item.serialName || item.name || item.device_name || null,
    group_id: item.groupId || item.group_id || group.id || group.groupId || null,
    group_name: item.groupName || item.group_name || group.groupName || group.name || null,
    sim_phone: equipment.phoneNumber || item.phoneNumber || null,
    proxy_host: proxy.host,
    proxy_port: proxy.port,
    proxy_username: proxy.username,
    country_name: item.countryName || item.country || item.countryCode || equipment.countryName || null,
    time_zone: fp.timeZone || item.timeZone || item.time_zone || equipment.timeZone || null,
    language: fp.localeLanguage || item.language || item.localeLanguage || equipment.language || null,
    device_brand: item.brand || equipment.deviceBrand || equipment.brand || null,
    device_model: item.model || equipment.deviceModel || equipment.model || null,
    os_version: item.osVersion || item.os_version || equipment.osVersion || null
  };
}

function bindingValues(mapped) {
  return [
    mapped.provider, mapped.cloud_phone_id, mapped.serial_no, mapped.device_name,
    mapped.group_id, mapped.group_name, mapped.sim_phone,
    mapped.proxy_host, mapped.proxy_port, mapped.proxy_username,
    mapped.country_name, mapped.time_zone, mapped.language,
    mapped.device_brand, mapped.device_model, mapped.os_version
  ].map(toDb);
}

// ── List all bindings ────────────────────────────────────────────────────────

router.get('/', async (req, res, next) => {
  try {
    const [rows] = await pool.execute(
      `SELECT ${BINDING_COLS}
       FROM cloud_phone_bindings b
       LEFT JOIN gpo_protocol_accounts pa ON pa.id = b.protocol_account_id
       WHERE LOWER(TRIM(COALESCE(b.group_name, ''))) = 'gpo'
       ORDER BY b.updated_at DESC, b.id DESC`
    );
    res.ok({ list: rows });
  } catch (err) { next(err); }
});

// ── Agent credential endpoint ─────────────────────────────────────────────────
// Called by mobile agent. Returns login_mobile_no and MPIN fetched from
// GPO Management internal API. MPIN is NEVER logged here.

router.get('/by-device-code/:device_code', async (req, res, next) => {
  try {
    const deviceCode = String(req.params.device_code).trim();

    const [[row]] = await pool.execute(
      `SELECT b.cloud_phone_id, pa.gpo_code
       FROM cloud_phone_bindings b
       LEFT JOIN gpo_protocol_accounts pa ON pa.id = b.protocol_account_id
       WHERE b.status='active' AND (b.cloud_phone_id=? OR b.serial_no=?)
       ORDER BY b.id ASC LIMIT 1`,
      [deviceCode, deviceCode]
    );

    // If no binding or no gpo_code on linked account, use device_code directly as gpo_code.
    const gpoCode = row?.gpo_code || deviceCode;

    let login_mobile_no = null;
    let mpin = null;
    let has_mpin = false;

    const creds = await getGpoCredentials(gpoCode);
    if (creds) {
      login_mobile_no = creds.login_mobile_no || null;
      mpin = creds.mpin || null;      // only returned to agent — never log
      has_mpin = !!mpin;
    }

    if (!login_mobile_no) return res.fail('GPO account not found for device', 404);

    res.ok({
      cloud_phone_id: row?.cloud_phone_id || deviceCode,
      login_mobile_no,
      has_mpin,
      mpin          // agent use only
    });
  } catch (err) { next(err); }
});

// ── List available GeeLark groups (debug) ────────────────────────────────────
// groupList API not supported on all accounts — derive groups from listDevices instead

router.get('/geelark-groups', async (req, res, next) => {
  try {
    const provider = getProvider();
    const result = await provider.listDevices({ page: 1, pageSize: 100 });
    const items = getItems(result);
    const seen = new Map();
    for (const item of items) {
      const group = item.group || {};
      const id   = item.groupId   || item.group_id   || group.id        || group.groupId   || null;
      const name = item.groupName || item.group_name || group.groupName || group.name      || null;
      if (name && !seen.has(name)) seen.set(name, id);
    }
    res.ok({ groups: [...seen.entries()].map(([name, id]) => ({ id, name })) });
  } catch (err) { next(err); }
});

// ── Installed apps (debug) ────────────────────────────────────────────────────

router.get('/:id/installed-apps', async (req, res, next) => {
  try {
    const [[row]] = await pool.execute(
      `SELECT cloud_phone_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`, [req.params.id]
    );
    if (!row) return res.fail('binding not found', 404);
    const provider = getProvider();
    const result = await provider.getInstalledAppList(row.cloud_phone_id);
    res.ok({ cloud_phone_id: row.cloud_phone_id, apps: result });
  } catch (err) { next(err); }
});

// ── Single binding ────────────────────────────────────────────────────────────

router.get('/:id', async (req, res, next) => {
  try {
    const [[row]] = await pool.execute(
      `SELECT ${BINDING_COLS} FROM cloud_phone_bindings WHERE id=? LIMIT 1`, [req.params.id]
    );
    if (!row) return res.fail('binding not found', 404);
    res.ok({ binding: row });
  } catch (err) { next(err); }
});

// ── Sync from cloud phone provider ───────────────────────────────────────────
// Only syncs devices in the GeeLark "GPO" group.
// After sync, auto-enriches gpo_region from GPO Management for linked accounts.

router.post('/sync-from-provider', async (req, res, next) => {
  const conn = await pool.getConnection();
  try {
    const provider = getProvider();
    const info = getProviderInfo();

    // Fetch all devices from GeeLark (paginate), then filter by group name locally.
    // groupList API is not supported on all accounts, so we avoid calling it.
    const allItems = [];
    let page = 1;
    const pageSize = 100;
    while (true) {
      const result = await provider.listDevices({ page, pageSize });
      const items = getItems(result);
      allItems.push(...items);
      if (items.length < pageSize) break;
      page++;
    }

    // Keep only devices whose groupName is "GPO" (case-insensitive)
    const gpoItems = allItems.filter(item => {
      const group = item.group || {};
      const name = item.groupName || item.group_name || group.groupName || group.name || '';
      return name.trim().toLowerCase() === 'gpo';
    });

    if (gpoItems.length === 0) {
      const allNames = [...new Set(allItems.map(item => {
        const group = item.group || {};
        return item.groupName || item.group_name || group.groupName || group.name || '(none)';
      }))].join(', ');
      return res.fail(`No devices found in group "GPO". Groups seen: ${allNames || '(none)'}`, 404);
    }

    let synced = 0;
    await conn.beginTransaction();
    for (const item of gpoItems) {
      const mapped = mapProviderItem(info.provider, item);
      if (!mapped.cloud_phone_id) continue;
      await conn.execute(
        `INSERT INTO cloud_phone_bindings
         (provider, cloud_phone_id, serial_no, device_name, group_id, group_name, sim_phone,
          proxy_host, proxy_port, proxy_username, country_name, time_zone, language,
          device_brand, device_model, os_version, last_sync_at, updated_at)
         VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), NOW())
         ON DUPLICATE KEY UPDATE
          serial_no=VALUES(serial_no), device_name=VALUES(device_name),
          group_id=VALUES(group_id), group_name=VALUES(group_name), sim_phone=VALUES(sim_phone),
          proxy_host=VALUES(proxy_host), proxy_port=VALUES(proxy_port), proxy_username=VALUES(proxy_username),
          country_name=VALUES(country_name), time_zone=VALUES(time_zone), language=VALUES(language),
          device_brand=VALUES(device_brand), device_model=VALUES(device_model), os_version=VALUES(os_version),
          last_sync_at=NOW(), updated_at=NOW()`,
        bindingValues(mapped)
      );
      synced++;
    }
    await conn.commit();

    res.ok({ synced, total: gpoItems.length, fetched: allItems.length, provider: info.provider });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    next(err);
  } finally {
    conn.release();
  }
});

// ── Create binding ────────────────────────────────────────────────────────────

router.post('/', async (req, res, next) => {
  try {
    const b = req.body || {};
    await pool.execute(
      `INSERT INTO cloud_phone_bindings
       (provider, cloud_phone_id, serial_no, device_name, business_type, protocol_account_id, status, remark)
       VALUES (?, ?, ?, ?, ?, ?, ?, ?)`,
      [
        b.provider || 'geelark', b.cloud_phone_id, b.serial_no || null, b.device_name || null,
        b.business_type || 'gpo', b.protocol_account_id || null,
        b.status || 'active', b.remark || null
      ]
    );
    res.ok(null, 'created');
  } catch (err) { next(err); }
});

// ── Toggle status ─────────────────────────────────────────────────────────────

router.post('/:id/status', async (req, res, next) => {
  try {
    const { status } = req.body || {};
    if (!['active', 'disabled', 'maintenance', 'error'].includes(status)) return res.fail('invalid status');
    await pool.execute(
      `UPDATE cloud_phone_bindings SET status=?, updated_at=NOW() WHERE id=?`, [status, req.params.id]
    );
    res.ok(null, 'updated');
  } catch (err) { next(err); }
});

// ── Sync device params from Geelark ──────────────────────────────────────────
// Reads device fingerprint (androidId, lat, lng) and GPO app version from
// GeeLark, then writes them to cloud_phone_bindings.
//
// GeeLark API response structure varies — raw_detail is always returned so the
// admin can inspect the actual keys and report the correct path if extraction fails.

const GPO_PACKAGE = 'com.vj.gcashperaoutlet';

function extractFingerprint(detail) {
  // detail may be: { data: { ... } }  (getDevice response)
  //              or the item directly  (list item already unwrapped)
  //              or { code, data: { dataList: [...] } }  (raw list response)
  let item = detail;
  if (item?.data && typeof item.data === 'object' && !Array.isArray(item.data)) {
    // Unwrap getDevice-style wrapper; but if data has dataList it's a list response
    const inner = item.data;
    const list = inner.dataList || inner.list || inner.items || inner.records;
    item = list ? inner : inner;
  }

  // Try all known fingerprint field paths across GeeLark API versions
  const fp =
    item?.cloudPhonesFingerPrint ||
    item?.fingerPrint            ||
    item?.fingerprint            ||
    item?.envConfig?.fingerprint ||
    item?.profile?.fingerprint   ||
    {};

  const eq = (typeof item?.equipmentInfo === 'object' && item.equipmentInfo) ? item.equipmentInfo : {};

  const androidId =
    fp.androidId           || fp.android_id      ||
    item?.androidId        || item?.android_id   ||
    item?.envConfig?.androidId                   ||
    item?.profile?.androidId                     ||
    eq.androidId           || eq.android_id      ||
    null;

  const rawLat = fp.latitude  ?? fp.lat  ?? item?.latitude  ?? item?.lat  ?? eq.latitude  ?? eq.lat  ?? null;
  const rawLng = fp.longitude ?? fp.long ?? fp.lng ?? item?.longitude ?? item?.long ?? item?.lng ?? eq.longitude ?? eq.long ?? eq.lng ?? null;

  const lat = rawLat  != null ? String(rawLat)  : null;
  const lng = rawLng  != null ? String(rawLng)  : null;

  return { androidId, lat, lng, _item: item };
}

router.post('/:id/sync-device-params', async (req, res, next) => {
  try {
    const [[binding]] = await pool.execute(
      `SELECT id, cloud_phone_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);

    const provider = getProvider();

    // /phone/detail may not be available on all accounts — fall back to /phone/list
    // filtered by ID, which is always available and also returns fingerprint data.
    let detail;
    try {
      detail = await provider.getDevice(binding.cloud_phone_id);
    } catch (e) {
      if (/not found|404|api not found/i.test(e.message)) {
        try {
          const listResult = await provider.listDevices({ page: 1, pageSize: 100, ids: [binding.cloud_phone_id] });
          const items = getItems(listResult);
          const found = items.find(it => String(it.id || it.phoneId || it.deviceId || '') === String(binding.cloud_phone_id));
          if (!found) return res.fail(`Device ${binding.cloud_phone_id} not found in GeeLark list`);
          detail = found;
        } catch (e2) {
          return res.fail(`GeeLark API error: ${e2.message}`);
        }
      } else {
        return res.fail(`GeeLark API error: ${e.message}`);
      }
    }

    let { androidId, lat, lng, _item } = extractFingerprint(detail);
    const eq = (typeof _item?.equipmentInfo === 'object' && _item.equipmentInfo) ? _item.equipmentInfo : {};
    const proxy = pickProxy(_item || {});

    // Extract all available metadata fields from GeeLark equipmentInfo
    const metaFields = {
      sim_phone:    eq.phoneNumber  || null,
      country_name: eq.countryName  || null,
      time_zone:    eq.timeZone     || null,
      device_brand: eq.deviceBrand  || null,
      device_model: eq.deviceModel  || null,
      os_version:   eq.osVersion    || null,
      language:     eq.language     || null,
    };
    if (proxy.host) {
      metaFields.proxy_host     = proxy.host;
      metaFields.proxy_port     = proxy.port;
      metaFields.proxy_username = proxy.username;
    }

    // IMEI from equipmentInfo — may serve as device identifier if Android ID unavailable
    const imei = eq.imei || null;

    // If list API didn't return fingerprint data, fall back to ADB commands.
    // ADB requires the device to be running; errors are non-fatal.
    if (!androidId) {
      try {
        const adbResult = await provider.runAdb(binding.cloud_phone_id, 'settings get secure android_id');
        const raw = adbResult?.data?.output || adbResult?.output || adbResult?.result || '';
        const id = String(raw).trim();
        if (id && id !== 'null' && /^[0-9a-f]{8,}$/i.test(id)) androidId = id;
      } catch { /* device may be offline — non-fatal */ }
    }

    // GPS: read the cloud phone's actual assigned location from GeeLark.
    // (The mock_location secure settings are empty on these devices.)
    if ((!lat || !lng) && typeof provider.getGps === 'function') {
      try {
        const gps = await provider.getGps(binding.cloud_phone_id);
        const row = ((gps?.data ?? gps)?.list || []).find(
          x => String(x.id) === String(binding.cloud_phone_id)
        );
        if (row && row.latitude != null && row.longitude != null) {
          lat = String(row.latitude);
          lng = String(row.longitude);
        }
      } catch { /* non-fatal — falls back to defaults below */ }
    }

    // Fetch installed app list to get GPO app version
    let appVersion = null;
    try {
      const appList = await provider.getInstalledAppList(binding.cloud_phone_id);
      const apps = appList?.data ?? appList ?? [];
      const rawApps = Array.isArray(apps) ? apps : [];
      const gpoApp = rawApps.find(
        a => (a.packageName || a.package_name || a.packageId || '') === GPO_PACKAGE
      );
      if (gpoApp) {
        appVersion = String(gpoApp.versionName || gpoApp.version || gpoApp.versionCode || '') || null;
      }
    } catch { /* non-fatal — app list is optional */ }

    // ADB fallback for app version if installed app list failed
    if (!appVersion) {
      try {
        const adbVer = await provider.runAdb(binding.cloud_phone_id,
          `dumpsys package ${GPO_PACKAGE} | grep versionName`);
        const raw = String(adbVer?.data?.output || adbVer?.output || '').trim();
        const match = raw.match(/versionName=([^\s]+)/);
        if (match) appVersion = match[1];
      } catch { /* non-fatal */ }
    }

    // Default fallbacks: use known GPO app version and Manila-area GPS for PH devices
    const countryHint = (metaFields.country_name || eq.countryName || '').toLowerCase();
    if (!appVersion) appVersion = process.env.GPO_APP_VERSION || '1.0.7';
    if (!lat && (countryHint.includes('philippine') || countryHint.includes('ph'))) lat = '14.5995';
    if (!lng && (countryHint.includes('philippine') || countryHint.includes('ph'))) lng = '120.9842';

    // Build UPDATE — always write metadata fields that have values; only write
    // GPO protocol fields (gpo_device_id / lat / lng / app_version) if we got them.
    const sets   = ['updated_at=NOW()', 'last_sync_at=NOW()'];
    const params = [];

    for (const [col, val] of Object.entries(metaFields)) {
      if (val != null) { sets.push(`${col}=?`); params.push(val); }
    }
    if (androidId)  { sets.push('gpo_device_id=?');   params.push(androidId); }
    if (lat)        { sets.push('gpo_lat=?');          params.push(lat); }
    if (lng)        { sets.push('gpo_lng=?');          params.push(lng); }
    if (appVersion) { sets.push('gpo_app_version=?');  params.push(appVersion); }

    params.push(binding.id);
    await pool.execute(`UPDATE cloud_phone_bindings SET ${sets.join(', ')} WHERE id=?`, params);

    res.ok({
      synced: {
        gpo_device_id:   androidId  || null,
        gpo_lat:         lat        || null,
        gpo_lng:         lng        || null,
        gpo_app_version: appVersion || null,
        imei:            imei       || null,   // for reference; not stored as gpo_device_id
        ...metaFields,
      },
      raw_detail_keys:    _item ? Object.keys(_item) : [],
      raw_equipment_info: eq,
      raw_proxy:          _item?.proxy || null,
      raw_detail:         _item || null,
    });
  } catch (err) { next(err); }
});

// ── Fetch Android ID via ADB ─────────────────────────────────────────────────
// Requires the GeeLark device to be running. Returns the android_id and
// optionally writes it to gpo_device_id if save=true in the request body.

router.post('/:id/fetch-android-id', async (req, res, next) => {
  try {
    const [[binding]] = await pool.execute(
      `SELECT id, cloud_phone_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);

    const provider = getProvider();
    let androidId = null;
    let source = null;
    const adbAddress = null;

    // Ensure the cloud phone is running, then read the real android_id
    // (Settings.Secure.android_id — the value GPO actually binds to) via
    // GeeLark /shell/execute. Start the device if it isn't running.
    let phoneStarted = false;
    try {
      const stRes = await provider.queryStatus([binding.cloud_phone_id]);
      const sd = (stRes?.data ?? stRes)?.successDetails || [];
      let status = Number(sd.find(x => String(x.id) === String(binding.cloud_phone_id))?.status);

      if (status !== 0 && status !== 3) {
        await provider.startDevice(binding.cloud_phone_id);
        phoneStarted = true;
        for (let i = 0; i < 15 && status !== 0; i++) {   // up to ~30s
          await new Promise(r => setTimeout(r, 2000));
          const s2 = await provider.queryStatus([binding.cloud_phone_id]);
          const sd2 = (s2?.data ?? s2)?.successDetails || [];
          status = Number(sd2.find(x => String(x.id) === String(binding.cloud_phone_id))?.status);
        }
      }

      if (status === 0) {
        const out = await provider.shellExecute(binding.cloud_phone_id, 'settings get secure android_id');
        const raw = String(out?.data?.output ?? out?.output ?? '').trim();
        if (raw && raw !== 'null' && /^[0-9a-f]{8,}$/i.test(raw)) {
          androidId = raw;
          source = 'shell/execute';
        }
      }
    } catch { /* fall through to the error below */ }

    // If still no ID, return error — do NOT write a fake derived ID.
    // A fake ID will make initDetection return 100098 without sending SMS.
    if (!androidId) {
      return res.fail(
        'Could not read android_id via GeeLark /shell/execute. ' +
        (phoneStarted
          ? 'The device was started but did not return a value in time — retry shortly.'
          : 'Ensure the cloud phone is running and supports shell commands.'),
        422
      );
    }

    if (req.body?.save) {
      await pool.execute(
        `UPDATE cloud_phone_bindings SET gpo_device_id=?, updated_at=NOW() WHERE id=?`,
        [androidId, binding.id]
      );
    }

    res.ok({ android_id: androidId, source, adb_address: adbAddress, saved: !!req.body?.save });
  } catch (err) { next(err); }
});

// ── Return raw GeeLark API data for this device (diagnostic) ─────────────────
router.post('/:id/raw-geelark-data', async (req, res, next) => {
  try {
    const [[binding]] = await pool.execute(
      `SELECT id, cloud_phone_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);
    const provider = getProvider();
    const raw = {};

    // Try /phone/detail
    try { raw.detail = await provider.getDevice(binding.cloud_phone_id); } catch (e) { raw.detail_error = e.message; }

    // Try /phone/list filtered by this ID
    try {
      const listResp = await provider.listDevices({ ids: [binding.cloud_phone_id], page: 1, pageSize: 1 });
      raw.list = listResp;
    } catch (e) { raw.list_error = e.message; }

    // Try /phone/list with serialNo search
    try {
      const listResp2 = await provider.listDevices({ id: binding.cloud_phone_id, page: 1, pageSize: 1 });
      raw.list2 = listResp2;
    } catch (e) { raw.list2_error = e.message; }

    res.ok({ cloud_phone_id: binding.cloud_phone_id, raw });
  } catch (err) { next(err); }
});

// ── Read GPO app's stored device fingerprint via ADB ─────────────────────────
// Reads SharedPreferences and mmkv files from the GPO app's sandbox to find
// the actual deviceId the app uses (may differ from Android ID in some cases).
router.post('/:id/fetch-gpo-app-id', async (req, res, next) => {
  try {
    const [[binding]] = await pool.execute(
      `SELECT id, cloud_phone_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);

    const provider = getProvider();
    const PKG = 'com.vj.gcashperaoutlet';
    const results = {};

    try {
      // shell/execute needs the device running.
      const stRes = await provider.queryStatus([binding.cloud_phone_id]);
      const sd = (stRes?.data ?? stRes)?.successDetails || [];
      const status = Number(sd.find(x => String(x.id) === String(binding.cloud_phone_id))?.status);
      if (status !== 0) return res.fail('Cloud phone is not running — start it and retry');

      const adbShell = async (cmd) => {
        const out = await provider.shellExecute(binding.cloud_phone_id, cmd);
        return String(out?.data?.output ?? out?.output ?? '').trim();
      };

      // Android ID (baseline)
      results.android_id = await adbShell('settings get secure android_id');

      // List SharedPreferences files
      const prefsList = await adbShell(`run-as ${PKG} ls /data/data/${PKG}/shared_prefs/ 2>/dev/null`);
      results.prefs_files = prefsList;

      // Read each prefs file (limit to first 5)
      const prefsFiles = prefsList.split('\n').filter(f => f.endsWith('.xml')).slice(0, 5);
      results.prefs = {};
      for (const f of prefsFiles) {
        results.prefs[f] = await adbShell(`run-as ${PKG} cat "/data/data/${PKG}/shared_prefs/${f}" 2>/dev/null`);
      }

      // Also try MMKV (some apps use this instead of SharedPreferences)
      const mmkvDir = await adbShell(`run-as ${PKG} ls /data/data/${PKG}/files/mmkv/ 2>/dev/null`);
      if (mmkvDir && !mmkvDir.includes('No such file')) {
        results.mmkv_files = mmkvDir;
      }

    } catch (e) {
      return res.fail('ADB read failed: ' + e.message);
    }

    res.ok(results);
  } catch (err) { next(err); }
});

// ── Generate / link protocol account from SIM phone ──────────────────────────
// Converts sim_phone (+63...) to mobile_no (09...), finds or creates a
// gpo_protocol_accounts row, links the binding, then syncs from GPO Management
// if the account already has a gpo_code set.

router.post('/:id/generate-protocol-account', async (req, res, next) => {
  try {
    const [[binding]] = await pool.execute(
      `SELECT id, sim_phone, gpo_device_id, protocol_account_id
       FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);
    if (!binding.sim_phone) return res.fail('No SIM phone on this device — sync device info first');

    const mobile_no = simToMobile(binding.sim_phone);
    if (!mobile_no) return res.fail('Cannot derive mobile_no from SIM: ' + binding.sim_phone);

    // Find existing or create new protocol account
    const [[existing]] = await pool.execute(
      `SELECT id, gpo_code, gpo_region FROM gpo_protocol_accounts
       WHERE mobile_no=? AND channel='gpo' LIMIT 1`,
      [mobile_no]
    );

    let accountId;
    let created = false;
    let autoProxy = null;
    if (existing) {
      accountId = existing.id;
    } else {
      // Auto-assign an unused active proxy (no existing protocol account linked to it)
      const [[freeProxy]] = await pool.execute(
        `SELECT id FROM ip_proxies
         WHERE status='active'
           AND NOT EXISTS (SELECT 1 FROM gpo_protocol_accounts a WHERE a.proxy_id = ip_proxies.id)
         ORDER BY id ASC LIMIT 1`
      );

      const [result] = await pool.execute(
        `INSERT INTO gpo_protocol_accounts (mobile_no, account_name, channel, status, proxy_id, created_at, updated_at)
         VALUES (?, ?, 'gpo', 'active', ?, NOW(), NOW())`,
        [mobile_no, mobile_no, freeProxy?.id || null]
      );
      accountId = result.insertId;
      created = true;
      if (freeProxy) autoProxy = freeProxy.id;
    }

    // Link binding to this protocol account
    await pool.execute(
      `UPDATE cloud_phone_bindings SET protocol_account_id=?, updated_at=NOW() WHERE id=?`,
      [accountId, binding.id]
    );

    // Try GPO Management sync if gpo_code is already set on the account
    let gpoSync = null;
    const gpoCode = existing?.gpo_code;
    if (gpoCode) {
      const creds = await getGpoCredentials(gpoCode).catch(() => null);
      if (creds) {
        const sets = ['updated_at=NOW()'];
        const params = [];
        if (creds.region) { sets.push('gpo_region=?'); params.push(creds.region); }
        if (creds.mpin) {
          const enc = vault.encrypt({ mpin: creds.mpin });
          sets.push('mpin_enc=?', 'mpin_iv=?', 'mpin_tag=?');
          params.push(enc.enc, enc.iv, enc.tag);
        }
        if (sets.length > 1) {
          params.push(accountId);
          await pool.execute(
            `UPDATE gpo_protocol_accounts SET ${sets.join(',')} WHERE id=?`, params
          );
        }
        gpoSync = { region: creds.region || null, has_mpin: !!creds.mpin };
      }
    }

    const [[account]] = await pool.execute(
      `SELECT id, mobile_no, channel, gpo_code, gpo_region, status
       FROM gpo_protocol_accounts WHERE id=?`,
      [accountId]
    );

    res.ok({ created, mobile_no, account, gpo_sync: gpoSync, auto_proxy_id: autoProxy });
  } catch (err) { next(err); }
});

// ── Toggle dispatch mode ──────────────────────────────────────────────────────

router.post('/:id/dispatch-mode', async (req, res, next) => {
  try {
    const { mode } = req.body;
    if (mode === 'cloud_phone') return res.fail('云手机模式已被停用，仅支持协议模式接单');
    if (mode !== 'protocol') return res.fail('mode must be protocol');

    const [[bind]] = await pool.execute(
      `SELECT protocol_account_id FROM cloud_phone_bindings WHERE id=?`, [req.params.id]
    );
    if (!bind) return res.fail('Binding not found');
    const paId = bind.protocol_account_id;

    // 协议模式必须有关联的协议账号，否则 worker 派不到单。
    if (mode === 'protocol' && !paId) {
      return res.fail('该绑定未关联协议账号，无法切换到协议模式');
    }

    await pool.execute(
      `UPDATE cloud_phone_bindings SET dispatch_mode=?, updated_at=NOW() WHERE id=?`,
      [mode, req.params.id]
    );

    // ── Linkage with the protocol account ──────────────────────────────────────
    let logout = null; // null | 'now' | 'deferred'
    if (paId) {
      if (mode === 'protocol') {
        // Switching back to 协议 re-enables the account and cancels any pending logout.
        await pool.execute(
          `UPDATE gpo_protocol_accounts SET status='active', logout_pending=0, updated_at=NOW() WHERE id=?`,
          [paId]
        );
      } else { // cloud_phone
        // Disable the account (stops 接单) and log it out — but finish any in-flight task first.
        await pool.execute(
          `UPDATE gpo_protocol_accounts SET status='inactive', updated_at=NOW() WHERE id=?`,
          [paId]
        );
        const [[{ running }]] = await pool.execute(
          `SELECT COUNT(*) AS running FROM gateway_payout_tasks
            WHERE protocol_account_id=? AND status='running'`,
          [paId]
        );
        if (running > 0) {
          await pool.execute(`UPDATE gpo_protocol_accounts SET logout_pending=1 WHERE id=?`, [paId]);
          logout = 'deferred';
        } else {
          await clearSession(paId).catch(() => {});
          await releaseProxy(paId).catch(() => {}); // going offline — return the uniform
          logout = 'now';
        }
      }
    }

    res.ok({ dispatch_mode: mode, logout });
  } catch (err) { next(err); }
});

// ── Clear GPO session cache ───────────────────────────────────────────────────
// Forces re-login on next protocol operation. Safe to call anytime.

router.post('/:id/gpo-session/clear', async (req, res, next) => {
  try {
    // Session lives on the linked gpo_protocol_accounts row
    const [[binding]] = await pool.execute(
      `SELECT protocol_account_id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding?.protocol_account_id) return res.fail('No protocol account linked to this binding');
    await pool.execute(
      `UPDATE gpo_protocol_accounts SET gpo_session_token=NULL, gpo_session_at=NULL, updated_at=NOW() WHERE id=?`,
      [binding.protocol_account_id]
    );
    res.ok(null, 'session cleared');
  } catch (err) { next(err); }
});

// ── Delete binding ────────────────────────────────────────────────────────────

router.post('/:id/delete', async (req, res, next) => {
  try {
    await pool.execute(`DELETE FROM cloud_phone_bindings WHERE id=?`, [req.params.id]);
    res.ok(null, 'deleted');
  } catch (err) { next(err); }
});

// ── Update binding ────────────────────────────────────────────────────────────

router.post('/:id', async (req, res, next) => {
  try {
    const b = req.body || {};
    await pool.execute(
      `UPDATE cloud_phone_bindings
       SET device_name=?, business_type=?, protocol_account_id=?, dispatch_mode=?, group_id=?,
           gpo_device_id=?, gpo_lat=?, gpo_lng=?, gpo_app_version=?,
           status=?, remark=?, updated_at=NOW()
       WHERE id=?`,
      [
        b.device_name || null, b.business_type || 'gpo',
        b.protocol_account_id || null,
        'protocol',
        b.group_id || null,
        b.gpo_device_id || null, b.gpo_lat || null, b.gpo_lng || null, b.gpo_app_version || null,
        b.status || 'active', b.remark || null,
        req.params.id
      ]
    );
    res.ok(null, 'updated');
  } catch (err) { next(err); }
});

// ── Device self-registration (called by the GPO Agent Android app) ───────────
// The app POSTs its own device info on startup so the backend can populate
// gpo_device_id without needing ADB.  Uses a pre-shared registration token
// (DEVICE_REGISTER_SECRET env var) instead of admin-session auth so the Android
// app doesn't need a login session.
//
// POST /cloud-phone-bindings/:id/register-device
// Headers: X-Register-Token: <DEVICE_REGISTER_SECRET>
// Body: { android_id, lat?, lng?, app_version?, device_model?, os_version?, imei? }

router.post('/:id/register-device', async (req, res, next) => {
  try {
    const secret = process.env.DEVICE_REGISTER_SECRET || '';
    if (!secret) return res.fail('DEVICE_REGISTER_SECRET not configured on server', 500);

    const token = req.headers['x-register-token'] || req.body?.register_token || '';
    if (!token || token !== secret) return res.fail('Invalid registration token', 401);

    const [[binding]] = await pool.execute(
      `SELECT id FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    if (!binding) return res.fail('Binding not found', 404);

    const { android_id, lat, lng, app_version, device_model, os_version, imei } = req.body || {};
    if (!android_id || !/^[0-9a-f]{8,32}$/i.test(String(android_id).trim())) {
      return res.fail('Invalid android_id', 400);
    }

    const sets = ['gpo_device_id=?', 'updated_at=NOW()'];
    const params = [String(android_id).trim()];

    if (lat)           { sets.push('gpo_lat=?');          params.push(String(lat)); }
    if (lng)           { sets.push('gpo_lng=?');          params.push(String(lng)); }
    if (app_version)   { sets.push('gpo_app_version=?');  params.push(String(app_version)); }
    if (device_model)  { sets.push('device_model=?');     params.push(String(device_model)); }
    if (os_version)    { sets.push('os_version=?');       params.push(String(os_version)); }

    params.push(binding.id);
    await pool.execute(
      `UPDATE cloud_phone_bindings SET ${sets.join(', ')} WHERE id=?`,
      params
    );

    res.ok({ saved: true, android_id: String(android_id).trim() });
  } catch (err) { next(err); }
});

module.exports = router;
