from __future__ import annotations

import json

import requests


def _clip_text(value: str, max_chars: int) -> str:
    if len(value) <= max_chars:
        return value
    return f"{value[:max_chars]} ...<trimmed {len(value) - max_chars} chars>"


class QwenClientError(RuntimeError):
    pass


class QwenChatClient:
    """Minimal Aliyun Bailian OpenAI-compatible chat client."""

    def __init__(
        self,
        *,
        api_key: str,
        base_url: str,
        model_name: str,
        timeout_sec: float,
        enable_thinking: bool,
        vl_high_resolution_images: bool = False,
        image_min_pixels: int | None = None,
        image_max_pixels: int | None = None,
    ):
        self.api_key = api_key
        normalized_base_url = base_url.rstrip("/")
        if normalized_base_url.endswith("/chat/completions"):
            self.endpoint = normalized_base_url
            self.base_url = normalized_base_url[: -len("/chat/completions")]
        else:
            self.base_url = normalized_base_url
            self.endpoint = f"{self.base_url}/chat/completions"
        self.model_name = model_name
        self.timeout_sec = timeout_sec
        self.enable_thinking = enable_thinking
        self.vl_high_resolution_images = vl_high_resolution_images
        self.image_min_pixels = image_min_pixels
        self.image_max_pixels = image_max_pixels

    def _build_image_content(self, base64_img: str, mime_type: str = "image/jpeg") -> dict:
        content = {
            "type": "image_url",
            "image_url": {
                "url": f"data:{mime_type};base64,{base64_img}",
            },
        }
        if self.image_min_pixels is not None:
            content["min_pixels"] = self.image_min_pixels
        if self.image_max_pixels is not None:
            content["max_pixels"] = self.image_max_pixels
        return content

    def generate_text(
        self,
        prompt: str,
        *,
        response_json: bool = False,
        temperature: float = 0.1,
        max_tokens: int | None = None,
    ) -> str:
        return self.chat(
            [{"role": "user", "content": prompt}],
            response_json=response_json,
            temperature=temperature,
            max_tokens=max_tokens,
        )

    def generate_with_image(
        self,
        base64_img: str,
        prompt: str,
        *,
        response_json: bool = False,
        temperature: float = 0.1,
        max_tokens: int | None = None,
    ) -> str:
        return self.chat(
            [
                {
                    "role": "user",
                    "content": [
                        self._build_image_content(base64_img),
                        {"type": "text", "text": prompt},
                    ],
                }
            ],
            response_json=response_json,
            temperature=temperature,
            max_tokens=max_tokens,
        )

    def chat(
        self,
        messages: list[dict],
        *,
        response_json: bool = False,
        temperature: float = 0.1,
        max_tokens: int | None = None,
    ) -> str:
        payload: dict = {
            "model": self.model_name,
            "messages": messages,
            "temperature": temperature,
            "enable_thinking": self.enable_thinking,
        }
        if response_json:
            payload["response_format"] = {"type": "json_object"}
        if max_tokens is not None:
            payload["max_tokens"] = max_tokens
        if self.vl_high_resolution_images:
            payload["vl_high_resolution_images"] = True

        try:
            response = requests.post(
                self.endpoint,
                headers={
                    "Authorization": f"Bearer {self.api_key}",
                    "Content-Type": "application/json",
                },
                json=payload,
                timeout=self.timeout_sec,
            )
        except requests.exceptions.InvalidSchema as exc:
            msg = str(exc)
            if "Missing dependencies for SOCKS support" in msg:
                raise QwenClientError(
                    "Missing dependencies for SOCKS support. Install PySocks in service venv."
                ) from exc
            raise QwenClientError(str(exc)) from exc
        except requests.exceptions.RequestException as exc:
            raise QwenClientError(str(exc)) from exc

        if not 200 <= response.status_code < 300:
            raise QwenClientError(
                f"Bailian request failed with HTTP {response.status_code}: "
                f"{_clip_text(response.text, 800)}"
            )

        try:
            data = response.json()
        except ValueError as exc:
            raise QwenClientError(f"Bailian returned non-JSON response: {_clip_text(response.text, 800)}") from exc

        choices = data.get("choices")
        if not choices:
            raise QwenClientError(
                f"Bailian response has no choices: {_clip_text(json.dumps(data, ensure_ascii=False), 800)}"
            )

        message = choices[0].get("message") or {}
        content = message.get("content")
        if isinstance(content, str):
            return content.strip()
        if isinstance(content, list):
            text_parts = []
            for item in content:
                if isinstance(item, dict):
                    value = item.get("text")
                    if isinstance(value, str):
                        text_parts.append(value)
                elif isinstance(item, str):
                    text_parts.append(item)
            if text_parts:
                return "\n".join(text_parts).strip()

        raise QwenClientError(
            f"Bailian response message has no text content: {_clip_text(json.dumps(message, ensure_ascii=False), 800)}"
        )
