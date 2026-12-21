/**
 * 路径工具模块
 * 负责解析项目根目录，并提供项目内相对路径的拼接能力。
 * 不依赖任何其它自定义模块，属于最底层工具。
 */

let _ROOT_MARKERS = ['project.json', 'main.js'];
let _cachedRoot = null;

function isProjectRoot(dir) {
    for (let i = 0; i < _ROOT_MARKERS.length; i++) {
        if (files.exists(dir + '/' + _ROOT_MARKERS[i])) { return true; }
    }
    return false;
}

function getProjectRoot() {
    if (_cachedRoot) { return _cachedRoot; }

    let current = String(files.cwd()).replace(/\\/g, '/').replace(/\/+$/, '');
    let cursor = current;

    for (let depth = 0; depth < 10; depth++) {
        if (isProjectRoot(cursor)) {
            _cachedRoot = cursor;
            return _cachedRoot;
        }
        let lastSlash = cursor.lastIndexOf('/');
        if (lastSlash <= 0) { break; }
        cursor = cursor.substring(0, lastSlash);
    }

    _cachedRoot = current;
    return _cachedRoot;
}

function resolve(relativePath) {
    let clean = String(relativePath || '').replace(/\\/g, '/').replace(/^\/+/, '');
    return getProjectRoot() + (clean ? '/' + clean : '');
}

function ensureDirExists(dirPath) {
    try {
        if (files.exists(dirPath)) { return true; }
        files.createWithDirs(dirPath + '/.placeholder');
        if (files.exists(dirPath + '/.placeholder')) { files.remove(dirPath + '/.placeholder'); }
        return files.exists(dirPath);
    } catch (e) {
        console.error('[path-util] 创建目录失败: ' + dirPath + ', 原因: ' + e);
        return false;
    }
}

function setProjectRoot(root) {
    _cachedRoot = String(root).replace(/\\/g, '/').replace(/\/+$/, '');
}

module.exports = {
    getProjectRoot: getProjectRoot,
    resolve: resolve,
    ensureDirExists: ensureDirExists,
    setProjectRoot: setProjectRoot,
};