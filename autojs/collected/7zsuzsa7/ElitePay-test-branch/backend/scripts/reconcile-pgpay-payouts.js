#!/usr/bin/env node
'use strict';
/*
 * PGPay 代付对账:按订单号逐单比对状态/金额。零依赖。
 *
 *   node reconcile_pgpay.js <ours.csv> <theirs.csv> [--our-key=col] [--their-key=col]
 *        [--our-status=col] [--their-status=col] [--our-amount=col] [--their-amount=col]
 *
 * 默认自动识别订单号/状态/金额列(按表头关键字)。识别不准就用上面参数显式指定。
 * 先打印两边「状态字典」和列名,确认口径无误;再输出四类差异并落地一个 discrepancies.csv。
 */

const fs = require('fs');
const path = require('path');

// ---- 极简 CSV/TSV 解析(支持引号、换行、CRLF、双引号转义;分隔符可为 , 或 \t)----
function parseCsv(text, delim) {
  const rows = [];
  let row = [], field = '', inQ = false;
  for (let i = 0; i < text.length; i++) {
    const c = text[i];
    if (inQ) {
      if (c === '"') { if (text[i + 1] === '"') { field += '"'; i++; } else inQ = false; }
      else field += c;
    } else {
      if (c === '"') inQ = true;
      else if (c === delim) { row.push(field); field = ''; }
      else if (c === '\n') { row.push(field); rows.push(row); row = []; field = ''; }
      else if (c === '\r') { /* skip */ }
      else field += c;
    }
  }
  if (field.length || row.length) { row.push(field); rows.push(row); }
  return rows.filter(r => r.some(x => String(x).trim() !== ''));
}

function loadTable(file) {
  let raw = fs.readFileSync(file, 'utf8').replace(/^﻿/, ''); // 去 BOM
  // 分隔符自动识别:表头首行 TAB 多于逗号 → TSV(mysql --batch 默认输出)。
  const firstLine = raw.slice(0, raw.indexOf('\n') >= 0 ? raw.indexOf('\n') : raw.length);
  const delim = (firstLine.split('\t').length > firstLine.split(',').length) ? '\t' : ',';
  const rows = parseCsv(raw, delim);
  if (!rows.length) return { headers: [], rows: [] };
  const headers = rows[0].map(h => h.trim());
  const data = rows.slice(1).map(r => {
    const o = {};
    headers.forEach((h, i) => {
      let v = (r[i] ?? '').trim();
      if (v === '\\N' || v.toUpperCase() === 'NULL') v = ''; // mysql --batch NULL
      o[h] = v;
    });
    return o;
  });
  return { headers, rows: data };
}

// ---- 列自动识别 ----
function pickCol(headers, candidates, override) {
  if (override) {
    const hit = headers.find(h => h.toLowerCase() === override.toLowerCase());
    if (!hit) throw new Error(`指定的列 "${override}" 不在表头: ${headers.join(', ')}`);
    return hit;
  }
  const lower = headers.map(h => h.toLowerCase());
  for (const c of candidates) {
    const idx = lower.findIndex(h => h === c || h.includes(c));
    if (idx >= 0) return headers[idx];
  }
  return null;
}

const KEY_CANDS    = ['merchant_order_no', 'order_no', 'orderno', 'order_id', 'orderid', 'out_trade_no', 'mch_order', 'trade_no', '订单号', '商户订单号', '商户单号'];
const STATUS_CANDS = ['our_status', 'status', 'state', 'order_status', '状态', '订单状态'];
const AMOUNT_CANDS = ['amount', 'amt', 'money', 'total', '金额'];

// ---- 状态归一 ----
function canonStatus(s) {
  const v = String(s || '').trim().toLowerCase();
  if (!v) return 'unknown';
  if (/(回冲|冲正|退款|revers|refund|chargeback|charge_back|rollback|撤销|red)/.test(v)) return 'reversed';
  if (/(success|succeed|paid|complete|完成|成功|已付|付款成功|已到账|1\b)/.test(v)) return 'success';
  if (/(fail|reject|拒绝|失败|error|失败退回)/.test(v)) return 'failed';
  if (/(cancel|取消|作废|void)/.test(v)) return 'cancelled';
  if (/(expire|超时|过期)/.test(v)) return 'expired';
  if (/(pending|processing|running|wait|处理中|进行中|待|排队|submitted|已提交)/.test(v)) return 'pending';
  return 'other:' + v;
}

function money(v) {
  const n = Number(String(v || '').replace(/[, ]/g, ''));
  return Number.isFinite(n) ? n : NaN;
}
function normKey(v) { return String(v || '').trim().toUpperCase(); }
function tally(arr, fn) { const m = new Map(); for (const x of arr) { const k = fn(x); m.set(k, (m.get(k) || 0) + 1); } return [...m.entries()].sort((a, b) => b[1] - a[1]); }
function csvCell(v) { const s = String(v ?? ''); return /[",\n]/.test(s) ? `"${s.replace(/"/g, '""')}"` : s; }

// ---- main ----
const args = process.argv.slice(2);
const opts = {};
const pos = [];
for (const a of args) {
  const m = a.match(/^--([a-z-]+)=(.*)$/);
  if (m) opts[m[1]] = m[2]; else pos.push(a);
}
if (pos.length < 2) {
  console.error('用法: node reconcile_pgpay.js <ours.csv> <theirs.csv> [--our-key=col --their-status=col ...]');
  process.exit(1);
}
const [ourFile, theirFile] = pos;
const ours = loadTable(ourFile);
const theirs = loadTable(theirFile);

const ourKey  = pickCol(ours.headers,  KEY_CANDS,    opts['our-key']);
const theirKey = pickCol(theirs.headers, KEY_CANDS,   opts['their-key']);
const ourSt   = pickCol(ours.headers,  STATUS_CANDS, opts['our-status']);
const theirSt = pickCol(theirs.headers, STATUS_CANDS, opts['their-status']);
const ourAmt  = pickCol(ours.headers,  AMOUNT_CANDS, opts['our-amount']);
const theirAmt = pickCol(theirs.headers, AMOUNT_CANDS, opts['their-amount']);

console.log('=== 列识别 ===');
console.log(`我方(${path.basename(ourFile)}) 行数=${ours.rows.length}  表头: ${ours.headers.join(' | ')}`);
console.log(`  订单号列=${ourKey}  状态列=${ourSt}  金额列=${ourAmt}`);
console.log(`商户(${path.basename(theirFile)}) 行数=${theirs.rows.length}  表头: ${theirs.headers.join(' | ')}`);
console.log(`  订单号列=${theirKey}  状态列=${theirSt}  金额列=${theirAmt}`);
if (!ourKey || !theirKey || !ourSt || !theirSt) {
  console.error('\n⚠️ 有列没识别出来,请用 --our-key= / --their-status= 等参数显式指定后重跑。');
  process.exit(2);
}

console.log('\n=== 我方状态字典(原始→归一)===');
for (const [k, n] of tally(ours.rows, r => `${r[ourSt]}  ⇒ ${canonStatus(r[ourSt])}`)) console.log(`  ${n}\t${k}`);
console.log('=== 商户状态字典(原始→归一)===');
for (const [k, n] of tally(theirs.rows, r => `${r[theirSt]}  ⇒ ${canonStatus(r[theirSt])}`)) console.log(`  ${n}\t${k}`);

// 建索引(重复订单号提示)
function index(tbl, keyCol) {
  const m = new Map(); const dups = [];
  for (const r of tbl.rows) {
    const k = normKey(r[keyCol]);
    if (!k) continue;
    if (m.has(k)) dups.push(k); else m.set(k, r);
  }
  return { m, dups };
}
const oi = index(ours, ourKey);
const ti = index(theirs, theirKey);
if (oi.dups.length) console.log(`\n⚠️ 我方重复订单号 ${oi.dups.length} 个(只留首条),例: ${oi.dups.slice(0,5).join(', ')}`);
if (ti.dups.length) console.log(`⚠️ 商户重复订单号 ${ti.dups.length} 个(只留首条),例: ${ti.dups.slice(0,5).join(', ')}`);

const allKeys = new Set([...oi.m.keys(), ...ti.m.keys()]);
const onlyOurs = [], onlyTheirs = [], statusDiff = [], amtDiff = [], theirRevOurSucc = [];

for (const k of allKeys) {
  const o = oi.m.get(k), t = ti.m.get(k);
  if (o && !t) { onlyOurs.push({ k, our_status: o[ourSt] }); continue; }
  if (!o && t) { onlyTheirs.push({ k, their_status: t[theirSt] }); continue; }
  const oc = canonStatus(o[ourSt]), tc = canonStatus(t[theirSt]);
  if (oc !== tc) {
    statusDiff.push({ k, our_status: o[ourSt], their_status: t[theirSt], our_c: oc, their_c: tc });
    if (tc === 'reversed' && oc === 'success') theirRevOurSucc.push({ k, our_status: o[ourSt], their_status: t[theirSt], amount: ourAmt ? o[ourAmt] : '' });
  }
  if (ourAmt && theirAmt) {
    const a = money(o[ourAmt]), b = money(t[theirAmt]);
    if (Number.isFinite(a) && Number.isFinite(b) && Math.abs(a - b) > 0.01)
      amtDiff.push({ k, our_amount: a, their_amount: b });
  }
}

const sumAmt = rows => rows.reduce((s, r) => s + (money(r.amount) || 0), 0);
console.log('\n======== 对账结果 ========');
console.log(`两边共计订单号: ${allKeys.size}`);
console.log(`✅ 状态一致: ${allKeys.size - onlyOurs.length - onlyTheirs.length - statusDiff.length}`);
console.log(`🔴 商户回冲 / 我方 success(重点·潜在资损): ${theirRevOurSucc.length}  合计₱${sumAmt(theirRevOurSucc).toFixed(2)}`);
console.log(`🟠 其它状态不一致: ${statusDiff.length - theirRevOurSucc.length}`);
console.log(`🟡 商户有·我方无(漏单): ${onlyTheirs.length}`);
console.log(`⚪ 我方有·商户无: ${onlyOurs.length}`);
console.log(`💰 金额不一致: ${amtDiff.length}`);

function dump(title, rows, cols) {
  if (!rows.length) return;
  console.log(`\n--- ${title}(前 20)---`);
  for (const r of rows.slice(0, 20)) console.log('  ' + cols.map(c => `${c}=${r[c]}`).join('  '));
}
dump('🔴 商户回冲 / 我方 success', theirRevOurSucc, ['k', 'our_status', 'their_status', 'amount']);
dump('🟠 其它状态不一致', statusDiff.filter(r => !(r.their_c === 'reversed' && r.our_c === 'success')), ['k', 'our_status', 'their_status']);
dump('🟡 商户有·我方无', onlyTheirs, ['k', 'their_status']);
dump('⚪ 我方有·商户无', onlyOurs, ['k', 'our_status']);
dump('💰 金额不一致', amtDiff, ['k', 'our_amount', 'their_amount']);

// 落地完整差异 CSV
const out = [];
out.push(['category', 'order_no', 'our_status', 'their_status', 'our_amount', 'their_amount']);
for (const r of theirRevOurSucc) out.push(['reversed_vs_success', r.k, r.our_status, r.their_status, r.amount, '']);
for (const r of statusDiff.filter(r => !(r.their_c === 'reversed' && r.our_c === 'success'))) out.push(['status_diff', r.k, r.our_status, r.their_status, '', '']);
for (const r of onlyTheirs) out.push(['only_theirs', r.k, '', r.their_status, '', '']);
for (const r of onlyOurs) out.push(['only_ours', r.k, r.our_status, '', '', '']);
for (const r of amtDiff) out.push(['amount_diff', r.k, '', '', r.our_amount, r.their_amount]);
const outPath = path.join(path.dirname(ourFile), 'discrepancies.csv');
fs.writeFileSync(outPath, out.map(row => row.map(csvCell).join(',')).join('\n'), 'utf8');
console.log(`\n📄 完整差异已写入: ${outPath}  (共 ${out.length - 1} 行)`);
