/**
 * PC端打包脚本 - 使用Node.js
 * 自动下载Android SDK并构建APK
 */

const https = require('https');
const fs = require('fs');
const path = require('path');
const { execSync, spawn } = require('child_process');

const SDK_URL = 'https://dl.google.com/android/repository/commandlinetools-win-10406996_latest.zip';
const SDK_DIR = path.join(__dirname, 'sdk');
const PROJECT_DIR = __dirname;

console.log('========================================');
console.log('  元梦之星助手 - APK打包工具');
console.log('========================================\n');

async function downloadFile(url, dest) {
    return new Promise((resolve, reject) => {
        console.log(`下载中: ${url}`);
        const file = fs.createWriteStream(dest);
        const request = (urlStr) => {
            https.get(urlStr, { timeout: 60000 }, (response) => {
                if (response.statusCode === 302 || response.statusCode === 301) {
                    request(response.headers.location);
                    return;
                }
                if (response.statusCode !== 200) {
                    reject(new Error(`HTTP ${response.statusCode}`));
                    return;
                }
                response.pipe(file);
                file.on('finish', () => {
                    file.close();
                    console.log('下载完成');
                    resolve();
                });
            }).on('error', reject);
        };
        request(url);
    });
}

async function setupSDK() {
    console.log('[1/4] 检查Android SDK...');

    if (fs.existsSync(path.join(SDK_DIR, 'cmdline-tools', 'latest', 'bin', 'sdkmanager.bat'))) {
        console.log('SDK已存在');
        return SDK_DIR;
    }

    console.log('[2/4] 下载Android命令行工具...');

    if (!fs.existsSync(SDK_DIR)) {
        fs.mkdirSync(SDK_DIR, { recursive: true });
    }

    const zipPath = path.join(SDK_DIR, 'cmdline-tools.zip');

    try {
        await downloadFile(SDK_URL, zipPath);
    } catch (e) {
        console.error('下载失败:', e.message);
        console.log('\n请手动下载Android SDK:');
        console.log('1. 访问 https://developer.android.com/studio#command-tools');
        console.log('2. 下载 "Command line tools only" for Windows');
        console.log('3. 解压到: ' + path.join(SDK_DIR, 'cmdline-tools', 'latest'));
        return null;
    }

    console.log('[3/4] 解压SDK...');

    // 使用PowerShell解压
    const extractCmd = `powershell -Command "Expand-Archive -Path '${zipPath}' -DestinationPath '${SDK_DIR}' -Force"`;
    try {
        execSync(extractCmd, { stdio: 'inherit' });
    } catch (e) {
        console.error('解压失败:', e.message);
        return null;
    }

    // 重命名目录结构
    const oldPath = path.join(SDK_DIR, 'cmdline-tools');
    const newPath = path.join(SDK_DIR, 'cmdline-tools', 'latest');
    if (fs.existsSync(oldPath) && !fs.existsSync(newPath)) {
        fs.mkdirSync(path.dirname(newPath), { recursive: true });
        fs.renameSync(oldPath, newPath);
    }

    console.log('[4/4] 安装SDK组件...');

    const sdkManager = path.join(newPath, 'bin', 'sdkmanager.bat');

    // 接受许可
    try {
        execSync(`echo y | "${sdkManager}" --licenses`, {
            env: { ...process.env, ANDROID_HOME: SDK_DIR, JAVA_HOME: process.env.JAVA_HOME },
            stdio: ['pipe', 'ignore', 'ignore']
        });
    } catch (e) {}

    // 安装组件
    try {
        execSync(`"${sdkManager}" "platforms;android-33" "build-tools;33.0.2"`, {
            env: { ...process.env, ANDROID_HOME: SDK_DIR },
            stdio: 'inherit'
        });
    } catch (e) {
        console.error('安装SDK组件失败');
        return null;
    }

    return SDK_DIR;
}

async function buildAPK(sdkPath) {
    console.log('\n[构建APK]');

    // 创建local.properties
    const localProps = `sdk.dir=${sdkPath.replace(/\\/g, '\\\\')}`;
    fs.writeFileSync(path.join(PROJECT_DIR, 'local.properties'), localProps);

    // 创建gradlew.bat
    if (!fs.existsSync(path.join(PROJECT_DIR, 'gradlew.bat'))) {
        console.log('初始化Gradle Wrapper...');
        // 下载gradle wrapper
        const gradleUrl = 'https://services.gradle.org/distributions/gradle-7.6.3-bin.zip';
        const gradleZip = path.join(PROJECT_DIR, 'gradle.zip');

        try {
            await downloadFile(gradleUrl, gradleZip);
            console.log('Gradle下载完成，请手动执行 gradlew assembleRelease');
        } catch (e) {
            console.error('Gradle下载失败:', e.message);
        }
        return;
    }

    // 执行构建
    console.log('执行Gradle构建...');
    const gradlew = process.platform === 'win32' ? 'gradlew.bat' : './gradlew';

    try {
        execSync(`${gradlew} assembleRelease`, {
            cwd: PROJECT_DIR,
            env: { ...process.env, ANDROID_HOME: sdkPath },
            stdio: 'inherit'
        });

        console.log('\n========================================');
        console.log('  构建成功!');
        console.log('========================================');
        console.log(`APK位置: ${path.join(PROJECT_DIR, 'app', 'build', 'outputs', 'apk', 'release')}`);
    } catch (e) {
        console.error('构建失败:', e.message);
    }
}

async function main() {
    try {
        const sdkPath = await setupSDK();
        if (sdkPath) {
            await buildAPK(sdkPath);
        }
    } catch (e) {
        console.error('错误:', e.message);
    }
}

main();
