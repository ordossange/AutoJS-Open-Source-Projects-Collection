# Screen compatibility

Task coordinates, search regions, and templates use a 1080×2400 portrait reference frame.

## Recommended setup

For emulators and test devices, normalize the Android surface:

```bash
adb -s DEVICE_SERIAL shell wm size 1080x2400
```

Restart the game after changing the surface. The runtime verifies that the screenshot and reported screen size agree before the first tap.

## Native scaling

Set `"screen_scaling": true` in the selected cycle profile only when the device is portrait 20:9. Supported widths are 540–2160 pixels with aspect drift no greater than 0.5%.

When scaling is active, the runtime:

- transforms tap, swipe, crop, and search regions from reference space;
- resizes templates by the same width scale;
- maps detected boxes back into reference space;
- anchors top HUD, center dialogs, and bottom navigation independently;
- accounts for detected top and bottom safe areas.

Scaling is not a promise that every Android layout works. Different aspect ratios, split-screen surfaces, landscape orientation, screenshots that differ from the reported surface, and heavily modified game UI are rejected instead of receiving guessed taps.

## Compatibility matrix

| Environment | Setting | Result |
|---|---|---|
| 1080×2400 portrait | `screen_scaling: false` | Reference layout; safest default |
| 20:9 portrait, 540–2160 px wide | `screen_scaling: true` | Coordinates, regions, and templates scale together |
| Any other aspect or landscape | Either | Refused as uncalibrated |
| AutoX.js v6 without `paddle.ocr` | Either | Template/color tasks and card-rank recognition work; OCR-only text fallbacks are unavailable |

Object recognition and OCR are different. Stable game icons, buttons, and card ranks use OpenCV template/color matching; OCR is only an optional text reader. See [runtime and deployment](runtime.md#detection-model).

## Adding another device class

1. Capture its exact screen and screenshot dimensions.
2. Keep the game language and UI scale stable.
3. Add geometry tests before widening `autox/src/core/screen-geometry.js` or `screen-size-policy.js`.
4. Exercise representative top, center, and bottom targets on the actual device.
5. Add new templates only when automatic scaling cannot preserve a stable match.

Do not bypass the screen gate with hard-coded device coordinates. Extend the reference transform and tests instead.
