/**
 * Auto.js 免费打包脚本
 *
 * 使用方法：
 * 1. 在 Auto.js 中运行此脚本
 * 2. 脚本会将项目打包成单个可执行文件
 * 3. 然后使用打包插件生成 APK
 */

'use strict';

// 配置
const BUILD_CONFIG = {
    appName: '元梦之星助手',
    packageName: 'com.yuanmeng.auto',
    versionName: '1.0.0',
    versionCode: 1,
    mainScript: 'main.js',
    outputPath: '/sdcard/脚本/build/',
    includeFolders: ['config', 'lib', 'modules', 'assets'],
    excludeFiles: ['.git', '.DS_Store', 'Thumbs.db', '*.bak', '*.tmp']
};

/**
 * 构建脚本
 */
function build() {
    console.show();
    console.log('========================================');
    console.log('Auto.js 免费打包工具');
    console.log('========================================');

    const projectPath = engines.myEngine().cwd();
    console.log('项目路径: ' + projectPath);

    // 1. 创建输出目录
    const outputDir = BUILD_CONFIG.outputPath + BUILD_CONFIG.appName + '/';
    files.createWithDirs(outputDir);
    console.log('输出目录: ' + outputDir);

    // 2. 复制主脚本
    const mainContent = files.read(projectPath + '/' + BUILD_CONFIG.mainScript);
    files.write(outputDir + BUILD_CONFIG.mainScript, mainContent);
    console.log('复制主脚本: ' + BUILD_CONFIG.mainScript);

    // 3. 复制所有子目录
    BUILD_CONFIG.includeFolders.forEach(function(folder) {
        const srcPath = projectPath + '/' + folder;
        const destPath = outputDir + folder;

        if (files.exists(srcPath)) {
            copyFolder(srcPath, destPath);
            console.log('复制目录: ' + folder);
        }
    });

    // 4. 创建打包配置文件
    createPackageConfig(outputDir);
    console.log('创建打包配置');

    // 5. 创建项目信息文件
    createProjectInfo(outputDir);
    console.log('创建项目信息');

    console.log('========================================');
    console.log('打包准备完成!');
    console.log('');
    console.log('下一步操作:');
    console.log('1. 安装 Auto.js 打包插件');
    console.log('2. 打开 Auto.js，找到输出目录');
    console.log('3. 长按 main.js → 打包成 APK');
    console.log('========================================');

    // 打开输出目录
    app.viewFile(outputDir);
}

/**
 * 复制文件夹
 */
function copyFolder(src, dest) {
    files.createWithDirs(dest);

    const list = files.listDir(src);
    list.forEach(function(name) {
        // 跳过排除的文件
        let shouldExclude = false;
        BUILD_CONFIG.excludeFiles.forEach(function(pattern) {
            if (pattern.startsWith('*')) {
                if (name.endsWith(pattern.substring(1))) {
                    shouldExclude = true;
                }
            } else if (name === pattern) {
                shouldExclude = true;
            }
        });

        if (shouldExclude) return;

        const srcPath = src + '/' + name;
        const destPath = dest + '/' + name;

        if (files.isDir(srcPath)) {
            copyFolder(srcPath, destPath);
        } else {
            files.copy(srcPath, destPath);
        }
    });
}

/**
 * 创建打包配置
 */
function createPackageConfig(outputDir) {
    const config = {
        name: BUILD_CONFIG.appName,
        packageName: BUILD_CONFIG.packageName,
        versionName: BUILD_CONFIG.versionName,
        versionCode: BUILD_CONFIG.versionCode,
        main: BUILD_CONFIG.mainScript,
        icon: 'icon.png',  // 需要用户自己提供
        permissions: [
            'android.permission.READ_EXTERNAL_STORAGE',
            'android.permission.WRITE_EXTERNAL_STORAGE',
            'android.permission.INTERNET',
            'android.permission.ACCESS_NETWORK_STATE',
            'android.permission.SYSTEM_ALERT_WINDOW'
        ],
        // 无障碍服务配置
        accessibility: {
            enabled: true,
            description: '元梦之星自动化脚本需要无障碍服务来自动执行任务'
        }
    };

    files.write(outputDir + 'package.json', JSON.stringify(config, null, 2));
}

/**
 * 创建项目信息
 */
function createProjectInfo(outputDir) {
    const info = '// 项目信息\n' +
        '// 应用名称: ' + BUILD_CONFIG.appName + '\n' +
        '// 包名: ' + BUILD_CONFIG.packageName + '\n' +
        '// 版本: ' + BUILD_CONFIG.versionName + '\n' +
        '//\n' +
        '// 打包步骤:\n' +
        '// 1. 确保已安装 Auto.js 4.1.1 及打包插件\n' +
        '// 2. 在 Auto.js 中打开此目录\n' +
        '// 3. 长按 main.js 文件\n' +
        '// 4. 选择"打包成应用"\n' +
        '// 5. 填写应用信息并打包\n' +
        '//\n' +
        '// 注意事项:\n' +
        '// - 打包前确保 assets/images 目录有截图模板\n' +
        '// - 首次运行需要授予截图权限\n' +
        '// - 需要开启无障碍服务\n';

    files.write(outputDir + 'README.txt', info);
}

// 执行构建
build();
