// 3-Tally Sheet device regression (roadmap P2.9): every method of appendix B through the host's `xlsx` module, plus the
// performance baselines of appendix F. Run by .python/device_regression.py, which pushes this file, its configuration
// and the samples to /sdcard/Download/tally-regression and reads result.json (result.json.part while running). Each
// check records PASS / FAIL / INFO with its key values and its time in ms.
// 1.1.0 (P13.4) adds the parts ods, fill (the four template kinds), chart, render and perf11 (the baselines of 1.1.0).
// zh-CN: 3-Tally Sheet 设备回归 (路线图 P2.9): 经宿主的 `xlsx` 模块覆盖附录 B 的每个方法, 另测附录 F 的性能基线. 由
// .python/device_regression.py 运行: 它把本文件, 配置与样例推送到 /sdcard/Download/tally-regression, 读取 result.json
// (运行中为 result.json.part). 每项检查记录 PASS / FAIL / INFO, 关键数值与耗时 (毫秒).
// 1.1.0 (P13.4) 新增 ods, fill (四类模板), chart, render 与 perf11 (1.1.0 的基线) 几部分.

var DIR = '/sdcard/Download/tally-regression', DATA = DIR + '/data', WORK = DIR + '/work', OUT = DIR + '/result.json';
var CONFIG = JSON.parse(files.read(DIR + '/device-regression.config.json'));
var PARTS = {};
CONFIG.parts.forEach(function (p) { PARTS[p] = true; });
var r = { results: [], current: null, startedAt: Date.now() };
files.ensureDir(WORK + '/.keep');

// Steps run one after another; a step returns a detail (PASS), info(text) (INFO), a Promise of either, or throws (FAIL).
// zh-CN: 步骤依次运行; 步骤返回详情 (PASS), info(text) (INFO), 二者之一的 Promise, 或抛出异常 (FAIL).
var queue = [];
function Info(text) { this.text = text; }
function info(text) { return new Info(text); }
function brief(e) {
    return { code: e && e.code !== undefined && e.code !== null ? String(e.code) : null, message: String((e && e.message) || e).slice(0, 240) };
}
function describe(e) { var b = brief(e); return (b.code ? '[' + b.code + '] ' : '') + b.message; }
function save(done) { files.write(OUT + (done ? '' : '.part'), JSON.stringify(r)); }
function record(status, name, detail, ms) {
    r.results.push({ status: status, name: name, detail: detail === undefined || detail === null ? '' : String(detail).slice(0, 400), ms: ms });
    save(false);
}
function add(part, name, fn) {
    if (part === null || PARTS[part]) queue.push({ name: part ? part + '.' + name : name, fn: fn });
}
function settle(step, value, started) {
    var ms = Date.now() - started;
    if (value instanceof Info) record('INFO', step.name, value.text, ms);
    else record('PASS', step.name, value === undefined || value === null ? '' : typeof value === 'string' ? value : JSON.stringify(value), ms);
    setTimeout(next, 0);
}
function next() {
    if (!queue.length) { finish(); return; }
    var step = queue.shift(), started = Date.now(), value;
    r.current = step.name;
    save(false);
    try { value = step.fn(); } catch (e) { record('FAIL', step.name, describe(e), Date.now() - started); setTimeout(next, 0); return; }
    if (value && typeof value.then === 'function') {
        value.then(function (v) { settle(step, v, started); }, function (e) { record('FAIL', step.name, describe(e), Date.now() - started); setTimeout(next, 0); });
    } else settle(step, value, started);
}
var keepAlive = setInterval(function () {}, 1000);
function finish() {
    r.current = null;
    r.finishedAt = Date.now();
    save(true);
    clearInterval(keepAlive);
    setTimeout(function () { exit(); }, 300);
}

function fail(message) { throw new Error(message); }
function ok(condition, message) { if (!condition) fail(message); }
function json(value) { return JSON.stringify(value); }
function eq(actual, expected, what) {
    var a = json(actual), b = json(expected);
    if (a !== b) fail(what + ': expected ' + b + ', got ' + a);
}
function codeOf(fn) {
    try { fn(); return 'no error'; } catch (e) { return e && e.code ? String(e.code) : 'not an XlsxError: ' + String((e && e.message) || e).slice(0, 120); }
}
function expectCode(code, fn, what) {
    var got = codeOf(fn);
    if (got !== code) fail(what + ': expected ' + code + ', got ' + got);
    return code;
}
function rejection(promise) {
    return promise.then(function () { return 'resolved'; }, function (e) { return e && e.code ? String(e.code) : 'not an XlsxError: ' + String((e && e.message) || e).slice(0, 120); });
}
function later(ms, fn) { return new Promise(function (resolve) { setTimeout(resolve, ms); }).then(fn); }
function waitUntil(condition, timeoutMs) {
    var started = Date.now();
    return new Promise(function (resolve, reject) {
        (function poll() {
            var done;
            try { done = condition(); } catch (e) { reject(e); return; }
            if (done) { resolve(Date.now() - started); return; }
            if (Date.now() - started >= timeoutMs) { reject(new Error('condition not met within ' + timeoutMs + ' ms')); return; }
            setTimeout(poll, 200);
        })();
    });
}
function column(rows, index) { return rows.map(function (row) { return row[index]; }); }
function withBook(path, options, fn) { var wb = xlsx.open(path, options || {}); try { return fn(wb, wb.sheet(1)); } finally { wb.close(); } }
function styleOf(sheet, ref) { var d = sheet.cell(ref, { cells: true }); return d ? json(d.style === undefined ? null : d.style) : null; }
function remove(path) { if (files.exists(path)) files.remove(path); }
function chinese(codes) { return String.fromCharCode.apply(null, codes); }
// A host before the batch 5 contract rejects the new keys as unknown options. zh-CN: 批次 5 契约之前的宿主把新键当作未知选项拒绝.
function unknownKey(e, key) { return e && String(e.code) === 'INVALID_ARGUMENT' && String(e.message).indexOf(key) >= 0 && /unknown|not supported|unsupported|unexpected/i.test(String(e.message)); }

var HEAD = ['name', 'qty', 'price', 'ok'];
var FRUITS = [['Apple', 3, 1.5, true], ['Banana', 12, 0.25, false], ['Cherry', 7, 4, true]];
var BASE = WORK + '/base.xlsx';
// A csv keeps booleans as the text TRUE / FALSE; parseBooleans defaults to false (D72). zh-CN: csv 把布尔写成文本 TRUE / FALSE, parseBooleans 默认 false (D72).
function csvText(rows) { return rows.map(function (row) { return row.map(function (v) { return typeof v === 'boolean' ? (v ? 'TRUE' : 'FALSE') : v; }); }); }
var NAME = chinese([0x540d, 0x79f0]), QTY = chinese([0x6570, 0x91cf]), APPLE = chinese([0x82f9, 0x679c]), BANANA = chinese([0x9999, 0x8549]);

add(null, 'available', function () { ok(xlsx.isAvailable() === true, 'xlsx.isAvailable() is not true'); return 'true'; });

// The first open in a fresh plugin process (the runner force-stops the plugin; isAvailable has bound it). zh-CN: 新插件进程中的首次打开.
add('perf', 'firstOpen', function () {
    var wb = xlsx.open(DATA + '/multi-sheet.xlsx');
    var names = wb.sheetNames();
    wb.close();
    return names.length + ' sheets';
});
add('perf', 'secondOpen', function () { var wb = xlsx.open(DATA + '/multi-sheet.xlsx'); wb.sheetNames(); wb.close(); return 'warm'; });

add(null, 'setup', function () {
    var res = xlsx.writeAll(BASE, { Fruits: [HEAD].concat(FRUITS), Other: [['k', 'v'], ['a', 1], ['b', 2]] });
    eq(res.sheets.map(function (s) { return s.name; }), ['Fruits', 'Other'], 'sheets');
    return { sizeBytes: res.sizeBytes };
});

// --- viewer (B.5): early, while AutoJs6 is still in front. zh-CN: 趁 AutoJs6 仍在前台, 放在前面.
var viewer = { events: [] };
var VIEW_ROWS = [{ name: 'Apple', total: 12.5 }, { name: 'Banana', total: 3 }];
function viewerEvents(session, label) {
    session.on('close', function (e) { viewer.events.push(label + ':close:' + (e && e.reason)); });
    session.on('select', function (e) { viewer.events.push(label + ':select:' + (e && e.row)); });
    return session;
}
add('viewer', 'view', function () {
    viewer.a = viewerEvents(xlsx.view(VIEW_ROWS, { title: 'Regression', columns: [{ key: 'name', title: 'Name', width: 160 }, { key: 'total', align: 'right' }], selectable: 'row' }), 'a');
    return waitUntil(function () { return viewer.a.state().visible; }, 20000).then(function (ms) { return 'visible after ' + ms + ' ms'; });
});
add('viewer', 'state', function () {
    var s = viewer.a.state();
    eq([s.rows, s.cols, s.visible, !!s.token], [2, 2, true, true], 'rows, cols, visible, token');
    return { sheet: s.sheet, row: s.row, col: s.col };
});
add('viewer', 'update', function () {
    viewer.a.update(VIEW_ROWS.concat([{ name: 'Cherry', total: 7 }]));
    return waitUntil(function () { return viewer.a.state().rows === 3; }, 5000).then(function (ms) { return 'rows 3 after ' + ms + ' ms'; });
});
add('viewer', 'select', function () {
    viewer.a.select(3);
    return waitUntil(function () { return viewer.a.state().row === 3; }, 5000).then(function () {
        ok(viewer.events.indexOf('a:select:3') < 0, 'select() must not emit a select event');
        return 'row 3';
    });
});
// Q36 (b): xlsx.view while a viewer is visible takes it over (the host is not in front now). zh-CN: 查看器可见时再次 xlsx.view 直接接管.
add('viewer', 'replace', function () {
    try {
        viewer.b = viewerEvents(xlsx.view([{ name: 'Kiwi', total: 1 }], { title: 'Replacement' }), 'b');
    } catch (e) {
        if (String(e.code) === 'UI_REQUIRES_FOREGROUND' && CONFIG.replace === false) return info('UI_REQUIRES_FOREGROUND: the plugin or the host does not take over a visible viewer yet (Q36 (b))');
        throw e;
    }
    var visible = viewer.b.state().visible;
    return waitUntil(function () { return viewer.events.indexOf('a:close:replaced') >= 0; }, 5000).then(function (ms) {
        ok(visible === true, 'the new session is not visible at once');
        expectCode('SESSION_CLOSED', function () { viewer.a.state(); }, 'the replaced session');
        return 'replaced after ' + ms + ' ms, rows ' + viewer.b.state().rows;
    });
});
add('viewer', 'close', function () {
    var last = viewer.b || viewer.a, label = viewer.b ? 'b' : 'a';
    last.close({ finish: true });
    return waitUntil(function () { return viewer.events.indexOf(label + ':close:finished') >= 0; }, 5000).then(function (ms) {
        expectCode('SESSION_CLOSED', function () { last.state(); }, 'the finished session');
        return 'finished after ' + ms + ' ms; events ' + viewer.events.join(',');
    });
});

// --- read (B.1, B.2, B.6). zh-CN: 读取.
add('read', 'info', function () {
    var x = xlsx.info(BASE);
    eq([x.format, x.encrypted, x.sheets.length, x.sheets[0].name, x.sheets[0].rows, x.sheets[0].cols, x.sheets[0].hidden], ['xlsx', false, 2, 'Fruits', 4, 4, false], 'format, encrypted, sheets, name, rows, cols, hidden');
    return { dimension: x.sheets[0].dimension, sizeBytes: x.sizeBytes, dateSystem: x.dateSystem };
});
add('read', 'sheetNames', function () { eq(xlsx.sheetNames(BASE), ['Fruits', 'Other'], 'names'); return 'Fruits, Other'; });
add('read', 'read', function () {
    var rows = xlsx.read(BASE);
    eq(rows, [HEAD].concat(FRUITS), 'rows');
    eq(xlsx.read(BASE, { sheet: 'Other' })[1], ['a', 1], 'sheet by name');
    eq(xlsx.read(BASE, { sheet: 2 })[2], ['b', 2], 'sheet by index');
    return rows.length + ' rows';
});
add('read', 'options', function () {
    var objects = xlsx.read(BASE, { header: true });
    eq([objects.length, objects[0].name, objects[1].qty, objects[2].ok], [3, 'Apple', 12, true], 'header objects');
    eq(xlsx.read(BASE, { range: 'A2:B3' }), [['Apple', 3], ['Banana', 12]], 'range');
    eq(xlsx.read(BASE, { limit: 2 }).length, 2, 'limit');
    eq(xlsx.read(BASE, { from: 3, to: 4 }), FRUITS.slice(1), 'from / to');
    var cell = xlsx.read(BASE, { cells: true, range: 'B2:B2' })[0][0];
    eq([cell.t, cell.v, cell.ref], ['n', 3, 'B2'], 'cell detail');
    eq(xlsx.read(BASE, { formatted: true, range: 'C2:C2' })[0][0], '1.5', 'formatted');
    return 'header, range, limit, from / to, cells, formatted';
});
add('read', 'readAll', function () {
    var all = xlsx.readAll(BASE);
    eq(Object.keys(all), ['Fruits', 'Other'], 'keys');
    eq(all.Other.length, 3, 'Other rows');
    return 'Fruits 4, Other 3';
});
add('read', 'fixtures', function () {
    return ['multi-sheet.xlsx', 'multi-sheet.xls', 'minimal.xlsx', 'sales.csv'].map(function (name) {
        var x = xlsx.info(DATA + '/' + name), all = xlsx.readAll(DATA + '/' + name), cells = 0;
        Object.keys(all).forEach(function (key) { all[key].forEach(function (row) { cells += row.length; }); });
        ok(x.sheets.length > 0 && cells > 0, name + ' is empty');
        return name + ' ' + x.format + ' ' + x.sheets.length + ' sheets ' + cells + ' cells';
    }).join('; ');
});
add('read', 'errors', function () {
    expectCode('FILE_NOT_FOUND', function () { xlsx.read(WORK + '/missing.xlsx'); }, 'missing file');
    expectCode('SHEET_NOT_FOUND', function () { xlsx.read(BASE, { sheet: 'Nope' }); }, 'missing sheet');
    expectCode('INVALID_ARGUMENT', function () { xlsx.read(BASE, { bogus: 1 }); }, 'unknown option');
    // The magic number decides, not the extension (D33): text named .xlsx is read as csv, a zip that is no workbook fails.
    // zh-CN: 由魔数而不是扩展名决定 (D33): 名为 .xlsx 的文本按 csv 读, 不是工作簿的 zip 报错.
    files.write(WORK + '/text.xlsx', 'not a workbook');
    eq(xlsx.read(WORK + '/text.xlsx'), [['not a workbook']], 'text named .xlsx');
    files.write(WORK + '/broken.xlsx', String.fromCharCode(0x50, 0x4b, 3, 4) + 'not a workbook');
    var broken = codeOf(function () { xlsx.read(WORK + '/broken.xlsx'); });
    ok(broken === 'INVALID_FILE', 'broken zip: ' + broken);
    var e = null;
    try { xlsx.read(BASE, { sheet: 'Nope' }); } catch (x) { e = x; }
    ok(e instanceof xlsx.XlsxError && e.name === 'XlsxError', 'not an instance of xlsx.XlsxError');
    return 'FILE_NOT_FOUND, SHEET_NOT_FOUND, INVALID_ARGUMENT, ' + broken + ', instanceof XlsxError';
});
add('read', 'workbook', function () {
    return withBook(BASE, null, function (wb) {
        eq([wb.format, wb.mode, wb.info().sheets.length], ['xlsx', 'full', 2], 'format, mode, info');
        eq(wb.sheetNames(), ['Fruits', 'Other'], 'sheetNames');
        var s = wb.sheet('Fruits');
        ok(wb.sheet('Fruits') === s, 'sheet() returns a new object for the same sheet');
        eq([s.name, s.index, s.rows, s.cols, s.dimension], ['Fruits', 1, 4, 4, 'A1:D4'], 'name, index, rows, cols, dimension');
        eq(s.read({ header: true }).length, 3, 'sheet.read');
        eq([s.cell('A2'), s.cell(3, 2), s.cell('D3', { cells: true }).t], ['Apple', 12, 'b'], 'cell');
        var found = s.find('an');
        eq(found.map(function (f) { return f.ref; }), ['A3'], 'find');
        return 'Fruits A1:D4';
    });
});
add('read', 'closed', function () {
    var wb = xlsx.open(BASE);
    wb.close();
    ok(wb.isClosed === true, 'isClosed');
    var code = codeOf(function () { wb.sheetNames(); });
    ok(code !== 'no error', 'a closed workbook still answers');
    return 'after close: ' + code;
});

// --- stream (B.2 mode stream, B.3 eachRow). zh-CN: 流式.
add('stream', 'eachRow', function () {
    return withBook(BASE, { mode: 'stream' }, function (wb, s) {
        eq(wb.mode, 'stream', 'mode');
        var starts = [], seen = [];
        var count = s.eachRow(function (rows, start) { starts.push(start); seen = seen.concat(rows); }, { batch: 2 });
        eq([count, starts], [4, [1, 3]], 'count, batch starts');
        eq(seen, [HEAD].concat(FRUITS), 'rows');
        return 'batches at ' + starts.join(', ');
    });
});
add('stream', 'options', function () {
    return withBook(BASE, { mode: 'stream' }, function (wb, s) {
        var objects = [];
        s.eachRow(function (rows) { objects = objects.concat(rows); }, { header: true });
        eq(objects.map(function (o) { return o.name; }), ['Apple', 'Banana', 'Cherry'], 'header objects');
        var stopped = s.eachRow(function () { return false; }, { batch: 1 });
        eq(stopped, 1, 'returning false stops');
        var ranged = [];
        s.eachRow(function (rows) { ranged = ranged.concat(rows); }, { from: 2, to: 3, range: 'A2:B4' });
        eq(ranged, [['Apple', 3], ['Banana', 12]], 'from / to / range');
        eq(s.dimension, 'A1:D4', 'dimension');
        return 'header, stop, from / to / range';
    });
});
add('stream', 'readOnly', function () {
    return withBook(BASE, { mode: 'stream' }, function (wb, s) {
        expectCode('READ_ONLY', function () { s.set('A1', 'x'); }, 'set');
        expectCode('READ_ONLY', function () { wb.addSheet('X'); }, 'addSheet');
        return 'READ_ONLY';
    });
});
add('stream', 'async', function () {
    var wb = xlsx.open(BASE, { mode: 'stream' }), seen = 0;
    return wb.sheet(1).eachRowAsync(function (rows) { seen += rows.length; }, { batch: 1 }).then(function (count) {
        wb.close();
        eq([count, seen], [4, 4], 'eachRowAsync count');
        return 'eachRowAsync 4 rows';
    }, function (e) { wb.close(); throw e; });
});

// --- write and styles (B.1 write / writeAll / append, B.2, B.3, B.4, B.7). zh-CN: 写入与样式.
var STYLES = { header: { font: { bold: true }, fill: '#DDEBF7' }, body: { border: 'thin' }, columns: { C: { numFmt: '0.00' } } };
add('write', 'write', function () {
    var path = WORK + '/write.xlsx';
    var res = xlsx.write(path, FRUITS, { header: HEAD, styles: STYLES, columnWidths: 'auto', rowHeights: { 1: 24 }, merges: ['F1:G1'], freeze: { rows: 1 }, autoFilter: 'A1:D4' });
    eq([res.format, res.sheets[0].rows, res.sheets[0].cols, res.warnings.length], ['xlsx', 4, 4, 0], 'result');
    eq(xlsx.read(path, { range: 'A1:D4' }), [HEAD].concat(FRUITS), 'read back');
    return withBook(path, null, function (wb, s) {
        ok(styleOf(s, 'A1') !== styleOf(s, 'A2'), 'header and body share a style');
        ok(s.merges().indexOf('F1:G1') >= 0, 'merges ' + json(s.merges()));
        return { a1: styleOf(s, 'A1'), a2: styleOf(s, 'A2'), c2: styleOf(s, 'C2') };
    });
});
add('write', 'writeAllAndXls', function () {
    var xls = WORK + '/write.xls';
    var res = xlsx.writeAll(xls, { One: [HEAD].concat(FRUITS), Two: [['x'], [1]] });
    eq([res.format, res.sheets.length], ['xls', 2], 'xls result');
    eq(xlsx.read(xls, { sheet: 'One' }), [HEAD].concat(FRUITS), 'xls read back');
    var objects = WORK + '/objects.xlsx';
    xlsx.write(objects, [{ a: 1, b: 'x' }, { a: 2, b: 'y' }]);
    eq(xlsx.read(objects), [['a', 'b'], [1, 'x'], [2, 'y']], 'object rows');
    return 'xls 2 sheets, object rows';
});
add('write', 'append', function () {
    var path = WORK + '/append.xlsx', created = WORK + '/created-by-append.xlsx';
    xlsx.write(path, [HEAD].concat(FRUITS));
    var res = xlsx.append(path, [['Date', 1, 2, false]], { styles: { body: { font: { italic: true } } } });
    eq(res.sheets[0].rows, 5, 'rows after append');
    eq(xlsx.read(path)[4], ['Date', 1, 2, false], 'appended row');
    remove(created);
    expectCode('FILE_NOT_FOUND', function () { xlsx.append(created, [['x']]); }, 'append to a missing file');
    xlsx.append(created, [['x', 1]], { createIfMissing: true });
    eq(xlsx.read(created), [['x', 1]], 'createIfMissing');
    return 'xlsx append, createIfMissing';
});
add('write', 'workbook', function () {
    var path = WORK + '/created.xlsx', wb = xlsx.create({ sheet: 'Main' });
    try {
        eq([wb.format, wb.mode, wb.sheetNames()], ['xlsx', 'full', ['Main']], 'created');
        var s = wb.sheet('Main');
        eq(s.setRows(1, [HEAD].concat(FRUITS)), 4, 'setRows');
        s.set('E1', 'note');
        s.set('E2', { v: 9, style: { font: { color: '#C00000' } } });
        eq(s.append([['Date', 1, 2, false]]), 1, 'append');
        s.insertRows(2, 1);
        eq(s.rows, 6, 'insertRows');
        s.deleteRows(2, 1);
        s.insertColumns(1, 1);
        eq(s.cell('B2'), 'Apple', 'insertColumns');
        s.deleteColumns(1, 1);
        s.clear('E1:E1');
        ok(s.cell('E1') === null || s.cell('E1') === undefined || s.cell('E1') === '', 'clear');
        s.sort(2, { desc: true, hasHeader: true, range: 'A1:D5' });
        eq(column(s.read({ range: 'A2:A5' }), 0), ['Banana', 'Cherry', 'Apple', 'Date'], 'sort by qty desc');
        var id = wb.createStyle({ font: { bold: true, size: 12 }, fill: '#FFF2CC', align: 'center', border: 'medium' });
        ok(typeof id === 'number', 'createStyle id ' + id);
        s.setStyle('A1:D1', id);
        s.setColumnWidth('A', 18);
        s.setColumnWidth(2, 'auto');
        s.setRowHeight(1, 22);
        s.merge('A8:B8');
        ok(s.merges().indexOf('A8:B8') >= 0, 'merge');
        s.unmerge('A8:B8');
        ok(s.merges().indexOf('A8:B8') < 0, 'unmerge');
        s.freeze(1, 1);
        s.autoFilter('A1:D5');
        s.setHyperlink('A7', 'https://github.com/SuperMonster003/AutoJs6', { label: 'AutoJs6' });
        s.setComment('B2', 'checked', { author: 'regression' });
        s.addImage(DATA + '/pixel.png', { from: 'F2', width: 32, height: 32 });
        wb.addSheet('Extra');
        wb.renameSheet('Extra', 'Renamed');
        wb.copySheet('Main', 'Copy');
        wb.moveSheet('Copy', 1);
        eq(wb.sheetNames(), ['Copy', 'Main', 'Renamed'], 'add, rename, copy, move');
        wb.setSheetHidden('Renamed', true);
        wb.removeSheet('Copy');
        var res = wb.save(path);
        eq(res.sheets.map(function (x) { return x.name; }), ['Main', 'Renamed'], 'saved sheets');
    } finally { wb.close(); }
    var x = xlsx.info(path);
    eq([x.sheets.length, x.sheets[1].hidden], [2, true], 'hidden sheet');
    return withBook(path, null, function (book, s) {
        eq(s.cell('A7', { cells: true }).text || s.cell('A7'), 'AutoJs6', 'hyperlink label');
        eq(s.rows >= 5, true, 'rows');
        return { a1: styleOf(s, 'A1'), sizeBytes: res0(path) };
    });
});
function res0(path) { return files.exists(path) ? new java.io.File(path).length() : -1; }
add('write', 'writer', function () {
    var path = WORK + '/writer.xlsx', w = xlsx.createWriter(path, { sheet: 'First', header: ['id', 'value'], columnWidths: { A: 8 }, freeze: { rows: 1 } });
    w.addRow([1, 'a']);
    w.addRow({ id: 2, value: 'b' }, { style: { font: { bold: true } } });
    w.addRows([[3, 'c'], [4, 'd']]);
    eq([w.format, w.rowCount], ['xlsx', 4], 'format, rowCount');
    w.addSheet('Second', { header: ['x'] });
    w.addRow([9]);
    var res = w.close();
    eq(res.sheets.map(function (s) { return s.name + ':' + s.rows; }), ['First:5', 'Second:2'], 'sheets');
    eq(xlsx.read(path, { sheet: 'First' })[2], [2, 'b'], 'object row');
    var aborted = WORK + '/aborted.xlsx', a = xlsx.createWriter(aborted);
    a.addRow([1]);
    a.abort();
    ok(!files.exists(aborted), 'abort left a file');
    var csv = WORK + '/writer.csv', c = xlsx.createWriter(csv, { header: ['k', 'v'] });
    c.addRows([['a', 1], ['b', 2]]);
    c.close();
    eq(xlsx.read(csv), [['k', 'v'], ['a', 1], ['b', 2]], 'csv writer');
    return 'xlsx 2 sheets, abort, csv';
});

// --- formulas (D14, D64). zh-CN: 公式.
var FORMULA_ROWS = [['Item', 'Qty', 'Price', 'Total'], ['Pen', 3, 1.5, { f: 'B2*C2' }], ['Book', 2, 12, { f: 'B3*C3' }]];
add('formula', 'evaluate', function () {
    var path = WORK + '/formula.xlsx';
    xlsx.write(path, FORMULA_ROWS);
    eq(column(xlsx.read(path, { range: 'D2:D3' }), 0), [4.5, 24], 'evaluated totals');
    return withBook(path, null, function (wb, s) { eq(s.cell('D2', { cells: true }).f, 'B2*C2', 'formula text'); return 'totals 4.5, 24'; });
});
add('formula', 'deferred', function () {
    var path = WORK + '/deferred.xlsx', out = WORK + '/recalc.xlsx';
    xlsx.write(path, FORMULA_ROWS, { evaluate: false });
    var before = column(xlsx.read(path, { range: 'D2:D3', blankRows: true }), 0);
    ok(json(before) !== json([4.5, 24]), 'evaluate: false still cached values ' + json(before));
    var res = xlsx.recalc(path, { output: out });
    eq(column(xlsx.read(out, { range: 'D2:D3' }), 0), [4.5, 24], 'recalc output');
    return { before: before, recalc: res.sheets[0].rows };
});
add('formula', 'workbook', function () {
    var path = WORK + '/formula-edit.xlsx';
    xlsx.write(path, FORMULA_ROWS);
    var wb = xlsx.open(path);
    try {
        var s = wb.sheet(1);
        s.set('B2', 10);
        wb.recalc();
        eq(s.cell('D2'), 15, 'after recalc');
        s.set('D4', { f: 'SUM(D2:D3)' });
        wb.save();
    } finally { wb.close(); }
    eq(xlsx.read(path, { range: 'D4:D4' })[0][0], 39, 'saved sum');
    var text = WORK + '/formula-text.xlsx';
    xlsx.write(text, [[1, 2, '=A1+B1']], { formulas: true });
    eq(xlsx.read(text)[0][2], 3, 'formulas: true');
    xlsx.write(text, [[1, 2, '=A1+B1']]);
    eq(xlsx.read(text)[0][2], '=A1+B1', 'a string by default');
    return 'recalc 15, sum 39, formulas option';
});
add('formula', 'error', function () {
    var path = WORK + '/formula-bad.xlsx';
    var code = codeOf(function () { xlsx.write(path, [[{ f: 'SUM(' }]]); });
    ok(code === 'FORMULA_ERROR' || code === 'INVALID_ARGUMENT', 'unparsable formula: ' + code);
    return code;
});

// --- conditional formats and data validation (B.7, D84 - D86). zh-CN: 条件格式与数据有效性.
add('rules', 'rules', function () {
    var path = WORK + '/rules.xlsx';
    xlsx.write(path, [HEAD].concat(FRUITS).concat([['Apple', 5, 2, false]]));
    var wb = xlsx.open(path);
    try {
        var s = wb.sheet(1);
        [['B2:B5', { type: 'cellIs', operator: 'gt', value: 5, style: { font: { color: '#C00000', bold: true } } }],
            ['B2:B5', { type: 'cellIs', operator: 'between', value: 1, value2: 4, style: { fill: '#FFEB9C' } }],
            ['A2:A5', { type: 'expression', formula: '$D2=FALSE', style: { font: { italic: true } } }],
            ['C2:C5', { type: 'top10', rank: 2, style: { fill: '#C6EFCE' } }],
            ['A2:A5', { type: 'duplicateValues', style: { fill: '#FFC7CE' } }],
            ['C2:C5', { type: 'colorScale', colors: ['#F8696B', '#FFEB84', '#63BE7B'] }],
            ['B2:B5', { type: 'dataBar', color: '#638EC6' }],
            ['C2:C5', { type: 'iconSet', set: '3Arrows' }]].forEach(function (rule) { s.addConditionalFormat(rule[0], rule[1]); });
        s.addValidation('A2:A9', { type: 'list', values: ['Apple', 'Banana', 'Cherry'], showDropdown: true });
        s.addValidation('B2:B9', { type: 'whole', operator: 'between', min: 0, max: 999, error: { title: 'Qty', text: '0-999', style: 'stop' } });
        s.addValidation('C2:C9', { type: 'decimal', operator: 'ge', min: 0, prompt: { title: 'Price', text: '>= 0' } });
        s.addValidation('E2:E9', { type: 'custom', formula: 'LEN(E2)<10' });
        eq([s.conditionalFormats().length, s.validations().length], [8, 4], 'counts');
        wb.save();
    } finally { wb.close(); }
    return withBook(path, null, function (book, s) {
        eq([s.conditionalFormats().length, s.validations().length], [8, 4], 'counts after reopening');
        var removed = s.clearRules('E2:E9');
        eq(removed, 1, 'clearRules');
        return { formats: 8, validations: 4, cleared: removed, first: s.conditionalFormats()[0].rule.type };
    });
});
add('rules', 'xls', function () {
    var path = WORK + '/rules.xls';
    xlsx.write(path, [HEAD].concat(FRUITS));
    var wb = xlsx.open(path);
    try {
        var s = wb.sheet(1);
        s.addConditionalFormat('B2:B4', { type: 'cellIs', operator: 'gt', value: 5, style: { font: { bold: true } } });
        s.addValidation('B2:B4', { type: 'whole', operator: 'between', min: 0, max: 99 });
        var unsupported = codeOf(function () { s.addConditionalFormat('C2:C4', { type: 'dataBar', color: '#638EC6' }); });
        wb.save();
        return withBook(path, null, function (book, x) {
            eq([x.conditionalFormats().length, x.validations().length], [1, 1], 'xls counts');
            return 'cellIs and whole kept, dataBar on xls: ' + unsupported;
        });
    } finally { wb.close(); }
});

// --- csv (D16, Q12, Q25, Q42). zh-CN: csv.
add('csv', 'writeRead', function () {
    var csv = WORK + '/plain.csv', tsv = WORK + '/plain.tsv', semi = WORK + '/semi.csv';
    eq(xlsx.write(csv, [HEAD].concat(FRUITS)).format, 'csv', 'csv format');
    eq(xlsx.read(csv), csvText([HEAD].concat(FRUITS)), 'csv read back');
    eq(xlsx.read(csv, { parseBooleans: true }), [HEAD].concat(FRUITS), 'parseBooleans: true');
    eq(xlsx.write(tsv, [HEAD].concat(FRUITS)).format, 'tsv', 'tsv format');
    eq(files.read(tsv).split('\n')[0].split('\t').length, 4, 'tsv tabs');
    xlsx.write(semi, [['a', 'b;c'], [1, 2]], { delimiter: ';', bom: true });
    var sniffed = xlsx.sniff(semi);
    eq([sniffed.delimiter, sniffed.hasBom], [';', true], 'sniff delimiter and BOM');
    eq(xlsx.read(semi), [['a', 'b;c'], [1, 2]], 'quoted delimiter');
    eq(xlsx.read(csv, { parseNumbers: false })[1][1], '3', 'parseNumbers: false');
    eq(xlsx.read(csv, { parseBooleans: false })[1][3], 'TRUE', 'parseBooleans: false');
    return { sniff: sniffed };
});
add('csv', 'append', function () {
    var csv = WORK + '/append.csv';
    xlsx.write(csv, [['k', 'v'], ['a', 1]]);
    eq(xlsx.append(csv, [['b', 2]]).sheets[0].rows, 3, 'append rows');
    expectCode('INVALID_ARGUMENT', function () { xlsx.append(csv, [['c', 3]], { styles: { body: { font: { bold: true } } } }); }, 'layout options on a csv');
    expectCode('INVALID_ARGUMENT', function () { xlsx.write(WORK + '/locked.csv', [['a']], { password: 'pw' }); }, 'password on a csv');
    xlsx.write(WORK + '/objects.csv', [{ a: 1, b: 'x' }], { header: false });
    eq(xlsx.read(WORK + '/objects.csv'), [[1, 'x']], 'header: false');
    return 'append, layout and password refused, header: false';
});
// Q42 (b): a short GB18030 file without a conclusion falls back to the default csv encoding. zh-CN: 无结论的短 GB18030 文件回落到默认 csv 编码.
add('csv', 'encoding', function () {
    var gb = WORK + '/short-gb18030.csv', utf = WORK + '/short-utf8.csv', rows = [[NAME, QTY], [APPLE, 3]];
    xlsx.write(gb, rows, { encoding: 'GB18030' });
    var sniffed = xlsx.sniff(gb);
    eq(xlsx.read(gb), rows, 'GB18030 without an encoding');
    eq(xlsx.read(gb, { encoding: 'GB18030' }), rows, 'explicit GB18030');
    xlsx.write(utf, [[NAME], [BANANA]], { encoding: 'UTF-8', bom: false });
    eq(xlsx.read(utf), [[NAME], [BANANA]], 'short UTF-8 stays UTF-8');
    var size = new java.io.File(gb).length();
    return { gbBytes: size, sniff: sniffed.encoding, confidence: sniffed.confidence };
});
add('csv', 'convert', function () {
    var csv = WORK + '/plain.csv', xlsxOut = WORK + '/from-csv.xlsx', gbk = WORK + '/to-gbk.csv';
    var res = xlsx.convert(csv, xlsxOut);
    eq([res.format, xlsx.read(xlsxOut)], ['xlsx', csvText([HEAD].concat(FRUITS))], 'csv to xlsx');
    xlsx.toCsv(BASE, gbk, { sheet: 'Fruits', encoding: 'GBK', bom: false });
    eq(xlsx.read(gbk, { encoding: 'GBK' }), csvText([HEAD].concat(FRUITS)), 'toCsv GBK');
    return 'csv -> xlsx, xlsx -> csv (GBK)';
});

// --- encryption (D15, Q16). zh-CN: 加密.
add('crypto', 'encrypt', function () {
    var locked = WORK + '/locked.xlsx', plain = WORK + '/unlocked.xlsx';
    xlsx.encrypt(BASE, locked, { password: 'open' });
    eq(xlsx.info(locked, { password: 'open' }).encrypted, true, 'encrypted');
    expectCode('PASSWORD_REQUIRED', function () { xlsx.read(locked); }, 'no password');
    expectCode('WRONG_PASSWORD', function () { xlsx.read(locked, { password: 'nope' }); }, 'wrong password');
    eq(xlsx.read(locked, { password: 'open' }), [HEAD].concat(FRUITS), 'read with the password');
    xlsx.decrypt(locked, plain, { password: 'open' });
    eq(xlsx.info(plain).encrypted, false, 'decrypted');
    expectCode('INVALID_ARGUMENT', function () { xlsx.encrypt(BASE, WORK + '/x.xlsx'); }, 'encrypt without a password');
    return 'encrypt, PASSWORD_REQUIRED, WRONG_PASSWORD, decrypt';
});
add('crypto', 'save', function () {
    var keep = WORK + '/keep.xlsx', drop = WORK + '/drop.xlsx';
    xlsx.write(keep, [['k', 'v'], ['a', 1]], { password: 'pw' });
    xlsx.write(drop, [['k', 'v'], ['a', 1]], { password: 'pw' });
    var wb = xlsx.open(keep, { password: 'pw' });
    wb.sheet(1).set('B2', 2);
    wb.save();
    wb.close();
    expectCode('PASSWORD_REQUIRED', function () { xlsx.read(keep); }, 'save() keeps the password');
    wb = xlsx.open(drop, { password: 'pw' });
    wb.save({ password: null });
    wb.close();
    eq(xlsx.read(drop), [['k', 'v'], ['a', 1]], 'save({ password: null }) removes it');
    var xls = WORK + '/locked.xls';
    var xlsCode = codeOf(function () { xlsx.write(xls, [['k'], [1]], { password: 'pw' }); });
    var xlsRead = xlsCode === 'no error' ? codeOf(function () { xlsx.read(xls); }) : '-';
    return 'keep, remove; xls write with a password: ' + xlsCode + ', read without: ' + xlsRead;
});

// --- conversion tools (D33, P2.8, Q30, Q31). zh-CN: 转换工具.
add('tools', 'convert', function () {
    var xls = WORK + '/base.xls', back = WORK + '/back.xlsx';
    eq(xlsx.convert(BASE, xls).format, 'xls', 'xlsx to xls');
    eq(xlsx.readAll(xls).Other, [['k', 'v'], ['a', 1], ['b', 2]], 'xls content');
    xlsx.convert(xls, back, { format: 'xlsx' });
    eq(xlsx.read(back), [HEAD].concat(FRUITS), 'xls to xlsx');
    return 'xlsx -> xls -> xlsx';
});
add('tools', 'merge', function () {
    var sheets = WORK + '/merged-sheets.xlsx', rows = WORK + '/merged-rows.xlsx', other = WORK + '/more.xlsx';
    xlsx.write(other, [HEAD, ['Date', 1, 2, false]]);
    // sheetNames names each input; the second sheet of an input gets ' (2)' (D91). zh-CN: sheetNames 按输入命名, 同一输入的第二个 sheet 加 ' (2)' (D91).
    var a = xlsx.merge([BASE, other], sheets, { sheetNames: ['F', 'M'] });
    eq(a.sheets.map(function (s) { return s.name; }), ['F', 'F (2)', 'M'], 'mode sheets');
    xlsx.merge([BASE, other], rows, { mode: 'rows', header: true });
    eq(xlsx.read(rows).length, 5, 'mode rows with one header');
    return 'sheets 3, rows 5';
});
add('tools', 'split', function () {
    var dir = WORK + '/split';
    var bySheet = xlsx.split(BASE, dir + '/sheet', {});
    eq(bySheet.paths.length, 2, 'by sheet');
    var byRows = xlsx.split(BASE, dir + '/rows', { by: { rows: 2 }, sheet: 'Fruits', namePattern: 'part-{index}' });
    eq(byRows.paths.length, 2, 'by rows');
    eq(xlsx.read(byRows.paths[1])[0], HEAD, 'header repeated');
    var byColumn = xlsx.split(BASE, dir + '/column', { by: { column: 'D' }, sheet: 'Fruits' });
    eq(byColumn.paths.length, 2, 'by column (true / false)');
    return { sheet: bySheet.paths.length, rows: byRows.paths.map(function (p) { return files.getName(p); }), column: byColumn.paths.map(function (p) { return files.getName(p); }) };
});
// Q30 (b): header false treats row 1 as data. zh-CN: header 为 false 时第 1 行算数据.
add('tools', 'splitWithoutHeader', function () {
    var res;
    try {
        res = xlsx.split(BASE, WORK + '/split/noheader', { by: { rows: 2 }, sheet: 'Fruits', header: false });
    } catch (e) {
        if (unknownKey(e, 'header')) return info('the host does not accept split({ header }) yet: ' + describe(e));
        throw e;
    }
    eq(res.paths.length, 2, 'ceil(4 / 2) outputs');
    eq(xlsx.read(res.paths[0]), [HEAD, FRUITS[0]], 'row 1 is data');
    eq(xlsx.read(res.paths[1]), FRUITS.slice(1), 'no header repeated');
    return '2 outputs, no header copy';
});
// Q31 (c): outputPassword encrypts the merged output. zh-CN: outputPassword 加密合并的输出.
add('tools', 'mergeOutputPassword', function () {
    var out = WORK + '/merged-locked.xlsx', res;
    try {
        res = xlsx.merge([BASE, WORK + '/more.xlsx'], out, { outputPassword: 'merged' });
    } catch (e) {
        if (unknownKey(e, 'outputPassword')) return info('the host does not accept merge({ outputPassword }) yet: ' + describe(e));
        throw e;
    }
    ok(!res.warnings.some(function (w) { return /password/i.test(w); }), 'password warning ' + json(res.warnings));
    expectCode('PASSWORD_REQUIRED', function () { xlsx.read(out); }, 'merged output without a password');
    eq(xlsx.sheetNames(out, { password: 'merged' }).length, 3, 'sheets with the password');
    expectCode('INVALID_ARGUMENT', function () { xlsx.merge([BASE, WORK + '/more.xlsx'], WORK + '/merged.csv', { mode: 'rows', outputPassword: 'x' }); }, 'csv target');
    return 'encrypted, no warning, csv refused';
});
add('tools', 'dedupe', function () {
    var src = WORK + '/dupes.xlsx', out = WORK + '/deduped.xlsx';
    xlsx.write(src, [HEAD].concat(FRUITS).concat([['Apple', 9, 9, false], ['Banana', 12, 0.25, false]]));
    var res = xlsx.dedupe(src, out, { columns: 'A', keep: 'last', header: true });
    eq(res.removed, 2, 'removed');
    eq(column(xlsx.read(out), 0), ['name', 'Cherry', 'Apple', 'Banana'], 'kept the last');
    eq(xlsx.dedupe(src, WORK + '/deduped-all.xlsx', { columns: ['A', 'B'] }).removed, 1, 'two columns');
    return 'removed 2 by A (last), 1 by A + B';
});

// --- progress and cancellation (Q40, Q43). zh-CN: 进度与取消.
function progressOf(events) {
    return { count: events.length, stages: events.map(function (e) { return e.stage; }).filter(function (s, i, all) { return all.indexOf(s) === i; }), last: events.length ? events[events.length - 1].percent : null };
}
function manyRows(count) {
    var rows = [['id', 'name', 'value']];
    for (var i = 1; i < count; i++) rows.push([i, 'row ' + i, i * 1.5]);
    return rows;
}
add('progress', 'writeAsync', function () {
    var events = [];
    return xlsx.writeAsync(WORK + '/async.xlsx', manyRows(20000), { onProgress: function (e) { events.push({ stage: e.stage, percent: e.percent, current: e.current, total: e.total, opId: e.opId }); } }).then(function (res) {
        var p = progressOf(events);
        eq(res.sheets[0].rows, 20000, 'rows');
        ok(p.count > 0 && p.stages.indexOf('save') >= 0 && p.last === 100, 'progress ' + json(p));
        return p;
    });
});
add('progress', 'closeAsync', function () {
    var events = [], w = xlsx.createWriter(WORK + '/async-writer.xlsx', { header: ['id', 'value'] });
    for (var i = 1; i <= 20000; i++) w.addRow([i, i * 2]);
    return w.closeAsync({ onProgress: function (e) { events.push({ stage: e.stage, percent: e.percent, current: e.current, total: e.total }); } }).then(function (res) {
        var p = progressOf(events);
        eq(res.sheets[0].rows, 20001, 'rows');
        ok(p.count > 0 && p.stages.indexOf('save') >= 0 && p.last === 100, 'progress ' + json(p));
        var max = events.reduce(function (m, e) { return Math.max(m, e.current); }, 0);
        return { count: p.count, last: p.last, maxCurrent: max };
    });
});
add('progress', 'saveAsync', function () {
    var events = [], wb = xlsx.create();
    wb.sheet(1).setRows(1, manyRows(5000));
    return wb.saveAsync(WORK + '/async-save.csv', { onProgress: function (e) { events.push({ stage: e.stage, percent: e.percent }); } }).then(function () {
        wb.close();
        var p = progressOf(events);
        ok(p.count > 0 && p.last === 100, 'progress ' + json(p));
        return p;
    }, function (e) { wb.close(); throw e; });
});
add('progress', 'toolsAsync', function () {
    var merged = [], split = [], converted = [];
    return xlsx.mergeAsync([BASE, WORK + '/async.xlsx'], WORK + '/async-merged.xlsx', { mode: 'rows', onProgress: function (e) { merged.push(e.stage); } })
        .then(function () { return xlsx.splitAsync(WORK + '/async.xlsx', WORK + '/split/async', { by: { rows: 5000 }, onProgress: function (e) { split.push(e.stage); } }); })
        .then(function (res) {
            eq(res.paths.length, 4, 'split outputs');
            return xlsx.convertAsync(WORK + '/async.xlsx', WORK + '/async.csv', { onProgress: function (e) { converted.push(e.stage); } });
        })
        .then(function () {
            ok(merged.length > 0 && split.length > 0 && converted.length > 0, 'progress counts ' + json([merged.length, split.length, converted.length]));
            return { merge: merged.length, split: split.length, convert: converted.length, stages: [merged[0], split[0], converted[0]] };
        });
});
add('progress', 'cancel', function () {
    var out = WORK + '/cancelled.xlsx', promise = xlsx.writeAsync(out, manyRows(100000));
    var early = xlsx.readAsync(BASE), earlyCancelled = early.cancel();
    return later(300, function () { return promise.cancel(); }).then(function (cancelled) {
        return Promise.all([rejection(promise), rejection(early)]).then(function (codes) {
            if (!cancelled) return info('writeAsync of 100000 rows finished before cancel(): ' + codes[0]);
            eq(codes, ['CANCELLED', earlyCancelled ? 'CANCELLED' : 'resolved'], 'rejections');
            ok(!files.exists(out), 'the cancelled output exists');
            return 'writeAsync cancelled after 300 ms, readAsync cancelled at once: ' + earlyCancelled;
        });
    });
});
add('progress', 'syncRefusesOnProgress', function () {
    expectCode('INVALID_ARGUMENT', function () { xlsx.write(WORK + '/x.xlsx', [[1]], { onProgress: function () {} }); }, 'sync onProgress');
    return 'INVALID_ARGUMENT';
});

// --- ods (1.1.0: D17, D240, D241, P7). zh-CN: ods 读写, 流式与加密.
var ODS = WORK + '/fruits.ods', ODS_PASSWORD = 'Tally-ODS-2026';
function lossyOf(warnings) { return warnings.filter(function (w) { return String(w).indexOf('ODS_LOSSY') === 0; }); }
add('ods', 'writeRead', function () {
    var res = xlsx.writeAll(ODS, { Fruits: [HEAD].concat(FRUITS), Other: [['k', 'v'], ['sum', { f: 'SUM(Fruits!B2:B4)' }]] });
    eq(res.format, 'ods', 'format');
    eq(xlsx.sheetNames(ODS), ['Fruits', 'Other'], 'sheetNames');
    eq(xlsx.read(ODS), [HEAD].concat(FRUITS), 'Fruits');
    eq(xlsx.read(ODS, { sheet: 'Other' })[1], ['sum', 22], 'cross-sheet SUM');
    var info = xlsx.info(ODS);
    eq([info.format, info.encrypted], ['ods', false], 'info format, encrypted');
    return { sizeBytes: res.sizeBytes, sheets: info.sheets.map(function (s) { return s.name + ':' + s.rows; }) };
});
add('ods', 'workbook', function () {
    var copy = WORK + '/fruits-edit.ods', mode;
    files.copy(ODS, copy);
    withBook(copy, {}, function (wb, s) {
        eq(wb.format, 'ods', 'format');
        mode = wb.mode;
        s.append([['Durian', 2, 9.5, false]]);
        s.merge('F1:G1');
        s.set('F1', 'merged');
        s.freeze(1, 0);
        wb.save({ evaluate: true });
    });
    eq(xlsx.read(copy, { range: 'A1:D5' }), [HEAD].concat(FRUITS).concat([['Durian', 2, 9.5, false]]), 'rows after save');
    return withBook(copy, {}, function (wb, s) {
        eq(s.merges(), ['F1:G1'], 'merges');
        return { mode: mode, dimension: s.dimension };
    });
});
add('ods', 'lossy', function () {
    var rich = WORK + '/rich.xlsx', out = WORK + '/rich.ods';
    var wb = xlsx.create({ sheet: 'Data' });
    try {
        var s = wb.sheet('Data');
        s.setRows(1, [HEAD].concat(FRUITS));
        s.setHyperlink('A2', 'https://supermonster003.github.io/AutoJs6-Documentation/', { label: 'Apple' });
        s.addValidation('B2:B10', { type: 'whole', operator: 'between', min: 0, max: 100 });
        wb.save(rich);
    } finally {
        wb.close();
    }
    var lossy = lossyOf(xlsx.convert(rich, out).warnings);
    ok(lossy.length > 0, 'no ODS_LOSSY');
    eq(xlsx.read(out), [HEAD].concat(FRUITS), 'values kept');
    return lossy.join(' | ');
});
add('ods', 'stream', function () {
    return withBook(ODS, { mode: 'stream' }, function (wb, s) {
        eq([wb.format, wb.mode], ['ods', 'stream'], 'format, mode');
        var starts = [], seen = [];
        var count = s.eachRow(function (rows, start) { starts.push(start); seen = seen.concat(rows); }, { batch: 2 });
        eq([count, starts], [4, [1, 3]], 'count, batch starts');
        eq(seen, [HEAD].concat(FRUITS), 'rows');
        expectCode('READ_ONLY', function () { s.set('A1', 'x'); }, 'set');
        return 'batches at ' + starts.join(', ') + ', READ_ONLY';
    });
});
add('ods', 'encrypted', function () {
    var secret = WORK + '/secret.ods';
    xlsx.write(secret, [HEAD].concat(FRUITS), { password: ODS_PASSWORD });
    eq(xlsx.info(secret, { password: ODS_PASSWORD }).encrypted, true, 'encrypted');
    expectCode('PASSWORD_REQUIRED', function () { xlsx.read(secret); }, 'no password');
    expectCode('WRONG_PASSWORD', function () { xlsx.read(secret, { password: 'nope' }); }, 'wrong password');
    eq(xlsx.read(secret, { password: ODS_PASSWORD }), [HEAD].concat(FRUITS), 'read with the password');
    // The three encryptions LibreOffice writes (ODF 1.1 Blowfish, 1.2 AES-CBC, latest AES-GCM with Argon2id).
    // zh-CN: LibreOffice 写出的三种加密 (ODF 1.1 Blowfish, 1.2 AES-CBC, 最新的 AES-GCM 加 Argon2id).
    var kinds = ['odf11', 'odf12', 'latest'].map(function (kind) {
        var row = xlsx.read(DATA + '/lo-encrypted-' + kind + '.ods', { password: ODS_PASSWORD, sheet: 'Secret' })[0];
        ok(String(row[0]).indexOf('secret') === 0 && row[1] === 42, kind + ': ' + json(row));
        return kind;
    });
    expectCode('PASSWORD_REQUIRED', function () { xlsx.read(DATA + '/lo-encrypted-latest.ods'); }, 'LibreOffice file without a password');
    var streamed = withBook(DATA + '/lo-encrypted-latest.ods', { mode: 'stream', password: ODS_PASSWORD }, function (wb, s) {
        var got = [];
        s.eachRow(function (rows) { got = got.concat(rows); });
        return got[0];
    });
    ok(String(streamed[0]).indexOf('secret') === 0, 'stream: ' + json(streamed));
    return 'write, PASSWORD_REQUIRED, WRONG_PASSWORD, LibreOffice ' + kinds.join(' / ') + ', stream';
});
add('ods', 'officeFiles', function () {
    var out = {};
    ['lo-features.ods', 'excel-features.ods'].forEach(function (name) {
        var all = xlsx.readAll(DATA + '/' + name);
        eq(Object.keys(all).slice(0, 2), ['Values', 'Second'], name + ' sheets');
        var values = [all.Values[0][1], all.Values[7][1], all.Second[1][0]];
        ok(values[0] === 1234.5 && Math.abs(values[1] - 1334.45) < 1e-9 && values[2] === 2469, name + ' values ' + json(values));
        out[name] = Object.keys(all).length + ' sheets';
    });
    return out;
});
add('ods', 'writerAndConvert', function () {
    expectCode('UNSUPPORTED', function () { xlsx.createWriter(WORK + '/stream.ods'); }, 'createWriter(.ods)');
    var x = WORK + '/from-ods.xlsx', back = WORK + '/back.ods', sales = WORK + '/sales.ods';
    eq(xlsx.convert(ODS, x).format, 'xlsx', 'ods to xlsx');
    eq(xlsx.readAll(x).Fruits, [HEAD].concat(FRUITS), 'xlsx content');
    eq(xlsx.convert(x, back).format, 'ods', 'xlsx to ods');
    eq(xlsx.read(back), [HEAD].concat(FRUITS), 'ods content');
    var csvRows = xlsx.read(DATA + '/sales.csv').length;
    xlsx.convert(DATA + '/sales.csv', sales);
    eq(xlsx.read(sales).length, csvRows, 'csv to ods rows');
    return 'createWriter UNSUPPORTED, ods -> xlsx -> ods, csv -> ods ' + csvRows + ' rows';
});

// --- template fill (1.1.0: D238, D253, D260, P9, B.10); the four template kinds xlsx, xlsm (pushed by the runner,
// the plugin does not create xlsm), xls and ods. zh-CN: 模板填充; 四类模板 xlsx, xlsm (由运行器推送, 插件不新建 xlsm), xls 与 ods.
var INVOICE = [
    ['Invoice {{no}}', '{{when}}'],
    ['Item', 'Qty', 'Price', 'Amount'],
    ['{{#items}}{{name}}', '{{qty}}', '{{price}}{{/items}}', { f: 'B3*C3' }],
    [null, null, 'Total', { f: 'SUM(D3:D3)' }],
];
var INVOICE_DATA = { no: 'A-1', when: new Date(2026, 10, 20), items: [{ name: 'Pen', qty: 3, price: 1.5 }, { name: 'Book', qty: 2, price: 12 }, { name: 'Ink', qty: 4, price: 2.25 }] };
var FILL_OPTIONS = { dateFormat: 'yyyy-mm-dd' };
function invoiceTemplate(kind) {
    if (kind === 'xlsm') return DATA + '/invoice.xlsm';
    var xlsxPath = WORK + '/invoice.xlsx', path = WORK + '/invoice.' + (kind || 'xlsx');
    if (!files.exists(xlsxPath)) xlsx.write(xlsxPath, INVOICE, { sheet: 'Invoice' });
    if (!files.exists(path)) xlsx.convert(xlsxPath, path);
    return path;
}
function checkInvoice(path, what) {
    var rows = xlsx.read(path);
    eq(rows[0][0], 'Invoice A-1', what + ' title');
    ok(rows[0][1] instanceof Date, what + ' date ' + json(rows[0][1]));
    eq(column(rows.slice(2, 5), 0), ['Pen', 'Book', 'Ink'], what + ' items');
    eq(rows[5].slice(2, 4), ['Total', 37.5], what + ' total (the SUM grew with the block)');
    return rows.length;
}
['xlsx', 'xlsm', 'xls', 'ods'].forEach(function (kind) {
    add('fill', kind, function () {
        var template = invoiceTemplate(kind);
        ok(files.exists(template), 'missing template ' + template);
        var res = xlsx.fill(template, WORK + '/filled.' + kind, INVOICE_DATA, FILL_OPTIONS);
        eq(res.format, kind, 'format');
        return { rows: checkInvoice(res.path, kind), sizeBytes: res.sizeBytes, warnings: res.warnings.length };
    });
});
add('fill', 'crossFormat', function () {
    return [['xls', 'ods'], ['ods', 'xlsx'], ['xlsm', 'xlsx'], ['xlsx', 'xls']].map(function (pair) {
        var what = pair.join(' -> ');
        var res = xlsx.fill(invoiceTemplate(pair[0]), WORK + '/cross-' + pair[0] + '.' + pair[1], INVOICE_DATA, FILL_OPTIONS);
        eq(res.format, pair[1], what + ' format');
        checkInvoice(res.path, what);
        return what;
    }).join(', ');
});
// createWriter keeps text as inline strings; fill and set change them (Q229 (a), D412). zh-CN: createWriter 把文字保存为内联字符串; fill 与 set 能改写它们 (Q229 (a), D412).
add('fill', 'inlineStrings', function () {
    function inlineBook(path) {
        var w = xlsx.createWriter(path, { sheet: 'Invoice' });
        w.addRows([['Invoice {{no}}', '{{when}}'], ['Item', 'Qty'], ['{{#items}}{{name}}', '{{qty}}{{/items}}']]);
        w.close();
        return path;
    }
    var res = xlsx.fill(inlineBook(WORK + '/inline-template.xlsx'), WORK + '/inline-filled.xlsx', INVOICE_DATA, FILL_OPTIONS);
    var rows = xlsx.read(res.path);
    eq(rows[0][0], 'Invoice A-1', 'title');
    eq(column(rows.slice(2, 5), 0), ['Pen', 'Book', 'Ink'], 'items');
    eq(column(rows.slice(2, 5), 1), [3, 2, 4], 'quantities');
    var edited = inlineBook(WORK + '/inline-set.xlsx');
    withBook(edited, {}, function (wb, s) { s.set('A2', 'Name'); s.set('B1', 7); wb.save(); });
    var back = xlsx.read(edited);
    eq([back[0][0], back[0][1], back[1][0], back[1][1]], ['Invoice {{no}}', 7, 'Name', 'Qty'], 'set over inline strings');
    return 'fill ' + rows.length + ' rows, set A2 / B1';
});
add('fill', 'missingAndErrors', function () {
    var template = invoiceTemplate('xlsx'), csv = WORK + '/invoice.csv', broken = WORK + '/broken.xlsx';
    var blank = xlsx.fill(template, WORK + '/blank.xlsx', { items: [] });
    ok(blank.warnings.some(function (w) { return String(w).indexOf('TEMPLATE_MISSING_VALUE') >= 0; }), 'warnings ' + json(blank.warnings));
    var rows = xlsx.read(blank.path);
    eq(rows[2].slice(2, 4), ['Total', 0], 'an empty block totals 0');
    xlsx.fill(template, WORK + '/keep.xlsx', { items: [] }, { missing: 'keep' });
    eq(xlsx.read(WORK + '/keep.xlsx')[0][0], 'Invoice {{no}}', 'missing keep');
    expectCode('INVALID_ARGUMENT', function () { xlsx.fill(template, WORK + '/x.xlsx', { items: [] }, { missing: 'error' }); }, 'missing error');
    expectCode('INVALID_ARGUMENT', function () { xlsx.fill(template, WORK + '/x.xlsx', INVOICE_DATA, { missing: 'nope' }); }, 'unknown missing');
    xlsx.write(broken, [['{{#items}}{{name}}']]);
    expectCode('INVALID_ARGUMENT', function () { xlsx.fill(broken, WORK + '/x.xlsx', INVOICE_DATA); }, 'unclosed block');
    xlsx.write(csv, [['{{no}}']]);
    expectCode('UNSUPPORTED_FORMAT', function () { xlsx.fill(csv, WORK + '/x.xlsx', INVOICE_DATA); }, 'csv template');
    expectCode('UNSUPPORTED_FORMAT', function () { xlsx.fill(template, WORK + '/x.csv', INVOICE_DATA); }, 'csv output');
    return 'blank + TEMPLATE_MISSING_VALUE, keep, error, syntax, csv refused';
});
add('fill', 'async', function () {
    var stages = [], items = [];
    for (var i = 1; i <= 200; i++) items.push({ name: 'n' + i, qty: 1, price: 2 });
    return xlsx.fillAsync(invoiceTemplate('xlsx'), WORK + '/filled-async.xls', { no: 'A-2', when: new Date(), items: items }, { onProgress: function (e) { stages.push(e.stage); } }).then(function (res) {
        eq(res.format, 'xls', 'format');
        var rows = xlsx.read(res.path);
        eq([rows.length, rows[rows.length - 1][3]], [203, 400], 'rows, total');
        ok(stages.length > 0, 'no progress events');
        return { rows: rows.length, stages: stages.filter(function (s, k) { return stages.indexOf(s) === k; }) };
    });
});

// --- charts (1.1.0: D17, D251, D258, D283, D325, P8). zh-CN: 图表.
var CHART = { type: 'column', title: 'Qty', categories: 'A2:A4', series: [{ name: 'B1', values: 'B2:B4' }], anchor: 'F2:M18' };
function chartTypes(list) { return list.map(function (c) { return c.supported === false ? 'other' : c.type; }); }
['xlsx', 'ods'].forEach(function (kind) {
    add('chart', kind, function () {
        var path = WORK + '/charts.' + kind, warnings;
        xlsx.write(path, [HEAD].concat(FRUITS));
        withBook(path, {}, function (wb, s) {
            var a = s.addChart(CHART);
            var b = s.addChart({ type: 'line', title: 'Price', categories: 'A2:A4', series: [{ name: 'C1', values: 'C2:C4' }], anchor: 'F20:M36', smooth: true });
            var c = s.addChart({ type: 'pie', categories: 'A2:A4', series: [{ values: 'B2:B4' }], anchor: 'O2:U18', varyColors: true });
            eq([a.index, b.index, c.index], [1, 2, 3], 'indices');
            s.updateChart(a.index, { title: 'Qty (stacked)', stacked: true });
            s.removeChart(c.index);
            eq(chartTypes(s.charts()), ['column', 'line'], 'after update and remove');
            warnings = wb.save().warnings;
        });
        return withBook(path, {}, function (wb, s) {
            var list = s.charts();
            eq(chartTypes(list), ['column', 'line'], 'types after reopening');
            eq([list[0].title, list[0].series.length], ['Qty (stacked)', 1], 'title, series');
            return { anchor: list[0].anchor, warnings: warnings.map(function (w) { return String(w).split(':')[0]; }) };
        });
    });
});
add('chart', 'writer', function () {
    var path = WORK + '/writer-charts.xlsx';
    var w = xlsx.createWriter(path, { sheet: 'Fruits', header: HEAD });
    w.addRows(FRUITS);
    var a = w.addChart(CHART);
    w.addSheet('Second');
    w.addRows([['k', 'v'], ['a', 1], ['b', 2]]);
    var b = w.addChart({ type: 'doughnut', categories: 'A2:A3', series: [{ values: 'B2:B3' }], anchor: 'D2:J14', holeSize: 50 });
    w.close();
    eq([a.index, b.index], [1, 1], 'indices per sheet');
    var listed = withBook(path, {}, function (wb) {
        return wb.sheetNames().map(function (n) { return n + ':' + chartTypes(wb.sheet(n).charts()).join('+'); });
    });
    eq(listed, ['Fruits:column', 'Second:doughnut'], 'charts per sheet');
    var csvWriter = xlsx.createWriter(WORK + '/writer.csv');
    try {
        expectCode('UNSUPPORTED', function () { csvWriter.addChart(CHART); }, 'csv writer');
    } finally {
        csvWriter.close();
    }
    return listed.join(', ') + ', csv writer UNSUPPORTED';
});
add('chart', 'officeFiles', function () {
    var out = {};
    ['excel-charts.xlsx', 'lo-charts.ods', 'excel-charts-3d.xlsx'].forEach(function (name) {
        out[name] = withBook(DATA + '/' + name, {}, function (wb) {
            var found = { sheet: null, types: [] };
            wb.sheetNames().forEach(function (sheet) {
                var types = chartTypes(wb.sheet(sheet).charts());
                if (types.length) { found.sheet = sheet; found.types = found.types.concat(types); }
            });
            return found;
        });
    });
    var flat = ['area', 'bar', 'bubble', 'column', 'column', 'doughnut', 'line', 'line', 'pie', 'radar', 'scatter'];
    eq(out['excel-charts.xlsx'].types.slice().sort(), flat, 'Excel charts');
    eq(out['lo-charts.ods'].types.slice().sort(), flat, 'LibreOffice ods charts');
    // Three-dimensional column, pie, line and area read as two-dimensional types; surface and stock are kept as 'other'.
    // zh-CN: 三维柱形, 饼, 折线与面积读成二维类型; 曲面与股价图以 'other' 保留.
    eq(out['excel-charts-3d.xlsx'].types.slice().sort(), ['area', 'column', 'line', 'other', 'other', 'pie'], 'three-dimensional charts');
    var kept = WORK + '/charts-3d-kept.xlsx';
    withBook(DATA + '/excel-charts-3d.xlsx', {}, function (wb, s) { wb.save(kept); });
    eq(withBook(kept, {}, function (wb) { return chartTypes(wb.sheet(out['excel-charts-3d.xlsx'].sheet).charts()).length; }), 6, 'charts kept after save');
    var drawn = xlsx.renderImage(DATA + '/excel-charts-3d.xlsx', WORK + '/charts-3d.png', { sheet: out['excel-charts-3d.xlsx'].sheet, range: 'A1:Z31' });
    ok(drawn.warnings.some(function (w) { return String(w).indexOf('RENDER_PLACEHOLDER') >= 0; }), 'no RENDER_PLACEHOLDER in ' + json(drawn.warnings));
    var plain = xlsx.renderImage(DATA + '/excel-charts.xlsx', WORK + '/charts.png', { sheet: out['excel-charts.xlsx'].sheet, range: 'A1:Z63' });
    ok(!plain.warnings.some(function (w) { return String(w).indexOf('RENDER_PLACEHOLDER') >= 0; }), 'placeholders in ' + json(plain.warnings));
    return { xlsx: out['excel-charts.xlsx'].types.length, ods: out['lo-charts.ods'].types.length, drawn: plain.width + 'x' + plain.height };
});
add('chart', 'errors', function () {
    var csv = WORK + '/charts.csv', xls = WORK + '/charts.xls';
    xlsx.write(csv, [HEAD].concat(FRUITS));
    xlsx.write(xls, [HEAD].concat(FRUITS));
    withBook(csv, {}, function (wb, s) {
        expectCode('UNSUPPORTED', function () { s.addChart(CHART); }, 'csv addChart');
        expectCode('UNSUPPORTED', function () { s.charts(); }, 'csv charts');
    });
    withBook(xls, {}, function (wb, s) { expectCode('UNSUPPORTED', function () { s.addChart(CHART); }, 'xls addChart'); });
    withBook(BASE, { mode: 'stream' }, function (wb, s) {
        expectCode('UNSUPPORTED', function () { s.charts(); }, 'stream charts');
        expectCode('READ_ONLY', function () { s.addChart(CHART); }, 'stream addChart');
    });
    withBook(BASE, {}, function (wb, s) {
        expectCode('INVALID_ARGUMENT', function () { s.addChart({ type: 'nope', series: [{ values: 'B2:B4' }] }); }, 'unknown type');
        expectCode('INVALID_ARGUMENT', function () { s.addChart({ type: 'column' }); }, 'no series');
    });
    return 'csv / xls UNSUPPORTED, stream UNSUPPORTED / READ_ONLY, INVALID_ARGUMENT';
});

// --- render to images (1.1.0: D237, D252, D261, D313, D314, D350, P10); three inputs, three formats, pages.
// zh-CN: 转图片; 三种输入, 三种格式, 分页.
function decodedSize(path) {
    var o = new android.graphics.BitmapFactory.Options();
    o.inJustDecodeBounds = true;
    android.graphics.BitmapFactory.decodeFile(path, o);
    return [o.outWidth, o.outHeight];
}
function checkImage(res, format, what) {
    eq(res.format, format, what + ' format');
    eq(decodedSize(res.path), [res.width, res.height], what + ' decoded size');
    ok(res.sizeBytes > 0, what + ' sizeBytes');
    return res.width + 'x' + res.height;
}
add('render', 'file', function () {
    var png = xlsx.renderImage(BASE, WORK + '/base.png', { range: 'A1:D4' });
    eq(png.range, 'A1:D4', 'range');
    var jpg = xlsx.renderImage(BASE, WORK + '/base-2x.jpg', { range: 'A1:D4', scale: 2, quality: 80 });
    ok(Math.abs(jpg.width - 2 * png.width) <= 2, 'scale 2: ' + jpg.width + ' vs ' + png.width);
    var ods = xlsx.renderImage(ODS, WORK + '/fruits-ods.webp', { sheet: 'Fruits' });
    return { png: checkImage(png, 'png', 'png'), jpg: checkImage(jpg, 'jpg', 'jpg'), ods: checkImage(ods, 'webp', 'ods webp') };
});
add('render', 'rows', function () {
    var objects = xlsx.renderImage(VIEW_ROWS, WORK + '/rows.webp', { title: 'Rows', columns: [{ key: 'name', title: 'Name' }, { key: 'total', align: 'right' }] });
    var arrays = xlsx.renderImage([HEAD].concat(FRUITS), WORK + '/arrays.jpg', { quality: 70 });
    return { objects: checkImage(objects, 'webp', 'objects'), arrays: checkImage(arrays, 'jpg', 'arrays') };
});
add('render', 'workbook', function () {
    return withBook(BASE, {}, function (wb, s) {
        var before = s.renderImage(WORK + '/before.png', { range: 'A1:D4' });
        s.set('A2', 'A much longer name than before');
        var after = s.renderImage(WORK + '/after.png', { range: 'A1:D4', gridLines: false, background: '#FFFDF5' });
        var img = s.renderImage({ range: 'A1:B2' }), size;
        try { size = [img.getWidth(), img.getHeight()]; } finally { img.recycle(); }
        ok(size[0] > 0 && size[1] > 0, 'Image ' + json(size));
        return { before: checkImage(before, 'png', 'before'), after: checkImage(after, 'png', 'unsaved edit'), image: size.join('x') };
    });
});
add('render', 'imageAndLimits', function () {
    var img = xlsx.renderImage(BASE, { range: 'A1:D4' }), size;
    try { size = [img.getWidth(), img.getHeight()]; } finally { img.recycle(); }
    ok(size[0] > 0 && size[1] > 0, 'Image ' + json(size));
    expectCode('INVALID_ARGUMENT', function () { xlsx.renderImage(BASE, { pages: true }); }, 'pages without an output');
    expectCode('INVALID_ARGUMENT', function () { xlsx.renderImage(BASE, WORK + '/x.png', { scale: 8 }); }, 'scale above 4');
    return 'Image ' + size.join('x') + ', INVALID_ARGUMENT for pages without an output and scale 8';
});
add('render', 'pages', function () {
    var long = WORK + '/long.xlsx', rows = [];
    for (var i = 1; i <= 250; i++) rows.push([i, 'row ' + i, i * 1.5]);
    xlsx.write(long, rows, { header: ['n', 'label', 'value'], freeze: { rows: 1 } });
    var res = xlsx.renderImage(long, WORK + '/long.png', { pages: { maxRows: 100 } });
    eq(res.paths.map(function (p) { return files.getName(p); }), ['long-1.png', 'long-2.png', 'long-3.png'], 'file names');
    eq(res.pages.length, 3, 'pages');
    res.pages.forEach(function (p, k) { eq(decodedSize(p.path), [p.width, p.height], 'page ' + (k + 1) + ' decoded size'); });
    var e = null;
    try { xlsx.renderImage(long, WORK + '/long-4x.png', { scale: 4 }); } catch (x) { e = x; }
    ok(e && String(e.code) === 'LIMIT_EXCEEDED', 'scale 4 on 251 rows: ' + (e ? describe(e) : 'no error'));
    var hint = /largest scale that fits is ([0-9.]+)/.exec(String(e.message));
    ok(hint, 'no scale hint in ' + e.message);
    // The host copies the plugin's maxScale onto XlsxError (Q228 (a)); a host without it (an earlier 6.8.1 development
    // build) leaves the check to the message. zh-CN: 宿主把插件的 maxScale 放到 XlsxError 上 (Q228 (a)); 没有该属性的宿主
    // (较早的 6.8.1 开发版本) 只检查消息.
    var maxScale = 'not on the error (older host)';
    if (e.maxScale !== undefined) {
        ok(typeof e.maxScale === 'number' && e.maxScale === Number(hint[1]), 'maxScale ' + json(e.maxScale) + ' differs from the message ' + hint[1]);
        var fit = xlsx.renderImage(long, WORK + '/long-fit.png', { scale: e.maxScale });
        ok(fit.width <= 16384 && fit.height <= 16384 && fit.width * fit.height <= 16000000, 'render at maxScale: ' + fit.width + 'x' + fit.height);
        maxScale = e.maxScale + ' (' + fit.width + 'x' + fit.height + ')';
    }
    return { ranges: res.pages.map(function (p) { return p.range; }), hint: Number(hint[1]), maxScale: maxScale };
});
add('render', 'async', function () {
    var events = [];
    return xlsx.renderImageAsync(WORK + '/long.xlsx', WORK + '/long-async.png', { pages: true, scale: 0.5, onProgress: function (p) { events.push(p.percent); } }).then(function (res) {
        ok(res.pages.length >= 1, 'pages');
        ok(events.length > 0, 'no progress events');
        return { pages: res.pages.length, last: events[events.length - 1] };
    });
});

// --- performance baselines (appendix F). zh-CN: 性能基线.
var BIG = WORK + '/big.xlsx';
function bigRow(i) { return [i, 'name-' + (i % 1000), i % 17, (i % 997) / 4, i * 3, 'group ' + (i % 31), i % 2 === 0, i % 500, 'code-' + i, (i % 89) * 1.25]; }
add('perf', 'sxssfWrite', function () {
    var cols = CONFIG.cols, header = [];
    for (var c = 1; c <= cols; c++) header.push('c' + c);
    var w = xlsx.createWriter(BIG, { header: header }), batch = [];
    for (var i = 1; i < CONFIG.rows; i++) {
        var row = bigRow(i);
        batch.push(cols === 10 ? row : row.slice(0, cols));
        if (batch.length === 1000) { w.addRows(batch); batch = []; }
    }
    if (batch.length) w.addRows(batch);
    var res = w.close();
    eq(res.sheets[0].rows, CONFIG.rows, 'rows');
    return CONFIG.rows + ' rows x ' + cols + ' cols, ' + res.sizeBytes + ' bytes';
});
// mode 'full' builds the POI user model; the plugin refuses it with LIMIT_EXCEEDED when the free Java heap cannot hold
// it (D131). zh-CN: mode 'full' 构建 POI 用户模型; 空闲 Java 堆放不下时插件以 LIMIT_EXCEEDED 拒绝 (D131).
add('perf', 'fullRead', function () {
    try {
        return withBook(BIG, { mode: 'full' }, function (wb, s) {
            var rows = s.read();
            eq(rows.length, CONFIG.rows, 'rows');
            return rows.length + ' rows';
        });
    } catch (e) {
        if (String(e.code) === 'LIMIT_EXCEEDED') return info('LIMIT_EXCEEDED: ' + brief(e).message);
        throw e;
    }
});
// xlsx.read opens in mode 'auto': a full load when the free heap allows it, streaming otherwise (D131).
// zh-CN: xlsx.read 以 mode 'auto' 打开: 空闲堆允许时整载, 否则流式 (D131).
add('perf', 'autoRead', function () {
    var rows = xlsx.read(BIG);
    eq(rows.length, CONFIG.rows, 'rows');
    return rows.length + ' rows';
});
add('perf', 'streamRead', function () {
    return withBook(BIG, { mode: 'stream' }, function (wb, s) {
        var count = s.eachRow(function () {}, { batch: 1000 });
        eq(count, CONFIG.rows, 'rows');
        return count + ' rows';
    });
});
add('perf', 'csvStreamRead', function () {
    return withBook(DATA + '/big.csv', { mode: 'stream' }, function (wb, s) {
        var count = s.eachRow(function () {}, { batch: 1000 });
        eq(count, CONFIG.csvRows, 'rows');
        return count + ' rows, ' + new java.io.File(DATA + '/big.csv').length() + ' bytes';
    });
});
add('perf', 'styledWrite', function () {
    var cols = 10, count = Math.ceil(CONFIG.styled / cols), rows = [];
    for (var i = 1; i <= count; i++) rows.push(bigRow(i));
    var res = xlsx.write(WORK + '/styled.xlsx', rows, { styles: { body: { font: { name: 'Arial', size: 10, color: '#1F4E78' }, fill: '#FFF2CC', border: 'thin', align: 'center' }, columns: { D: { numFmt: '0.00' }, J: { numFmt: '#,##0.00' } } } });
    return count * cols + ' styled cells, ' + res.sizeBytes + ' bytes';
});

// --- performance baselines of 1.1.0 (appendix F): an ods of --ods-rows x 10 cells (200,000 by default), a fill of
// --fill-items items (10,000) and a render of about 4000 x 4000 pixels. zh-CN: 1.1.0 的性能基线 (附录 F): --ods-rows x 10 个单元格的
// ods (默认 20 万), --fill-items 项的填充 (1 万) 与约 4000 x 4000 像素的渲染.
var ODS_BIG = WORK + '/big.ods', ODS_ROWS = CONFIG.odsRows || 20000, FILL_ITEMS = CONFIG.fillItems || 10000;
// The rows actually written: a device whose ods save limit (half the xlsx limit by its free Java heap, D275) is below
// the baseline gets LIMIT_EXCEEDED by design; the step then reports INFO and measures at 90 % of that limit.
// zh-CN: 实际写入的行数: ods 保存上限 (按空闲 Java 堆为 xlsx 上限的一半, D275) 低于基线的设备按设计报 LIMIT_EXCEEDED,
// 此时本步记 INFO, 改按该上限的 90% 测量.
var odsRows = ODS_ROWS;
add('perf11', 'odsWrite', function () {
    var header = [];
    for (var c = 1; c <= 10; c++) header.push('c' + c);
    var rowsOf = function (n) { var rows = []; for (var i = 1; i <= n; i++) rows.push(bigRow(i)); return rows; };
    try {
        var res = xlsx.write(ODS_BIG, rowsOf(ODS_ROWS), { header: header });
        eq(res.format, 'ods', 'format');
        return ODS_ROWS * 10 + ' cells, ' + res.sizeBytes + ' bytes';
    } catch (e) {
        var m = /more than the (\d+) an ods save allows/.exec(String(e && e.message));
        if (String(e && e.code) !== 'LIMIT_EXCEEDED' || !m) throw e;
        odsRows = Math.floor((Number(m[1]) * 0.9 - 10) / 10);
        var t = Date.now(), again = xlsx.write(ODS_BIG, rowsOf(odsRows), { header: header });
        eq(again.format, 'ods', 'format');
        return info('LIMIT_EXCEEDED at ' + ODS_ROWS * 10 + ' cells (the ods save limit of this device is ' + m[1] + ' cells, D275); '
            + 'measured with ' + odsRows * 10 + ' cells: ' + again.sizeBytes + ' bytes in ' + (Date.now() - t) + ' ms');
    }
});
add('perf11', 'odsRead', function () {
    var rows = xlsx.read(ODS_BIG);
    eq(rows.length, odsRows + 1, 'rows');
    return rows.length + ' rows';
});
add('perf11', 'odsStreamRead', function () {
    return withBook(ODS_BIG, { mode: 'stream' }, function (wb, s) {
        var count = s.eachRow(function () {}, { batch: 1000 });
        eq(count, odsRows + 1, 'rows');
        return count + ' rows';
    });
});
add('perf11', 'fill', function () {
    var items = [];
    for (var i = 1; i <= FILL_ITEMS; i++) items.push({ name: 'item-' + i, qty: i % 9 + 1, price: (i % 40) / 4 });
    var res = xlsx.fill(invoiceTemplate('xlsx'), WORK + '/filled-big.xlsx', { no: 'P-1', when: new Date(2026, 10, 20), items: items }, FILL_OPTIONS);
    eq(xlsx.info(res.path).sheets[0].rows, FILL_ITEMS + 3, 'rows');
    return FILL_ITEMS + ' items, ' + res.sizeBytes + ' bytes';
});
// 48 columns x 99 rows at scale 2 is about 4000 x 4000 (default column width 40 dp, row height 20 dp, no headings):
// 3841 x 3961; the default column width follows the system font, 42 dp on ColorOS 15 gives 4035 x 3961, still within
// 16M pixels (50 columns there are 4209 x 3961, LIMIT_EXCEEDED). zh-CN: 48 列 x 99 行按 scale 2 约为 4000 x 4000 (默认列宽 40 dp,
// 行高 20 dp, 不画行列表头): 3841 x 3961; 默认列宽随系统字体, ColorOS 15 上为 42 dp, 得 4035 x 3961, 仍在 1600 万像素内
// (那里 50 列为 4209 x 3961, 报 LIMIT_EXCEEDED).
add('perf11', 'render4000', function () {
    var grid = WORK + '/grid.xlsx', rows = [];
    for (var r = 1; r <= 150; r++) {
        var row = [];
        for (var c = 1; c <= 60; c++) row.push(r % 5 === 0 || c === 1 ? r * c : null);
        rows.push(row);
    }
    xlsx.write(grid, rows);
    var res = xlsx.renderImage(grid, WORK + '/grid.png', { range: 'A1:AV99', scale: 2 });
    eq(decodedSize(res.path), [res.width, res.height], 'decoded size');
    ok(res.width >= 3500 && res.width <= 4500 && res.height >= 3500 && res.height <= 4500, 'size ' + res.width + 'x' + res.height);
    return res.width + 'x' + res.height + ', ' + res.sizeBytes + ' bytes';
});

add(null, 'cleanup', function () { files.removeDir(WORK); return files.exists(WORK) ? info('work directory left') : 'work directory removed'; });

next();
