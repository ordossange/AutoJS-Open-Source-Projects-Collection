#!/usr/bin/env node

/**
 * Auto.js 项目 APK 自动化编译脚本
 * 
 * 使用方法:
 *   node build-apk.js
 *   node build-apk.js --output custom-name.apk
 *   node build-apk.js --sdk-path /path/to/android-sdk
 */

const fs = require('fs');
const path = require('path');
const { execSync } = require('child_process');

// ========== 配置 ==========
const config = {
  projectRoot: __dirname,
  projectJson: path.join(__dirname, 'project.json'),
  outputApk: path.join(__dirname, '..', 'carfragrance-v2.apk'),
  
  appName: '花影轻蝉智能车载香氛',
  packageName: 'com.maiqian.fragrance',
  versionName: '2.0.0',
  versionCode: 2,
  
  minSdk: 23,
  targetSdk: 33
};

// 解析命令行参数
const args = process.argv.slice(2);
args.forEach((arg, i) => {
  if (arg === '--output' && args[i + 1]) {
    config.outputApk = path.resolve(args[i + 1]);
  }
  if (arg === '--sdk-path' && args[i + 1]) {
    config.sdkPath = args[i + 1];
  }
});

// ========== 日志函数 ==========
const log = {
  info: (msg) => console.log(`\x1b[36m[INFO]\x1b[0m ${msg}`),
  success: (msg) => console.log(`\x1b[32m[✓]\x1b[0m ${msg}`),
  error: (msg) => console.error(`\x1b[31m[✗]\x1b[0m ${msg}`),
  warn: (msg) => console.warn(`\x1b[33m[!]\x1b[0m ${msg}`)
};

// ========== 验证函数 ==========
function checkPrerequisites() {
  log.info('检查先决条件...');
  
  // 检查 Node.js
  log.info('Node.js 版本: ' + process.version);
  
  // 检查项目文件
  if (!fs.existsSync(config.projectJson)) {
    log.error(`project.json 不存在: ${config.projectJson}`);
    process.exit(1);
  }
  log.success('project.json 已找到');
  
  // 检查 main.js
  const mainJs = path.join(config.projectRoot, 'main.js');
  if (!fs.existsSync(mainJs)) {
    log.error(`main.js 不存在: ${mainJs}`);
    process.exit(1);
  }
  log.success('main.js 已找到');
  
  // 检查 res 文件夹
  const resDir = path.join(config.projectRoot, 'res');
  if (!fs.existsSync(resDir)) {
    log.error(`res 文件夹不存在: ${resDir}`);
    process.exit(1);
  }
  const resFiles = fs.readdirSync(resDir);
  log.success(`res 文件夹已找到 (${resFiles.length} 个文件)`);
}

function checkAutoJsTools() {
  log.info('检查 Auto.js 编译工具...');
  
  // 方法 1: 检查全局 autojs-compile
  try {
    execSync('autojs-compile --version', { stdio: 'pipe' });
    log.success('找到全局 autojs-compile 工具');
    return 'autojs-compile';
  } catch (e) {
    log.warn('未找到 autojs-compile，尝试 npm 本地安装...');
  }
  
  // 方法 2: 检查 npm 本地模块
  try {
    const npmPkg = require.resolve('autojs-scripts-compiler');
    log.success('找到 npm 本地 autojs-scripts-compiler');
    return 'npm-local';
  } catch (e) {
    log.warn('未找到 npm 本地模块');
  }
  
  return null;
}

function installDependencies() {
  log.info('安装必要的编译工具...');
  
  try {
    execSync('npm install -g autojs-scripts-compiler', { stdio: 'inherit' });
    log.success('autojs-scripts-compiler 安装成功！');
    return true;
  } catch (e) {
    log.error('安装失败，请手动运行: npm install -g autojs-scripts-compiler');
    return false;
  }
}

function compileAPK() {
  log.info('开始编译 APK...');
  log.info(`输出文件: ${config.outputApk}`);
  
  const cmd = `autojs-compile \\
    --input "${config.projectRoot}" \\
    --output "${config.outputApk}" \\
    --name "${config.appName}" \\
    --package "${config.packageName}" \\
    --version "${config.versionName}" \\
    --versionCode ${config.versionCode} \\
    --minSdk ${config.minSdk} \\
    --targetSdk ${config.targetSdk}`;
  
  log.info('执行命令: autojs-compile');
  
  try {
    execSync(cmd, { stdio: 'inherit' });
    return true;
  } catch (e) {
    log.error('编译失败');
    return false;
  }
}

function verifyAPK() {
  log.info('验证 APK 文件...');
  
  if (fs.existsSync(config.outputApk)) {
    const stats = fs.statSync(config.outputApk);
    const sizeMB = (stats.size / (1024 * 1024)).toFixed(2);
    log.success(`APK 生成成功！ (大小: ${sizeMB} MB)`);
    log.success(`文件位置: ${config.outputApk}`);
    return true;
  } else {
    log.error('APK 文件未找到');
    return false;
  }
}

function printSummary() {
  console.log('\n' + '='.repeat(50));
  console.log('📦 编译完成！');
  console.log('='.repeat(50));
  console.log(`
应用名称: ${config.appName}
包   名: ${config.packageName}
版   本: ${config.versionName}
输出文件: ${config.outputApk}

📱 安装 APK:
  1. 复制 APK 到 Android 设备
  2. 打开文件管理器 → 点击 APK
  3. 选择"安装"

或使用 ADB:
  adb install -r "${config.outputApk}"

📖 更多信息:
  请查看 README.md 或 QUICK_START.md
  `);
  console.log('='.repeat(50) + '\n');
}

// ========== 主函数 ==========
async function main() {
  console.clear();
  console.log('╔════════════════════════════════════════════╗');
  console.log('║   Auto.js APK 自动编译工具             ║');
  console.log('║   花影轻蝉智能车载香氛                       ║');
  console.log('╚════════════════════════════════════════════╝\n');
  
  // 1. 检查先决条件
  checkPrerequisites();
  
  // 2. 检查 Auto.js 工具
  let toolType = checkAutoJsTools();
  
  if (!toolType) {
    log.warn('未检测到自动编译工具');
    log.info('尝试自动安装...');
    
    if (!installDependencies()) {
      log.error('\n无法自动安装编译工具，请手动执行:');
      console.log('  npm install -g autojs-scripts-compiler\n');
      process.exit(1);
    }
    toolType = 'autojs-compile';
  }
  
  // 3. 编译 APK
  log.info('\n开始编译过程...');
  log.info('这可能需要 2-5 分钟\n');
  
  if (!compileAPK()) {
    log.error('\n编译失败！');
    log.error('请检查以下内容:');
    console.log('  1. project.json 格式是否正确');
    console.log('  2. main.js 文件是否存在');
    console.log('  3. res 文件夹及资源是否完整');
    console.log('  4. autojs-compile 工具是否最新版本\n');
    process.exit(1);
  }
  
  // 4. 验证 APK
  if (!verifyAPK()) {
    log.error('APK 验证失败');
    process.exit(1);
  }
  
  // 5. 打印总结
  printSummary();
}

// 运行
main().catch(err => {
  log.error('发生错误: ' + err.message);
  process.exit(1);
});
