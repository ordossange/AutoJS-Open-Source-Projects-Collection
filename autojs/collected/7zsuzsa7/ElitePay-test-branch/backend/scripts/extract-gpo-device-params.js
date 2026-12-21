#!/usr/bin/env node
/**
 * GPO Device Params Extractor
 *
 * After a GPO account completes onboarding on GeeLark (videos, exam, MPIN set),
 * run this script to capture the device params from a live API call and store
 * them in cloud_phone_bindings. This is a one-time step per account.
 *
 * Usage:
 *   node backend/scripts/extract-gpo-device-params.js <binding_id> <mobile> <mpin>
 *
 * What it does:
 *   1. Calls initDetection + login using the binding's existing gpo_device_id (if any)
 *      OR using the GeeLark phone's captured deviceId from env/argument
 *   2. On success, verifies the params work and updates cloud_phone_bindings
 *
 * For first-time extraction (no gpo_device_id yet):
 *   GPO_DEVICE_ID=03d88e4401691c1f node backend/scripts/extract-gpo-device-params.js \
 *     <binding_id> <mobile> <mpin>
 *
 *   Get the deviceId from the GeeLark phone's Frida capture ([REQ] HDR: deviceId = ...)
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const pool = require('../src/config/db');
const gpo  = require('../src/providers/gpo/gpo-api.provider');

const [,, bindingId, mobile, mpin] = process.argv;

if (!bindingId || !mobile || !mpin) {
  console.error('Usage: node extract-gpo-device-params.js <binding_id> <mobile> <mpin>');
  console.error('  Set GPO_DEVICE_ID env var to specify the deviceId to register/verify');
  process.exit(1);
}

const deviceId   = process.env.GPO_DEVICE_ID;
const lat        = process.env.GPO_LAT        || '0.0';
const lng        = process.env.GPO_LNG        || '0.0';
const appVersion = process.env.GPO_APP_VERSION || '1.0.5';

if (!deviceId) {
  console.error('Error: GPO_DEVICE_ID env var is required.');
  console.error('  Get it from Frida capture: [REQ] HDR: deviceId = <value>');
  process.exit(1);
}

console.log(`Binding ID : ${bindingId}`);
console.log(`Mobile     : ${mobile}`);
console.log(`Device ID  : ${deviceId}`);
console.log(`Lat / Lng  : ${lat} / ${lng}`);
console.log(`App version: ${appVersion}`);
console.log();

(async () => {
  try {
    // Step 1: verify params work against live API
    console.log('1. initDetection...');
    const detection = await gpo.initDetection(mobile);
    console.log('   OK:', JSON.stringify(detection).slice(0, 120));

    console.log('2. login...');
    const loginData = await gpo.login(mobile, mpin);
    const token = loginData?.authorization;
    if (!token) throw new Error('Login succeeded but no token returned: ' + JSON.stringify(loginData));
    console.log('   OK — token obtained');

    console.log('3. getBalance (smoke test)...');
    const balance = await gpo.getBalance(token);
    console.log('   OK:', JSON.stringify(balance).slice(0, 120));

    console.log('4. logout...');
    await gpo.logout(token);
    console.log('   OK');
    console.log();

    // Step 2: persist to DB
    console.log(`Saving params to cloud_phone_bindings id=${bindingId}...`);
    const [result] = await pool.execute(
      `UPDATE cloud_phone_bindings
       SET gpo_device_id=?, gpo_lat=?, gpo_lng=?, gpo_app_version=?, updated_at=NOW()
       WHERE id=?`,
      [deviceId, lat, lng, appVersion, bindingId]
    );

    if (result.affectedRows === 0) {
      console.error(`No binding found with id=${bindingId}`);
      process.exit(1);
    }

    console.log('Done. Binding updated:');
    console.log(`  gpo_device_id   = ${deviceId}`);
    console.log(`  gpo_lat         = ${lat}`);
    console.log(`  gpo_lng         = ${lng}`);
    console.log(`  gpo_app_version = ${appVersion}`);
    console.log();
    console.log('This binding is now ready for GPO Direct API mode.');
  } catch (err) {
    console.error('Failed:', err.message);
    if (err.body) console.error('Server response:', JSON.stringify(err.body).slice(0, 300));
    process.exit(1);
  } finally {
    await pool.end();
  }
})();
