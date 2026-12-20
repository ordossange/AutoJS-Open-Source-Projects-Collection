import os
import json
import logging
import base64
import threading
import time
from io import BytesIO
from PIL import Image, ImageDraw, ImageFont
import requests

from ..core.paths import project_path
from .qwen_client import QwenChatClient

logger = logging.getLogger(__name__)


def _env_bool(name: str, default: bool) -> bool:
    raw = os.getenv(name)
    if raw is None:
        return default
    return raw.strip().lower() in {"1", "true", "yes", "on"}


def _env_int(name: str, default: int) -> int:
    raw = os.getenv(name)
    if raw is None:
        return default
    try:
        return int(raw.strip())
    except (TypeError, ValueError):
        return default


def _env_float(name: str, default: float) -> float:
    raw = os.getenv(name)
    if raw is None:
        return default
    try:
        return float(raw.strip())
    except (TypeError, ValueError):
        return default


def _clip_text(value: str, max_chars: int) -> str:
    if len(value) <= max_chars:
        return value
    return f"{value[:max_chars]} ...<trimmed {len(value) - max_chars} chars>"


def _strip_markdown_json(text: str) -> str:
    value = text.strip()
    if not value.startswith("```"):
        return value

    lines = value.splitlines()
    if len(lines) >= 2:
        if lines[0].strip().startswith("```") and lines[-1].strip() == "```":
            return "\n".join(lines[1:-1]).strip()
    return value.strip("`").strip()


def _to_float(value):
    try:
        return float(value)
    except (TypeError, ValueError):
        return None


def _clamp_bbox_value(value: float) -> float:
    return max(0.0, min(1000.0, value))


def _normalize_bbox_2d(item):
    """Return (x_min, y_min, x_max, y_max) on a 0-1000 scale, or None."""
    raw = None
    source = item

    if isinstance(item, dict):
        if all(key in item for key in ("x_min", "y_min", "x_max", "y_max")):
            raw = [item["x_min"], item["y_min"], item["x_max"], item["y_max"]]
        else:
            for key in ("bbox_2d", "box_2d", "bbox", "box", "coordinates"):
                value = item.get(key)
                if isinstance(value, dict):
                    return _normalize_bbox_2d(value)
                if isinstance(value, (list, tuple)) and len(value) >= 4:
                    raw = value[:4]
                    break
    elif isinstance(item, (list, tuple)) and len(item) >= 4:
        raw = item[:4]

    if raw is None:
        logger.debug("Unable to find bbox in model item: %s", source)
        return None

    values = [_to_float(value) for value in raw[:4]]
    if any(value is None for value in values):
        logger.debug("Unable to parse bbox numbers from model item: %s", source)
        return None

    x1, y1, x2, y2 = values
    x_min, x_max = sorted((x1, x2))
    y_min, y_max = sorted((y1, y2))
    return (
        _clamp_bbox_value(x_min),
        _clamp_bbox_value(y_min),
        _clamp_bbox_value(x_max),
        _clamp_bbox_value(y_max),
    )


def _coerce_bbox_items(parsed):
    if isinstance(parsed, list):
        return parsed
    if isinstance(parsed, dict):
        for key in ("boxes", "items", "results", "detections", "elements"):
            value = parsed.get(key)
            if isinstance(value, list):
                return value
        return [parsed]
    return []


def _extract_model_item_text(item):
    if not isinstance(item, dict):
        return None
    for key in ("text", "name", "username", "nickname", "title", "content"):
        value = item.get(key)
        if isinstance(value, str) and value.strip():
            return value.strip()
    return None


def draw_grid_on_image(base64_img: str, grid_size: int = 3) -> tuple[str, int, int]:
    """Draws a grid on the image and returns the new image as base64."""
    img_data = base64.b64decode(base64_img)
    img = Image.open(BytesIO(img_data))
    draw = ImageDraw.Draw(img)
    width, height = img.size

    cell_width = width // grid_size
    cell_height = height // grid_size

    try:
        font = ImageFont.truetype("arial.ttf", size=40)
    except IOError:
        font = ImageFont.load_default()

    for i in range(1, grid_size):
        draw.line([(i * cell_width, 0), (i * cell_width, height)], fill="red", width=3)
        draw.line([(0, i * cell_height), (width, i * cell_height)], fill="red", width=3)

    for r in range(grid_size):
        for c in range(grid_size):
            cell_label = f"{chr(65+r)}{c+1}"
            draw.text((c * cell_width + 10, r * cell_height + 10), cell_label, fill="red", font=font)

    buffered = BytesIO()
    img.save(buffered, format="JPEG")
    new_base64_img = base64.b64encode(buffered.getvalue()).decode('utf-8')
    return new_base64_img, cell_width, cell_height

class VisionService:
    def __init__(self):
        self.provider = "qwen_bailian"
        self.model_name = os.getenv("QWEN_MODEL", "qwen3.5-plus").strip() or "qwen3.5-plus"
        self.api_key = (
            os.getenv("DASHSCOPE_API_KEY")
            or os.getenv("BAILIAN_API_KEY")
            or os.getenv("ALIYUN_BAILIAN_API_KEY")
            or ""
        ).strip()
        self.base_url = os.getenv(
            "QWEN_BASE_URL",
            "https://dashscope.aliyuncs.com/compatible-mode/v1",
        ).strip().rstrip("/")
        self.request_timeout_sec = max(5.0, _env_float("QWEN_REQUEST_TIMEOUT_SEC", 60.0))
        self.enable_thinking = _env_bool("QWEN_ENABLE_THINKING", False)
        self.vl_high_resolution_images = _env_bool("QWEN_VL_HIGH_RESOLUTION_IMAGES", False)
        image_min_pixels = _env_int("QWEN_IMAGE_MIN_PIXELS", 0)
        image_max_pixels = _env_int("QWEN_IMAGE_MAX_PIXELS", 0)
        self.image_min_pixels = image_min_pixels if image_min_pixels > 0 else None
        self.image_max_pixels = image_max_pixels if image_max_pixels > 0 else None
        self.log_raw_response = _env_bool("VISION_LOG_RAW_RESPONSE", True)
        self.log_parsed_response = _env_bool("VISION_LOG_PARSED_RESPONSE", True)
        self.log_max_chars = max(200, _env_int("VISION_LOG_MAX_CHARS", 5000))
        self.startup_check_enabled = _env_bool("QWEN_STARTUP_CHECK_ENABLED", True)
        self.startup_check_timeout_sec = max(
            3.0,
            _env_float("QWEN_STARTUP_CHECK_TIMEOUT_SEC", 12.0),
        )
        self._health_lock = threading.Lock()
        self._health = {
            "provider": self.provider,
            "model": self.model_name,
            "ready": False,
            "network_ok": False,
            "model_ok": False,
            "checked_at": None,
            "message": "Not checked yet.",
            "last_error": None,
        }
        self.model = None

        try:
            if not self.api_key:
                raise RuntimeError(
                    "Missing DASHSCOPE_API_KEY. Set DASHSCOPE_API_KEY to your Aliyun Bailian API key."
                )
            self.model = QwenChatClient(
                api_key=self.api_key,
                base_url=self.base_url,
                model_name=self.model_name,
                timeout_sec=self.request_timeout_sec,
                enable_thinking=self.enable_thinking,
                vl_high_resolution_images=self.vl_high_resolution_images,
                image_min_pixels=self.image_min_pixels,
                image_max_pixels=self.image_max_pixels,
            )
            logger.info(
                "Bailian Qwen client initialized successfully. model=%s base_url=%s enable_thinking=%s high_res_images=%s",
                self.model_name,
                self.base_url,
                self.enable_thinking,
                self.vl_high_resolution_images,
            )
        except Exception as e:
            logger.error(f"Failed to initialize Bailian Qwen client: {e}")
            self.model = None
            self._update_health(
                ready=False,
                network_ok=False,
                model_ok=False,
                message="Bailian Qwen model initialization failed.",
                last_error=str(e),
            )

        if self.startup_check_enabled:
            self.run_startup_health_check()
        else:
            if self.model:
                self._update_health(
                    ready=False,
                    network_ok=False,
                    model_ok=False,
                    message="Bailian Qwen startup health check disabled by config.",
                    last_error=None,
                )
            logger.info("Bailian Qwen startup health check disabled by config.")

    def _log_model_raw_response(self, tag: str, text_response: str):
        if not self.log_raw_response:
            return
        clipped = _clip_text(text_response, self.log_max_chars)
        logger.info("%s %s", tag, clipped)

    def _log_model_parsed_response(self, tag: str, payload):
        if not self.log_parsed_response:
            return
        try:
            payload_str = json.dumps(payload, ensure_ascii=False)
        except Exception:
            payload_str = str(payload)
        clipped = _clip_text(payload_str, self.log_max_chars)
        logger.info("%s %s", tag, clipped)

    def _now_string(self) -> str:
        return time.strftime("%Y-%m-%d %H:%M:%S")

    def _update_health(
        self,
        *,
        ready: bool,
        network_ok: bool,
        model_ok: bool,
        message: str,
        last_error: str | None,
    ):
        with self._health_lock:
            self._health.update(
                {
                    "ready": ready,
                    "network_ok": network_ok,
                    "model_ok": model_ok,
                    "checked_at": self._now_string(),
                    "message": message,
                    "last_error": last_error,
                }
            )

    def get_health_status(self) -> dict:
        with self._health_lock:
            return dict(self._health)

    def _run_with_timeout(self, fn, timeout_sec: float):
        result = {"value": None, "error": None}

        def runner():
            try:
                result["value"] = fn()
            except Exception as exc:
                result["error"] = exc

        thread = threading.Thread(target=runner, daemon=True)
        thread.start()
        thread.join(timeout=timeout_sec)
        if thread.is_alive():
            raise TimeoutError(f"Health check timeout after {timeout_sec:.1f}s")
        if result["error"] is not None:
            raise result["error"]
        return result["value"]

    def _network_probe(self):
        # Any HTTP response means basic egress + DNS to Bailian endpoint is alive.
        try:
            requests.get(self.base_url, timeout=6)
        except requests.exceptions.InvalidSchema as exc:
            msg = str(exc)
            if "Missing dependencies for SOCKS support" in msg:
                raise RuntimeError(
                    "Missing dependencies for SOCKS support. Install PySocks in service venv."
                ) from exc
            raise

    def _model_probe(self):
        if not self.model:
            raise RuntimeError("Model not initialized")
        response = self.model.generate_text(
            "Reply with one word: OK",
            temperature=0.1,
            max_tokens=4,
        )
        if not response:
            raise RuntimeError("Empty response from Bailian Qwen model")

    def run_startup_health_check(self):
        if not self.startup_check_enabled:
            self._update_health(
                ready=False,
                network_ok=False,
                model_ok=False,
                message="Bailian Qwen startup health check disabled by config.",
                last_error=None,
            )
            logger.info("Bailian Qwen startup health check skipped: disabled by config.")
            return

        if not self.model:
            logger.error("Bailian Qwen startup check skipped: model is not initialized.")
            return

        network_ok = False
        model_ok = False
        errors: list[str] = []

        try:
            self._run_with_timeout(self._network_probe, self.startup_check_timeout_sec)
            network_ok = True
        except Exception as exc:
            errors.append(f"Network probe failed: {exc}")

        try:
            self._run_with_timeout(self._model_probe, self.startup_check_timeout_sec)
            model_ok = True
        except Exception as exc:
            errors.append(f"Model probe failed: {exc}")

        # Model invocation is the authoritative check for Bailian availability.
        # Network probe is supplementary and may fail independently in some SOCKS setups.
        ready = model_ok
        if ready:
            if network_ok:
                message = "Bailian Qwen startup health check passed."
            else:
                message = "Bailian Qwen model probe passed, but network probe failed. Check proxy config."
            self._update_health(
                ready=True,
                network_ok=network_ok,
                model_ok=True,
                message=message,
                last_error=None,
            )
            logger.info(message)
            return

        message = " | ".join(errors) if errors else "Bailian Qwen startup health check failed."
        self._update_health(
            ready=False,
            network_ok=network_ok,
            model_ok=model_ok,
            message=message,
            last_error=message,
        )
        logger.error("Bailian Qwen startup health check failed: %s", message)

    def _mark_runtime_success(self):
        self._update_health(
            ready=True,
            network_ok=True,
            model_ok=True,
            message="Bailian Qwen request success.",
            last_error=None,
        )

    def _mark_runtime_failure(self, error: str):
        self._update_health(
            ready=False,
            network_ok=False,
            model_ok=False,
            message="Bailian Qwen request failed.",
            last_error=error,
        )

    def analyze_generic_app_screen(self, base64_img: str, package_name: str) -> dict:
        if not self.model:
            self._mark_runtime_failure("Model not initialized")
            return {"error": "Model not initialized"}

        prompt = f"""
        You are analyzing an Android screenshot for a general-purpose mobile agent.
        The current application package is '{package_name}'.

        Task:
        1. Classify the screenshot into one of these screen_type values:
           - app_home
           - content_list
           - detail_page
           - profile_page
           - settings_page
           - chat_page
           - form_page
           - permission_dialog
           - browser_page
           - media_viewer
           - other

        2. Produce a short headline that best names the visible page.
        3. Produce a concise summary of what the page is showing.
        4. Extract any obvious contact info if present (phone/email/wechat/telegram/whatsapp/etc.).
        5. Decide whether the screen looks like a potential lead surface:
           - true if there is explicit contact info or clear business/contact intent
           - false otherwise

        Return strictly valid JSON with no markdown:
        {{
            "screen_type": "enum",
            "headline": "string or null",
            "summary": "string or null",
            "contact_info": "string or null",
            "is_potential_lead": boolean,
            "reasoning": "short explanation"
        }}
        """

        try:
            text_response = self.model.generate_with_image(
                base64_img,
                prompt,
                response_json=True,
            )
            self._log_model_raw_response("[VLM RAW GENERIC ANALYSIS]:", text_response)
            raw_result = json.loads(_strip_markdown_json(text_response))
            normalized_result = self._normalize_generic_analysis_result(raw_result)
            self._log_model_parsed_response("[VLM PARSED GENERIC ANALYSIS]:", normalized_result)
            self._mark_runtime_success()
            return normalized_result
        except Exception as e:
            logger.error(f"Generic app analysis failed: {e}")
            self._mark_runtime_failure(str(e))
            return {
                "screen_type": "error",
                "headline": None,
                "summary": None,
                "contact_info": None,
                "is_potential_lead": False,
                "reasoning": str(e),
            }

    def analyze_screenshot(self, base64_img: str, package_name: str) -> dict:
        if not self.model:
            self._mark_runtime_failure("Model not initialized")
            return {"error": "Model not initialized"}

        prompt = f"""
        You are an automation agent analyzing a screenshot from an Android device.
        The current application package is '{package_name}'.
        
        Task:
        1. Identify the 'screen_type'. Options are:
           - 'android_home': The main Android launcher screen with app icons.
           - 'douyin_video_feed': The main scrolling video feed in Douyin.
           - 'douyin_personal_homepage': A user's profile page in Douyin.
           - 'douyin_search_page': The page for searching users/videos in Douyin.
           - 'other': Any other screen that doesn't fit the categories above.

        2. If the screen is 'douyin_personal_homepage', analyze it further:
           - Extract 'nickname' shown on the profile.
           - Extract 'douyin_id' if visible (e.g. 抖音号 / ID).
           - Extract 'bio' from the profile description area.
           - Extract 'contact_info' (WeChat/WX/Phone/Email) from the user's biography.
           - Determine 'is_target_customer': True if they seem like a real person (not a big brand) and have provided contact info.

        3. Return the result strictly as a valid JSON object with no markdown formatting.
           Use null for unknown fields.

        JSON Format:
        {{
            "screen_type": "enum",
            "nickname": "string or null",
            "douyin_id": "string or null",
            "bio": "string or null",
            "is_target_customer": boolean, 
            "contact_info": "string or null",
            "reasoning": "short explanation of your analysis"
        }}
        """

        try:
            text_response = self.model.generate_with_image(
                base64_img,
                prompt,
                response_json=True,
            )
            self._log_model_raw_response("[VLM RAW RESPONSE]:", text_response)
            raw_result = json.loads(_strip_markdown_json(text_response))
            normalized_result = self._normalize_analysis_result(raw_result)
            self._log_model_parsed_response("[VLM PARSED ANALYSIS]:", normalized_result)
            self._mark_runtime_success()
            return normalized_result
        except Exception as e:
            logger.error(f"Bailian Qwen analysis failed: {e}")
            self._mark_runtime_failure(str(e))
            return {"screen_type": "error", "details": str(e)}

    def _normalize_analysis_result(self, data: dict) -> dict:
        if not isinstance(data, dict):
            return {
                "screen_type": "other",
                "nickname": None,
                "douyin_id": None,
                "bio": None,
                "is_target_customer": False,
                "contact_info": None,
                "reasoning": "Invalid model output format."
            }

        return {
            "screen_type": data.get("screen_type", "other"),
            "nickname": data.get("nickname"),
            "douyin_id": data.get("douyin_id"),
            "bio": data.get("bio"),
            "is_target_customer": bool(data.get("is_target_customer", False)),
            "contact_info": data.get("contact_info"),
            "reasoning": data.get("reasoning", "")
        }

    def _normalize_generic_analysis_result(self, data: dict) -> dict:
        if not isinstance(data, dict):
            return {
                "screen_type": "other",
                "headline": None,
                "summary": "Invalid model output format.",
                "contact_info": None,
                "is_potential_lead": False,
                "reasoning": "Invalid model output format.",
            }

        return {
            "screen_type": data.get("screen_type", "other"),
            "headline": data.get("headline"),
            "summary": data.get("summary"),
            "contact_info": data.get("contact_info"),
            "is_potential_lead": bool(data.get("is_potential_lead", False)),
            "reasoning": data.get("reasoning", ""),
        }

    def generate_follow_up_advice(self, lead_entry: dict) -> dict:
        if not isinstance(lead_entry, dict):
            return self._build_follow_up_advice_fallback({}, reason="线索数据结构无效。")

        data = lead_entry.get("data", {}) if isinstance(lead_entry.get("data"), dict) else {}
        meta = lead_entry.get("meta", {}) if isinstance(lead_entry.get("meta"), dict) else {}
        insight = lead_entry.get("insight", {}) if isinstance(lead_entry.get("insight"), dict) else {}

        if not self.model:
            return self._build_follow_up_advice_fallback(
                lead_entry,
                reason="AI 模型当前不可用，已回退到规则建议。",
            )

        prompt = f"""
        你是一个中文 B2B/B2C 获客运营顾问。请基于下面的线索资料，输出可直接执行的跟进建议和首触话术。

        线索资料：
        - 昵称：{data.get("nickname") or "未知"}
        - 平台账号：{data.get("douyin_id") or "未知"}
        - 页面类型：{data.get("screen_type") or "未知"}
        - 简介：{data.get("bio") or "无"}
        - 联系方式：{data.get("contact_info") or "无"}
        - 模型判断：{data.get("reasoning") or "无"}
        - 当前状态：{meta.get("status") or "new"}
        - 已有标签：{", ".join(meta.get("tags") or []) or "无"}
        - 跟进备注：{meta.get("notes") or "无"}
        - 优先级：{insight.get("priority_label") or "待评估"}
        - 评分依据：{"；".join(insight.get("reasons") or []) or "无"}

        要求：
        1. 给出最适合的联系渠道。
        2. 给出一句简明的跟进策略。
        3. 生成一条首触话术，语气自然，不要太像模板。
        4. 生成一条二次跟进话术。
        5. 给出一个最推荐的下一步动作。
        6. 所有输出都用中文。
        7. 严格返回 JSON，不要 markdown。

        JSON 格式：
        {{
          "recommended_channel": "string",
          "contact_strategy": "string",
          "first_touch_message": "string",
          "follow_up_message": "string",
          "next_step": "string",
          "reasoning": "string"
        }}
        """

        try:
            text_response = self.model.generate_text(
                prompt,
                response_json=True,
            )
            self._log_model_raw_response("[VLM RAW FOLLOW-UP ADVICE]:", text_response)
            raw_result = json.loads(_strip_markdown_json(text_response))
            normalized = self._normalize_follow_up_advice_result(raw_result)
            normalized["source"] = self.provider
            self._log_model_parsed_response("[VLM PARSED FOLLOW-UP ADVICE]:", normalized)
            self._mark_runtime_success()
            return normalized
        except Exception as e:
            logger.error(f"Follow-up advice generation failed: {e}")
            self._mark_runtime_failure(str(e))
            return self._build_follow_up_advice_fallback(
                lead_entry,
                reason=f"AI 生成失败，已回退到规则建议。原因：{e}",
            )

    def _normalize_follow_up_advice_result(self, data: dict) -> dict:
        if not isinstance(data, dict):
            return self._build_follow_up_advice_fallback({}, reason="AI 返回格式无效。")
        return {
            "recommended_channel": str(data.get("recommended_channel") or "站内私信").strip(),
            "contact_strategy": str(data.get("contact_strategy") or "先确认对方是否有明确合作或咨询窗口，再进行轻量触达。").strip(),
            "first_touch_message": str(data.get("first_touch_message") or "你好，看到你主页信息很清晰，想进一步了解一下你的合作方式。").strip(),
            "follow_up_message": str(data.get("follow_up_message") or "补充跟进一下，如果你这边方便的话，我可以把合作思路整理成一段简短说明发你。").strip(),
            "next_step": str(data.get("next_step") or "先完成首次触达，再根据回复决定是否进入培育。").strip(),
            "reasoning": str(data.get("reasoning") or "根据联系方式、主页简介和当前线索状态生成。").strip(),
        }

    def _build_follow_up_advice_fallback(self, lead_entry: dict, reason: str) -> dict:
        data = lead_entry.get("data", {}) if isinstance(lead_entry.get("data"), dict) else {}
        meta = lead_entry.get("meta", {}) if isinstance(lead_entry.get("meta"), dict) else {}
        nickname = data.get("nickname") or data.get("douyin_id") or "你"
        contact_info = str(data.get("contact_info") or "").strip()
        bio = str(data.get("bio") or "").strip()
        status = str(meta.get("status") or "new").strip().lower()

        if any(keyword in contact_info.lower() for keyword in ["@", "email", ".com"]):
            channel = "邮箱"
        elif contact_info:
            channel = "微信/私域联系方式"
        else:
            channel = "站内私信"

        strategy = "先围绕对方主页中明确展示的业务方向切入，短句说明来意，避免上来直接推销。"
        if "合作" in bio or "商务" in bio:
            strategy = "对方主页已有商务合作信号，首触可直接围绕合作场景切入，但语气保持克制。"
        elif status in {"contacted", "nurturing"}:
            strategy = "这条线索已经进入跟进阶段，建议补充一个具体合作点或价值点，而不是重复寒暄。"

        first_touch = f"你好，看到{nickname}主页里提到的内容挺清晰的，我们这边正好在看相关合作机会，想先和你简单沟通一下是否方便。"
        if channel == "微信/私域联系方式":
            first_touch = f"你好，看到你主页里留了联系方式，我们这边在看相关合作/资源对接，先加你做个简单沟通，如果不合适也没关系。"
        follow_up = "补充跟进一下，担心你刚刚忙没看到。如果你这边方便，我可以把合作方向和适合的方式整理成一小段发你。"

        return {
            "recommended_channel": channel,
            "contact_strategy": strategy,
            "first_touch_message": first_touch,
            "follow_up_message": follow_up,
            "next_step": "先完成一次轻量首触，再根据回复内容决定是否打标签并转入培育。",
            "reasoning": reason,
            "source": "heuristic_fallback",
        }

    def get_element_coordinates(self, base64_img: str, element_description: str) -> dict:
        if not self.model:
            self._mark_runtime_failure("Model not initialized")
            return {"error": "Model not initialized"}

        # Inject timestamp to force fresh evaluation (prevent implicit caching)
        import time
        current_time = time.time()

        prompt = f"""
        Timestamp: {current_time}
        You are a UI automation assistant. 
        Task: Identify the BOUNDING BOX of the element described as: "{element_description}".
        
        Return the coordinates as a JSON object on a 1000x1000 normalized scale.
        (0,0 is top-left; 1000,1000 is bottom-right).
        
        Preferred JSON Format:
        {{
            "bbox_2d": [x_min, y_min, x_max, y_max]
        }}

        Also acceptable JSON Format:
        {{
            "x_min": int,
            "y_min": int,
            "x_max": int,
            "y_max": int
        }}
        """

        try:
            text_response = self.model.generate_with_image(
                base64_img,
                prompt,
                response_json=True,
                max_tokens=512,
            )
            self._log_model_raw_response("[VLM BOX RESPONSE]:", text_response)
            coords = json.loads(_strip_markdown_json(text_response))
            self._log_model_parsed_response("[VLM PARSED BOX]:", coords)
            bbox = _normalize_bbox_2d(coords)
            if bbox is None:
                raise ValueError(f"Invalid bbox response: {coords}")
            
            # Convert normalized (1000x1000) to actual pixels
            img = Image.open(BytesIO(base64.b64decode(base64_img)))
            width, height = img.size
            
            # Calculate Center from Bounding Box
            x_min, y_min, x_max, y_max = bbox
            norm_x = (x_min + x_max) / 2
            norm_y = (y_min + y_max) / 2
            
            real_x = int(norm_x / 1000 * width)
            real_y = int(norm_y / 1000 * height)
            
            logger.info(f"[COORDS DEBUG] Box: {bbox} -> Center Real: ({real_x}, {real_y})")
            self._mark_runtime_success()
            return {"x": real_x, "y": real_y, "width": width, "height": height}

        except Exception as e:
            logger.error(f"Coordinate retrieval failed: {e}")
            self._mark_runtime_failure(str(e))
            return {"error": str(e)}

    def get_multiple_element_coordinates(self, base64_img: str, element_description: str) -> list[dict]:
        if not self.model:
            self._mark_runtime_failure("Model not initialized")
            return [{"error": "Model not initialized"}]

        import time
        current_time = time.time()

        prompt = f"""
        Timestamp: {current_time}
        Task: Detect ALL instances of the element described as: "{element_description}".
        
        Return a LIST of JSON objects, each representing a bounding box on a 1000x1000 normalized scale.
        Sort the list by vertical position (y_min) from top to bottom.
        
        Preferred JSON Format:
        [
            {{
                "bbox_2d": [x_min, y_min, x_max, y_max],
                "text": "visible text if readable, otherwise null",
                "label": "string"
            }},
            ...
        ]

        Also acceptable JSON Format:
        [
            {{
                "x_min": int,
                "y_min": int,
                "x_max": int,
                "y_max": int
            }},
            ...
        ]
        """

        try:
            text_response = self.model.generate_with_image(
                base64_img,
                prompt,
                response_json=True,
                max_tokens=1200,
            )
            self._log_model_raw_response("[VLM MULTI-BOX RESPONSE]:", text_response)
            parsed = json.loads(_strip_markdown_json(text_response))
            self._log_model_parsed_response("[VLM PARSED MULTI-BOX]:", parsed)
            boxes = _coerce_bbox_items(parsed)

            results = []
            img = Image.open(BytesIO(base64.b64decode(base64_img)))
            width, height = img.size
            
            for box in boxes:
                bbox = _normalize_bbox_2d(box)
                if bbox is None:
                    logger.warning("Skipping invalid model bbox item: %s", box)
                    continue

                # Calculate Center
                x_min, y_min, x_max, y_max = bbox
                norm_x = (x_min + x_max) / 2
                norm_y = (y_min + y_max) / 2
                real_x = int(norm_x / 1000 * width)
                real_y = int(norm_y / 1000 * height)
                real_x_min = int(x_min / 1000 * width)
                real_y_min = int(y_min / 1000 * height)
                real_x_max = int(x_max / 1000 * width)
                real_y_max = int(y_max / 1000 * height)
                result = {
                    "x": real_x,
                    "y": real_y,
                    "width": width,
                    "height": height,
                    "bbox_2d": [x_min, y_min, x_max, y_max],
                    "x_min": real_x_min,
                    "y_min": real_y_min,
                    "x_max": real_x_max,
                    "y_max": real_y_max,
                    "box_width": max(0, real_x_max - real_x_min),
                    "box_height": max(0, real_y_max - real_y_min),
                }
                if isinstance(box, dict) and box.get("label"):
                    result["label"] = str(box["label"])
                text = _extract_model_item_text(box)
                if text:
                    result["text"] = text
                results.append(result)

            results.sort(key=lambda item: item["y"])
            
            logger.info(f"[MULTI-COORDS DEBUG] Found {len(results)} items.")
            self._mark_runtime_success()
            return results

        except Exception as e:
            logger.error(f"Multi-coordinate retrieval failed: {e}")
            self._mark_runtime_failure(str(e))
            return [{"error": str(e)}]

    def get_element_grid_cell(self, base64_img: str, element_description: str, grid_size: int = 5) -> dict:
        if not self.model:
            self._mark_runtime_failure("Model not initialized")
            return {"error": "Model not initialized"}

        prompt = f"""
        You are a UI automation assistant. Analyze the image with the red grid overlay.
        Your task is to identify which grid cell contains the element described as: "{element_description}".

        Return the single, most relevant cell ID (e.g., A1, B2, C3).
        
        Return the result strictly as a valid JSON object.
        
        JSON Format:
        {{
            "cell": "string"
        }}
        """

        try:
            gridded_img_b64, cell_w, cell_h = draw_grid_on_image(base64_img, grid_size)
            
            # Debug: Save gridded image
            try:
                debug_dir = str(project_path(os.getenv("VISION_DEBUG_DIR", "runtime/vision_debug")))
                os.makedirs(debug_dir, exist_ok=True)
                with open(os.path.join(debug_dir, "latest_grid.jpg"), "wb") as f:
                    f.write(base64.b64decode(gridded_img_b64))
            except Exception as e:
                logger.warning(f"Failed to save debug grid image: {e}")

            text_response = self.model.generate_with_image(
                gridded_img_b64,
                prompt,
                response_json=True,
                max_tokens=128,
            )
            self._log_model_raw_response("[VLM RAW RESPONSE]:", text_response)
            data = json.loads(_strip_markdown_json(text_response))
            self._log_model_parsed_response("[VLM PARSED GRID]:", data)
            data['cell_width'] = cell_w
            data['cell_height'] = cell_h
            self._mark_runtime_success()
            return data
            
        except Exception as e:
            logger.error(f"Grid cell retrieval failed: {e}")
            self._mark_runtime_failure(str(e))
            return {"error": str(e)}
