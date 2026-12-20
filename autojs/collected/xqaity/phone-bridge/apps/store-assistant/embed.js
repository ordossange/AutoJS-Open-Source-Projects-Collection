#!/usr/bin/env node
/**
 * 资源内嵌脚本
 * ============================================================
 * store-guard.js 有三份内嵌资源（base64）：
 *   embedPersona  ← persona.demo.dat（加密后的示例人设）
 *   embedAgents   ← AGENTS.md（给智能体的行为规则）
 *   embedEditor   ← edit-persona.js（人设编辑器子脚本）
 *
 * 改了这三份文件里的任何一份，就跑一遍本脚本把它重新写进 store-guard.js：
 *   node embed.js
 * 然后用 AutoJs6 打包 store-guard.js。
 * ============================================================
 */
'use strict';

const fs = require('fs');
const path = require('path');

const DIR = __dirname;
const TARGET = path.join(DIR, 'store-guard.js');
const ITEMS = {
    embedPersona: 'persona.demo.dat',
    embedAgents: 'AGENTS.md',
    embedEditor: 'edit-persona.js'
};

if (!fs.existsSync(TARGET)) {
    console.error('✗ 找不到 store-guard.js');
    process.exit(1);
}

let src = fs.readFileSync(TARGET, 'utf8');
let changed = false;

for (const key of Object.keys(ITEMS)) {
    const file = path.join(DIR, ITEMS[key]);
    if (!fs.existsSync(file)) {
        console.error('✗ 找不到资源文件：' + file);
        process.exit(1);
    }
    const raw = fs.readFileSync(file);
    const b64 = raw.toString('base64');
    const re = new RegExp(key + ': "[^"]*"');
    if (!re.test(src)) {
        console.error('✗ store-guard.js 里找不到字段 ' + key);
        process.exit(1);
    }
    src = src.replace(re, key + ': "' + b64 + '"');
    console.log('✔ ' + key.padEnd(13) + ' ' + String(raw.length).padStart(7) + ' B → ' + b64.length + ' b64');
    changed = true;
}

fs.writeFileSync(TARGET, src, 'utf8');
console.log('已写回 ' + TARGET + '（' + (changed ? '已更新' : '无变化') + '）');
