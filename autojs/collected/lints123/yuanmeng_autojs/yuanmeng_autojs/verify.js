/**
 * APK 打包后验证脚本
 * 在手机上运行此脚本，验证打包是否成功
 */

'use strict';

function verify() {
    console.show();
    console.log('========================================');
    console.log('APK 打包验证工具');
    console.log('========================================');
    console.log('');

    let passed = 0;
    let failed = 0;

    // 1. 检查必要的全局对象
    console.log('1. 检查全局对象...');
    const requiredGlobals = ['device', 'files', 'images', 'colors', 'app', 'auto'];
    requiredGlobals.forEach(function(name) {
        if (typeof global[name] !== 'undefined' || eval('typeof ' + name) !== 'undefined') {
            console.log('   ✓ ' + name + ' 可用');
            passed++;
        } else {
            console.log('   ✗ ' + name + ' 不可用');
            failed++;
        }
    });

    // 2. 检查截图权限
    console.log('');
    console.log('2. 检查截图权限...');
    try {
        const screen = captureScreen();
        if (screen) {
            console.log('   ✓ 截图权限已授予');
            passed++;
            screen.recycle();
        } else {
            console.log('   ✗ 截图返回空');
            failed++;
        }
    } catch (e) {
        console.log('   ✗ 截图权限未授予: ' + e.message);
        failed++;
        console.log('   提示: 请授予截图权限后重试');
    }

    // 3. 检查无障碍服务
    console.log('');
    console.log('3. 检查无障碍服务...');
    try {
        auto.waitFor();
        console.log('   ✓ 无障碍服务已开启');
        passed++;
    } catch (e) {
        console.log('   ✗ 无障碍服务未开启');
        failed++;
    }

    // 4. 检查项目文件
    console.log('');
    console.log('4. 检查项目文件...');
    const projectPath = engines.myEngine().cwd();
    const requiredFiles = [
        'main.js',
        'config/config.js',
        'config/game_config.js',
        'lib/logger.js',
        'lib/utils.js',
        'lib/gesture.js',
        'lib/image_recognition.js'
    ];

    requiredFiles.forEach(function(file) {
        const fullPath = projectPath + '/' + file;
        if (files.exists(fullPath)) {
            console.log('   ✓ ' + file);
            passed++;
        } else {
            console.log('   ✗ ' + file + ' 不存在');
            failed++;
        }
    });

    // 5. 检查模块加载
    console.log('');
    console.log('5. 检查模块加载...');
    try {
        const Config = require(projectPath + '/config/config.js');
        console.log('   ✓ config.js 加载成功');
        passed++;
    } catch (e) {
        console.log('   ✗ config.js 加载失败: ' + e.message);
        failed++;
    }

    try {
        const Logger = require(projectPath + '/lib/logger.js');
        console.log('   ✓ logger.js 加载成功');
        passed++;
    } catch (e) {
        console.log('   ✗ logger.js 加载失败: ' + e.message);
        failed++;
    }

    try {
        const Gesture = require(projectPath + '/lib/gesture.js');
        console.log('   ✓ gesture.js 加载成功');
        passed++;
    } catch (e) {
        console.log('   ✗ gesture.js 加载失败: ' + e.message);
        failed++;
    }

    try {
        const ImageRecognition = require(projectPath + '/lib/image_recognition.js');
        console.log('   ✓ image_recognition.js 加载成功');
        passed++;
    } catch (e) {
        console.log('   ✗ image_recognition.js 加载失败: ' + e.message);
        failed++;
    }

    // 6. 检查设备信息
    console.log('');
    console.log('6. 设备信息...');
    console.log('   品牌: ' + device.brand);
    console.log('   型号: ' + device.model);
    console.log('   分辨率: ' + device.width + 'x' + device.height);
    console.log('   Android: ' + device.release);
    console.log('   SDK: ' + device.sdkInt);
    passed++;

    // 结果
    console.log('');
    console.log('========================================');
    console.log('验证结果: 通过 ' + passed + ' / 失败 ' + failed);
    console.log('========================================');

    if (failed === 0) {
        console.log('');
        console.log('✓ 所有检查通过！APK 打包正确。');
        console.log('可以运行 main.js 开始执行脚本。');
        toast('验证通过！');
    } else {
        console.log('');
        console.log('✗ 存在 ' + failed + ' 个问题需要修复。');
        toast('验证失败，请查看日志');
    }

    return failed === 0;
}

// 执行验证
verify();
