#!/usr/bin/env node
'use strict';
require('dotenv').config();
const { randomUUID } = require('crypto');

const BEARER   = process.env.GEELARK_BEARER_TOKEN;
const BASE     = (process.env.GEELARK_API_BASE || 'https://openapi.geelark.cn/open/v1').replace(/\/+$/, '');
const PHONE_ID = process.argv[2] || '614658548458063164';
const SERIAL   = '34';
const PKG      = 'com.vj.gcashperaoutlet';

async function call(path, body) {
  const r = await fetch(BASE + path, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', 'Accept': 'application/json',
      'Authorization': 'Bearer ' + BEARER, 'traceId': randomUUID().replace(/-/g, '').toUpperCase() },
    body: JSON.stringify(body || {}),
  });
  const text = await r.text();
  if (r.status !== 404) console.log('HIT', r.status, path, '->', text.slice(0, 200));
  else process.stdout.write('.');
}

async function sleep(ms) { return new Promise(r => setTimeout(r, ms)); }

(async () => {
  const startRes = await fetch(BASE + '/phone/start', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', 'Accept': 'application/json',
      'Authorization': 'Bearer ' + BEARER, 'traceId': randomUUID().replace(/-/g, '').toUpperCase() },
    body: JSON.stringify({ ids: [PHONE_ID] }),
  });
  const startJson = await startRes.json();
  console.log('started:', startJson?.data?.successAmount);
  console.log('waiting 62s...'); await sleep(62000); console.log('ready\n');

  // Try "env" prefix instead of "phone"
  console.log('-- env prefix --');
  await call('/env/adb',        { id: PHONE_ID, command: 'wm size' });
  await call('/env/launchApp',  { id: PHONE_ID, packageName: PKG });
  await call('/env/screenShot', { id: PHONE_ID });
  await call('/env/list',       { page: 1, pageSize: 5 });

  // Try with serialNo as number and string
  console.log('\n-- serialNo variants --');
  await call('/phone/adb',       { serialNo: Number(SERIAL), command: 'wm size' });
  await call('/phone/adb',       { serialNo: SERIAL, command: 'wm size' });
  await call('/phone/launchApp', { serialNo: SERIAL, packageName: PKG });
  await call('/phone/launchApp', { serialNo: Number(SERIAL), packageName: PKG });

  // Try envNo
  console.log('\n-- envNo variants --');
  await call('/phone/adb',       { envNo: SERIAL, command: 'wm size' });
  await call('/phone/launchApp', { envNo: SERIAL, packageName: PKG });

  // Alternative base paths
  console.log('\n-- alternative base paths --');
  for (const prefix of ['/v2', '/open/v2', '/open']) {
    const r = await fetch('https://openapi.geelark.cn' + prefix + '/phone/adb', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Accept': 'application/json',
        'Authorization': 'Bearer ' + BEARER, 'traceId': randomUUID().replace(/-/g, '').toUpperCase() },
      body: JSON.stringify({ id: PHONE_ID, command: 'wm size' }),
    });
    const t = await r.text();
    if (r.status !== 404) console.log('HIT', r.status, prefix + '/phone/adb ->', t.slice(0, 150));
    else process.stdout.write('.');
  }

  console.log('\n-- stopping --');
  await call('/phone/stop', { ids: [PHONE_ID] });
  console.log('\ndone');
})().catch(e => { console.error(e); process.exit(1); });
