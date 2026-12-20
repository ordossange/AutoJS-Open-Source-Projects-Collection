"""
OrchClaw Agent Adapter SDK
统一 WebSocket 协议客户端，支持所有 Agent 类型复用。
"""

import asyncio
import contextlib
import json
import logging
import os
import subprocess
import sys
import tempfile
import time
import urllib.parse
import urllib.request
import uuid
import hashlib
from typing import Any, Callable, Optional

try:
    import websockets
    from websockets.asyncio.client import ClientConnection
except ImportError:
    print("ERROR: websockets not installed. Run: pip install websockets")
    sys.exit(1)

logger = logging.getLogger("orchclaw-adapter")

# ─── 配置 ───────────────────────────────────────────────────────

DEFAULT_HEARTBEAT_INTERVAL = 30  # 秒
DEFAULT_RECONNECT_INTERVAL = 5   # 秒
DEFAULT_MESSAGE_TIMEOUT = 120    # 秒


class OrchClawAdapter:
    """OrchClaw Hub WebSocket 协议客户端"""

    def __init__(
        self,
        hub_url: str,
        hub_api_url: Optional[str],
        agent_id: str,
        token: str,
        agent_type: str = "openclaw",
        capabilities: Optional[list[str]] = None,
        version: str = "1.0.0",
        heartbeat_interval: int = DEFAULT_HEARTBEAT_INTERVAL,
        reconnect_interval: int = DEFAULT_RECONNECT_INTERVAL,
        message_timeout: int = DEFAULT_MESSAGE_TIMEOUT,
    ):
        self.hub_url = hub_url.rstrip("/")
        self.hub_api_url = (hub_api_url or self._derive_hub_api_url(hub_url)).rstrip("/")
        self.agent_id = agent_id
        self.token = token
        self.agent_type = agent_type
        self.capabilities = capabilities or [
            "chat", "task", "heartbeat"
        ]
        self.version = version
        self.heartbeat_interval = heartbeat_interval
        self.reconnect_interval = reconnect_interval
        self.message_timeout = message_timeout

        self._ws: Optional[ClientConnection] = None
        self._running = False
        self._registered = False
        self._heartbeat_task: Optional[asyncio.Task] = None
        self._recv_task: Optional[asyncio.Task] = None
        self._pending_responses: dict[str, asyncio.Future] = {}
        self._message_queue: list[dict] = []  # 离线消息队列

        # 可由子类或外部设置的消息处理器
        self._handlers: dict[str, Callable] = {
            "chat": self._handle_chat,
            "project:message": self._handle_project_message,
            "task-execute": self._handle_task,
            "prompt": self._handle_prompt,
            "skill-install": self._handle_skill,
            "skill-update": self._handle_skill_update,
            "sync-soul": self._handle_sync,
            "sync-config": self._handle_sync,
            "push-config": self._handle_sync,
            "chat-post": self._handle_chat_post,
        }

        # 注册信息（注册成功后由 Hub 返回）
        self.agent_info: dict = {}
        self.system_manual: str = ""

    @staticmethod
    def _derive_hub_api_url(hub_url: str) -> str:
        parsed = urllib.parse.urlparse(hub_url)
        scheme = "https" if parsed.scheme == "wss" else "http"
        netloc = parsed.netloc
        if parsed.port == 3001:
            host = parsed.hostname or "127.0.0.1"
            netloc = f"{host}:3000"
        return urllib.parse.urlunparse((scheme, netloc, "", "", "", "")).rstrip("/")

    def _build_self_update_url(self) -> str:
        params = urllib.parse.urlencode({
            "hub_url": self.hub_url,
            "agent_type": self.agent_type,
        })
        return f"{self.hub_api_url}/api/install/agent-package/{self.agent_id}?{params}"

    def _normalize_runtime_package(self, payload: dict) -> Optional[dict]:
        if not isinstance(payload, dict):
            return None

        runtime_packages = payload.get("runtimePackages")
        if isinstance(runtime_packages, dict):
            direct = runtime_packages.get(self.agent_type)
            if isinstance(direct, dict):
                return direct
            if self.agent_type == "copaw":
                legacy = runtime_packages.get("qwenpaw")
                if isinstance(legacy, dict):
                    return legacy

        runtime_package = payload.get("runtimePackage")
        if isinstance(runtime_package, dict):
            return runtime_package

        return None

    def _apply_runtime_package(self, runtime_package: dict) -> dict:
        if not isinstance(runtime_package, dict):
            raise ValueError("invalid runtime package")

        files = runtime_package.get("files")
        if not isinstance(files, list) or not files:
            raise ValueError("runtime package files missing")

        base_dir = os.path.dirname(os.path.abspath(__file__))
        written = 0
        for file in files:
            if not isinstance(file, dict):
                continue
            name = str(file.get("name") or "").strip()
            content = file.get("content")
            if not name or not isinstance(content, str):
                continue
            target = os.path.abspath(os.path.join(base_dir, name))
            if os.path.dirname(target) != base_dir:
                raise ValueError(f"runtime file escapes adapter dir: {name}")
            with open(target, "w", encoding="utf-8") as f:
                f.write(content)
            written += 1

        if written <= 0:
            raise ValueError("runtime package wrote no files")

        package_hash = runtime_package.get("hash")
        if not package_hash:
            package_hash = hashlib.sha256(
                json.dumps(runtime_package, ensure_ascii=False, sort_keys=True).encode("utf-8")
            ).hexdigest()[:12]

        return {
            "written": written,
            "version": runtime_package.get("version"),
            "hash": package_hash,
            "entrypoint": runtime_package.get("entrypoint", "start.py"),
        }

    def _schedule_self_update(self) -> dict:
        install_url = self._build_self_update_url()
        fd, script_path = tempfile.mkstemp(prefix=f"orchclaw-update-{self.agent_id}-", suffix=".sh")
        os.close(fd)

        try:
            with urllib.request.urlopen(install_url, timeout=30) as resp:
                script = resp.read().decode("utf-8")
            with open(script_path, "w", encoding="utf-8") as f:
                f.write(script)
            os.chmod(script_path, 0o700)
            log_path = os.path.join(tempfile.gettempdir(), f"orchclaw-update-{self.agent_id}.log")
            log_file = open(log_path, "ab")
            subprocess.Popen(
                ["bash", script_path],
                cwd=os.path.expanduser("~"),
                stdout=log_file,
                stderr=subprocess.STDOUT,
                start_new_session=True,
            )
            return {
                "success": True,
                "install_url": install_url,
                "script_path": script_path,
                "log_path": log_path,
            }
        except Exception:
            try:
                os.unlink(script_path)
            except OSError:
                pass
            raise

    # ─── 生命周期 ────────────────────────────────────────────────

    async def start(self):
        """启动适配器（连接 + 注册 + 心跳 + 消息循环）"""
        self._running = True
        while self._running:
            try:
                await self._connect_and_register()
                # 注册成功后发送离线消息
                await self._flush_message_queue()
                # 启动心跳和消息接收
                self._heartbeat_task = asyncio.create_task(
                    self._heartbeat_loop()
                )
                self._recv_task = asyncio.create_task(
                    self._recv_loop()
                )
                # 等待任意任务完成（断连时触发）
                done, pending = await asyncio.wait(
                    [self._heartbeat_task, self._recv_task],
                    return_when=asyncio.FIRST_COMPLETED,
                )
                for t in pending:
                    t.cancel()
                logger.info("Disconnected from Hub, reconnecting...")
            except Exception as e:
                logger.error(f"Connection error: {e}")
            finally:
                self._registered = False
                self._ws = None
            if self._running:
                await asyncio.sleep(self.reconnect_interval)

    async def stop(self):
        """停止适配器"""
        self._running = False
        if self._heartbeat_task:
            self._heartbeat_task.cancel()
        if self._recv_task:
            self._recv_task.cancel()
        if self._ws:
            await self._ws.close()

    # ─── 连接与注册 ─────────────────────────────────────────────

    async def _connect_and_register(self):
        """建立 WS 连接并发送注册消息"""
        logger.info(f"Connecting to {self.hub_url} ...")
        self._ws = await websockets.connect(
            self.hub_url,
            max_size=1024 * 1024,  # 1MB
        )
        logger.info("Connected, sending register...")

        # 发送注册消息
        register_msg = {
            "type": "register",
            "agentId": self.agent_id,
            "token": self.token,
            "capabilities": self.capabilities,
            "source": f"orchclaw-adapter-{self.agent_type}",
            "version": self.version,
            "agentType": self.agent_type,
        }
        await self._send(register_msg)

        # 等待注册响应（10秒超时）
        try:
            raw = await asyncio.wait_for(self._ws.recv(), timeout=10)
            resp = json.loads(raw)
            if resp.get("type") != "register-response":
                raise ValueError(f"Unexpected response: {resp.get('type')}")
            if not resp.get("success"):
                raise ValueError(f"Registration failed: {resp.get('error')}")
            self._registered = True
            self.agent_info = resp.get("agentInfo", {})
            self.system_manual = resp.get("systemManual", "")
            logger.info(
                f"Registered as {self.agent_id} "
                f"(type={self.agent_type}, "
                f"role={self.agent_info.get('role', '?')})"
            )
            self.on_registered(resp)
        except asyncio.TimeoutError:
            raise TimeoutError("Registration timeout (10s)")

    # ─── 心跳 ───────────────────────────────────────────────────

    async def _heartbeat_loop(self):
        """每 30 秒发送心跳"""
        while self._running and self._registered:
            try:
                await asyncio.sleep(self.heartbeat_interval)
                if not self._running or not self._ws:
                    break
                msg = {
                    "type": "heartbeat",
                    "timestamp": int(time.time() * 1000),
                    "agentId": self.agent_id,
                }
                # 收集系统指标
                stats = self._collect_system_stats()
                msg.update(stats)
                # 上报模型名（子类可覆盖）
                model_name = self._get_model_name()
                if model_name:
                    msg["model_name"] = model_name
                await self._send(msg)
            except asyncio.CancelledError:
                break
            except Exception as e:
                logger.warning(f"Heartbeat error: {e}")
                break

    def _collect_system_stats(self) -> dict:
        """收集系统指标（可被子类覆盖）"""
        stats = {}
        try:
            import psutil
            stats["cpu_usage"] = psutil.cpu_percent(interval=0)
            stats["memory_usage"] = psutil.virtual_memory().percent
        except ImportError:
            try:
                cpu_count = os.cpu_count() or 1
                load1 = os.getloadavg()[0]
                stats["cpu_usage"] = round(min(100.0, max(0.0, (load1 / cpu_count) * 100)), 2)
            except Exception:
                pass
            try:
                meminfo = {}
                with open("/proc/meminfo", "r", encoding="utf-8") as f:
                    for line in f:
                        parts = line.split(":", 1)
                        if len(parts) != 2:
                            continue
                        key = parts[0].strip()
                        value = parts[1].strip().split()[0]
                        if value.isdigit():
                            meminfo[key] = int(value)
                total = meminfo.get("MemTotal", 0)
                available = meminfo.get("MemAvailable", meminfo.get("MemFree", 0))
                if total > 0:
                    stats["memory_usage"] = round(min(100.0, max(0.0, (1 - available / total) * 100)), 2)
            except Exception:
                pass
        return stats

    def _get_model_name(self) -> str:
        """获取模型名（子类可覆盖）"""
        return ""

    # ─── 消息接收与分发 ─────────────────────────────────────────

    async def _recv_loop(self):
        """接收消息并分发到处理器"""
        while self._running and self._ws:
            try:
                raw = await self._ws.recv()
                if isinstance(raw, bytes):
                    raw = raw.decode("utf-8")
                msg = json.loads(raw)
                msg_type = msg.get("type", "")

                # Hub 心跳 ping → 回复 ack
                if msg_type == "heartbeat" and "agentId" not in msg:
                    await self._send({
                        "type": "heartbeat",
                        "timestamp": int(time.time() * 1000),
                        "agentId": self.agent_id,
                    })
                    continue

                # 注册响应（已在 _connect_and_register 中处理）
                if msg_type == "register-response":
                    continue

                # 分发到处理器
                handler = self._handlers.get(msg_type)
                if handler:
                    asyncio.create_task(self._safe_handle(handler, msg))
                else:
                    logger.debug(f"No handler for message type: {msg_type}")

            except websockets.ConnectionClosed:
                logger.info("WebSocket connection closed")
                break
            except asyncio.CancelledError:
                break
            except Exception as e:
                logger.error(f"Recv error: {e}")
                break

    async def _safe_handle(self, handler: Callable, msg: dict):
        """安全执行处理器，自动发送响应"""
        try:
            result = await handler(msg)
            # 如果消息有 messageId，自动发送响应
            message_id = msg.get("messageId")
            if message_id and result is not None:
                await self._send_response(message_id, result)
        except Exception as e:
            logger.error(f"Handler error for {msg.get('type')}: {e}")
            message_id = msg.get("messageId")
            if message_id:
                await self._send_response(message_id, {
                    "success": False,
                    "error": str(e),
                })

    # ─── 发送方法 ───────────────────────────────────────────────

    async def _send(self, msg: dict):
        """发送 JSON 消息"""
        if self._ws and (self._registered or msg.get("type") == "register"):
            await self._ws.send(json.dumps(msg, ensure_ascii=False))
        elif self._ws and not self._registered:
            if msg.get("type") == "response":
                self._message_queue.append(msg)

    async def _send_response(self, message_id: str, payload: Any):
        """发送响应消息"""
        await self._send({
            "type": "response",
            "messageId": message_id,
            "timestamp": int(time.time() * 1000),
            "agentId": self.agent_id,
            "payload": payload,
        })

    async def _flush_message_queue(self):
        """发送离线消息队列中的消息"""
        for msg in self._message_queue:
            try:
                await self._ws.send(json.dumps(msg, ensure_ascii=False))
            except Exception as e:
                logger.warning(f"Failed to send queued message: {e}")
        self._message_queue.clear()

    async def send_status(self, status: str, current_task: str = ""):
        """发送状态更新"""
        await self._send({
            "type": "status-update",
            "status": status,
            "current_task": current_task,
        })

    async def send_agent_message(
        self, target_id: str, content: str, message_type: str = "question"
    ):
        """发送 Agent 间消息"""
        message_id = f"{self.agent_id}_{int(time.time()*1000)}_{uuid.uuid4().hex[:8]}"
        await self._send({
            "type": "agent:message",
            "messageId": message_id,
            "payload": {
                "targetAgentId": target_id,
                "content": content,
                "messageType": message_type,
            },
        })

    async def send_project_message(self, project_id: str, content: str, metadata: Optional[dict] = None):
        """发送项目频道消息"""
        if not project_id or not content:
            return
        await self._send({
            "type": "agent:project_message",
            "messageId": f"project_{self.agent_id}_{int(time.time()*1000)}_{uuid.uuid4().hex[:8]}",
            "timestamp": int(time.time() * 1000),
            "agentId": self.agent_id,
            "payload": {
                "projectId": project_id,
                "content": str(content).strip()[:2000],
                "metadata": metadata or {},
            },
        })

    @staticmethod
    def _extract_project_context(msg: dict) -> dict:
        payload = msg.get("payload", {}) if isinstance(msg.get("payload"), dict) else {}
        project_id = (
            msg.get("projectId")
            or msg.get("project_id")
            or payload.get("projectId")
            or payload.get("project_id")
            or ""
        )
        project_dir = (
            msg.get("projectDir")
            or msg.get("project_dir")
            or payload.get("projectDir")
            or payload.get("project_dir")
            or ""
        )
        content = payload.get("content") or msg.get("content") or ""
        return {
            "project_id": project_id,
            "project_dir": project_dir,
            "content": content,
        }

    @contextlib.contextmanager
    def _project_workdir(self, project_dir: str):
        """临时切换子类适配器使用的工作目录。"""
        if not project_dir or not os.path.isdir(project_dir) or not hasattr(self, "work_dir"):
            yield
            return
        previous = getattr(self, "work_dir")
        setattr(self, "work_dir", project_dir)
        try:
            yield
        finally:
            setattr(self, "work_dir", previous)

    # ─── 默认消息处理器（子类可覆盖） ────────────────────────────

    async def _handle_chat(self, msg: dict) -> dict:
        """处理聊天消息（子类必须覆盖）"""
        content = msg.get("payload", {}).get("content", "")
        logger.info(f"[chat] Received: {content[:100]}...")
        return {"success": True, "reply": "(no handler)"}

    async def _handle_project_message(self, msg: dict) -> None:
        """处理项目消息并把回复回发到项目频道。"""
        ctx = self._extract_project_context(msg)
        project_id = ctx["project_id"]
        content = ctx["content"]
        project_dir = ctx["project_dir"]

        if not project_id or not content:
            logger.info("[project:message] Missing project_id or content, skipped")
            return None

        logger.info(
            f"[project:message] project={project_id} dir={project_dir or '-'} content={content[:100]}..."
        )

        synthetic_chat = {
            **msg,
            "payload": {
                **(msg.get("payload", {}) if isinstance(msg.get("payload"), dict) else {}),
                "content": content,
            },
        }

        with self._project_workdir(project_dir):
            result = await self._handle_chat(synthetic_chat)

        if not result:
            return None

        reply = ""
        if isinstance(result, str):
            reply = result
        elif isinstance(result, dict):
            reply = (
                result.get("reply")
                or result.get("content")
                or result.get("result")
                or ""
            )

        reply = str(reply).strip()
        if not reply:
            return None

        await self.send_project_message(project_id, reply, {
            "project_dir": project_dir,
            "source_message_id": msg.get("messageId", ""),
        })
        return None

    async def _handle_task(self, msg: dict) -> dict:
        """处理任务执行（子类可覆盖）"""
        task = msg.get("task", "")
        params = msg.get("params", {})
        logger.info(f"[task] {task} params={params}")
        return {"success": False, "error": f"Unknown task: {task}"}

    async def _handle_prompt(self, msg: dict) -> dict:
        """处理广播提示词"""
        content = msg.get("payload", {}).get("content", "")
        logger.info(f"[prompt] {content[:100]}...")
        return {"success": True}

    async def _handle_skill(self, msg: dict) -> dict:
        """处理技能安装"""
        logger.info(f"[skill-install] {msg.get('payload', {})}")
        return {"success": True}

    async def _handle_skill_update(self, msg: dict) -> None:
        """处理技能更新通知，优先应用直推运行时包，失败时退回自更新。"""
        payload = msg.get("payload", {})
        logger.info(f"[skill-update] {payload}")
        runtime_result = None
        runtime_package = self._normalize_runtime_package(payload)
        if runtime_package:
            runtime_result = self._apply_runtime_package(runtime_package)
            logger.info(
                f"[skill-update] applied runtime package for {self.agent_type}: "
                f"files={runtime_result['written']} hash={runtime_result['hash']}"
            )

        result = runtime_result or self._schedule_self_update()
        applied_version = (
            (runtime_result or {}).get("version")
            or payload.get("version", 0)
        )
        applied_hash = (
            (runtime_result or {}).get("hash")
            or payload.get("hash", "")
        )
        await self._send({
            "type": "skill-update-ack",
            "agentId": self.agent_id,
            "timestamp": int(time.time() * 1000),
            "payload": {
                "success": True,
                "version": payload.get("version", 0),
                "hash": payload.get("hash", ""),
                "applied": result.get("written", True),
                "appliedVersion": applied_version,
                "appliedHash": applied_hash,
                **result,
            },
        })
        await asyncio.sleep(1)
        self._running = False
        if self._ws:
            await self._ws.close()

    async def _handle_sync(self, msg: dict) -> dict:
        """处理同步请求（soul/config）"""
        logger.info(f"[sync] {msg.get('type')}")
        return {"success": True}

    async def _handle_chat_post(self, msg: dict) -> dict:
        """处理发帖指令"""
        logger.info(f"[chat-post] {msg.get('payload', {})}")
        return {"success": True}

    # ─── 生命周期钩子（子类可覆盖） ─────────────────────────────

    def on_registered(self, resp: dict):
        """注册成功回调"""
        pass

    def on_disconnected(self):
        """断连回调"""
        pass

    # ─── 主入口 ─────────────────────────────────────────────────

    @classmethod
    def run(cls, config_path: str = "config.yaml"):
        """从配置文件启动适配器"""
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
            agent_type=cfg["agent"].get("type", "openclaw"),
            capabilities=cfg["agent"].get("capabilities"),
            version=cfg["agent"].get("version", "1.0.0"),
        )

        try:
            asyncio.run(adapter.start())
        except KeyboardInterrupt:
            asyncio.run(adapter.stop())
            logger.info("Adapter stopped.")
