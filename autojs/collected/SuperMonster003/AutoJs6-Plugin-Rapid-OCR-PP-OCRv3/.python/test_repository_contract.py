"""Source-level release contracts; device/Binder tests remain separate."""
from pathlib import Path
import hashlib
import json
import re
import unittest
import xml.etree.ElementTree as ET
import zipfile

ROOT = Path(__file__).resolve().parents[1]
A = "{http://schemas.android.com/apk/res/android}"
LOCALES = ["values", "values-en", "values-ar", "values-es", "values-fr", "values-ja", "values-ko", "values-ru", "values-zh", "values-zh-rHK", "values-zh-rTW"]
LANGS = {"en", "ar", "es", "fr", "ja", "ko", "ru", "zh-Hans", "zh-Hant-HK", "zh-Hant-TW"}

class RepositoryContractTest(unittest.TestCase):
    def test_wake_contract_is_resolvable_and_permission_protected(self):
        manifest = ET.parse(ROOT / "app/src/main/AndroidManifest.xml").getroot()
        self.assertIn("org.autojs.permission.PLUGIN", [item.get(A+"name") for item in manifest.findall("uses-permission")])
        app = manifest.find("application")
        self.assertEqual("false", app.get(A+"allowBackup"))
        declaration = next(item for item in app.findall("meta-data") if item.get(A+"name") == "org.autojs.plugin.WAKE_ACTIVITY")
        target = declaration.get(A+"value")
        wake = next(item for item in app.findall("activity") if item.get(A+"name") == target)
        for key in ["exported", "excludeFromRecents", "finishOnTaskLaunch"]:
            self.assertEqual("true", wake.get(A+key))
        self.assertEqual("org.autojs.permission.PLUGIN", wake.get(A+"permission"))
        self.assertEqual("@android:style/Theme.NoDisplay", wake.get(A+"theme"))
        self.assertIn("org.autojs.plugin.action.WAKE", [item.get(A+"name") for item in wake.findall("intent-filter/action")])
        self.assertIn("android.intent.category.DEFAULT", [item.get(A+"name") for item in wake.findall("intent-filter/category")])
        source = list((ROOT/"app/src/main").rglob(target.rsplit(".",1)[-1]+".kt")) + list((ROOT/"app/src/main").rglob(target.rsplit(".",1)[-1]+".java"))
        self.assertTrue(source, "Wake class source must exist")
        self.assertIn("finish()", source[0].read_text(encoding="utf-8"))

    def test_localized_resources_are_complete_and_normalized(self):
        resources = ROOT / "app/src/main/res"
        mapping = {}
        for locale in LOCALES:
            path = resources / locale / "strings.xml"
            tree = ET.parse(path).getroot()
            strings = {item.get("name"): "".join(item.itertext()) for item in tree.findall("string")}
            self.assertIn("plugin_description", strings, locale)
            self.assertEqual(list(strings), sorted(strings), locale)
            self.assertEqual(len(tree), len(strings), locale)
            self.assertNotIn("app_name", strings, locale)
            self.assertFalse(re.search(r"[.,!?;:]$", strings["plugin_description"]), locale)
            self.assertFalse(re.search("[，。；：！？（）【】、…“”‘’]", path.read_text(encoding="utf-8")), locale)
            mapping[locale] = strings
        for name in mapping["values"].keys() & mapping["values-en"].keys():
            self.assertEqual(mapping["values"][name], mapping["values-en"][name], name)

    def test_changelog_language_set_and_current_version(self):
        sources = ROOT / ".changelog"
        self.assertEqual(LANGS, {path.stem[5:] for path in sources.glob("lang_*.json")})
        self.assertFalse(list(sources.glob("CHANGELOG*.md")))
        version = re.search(r"^VERSION_NAME=(\d+\.\d+\.\d+)", (ROOT/"version.properties").read_text(), re.M).group(1)
        for path in sources.glob("lang_*.json"):
            data = json.loads(path.read_text(encoding="utf-8"))
            self.assertIn("v"+version, data["$data"], path.name)
        self.assertIn("简体中文", (ROOT/"README.md").read_text(encoding="utf-8"))

    def test_icon_and_public_build_platform(self):
        self.assertTrue((ROOT/"app/src/main/res/mipmap/ic_launcher.png").read_bytes().startswith(b"\x89PNG\r\n\x1a\n"))
        settings = (ROOT/"settings.gradle.kts").read_text(encoding="utf-8")
        # Any published release is acceptable; both shared plugins must use the same explicit version.
        versions = {plugin: re.search(rf'id\("io\.github\.supermonster003\.{plugin}"\) version "(\d+\.\d+\.\d+)"', settings)
                    for plugin in ["autojs6-platform-versions", "autojs6-native-alignment"]}
        self.assertTrue(all(versions.values()), versions)
        self.assertEqual(1, len({match.group(1) for match in versions.values()}), versions)
        self.assertNotIn("autojs.buildPlugins.includeBuild", settings)
        self.assertNotIn("mavenLocal", settings)
        name = re.search(r'rootProject.name\s*=\s*"([^"]+)"', settings).group(1)
        self.assertEqual(name.lower(), name)

    def test_sixteen_kb_native_contract(self):
        """16 KB roadmap P2.4, X1 and P5.1 guards; device runs remain the runtime evidence."""
        manifest_text = (ROOT/"app/src/main/AndroidManifest.xml").read_text(encoding="utf-8")
        self.assertNotIn("pageSizeCompat", manifest_text)
        app = ET.fromstring(manifest_text).find("application")
        declared = {item.get(A+"name"): item.get(A+"value") for item in app.findall("meta-data")}
        self.assertEqual("16384", declared.get("org.autojs.plugin.contract.NATIVE_PAGE_ALIGNMENT"))
        application_build = (ROOT/"app/build.gradle.kts").read_text(encoding="utf-8")
        self.assertIn('id("io.github.supermonster003.autojs6-native-alignment")', application_build)
        self.assertIn("jniLibs.useLegacyPackaging = true", application_build)
        self.assertNotIn("autojs.nativeAlignment.skip", application_build)
        cmake = (ROOT/"libs/rapidocr/src/main/cpp/CMakeLists.txt").read_text(encoding="utf-8")
        link = re.search(r"target_link_options\(RapidOcr PRIVATE([^)]*)\)", cmake)
        self.assertIsNotNone(link, "libRapidOcr.so must carry explicit page-size link flags")
        for flag in ["-Wl,-z,max-page-size=16384", "-Wl,-z,common-page-size=16384"]:
            self.assertIn(flag, link.group(1))
        commands = "\n".join(line for line in cmake.splitlines() if not line.lstrip().startswith("#"))
        self.assertNotRegex(commands, r"(?i)openmp", "a second static OpenMP runtime aborts beside Paddle Lite")
        module = (ROOT/"libs/rapidocr/build.gradle.kts").read_text(encoding="utf-8")
        self.assertIn('"-DANDROID_STL=c++_shared"', module, "libopencv_java4.so needs the packaged libc++_shared.so")
        self.assertIn("com.microsoft.onnxruntime:onnxruntime-android:", module)
        self.assertNotIn("OnnxruntimeBuilder", module)
        properties = dict(line.split("=", 1) for line in (ROOT/"version.properties").read_text(encoding="utf-8").splitlines() if "=" in line and not line.startswith("#"))
        ndk = tuple(int(part) for part in properties["RAPID_OCR_NDK_VERSION"].split(".")[:2])
        self.assertGreaterEqual(ndk, (28, 2), "the roadmap NDK floor is r28.2")

    def test_third_party_provenance_records(self):
        properties = dict(line.split("=", 1) for line in (ROOT/"version.properties").read_text(encoding="utf-8").splitlines() if "=" in line and not line.startswith("#"))
        abis = {"arm64-v8a", "armeabi-v7a", "x86", "x86_64"}
        runtime = json.loads((ROOT/"libs/rapidocr/onnxruntime.provenance.json").read_text(encoding="utf-8"))
        self.assertEqual(properties["RAPID_OCR_ONNX_RUNTIME_VERSION"], runtime["version"])
        self.assertTrue(runtime["artifact"]["coordinates"].endswith(":" + runtime["version"] + "@aar"))
        self.assertRegex(runtime["artifact"]["sha256"], r"^[0-9a-f]{64}$")
        self.assertEqual(abis, {item["abi"] for item in runtime["libraries"]})
        for item in runtime["libraries"]:
            self.assertRegex(item["sha256"], r"^[0-9a-f]{64}$")
            if item["abi"] in {"arm64-v8a", "x86_64"}:
                self.assertGreaterEqual(item["min_load_alignment"], 16384, item["abi"])
        models = json.loads((ROOT/"libs/rapidocr/models.provenance.json").read_text(encoding="utf-8"))
        self.assertEqual(properties["RAPID_OCR_ONNX_VERSION"], models["version"])
        engine = (ROOT/"libs/rapidocr/src/main/java/com/benjaminwan/ocrlibrary/OcrEngine.java").read_text(encoding="utf-8")
        self.assertEqual(set(re.findall(r'"models/([^"]+)"', engine)), {item["file"] for item in models["assets"]})
        for item in models["assets"]:
            self.assertRegex(item["sha256"], r"^[0-9a-f]{64}$")
            self.assertGreater(item["bytes"], 0)
        # The engine links a private static OpenCV from the official SDK and ships no libopencv_java4.so.
        version = properties["RAPID_OCR_OPENCV_VERSION"]
        opencv = json.loads((ROOT/f"libs/opencv-android-sdk-{version}.provenance.json").read_text(encoding="utf-8"))
        self.assertEqual(version, opencv["opencvVersion"])
        self.assertEqual("static", opencv["linkage"])
        self.assertEqual(version, opencv["upstream"]["tag"])
        self.assertRegex(opencv["upstream"]["commit"], r"^[0-9a-f]{40}$")
        self.assertRegex(opencv["upstream"]["archiveSha256"], r"^[0-9a-f]{64}$")
        self.assertEqual(abis, set(opencv["staticLibraries"]))
        for abi, libraries in opencv["staticLibraries"].items():
            self.assertIn(f"staticlibs/{abi}/libopencv_core.a", libraries)
            self.assertIn(f"staticlibs/{abi}/libopencv_imgproc.a", libraries)
            for digest in libraries.values():
                self.assertRegex(digest, r"^[0-9a-f]{64}$")
        self.assertFalse(list((ROOT/"libs").glob("opencv-native-*")), "The OpenCV plugin donor AAR must not return")
        exports = (ROOT/"libs/rapidocr/src/main/cpp/RapidOcr.map").read_text(encoding="utf-8")
        self.assertIn("Java_*;", exports)
        self.assertIn("local:", exports)


    def test_fixed_android_upgrade_offset(self):
        text = (ROOT / "version.properties").read_text(encoding="utf-8")
        build = int(re.search(r"^VERSION_BUILD=(\d+)$", text, re.M).group(1))
        offset = int(re.search(r"^VERSION_CODE_OFFSET=(\d+)$", text, re.M).group(1))
        self.assertEqual(4, offset, "The migration offset is fixed to preserve Android upgrade ordering")
        self.assertGreaterEqual(build + offset, 23)

if __name__ == "__main__": unittest.main()
