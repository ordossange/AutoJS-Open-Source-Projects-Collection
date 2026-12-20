from __future__ import annotations

import importlib.util
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SCRIPT = ROOT / "scripts" / "autojs6_cli.py"
spec = importlib.util.spec_from_file_location("autojs6_cli", SCRIPT)
mod = importlib.util.module_from_spec(spec)
sys.modules[spec.name] = mod
spec.loader.exec_module(mod)


def test_run_payload_shape(tmp_path):
    p = tmp_path / "main.js"
    p.write_text("toastLog('x')\n", encoding="utf-8")
    payload = mod.build_command_payload("run", mod.DEFAULT_COMMAND_MAP, source_file=str(p), message_id=2)
    assert payload["id"] == 2
    assert payload["type"] == "command"
    assert payload["data"]["command"] == "run"
    assert payload["data"]["script"] == "toastLog('x')\n"
    assert payload["data"]["id"].endswith("main.js")


def test_project_frames_shape(tmp_path):
    (tmp_path / "project.json").write_text(json.dumps({"ignore": []}), encoding="utf-8")
    (tmp_path / "main.js").write_text("toastLog(1)", encoding="utf-8")
    zip_bytes, meta = mod.build_project_frames(
        "run-project", mod.DEFAULT_COMMAND_MAP, str(tmp_path), exclude=None, max_file_bytes=1024 * 1024, override=False
    )
    assert zip_bytes.startswith(b"PK")
    assert meta["type"] == "bytes_command"
    assert meta["data"]["command"] == "run_project"
    assert meta["data"]["deletedFiles"] == []
    assert meta["data"]["override"] is False


def test_frame_header_roundtrip():
    payload = b'{"type":"hello"}'
    framed = mod.encode_framed(payload, mod.TYPE_JSON)
    buf = bytearray(framed)
    frame = mod.decode_framed_from_buffer(buf)
    assert frame.frame_type == mod.TYPE_JSON
    assert frame.payload == payload
    assert buf == bytearray()


def test_eprint_accepts_print_kwargs(capsys):
    mod.eprint("adb stderr", end="")
    captured = capsys.readouterr()
    assert captured.err == "adb stderr"


def test_adb_forward_uses_serial(monkeypatch):
    calls = []

    class Proc:
        stdout = ""
        stderr = ""
        returncode = 0

    def fake_which(name):
        return "adb"

    def fake_run(cmd, **kwargs):
        calls.append((cmd, kwargs))
        return Proc()

    monkeypatch.setattr(mod.shutil, "which", fake_which)
    monkeypatch.setattr(mod.subprocess, "run", fake_run)
    args = mod.argparse.Namespace(
        adb="adb",
        mode="forward",
        serial="10AE8Y1PBP005QJ",
        local_port=12347,
        remote_port=7347,
    )

    assert mod.do_adb(args) == 0
    assert calls[0][0] == ["adb", "-s", "10AE8Y1PBP005QJ", "forward", "tcp:12347", "tcp:7347"]


def test_adb_stderr_does_not_crash(monkeypatch, capsys):
    class Proc:
        stdout = ""
        stderr = "more than one device/emulator\n"
        returncode = 1

    monkeypatch.setattr(mod.shutil, "which", lambda name: "adb")
    monkeypatch.setattr(mod.subprocess, "run", lambda *a, **k: Proc())
    args = mod.argparse.Namespace(
        adb="adb",
        mode="forward",
        serial=None,
        local_port=12347,
        remote_port=7347,
    )

    assert mod.do_adb(args) == 1
    captured = capsys.readouterr()
    assert "more than one device/emulator" in captured.err


def test_setup_adb_forward_for_send_chooses_dynamic_port(monkeypatch):
    calls = []

    class Proc:
        stdout = ""
        stderr = ""
        returncode = 0

    def fake_run(cmd):
        calls.append(cmd)
        return Proc()

    monkeypatch.setattr(mod.shutil, "which", lambda name: "adb")
    monkeypatch.setattr(mod, "choose_free_tcp_port", lambda: 17347)
    monkeypatch.setattr(mod, "run_adb_command", fake_run)
    args = mod.argparse.Namespace(
        adb="adb",
        adb_serial="10AE8Y1PBP005QJ",
        adb_local_port=0,
        adb_remote_port=7347,
        keep_adb_forward=False,
    )

    host, port, cleanup = mod.setup_adb_forward_for_send(args)
    assert host == "127.0.0.1"
    assert port == 17347
    assert calls[0] == ["adb", "-s", "10AE8Y1PBP005QJ", "forward", "tcp:17347", "tcp:7347"]
    assert cleanup == ["adb", "-s", "10AE8Y1PBP005QJ", "forward", "--remove", "tcp:17347"]


def test_parse_adb_devices_multiple():
    devices = mod.parse_adb_devices("List of devices attached\n10AE8Y1PBP005QJ\tdevice\nemulator-5554\tdevice\n")
    assert devices == [
        {"serial": "10AE8Y1PBP005QJ", "state": "device"},
        {"serial": "emulator-5554", "state": "device"},
    ]


def test_stop_all_no_response_prints_notice(monkeypatch, capsys):
    class FakeSocket:
        def __enter__(self):
            return self

        def __exit__(self, exc_type, exc, tb):
            return False

        def sendall(self, data):
            self.last_sent = data

        def settimeout(self, timeout):
            self.timeout = timeout

    fake_socket = FakeSocket()
    monkeypatch.setattr(mod, "connect_socket", lambda host, port, timeout: fake_socket)
    monkeypatch.setattr(mod, "recv_available", lambda *args, **kwargs: [])
    args = mod.argparse.Namespace(
        command="stop-all",
        schema=None,
        print_payload=False,
        host="127.0.0.1",
        port=7347,
        via_adb=False,
        adb_serial=None,
        protocol="framed",
        timeout=5.0,
        read_timeout=1.0,
        handshake_timeout=3.0,
        max_frame_length=mod.MAX_FRAME_LENGTH,
        json_lines=True,
        no_attach=True,
        legacy_width=8,
        file=None,
        remote_name=None,
        project=None,
        entry=None,
        exclude=None,
        max_file_bytes=64 * 1024 * 1024,
        project_override=False,
    )

    assert mod.do_send(args) == 0
    captured = capsys.readouterr()
    assert "sent stop-all; no post-command response" in captured.err


def test_resolve_adb_serial_selects_single_physical(monkeypatch, tmp_path):
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(tmp_path / "config.json"))
    monkeypatch.setattr(mod, "run_adb_command", lambda cmd: type("P", (), {
        "returncode": 0,
        "stdout": "List of devices attached\n10AE8Y1PBP005QJ\tdevice\nemulator-5554\tdevice\n",
        "stderr": "",
    })())
    assert mod.resolve_adb_serial("adb", None, no_cache=True) == "10AE8Y1PBP005QJ"


def test_resolve_adb_serial_uses_cache(monkeypatch, tmp_path):
    config = tmp_path / "config.json"
    config.write_text('{"last_adb_serial":"emulator-5554"}', encoding="utf-8")
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(config))
    monkeypatch.setattr(mod, "run_adb_command", lambda cmd: type("P", (), {
        "returncode": 0,
        "stdout": "List of devices attached\n10AE8Y1PBP005QJ\tdevice\nemulator-5554\tdevice\n",
        "stderr": "",
    })())
    assert mod.resolve_adb_serial("adb", None, no_cache=False) == "emulator-5554"


def test_resolve_adb_serial_quiet_mode_suppresses_helper_output(monkeypatch, tmp_path, capsys):
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(tmp_path / "config.json"))
    monkeypatch.setattr(mod, "run_adb_command", lambda cmd: type("P", (), {
        "returncode": 0,
        "stdout": "List of devices attached\n10AE8Y1PBP005QJ\tdevice\nemulator-5554\tdevice\n",
        "stderr": "",
    })())
    assert mod.resolve_adb_serial("adb", None, no_cache=True, announce=False) == "10AE8Y1PBP005QJ"
    captured = capsys.readouterr()
    assert captured.err == ""


def test_stop_all_no_warn_suppresses_notice(monkeypatch, capsys):
    class FakeSocket:
        def __enter__(self):
            return self

        def __exit__(self, exc_type, exc, tb):
            return False

        def sendall(self, data):
            self.last_sent = data

        def settimeout(self, timeout):
            self.timeout = timeout

    fake_socket = FakeSocket()
    monkeypatch.setattr(mod, "connect_socket", lambda host, port, timeout: fake_socket)
    monkeypatch.setattr(mod, "recv_available", lambda *args, **kwargs: [])
    args = mod.argparse.Namespace(
        command="stop-all",
        schema=None,
        print_payload=False,
        host="127.0.0.1",
        port=7347,
        via_adb=False,
        adb_serial=None,
        protocol="framed",
        timeout=5.0,
        read_timeout=1.0,
        handshake_timeout=3.0,
        max_frame_length=mod.MAX_FRAME_LENGTH,
        json_lines=True,
        no_attach=True,
        legacy_width=8,
        file=None,
        remote_name=None,
        project=None,
        entry=None,
        exclude=None,
        max_file_bytes=64 * 1024 * 1024,
        project_override=False,
        fire_and_forget=False,
        no_warn_no_ack=True,
    )

    assert mod.do_send(args) == 0
    captured = capsys.readouterr()
    assert "sent stop-all; no post-command response" not in captured.err


def test_config_roundtrip(monkeypatch, tmp_path):
    config = tmp_path / "config.json"
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(config))
    mod.update_recent_adb_config("SERIAL", 17347, 7347)
    data = mod.load_config()
    assert data["last_adb_serial"] == "SERIAL"
    assert data["last_adb_local_port"] == 17347
    assert data["last_adb_remote_port"] == 7347


def test_choose_adb_local_port_prefers_fresh_port_for_temporary_forwards(monkeypatch, tmp_path):
    config = tmp_path / "config.json"
    config.write_text('{"last_adb_local_port":17347}', encoding="utf-8")
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(config))
    monkeypatch.setattr(mod, "choose_free_tcp_port", lambda: 24567)
    args = mod.argparse.Namespace(adb_local_port=None, keep_adb_forward=False)
    assert mod.choose_adb_local_port(args) == 24567


def test_choose_adb_local_port_reuses_cache_when_forward_is_kept(monkeypatch, tmp_path):
    config = tmp_path / "config.json"
    config.write_text('{"last_adb_local_port":17347}', encoding="utf-8")
    monkeypatch.setenv("AUTOJS6_BRIDGE_CONFIG", str(config))
    monkeypatch.setattr(mod, "choose_free_tcp_port", lambda: 24567)
    args = mod.argparse.Namespace(adb_local_port=None, keep_adb_forward=True)
    assert mod.choose_adb_local_port(args) == 17347


def test_setup_adb_forward_for_send_does_not_echo_success_stdout(monkeypatch, capsys):
    class Proc:
        stdout = "3314\n"
        stderr = ""
        returncode = 0

    monkeypatch.setattr(mod.shutil, "which", lambda name: "adb")
    monkeypatch.setattr(mod, "resolve_adb_serial", lambda *args, **kwargs: "SERIAL")
    monkeypatch.setattr(mod, "choose_adb_local_port", lambda args: 3314)
    monkeypatch.setattr(mod, "run_adb_command", lambda cmd: Proc())
    monkeypatch.setattr(mod, "update_recent_adb_config", lambda *args, **kwargs: None)
    args = mod.argparse.Namespace(
        adb="adb",
        adb_serial=None,
        adb_local_port=None,
        adb_remote_port=7347,
        keep_adb_forward=False,
        no_cache=False,
        json_lines=True,
        json=False,
    )

    host, port, cleanup = mod.setup_adb_forward_for_send(args)
    captured = capsys.readouterr()
    assert captured.out == ""
    assert captured.err == ""
    assert host == "127.0.0.1"
    assert port == 3314
    assert cleanup == ["adb", "-s", "SERIAL", "forward", "--remove", "tcp:3314"]
