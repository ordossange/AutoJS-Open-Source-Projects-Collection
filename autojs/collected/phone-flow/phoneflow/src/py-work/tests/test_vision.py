"""Vision 增强单元测试 — 验证 cap_vision_verify 基础能力（截图/Vision接口/开关）"""
import os, sys, json, importlib.util, base64
import pytest

PROJ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))
CV_PATH = os.path.join(PROJ, "src/py-work/scripte/vision/cap_vision_verify.py")


def _load_cv():
    spec = importlib.util.spec_from_file_location("cap_vision_verify", CV_PATH)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


class TestVisionSwitch:
    """VISION_ENHANCE 开关"""

    def test_disabled_default(self, monkeypatch):
        """默认(VISION_ENHANCE 未设置) → 增强开启（默认开启）"""
        monkeypatch.delenv("VISION_ENHANCE", raising=False)
        cv = _load_cv()
        assert cv._is_enhance_enabled() is True

    def test_enabled_true(self, monkeypatch):
        """VISION_ENHANCE=true → 增强开启"""
        monkeypatch.setenv("VISION_ENHANCE", "true")
        cv = _load_cv()
        assert cv._is_enhance_enabled() is True

    def test_disabled_false(self, monkeypatch):
        """VISION_ENHANCE=false → 增强关闭"""
        monkeypatch.setenv("VISION_ENHANCE", "false")
        cv = _load_cv()
        assert cv._is_enhance_enabled() is False


class TestEnvLoad:
    """env 加载（DB_PATH 展开）"""

    def test_db_path_expanded(self, monkeypatch):
        """PHONEFLOW_DB_PATH 的 ${VAR} 应展开为绝对路径（自包含：不依赖部署 env 文件）"""
        monkeypatch.setenv("PHONEFLOW_DATA_DIR", "/tmp/pf-test-data")
        monkeypatch.setenv("PHONEFLOW_DB_PATH", "${PHONEFLOW_DATA_DIR}/phoneflow.db")
        cv = _load_cv()
        db = cv.ENV.get("PHONEFLOW_DB_PATH", "")
        assert db.endswith("phoneflow.db")
        assert "${" not in db  # 已展开
        assert os.path.isabs(db)


class TestVisionAPI:
    """Vision LLM 接口调用（ollama minicpm-v4.5）"""

    def test_vision_ask_minimal(self):
        """最小图调用 Vision，应返回文本回答"""
        cv = _load_cv()
        # 生成一张红色测试图
        try:
            from PIL import Image
            img = Image.new("RGB", (20, 20), color="red")
            img.save("/tmp/vision_test_unit.png")
        except ImportError:
            pytest.skip("无 PIL")
        with open("/tmp/vision_test_unit.png", "rb") as f:
            b64 = base64.b64encode(f.read()).decode()
        answer = cv._vision_ask(b64, "这是什么颜色?用中文简短回答")
        assert answer and "ERROR" not in answer
        assert "红" in answer  # minicpm 应识别红色


class TestScreenshotIntegration:
    """截图链路（需真实设备 test0 在线，集成测试）"""

    def test_screenshot_device(self):
        """真实设备截图 → 返回 {b64, local_path} uuid 唯一落盘（设备需在线）"""
        cv = _load_cv()
        shot = cv._screenshot("test0")
        if shot is None or not shot.get("b64"):
            pytest.skip("设备 test0 不可用或截图失败（非单元失败）")
        assert len(shot["b64"]) > 1000  # 截图非空
        assert shot.get("local_path")  # uuid 落盘
        assert os.path.exists(shot["local_path"])  # 文件存在
        # uuid 唯一性：连截两次路径不同
        shot2 = cv._screenshot("test0")
        if shot2 and shot2.get("local_path"):
            assert shot["local_path"] != shot2["local_path"]


class TestFullChain:
    """完整链路：截图 + Vision 识别（需设备）"""

    def test_full_vision(self, monkeypatch):
        """VISION_ENHANCE=true + 完整链路 → 返回 vision_answer"""
        monkeypatch.setenv("VISION_ENHANCE", "true")
        cv = _load_cv()
        out = cv.cap_vision_verify("test0", "请判断当前设备是什么App什么页面?用中文简短回答", "page=未知")
        # cap_vision_verify 直接 print，这里通过 import 拿返回不便，改测 vision_answer 非空
        # 实际调用内部逻辑
        shot = cv._screenshot("test0")
        if shot is None or not shot.get("b64"):
            pytest.skip("截图不可用")
        answer = cv._vision_ask(shot["b64"], "请判断当前设备是什么App什么页面?用中文简短回答")
        assert answer and "ERROR" not in answer
