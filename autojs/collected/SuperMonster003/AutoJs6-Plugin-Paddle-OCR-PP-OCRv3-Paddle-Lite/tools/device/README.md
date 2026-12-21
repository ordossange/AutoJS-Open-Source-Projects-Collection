`check_device.py` installs this plugin on a connected arm64 device and checks it through the installed AutoJs6 host (6.8.0 or later). It needs no instrumentation APK and does not tap anything on the device.

Build the release first (`gradlew.bat :app:appendDigestToReleasedFiles`), then run from the repository root:

```powershell
python tools/device/check_device.py --serial DEVICE_SERIAL --screenshot build/reports/device/plugin-center.png
```

`--apk` checks another APK, for example a debug build, but the identity check still expects the versionName and versionCode from `version.properties`. `--host` selects another host package.

The script checks installation, the installed package, versionName and versionCode, discovery of the `org.autojs.plugin.PADDLE_OCR` service, and the application label that Plugin Center shows. It then runs a host script through `RunIntentActivity`. That script draws a Chinese sample line on the device, recognizes it with `ocr.paddle.recognizeText(img, { variant: "v3-paddle-lite" })` and opens Plugin Center. The variant makes the host use this plugin even when the ONNX Runtime edition is also installed.

Only pass/fail lines and key values are printed. Temporary files in the host's external files directory are removed after the run; the plugin stays installed.

`check_engine_thread.py` is the regression check for the crash fixed in 1.1.0 (roadmap Q14). It starts a fresh plugin process, makes concurrent calls with a small image so that they land on several binder threads, then calls `detect` with each large image on the fp32 and slim models, for several rounds. It passes when no call fails, the process stays the same without a native crash, and each image gives the same boxes in every round. `--large-only --json FILE` records reference boxes (also from a version with the crash), `--compare FILE` checks a later run against them:

```powershell
python -I tools/device/check_engine_thread.py --serial DEVICE_SERIAL --images IMAGE_DIR --large-only --rounds 3 --json reference.json
python -I tools/device/check_engine_thread.py --serial DEVICE_SERIAL --images IMAGE_DIR --compare reference.json
```

`IMAGE_DIR` holds `host-paddle_ocr_test.png` (84 x 57) and the four 1080 x 1500 screens `zh-settings.png`, `zh-notes.png`, `en-settings.png` and `en-notes.png`, made by `tools/device/make_benchmark_images.py` in the ONNX Runtime repository. Versions before the fix fail this check on the first large image.
