# Runtime and deployment

The deployable project lives under `autox/`. `autox/tools/deploy.py` validates manifests, assembles the phone bundle, replaces stale code, and preserves phone logs.

## Device contract

- AutoX.js v6 with Accessibility and screen-capture permissions.
- The Vietnamese game package `com.starlight.sg.oversea.vn` in the foreground while actions run.
- Portrait orientation.
- A 1080×2400 surface, or a compatible 20:9 surface with scaling explicitly enabled.

Deploy with an explicit ADB binary and device serial:

```bash
python3 autox/tools/deploy.py \
  --adb-path "$(command -v adb)" \
  --serial DEVICE_SERIAL \
  --run
```

On the device, enable AutoX.js Accessibility, approve screen capture, review the task switches, and press **BẮT ĐẦU**. The runtime refuses to tap when the foreground package, orientation, screenshot size, or supported geometry does not match.

## Detection model

Object detection does not require OCR. The runtime primarily uses:

1. bounded OpenCV template matching for stable icons and labels;
2. HSV/RGB sampling for enabled, disabled, and claim-button states;
3. accessibility gestures for taps and swipes;
4. optional PaddleOCR only for dynamic text that has no stable visual anchor.

Stock AutoX.js v6 builds do not guarantee a global `paddle.ocr` API. `autox/runtime/autojs/vision.js` therefore returns no OCR rows when PaddleOCR is absent. Core task manifests remain template-driven. OCR-assisted popup and text checks degrade conservatively: they do not invent a match or tap an unknown target.

The card-rank reader is also OCR-independent; it uses OpenCV masks and rank templates.

## Profiles

- `autox/config/cycle.json`: six marches, one reserved for rallies.
- `autox/config/cycle-five-march.json`: five marches, one reserved for rallies.

Treat these as reviewed examples. Formation slots, enabled tasks, reset hour, and march count must match the account before unattended use.

Runtime-generated `autox/config/device-profile.json` is intentionally ignored because it contains local device geometry and is not portable configuration.
