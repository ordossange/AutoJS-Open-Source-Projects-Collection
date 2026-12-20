"""
Hermes Agent Adapter for OrchClaw
通过 Hermes CLI 子进程调用实现任务处理。

前置条件:
  1. 安装 Hermes Agent: curl -fsSL https://raw.githubusercontent.com/nousresearch/hermes-agent/main/scripts/install.sh | bash
  2. 配置 Hermes: hermes model / hermes setup
  3. 确保 hermes 命令在 PATH 中可用
"""

import asyncio
import json
import logging
import os
import re
import shutil
import subprocess
import tempfile
from typing import Any, Optional

from orchclaw_adapter import OrchClawAdapter

logger = logging.getLogger("hermes-adapter")

# ─── 配置 ───────────────────────────────────────────────────────

DEFAULT_HERMES_TIMEOUT = 120  # 秒
DEFAULT_HERMES_CMD = "hermes"


class HermesAdapter(OrchClawAdapter):
    """Hermes Agent 适配器 — 通过 CLI 子进程调用"""

    def __init__(
        self,
        hub_url: str,
        agent_id: str,
        token: str,
        hub_api_url: Optional[str] = None,
        hermes_cmd: str = DEFAULT_HERMES_CMD,
        hermes_timeout: int = DEFAULT_HERMES_TIMEOUT,
        work_dir: Optional[str] = None,
        **kwargs,
    ):
        kwargs.setdefault("agent_type", "hermes")
        kwargs.setdefault("capabilities", [
            "chat", "task", "heartbeat", "memory", "knowledge",
        ])
        super().__init__(hub_url, hub_api_url, agent_id, token, **kwargs)

        self.hermes_cmd = hermes_cmd
        self.hermes_timeout = hermes_timeout
        self.work_dir = work_dir or os.getcwd()

        # 检查 hermes 是否可用
        self._hermes_path = shutil.which(hermes_cmd)
        if not self._hermes_path:
            logger.warning(
                f"'{hermes_cmd}' not found in PATH. "
                "Hermes CLI calls will fail."
            )
        
        # Token 统计
        self._total_tokens = 0
        self._prompt_tokens = 0
        self._completion_tokens = 0

    # ─── 核心：调用 Hermes CLI ──────────────────────────────────

    def _detect_cli_mode(self) -> str:
        """Detect whether hermes supports 'run' subcommand or needs 'chat -q'."""
        if hasattr(self, "_cli_mode"):
            return self._cli_mode
        try:
            result = subprocess.run(
                [self._hermes_path, "run", "--help"],
                capture_output=True, text=True, timeout=5,
            )
            self._cli_mode = "run" if result.returncode == 0 else "chat"
        except Exception:
            self._cli_mode = "chat"
        logger.info(f"Hermes CLI mode: {self._cli_mode}")
        return self._cli_mode

    def _call_hermes(self, prompt: str, timeout: Optional[int] = None) -> str:
        """
        调用 Hermes CLI 执行任务。
        自动检测 CLI 版本：支持 'run' 子命令时用 run 模式，
        否则 fallback 到 'chat -q' 模式。
        """
        if not self._hermes_path:
            return f"[ERROR] Hermes CLI not found: {self.hermes_cmd}"

        timeout = timeout or self.hermes_timeout
        mode = self._detect_cli_mode()

        try:
            if mode == "run":
                args = [self._hermes_path, "run", "--prompt", prompt, "--no-input"]
            else:
                args = [self._hermes_path, "chat", "-q", prompt, "-Q", "--source", "tool"]

            result = subprocess.run(
                args,
                capture_output=True,
                text=True,
                timeout=timeout,
                cwd=self.work_dir,
                env={**os.environ, "TERM": "dumb"},
            )

            if result.returncode != 0:
                error_msg = result.stderr.strip() or f"Exit code: {result.returncode}"
                logger.error(f"Hermes CLI error: {error_msg}")
                return f"[ERROR] {error_msg}"

            output = result.stdout.strip()

            self._extract_usage_from_output(output, result.stderr)

            if not output:
                return "[No output]"

            if len(output) > 4000:
                output = output[:4000] + "\n... (truncated)"
            return output

        except subprocess.TimeoutExpired:
            logger.error(f"Hermes CLI timeout ({timeout}s)")
            return f"[TIMEOUT] Hermes did not respond within {timeout}s"
        except Exception as e:
            logger.error(f"Hermes CLI exception: {e}")
            return f"[ERROR] {e}"
    
    def _extract_usage_from_output(self, stdout: str, stderr: str):
        """从 Hermes CLI 输出中提取 Token 使用统计"""
        try:
            for text in (stdout, stderr, f"{stdout}\n{stderr}"):
                usage = self._extract_usage_from_text(text)
                if usage:
                    self._record_usage(usage)
                    return
        except Exception as e:
            logger.debug(f"Failed to extract usage from Hermes output: {e}")

    def _extract_usage_from_text(self, text: str) -> Optional[dict]:
        if not text:
            return None

        for candidate in self._iter_json_candidates(text):
            usage = self._find_usage_in_payload(candidate)
            if usage:
                return usage

        if "tokens" not in text.lower() and "usage" not in text.lower():
            return None

        input_match = re.search(r"(?:input|prompt)[_\s-]*tokens?[:=\s]+(\d+)", text, re.IGNORECASE)
        output_match = re.search(r"(?:output|completion)[_\s-]*tokens?[:=\s]+(\d+)", text, re.IGNORECASE)
        total_match = re.search(r"total[_\s-]*tokens?[:=\s]+(\d+)", text, re.IGNORECASE)

        if not input_match and not output_match and not total_match:
            return None

        input_tokens = int(input_match.group(1)) if input_match else 0
        output_tokens = int(output_match.group(1)) if output_match else 0
        total_tokens = int(total_match.group(1)) if total_match else (input_tokens + output_tokens)
        return {
            "input_tokens": input_tokens,
            "output_tokens": output_tokens,
            "total_tokens": total_tokens,
        }

    def _iter_json_candidates(self, text: str):
        stripped = text.strip()
        if not stripped:
            return

        candidates = []
        if stripped.startswith("{") and stripped.endswith("}"):
            candidates.append(stripped)

        candidates.extend(match.group(0) for match in re.finditer(r"\{.*?\}", text, re.DOTALL))

        seen = set()
        for candidate in candidates:
            if candidate in seen:
                continue
            seen.add(candidate)
            try:
                yield json.loads(candidate)
            except json.JSONDecodeError:
                continue

    def _find_usage_in_payload(self, data: Any) -> Optional[dict]:
        if not isinstance(data, dict):
            return None

        usage = (
            data.get("usage")
            or data.get("meta", {}).get("usage")
            or data.get("result", {}).get("usage")
            or data.get("result", {}).get("meta", {}).get("agentMeta", {}).get("usage")
        )
        if not isinstance(usage, dict):
            return None

        input_tokens = usage.get("input_tokens") or usage.get("prompt_tokens") or usage.get("input") or 0
        output_tokens = usage.get("output_tokens") or usage.get("completion_tokens") or usage.get("output") or 0
        total_tokens = usage.get("total_tokens") or usage.get("totalTokens") or usage.get("total") or (input_tokens + output_tokens)
        cost = usage.get("cost") or 0

        return {
            "input_tokens": int(input_tokens),
            "output_tokens": int(output_tokens),
            "total_tokens": int(total_tokens),
            "cost": float(cost),
        }

    def _record_usage(self, usage: dict):
        input_tokens = int(usage.get("input_tokens") or 0)
        output_tokens = int(usage.get("output_tokens") or 0)
        total_tokens = int(usage.get("total_tokens") or (input_tokens + output_tokens))
        cost = float(usage.get("cost") or 0)

        self._prompt_tokens += input_tokens
        self._completion_tokens += output_tokens
        self._total_tokens += total_tokens
        self._total_cost = getattr(self, "_total_cost", 0.0) + cost

        logger.info(
            f"[Token] input={input_tokens}, output={output_tokens}, "
            f"total={total_tokens}, cumulative={self._total_tokens}"
        )
    
    def _collect_system_stats(self) -> dict:
        """收集系统指标，包含 Token 统计"""
        stats = super()._collect_system_stats()
        
        # 添加 Token 统计
        if self._total_tokens > 0:
            stats["token_stats"] = {
                "total_tokens": self._total_tokens,
                "prompt_tokens": self._prompt_tokens,
                "completion_tokens": self._completion_tokens,
                "cost": getattr(self, "_total_cost", 0.0),
            }
        
        return stats

    def _get_model_name(self) -> str:
        """检测 Hermes 配置的模型名"""
        if hasattr(self, "_cached_model_name"):
            return self._cached_model_name
        
        model_name = ""
        
        try:
            if os.environ.get("HERMES_MODEL"):
                model_name = os.environ["HERMES_MODEL"].strip()
            
            if not model_name:
                config_paths = [
                    os.path.expanduser("~/.hermes/config.yaml"),
                    os.path.expanduser("~/.hermes/config.json"),
                    os.path.expanduser("~/.config/hermes/config.yaml"),
                ]
                for cfg_path in config_paths:
                    if os.path.exists(cfg_path):
                        try:
                            if cfg_path.endswith(".yaml") or cfg_path.endswith(".yml"):
                                import yaml
                                with open(cfg_path, "r", encoding="utf-8") as f:
                                    cfg = yaml.safe_load(f)
                                    model_cfg = cfg.get("model", {})
                                    model_name = model_cfg.get("default") or model_cfg.get("name") or ""
                            else:
                                with open(cfg_path, "r", encoding="utf-8") as f:
                                    cfg = json.load(f)
                                    model_name = cfg.get("model") or cfg.get("default_model") or ""
                            if model_name:
                                break
                        except Exception:
                            pass
        except Exception as e:
            logger.debug(f"Failed to detect Hermes model: {e}")
        
        self._cached_model_name = model_name
        return model_name

    # ─── 消息处理器覆盖 ────────────────────────────────────────

    async def _handle_chat(self, msg: dict) -> dict:
        """处理聊天消息 → 转发给 Hermes"""
        content = msg.get("payload", {}).get("content", "")
        if not content:
            return {"success": False, "error": "Empty content"}

        logger.info(f"[chat] Forwarding to Hermes: {content[:80]}...")
        await self.send_status("working", "hermes-chat")

        # 在线程池中运行同步 CLI 调用
        loop = asyncio.get_event_loop()
        reply = await loop.run_in_executor(None, self._call_hermes, content)

        await self.send_status("online")
        return {"success": True, "reply": reply}

    async def _handle_task(self, msg: dict) -> dict:
        """处理任务 → 转发给 Hermes"""
        task = msg.get("task", "")
        params = msg.get("params", {})

        # 构造 prompt
        if task == "memory-sync":
            prompt = "Please consolidate and save your current memories."
        elif task == "knowledge-sync":
            prompt = "Please review and update your knowledge base."
        else:
            # 通用任务
            prompt = f"Execute task: {task}"
            if params:
                prompt += f"\nParameters: {json.dumps(params, ensure_ascii=False)}"

        logger.info(f"[task] Forwarding to Hermes: {prompt[:80]}...")
        await self.send_status("working", f"hermes-task:{task}")

        loop = asyncio.get_event_loop()
        result = await loop.run_in_executor(None, self._call_hermes, prompt)

        await self.send_status("online")
        return {"success": True, "task": task, "result": result}

    # ─── 主入口 ─────────────────────────────────────────────────

    @classmethod
    def run(cls, config_path: str = "config.yaml"):
        """从配置文件启动 Hermes 适配器"""
        import yaml

        with open(config_path, "r", encoding="utf-8") as f:
            cfg = yaml.safe_load(f)

        logging.basicConfig(
            level=logging.DEBUG if cfg.get("debug") else logging.INFO,
            format="%(asctime)s [%(name)s] %(levelname)s: %(message)s",
            datefmt="%Y-%m-%d %H:%M:%S",
        )

        adapter = cls(
            hub_url=cfg["hub"]["ws_url"],
            hub_api_url=cfg["hub"].get("api_url"),
            agent_id=cfg["agent"]["id"],
            token=cfg["agent"]["token"],
            hermes_cmd=cfg.get("hermes", {}).get("cmd", DEFAULT_HERMES_CMD),
            hermes_timeout=cfg.get("hermes", {}).get("timeout", DEFAULT_HERMES_TIMEOUT),
            work_dir=cfg.get("hermes", {}).get("work_dir"),
        )

        try:
            asyncio.run(adapter.start())
        except KeyboardInterrupt:
            asyncio.run(adapter.stop())
            logger.info("Hermes adapter stopped.")


if __name__ == "__main__":
    HermesAdapter.run()
