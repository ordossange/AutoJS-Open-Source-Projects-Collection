"""cap_vision_verify — Vision LLM 增强验证（ollama minicpm-v4.5）

能力名: cap-vision-verify
作用: 用 Vision LLM 验证 UI XML 的判断结果（第二判断依据，破解一面之词）
开关: VISION_ENHANCE 环境变量（默认开启，未设置即 true；显式 false 才关闭，不影响旧逻辑）
用法:
  python3 cap_vision_verify.py {device_id} {judge_question} [xml_judgment] [before_shot_path]
  - 单图: 截当前屏 → Vision 识别
  - 双图: 传 before_shot_path(操作前截图) → 前后对比(操作生效/页面差异)
示例:
  python3 cap_vision_verify.py test0 "当前是什么页面？请简短回答" "页面=amap_home"
  python3 cap_vision_verify.py test0 "" "" data/vision/{before}.jpg   # 前后对比
"""

import sys, os, json, base64, urllib.request, subprocess

_INFRA = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
if _INFRA not in sys.path:
    sys.path.insert(0, _INFRA)
from bootstrap import PROJECT_ROOT, infra_script, settings

def _load_env():
    """加载 env/.env.dev 并展开 ${VAR}，确保 subprocess 调用带正确 DB_PATH/FILE_HOST"""
    import re as _re
    proj = PROJECT_ROOT
    envfile = os.path.join(proj, "env", ".env.dev")
    env = dict(os.environ)
    if os.path.exists(envfile):
        for line in open(envfile):
            line = line.strip()
            if line.startswith("export "):
                kv = line[7:].split("=", 1)
                if len(kv) == 2:
                    env[kv[0]] = kv[1].strip('"')
    env.setdefault("PHONEFLOW_PROJECT_DIR", proj)
    def expand(s):
        if not isinstance(s, str): return s
        for _ in range(6):
            m = _re.search(r'\$\{([^}]+)\}', s)
            if not m: break
            s = s.replace(m.group(0), env.get(m.group(1), ""))
        return s
    if "PHONEFLOW_DB_PATH" in env:
        env["PHONEFLOW_DB_PATH"] = expand(env["PHONEFLOW_DB_PATH"])
    return env

ENV = _load_env()
OLLAMA_URL = os.environ.get("OLLAMA_URL", "http://localhost:11434")
VISION_MODEL = os.environ.get("VISION_MODEL", "minicpm-v4.5")

def _is_enhance_enabled():
    # 默认开启：未设置 = true；显式 false/0/off = 关闭
    v = os.environ.get("VISION_ENHANCE", "true").strip().lower()
    return v not in ("0", "false", "off", "no")

# 复用 FILE_HOST 配置（bootstrap 已引入 settings），不硬编码
UPLOAD_URL = os.environ.get("VISION_UPLOAD_URL", settings.upload_url())
GET_FILE_URL = os.environ.get("VISION_GET_FILE_URL", settings.FILE_HOST + "/modeltest/get-file")

# 复用现有截图脚本（参考 src/web/app.py api_screenshot）: 截图→上传网关文件服务→返回packagePath
_SCREENSHOT_JS = r'''"use auto";
function uploadFile(path){
  var url = "{UPLOAD_URL}";
  var res = http.postMultipart(url, {fileType: "txt", fileName: "capture.7z", file: open(path)});
  var result = JSON.parse(res.body.string());
  return result.data.filePath;
}
function compressImage(path, quality){
  var img = images.read(path);
  var w = img.getWidth(), h = img.getHeight();
  var maxSide = 1080, scale = 1;
  if (w > maxSide || h > maxSide) scale = maxSide / Math.max(w, h);
  var compressed = images.scale(img, scale, scale);
  img.recycle();
  var newPath = path.replace(".png", "_compressed.jpg");
  images.save(compressed, newPath, "jpg", quality);
  compressed.recycle();
  return newPath;
}
try {
  var tmpDir = "/sdcard/test/vision_cache/";
  var tmpImg = "/sdcard/test/capture_vision.png";
  files.remove(tmpImg); files.removeDir(tmpDir); files.ensureDir(tmpDir);
  images.requestScreenCapture();
  images.captureScreen(tmpImg);
  var compressedPath = compressImage(tmpImg, 85);
  files.copy(compressedPath, tmpDir + "capture.jpg");
  var zipPath = "/sdcard/test/vision_package.7z";
  files.remove(zipPath);
  zips.A("7z", zipPath, tmpDir);
  var packagePath = uploadFile(zipPath);
  files.remove(tmpImg); files.removeDir(tmpDir); files.remove(zipPath);
  $p.__result__ = {status: "success", data: {packagePath: packagePath,
      screenW: device.width, screenH: device.height}};
} catch(e) {
  $p.__result__ = {status: "error", error: (e.message || String(e))};
}'''.replace("{UPLOAD_URL}", UPLOAD_URL)


def _screenshot(device_id):
    """复用现有截图链路: WS提交AutoJS截图→上传网关文件服务→下载图片→返回base64。失败返回 None"""
    cmd_action = infra_script("device", "cmd_action.py")
    import re
    try:
        params = json.dumps({"inject": {"probe_type": "screenshot"}})
        r = subprocess.run(["python3", cmd_action, "run", device_id, _SCREENSHOT_JS, "probe_check", params],
                           capture_output=True, text=True, timeout=40, env=ENV)
        out = r.stdout or ""
        raw = ""
        try:
            _out = json.loads(out or "{}")
            raw = (_out.get("result") or {}).get("raw", "") or ""
        except Exception:
            raw = out
        m = re.search(r'Result:\s*(\{[\s\S]*\})', raw)
        package_path = ""
        if m:
            rd = json.loads(m.group(1))
            package_path = (rd.get("data") or {}).get("packagePath", "") or ""
        if not package_path:
            return None
        # 下载 7z 包
        img_url = GET_FILE_URL + "?filePath=" + urllib.request.quote(package_path)
        resp = urllib.request.urlopen(img_url, timeout=30)
        pkg_bytes = resp.read()
        if not pkg_bytes:
            return None
        # 解压 7z 拿 capture.jpg → uuid 存 data/vision/ → 返回 {b64, local_path}（保障每次唯一）
        import io, tempfile, glob, uuid as _uuid
        try:
            import py7zr
            tmpdir = tempfile.mkdtemp(prefix="vision_")
            zpath = os.path.join(tmpdir, "pkg.7z")
            with open(zpath, "wb") as f:
                f.write(pkg_bytes)
            with py7zr.SevenZipFile(zpath) as z:
                z.extractall(tmpdir)
            # 找 capture.jpg
            jpg = None
            for root,_,files in os.walk(tmpdir):
                for fn in files:
                    if fn in ("capture.jpg","capture.png"):
                        jpg = os.path.join(root,fn); break
            if jpg:
                with open(jpg,"rb") as f:
                    img_bytes = f.read()
                b64 = base64.b64encode(img_bytes).decode()
                # 🚫 用 uuid 唯一命名存到 data/vision/ 缓存目录（防止读到旧缓存导致判断错误）
                proj = PROJECT_ROOT
                vision_dir = os.path.join(proj, "data", "vision")
                os.makedirs(vision_dir, exist_ok=True)
                unique_id = _uuid.uuid4().hex[:12]
                local_path = os.path.join(vision_dir, f"{unique_id}.jpg")
                with open(local_path, "wb") as _lf:
                    _lf.write(img_bytes)
                return {"b64": b64, "local_path": local_path}
            return None
        except ImportError:
            # 无 py7zr: 尝试直接当jpg（兼容未打包情况）
            return {"b64": base64.b64encode(pkg_bytes).decode(), "local_path": ""}
        except Exception:
            return None
    except Exception as e:
        return None

def _vision_ask(images, question):
    """调 ollama minicpm 视觉问答，返回回答。images=单图[b64] 或 双图[b64_a, b64_b](前后对比)"""
    img_list = images if isinstance(images, list) else [images]
    payload = {"model": VISION_MODEL, "prompt": question, "images": img_list, "stream": False}
    req = urllib.request.Request(OLLAMA_URL + "/api/generate", data=json.dumps(payload).encode(),
                                 headers={"Content-Type": "application/json"})
    try:
        resp = urllib.request.urlopen(req, timeout=120)
        data = json.loads(resp.read())
        return data.get("response", "")
    except Exception as e:
        return f"ERROR: {e}"

def cap_vision_verify(device_id, judge_question, xml_judgment="", before_shot_path=""):
    """Vision 增强验证。
    单图模式(默认): 截当前屏 → 问 judge_question，返回 vision_answer。
    双图对比模式: 传 before_shot_path(操作前截图路径) → 截当前屏(操作后) → 双图对比，回答"操作前后差异/是否生效"。
    """
    if not _is_enhance_enabled():
        print(json.dumps({"ok": True, "enabled": False, "match": None,
                          "reason": "VISION_ENHANCE 未开启, 跳过 Vision 验证(走现有逻辑)", "vision_answer": ""}))
        return
    # 截图（返回 {b64, local_path}，uuid 唯一落盘）
    shot = _screenshot(device_id)
    if not shot or not shot.get("b64"):
        print(json.dumps({"ok": False, "enabled": True, "match": None, "reason": "截图失败", "vision_answer": "", "local_path": ""}))
        return
    after_b64 = shot["b64"]
    after_local = shot.get("local_path", "")
    # 双图对比模式: 读操作前截图(本地路径) 与 当前截图 一起送 Vision
    if before_shot_path and os.path.exists(before_shot_path):
        try:
            with open(before_shot_path, "rb") as _bf:
                before_b64 = base64.b64encode(_bf.read()).decode()
            images = [before_b64, after_b64]
            q = judge_question or "对比这两张图: 第一张是操作前, 第二张是操作后。判断: 1)是否同一页面 2)页面是否变化/有哪些差异 3)操作是否生效。简短回答"
        except Exception:
            images, q = [after_b64], judge_question
    else:
        images, q = [after_b64], judge_question
    vision_answer = _vision_ask(images, q)
    print(json.dumps({"ok": True, "enabled": True, "match": None,
                      "mode": "dual" if len(images) == 2 else "single",
                      "vision_answer": vision_answer,
                      "xml_judgment": xml_judgment,
                      "before_shot_path": before_shot_path if os.path.exists(before_shot_path) else "",
                      "local_path": after_local,
                      "reason": "vision_answer 返回, 由调用方 LLM 判定 match"}))

if __name__ == "__main__":
    if len(sys.argv) < 3:
        print("usage: cap_vision_verify.py <device_id> <judge_question> [xml_judgment]")
        sys.exit(1)
    device = sys.argv[1]
    question = sys.argv[2]
    xml_judgment = sys.argv[3] if len(sys.argv) >= 4 else ""
    before_shot_path = sys.argv[4] if len(sys.argv) >= 5 else ""
    cap_vision_verify(device, question, xml_judgment, before_shot_path)
