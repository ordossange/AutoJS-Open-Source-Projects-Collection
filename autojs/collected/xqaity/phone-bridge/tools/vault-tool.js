#!/usr/bin/env node
/**
 * 门店助手 · 人设加解密工具  v1.0.0
 * ============================================================
 * 在电脑上跑（需要 Node，不需要装任何依赖）。
 *
 * 用法：
 *   node vault-tool.js enc 人设.md           → 生成 人设.dat（加密）
 *   node vault-tool.js dec 人设.dat          → 还原成 人设.dec.md（检查用）
 *   node vault-tool.js test                  → 自测（加密再解密，验证一致）
 *
 * 算法：AES-128-CBC / PKCS7（等同 Java 的 PKCS5Padding）
 * 密钥和 IV 必须和手机端 store-guard.js 里的 CFG.keyB64 / CFG.ivB64 完全一致，
 * 改一边就必须改另一边，否则手机上解不出来。
 * ============================================================
 */
'use strict';

const fs = require('fs');
const crypto = require('crypto');
const path = require('path');

// ⚠ 这两个值必须和 store-guard.js 的 CFG.keyB64 / CFG.ivB64 对应（base64 解码后）
const KEY = Buffer.from('PhoneBridge2026K', 'utf8');   // 16 字节（公开演示值，部署前请改）
const IV = Buffer.from('BridgeVector2026', 'utf8');    // 16 字节（公开演示值，部署前请改）

function assertKey() {
    if (KEY.length !== 16) throw new Error('KEY 必须是 16 字节，现在是 ' + KEY.length);
    if (IV.length !== 16) throw new Error('IV 必须是 16 字节，现在是 ' + IV.length);
}

function encryptBuffer(plain) {
    assertKey();
    const c = crypto.createCipheriv('aes-128-cbc', KEY, IV);
    return Buffer.concat([c.update(plain), c.final()]);
}

function decryptBuffer(data) {
    assertKey();
    const d = crypto.createDecipheriv('aes-128-cbc', KEY, IV);
    return Buffer.concat([d.update(data), d.final()]);
}

function enc(inFile) {
    if (!fs.existsSync(inFile)) throw new Error('找不到文件：' + inFile);
    const plain = fs.readFileSync(inFile);
    const out = encryptBuffer(plain);
    const outFile = inFile.replace(/\.(md|txt|json)$/i, '') + '.dat';
    fs.writeFileSync(outFile, out);
    console.log('✅ 已加密');
    console.log('   明文 ' + plain.length + ' 字节 → 密文 ' + out.length + ' 字节');
    console.log('   输出：' + outFile);
    console.log('');
    console.log('   下一步：把这个 .dat 拷到手机的 /sdcard/门店助手/ 目录，');
    console.log('   文件名必须是「人设.dat」。');
    return outFile;
}

function dec(inFile) {
    if (!fs.existsSync(inFile)) throw new Error('找不到文件：' + inFile);
    const data = fs.readFileSync(inFile);
    let plain;
    try {
        plain = decryptBuffer(data);
    } catch (e) {
        throw new Error('解密失败（密钥不对，或者这根本不是加密文件）：' + e.message);
    }
    const outFile = path.join(path.dirname(inFile),
        path.basename(inFile).replace(/\.dat$/i, '') + '.dec.md');
    fs.writeFileSync(outFile, plain);
    console.log('✅ 已解密');
    console.log('   密文 ' + data.length + ' 字节 → 明文 ' + plain.length + ' 字节');
    console.log('   输出：' + outFile);
    const preview = plain.toString('utf8').slice(0, 300);
    console.log('\n--- 前 300 字 ---\n' + preview);
    return outFile;
}

function test() {
    console.log('自测：加密 → 解密 → 比对\n');
    const samples = [
        '这是一段中文测试',
        '# 人设\n\n关键词：你好 → 回复：哈喽～\n关键词：发货 → 回复：当天发',
        'x'.repeat(1000),
        ''      // 空文件也要能过
    ];
    let pass = 0, fail = 0;
    samples.forEach((s, i) => {
        try {
            const buf = Buffer.from(s, 'utf8');
            const enc2 = encryptBuffer(buf);
            const dec2 = decryptBuffer(enc2);
            const same = dec2.equals(buf);
            // 密文长度必须是 16 的整数倍，且和明文不同（空文件除外）
            const blockOk = enc2.length % 16 === 0;
            const diffOk = buf.length === 0 || !enc2.equals(buf);
            if (same && blockOk && diffOk) {
                pass++;
                console.log(`  ✔ 场景${i + 1}  ${buf.length}B → ${enc2.length}B  一致`);
            } else {
                fail++;
                console.log(`  ✘ 场景${i + 1}  same=${same} block=${blockOk} diff=${diffOk}`);
            }
        } catch (e) {
            fail++;
            console.log(`  ✘ 场景${i + 1}  抛错：${e.message}`);
        }
    });

    // 反向：密文被篡改 → 解密必须失败（防止无声损坏）
    try {
        const enc3 = encryptBuffer(Buffer.from('篡改测试'));
        enc3[0] = enc3[0] ^ 0xFF;
        decryptBuffer(enc3);
        fail++;
        console.log('  ✘ 篡改检测  改了密文居然还能解开（不应该）');
    } catch (e) {
        pass++;
        console.log('  ✔ 篡改检测  改过的密文解不开（正确）');
    }

    // 密钥指纹，方便和手机端核对
    const fp = crypto.createHash('sha1').update(Buffer.concat([KEY, IV])).digest('hex').slice(0, 12);
    console.log(`\n密钥指纹：${fp}   ← 手机端日志里会打印同一串，对得上就说明两边一致`);

    console.log(`\n结果：${pass} 通过 / ${fail} 失败`);
    if (fail > 0) process.exit(1);
}

// ── 入口 ──
const argv = process.argv.slice(2);
const cmd = argv[0];
try {
    if (cmd === 'enc') {
        if (!argv[1]) throw new Error('用法：node vault-tool.js enc 人设.md');
        enc(argv[1]);
    } else if (cmd === 'dec') {
        if (!argv[1]) throw new Error('用法：node vault-tool.js dec 人设.dat');
        dec(argv[1]);
    } else if (cmd === 'test' || !cmd) {
        test();
    } else {
        console.log('门店助手 · 人设加解密工具\n');
        console.log('  node vault-tool.js enc <人设.md>   加密');
        console.log('  node vault-tool.js dec <人设.dat>  解密（检查用）');
        console.log('  node vault-tool.js test            自测');
    }
} catch (e) {
    console.error('❌ ' + e.message);
    process.exit(1);
}
