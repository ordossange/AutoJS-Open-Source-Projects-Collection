#!/usr/bin/env node
/**
 * End-to-end test for GPO direct-API protocol client.
 *
 * Usage:
 *   node backend/scripts/test-gpo-api.js <mobile> <mpin>
 *
 * Flow: initDetection → login (with temp token) → getBalance → getOrders → logout
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const gpo = require('../src/providers/gpo/gpo-api.provider');
const { computeSignature, PLACEHOLDER, MODULUS_PREFIX } = require('../src/providers/gpo/gpo-signature');

const mobile = process.argv[2] || process.env.GPO_TEST_MOBILE;
const mpin   = process.argv[3] || process.env.GPO_TEST_MPIN;

if (!mobile || !mpin) {
  console.error('Usage: node test-gpo-api.js <mobile> <mpin>');
  process.exit(1);
}

console.log(`Config: modulus_prefix="${MODULUS_PREFIX}"  placeholder="${PLACEHOLDER}"`);
console.log(`Target: ${gpo.BASE_URL}`);
console.log();

// Spot-check: verify the init/detection signature matches the live capture
// Captured: URL=https://mobapigw.ecpayretailstores.com/vj-member/rfd/init/detection
//           Body={"mobileNo":"09618025801"}
//           Sig=WFN5K1VFaG1udWt6a0M2ZHNITytGTWUzb0VJK3hqM3oyV2prVmx3SENYNURDOUR3UkE5bVZ3PT0=
const VERIFY_URL  = 'https://mobapigw.ecpayretailstores.com/vj-member/rfd/init/detection';
const VERIFY_BODY = '{"mobileNo":"09618025801"}';
const VERIFY_SIG  = 'WFN5K1VFaG1udWt6a0M2ZHNITytGTWUzb0VJK3hqM3oyV2prVmx3SENYNURDOUR3UkE5bVZ3PT0=';
const gotSig = computeSignature(VERIFY_URL, null, VERIFY_BODY);
console.log('Signature self-check:', gotSig === VERIFY_SIG ? 'PASS ✓' : `FAIL\n  expected: ${VERIFY_SIG}\n  got:      ${gotSig}`);
console.log();

(async () => {
  // ── 1. Init Detection ────────────────────────────────────────────────────────
  console.log('1. INIT DETECTION...');
  let detectionData;
  try {
    detectionData = await gpo.initDetection(mobile);
    console.log('   OK:', JSON.stringify(detectionData).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message, JSON.stringify(e.body || {}).slice(0, 300));
    process.exit(1);
  }

  // initDetection returns device/account status flags — no temp token.
  // The app sends a cached old session JWT on login, but the server accepts null too.
  const tempToken = detectionData?.authorization || null;
  if (tempToken) console.log('   Temp token:', tempToken.slice(0, 40) + '...');
  console.log();

  // ── 2. Login ─────────────────────────────────────────────────────────────────
  console.log('2. LOGIN...');
  let loginData;
  try {
    loginData = await gpo.login(mobile, mpin, tempToken);
    console.log('   OK:', JSON.stringify(loginData).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message, JSON.stringify(e.body || {}).slice(0, 300));
    process.exit(1);
  }

  // Session token is in data.authorization (Ixfb => "authorization")
  const token = loginData?.authorization || loginData?.token || loginData?.accessToken;
  if (!token) {
    console.error('   No session token in login response:', JSON.stringify(loginData));
    process.exit(1);
  }
  console.log('   Session token:', token.slice(0, 40) + '...');
  console.log();

  // ── 3. Balance ───────────────────────────────────────────────────────────────
  console.log('3. BALANCE...');
  try {
    const balance = await gpo.getBalance(token);
    console.log('   OK:', JSON.stringify(balance).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message, JSON.stringify(e.body || {}).slice(0, 300));
  }
  console.log();

  // ── 4. Orders ────────────────────────────────────────────────────────────────
  console.log('4. ORDERS...');
  try {
    const orders = await gpo.getOrders(token);
    console.log('   OK:', JSON.stringify(orders).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message, JSON.stringify(e.body || {}).slice(0, 300));
  }
  console.log();

  // ── 5. Logout ────────────────────────────────────────────────────────────────
  console.log('5. LOGOUT...');
  try {
    await gpo.logout(token);
    console.log('   OK');
  } catch (e) {
    console.error('   FAIL:', e.message);
  }
})();
