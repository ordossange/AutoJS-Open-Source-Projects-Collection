#!/usr/bin/env python3
"""Structural checks only, not a Kotlin compiler or Android build."""
from pathlib import Path
import re
import xml.etree.ElementTree as ET

root = Path(__file__).resolve().parents[1]
main = root / "app/src/main"
android = "{http://schemas.android.com/apk/res/android}"
def check(condition, label):
    if not condition:
        raise AssertionError(label)
    print("PASS", label)

xmls = list(main.rglob("*.xml"))
for p in xmls:
    ET.parse(p)
check(len(xmls) == 5, "all five Android XML files parse")
manifest = ET.parse(main / "AndroidManifest.xml").getroot()
perms = {x.attrib[android+"name"] for x in manifest.findall("uses-permission")}
check(perms == {"android.permission.INTERNET", "android.permission.RECORD_AUDIO", "android.permission.MANAGE_EXTERNAL_STORAGE"}, "network, explicit microphone and optional shared file access permissions")
app = manifest.find("application")
check(app.get(android+"allowBackup") == "false" and app.get(android+"usesCleartextTraffic") == "false", "backup and cleartext traffic disabled")
service = next(x for x in app.findall("service") if x.get(android+"name")==".DeviceService")
check(service.get(android+"permission") == "android.permission.BIND_ACCESSIBILITY_SERVICE", "service bound through Android protected permission")
voice = next(x for x in app.findall("activity") if x.get(android+"name") == ".VoiceInputActivity")
check(voice.get(android+"exported") == "false", "voice activity is private")
check((root/"README.md").read_text().startswith("# 免责声明与使用须知"), "README starts with disclaimer")
check("Apache License" in (root/"LICENSE").read_text(), "Apache license included")

sources = list(root.rglob("*.kt")) + list(root.rglob("*.kts"))
# Strip comments, strings and char literals, then check punctuation balance.
token = re.compile(r'/\*[\s\S]*?\*/|//[^\n]*|"""[\s\S]*?"""|"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[{}()\[\]]')
for p in sources:
    text = p.read_text()
    stack = []
    for m in token.finditer(text):
        t = m.group()
        if t in ("{", "(", "["):
            stack.append(t)
        elif t in ("}", ")", "]"):
            assert stack and stack.pop() == {"}":"{",")":"(","]":"["}[t], (p,t)
    assert not stack, p
    if p.suffix == ".kt":
        assert "免责声明" in text.split("package",1)[0], p
    assert not re.search(r'sk-proj-[A-Za-z0-9_-]{20,}', text), p
check(len(sources) >= 14, "Kotlin/Gradle sources and balanced delimiters, disclaimers, no embedded project key pattern")
policy = (main/"java/org/openmobile/agent/Policy.kt").read_text()
ui = (main/"java/org/openmobile/agent/MainActivity.kt").read_text()
check("Policy.disclaimer" in ui and "if (!vm.accepted)" in ui and "enabled = checked" in ui, "first-launch disclaimer gate and accessible statement")
api = (main/"java/org/openmobile/agent/ModelApi.kt").read_text()
check("followRedirects(false)" in api and "u.isHttps" in api and "invokeOnCancellation" in api, "HTTPS and cancellation safeguards present")
access=(main/"java/org/openmobile/agent/SharedStorageAccess.kt").read_text()
files=(main/"java/org/openmobile/agent/FileTools.kt").read_text()
check("Environment.isExternalStorageManager()" in access and "ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION" in access and "SharedStorageAccess.shouldOffer" in ui and "暂不授权" in ui, "one-time optional file permission request with system control")
check('getBoolean("block_screenshots",false)' in access and "window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)" in access and "ScreenshotPrivacy.apply(this)" in ui, "system screenshots allowed by default")
check("SharedStorageAccess.checkedFile" in files and "SharedStoragePolicy.allowedRelative" in files and "共享存储扫描为只读" in files, "shared storage index restricted and local")
provider=next(x for x in app.findall("provider") if x.get(android+"name")=="androidx.core.content.FileProvider")
check(provider.get(android+"exported")=="false" and provider.get(android+"grantUriPermissions")=="true" and "FLAG_GRANT_READ_URI_PERMISSION" in ui, "private file provider for explicit read grants")
check("android.intent.action.SEND" in ET.tostring(manifest,encoding="unicode") and "text/plain" in ET.tostring(manifest,encoding="unicode"), "explicit text-share target present")
storage = (main/"java/org/openmobile/agent/Storage.kt").read_text()
check("version = 2" in storage and "MIGRATION_1_2" in storage and "fallbackToDestructiveMigration" not in storage, "non-destructive migration declaration")
check("file_duplicates" in api and "b64_json" in api and "image_url" in api, "duplicate task and opt-in image API source present")
print("Static checks complete. Android compilation and device tests were NOT performed.")
