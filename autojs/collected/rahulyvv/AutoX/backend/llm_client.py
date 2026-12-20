"""
AutoX LLM Client — Ollama interface layer.

Wraps Ollama's /api/generate and /api/chat endpoints with:
  - Retry logic with exponential backoff
  - Streaming support
  - Token usage tracking
  - Model health checking
  - Configurable parameters per call

This is the ONLY place in AutoX that talks to Ollama.
All other components call this module — never Ollama directly.
"""

import json
import logging
import time
from typing import Any, Callable, Dict, Generator, List, Optional

import requests

logger = logging.getLogger(__name__)


class LLMClient:
    """
    Ollama LLM client for AutoX.

    Usage:
        llm = LLMClient(model="llama3")
        response = llm.generate("Write a hello world program")

        # Streaming
        for chunk in llm.stream("Write a hello world program"):
            print(chunk, end="", flush=True)

        # As a callable (for injection into other components)
        loop = AutonomousLoop(llm_client=llm.generate)
    """

    DEFAULT_OPTIONS = {
        "temperature": 0.2,       # Low temp = more deterministic code
        "top_p": 0.9,
        "top_k": 40,
        "num_predict": 4096,      # Max tokens to generate
        "stop": [],
    }

    def __init__(
            self,
            model: str = "llama3",
            base_url: str = "http://localhost:11434",
            timeout: int = 120,
            max_retries: int = 3,
            retry_delay: float = 2.0,
            options: Optional[Dict[str, Any]] = None,
    ):
        self.model = model
        self.base_url = base_url.rstrip("/")
        self.timeout = timeout
        self.max_retries = max_retries
        self.retry_delay = retry_delay
        self.options = {**self.DEFAULT_OPTIONS, **(options or {})}
        self._session = requests.Session()
        self._call_count = 0
        self._total_tokens = 0

        logger.info(f"[LLMClient] Initialized | model={model} | base={base_url}")

    # ── Public API ────────────────────────────

    def generate(self, prompt: str, **override_options) -> str:
        """
        Generate a completion for the given prompt.
        Retries on failure with exponential backoff.
        Returns the full response string.
        """
        options = {**self.options, **override_options}
        payload = {
            "model": self.model,
            "prompt": prompt,
            "stream": False,
            "options": options,
        }

        for attempt in range(1, self.max_retries + 1):
            try:
                logger.debug(
                    f"[LLMClient] generate() attempt {attempt} | "
                    f"prompt_len={len(prompt)} chars"
                )
                t0 = time.time()
                resp = self._session.post(
                    f"{self.base_url}/api/generate",
                    json=payload,
                    timeout=self.timeout,
                )
                resp.raise_for_status()
                data = resp.json()
                elapsed = time.time() - t0

                response_text = data.get("response", "")
                tokens_used = data.get("eval_count", 0)
                self._call_count += 1
                self._total_tokens += tokens_used

                logger.debug(
                    f"[LLMClient] Done in {elapsed:.1f}s | "
                    f"tokens={tokens_used} | "
                    f"response_len={len(response_text)} chars"
                )
                return response_text

            except requests.exceptions.ConnectionError:
                logger.error(
                    f"[LLMClient] Cannot connect to Ollama at {self.base_url}. "
                    f"Is Ollama running? (ollama serve)"
                )
                if attempt < self.max_retries:
                    time.sleep(self.retry_delay * attempt)
                else:
                    raise RuntimeError(
                        f"Ollama not reachable at {self.base_url}. "
                        "Run 'ollama serve' in a terminal."
                    )

            except requests.exceptions.Timeout:
                logger.warning(f"[LLMClient] Request timed out (attempt {attempt})")
                if attempt < self.max_retries:
                    time.sleep(self.retry_delay * attempt)
                else:
                    raise RuntimeError(f"LLM request timed out after {self.timeout}s")

            except requests.exceptions.HTTPError as e:
                status = e.response.status_code if e.response else "unknown"
                logger.error(f"[LLMClient] HTTP {status} error: {e}")
                if status == 404:
                    raise RuntimeError(
                        f"Model '{self.model}' not found. "
                        f"Run: ollama pull {self.model}"
                    )
                if attempt < self.max_retries:
                    time.sleep(self.retry_delay * attempt)
                else:
                    raise

            except Exception as e:
                logger.error(f"[LLMClient] Unexpected error: {e}")
                if attempt < self.max_retries:
                    time.sleep(self.retry_delay * attempt)
                else:
                    raise

        return ""

    def chat(self, messages: List[Dict[str, str]], **override_options) -> str:
        """
        Chat completion API (multi-turn).
        messages: [{"role": "user/assistant/system", "content": "..."}]
        """
        options = {**self.options, **override_options}
        payload = {
            "model": self.model,
            "messages": messages,
            "stream": False,
            "options": options,
        }

        for attempt in range(1, self.max_retries + 1):
            try:
                resp = self._session.post(
                    f"{self.base_url}/api/chat",
                    json=payload,
                    timeout=self.timeout,
                )
                resp.raise_for_status()
                data = resp.json()
                message = data.get("message", {})
                return message.get("content", "")

            except Exception as e:
                logger.error(f"[LLMClient] chat() attempt {attempt} failed: {e}")
                if attempt < self.max_retries:
                    time.sleep(self.retry_delay * attempt)
                else:
                    raise

        return ""

    def stream(self, prompt: str, **override_options) -> Generator[str, None, None]:
        """
        Streaming generator — yields text chunks as they arrive.
        Use for real-time output display in the frontend.

        Usage:
            for chunk in llm.stream("Write a snake game"):
                print(chunk, end="", flush=True)
        """
        options = {**self.options, **override_options}
        payload = {
            "model": self.model,
            "prompt": prompt,
            "stream": True,
            "options": options,
        }

        try:
            with self._session.post(
                    f"{self.base_url}/api/generate",
                    json=payload,
                    stream=True,
                    timeout=self.timeout,
            ) as resp:
                resp.raise_for_status()
                for line in resp.iter_lines():
                    if line:
                        try:
                            chunk_data = json.loads(line)
                            text = chunk_data.get("response", "")
                            if text:
                                yield text
                            if chunk_data.get("done", False):
                                break
                        except json.JSONDecodeError:
                            continue
        except Exception as e:
            logger.error(f"[LLMClient] stream() failed: {e}")
            yield f"\n[ERROR: {e}]"

    def stream_chat(
            self,
            messages: List[Dict[str, str]],
            **override_options
    ) -> Generator[str, None, None]:
        """Streaming chat API."""
        options = {**self.options, **override_options}
        payload = {
            "model": self.model,
            "messages": messages,
            "stream": True,
            "options": options,
        }

        try:
            with self._session.post(
                    f"{self.base_url}/api/chat",
                    json=payload,
                    stream=True,
                    timeout=self.timeout,
            ) as resp:
                resp.raise_for_status()
                for line in resp.iter_lines():
                    if line:
                        try:
                            chunk_data = json.loads(line)
                            message = chunk_data.get("message", {})
                            text = message.get("content", "")
                            if text:
                                yield text
                            if chunk_data.get("done", False):
                                break
                        except json.JSONDecodeError:
                            continue
        except Exception as e:
            logger.error(f"[LLMClient] stream_chat() failed: {e}")
            yield f"\n[ERROR: {e}]"

    # ── Model Management ──────────────────────

    def health_check(self) -> Dict[str, Any]:
        """Check if Ollama is running and the configured model is available."""
        try:
            resp = self._session.get(f"{self.base_url}/api/tags", timeout=5)
            resp.raise_for_status()
            data = resp.json()
            available_models = [m["name"] for m in data.get("models", [])]
            model_available = any(
                self.model in m or m.startswith(self.model)
                for m in available_models
            )
            return {
                "ollama_running": True,
                "model": self.model,
                "model_available": model_available,
                "available_models": available_models,
            }
        except requests.exceptions.ConnectionError:
            return {
                "ollama_running": False,
                "model": self.model,
                "model_available": False,
                "error": f"Cannot connect to {self.base_url}",
            }
        except Exception as e:
            return {
                "ollama_running": False,
                "error": str(e),
            }

    def list_models(self) -> List[str]:
        """List all locally available Ollama models."""
        try:
            resp = self._session.get(f"{self.base_url}/api/tags", timeout=5)
            resp.raise_for_status()
            return [m["name"] for m in resp.json().get("models", [])]
        except Exception:
            return []

    def switch_model(self, model: str):
        """Switch to a different model at runtime."""
        logger.info(f"[LLMClient] Switching model: {self.model} → {model}")
        self.model = model

    # ── Stats ─────────────────────────────────

    @property
    def stats(self) -> Dict[str, Any]:
        return {
            "model": self.model,
            "total_calls": self._call_count,
            "total_tokens": self._total_tokens,
        }

    def __repr__(self) -> str:
        return f"LLMClient(model={self.model}, base={self.base_url})"