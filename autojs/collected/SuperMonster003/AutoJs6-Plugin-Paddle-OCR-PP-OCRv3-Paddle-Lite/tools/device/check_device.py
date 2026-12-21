"""Install the Paddle Lite edition on an arm64 device and check it through the AutoJs6 host.

Each check prints PASS or FAIL with its key value:
  install    the APK installs over any earlier build of this package
  identity   the installed package, versionName and versionCode match version.properties
  discovery  the OCR service answers the org.autojs.plugin.PADDLE_OCR action
  label      the host reads the application label that Plugin Center shows
  recognize  ocr.paddle.recognizeText(img, { variant: 'v3-paddle-lite' }) reads the Chinese
             sample line that the host script draws on the device; the device font draws it, so
             a similarity of at least --min-similarity passes (ColorOS reads one character as
             a look-alike)

The host script then opens Plugin Center; --screenshot saves a screenshot of it. Temporary files
on the device are removed afterwards; the plugin stays installed.
"""

import argparse
import difflib
import json
from pathlib import Path
import re
import subprocess
import sys
import tempfile
import time


ROOT = Path(__file__).resolve().parents[2]
PACKAGE = 'io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite'
LABEL = 'Paddle OCR (PP-OCRv3 Paddle Lite)'
VARIANT = 'v3-paddle-lite'
ACTION = 'org.autojs.plugin.PADDLE_OCR'
SAMPLE = '飞桨文字识别测试'
RUN_ACTIVITY = 'org.autojs.autojs.external.open.RunIntentActivity'
PLUGIN_CENTER = 'org.autojs.autojs.core.plugin.center.PluginCenterActivity'
NAME = 'paddle-lite-device-check'

HOST_SCRIPT = '''\
'use strict';
let CONFIG = __CONFIG__;
let dir = context.getExternalFilesDir(null).getAbsolutePath();
let png = files.join(dir, CONFIG.name + '.png');
let result = { ok: false };
try {
    let pm = context.getPackageManager();
    result.label = String(pm.getApplicationLabel(pm.getApplicationInfo(CONFIG.package, 0)));
    let Bitmap = android.graphics.Bitmap;
    let bitmap = Bitmap.createBitmap(1080, 270, Bitmap.Config.ARGB_8888);
    let canvas = new android.graphics.Canvas(bitmap);
    // drawColor and setColor would resolve to their long (packed color) overloads on Android 10+.
    canvas.drawRGB(255, 255, 255);
    let paint = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
    paint.setARGB(255, 0, 0, 0);
    paint.setTextSize(96);
    canvas.drawText(CONFIG.sample, 60, 170, paint);
    let stream = new java.io.FileOutputStream(png);
    try {
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
    } finally {
        stream.close();
        bitmap.recycle();
    }
    let img = images.read(png);
    try {
        let start = Date.now();
        let texts = ocr.paddle.recognizeText(img, { variant: CONFIG.variant });
        result.millis = Date.now() - start;
        let size = typeof texts.size === 'function' ? texts.size() : texts.length;
        result.texts = [];
        for (let i = 0; i < size; i += 1) {
            result.texts.push(String(typeof texts.get === 'function' ? texts.get(i) : texts[i]));
        }
    } finally {
        img.recycle();
    }
    result.ok = true;
} catch (e) {
    result.error = String(e);
}
try {
    let intent = new android.content.Intent();
    intent.setClassName(context.getPackageName(), CONFIG.pluginCenter);
    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
    context.startActivity(intent);
} catch (e) {
    result.pluginCenterError = String(e);
}
let out = files.join(dir, CONFIG.name + '.json');
files.write(out + '.part', JSON.stringify(result));
new java.io.File(out + '.part').renameTo(new java.io.File(out));
'''


def main():
    sys.stdout.reconfigure(encoding='utf-8', errors='backslashreplace')
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument('--serial', required=True)
    parser.add_argument('--adb', default='adb')
    parser.add_argument('--apk', type=Path, help='defaults to the archived arm64-v8a release APK')
    parser.add_argument('--host', default='org.autojs.autojs6', help='AutoJs6 host package')
    parser.add_argument('--timeout', type=int, default=180, help='seconds to wait for the host script')
    parser.add_argument('--min-similarity', type=float, default=0.8)
    parser.add_argument('--screenshot', type=Path, help='save a Plugin Center screenshot here')
    args = parser.parse_args()

    properties = dict(line.split('=', 1) for line in
                      (ROOT / 'version.properties').read_text().splitlines()
                      if '=' in line and not line.startswith('#'))
    version_name = properties['VERSION_NAME']
    version_code = int(properties['VERSION_BUILD']) + int(properties['VERSION_CODE_OFFSET'])
    apk = args.apk
    if apk is None:
        candidates = sorted((ROOT / 'releases' / f'v{version_name}').glob('*-arm64-v8a-*.apk'))
        if len(candidates) != 1:
            parser.error(f'Expected one archived arm64-v8a APK for v{version_name}, found {len(candidates)}; pass --apk')
        apk = candidates[0]

    def adb(*command, timeout=120):
        return subprocess.run([args.adb, '-s', args.serial, *command], capture_output=True, text=True,
                              encoding='utf-8', errors='replace', timeout=timeout)

    results = []

    def report(name, passed, value):
        print(f"{'PASS' if passed else 'FAIL'} {name}: {value}", flush=True)
        results.append(passed)

    abis = adb('shell', 'getprop', 'ro.product.cpu.abilist').stdout.strip().split(',')
    model = adb('shell', 'getprop', 'ro.product.model').stdout.strip()
    api = adb('shell', 'getprop', 'ro.build.version.sdk').stdout.strip()
    print(f'Device: {model}, API {api}, APK: {apk.name}', flush=True)
    if 'arm64-v8a' not in abis:
        report('device', False, f'no arm64-v8a in {",".join(abis)}')
        return 1

    installed = adb('install', '-r', str(apk), timeout=300)
    report('install', installed.returncode == 0 and 'Success' in installed.stdout,
           installed.stdout.strip().splitlines()[-1] if installed.stdout.strip() else installed.stderr.strip())

    dump = adb('shell', 'dumpsys', 'package', PACKAGE).stdout
    code = re.search(r'versionCode=(\d+)', dump)
    name = re.search(r'versionName=(\S+)', dump)
    actual = (name.group(1) if name else None, int(code.group(1)) if code else None)
    report('identity', actual == (version_name, version_code), f'{PACKAGE} {actual[0]} ({actual[1]})')

    services = adb('shell', 'cmd', 'package', 'query-services', '--brief', '-a', ACTION).stdout.split()
    ours = [service for service in services if service.startswith(PACKAGE + '/')]
    report('discovery', len(ours) == 1, f'{", ".join(ours) or "missing"} ({sum("/" in s for s in services)} {ACTION} services)')

    remote_dir = f'/sdcard/Android/data/{args.host}/files'
    remote = {suffix: f'{remote_dir}/{NAME}{suffix}' for suffix in ('.js', '.json', '.json.part', '.png')}
    config = {'name': NAME, 'package': PACKAGE, 'sample': SAMPLE, 'variant': VARIANT, 'pluginCenter': PLUGIN_CENTER}
    try:
        adb('shell', 'rm', '-f', *remote.values())
        with tempfile.TemporaryDirectory() as temp:
            script = Path(temp) / f'{NAME}.js'
            script.write_text(HOST_SCRIPT.replace('__CONFIG__', json.dumps(config, ensure_ascii=False)), encoding='utf-8')
            pushed = adb('push', str(script), remote['.js'])
        if pushed.returncode != 0:
            report('recognize', False, f'push failed: {pushed.stderr.strip()}')
            return 1
        adb('shell', 'am', 'start', '-n', f'{args.host}/{RUN_ACTIVITY}', '-e', 'path', remote['.js'])
        result = None
        deadline = time.monotonic() + args.timeout
        while result is None and time.monotonic() < deadline:
            time.sleep(2)
            text = adb('shell', 'cat', remote['.json'])
            if text.returncode == 0 and text.stdout.strip():
                result = json.loads(text.stdout)
        if result is None:
            report('recognize', False, f'no host result within {args.timeout} s')
            return 1
        report('label', result.get('label') == LABEL, result.get('label'))
        joined = ''.join(result.get('texts') or []).replace(' ', '')
        similarity = difflib.SequenceMatcher(None, SAMPLE, joined).ratio()
        report('recognize', result.get('ok') is True and similarity >= args.min_similarity,
               f'{joined!r}, similarity {similarity:.2f} in {result.get("millis")} ms' if result.get('ok') else result.get('error'))
        if 'pluginCenterError' in result:
            print(f'Plugin Center did not open: {result["pluginCenterError"]}', flush=True)
        elif args.screenshot:
            time.sleep(3)
            image = subprocess.run([args.adb, '-s', args.serial, 'exec-out', 'screencap', '-p'],
                                   capture_output=True, timeout=60).stdout
            args.screenshot.parent.mkdir(parents=True, exist_ok=True)
            args.screenshot.write_bytes(image)
            print(f'Plugin Center screenshot: {args.screenshot}', flush=True)
    finally:
        adb('shell', 'rm', '-f', *remote.values())

    print(f'{sum(results)}/{len(results)} checks passed', flush=True)
    return 0 if all(results) else 1


if __name__ == '__main__':
    sys.exit(main())
