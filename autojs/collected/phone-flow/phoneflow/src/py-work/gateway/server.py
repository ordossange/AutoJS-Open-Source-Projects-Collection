# -*- coding: utf-8 -*-
"""
PhoneFlow 开源网关 — WebSocket 中继服务
职责：同时接受 管理端(PhoneFlow) + 设备端(AutoJS) 两类 WS 连接，
      管理端 command 路由到对应设备，设备 log 转发给管理端。
协议：参考 AutoX websocket_protocol.md（hello/ping/command/log）
"""
import asyncio, json, os, sys
import websockets
from pathlib import Path

_PYW = Path(__file__).resolve().parent.parent  # = src/py-work/
_SRC = _PYW.parent                              # = src/
for _p in [str(_PYW), str(_SRC)]:
    if _p not in sys.path:
        sys.path.insert(0, _p)
from config import settings

GATEWAY_HOST = os.environ.get("PHONEFLOW_GATEWAY_HOST", "0.0.0.0")
GATEWAY_PORT = int(os.environ.get("PHONEFLOW_GATEWAY_PORT", "8889"))


def _path_token(path: str) -> str:
    """从连接路径解析 token：/?token=xxx"""
    if "token=" in path:
        return path.split("token=", 1)[1].split("&")[0]
    return ""


def _path_param(path: str, key: str) -> str:
    """从连接路径解析 query 参数：/?name=xxx&token=yyy"""
    if "?" in path:
        q = path.split("?", 1)[1]
        for pair in q.split("&"):
            if "=" in pair:
                k, _, v = pair.partition("=")
                if k == key:
                    return v
    return ""


def _register_device(did):
    """设备首次连接(hello)时注册到 device_info: 无则新增online, 有则跳过。
    上下线状态由 device monitor 从 device_logs 判断, 这里只做首次注册。"""
    if not did:
        return
    import sqlite3
    db = os.environ.get("PHONEFLOW_DB_PATH") or str(Path(__file__).resolve().parent.parent / "data" / "phoneflow.db")
    try:
        conn = sqlite3.connect(db)
        row = conn.execute("SELECT 1 FROM device_info WHERE device_id=?", (did,)).fetchone()
        if not row:
            conn.execute(
                "INSERT INTO device_info(id,state,device_id,updated_at) VALUES(?,?,?,datetime('now','localtime'))",
                (did, "online", did))
            conn.commit()
            print(f"[gateway] 设备首次注册: {did}")
        conn.close()
    except Exception as e:
        print(f"[gateway] 设备注册失败 {did}: {e}")


class Gateway:
    def __init__(self, token: str = ""):
        self.token = token or settings.WS_TOKEN
        self.devices = {}   # device_id -> websocket（设备端 AutoJS）
        self.admins = []    # websocket 列表（管理端 PhoneFlow）

    # ── 连接管理 ──
    def _cleanup(self, websocket):
        for did, ws in list(self.devices.items()):
            if ws is websocket:
                del self.devices[did]
                print(f"[gateway] device offline: {did}")
        self.admins = [a for a in self.admins if a is not websocket]

    async def _send(self, websocket, obj):
        try:
            await websocket.send(json.dumps(obj, ensure_ascii=False))
            return True
        except Exception as e:
            print(f"[gateway] 发送失败 {websocket.remote_address}: {str(e)[:60]}")
            return False

    async def _send_log_to_admins(self, log_msg):
        print(f"[gateway] 转发设备日志给 {len(self.admins)} 个 admin: {str(log_msg)[:100]}")
        for a in list(self.admins):
            ok = await self._send(a, log_msg)
            print(f"[gateway]    -> admin {a.remote_address} send={'ok' if ok else 'FAIL'}")

    # ── 设备端循环：收 log / device_change，转发管理端 ──
    async def _device_loop(self, websocket, did):
        try:
            async for raw in websocket:
                try:
                    msg = json.loads(raw)
                except Exception:
                    continue
                mtype = msg.get("type")
                print(f"[gateway] 设备[{did}] 消息 type={mtype}: {str(msg)[:80]}")
                if mtype == "ping":
                    # 回 pong + 补 device 字段后转发给 WS Watch(保活检测依赖 ping 日志)
                    await websocket.send(json.dumps({"type": "pong", "data": msg.get("data")}))
                    if not isinstance(msg.get("data"), dict):
                        msg["data"] = {}
                    msg["data"]["device"] = {"device_id": did, "name": did}
                    await self._send_log_to_admins(msg)
                elif mtype == "log":
                    # 补 device 字段(对齐旧网关格式: msg.data.device.{device_id,name})
                    # 设备标识统一用名称 did
                    if not isinstance(msg.get("data"), dict):
                        msg["data"] = {}
                    if "device" not in msg["data"]:
                        msg["data"]["device"] = {"device_id": did, "name": did}
                    await self._send_log_to_admins(msg)
                elif mtype == "device_change":
                    await self._send_log_to_admins(msg)
                elif mtype == "close":
                    break
        except Exception:
            pass
        finally:
            self._cleanup(websocket)

    # ── 管理端循环：收 command，路由到设备 ──
    async def _admin_loop(self, websocket):
        try:
            async for raw in websocket:
                try:
                    msg = json.loads(raw)
                except Exception:
                    continue
                mtype = msg.get("type")
                if mtype == "ping":
                    await websocket.send(json.dumps({"type": "pong", "data": msg.get("data")}))
                elif mtype == "command":
                    await self._route_command(msg)
                elif mtype == "close":
                    break
        except Exception:
            pass
        finally:
            self._cleanup(websocket)

    # ── command 路由（B2 细化）──
    async def _route_command(self, msg):
        data = msg.get("data", {}) or {}
        cmd = data.get("command")
        did = str(data.get("device") or data.get("devices") or "")
        if not did:
            return
        # 单设备 command：发到该设备
        ws = self.devices.get(did)
        if ws:
            await self._send(ws, msg)

    # ── 主 handler：按 token 区分 admin/device（对齐旧网关逻辑，不依赖首消息）──
    # 旧网关: 握手时 params.token === FIXED_ADMIN_TOKEN → admin; 无 token(或带name) → device
    async def handler(self, websocket):
        tok = _path_token(websocket.request.path)
        try:
            if tok and tok == self.token:
                # 带合法 token → 管理端 admin
                self.admins.append(websocket)
                print(f"[gateway] admin online: {websocket.remote_address}")
                await self._admin_loop(websocket)
            else:
                # 无 token / token 不匹配 → 设备端 device
                # 设备名优先从 URL query name 取(旧网关逻辑 params.name || ip)
                did = _path_param(websocket.request.path, "name") or "dev_" + str(websocket.remote_address)
                await self._device_hello(websocket, did)
        except Exception as e:
            print(f"[gateway] handler err: {e}")
        finally:
            self._cleanup(websocket)

    # 设备端: did 由 handler 从 URL name 定(旧网关 params.name||ip), 这里收首消息并回 hello
    async def _device_hello(self, websocket, did):
        try:
            first = await asyncio.wait_for(websocket.recv(), timeout=15)
            msg = json.loads(first)
            if msg.get("type") == "hello":
                data = msg.get("data", {}) or {}
                # 若 URL 没带 name，回退 hello 里的 deviceName
                if did.startswith("dev_") or did == "":
                    hn = str(data.get("deviceName") or data.get("deviceId") or "")
                    if hn:
                        did = hn
            self.devices[did] = websocket
            print(f"[gateway] device online: {did}")
            # 设备首次注册到 device_info(无则新增online, 有则跳过)
            _register_device(did)
            await self._send(websocket, {"type": "hello", "data": "ok",
                                         "versionCode": 11090, "versionName": "1.1.9"})
            await self._device_loop(websocket, did)
        except asyncio.TimeoutError:
            print(f"[gateway] device no hello, close")
            await websocket.close(code=4008, reason="no hello")
        except Exception as e:
            print(f"[gateway] device hello err: {e}")


async def run_gateway(gateway: Gateway):
    async with websockets.serve(gateway.handler, GATEWAY_HOST, GATEWAY_PORT,
                                max_size=32 * 1024 * 1024):
        print(f"[gateway] listening on ws://{GATEWAY_HOST}:{GATEWAY_PORT}")
        await asyncio.Future()


def main():
    gateway = Gateway()
    try:
        asyncio.run(run_gateway(gateway))
    except KeyboardInterrupt:
        print("[gateway] stopped")


if __name__ == "__main__":
    main()
