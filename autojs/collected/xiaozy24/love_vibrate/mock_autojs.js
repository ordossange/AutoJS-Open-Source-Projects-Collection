// 为了在Node电脑端运行和测试Auto.js的脚本，我们做一些简单的API全局Mock
if (typeof global !== 'undefined') {
    if (!global.storages) {
        global.storages = {
            create: function(name) {
                return {
                    _data: {},
                    get: function(key, def) {
                        return this._data[key] !== undefined ? this._data[key] : def;
                    },
                    put: function(key, val) {
                        this._data[key] = val;
                    },
                    remove: function(key) {
                        delete this._data[key];
                    }
                };
            }
        };
    }

    if (!global.device) {
        global.device = {
            vibrate: function(ms) {
                console.log("[Mock] 手机振动了 " + ms + " 毫秒");
            }
        };
    }

    if (!global.files) {
        const fs = require('fs');
        const path = require('path');
        global.files = {
            path: function(relativePath) {
                return path.join(__dirname, relativePath);
            },
            append: function(p, t) {
                fs.appendFileSync(p, t, 'utf8');
            },
            exists: function(p) {
                return fs.existsSync(p);
            },
            read: function(p) {
                return fs.readFileSync(p, 'utf8');
            },
            write: function(p, text) {
                fs.writeFileSync(p, text, 'utf8');
            }
        };
    }
}
