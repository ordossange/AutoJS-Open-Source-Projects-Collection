# Git Upload Checklist

Before pushing this repository:

- [x] Debug build passes: `.\gradlew.bat :app:assembleDebug`
- [x] Release build passes: `.\gradlew.bat :app:assembleRelease`
- [x] `.gitignore` excludes local caches, build outputs, APKs, signing files, and `local.properties`
- [x] README uses the actual package name: `org.autojs.plugin.ppocrv6`
- [x] Old PP-OCRv5/ONNX documents are marked as historical

Recommended device checks before tagging a release:

- [ ] AutoJS loads plugin with `$plugins.load("org.autojs.plugin.ppocrv6")`
- [ ] `initDefault()` works on CPU
- [ ] `initGpuDefault()` works or fails gracefully on unsupported Vulkan devices
- [ ] `initAuto()` falls back to CPU when GPU init fails
- [ ] `detect()` and `detectText()` work on a real screenshot
- [ ] Stop/start the same AutoJS script twice without force-stopping AutoJS
- [ ] `reset()` then re-init with a different model/device

Do not commit private release keystores. The bundled Gradle release config uses
the Android debug keystore only for local testing.
