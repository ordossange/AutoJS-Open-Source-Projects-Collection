/**
 * API测试脚本
 * 用于验证APK中注入的Auto.js API是否正常工作
 */

'use strict';

console.info('========================================');
console.info('API 测试脚本 v1.0');
console.info('========================================');

var testResults = {
    passed: 0,
    failed: 0,
    errors: []
};

function test(name, fn) {
    try {
        var result = fn();
        if (result) {
            console.info('[PASS] ' + name);
            testResults.passed++;
        } else {
            console.error('[FAIL] ' + name);
            testResults.failed++;
            testResults.errors.push(name);
        }
    } catch (e) {
        console.error('[ERROR] ' + name + ': ' + e.message);
        testResults.failed++;
        testResults.errors.push(name + ' (' + e.message + ')');
    }
}

// ==================== 基础API测试 ====================

console.info('\n--- 基础API测试 ---');

test('typeof auto !== undefined', function() {
    return typeof auto !== 'undefined';
});

test('typeof device !== undefined', function() {
    return typeof device !== 'undefined';
});

test('typeof engines !== undefined', function() {
    return typeof engines !== 'undefined';
});

test('typeof console !== undefined', function() {
    return typeof console !== 'undefined';
});

test('typeof toast !== undefined', function() {
    return typeof toast === 'function';
});

test('typeof exit !== undefined', function() {
    return typeof exit === 'function';
});

test('typeof events !== undefined', function() {
    return typeof events !== 'undefined';
});

test('typeof images !== undefined', function() {
    return typeof images !== 'undefined';
});

test('typeof files !== undefined', function() {
    return typeof files !== 'undefined';
});

test('typeof require !== undefined', function() {
    return typeof require === 'function';
});

// ==================== 缺失API测试 ====================

console.info('\n--- 关键缺失API测试 ---');

test('typeof sleep === function', function() {
    return typeof sleep === 'function';
});

test('typeof press === function', function() {
    return typeof press === 'function';
});

test('typeof swipe === function', function() {
    return typeof swipe === 'function';
});

test('typeof back === function', function() {
    return typeof back === 'function';
});

test('typeof home === function', function() {
    return typeof home === 'function';
});

test('typeof currentPackage === function', function() {
    return typeof currentPackage === 'function';
});

test('typeof launchPackage === function', function() {
    return typeof launchPackage === 'function';
});

test('typeof shell === function', function() {
    return typeof shell === 'function';
});

test('typeof app !== undefined', function() {
    return typeof app !== 'undefined';
});

test('typeof colors !== undefined', function() {
    return typeof colors !== 'undefined';
});

test('typeof http !== undefined', function() {
    return typeof http !== 'undefined';
});

// ==================== Device API测试 ====================

console.info('\n--- Device API测试 ---');

test('device.width > 0', function() {
    return device && device.width > 0;
});

test('device.height > 0', function() {
    return device && device.height > 0;
});

test('device.brand 存在', function() {
    return device && typeof device.brand === 'string';
});

test('device.model 存在', function() {
    return device && typeof device.model === 'string';
});

test('typeof device.keepScreenOn === function', function() {
    return device && typeof device.keepScreenOn === 'function';
});

// ==================== Console API测试 ====================

console.info('\n--- Console API测试 ---');

test('typeof console.log === function', function() {
    return typeof console.log === 'function';
});

test('typeof console.info === function', function() {
    return typeof console.info === 'function';
});

test('typeof console.warn === function', function() {
    return typeof console.warn === 'function';
});

test('typeof console.error === function', function() {
    return typeof console.error === 'function';
});

test('typeof console.verbose === function', function() {
    return typeof console.verbose === 'function';
});

// ==================== Images API测试 ====================

console.info('\n--- Images API测试 ---');

test('typeof images.captureScreen === function', function() {
    return images && typeof images.captureScreen === 'function';
});

test('typeof images.findImage === function', function() {
    return images && typeof images.findImage === 'function';
});

test('typeof images.read === function', function() {
    return images && typeof images.read === 'function';
});

test('typeof images.requestScreenCapture === function', function() {
    return images && typeof images.requestScreenCapture === 'function';
});

// ==================== Files API测试 ====================

console.info('\n--- Files API测试 ---');

test('typeof files.exists === function', function() {
    return files && typeof files.exists === 'function';
});

test('typeof files.read === function', function() {
    return files && typeof files.read === 'function';
});

test('typeof files.write === function', function() {
    return files && typeof files.write === 'function';
});

test('typeof files.stat === function', function() {
    return files && typeof files.stat === 'function';
});

// ==================== Engines API测试 ====================

console.info('\n--- Engines API测试 ---');

test('typeof engines.myEngine === function', function() {
    return engines && typeof engines.myEngine === 'function';
});

test('engines.myEngine().cwd() 返回字符串', function() {
    var engine = engines.myEngine();
    var cwd = engine && typeof engine.cwd === 'function' ? engine.cwd() : null;
    return typeof cwd === 'string';
});

// ==================== 输出测试结果 ====================

console.info('\n========================================');
console.info('测试结果汇总');
console.info('========================================');
console.info('通过: ' + testResults.passed);
console.info('失败: ' + testResults.failed);
console.info('总计: ' + (testResults.passed + testResults.failed));

if (testResults.failed > 0) {
    console.error('\n失败的测试项:');
    for (var i = 0; i < testResults.errors.length; i++) {
        console.error('  - ' + testResults.errors[i]);
    }
}

console.info('\n测试完成!');

// 返回结果供Java层读取
testResults;
