"""Check that small and large images from many binder threads do not crash the Paddle Lite service.

Before the engine moved to its own thread (roadmap Q14), a binder thread that had only seen small
images crashed the process with SIGSEGV on a large one, and every later call failed with
DeadObjectException. A script run by the AutoJs6 host binds the service directly, makes --small
concurrent calls with the small image so that they spread over binder threads, then one call per
large image and model, for --rounds rounds. --large-only skips the small calls, which gives the
reference text and times of a version that has the crash.

Each check prints PASS or FAIL with its key value:
  calls       every call returned, no DeadObjectException
  process     the plugin process stayed the same and logged no native crash
  stable      each large image gave the same boxes in every round
  reference   with --compare, the boxes equal the ones in that --json file (spaces ignored)

The plugin is force-stopped first, so the run starts in a fresh process, and woken through its Wake
Activity, because ColorOS refuses to bind a stopped package. Median wall times per image and model
are printed; recognized text is only written to --json. Temporary files on the device are removed
afterwards.
"""

import argparse
import json
from pathlib import Path
import statistics
import subprocess
import sys
import tempfile
import time


PACKAGE = 'io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite'
ACTION = 'org.autojs.plugin.PADDLE_OCR'
RUN_ACTIVITY = 'org.autojs.autojs.external.open.RunIntentActivity'
NAME = 'paddle-lite-engine-thread'
DEFAULT_LARGE = ('zh-settings.png', 'zh-notes.png', 'en-settings.png', 'en-notes.png')

HOST_SCRIPT = '''\
'use strict';
let CONFIG = __CONFIG__;
let dir = context.getExternalFilesDir(null).getAbsolutePath();
let api = Packages.org.autojs.plugin.paddle.ocr.api;
let result = { calls: 0, failures: [], times: {}, boxes: {} };

function record(file, model, wall, list) {
    let key = file + ' ' + model;
    let boxes = [];
    for (let i = 0; i < list.size(); i += 1) {
        let bounds = list.get(i).bounds;
        boxes.push({ text: String(list.get(i).text), bounds: [bounds.left, bounds.top, bounds.right, bounds.bottom] });
    }
    (result.times[key] = result.times[key] || []).push(wall);
    (result.boxes[key] = result.boxes[key] || []).push(boxes);
}

function detect(plugin, file, slim) {
    let options = new api.OcrOptions();
    options.cpuThreadNum = CONFIG.threads;
    options.useSlim = slim;
    options.useOpenCL = false;
    options.detLongSize = 0;
    options.scoreThreshold = -1;
    options.extras = new android.os.Bundle();
    let fd = android.os.ParcelFileDescriptor.open(new java.io.File(files.join(dir, file)),
        android.os.ParcelFileDescriptor.MODE_READ_ONLY);
    let start = java.lang.System.nanoTime();
    try {
        let list = plugin.detect(fd, options);
        return { wall: (java.lang.System.nanoTime() - start) / 1e6, list: list };
    } finally {
        fd.close();
    }
}

function call(plugin, file, slim, keep) {
    try {
        let done = detect(plugin, file, slim);
        result.calls += 1;
        if (keep) {
            record(file, slim ? 'slim' : 'fp32', done.wall, done.list);
        }
    } catch (e) {
        result.failures.push(file + ': ' + e);
    }
}

let latch = new java.util.concurrent.CountDownLatch(1);
let holder = {};
let connection = new android.content.ServiceConnection({
    onServiceConnected: function (component, binder) {
        holder.binder = binder;
        latch.countDown();
    },
    onServiceDisconnected: function (component) {
    },
});
let intent = new android.content.Intent(CONFIG.action).setPackage(CONFIG.package);
context.startActivity(new android.content.Intent('org.autojs.plugin.action.WAKE')
    .addCategory(android.content.Intent.CATEGORY_DEFAULT).setPackage(CONFIG.package)
    .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK));
sleep(1500);
try {
    if (!context.bindService(intent, connection, android.content.Context.BIND_AUTO_CREATE)) {
        throw new Error('bindService returned false');
    }
    if (!latch.await(30, java.util.concurrent.TimeUnit.SECONDS)) {
        throw new Error('no service connection within 30 s');
    }
    let plugin = api.IOcrPlugin.Stub.asInterface(holder.binder);
    for (let round = 0; round < CONFIG.rounds && result.failures.length === 0; round += 1) {
        for (let m = 0; m < CONFIG.models.length; m += 1) {
            let slim = CONFIG.models[m] === 'slim';
            let workers = [];
            for (let i = 0; i < CONFIG.small; i += 1) {
                workers.push(threads.start(function () {
                    call(plugin, CONFIG.smallImage, slim, false);
                }));
            }
            workers.forEach(function (worker) {
                worker.join();
            });
            CONFIG.large.forEach(function (file) {
                if (result.failures.length === 0) {
                    call(plugin, file, slim, true);
                }
            });
        }
    }
    context.unbindService(connection);
} catch (e) {
    result.failures.push(String(e));
}
let out = files.join(dir, CONFIG.name + '.json');
files.write(out + '.part', JSON.stringify(result));
new java.io.File(out + '.part').renameTo(new java.io.File(out));
exit();
'''


def normalize(boxes):
    return sorted((box['bounds'], ''.join(box['text'].split())) for box in boxes)


def main():
    sys.stdout.reconfigure(encoding='utf-8', errors='backslashreplace')
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument('--serial', required=True)
    parser.add_argument('--adb', default='adb')
    parser.add_argument('--host', default='org.autojs.autojs6', help='AutoJs6 host package')
    parser.add_argument('--images', type=Path, required=True, help='directory with the small and large images')
    parser.add_argument('--small-image', default='host-paddle_ocr_test.png')
    parser.add_argument('--large', action='append', help=f'repeatable; defaults to {", ".join(DEFAULT_LARGE)}')
    parser.add_argument('--small', type=int, default=6, help='concurrent small calls before the large calls of a round')
    parser.add_argument('--rounds', type=int, default=5)
    parser.add_argument('--threads', type=int, default=4)
    parser.add_argument('--large-only', action='store_true', help='no small calls, for the reference of a crashing version')
    parser.add_argument('--timeout', type=int, default=900, help='seconds to wait for the host script')
    parser.add_argument('--json', type=Path, help='save the boxes and times here')
    parser.add_argument('--compare', type=Path, help='--json file of another run to compare the boxes with')
    args = parser.parse_args()
    large = args.large or list(DEFAULT_LARGE)

    def adb(*command, timeout=120):
        return subprocess.run([args.adb, '-s', args.serial, *command], capture_output=True, text=True,
                              encoding='utf-8', errors='replace', timeout=timeout)

    results = []

    def report(name, passed, value):
        print(f"{'PASS' if passed else 'FAIL'} {name}: {value}", flush=True)
        results.append(passed)

    version = [line.strip() for line in adb('shell', 'dumpsys', 'package', PACKAGE).stdout.splitlines()
               if line.strip().startswith(('versionCode=', 'versionName='))]
    model = adb('shell', 'getprop', 'ro.product.model').stdout.strip()
    print(f'Device: {model}, {" ".join(item.split()[0] for item in version)}', flush=True)

    remote_dir = f'/sdcard/Android/data/{args.host}/files'
    uploads = [args.small_image, *large]
    remote = [f'{remote_dir}/{NAME}{suffix}' for suffix in ('.js', '.json', '.json.part')]
    remote += [f'{remote_dir}/{name}' for name in uploads]
    config = {'name': NAME, 'package': PACKAGE, 'action': ACTION, 'smallImage': args.small_image, 'large': large,
              'small': 0 if args.large_only else args.small, 'rounds': args.rounds, 'threads': args.threads,
              'models': ['fp32', 'slim']}
    try:
        adb('shell', 'rm', '-f', *remote)
        for name in uploads:
            pushed = adb('push', str(args.images / name), f'{remote_dir}/{name}')
            if pushed.returncode != 0:
                report('calls', False, f'push failed: {pushed.stderr.strip()}')
                return 1
        with tempfile.TemporaryDirectory() as temp:
            script = Path(temp) / f'{NAME}.js'
            script.write_text(HOST_SCRIPT.replace('__CONFIG__', json.dumps(config)), encoding='utf-8')
            adb('push', str(script), remote[0])

        adb('shell', 'am', 'force-stop', args.host)
        adb('shell', 'am', 'force-stop', PACKAGE)
        adb('logcat', '-b', 'crash', '-c')
        query = adb('shell', 'cmd', 'package', 'query-activities', '--brief',
                    '-a', 'android.intent.action.MAIN', '-c', 'android.intent.category.LAUNCHER', args.host)
        components = [line.strip() for line in query.stdout.splitlines() if line.strip().startswith(f'{args.host}/')]
        components.sort(key=lambda component: 'leakcanary' in component)
        # A cached host would be frozen in the middle of the script, so keep it in front.
        adb('shell', 'am', 'start', '-W', '-n', components[0])
        code = f'engines.execScriptFile(context.getExternalFilesDir(null).getAbsolutePath() + "/{NAME}.js")'
        adb('shell', f"am start -n {args.host}/{RUN_ACTIVITY} -e script '{code}'")

        first_pid = None
        pids = set()
        result = None
        deadline = time.monotonic() + args.timeout
        while result is None and time.monotonic() < deadline:
            time.sleep(1)
            pid = adb('shell', 'pidof', PACKAGE).stdout.strip()
            if pid:
                first_pid = first_pid or pid
                pids.add(pid)
            text = adb('shell', 'cat', remote[1])
            if text.returncode == 0 and text.stdout.strip():
                result = json.loads(text.stdout)
        if result is None:
            report('calls', False, f'no host result within {args.timeout} s')
            return 1

        crash = adb('logcat', '-b', 'crash', '-d').stdout
        crashed = 'SIGSEGV' in crash or f'pid: {first_pid}' in crash or PACKAGE in crash
        report('calls', not result['failures'], f"{result['calls']} calls, {len(result['failures'])} failed"
               + (f", first: {result['failures'][0][:120]}" if result['failures'] else ''))
        report('process', len(pids) == 1 and not crashed, f"{len(pids)} process(es), native crash: {crashed}")

        unstable = [key for key, runs in result['boxes'].items()
                    if any(normalize(run) != normalize(runs[0]) for run in runs)]
        boxes = sum(len(runs[0]) for runs in result['boxes'].values())
        report('stable', not unstable, f"{len(result['boxes'])} image and model pairs, {boxes} boxes"
               + (f", differ: {unstable}" if unstable else ''))
        if args.compare:
            reference = json.loads(args.compare.read_text(encoding='utf-8'))['boxes']
            differ = [key for key, runs in result['boxes'].items()
                      if key not in reference or normalize(runs[0]) != normalize(reference[key][0])]
            report('reference', not differ and set(reference) == set(result['boxes']),
                   f"{len(reference)} pairs in {args.compare.name}" + (f", differ: {differ}" if differ else ''))
        for key, times in sorted(result['times'].items()):
            # The first call of a model includes its load.
            print(f'{key}: median {statistics.median(times[1:] or times):.0f} ms, first {times[0]:.0f} ms', flush=True)
        if args.json:
            args.json.parent.mkdir(parents=True, exist_ok=True)
            args.json.write_text(json.dumps(result, ensure_ascii=False), encoding='utf-8')
    finally:
        adb('shell', 'rm', '-f', *remote)

    print(f'{sum(results)}/{len(results)} checks passed', flush=True)
    return 0 if all(results) else 1


if __name__ == '__main__':
    sys.exit(main())
