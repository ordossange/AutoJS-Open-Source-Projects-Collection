#!/usr/bin/env python3
"""
autojs6_cli.py - local-first AutoJs6 bridge helper.

This dependency-free CLI replaces the VSCode extension shell with a Python
workflow. Its default mode is compatible with AutoJs6 VSCode Extension v1.0.13:

- framed transport: int32BE payload length + int32BE frame type
- JSON frame type: 1
- bytes frame type: 2
- device attach flow: wait for device hello, then reply with extension hello
- script commands: {id, type:"command", data:{..., command}}
- project commands: zip bytes frame, then bytes_command JSON frame

The raw/schema/legacy options are retained for diagnostics and older/custom
AutoJs6 builds.
"""

from __future__ import annotations

import argparse
import base64
import fnmatch
import hashlib
import json
import os
import selectors
import shutil
import socket
import struct
import subprocess
import sys
import time
import tempfile
import uuid
import zipfile
from dataclasses import dataclass
from io import BytesIO
from pathlib import Path
from typing import Any, Dict, Iterable, List, Mapping, Optional, Tuple, Callable

VERSION = "0.1.0"
EXTENSION_VERSION = "1.0.13"

# Ports used by AutoJs6 VSCode Extension v1.0.13 source.
DEFAULT_CLIENT_PORT = 7347          # PC/Python connects to AutoJs6 server mode.
DEFAULT_LISTEN_PORT = 6347          # AutoJs6 client mode connects to PC/Python.
DEFAULT_ADB_SERVER_PORT = 20347
HTTP_SERVER_PORT = 10347
DEFAULT_PORT = DEFAULT_CLIENT_PORT
CONFIG_ENV_VAR = "AUTOJS6_BRIDGE_CONFIG"
CONFIG_FILENAME = ".autojs6-bridge.json"

HEADER_SIZE = 8
TYPE_JSON = 1
TYPE_BYTES = 2
DEFAULT_FRAME_TYPE = TYPE_JSON
MAX_FRAME_LENGTH = 64 * 1024 * 1024

DEFAULT_EXCLUDES = [
    ".git/**",
    ".svn/**",
    ".hg/**",
    "node_modules/**",
    "dist/**",
    "build/**",
    ".idea/**",
    ".vscode/**",
    "*.apk",
    "*.aab",
    "*.keystore",
    "*.jks",
    "*.zip",
    "*.tar",
    "*.gz",
]

# Extension-compatible default payload templates. Keep this map simple and
# overrideable; project commands are sent through a special bytes+JSON path.
DEFAULT_COMMAND_MAP: Dict[str, Any] = {
    "hello": {
        "id": "{message_id}",
        "type": "hello",
        "data": {
            "extensionVersion": EXTENSION_VERSION,
        },
    },
    "run": {
        "id": "{message_id}",
        "type": "command",
        "data": {
            "id": "{file_id}",
            "name": "{remote_name}",
            "script": "{source}",
            "command": "run",
        },
    },
    "save": {
        "id": "{message_id}",
        "type": "command",
        "data": {
            "id": "{file_id}",
            "name": "{remote_name}",
            "script": "{source}",
            "command": "save",
        },
    },
    "stop": {
        "id": "{message_id}",
        "type": "command",
        "data": {
            "id": "{file_id}",
            "name": "{remote_name}",
            "command": "stop",
        },
    },
    "stop_all": {
        "id": "{message_id}",
        "type": "command",
        "data": {
            "command": "stopAll",
        },
        "aliases": ["stop_all", "stop-all", "stopAll"],
    },
    "run_project": {
        "type": "bytes_command",
        "md5": "{md5}",
        "data": {
            "id": "{project_path}",
            "name": "{project_path}",
            "deletedFiles": "{deleted_files}",
            "override": "{override}",
            "command": "run_project",
        },
    },
    "save_project": {
        "type": "bytes_command",
        "md5": "{md5}",
        "data": {
            "id": "{project_path}",
            "name": "{project_path}",
            "deletedFiles": "{deleted_files}",
            "override": "{override}",
            "command": "save_project",
        },
    },
}


class CliError(RuntimeError):
    """Raised for expected user-facing CLI errors."""


@dataclass
class Frame:
    frame_type: int
    payload: bytes

    def text(self) -> str:
        return self.payload.decode("utf-8", errors="replace")

    def as_json(self) -> Optional[Any]:
        try:
            return json.loads(self.text())
        except json.JSONDecodeError:
            return None


def eprint(*args: Any, **kwargs: Any) -> None:
    """Print to stderr while preserving print()-style keyword args."""
    kwargs.setdefault("file", sys.stderr)
    print(*args, **kwargs)


def wants_machine_readable_output(args: argparse.Namespace) -> bool:
    """True when stdout should stay machine-readable and free of helper chatter."""
    return bool(getattr(args, "json", False) or getattr(args, "json_lines", False))


def load_json_file(path: Optional[str]) -> Dict[str, Any]:
    if not path:
        return dict(DEFAULT_COMMAND_MAP)
    with open(path, "r", encoding="utf-8") as f:
        data = json.load(f)
    if not isinstance(data, dict):
        raise CliError(f"schema file must contain a JSON object: {path}")
    merged = dict(DEFAULT_COMMAND_MAP)
    merged.update(data)
    return merged


class _SafeFormatDict(dict):
    def __missing__(self, key: str) -> str:
        return "{" + key + "}"


def render_template(value: Any, ctx: Mapping[str, Any]) -> Any:
    if isinstance(value, str):
        if value.startswith("{") and value.endswith("}") and value[1:-1] in ctx:
            return ctx[value[1:-1]]
        try:
            return value.format_map(_SafeFormatDict(ctx))
        except Exception:
            return value
    if isinstance(value, list):
        return [render_template(v, ctx) for v in value]
    if isinstance(value, dict):
        return {k: render_template(v, ctx) for k, v in value.items() if k != "aliases"}
    return value


def compact_json_bytes(obj: Any) -> bytes:
    return json.dumps(obj, ensure_ascii=False, separators=(",", ":")).encode("utf-8")


def encode_payload(payload_obj: Any) -> bytes:
    if isinstance(payload_obj, (bytes, bytearray)):
        return bytes(payload_obj)
    if isinstance(payload_obj, str):
        return payload_obj.encode("utf-8")
    return compact_json_bytes(payload_obj)


def encode_framed(payload: bytes, frame_type: int = DEFAULT_FRAME_TYPE) -> bytes:
    if len(payload) > MAX_FRAME_LENGTH:
        raise CliError(f"payload too large: {len(payload)} bytes > {MAX_FRAME_LENGTH}")
    return struct.pack(">ii", len(payload), int(frame_type)) + payload


def decode_framed_from_buffer(buffer: bytearray, max_frame_length: int = MAX_FRAME_LENGTH) -> Optional[Frame]:
    if len(buffer) < HEADER_SIZE:
        return None
    length, frame_type = struct.unpack(">ii", buffer[:HEADER_SIZE])
    if length < 0 or length > max_frame_length:
        raise CliError(f"invalid frame length {length}; max allowed is {max_frame_length}")
    if len(buffer) < HEADER_SIZE + length:
        return None
    payload = bytes(buffer[HEADER_SIZE : HEADER_SIZE + length])
    del buffer[: HEADER_SIZE + length]
    return Frame(frame_type=frame_type, payload=payload)


def send_payload(sock: socket.socket, payload: bytes, protocol: str, frame_type: int, legacy_width: int) -> None:
    if protocol == "framed":
        data = encode_framed(payload, frame_type)
    elif protocol == "legacy":
        if legacy_width <= 0:
            raise CliError("legacy header width must be positive")
        header = f"{len(payload):0{legacy_width}d}".encode("ascii")
        data = header + payload
    elif protocol == "plain-json":
        data = payload
    elif protocol == "newline-json":
        data = payload + b"\n"
    else:
        raise CliError(f"unsupported protocol: {protocol}")
    sock.sendall(data)


def recv_available(sock: socket.socket, protocol: str, timeout: float, max_frame_length: int) -> List[Frame]:
    sock.setblocking(False)
    sel = selectors.DefaultSelector()
    sel.register(sock, selectors.EVENT_READ)
    deadline = time.time() + max(0, timeout)
    buffer = bytearray()
    frames: List[Frame] = []
    try:
        while time.time() < deadline:
            remaining = max(0, deadline - time.time())
            events = sel.select(min(0.25, remaining))
            if not events:
                continue
            try:
                chunk = sock.recv(65536)
            except BlockingIOError:
                continue
            if not chunk:
                break
            buffer.extend(chunk)
            if protocol == "framed":
                while True:
                    frame = decode_framed_from_buffer(buffer, max_frame_length=max_frame_length)
                    if frame is None:
                        break
                    frames.append(frame)
            elif protocol == "newline-json":
                while b"\n" in buffer:
                    line, _, rest = buffer.partition(b"\n")
                    buffer = bytearray(rest)
                    if line.strip():
                        frames.append(Frame(frame_type=0, payload=bytes(line)))
            else:
                frames.append(Frame(frame_type=0, payload=bytes(buffer)))
                buffer.clear()
        if buffer and protocol == "framed":
            frames.append(Frame(frame_type=-1, payload=bytes(buffer)))
    finally:
        sel.unregister(sock)
        sel.close()
        sock.setblocking(True)
    return frames


def recv_until(
    sock: socket.socket,
    protocol: str,
    timeout: float,
    max_frame_length: int,
    predicate: Optional[Callable[[Frame], bool]] = None,
) -> List[Frame]:
    """Receive frames until predicate(frame) is true or timeout expires."""
    sock.setblocking(False)
    sel = selectors.DefaultSelector()
    sel.register(sock, selectors.EVENT_READ)
    deadline = time.time() + max(0, timeout)
    buffer = bytearray()
    frames: List[Frame] = []
    try:
        while time.time() < deadline:
            remaining = max(0, deadline - time.time())
            events = sel.select(min(0.25, remaining))
            if not events:
                continue
            try:
                chunk = sock.recv(65536)
            except BlockingIOError:
                continue
            if not chunk:
                break
            buffer.extend(chunk)
            if protocol == "framed":
                while True:
                    frame = decode_framed_from_buffer(buffer, max_frame_length=max_frame_length)
                    if frame is None:
                        break
                    frames.append(frame)
                    if predicate and predicate(frame):
                        return frames
            elif protocol == "newline-json":
                while b"\n" in buffer:
                    line, _, rest = buffer.partition(b"\n")
                    buffer = bytearray(rest)
                    if line.strip():
                        frame = Frame(frame_type=0, payload=bytes(line))
                        frames.append(frame)
                        if predicate and predicate(frame):
                            return frames
            else:
                frame = Frame(frame_type=0, payload=bytes(buffer))
                buffer.clear()
                frames.append(frame)
                if predicate and predicate(frame):
                    return frames
        if buffer and protocol == "framed":
            frames.append(Frame(frame_type=-1, payload=bytes(buffer)))
    finally:
        sel.unregister(sock)
        sel.close()
        sock.setblocking(True)
    return frames


def is_hello_frame(frame: Frame) -> bool:
    obj = frame.as_json()
    return isinstance(obj, dict) and obj.get("type") == "hello"


def read_text_file(path: str) -> str:
    p = Path(path)
    if not p.is_file():
        raise CliError(f"file not found: {path}")
    return p.read_text(encoding="utf-8")


def normalize_posix_path(path: str) -> str:
    return str(Path(path).expanduser().resolve()).replace("\\", "/")


def normalize_remote_name(path: Optional[str], remote_name: Optional[str]) -> str:
    if remote_name:
        return remote_name.replace("\\", "/")
    if path:
        return normalize_posix_path(path)
    return ""


def command_key(name: str) -> str:
    normalized = name.replace("-", "_")
    if normalized in {"stopall", "stop_all"}:
        return "stop_all"
    return normalized


def needs_source_file(key: str) -> bool:
    return key in {"run", "save"}


def is_project_command(key: str) -> bool:
    return key in {"run_project", "save_project"}


def build_command_payload(
    command: str,
    schema: Mapping[str, Any],
    source_file: Optional[str] = None,
    remote_name: Optional[str] = None,
    project_dir: Optional[str] = None,
    entry: Optional[str] = None,
    exclude: Optional[List[str]] = None,
    max_file_bytes: int = 64 * 1024 * 1024,
    message_id: int = 2,
) -> Any:
    key = command_key(command)
    if key not in schema:
        raise CliError(f"unknown command template: {command}")

    if needs_source_file(key) and not source_file:
        raise CliError(f"{command} requires --file")
    if key == "stop" and not (source_file or remote_name):
        raise CliError("stop requires --file or --remote-name so the device knows which script to stop")

    source = ""
    cwd = ""
    file_id = ""
    final_remote_name = ""
    if source_file:
        source = read_text_file(source_file)
        cwd = str(Path(source_file).expanduser().resolve().parent)
        file_id = normalize_posix_path(source_file)
        final_remote_name = normalize_remote_name(source_file, remote_name)
    elif remote_name:
        file_id = remote_name.replace("\\", "/")
        final_remote_name = file_id

    project_path = ""
    project_name = ""
    files: List[Dict[str, Any]] = []
    entry_name = entry or "main.js"
    if project_dir:
        root = Path(project_dir).expanduser().resolve()
        if not root.is_dir():
            raise CliError(f"project directory not found: {project_dir}")
        project_path = str(root).replace("\\", "/")
        project_name = root.name
        files = collect_project_files_as_json(root, exclude or DEFAULT_EXCLUDES, max_file_bytes=max_file_bytes)
        if entry:
            entry_name = entry.replace("\\", "/")
        else:
            for candidate in ["main.js", "index.js"]:
                if any(f["path"] == candidate for f in files):
                    entry_name = candidate
                    break

    ctx: Dict[str, Any] = {
        "message_id": message_id,
        "id": file_id or project_path or str(uuid.uuid4()),
        "file_id": file_id,
        "source": source,
        "remote_name": final_remote_name,
        "cwd": cwd,
        "project_path": project_path,
        "project_name": project_name,
        "files": files,
        "entry": entry_name,
        "timestamp_ms": int(time.time() * 1000),
    }
    return render_template(schema[key], ctx)


def build_hello_payload(schema: Mapping[str, Any], message_id: int = 1, error_message: Optional[str] = None) -> Any:
    ctx: Dict[str, Any] = {
        "message_id": message_id,
        "extension_version": EXTENSION_VERSION,
        "error_message": error_message or "",
    }
    hello = render_template(schema.get("hello", DEFAULT_COMMAND_MAP["hello"]), ctx)
    if error_message and isinstance(hello, dict):
        data = hello.setdefault("data", {})
        if isinstance(data, dict):
            data["errorMessage"] = error_message
    return hello


def path_is_excluded(rel_path: str, patterns: Iterable[str]) -> bool:
    norm = rel_path.replace(os.sep, "/")
    for pattern in patterns:
        pat = pattern.replace("\\", "/")
        if fnmatch.fnmatch(norm, pat) or fnmatch.fnmatch(Path(norm).name, pat):
            return True
        # project.json ignore commonly lists directories like "build" or "assets/tmp".
        # Match both the directory itself and every file below it.
        if norm == pat.rstrip("/") or norm.startswith(pat.rstrip("/") + "/"):
            return True
        if pat.endswith("/**") and norm.startswith(pat[:-3].rstrip("/") + "/"):
            return True
    return False


def load_project_ignore(root: Path) -> List[str]:
    project_json = root / "project.json"
    if not project_json.is_file():
        return []
    try:
        data = json.loads(project_json.read_text(encoding="utf-8"))
    except Exception:
        return []
    ignore = data.get("ignore", [])
    if not isinstance(ignore, list):
        return []
    return [str(x).replace("\\", "/") for x in ignore]


def collect_project_files_as_json(root: Path, excludes: Iterable[str], max_file_bytes: int) -> List[Dict[str, Any]]:
    files: List[Dict[str, Any]] = []
    for path in sorted(root.rglob("*")):
        if not path.is_file():
            continue
        rel = path.relative_to(root).as_posix()
        if path_is_excluded(rel, excludes):
            continue
        size = path.stat().st_size
        if size > max_file_bytes:
            continue
        raw = path.read_bytes()
        try:
            text = raw.decode("utf-8")
            files.append({"path": rel, "encoding": "utf-8", "content": text})
        except UnicodeDecodeError:
            files.append({"path": rel, "encoding": "base64", "content": base64.b64encode(raw).decode("ascii")})
    return files


def collect_project_files_for_zip(root: Path, excludes: Iterable[str], max_file_bytes: int) -> List[Tuple[Path, str]]:
    result: List[Tuple[Path, str]] = []
    for path in sorted(root.rglob("*")):
        if not path.is_file():
            continue
        rel = path.relative_to(root).as_posix()
        if path_is_excluded(rel, excludes):
            continue
        if path.stat().st_size > max_file_bytes:
            raise CliError(f"project file too large for one frame: {rel} ({path.stat().st_size} bytes)")
        result.append((path, rel))
    return result


def build_project_frames(
    command: str,
    schema: Mapping[str, Any],
    project_dir: Optional[str],
    exclude: Optional[List[str]],
    max_file_bytes: int,
    override: bool,
    deleted_files: Optional[List[str]] = None,
) -> Tuple[bytes, Any]:
    key = command_key(command)
    if not is_project_command(key):
        raise CliError(f"not a project command: {command}")
    if not project_dir:
        raise CliError(f"{command} requires --project")
    root = Path(project_dir).expanduser().resolve()
    if not root.is_dir():
        raise CliError(f"project directory not found: {project_dir}")

    excludes = list(DEFAULT_EXCLUDES)
    # AutoJs6 project.json ignore is an important part of the original extension.
    excludes.extend(load_project_ignore(root))
    if exclude:
        excludes.extend(exclude)

    buf = BytesIO()
    with zipfile.ZipFile(buf, mode="w", compression=zipfile.ZIP_DEFLATED) as zf:
        for path, rel in collect_project_files_for_zip(root, excludes, max_file_bytes=max_file_bytes):
            zf.write(path, arcname=rel)
    zip_bytes = buf.getvalue()
    md5 = hashlib.md5(zip_bytes).hexdigest()
    project_path = str(root).replace("\\", "/")
    ctx: Dict[str, Any] = {
        "md5": md5,
        "project_path": project_path,
        "project_name": root.name,
        "deleted_files": deleted_files or [],
        "override": bool(override),
        "message_id": 2,
    }
    meta = render_template(schema[key], ctx)
    return zip_bytes, meta


def print_frames(frames: List[Frame], json_lines: bool = False) -> None:
    for frame in frames:
        decoded = frame.as_json()
        out = {
            "frame_type": frame.frame_type,
            "byte_length": len(frame.payload),
            "json": decoded,
            "text": None if decoded is not None else frame.text(),
        }
        if json_lines:
            print(json.dumps(out, ensure_ascii=False, separators=(",", ":")))
        else:
            print(json.dumps(out, ensure_ascii=False, indent=2))


def connect_socket(host: str, port: int, timeout: float) -> socket.socket:
    sock = socket.create_connection((host, port), timeout=timeout)
    sock.settimeout(timeout)
    return sock


def choose_free_tcp_port(host: str = "127.0.0.1") -> int:
    """Reserve and return an available local TCP port for a short-lived adb forward."""
    with socket.socket(socket.AF_INET, socket.SOCK_STREAM) as sock:
        sock.bind((host, 0))
        return int(sock.getsockname()[1])


def adb_base_command(adb_executable: str, serial: Optional[str] = None) -> List[str]:
    target = [adb_executable]
    if serial:
        target.extend(["-s", serial])
    return target


def run_adb_command(cmd: List[str]) -> subprocess.CompletedProcess[str]:
    return subprocess.run(cmd, text=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=False)


def config_path() -> Path:
    override = os.environ.get(CONFIG_ENV_VAR)
    if override:
        return Path(override).expanduser()
    return Path.home() / CONFIG_FILENAME


def load_config() -> Dict[str, Any]:
    path = config_path()
    try:
        if path.is_file():
            data = json.loads(path.read_text(encoding="utf-8"))
            if isinstance(data, dict):
                return data
    except Exception:
        return {}
    return {}


def save_config(data: Mapping[str, Any]) -> None:
    path = config_path()
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(dict(data), ensure_ascii=False, indent=2) + "\n", encoding="utf-8")


def update_recent_adb_config(serial: Optional[str], local_port: Optional[int], remote_port: Optional[int], no_cache: bool = False) -> None:
    if no_cache:
        return
    data = load_config()
    if serial:
        data["last_adb_serial"] = serial
    if local_port:
        data["last_adb_local_port"] = int(local_port)
    if remote_port:
        data["last_adb_remote_port"] = int(remote_port)
    data["updated_at_ms"] = int(time.time() * 1000)
    try:
        save_config(data)
    except Exception as exc:
        eprint(f"warning: failed to update config cache: {exc}")


def is_emulator_serial(serial: str) -> bool:
    return serial.startswith("emulator-") or serial.startswith("127.0.0.1:") or serial.startswith("localhost:")


def get_online_adb_devices(adb_executable: str) -> List[Dict[str, str]]:
    proc = run_adb_command([adb_executable, "devices"])
    if proc.returncode != 0:
        detail = (proc.stderr or proc.stdout or f"exit code {proc.returncode}").strip()
        raise CliError(f"adb devices failed: {detail}")
    return [d for d in parse_adb_devices(proc.stdout) if d.get("state") == "device"]


def resolve_adb_serial(
    adb_executable: str,
    requested: Optional[str],
    no_cache: bool = False,
    announce: bool = True,
) -> Optional[str]:
    """Resolve an ADB serial for high-frequency workflows.

    Rules:
    - explicit --adb-serial/-s always wins;
    - cached last device is reused when it is still online;
    - if there is exactly one physical device, choose it even if an emulator exists;
    - if there is exactly one online device total, choose it;
    - otherwise ask the user to pass --adb-serial.
    """
    if requested:
        return requested

    devices = get_online_adb_devices(adb_executable)
    if not devices:
        raise CliError("no online adb devices found; run `adb devices` or pass --host for Wi-Fi mode")

    serials = [d["serial"] for d in devices]
    if not no_cache:
        cached = str(load_config().get("last_adb_serial") or "")
        if cached and cached in serials:
            if announce:
                eprint(f"using cached adb device: {cached}")
            return cached

    physical = [s for s in serials if not is_emulator_serial(s)]
    if len(physical) == 1:
        if announce:
            eprint(f"auto-selected physical adb device: {physical[0]}")
        return physical[0]
    if len(serials) == 1:
        if announce:
            eprint(f"auto-selected adb device: {serials[0]}")
        return serials[0]

    raise CliError(
        "multiple adb devices are online; pass --adb-serial SERIAL. Online devices: " + ", ".join(serials)
    )


def choose_adb_local_port(args: argparse.Namespace) -> int:
    """Choose local port for adb forward.

    --adb-local-port 0 forces a fresh free port. If the flag is omitted, prefer
    a fresh free port for short-lived temporary forwards and only reuse the
    cached local port when the caller explicitly keeps the adb forward alive.
    """
    value = getattr(args, "adb_local_port", None)
    if value is not None:
        if int(value) == 0:
            return choose_free_tcp_port()
        return int(value)
    if not getattr(args, "keep_adb_forward", False):
        return choose_free_tcp_port()
    cached = load_config().get("last_adb_local_port")
    if isinstance(cached, int) and cached > 0:
        return int(cached)
    return choose_free_tcp_port()


def setup_adb_forward_for_send(args: argparse.Namespace) -> Tuple[str, int, Optional[List[str]]]:
    """Set up adb forward for `send --via-adb` / `send --adb-serial`.

    Returns the host, local port, and optional cleanup command. If no serial is
    provided, this resolves a safe default using the recent-device cache and the
    online-device list.
    """
    adb = shutil.which(args.adb)
    if not adb:
        raise CliError(f"adb executable not found: {args.adb}")

    serial = resolve_adb_serial(
        adb,
        getattr(args, "adb_serial", None),
        no_cache=getattr(args, "no_cache", False),
        announce=not wants_machine_readable_output(args),
    )
    local_port = choose_adb_local_port(args)
    remote_port = int(getattr(args, "adb_remote_port", DEFAULT_CLIENT_PORT))
    base = adb_base_command(adb, serial)
    cmd = base + ["forward", f"tcp:{local_port}", f"tcp:{remote_port}"]
    proc = run_adb_command(cmd)
    if proc.returncode != 0:
        detail = (proc.stderr or proc.stdout or f"exit code {proc.returncode}").strip()
        raise CliError(f"adb forward failed: {detail}")

    update_recent_adb_config(serial, local_port, remote_port, no_cache=getattr(args, "no_cache", False))
    cleanup_cmd = None if args.keep_adb_forward else base + ["forward", "--remove", f"tcp:{local_port}"]
    return "127.0.0.1", local_port, cleanup_cmd


def cleanup_adb_forward(cmd: Optional[List[str]]) -> None:
    if not cmd:
        return
    proc = run_adb_command(cmd)
    if proc.returncode != 0:
        detail = (proc.stderr or proc.stdout or f"exit code {proc.returncode}").strip()
        if detail:
            eprint(detail)


def attach_device(sock: socket.socket, args: argparse.Namespace, schema: Mapping[str, Any]) -> List[Frame]:
    """Perform the extension-compatible attach handshake unless disabled."""
    if getattr(args, "no_attach", False):
        return []
    if args.protocol != "framed":
        # Non-framed modes are diagnostics. Do not force the v1.0.13 attach flow.
        return []

    frames = recv_until(
        sock,
        protocol=args.protocol,
        timeout=args.handshake_timeout,
        max_frame_length=args.max_frame_length,
        predicate=is_hello_frame,
    )
    if not any(is_hello_frame(f) for f in frames):
        raise CliError(
            "device hello was not received before timeout; "
            "check host/port/mode, or use --no-attach for raw diagnostics"
        )
    hello = encode_payload(build_hello_payload(schema, message_id=1))
    send_payload(sock, hello, args.protocol, TYPE_JSON, args.legacy_width)
    return frames


def send_command_once(
    host: str,
    port: int,
    base_args: argparse.Namespace,
    schema: Mapping[str, Any],
    command: str,
    source_file: Optional[str] = None,
    project_dir: Optional[str] = None,
    remote_name: Optional[str] = None,
    no_warn_no_ack: bool = True,
) -> List[Frame]:
    """Internal one-shot sender used by smoke tests."""
    key = command_key(command)
    with connect_socket(host, port, base_args.timeout) as sock:
        frames = attach_device(sock, base_args, schema)
        if is_project_command(key):
            zip_bytes, meta = build_project_frames(
                command,
                schema=schema,
                project_dir=project_dir,
                exclude=getattr(base_args, "exclude", None),
                max_file_bytes=getattr(base_args, "max_file_bytes", 64 * 1024 * 1024),
                override=getattr(base_args, "project_override", False),
            )
            send_payload(sock, zip_bytes, base_args.protocol, TYPE_BYTES, base_args.legacy_width)
            send_payload(sock, encode_payload(meta), base_args.protocol, TYPE_JSON, base_args.legacy_width)
        else:
            payload_obj = build_command_payload(
                command,
                schema=schema,
                source_file=source_file,
                remote_name=remote_name,
                project_dir=project_dir,
                entry=getattr(base_args, "entry", None),
                exclude=getattr(base_args, "exclude", None),
                max_file_bytes=getattr(base_args, "max_file_bytes", 64 * 1024 * 1024),
                message_id=1 if getattr(base_args, "no_attach", False) else 2,
            )
            send_payload(sock, encode_payload(payload_obj), base_args.protocol, TYPE_JSON, base_args.legacy_width)
        if not getattr(base_args, "fire_and_forget", False):
            response_frames = recv_available(sock, base_args.protocol, base_args.read_timeout, base_args.max_frame_length)
            frames.extend(response_frames)
            if key == "stop_all" and not response_frames and not no_warn_no_ack:
                eprint(
                    f"sent stop-all; no post-command response within {base_args.read_timeout:.1f}s "
                    "(AutoJs6 may not emit an explicit acknowledgement for stopAll)"
                )
        return frames


def do_send(args: argparse.Namespace) -> int:
    schema = load_json_file(args.schema)
    key = command_key(args.command)

    if args.print_payload:
        if is_project_command(key):
            zip_bytes, meta = build_project_frames(
                args.command,
                schema=schema,
                project_dir=args.project,
                exclude=args.exclude,
                max_file_bytes=args.max_file_bytes,
                override=args.project_override,
            )
            print(json.dumps({
                "frames": [
                    {"frame_type": TYPE_BYTES, "byte_length": len(zip_bytes), "md5": hashlib.md5(zip_bytes).hexdigest()},
                    {"frame_type": TYPE_JSON, "json": meta},
                ]
            }, ensure_ascii=False, indent=2))
            return 0
        payload_obj = build_command_payload(
            args.command,
            schema=schema,
            source_file=args.file,
            remote_name=args.remote_name,
            project_dir=args.project,
            entry=args.entry,
            exclude=args.exclude,
            max_file_bytes=args.max_file_bytes,
            message_id=1 if args.no_attach else 2,
        )
        sys.stdout.buffer.write(encode_payload(payload_obj) + b"\n")
        return 0

    cleanup_cmd: Optional[List[str]] = None
    host = args.host
    port = args.port
    if args.via_adb or args.adb_serial:
        host, port, cleanup_cmd = setup_adb_forward_for_send(args)
    elif not host:
        raise CliError("send requires --host unless --via-adb or --adb-serial is used")

    try:
        with connect_socket(host, port, args.timeout) as sock:
            frames = attach_device(sock, args, schema)
            if is_project_command(key):
                zip_bytes, meta = build_project_frames(
                    args.command,
                    schema=schema,
                    project_dir=args.project,
                    exclude=args.exclude,
                    max_file_bytes=args.max_file_bytes,
                    override=args.project_override,
                )
                send_payload(sock, zip_bytes, args.protocol, TYPE_BYTES, args.legacy_width)
                send_payload(sock, encode_payload(meta), args.protocol, TYPE_JSON, args.legacy_width)
            else:
                payload_obj = build_command_payload(
                    args.command,
                    schema=schema,
                    source_file=args.file,
                    remote_name=args.remote_name,
                    project_dir=args.project,
                    entry=args.entry,
                    exclude=args.exclude,
                    max_file_bytes=args.max_file_bytes,
                    message_id=1 if args.no_attach else 2,
                )
                send_payload(sock, encode_payload(payload_obj), args.protocol, TYPE_JSON, args.legacy_width)
            response_frames: List[Frame] = []
            if not getattr(args, "fire_and_forget", False):
                response_frames = recv_available(sock, args.protocol, args.read_timeout, args.max_frame_length)
                frames.extend(response_frames)
            if (
                key == "stop_all"
                and not response_frames
                and not getattr(args, "fire_and_forget", False)
                and not getattr(args, "no_warn_no_ack", False)
            ):
                eprint(
                    f"sent stop-all; no post-command response within {args.read_timeout:.1f}s "
                    "(AutoJs6 may not emit an explicit acknowledgement for stopAll; "
                    "use --no-warn-no-ack or --fire-and-forget to silence this)"
                )
    finally:
        cleanup_adb_forward(cleanup_cmd)
    print_frames(frames, json_lines=args.json_lines)
    return 0


def example_main_js_path() -> Optional[Path]:
    candidate = Path(__file__).resolve().parents[1] / "examples" / "main.js"
    return candidate if candidate.is_file() else None


def create_smoke_project(root: Path) -> Path:
    project = root / "smoke-project"
    project.mkdir(parents=True, exist_ok=True)
    (project / "project.json").write_text(json.dumps({"name": "smoke-project", "main": "main.js", "ignore": []}, ensure_ascii=False, indent=2), encoding="utf-8")
    (project / "main.js").write_text("toastLog('autojs6 smoke project ok');\n", encoding="utf-8")
    return project


def smoke_step(name: str, fn: Callable[[], List[Frame]]) -> Dict[str, Any]:
    started = time.time()
    try:
        frames = fn()
        return {"name": name, "ok": True, "frames": len(frames), "elapsed_ms": int((time.time() - started) * 1000)}
    except Exception as exc:
        return {"name": name, "ok": False, "error": str(exc), "elapsed_ms": int((time.time() - started) * 1000)}


def do_smoke(args: argparse.Namespace) -> int:
    """Run a compact end-to-end validation workflow."""
    schema = load_json_file(args.schema)
    cleanup_cmd: Optional[List[str]] = None
    host = args.host
    port = args.port

    # With no --host, prefer the high-efficiency USB/ADB workflow by default.
    if not host:
        host, port, cleanup_cmd = setup_adb_forward_for_send(args)

    with tempfile.TemporaryDirectory(prefix="autojs6-smoke-") as tmp:
        tmp_root = Path(tmp)
        if args.file:
            script_path = Path(args.file).expanduser().resolve()
        else:
            existing = example_main_js_path()
            if existing:
                script_path = existing
            else:
                script_path = tmp_root / "main.js"
                script_path.write_text("toastLog('autojs6 smoke run ok');\n", encoding="utf-8")
        project_path = Path(args.project).expanduser().resolve() if args.project else create_smoke_project(tmp_root)

        smoke_args = argparse.Namespace(**vars(args))
        smoke_args.host = host
        smoke_args.port = port
        smoke_args.file = None
        smoke_args.project = None
        smoke_args.remote_name = None
        smoke_args.entry = None
        smoke_args.exclude = None
        smoke_args.max_file_bytes = 64 * 1024 * 1024
        smoke_args.project_override = False
        smoke_args.print_payload = False
        smoke_args.json_lines = args.json_lines
        smoke_args.fire_and_forget = False
        smoke_args.no_warn_no_ack = True

        results: List[Dict[str, Any]] = []
        try:
            results.append(smoke_step("run", lambda: send_command_once(host, port, smoke_args, schema, "run", source_file=str(script_path))))
            results.append(smoke_step("stop-all", lambda: send_command_once(host, port, smoke_args, schema, "stop-all", no_warn_no_ack=True)))
            results.append(smoke_step("run-project", lambda: send_command_once(host, port, smoke_args, schema, "run-project", project_dir=str(project_path))))
        finally:
            cleanup_adb_forward(cleanup_cmd)

    ok = all(r.get("ok") for r in results)
    summary = {
        "ok": ok,
        "target": {"host": host, "port": port, "via_adb": not bool(args.host)},
        "steps": results,
    }
    if args.json:
        print(json.dumps(summary, ensure_ascii=False, indent=2))
    else:
        print("AutoJs6 smoke result:", "PASS" if ok else "FAIL")
        print(f"target: {host}:{port}" + (" via adb" if not args.host else ""))
        for r in results:
            status = "PASS" if r.get("ok") else "FAIL"
            detail = f", frames={r.get('frames')}" if r.get("ok") else f", error={r.get('error')}"
            print(f"- {r['name']}: {status} ({r['elapsed_ms']}ms{detail})")
    return 0 if ok else 1


def do_config(args: argparse.Namespace) -> int:
    if args.mode == "show":
        print(json.dumps(load_config(), ensure_ascii=False, indent=2))
        return 0
    if args.mode == "path":
        print(str(config_path()))
        return 0
    if args.mode == "clear":
        path = config_path()
        if path.exists():
            path.unlink()
        print(f"cleared {path}")
        return 0
    if args.mode == "set-adb":
        update_recent_adb_config(args.serial, args.local_port, args.remote_port, no_cache=False)
        print(json.dumps(load_config(), ensure_ascii=False, indent=2))
        return 0
    raise CliError(f"unknown config mode: {args.mode}")


def do_raw(args: argparse.Namespace) -> int:
    if args.json_file:
        payload = Path(args.json_file).read_bytes()
    elif args.json:
        payload = compact_json_bytes(json.loads(args.json))
    else:
        payload = sys.stdin.buffer.read()
        if not payload:
            raise CliError("provide --json, --json-file, or stdin")
    if args.print_payload:
        sys.stdout.buffer.write(payload + b"\n")
        return 0
    with connect_socket(args.host, args.port, args.timeout) as sock:
        send_payload(sock, payload, args.protocol, args.frame_type, args.legacy_width)
        frames = recv_available(sock, args.protocol, args.read_timeout, args.max_frame_length)
    print_frames(frames, json_lines=args.json_lines)
    return 0


def do_listen(args: argparse.Namespace) -> int:
    schema = load_json_file(args.schema)
    key = command_key(args.command) if args.command else ""

    server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    server.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    server.bind((args.bind, args.port))
    server.listen(args.backlog)
    server.settimeout(0.5)
    deadline = time.time() + args.accept_timeout
    accepted = 0
    eprint(f"listening on {args.bind}:{args.port}; press Ctrl+C to stop")
    try:
        while time.time() < deadline or args.accept_timeout <= 0:
            try:
                conn, addr = server.accept()
            except socket.timeout:
                continue
            accepted += 1
            with conn:
                conn.settimeout(args.timeout)
                eprint(f"device connected from {addr[0]}:{addr[1]}")
                frames = attach_device(conn, args, schema)
                if args.command:
                    if is_project_command(key):
                        zip_bytes, meta = build_project_frames(
                            args.command,
                            schema=schema,
                            project_dir=args.project,
                            exclude=args.exclude,
                            max_file_bytes=args.max_file_bytes,
                            override=args.project_override,
                        )
                        send_payload(conn, zip_bytes, args.protocol, TYPE_BYTES, args.legacy_width)
                        send_payload(conn, encode_payload(meta), args.protocol, TYPE_JSON, args.legacy_width)
                    else:
                        payload_obj = build_command_payload(
                            args.command,
                            schema=schema,
                            source_file=args.file,
                            remote_name=args.remote_name,
                            project_dir=args.project,
                            entry=args.entry,
                            exclude=args.exclude,
                            max_file_bytes=args.max_file_bytes,
                            message_id=1 if args.no_attach else 2,
                        )
                        send_payload(conn, encode_payload(payload_obj), args.protocol, TYPE_JSON, args.legacy_width)
                response_frames: List[Frame] = []
                if not getattr(args, "fire_and_forget", False):
                    response_frames = recv_available(conn, args.protocol, args.read_timeout, args.max_frame_length)
                    frames.extend(response_frames)
                if (
                    key == "stop_all"
                    and args.command
                    and not response_frames
                    and not getattr(args, "fire_and_forget", False)
                    and not getattr(args, "no_warn_no_ack", False)
                ):
                    eprint(
                        f"sent stop-all; no post-command response within {args.read_timeout:.1f}s "
                        "(AutoJs6 may not emit an explicit acknowledgement for stopAll; "
                        "use --no-warn-no-ack or --fire-and-forget to silence this)"
                    )
                print_frames(frames, json_lines=args.json_lines)
                if accepted >= args.max_connections:
                    break
    finally:
        server.close()
    if accepted == 0:
        eprint("no device connected before timeout")
        return 2
    return 0


def do_adb(args: argparse.Namespace) -> int:
    adb = shutil.which(args.adb)
    if not adb:
        raise CliError(f"adb executable not found: {args.adb}")

    target = [adb]
    if getattr(args, "serial", None) and args.mode != "devices":
        target.extend(["-s", args.serial])

    if args.mode == "devices":
        cmd = [adb, "devices"]
    elif args.mode == "forward":
        cmd = target + ["forward", f"tcp:{args.local_port}", f"tcp:{args.remote_port}"]
    elif args.mode == "reverse":
        cmd = target + ["reverse", f"tcp:{args.remote_port}", f"tcp:{args.local_port}"]
    elif args.mode == "clear-forward":
        cmd = target + ["forward", "--remove", f"tcp:{args.local_port}"]
    elif args.mode == "clear-reverse":
        cmd = target + ["reverse", "--remove", f"tcp:{args.remote_port}"]
    else:
        raise CliError(f"unknown adb mode: {args.mode}")
    proc = subprocess.run(cmd, text=True, stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=False)
    if proc.stdout:
        print(proc.stdout, end="")
    if proc.stderr:
        eprint(proc.stderr, end="")
    return proc.returncode


def candidate_ipv4_addresses() -> List[str]:
    addrs = {"127.0.0.1"}
    try:
        for family, _, _, _, sockaddr in socket.getaddrinfo(socket.gethostname(), None):
            if family == socket.AF_INET:
                addrs.add(sockaddr[0])
    except socket.gaierror:
        pass
    try:
        with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as s:
            s.connect(("8.8.8.8", 80))
            addrs.add(s.getsockname()[0])
    except OSError:
        pass
    return sorted(addrs)


def parse_adb_devices(output: str) -> List[Dict[str, str]]:
    devices: List[Dict[str, str]] = []
    for line in output.splitlines()[1:]:
        line = line.strip()
        if not line or line.startswith("*"):
            continue
        parts = line.split()
        if len(parts) >= 2:
            devices.append({"serial": parts[0], "state": parts[1]})
    return devices


def do_scan(args: argparse.Namespace) -> int:
    adb_path = shutil.which(args.adb)
    adb_devices: List[Dict[str, str]] = []
    adb_hint = "adb not found"
    if adb_path:
        proc = run_adb_command([adb_path, "devices"])
        adb_devices = parse_adb_devices(proc.stdout)
        connected = [d for d in adb_devices if d.get("state") == "device"]
        if len(connected) > 1:
            adb_hint = "multiple adb devices detected; use send --adb-serial SERIAL or adb -s SERIAL"
        elif len(connected) == 1:
            adb_hint = f"one adb device detected; send --adb-serial {connected[0]['serial']} can use it directly"
        else:
            adb_hint = "adb found, but no online devices detected"
    info = {
        "hostname": socket.gethostname(),
        "candidate_ipv4": candidate_ipv4_addresses(),
        "ports": {
            "client_connects_to_autojs6_server": DEFAULT_CLIENT_PORT,
            "listen_for_autojs6_client": DEFAULT_LISTEN_PORT,
            "adb_server": DEFAULT_ADB_SERVER_PORT,
            "http_command_server": HTTP_SERVER_PORT,
        },
        "adb_available": adb_path is not None,
        "adb_devices": adb_devices,
        "adb_hint": adb_hint,
    }
    print(json.dumps(info, ensure_ascii=False, indent=2))
    return 0


def do_decode_frame(args: argparse.Namespace) -> int:
    data = sys.stdin.buffer.read()
    buffer = bytearray(data)
    frames: List[Frame] = []
    while buffer:
        frame = decode_framed_from_buffer(buffer, args.max_frame_length)
        if frame is None:
            frames.append(Frame(frame_type=-1, payload=bytes(buffer)))
            break
        frames.append(frame)
    print_frames(frames, json_lines=args.json_lines)
    return 0


def add_common_transport_args(parser: argparse.ArgumentParser) -> None:
    parser.add_argument("--protocol", choices=["framed", "legacy", "plain-json", "newline-json"], default="framed")
    parser.add_argument("--frame-type", type=int, default=DEFAULT_FRAME_TYPE)
    parser.add_argument("--legacy-width", type=int, default=8)
    parser.add_argument("--timeout", type=float, default=5.0)
    parser.add_argument("--read-timeout", type=float, default=1.0)
    parser.add_argument("--handshake-timeout", type=float, default=3.0)
    parser.add_argument("--max-frame-length", type=int, default=MAX_FRAME_LENGTH)
    parser.add_argument("--json-lines", action="store_true", help="print received frames as JSON Lines")
    parser.add_argument("--no-attach", action="store_true", help="skip v1.0.13 device hello/extension hello handshake")


def add_payload_args(parser: argparse.ArgumentParser, command_optional: bool = False) -> None:
    parser.add_argument(
        "command",
        nargs="?" if command_optional else None,
        choices=["run", "save", "stop", "stop-all", "stop_all", "run-project", "run_project", "save-project", "save_project"],
    )
    parser.add_argument("--file", help="JavaScript file for run/save/stop")
    parser.add_argument("--remote-name", help="remote filename/path used on the device; defaults to absolute local path")
    parser.add_argument("--project", help="project directory for run-project/save-project")
    parser.add_argument("--entry", help="kept for custom schema compatibility; extension-compatible project mode zips all files")
    parser.add_argument("--exclude", action="append", help="additional project exclude pattern; can be repeated")
    parser.add_argument("--max-file-bytes", type=int, default=64 * 1024 * 1024)
    parser.add_argument("--project-override", action="store_true", help="set bytes_command.data.override=true for project commands")
    parser.add_argument("--schema", help="JSON file overriding command templates")
    parser.add_argument("--print-payload", action="store_true", help="print generated payload metadata instead of sending")


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(description="AutoJs6 local Python bridge helper")
    parser.add_argument("--version", action="version", version=f"autojs6_cli.py {VERSION}")
    sub = parser.add_subparsers(dest="subcommand", required=True)

    send = sub.add_parser("send", help="connect to an AutoJs6 server-mode device and send a command")
    send.add_argument("--host", help="AutoJs6 server host; not required when using --via-adb or --adb-serial")
    send.add_argument("--port", type=int, default=DEFAULT_CLIENT_PORT)
    send.add_argument("--adb", default="adb", help="adb executable used by --via-adb/--adb-serial")
    send.add_argument("--via-adb", action="store_true", help="create a temporary adb forward before sending")
    send.add_argument("--adb-serial", "--serial", "-s", dest="adb_serial", help="ADB device serial; implies --via-adb")
    send.add_argument("--adb-local-port", type=int, default=None, help="local adb forward port; 0 chooses a free port; omitted reuses cache or chooses a free port")
    send.add_argument("--adb-remote-port", type=int, default=DEFAULT_CLIENT_PORT, help="remote AutoJs6 server port on Android")
    send.add_argument("--keep-adb-forward", action="store_true", help="do not remove the temporary adb forward after send exits")
    send.add_argument("--no-cache", action="store_true", help="do not read/write the recent adb device/port cache")
    send.add_argument("--fire-and-forget", action="store_true", help="send the command after attach and skip post-command reads")
    send.add_argument("--no-warn-no-ack", action="store_true", help="suppress the stop-all no-ack notice")
    add_common_transport_args(send)
    add_payload_args(send)
    send.set_defaults(func=do_send)

    raw = sub.add_parser("raw", help="send raw JSON/payload to a device/server")
    raw.add_argument("--host", required=True)
    raw.add_argument("--port", type=int, default=DEFAULT_CLIENT_PORT)
    raw.add_argument("--json", help="inline JSON string")
    raw.add_argument("--json-file", help="JSON file to send")
    raw.add_argument("--print-payload", action="store_true")
    add_common_transport_args(raw)
    raw.set_defaults(func=do_raw)

    listen = sub.add_parser("listen", help="listen for AutoJs6 client-mode devices and optionally send a command")
    listen.add_argument("--bind", default="0.0.0.0")
    listen.add_argument("--port", type=int, default=DEFAULT_LISTEN_PORT)
    listen.add_argument("--accept-timeout", type=float, default=60.0, help="0 means forever")
    listen.add_argument("--max-connections", type=int, default=1)
    listen.add_argument("--backlog", type=int, default=8)
    add_common_transport_args(listen)
    listen.add_argument("--fire-and-forget", action="store_true", help="send optional command after attach and skip post-command reads")
    listen.add_argument("--no-warn-no-ack", action="store_true", help="suppress the stop-all no-ack notice")
    add_payload_args(listen, command_optional=True)
    listen.set_defaults(func=do_listen)

    adb = sub.add_parser("adb", help="small adb helper for USB forwarding")
    adb.add_argument("mode", choices=["devices", "forward", "reverse", "clear-forward", "clear-reverse"])
    adb.add_argument("--adb", default="adb")
    adb.add_argument("--serial", "-s", help="ADB device serial; useful when a phone and emulator are connected at the same time")
    adb.add_argument("--local-port", type=int, default=DEFAULT_CLIENT_PORT)
    adb.add_argument("--remote-port", type=int, default=DEFAULT_CLIENT_PORT)
    adb.set_defaults(func=do_adb)

    smoke = sub.add_parser("smoke", help="run a quick run/stop-all/run-project validation workflow")
    smoke.add_argument("--host", help="AutoJs6 server host; omit to use adb forwarding")
    smoke.add_argument("--port", type=int, default=DEFAULT_CLIENT_PORT)
    smoke.add_argument("--adb", default="adb")
    smoke.add_argument("--adb-serial", "--serial", "-s", dest="adb_serial", help="ADB device serial; omitted means auto-select/cache")
    smoke.add_argument("--adb-local-port", type=int, default=None, help="local adb forward port; 0 chooses a free port; omitted reuses cache or chooses a free port")
    smoke.add_argument("--adb-remote-port", type=int, default=DEFAULT_CLIENT_PORT)
    smoke.add_argument("--keep-adb-forward", action="store_true")
    smoke.add_argument("--no-cache", action="store_true")
    smoke.add_argument("--file", help="script file to use for the run step; defaults to examples/main.js")
    smoke.add_argument("--project", help="project directory to use for run-project; defaults to a generated temp project")
    smoke.add_argument("--schema")
    smoke.add_argument("--json", action="store_true", help="print machine-readable summary")
    add_common_transport_args(smoke)
    smoke.set_defaults(func=do_smoke)

    config = sub.add_parser("config", help="show or clear the recent-device cache")
    config.add_argument("mode", choices=["show", "path", "clear", "set-adb"])
    config.add_argument("--serial", help="serial for config set-adb")
    config.add_argument("--local-port", type=int, help="local port for config set-adb")
    config.add_argument("--remote-port", type=int, default=DEFAULT_CLIENT_PORT, help="remote port for config set-adb")
    config.set_defaults(func=do_config)

    scan = sub.add_parser("scan", help="print local network hints")
    scan.add_argument("--adb", default="adb")
    scan.set_defaults(func=do_scan)

    decode = sub.add_parser("decode-frame", help="decode framed bytes from stdin")
    decode.add_argument("--max-frame-length", type=int, default=MAX_FRAME_LENGTH)
    decode.add_argument("--json-lines", action="store_true")
    decode.set_defaults(func=do_decode_frame)

    return parser


def main(argv: Optional[List[str]] = None) -> int:
    parser = build_parser()
    args = parser.parse_args(argv)
    try:
        return int(args.func(args))
    except CliError as exc:
        eprint(f"error: {exc}")
        return 2
    except BrokenPipeError:
        try:
            sys.stdout.close()
        except Exception:
            pass
        return 0
    except KeyboardInterrupt:
        eprint("interrupted")
        return 130


if __name__ == "__main__":
    raise SystemExit(main())
