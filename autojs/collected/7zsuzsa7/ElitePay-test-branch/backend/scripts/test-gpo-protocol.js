#!/usr/bin/env node
/**
 * GPO Protocol Test Script
 *
 * Tests the GPO direct API flow for a binding that has gpo_device_id set.
 * Run this to:
 *   1. Verify session management works
 *   2. Test checkCustomerStatus field names
 *   3. Inspect API responses to discover correct field names
 *
 * Usage:
 *   node backend/scripts/test-gpo-protocol.js <binding_id> <mpin> [receiver_mobile]
 *
 * Example:
 *   node backend/scripts/test-gpo-protocol.js 5 123456 09123456789
 *
 * MPIN is never logged.
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const pool = require('../src/config/db');
const gpo  = require('../src/providers/gpo/gpo-api.provider');
const { ensureSession } = require('../src/services/gpoProtocol.service');

const [,, bindingId, mpin, receiverMobile] = process.argv;

if (!bindingId || !mpin) {
  console.error('Usage: node test-gpo-protocol.js <binding_id> <mpin> [receiver_mobile]');
  process.exit(1);
}

(async () => {
  try {
    // 1. Load binding
    const [[binding]] = await pool.execute(
      `SELECT id, gpo_login_mobile, gpo_device_id, gpo_lat, gpo_lng, gpo_app_version,
              gpo_session_token, gpo_session_at
       FROM cloud_phone_bindings WHERE id=? LIMIT 1`,
      [bindingId]
    );
    if (!binding) { console.error(`Binding ${bindingId} not found`); process.exit(1); }
    if (!binding.gpo_device_id) { console.error('Binding has no gpo_device_id'); process.exit(1); }

    console.log(`Binding #${bindingId}: ${binding.gpo_login_mobile} / deviceId=${binding.gpo_device_id}`);

    // 2. Ensure session (re-login if needed)
    console.log('\n--- Step 1: Ensure session ---');
    const { token, opts } = await ensureSession(bindingId, binding.gpo_login_mobile, mpin);
    console.log('Session OK. Token prefix:', token.substring(0, 20) + '...');

    // 3. Get balance (smoke test)
    console.log('\n--- Step 2: Get balance ---');
    const balance = await gpo.getBalance(token, opts);
    console.log('Balance response:', JSON.stringify(balance, null, 2));

    // 4. Test checkCustomerStatus (if receiver mobile provided)
    if (receiverMobile) {
      console.log(`\n--- Step 3: checkCustomerStatus(${receiverMobile}) ---`);
      try {
        const status = await gpo.checkCustomerStatus(receiverMobile, token, opts);
        console.log('checkCustomerStatus response:', JSON.stringify(status, null, 2));
      } catch (err) {
        console.error('checkCustomerStatus failed:', err.message);
        if (err.body) console.error('Server response:', JSON.stringify(err.body, null, 2));
        console.log('\n>>> Check if field names need adjustment in gpo-api.provider.js <<<');
      }
    }

    // 5. Logout
    console.log('\n--- Step 4: Logout ---');
    await gpo.logout(token, opts);
    console.log('Logged out OK');

    console.log('\nTest complete.');
  } catch (err) {
    console.error('Test failed:', err.message);
    if (err.body) console.error('Server response:', JSON.stringify(err.body));
    process.exit(1);
  } finally {
    await pool.end();
  }
})();
