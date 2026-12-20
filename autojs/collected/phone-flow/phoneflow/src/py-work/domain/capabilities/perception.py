"""Perception 能力 — 对应 DSL [#Perception]（确定性，原始采集）

probe_plane: 抓全量 UI XML（直连实现：合成脚本 → device.submit → 下载 7z → 本地解析）
           ⚠️ 不再经 cmd_meta 脚本（消除桥接层），但链路相同（dumpUiHierarchy→上传→下载→解析）
"""

import os
import re
import json
import base64
import urllib.request

from ..infrastructure import device
from ..infrastructure.log import info

try:
    from config import settings
except Exception:
    settings = None


_UPLOAD_URL = (settings.upload_url() if settings else os.environ.get("VISION_UPLOAD_URL", ""))
_GET_FILE_URL = (settings.FILE_HOST + "/modeltest/get-file" if settings and getattr(settings, "FILE_HOST", None) else "")


def _plane_script(upload_url: str) -> str:
    """合成 probe-plane 设备脚本（dumpUiHierarchy → 7z 压缩 → 上传 → 返回 filePath）"""
    return '''"use auto";
function uploadFile(path){
  var url = "{UPLOAD_URL}";
  var res = http.postMultipart(url, {fileType: "txt", fileName: "layout.7z", file: open(path)});
  var result = JSON.parse(res.body.string());
  return result.data.filePath;
}
try {
  files.ensureDir("/sdcard/test/");
  var xmlPath = "/sdcard/test/probe_layout.xml";
  var zipPath = "/sdcard/test/probe_layout.7z";
  files.remove(xmlPath);
  files.remove(zipPath);
  files.write(xmlPath, dumpUiHierarchy(), "utf-8");
  zips.A("7z", zipPath, xmlPath);
  files.remove(xmlPath);
  var uploaded = uploadFile(zipPath);
  files.remove(zipPath);
  $p.__result__ = {status: "success", data: {zipPath: uploaded, screenW: device.width, screenH: device.height}};
} catch(e) {
  $p.__result__ = {status: "error", error: (e.message || String(e))};
}'''.replace("{UPLOAD_URL}", upload_url)


def probe_plane(device_id: str, owner: str = "") -> dict:
    """抓全量 UI XML（probe-plane）→ {ok, xmlPath, localPath, xmlPreview, visibleTexts...}

    直连实现：device.submit 合成脚本 → 解析 filePath → 下载 7z → py7zr 解压 → 读 layout.xml
    """
    if not _UPLOAD_URL or not _GET_FILE_URL:
        return {"ok": False, "error": "UPLOAD_URL/GET_FILE_URL 未配置（settings 不可用）"}

    r = device.submit(device_id, _plane_script(_UPLOAD_URL), owner or "probe_check", timeout=60)
    if not r.get("ok"):
        return {"ok": False, "error": r.get("error", "probe-plane submit failed")}

    # 解析 zipPath（filePath）
    result = r.get("result")
    if isinstance(result, dict):
        raw = result.get("raw", "") if "zipPath" not in result else ""
        data = result if "zipPath" in result else None
    else:
        raw = str(result or "")
        data = None
    if data is None and raw:
        m = re.search(r'Result:\s*(\{[\s\S]*\})', raw or "")
        if m:
            try:
                data = (json.loads(m.group(1)).get("data", {}) or {})
            except Exception:
                data = None
    if not data or not data.get("zipPath"):
        return {"ok": False, "error": f"probe-plane 无 zipPath: {raw[:200]}"}

    zip_path = data["zipPath"]
    # 下载 7z
    try:
        img_url = _GET_FILE_URL + "?filePath=" + urllib.request.quote(zip_path)
        resp = urllib.request.urlopen(img_url, timeout=30)
        pkg_bytes = resp.read()
    except Exception as e:
        return {"ok": False, "error": f"下载 probe 包失败: {e}"}

    # 解压取 layout.xml
    local_path = _extract_layout(pkg_bytes)
    if not local_path:
        return {"ok": False, "error": "解压 probe 包无 layout.xml"}

    try:
        xml_text = open(local_path, encoding="utf-8", errors="ignore").read()
    except Exception as e:
        return {"ok": False, "error": f"读 layout.xml 失败: {e}"}

    return {
        "ok": True,
        "xmlPath": zip_path,
        "localPath": local_path,
        "xmlLength": len(xml_text),
        "xmlPreview": xml_text[:2000],
        "visibleTexts": extract_visible_texts(xml_text),
    }


def _extract_layout(pkg_bytes: bytes) -> str:
    """7z 包解压取 layout.xml，存 data/probe/{uuid}.xml → 返回 local path"""
    import io, tempfile, uuid as _uuid
    try:
        import py7zr
        tmpdir = tempfile.mkdtemp(prefix="plane_")
        zpath = os.path.join(tmpdir, "pkg.7z")
        with open(zpath, "wb") as f:
            f.write(pkg_bytes)
        with py7zr.SevenZipFile(zpath) as z:
            z.extractall(tmpdir)
        # 找 layout.xml
        for root, _, files in os.walk(tmpdir):
            for fn in files:
                if fn in ("probe_layout.xml", "layout.xml"):
                    src = os.path.join(root, fn)
                    probe_dir = os.path.join(os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))), "data", "probe")
                    os.makedirs(probe_dir, exist_ok=True)
                    dst = os.path.join(probe_dir, f"{_uuid.uuid4().hex[:12]}.xml")
                    with open(src, "rb") as sf:
                        with open(dst, "wb") as df:
                            df.write(sf.read())
                    return dst
    except Exception as e:
        info("EXPLORE", f"解压 layout 失败: {e}")
    return ""


def extract_visible_texts(xml_text: str) -> list:
    """从 XML 文本提取可见文本列表（对齐 cmd_meta._extract_visible_texts_from_xml 语义）"""
    nodes = re.findall(r'<node[^>]*>', xml_text)
    result = []
    for n in nodes:
        a = dict(re.findall(r'(\w+)="([^"]*)"', n))
        txt = a.get('text', '').strip()
        if not txt:
            continue
        if a.get('visibleToUser', a.get('visible', 'true')) != 'true':
            continue
        m = re.match(r'\[(\d+),(\d+)\]\[(\d+),(\d+)\]', a.get('bounds', ''))
        if not m:
            continue
        l, t, r, b = map(int, m.groups())
        if l < 0 or t < 0 or r > 1080 or b > 2400:
            continue
        if r <= l or b <= t:
            continue
        result.append({"text": txt, "bounds": [l, t, r, b],
                       "clickable": a.get('clickable', 'false') == 'true'})
    return result
