#!/usr/bin/env node
/**
 * GPO New Device OTP Verification
 *
 * Run this AFTER initDetection returns 100098 "New device login".
 * GPO will have sent an SMS OTP to the mobile number.
 *
 * Usage:
 *   node backend/scripts/test-gpo-verify-otp.js <mobile> <otp_code> <mpin>
 *
 * Example:
 *   node backend/scripts/test-gpo-verify-otp.js 09129885321 123456 YOURPIN
 *
 * Flow:
 *   1. codeVerify(mobile, otp)   — register this deviceId with GPO
 *   2. initDetection(mobile)     — should now return OK (not 100098)
 *   3. login(mobile, mpin)       — get session token
 *   4. getBalance(token)         — verify token works
 *   5. logout(token)
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const gpo = require('../src/providers/gpo/gpo-api.provider');

const mobile = process.argv[2];
const otp    = process.argv[3];
const mpin   = process.argv[4];

if (!mobile || !otp || !mpin) {
  console.error('Usage: node test-gpo-verify-otp.js <mobile> <otp_code> <mpin>');
  process.exit(1);
}

console.log(`Target:  ${gpo.BASE_URL}`);
console.log(`Mobile:  ${mobile}`);
console.log(`OTP:     ${otp}`);
console.log(`DeviceId: ${process.env.GPO_DEVICE_ID || 'a1b2c3d4e5f60000'}`);
console.log();

(async () => {
  // ── 1. codeVerify — register new deviceId with OTP ───────────────────────
  console.log('1. CODE VERIFY (OTP)...');
  try {
    const result = await gpo.codeVerify(mobile, otp);
    console.log('   OK:', JSON.stringify(result).slice(0, 400));
  } catch (e) {
    console.error('   FAIL:', e.message);
    if (e.body) console.error('   Server:', JSON.stringify(e.body));
    process.exit(1);
  }
  console.log();

  // ── 2. initDetection — should now pass ───────────────────────────────────
  console.log('2. INIT DETECTION (should now pass)...');
  let detectionData;
  try {
    detectionData = await gpo.initDetection(mobile);
    console.log('   OK:', JSON.stringify(detectionData).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message);
    if (e.body) console.error('   Server:', JSON.stringify(e.body));
    process.exit(1);
  }
  console.log();

  // ── 3. Login ─────────────────────────────────────────────────────────────
  console.log('3. LOGIN...');
  let loginData;
  try {
    loginData = await gpo.login(mobile, mpin);
    console.log('   OK:', JSON.stringify(loginData).slice(0, 400));
  } catch (e) {
    console.error('   FAIL:', e.message);
    if (e.body) console.error('   Server:', JSON.stringify(e.body));
    process.exit(1);
  }

  const token = loginData?.authorization || loginData?.token || loginData?.accessToken;
  if (!token) {
    console.error('   No token in response:', JSON.stringify(loginData));
    process.exit(1);
  }
  console.log('   Token:', token.slice(0, 50) + '...');
  console.log();

  // ── 4. Balance ───────────────────────────────────────────────────────────
  console.log('4. BALANCE...');
  try {
    const balance = await gpo.getBalance(token);
    console.log('   OK:', JSON.stringify(balance).slice(0, 400));
  } catch (e) {
    console.error('   FAIL:', e.message);
    if (e.body) console.error('   Server:', JSON.stringify(e.body));
  }
  console.log();

  // ── 5. Logout ────────────────────────────────────────────────────────────
  console.log('5. LOGOUT...');
  try {
    await gpo.logout(token);
    console.log('   OK — full login flow verified ✓');
  } catch (e) {
    console.error('   FAIL:', e.message);
  }
})();
