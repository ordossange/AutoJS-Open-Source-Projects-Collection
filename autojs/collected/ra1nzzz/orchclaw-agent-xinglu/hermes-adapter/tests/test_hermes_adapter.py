"""
Unit tests for hermes_adapter.HermesAdapter

Coverage targets:
  - __init__                         (with/without hermes in PATH)
  - _detect_cli_mode                 (run / chat / exception fallback)
  - _call_hermes                     (run mode, chat mode, not-found, timeout, error)
  - _extract_usage_from_output       (JSON token / regex fallback / no tokens)
  - _collect_system_stats            (inherits parent + token stats)
  - _handle_chat                     (async, empty content, success)
  - _handle_task                     (async, memory-sync, knowledge-sync, generic)
  - run / run()                      (classmethod entry-point)
"""
import json
import subprocess
from unittest.mock import AsyncMock, MagicMock, call, patch

import pytest

from hermes_adapter import HermesAdapter


# ══════════════════════════════════════════════════════════════════
# 1. Constructor
# ══════════════════════════════════════════════════════════════════

class TestInit:
    """Tests for HermesAdapter.__init__"""

    def test_defaults(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )
        assert adapter.hub_url == "ws://localhost:3009/ws"
        assert adapter.agent_id == "a1"
        assert adapter.token == "t1"
        assert adapter.hermes_cmd == "hermes"
        assert adapter.hermes_timeout == 120
        assert adapter._hermes_path == "/fake/hermes"
        assert adapter._total_tokens == 0
        assert adapter._prompt_tokens == 0
        assert adapter._completion_tokens == 0

    def test_custom_params(self):
        with patch("hermes_adapter.shutil.which", return_value="/usr/bin/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://example.com/ws",
                agent_id="my-id",
                token="my-token",
                hermes_cmd="/usr/bin/hermes",
                hermes_timeout=60,
                work_dir="/tmp/wd",
            )
        assert adapter.hermes_cmd == "/usr/bin/hermes"
        assert adapter.hermes_timeout == 60
        assert adapter.work_dir == "/tmp/wd"

    def test_hermes_not_found_warns(self):
        with patch("hermes_adapter.shutil.which", return_value=None):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
                hermes_cmd="nonexistent-hermes",
            )
        assert adapter._hermes_path is None

    def test_capabilities_set(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )
        assert "chat" in adapter.capabilities
        assert "task" in adapter.capabilities
        assert "heartbeat" in adapter.capabilities
        assert "memory" in adapter.capabilities
        assert "knowledge" in adapter.capabilities

    def test_agent_type_set(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )
        assert adapter.agent_type == "hermes"


# ══════════════════════════════════════════════════════════════════
# 2. _detect_cli_mode
# ══════════════════════════════════════════════════════════════════

class TestDetectCliMode:
    """Tests for HermesAdapter._detect_cli_mode"""

    def _make_adapter(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            return HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )

    def test_returns_run_when_help_succeeds(self):
        adapter = self._make_adapter()
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=0, stdout="", stderr="")
            mode = adapter._detect_cli_mode()
        assert mode == "run"
        mock_run.assert_called_once_with(
            ["/fake/hermes", "run", "--help"],
            capture_output=True,
            text=True,
            timeout=5,
        )

    def test_returns_chat_when_help_fails(self):
        adapter = self._make_adapter()
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=1, stdout="", stderr="")
            mode = adapter._detect_cli_mode()
        assert mode == "chat"

    def test_returns_chat_on_exception(self):
        adapter = self._make_adapter()
        with patch("subprocess.run", side_effect=OSError("command not found")):
            mode = adapter._detect_cli_mode()
        assert mode == "chat"

    def test_caches_result(self):
        adapter = self._make_adapter()
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=0, stdout="", stderr="")
            m1 = adapter._detect_cli_mode()
            m2 = adapter._detect_cli_mode()
        assert m1 == m2 == "run"
        # subprocess.run should only be called once (cached)
        mock_run.assert_called_once()


# ══════════════════════════════════════════════════════════════════
# 3. _call_hermes
# ══════════════════════════════════════════════════════════════════

class TestCallHermes:
    """Tests for HermesAdapter._call_hermes"""

    def _make_adapter(self, cli_mode="run"):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )
        adapter._cli_mode = cli_mode
        return adapter

    def test_returns_error_when_hermes_not_found(self):
        with patch("hermes_adapter.shutil.which", return_value=None):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
                hermes_cmd="missing",
            )
        result = adapter._call_hermes("hello")
        assert "ERROR" in result
        assert "Hermes CLI not found" in result

    def test_success_run_mode(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=0,
                stdout="Response text",
                stderr="",
            )
            result = adapter._call_hermes("do something")
        assert result == "Response text"
        # Should use 'run' args
        args = mock_run.call_args[0][0]
        assert "run" in args
        assert "--prompt" in args

    def test_success_chat_mode(self):
        adapter = self._make_adapter("chat")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=0,
                stdout="Chat reply",
                stderr="",
            )
            result = adapter._call_hermes("chat msg")
        assert result == "Chat reply"
        args = mock_run.call_args[0][0]
        assert "chat" in args
        assert "-q" in args

    def test_nonzero_exit_returns_error(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=1,
                stdout="",
                stderr="Something went wrong",
            )
            result = adapter._call_hermes("prompt")
        assert "[ERROR]" in result
        assert "Something went wrong" in result

    def test_nonzero_exit_uses_stderr(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=1,
                stdout="",
                stderr="",
            )
            result = adapter._call_hermes("prompt")
        assert "[ERROR]" in result
        assert "Exit code: 1" in result

    def test_empty_stdout_returns_no_output(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=0,
                stdout="   ",
                stderr="",
            )
            result = adapter._call_hermes("prompt")
        assert result == "[No output]"

    def test_long_output_truncated(self):
        adapter = self._make_adapter("run")
        long_out = "x" * 5000
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=0,
                stdout=long_out,
                stderr="",
            )
            result = adapter._call_hermes("prompt")
        assert result.endswith("... (truncated)")
        assert len(result) <= 4000 + 20

    def test_timeout_expired(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run", side_effect=subprocess.TimeoutExpired(cmd="hermes", timeout=30)):
            result = adapter._call_hermes("prompt")
        assert "[TIMEOUT]" in result
        assert "120s" in result

    def test_generic_exception(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run", side_effect=RuntimeError("boom")):
            result = adapter._call_hermes("prompt")
        assert "[ERROR]" in result
        assert "boom" in result

    def test_uses_custom_timeout(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=0, stdout="ok", stderr="")
            adapter._call_hermes("p", timeout=5)
        assert mock_run.call_args[1]["timeout"] == 5

    def test_uses_default_timeout(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=0, stdout="ok", stderr="")
            adapter._call_hermes("p")
        assert mock_run.call_args[1]["timeout"] == 120

    def test_sets_cwd_and_env(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            adapter = HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
                work_dir="/tmp/test-work",
            )
        adapter._cli_mode = "run"
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(returncode=0, stdout="ok", stderr="")
            adapter._call_hermes("p")
        assert mock_run.call_args[1]["cwd"] == "/tmp/test-work"
        assert mock_run.call_args[1]["env"]["TERM"] == "dumb"

    def test_calls_extract_usage(self):
        adapter = self._make_adapter("run")
        with patch("subprocess.run") as mock_run:
            mock_run.return_value = MagicMock(
                returncode=0,
                stdout="answer",
                stderr='{"usage": {"input_tokens": 5, "output_tokens": 10, "total_tokens": 15}}',
            )
            with patch.object(adapter, "_extract_usage_from_output") as mock_ext:
                adapter._call_hermes("p")
                mock_ext.assert_called_once_with("answer", mock_run.return_value.stderr)


# ══════════════════════════════════════════════════════════════════
# 4. _extract_usage_from_output
# ══════════════════════════════════════════════════════════════════

class TestExtractUsage:
    """Tests for HermesAdapter._extract_usage_from_output"""

    def _make_adapter(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            return HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )

    def test_json_token_usage(self):
        adapter = self._make_adapter()
        stdout = '{"usage": {"input_tokens": 10, "output_tokens": 20, "total_tokens": 30}}'
        adapter._extract_usage_from_output(stdout, "")
        assert adapter._prompt_tokens == 10
        assert adapter._completion_tokens == 20
        assert adapter._total_tokens == 30

    def test_json_token_usage_alternate_keys(self):
        adapter = self._make_adapter()
        stdout = '{"usage": {"prompt_tokens": 3, "completion_tokens": 7}}'
        adapter._extract_usage_from_output(stdout, "")
        assert adapter._prompt_tokens == 3
        assert adapter._completion_tokens == 7
        assert adapter._total_tokens == 10  # 3 + 7

    def test_json_meta_usage(self):
        adapter = self._make_adapter()
        stdout = '{"meta": {"usage": {"input_tokens": 1, "output_tokens": 2, "total_tokens": 3}}}'
        adapter._extract_usage_from_output(stdout, "")
        assert adapter._total_tokens == 3

    def test_regex_fallback_input_output(self):
        adapter = self._make_adapter()
        # stdtout must NOT be valid JSON so the JSON path is skipped
        adapter._extract_usage_from_output("plain text", "Input tokens: 50, Output tokens: 100\n")
        assert adapter._prompt_tokens == 50
        assert adapter._completion_tokens == 100
        assert adapter._total_tokens == 150

    def test_regex_fallback_input_only(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output("no json here", "Input tokens: 25\n")
        assert adapter._prompt_tokens == 25
        assert adapter._completion_tokens == 0
        assert adapter._total_tokens == 25

    def test_regex_fallback_total(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output("garbage", "total tokens: 200\n")
        assert adapter._total_tokens == 200

    def test_regex_case_insensitive(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output("---", "INPUT TOKENS: 5, OUTPUT TOKENS: 10\n")
        assert adapter._prompt_tokens == 5
        assert adapter._completion_tokens == 10

    def test_cumulative_across_calls(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output(
            '{"usage": {"input_tokens": 10, "output_tokens": 5, "total_tokens": 15}}', ""
        )
        adapter._extract_usage_from_output(
            '{"usage": {"input_tokens": 1, "output_tokens": 2, "total_tokens": 3}}', ""
        )
        assert adapter._prompt_tokens == 11
        assert adapter._completion_tokens == 7
        assert adapter._total_tokens == 18

    def test_no_tokens_found(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output("plain text output", "some stderr")
        assert adapter._total_tokens == 0

    def test_malformed_json_skipped(self):
        adapter = self._make_adapter()
        stdout = '{"not": "usage data"}'
        adapter._extract_usage_from_output(stdout, "")
        assert adapter._total_tokens == 0

    def test_empty_input(self):
        adapter = self._make_adapter()
        adapter._extract_usage_from_output("", "")
        assert adapter._total_tokens == 0


# ══════════════════════════════════════════════════════════════════
# 5. _collect_system_stats
# ══════════════════════════════════════════════════════════════════

class TestCollectSystemStats:
    """Tests for HermesAdapter._collect_system_stats"""

    def _make_adapter(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            return HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )

    def test_no_token_stats_when_zero(self):
        adapter = self._make_adapter()
        stats = adapter._collect_system_stats()
        assert "token_stats" not in stats

    def test_includes_token_stats_when_nonzero(self):
        adapter = self._make_adapter()
        adapter._total_tokens = 100
        adapter._prompt_tokens = 40
        adapter._completion_tokens = 60
        stats = adapter._collect_system_stats()
        assert stats["token_stats"] == {
            "total_tokens": 100,
            "prompt_tokens": 40,
            "completion_tokens": 60,
        }

    def test_parent_stats_present_if_psutil_available(self):
        """If psutil is installed the parent stats dict will have cpu_usage / memory_usage."""
        adapter = self._make_adapter()
        stats = adapter._collect_system_stats()
        # _collect_system_stats calls super()._collect_system_stats()
        # which returns {} if psutil is absent, or cpu/memory if present.
        # We simply assert the call succeeds.
        assert isinstance(stats, dict)

    def test_token_stats_and_parent_stats_together(self):
        adapter = self._make_adapter()
        adapter._total_tokens = 50
        stats = adapter._collect_system_stats()
        assert "token_stats" in stats
        # Parent stats may or may not be present depending on psutil


# ══════════════════════════════════════════════════════════════════
# 6. _handle_chat (async)
# ══════════════════════════════════════════════════════════════════

class TestHandleChat:
    """Tests for HermesAdapter._handle_chat"""

    @pytest.fixture
    def adapter(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            return HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )

    @pytest.mark.asyncio
    async def test_empty_content_returns_error(self, adapter):
        result = await adapter._handle_chat({"payload": {"content": ""}})
        assert result == {"success": False, "error": "Empty content"}

    @pytest.mark.asyncio
    async def test_missing_content_returns_error(self, adapter):
        result = await adapter._handle_chat({})
        assert result == {"success": False, "error": "Empty content"}

    @pytest.mark.asyncio
    async def test_success_calls_hermes(self, adapter):
        adapter._call_hermes = MagicMock(return_value="reply")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_chat({"payload": {"content": "hello"}})

        adapter._call_hermes.assert_called_once_with("hello")
        assert result == {"success": True, "reply": "reply"}
        adapter.send_status.assert_any_call("working", "hermes-chat")
        adapter.send_status.assert_any_call("online")

    @pytest.mark.asyncio
    async def test_returns_success_shape(self, adapter):
        adapter._call_hermes = MagicMock(return_value="response")
        adapter.send_status = AsyncMock()
        result = await adapter._handle_chat({"payload": {"content": "test"}})
        assert result["success"] is True
        assert "reply" in result


# ══════════════════════════════════════════════════════════════════
# 7. _handle_task (async)
# ══════════════════════════════════════════════════════════════════

class TestHandleTask:
    """Tests for HermesAdapter._handle_task"""

    @pytest.fixture
    def adapter(self):
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            return HermesAdapter(
                hub_url="ws://localhost:3009/ws",
                agent_id="a1",
                token="t1",
            )

    @pytest.mark.asyncio
    async def test_memory_sync_prompt(self, adapter):
        adapter._call_hermes = MagicMock(return_value="done")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_task(
            {"task": "memory-sync", "params": {}}
        )

        adapter._call_hermes.assert_called_once_with(
            "Please consolidate and save your current memories."
        )
        assert result["success"] is True
        assert result["task"] == "memory-sync"

    @pytest.mark.asyncio
    async def test_knowledge_sync_prompt(self, adapter):
        adapter._call_hermes = MagicMock(return_value="done")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_task(
            {"task": "knowledge-sync", "params": {}}
        )

        adapter._call_hermes.assert_called_once_with(
            "Please review and update your knowledge base."
        )
        assert result["success"] is True
        assert result["task"] == "knowledge-sync"

    @pytest.mark.asyncio
    async def test_generic_task_without_params(self, adapter):
        adapter._call_hermes = MagicMock(return_value="done")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_task({"task": "some-task", "params": {}})

        adapter._call_hermes.assert_called_once_with("Execute task: some-task")
        assert result["task"] == "some-task"

    @pytest.mark.asyncio
    async def test_generic_task_with_params(self, adapter):
        adapter._call_hermes = MagicMock(return_value="done")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_task(
            {"task": "deploy", "params": {"env": "prod", "version": "1.2"}}
        )

        call_args = adapter._call_hermes.call_args[0][0]
        assert "Execute task: deploy" in call_args
        assert '"env": "prod"' in call_args
        assert '"version": "1.2"' in call_args

    @pytest.mark.asyncio
    async def test_send_status_called(self, adapter):
        adapter._call_hermes = MagicMock(return_value="done")
        adapter.send_status = AsyncMock()

        await adapter._handle_task({"task": "t1", "params": {}})

        adapter.send_status.assert_any_call("working", "hermes-task:t1")
        adapter.send_status.assert_any_call("online")

    @pytest.mark.asyncio
    async def test_returns_correct_result_shape(self, adapter):
        adapter._call_hermes = MagicMock(return_value="result-data")
        adapter.send_status = AsyncMock()

        result = await adapter._handle_task({"task": "t1", "params": {}})

        assert result == {"success": True, "task": "t1", "result": "result-data"}


# ══════════════════════════════════════════════════════════════════
# 8. HermesAdapter.run (classmethod)
# ══════════════════════════════════════════════════════════════════

class TestRunClassmethod:
    """Tests for HermesAdapter.run"""

    def _write_minimal_config(self, tmp_path):
        cfg_path = tmp_path / "config.yaml"
        cfg_path.write_text(
            "hub:\n  ws_url: ws://localhost:3009/ws\n"
            "agent:\n  id: test-id\n  token: test-token\n"
            "hermes:\n  cmd: hermes\n  timeout: 60\n",
            encoding="utf-8",
        )
        return str(cfg_path)

    def test_run_reads_config(self, tmp_path):
        cfg = self._write_minimal_config(tmp_path)
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            with patch("asyncio.run") as mock_run:
                HermesAdapter.run(cfg)
        # asyncio.run should be called (adapter.start() and possibly adapter.stop())
        assert mock_run.call_count >= 1

    def test_run_passes_hermes_params(self, tmp_path):
        cfg = self._write_minimal_config(tmp_path)
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            with patch("asyncio.run"):
                with patch.object(HermesAdapter, "__init__", return_value=None) as mock_init:
                    mock_init.return_value = None
                    HermesAdapter.run(cfg)
        # Verify __init__ was called with correct hermes params
        _, kwargs = mock_init.call_args
        assert kwargs.get("hermes_cmd") == "hermes"
        assert kwargs.get("hermes_timeout") == 60

    def test_run_handles_keyboard_interrupt(self, tmp_path):
        cfg = self._write_minimal_config(tmp_path)
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            with patch("asyncio.run", side_effect=KeyboardInterrupt):
                with patch("asyncio.run", side_effect=[KeyboardInterrupt, None]):
                    # Simulate: first asyncio.run raises, second is adapter.stop()
                    # We patch __init__ to avoid real setup
                    with patch.object(HermesAdapter, "__init__", return_value=None):
                        HermesAdapter.run(cfg)

    def test_run_debug_flag(self, tmp_path):
        cfg = tmp_path / "config.yaml"
        cfg.write_text(
            "hub:\n  ws_url: ws://localhost:3009/ws\n"
            "agent:\n  id: test\n  token: t\n"
            "hermes:\n  cmd: hermes\n"
            "debug: true\n",
            encoding="utf-8",
        )
        with patch("hermes_adapter.shutil.which", return_value="/fake/hermes"):
            with patch("asyncio.run"):
                with patch.object(HermesAdapter, "__init__", return_value=None):
                    with patch("logging.basicConfig") as mock_log:
                        HermesAdapter.run(str(cfg))
        mock_log.assert_called_once()
        call_kwargs = mock_log.call_args[1]
        assert call_kwargs["level"] == 10  # DEBUG
