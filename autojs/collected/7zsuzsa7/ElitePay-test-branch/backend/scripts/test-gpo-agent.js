#!/usr/bin/env node
/**
 * Test the GPO Android Agent app connection.
 *
 * The Android GPO Agent app must be running on a device (port 8765).
 * For the cloud phone, set up port forwarding first:
 *   adb forward tcp:8765 tcp:8765
 * Then the agent is reachable at http://127.0.0.1:8765
 *
 * Usage:
 *   GPO_AGENT_URL=http://127.0.0.1:8765 node backend/scripts/test-gpo-agent.js <mobile> <mpin>
 *
 * Flow:
 *   1. GET /health         — verify agent is running, show Android ID
 *   2. POST /session/init  — login (OTP dialog shown on device if new device)
 *   3. GET /balance        — verify session works
 *   4. POST /session/clear — logout
 */
'use strict';
require('dotenv').config({ path: require('path').resolve(__dirname, '../.env') });

const agent = require('../src/providers/gpo/gpo-agent.provider');

const mobileNo = process.argv[2];
const mpin     = process.argv[3];

if (!mobileNo || !mpin) {
  console.error('Usage: node test-gpo-agent.js <mobile> <mpin>');
  process.exit(1);
}

console.log(`Agent URL: ${agent.AGENT_BASE}`);
console.log();

(async () => {
  // 1. Health
  console.log('1. HEALTH CHECK...');
  try {
    const h = await agent.health();
    console.log('   Android ID:', h.androidId);
    console.log('   Session active:', h.sessionActive);
    console.log('   Mobile:', h.mobileNo || '(none)');
  } catch (e) {
    console.error('   FAIL:', e.message);
    console.error('   Is the GPO Agent app running? Is ADB forwarding set up?');
    process.exit(1);
  }
  console.log();

  // 2. Session init (triggers OTP dialog on device if new device)
  console.log('2. SESSION INIT (may show OTP dialog on device)...');
  try {
    const s = await agent.initSession(mobileNo, mpin);
    console.log('   OK — reused:', s.reused, ' token:', s.token?.slice(0, 40) + '...');
  } catch (e) {
    console.error('   FAIL:', e.message);
    if (e.agentResponse) console.error('   Agent:', JSON.stringify(e.agentResponse));
    process.exit(1);
  }
  console.log();

  // 3. Balance
  console.log('3. BALANCE...');
  try {
    const b = await agent.getBalance();
    console.log('   OK:', JSON.stringify(b).slice(0, 300));
  } catch (e) {
    console.error('   FAIL:', e.message);
  }
  console.log();

  // 4. Clear session
  console.log('4. CLEAR SESSION...');
  try {
    await agent.clearSession();
    console.log('   OK — full agent flow verified ✓');
  } catch (e) {
    console.error('   FAIL:', e.message);
  }
})();
