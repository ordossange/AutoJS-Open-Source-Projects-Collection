#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""验证码守望 —— 参考实现（从已实测版本抽取并泛化）。

职责：挂住邮箱（默认 QQ 垃圾箱），等注册脚本把"要收码的邮箱"写进握手文件，
来信立刻提取验证码、写回握手文件、删除该邮件；整轮 180 秒取不到才算超时。

握手文件（协议见 docs/01-流程框架.md）：
    <OTP_DIR>/otp_want.txt          发起端写：`邮箱|runid`
    <OTP_DIR>/grok_otp_<runid>.txt  守望写：验证码本体

状态行（stdout，实测已接入发起端状态条）：
    等待接收验证码 → 提取验证码: <邮箱> (runid=…) → 提取成功: <码> → 写入验证码: <码>
    → CODE_WRITTEN <码> -> <路径> ；失败分支：超时未收到: <邮箱>

用法：
    OTP_DIR=/path/to/log QQ_USER=you@qq.com QQ_SECRET=~/.config/himalaya/qq.secret \
        python3 otp_watch_reference.py
    python3 otp_watch_reference.py --selftest      # 离线自测（不发网络请求）

设计要点（为什么这样写，见 docs/01、docs/02）：
    - 只看 Junk：验证码只进垃圾箱，不看 INBOX。
    - 登录后重新读 capability：QQ 这时才广告 IDLE。
    - 有目标时"1 秒推送窗口 + 主动重扫"两路并行；QQ 经常不推送，不能空挂。
    - 无目标时挂 5 秒，用来尽快发现 otp_want.txt 换了新邮箱。
    - 匹配必须"收件人 == 当前邮箱"才算（防止上一轮旧码串进来）。
    - 取到后先写文件、再删邮件；删除失败不影响已写入的码。
    - otp_want.txt 一旦换成别的邮箱，立刻放弃旧目标（不空耗 180 秒）。
"""
import email
import imaplib
import os
import re
import sys
import time
from email.header import decode_header

# ---------- 配置（环境变量可覆盖） ----------
def _default_otp_dir():
    """默认握手目录：取第一个真实存在的候选（部署目录常被挪位置）。

    仓库默认 /storage/emulated/0/Auto js6/...；实测有部署把它挪到
    /storage/emulated/0/Auto.js/Auto js6/...（AutoJs6 的脚本目录下）。
    """
    for base in ("/storage/emulated/0/Auto.js/Auto js6/域名邮箱注册",
                 "/storage/emulated/0/Auto js6/域名邮箱注册"):
        if os.path.isdir(base):
            return os.path.join(base, "log")
    return "/storage/emulated/0/Auto.js/Auto js6/域名邮箱注册/log"


OTP_DIR = os.environ.get("OTP_DIR") or _default_otp_dir()
WANT = os.path.join(OTP_DIR, "otp_want.txt")
IMAP_HOST = os.environ.get("QQ_IMAP_HOST", "imap.qq.com")
IMAP_PORT = int(os.environ.get("QQ_IMAP_PORT", "993"))
MAILBOX = os.environ.get("OTP_MAILBOX", "Junk")          # 只看垃圾箱
SECRET = os.environ.get("QQ_SECRET", os.path.expanduser("~/.config/himalaya/qq.secret"))
# 验证码形态：QQ 转发的是纯数字 NNN-NNN；部分来源是字母数字混合，改成
#   r"\b([A-Z0-9]{3}-[A-Z0-9]{3})\b"  即可
CODE_RE = os.environ.get("OTP_CODE_RE", r"(\d{3}-\d{3})")

SCAN = 10          # 主动扫最近 N 封
PUSH_WAIT = 1      # "有目标"时每次挂 IDLE 的秒数（1 秒推窗口）
IDLE_WAIT = 5      # "无目标"时的挂起秒数（只为尽快发现新目标）
ROUND_TIMEOUT = 180  # 单轮取码上限（秒）


def header_text(value):
    out = ""
    for text, charset in decode_header(value or ""):
        out += text.decode(charset or "utf-8", errors="replace") if isinstance(text, bytes) else text
    return out


def connect():
    password = open(SECRET, encoding="utf-8").read().strip()
    user = os.environ.get("QQ_USER", "").strip()
    if not user:
        raise SystemExit("请设置 QQ_USER 环境变量（收码用的邮箱地址）")
    client = imaplib.IMAP4_SSL(IMAP_HOST, IMAP_PORT, timeout=30)
    client.login(user, password)
    client.capability()  # QQ 在登录之后才把 IDLE 放进能力列表
    return client


def supports_idle(client):
    return b"IDLE" in client.capabilities or "IDLE" in client.capabilities


def open_junk(client):
    """关掉再打开垃圾箱（QQ 只认这种刷新），返回邮件总数；失败返回 None。"""
    try:
        client.close()
    except imaplib.IMAP4.error:
        pass
    try:
        typ, data = client.select(MAILBOX)
    except imaplib.IMAP4.error:
        return None
    if typ != "OK":
        return None
    try:
        return int(data[0])
    except (TypeError, ValueError, IndexError):
        return 0


def ensure_junk(client):
    """垃圾箱没打开就打开，已打开就不动。返回是否可用。"""
    if client.state == "SELECTED":
        return True
    return open_junk(client) is not None


def code_from_header(raw, target):
    """从信头里判归属 + 提码：收件人（To 或 Delivered-To）必须等于当前邮箱。"""
    parsed = email.message_from_bytes(raw)
    blob = (header_text(parsed.get("To")) + " " + header_text(parsed.get("Delivered-To"))).lower()
    if target.lower() not in blob:
        return None
    match = re.search(CODE_RE, header_text(parsed.get("Subject")))
    return match.group(1) if match else None


def find_code(client, target):
    """重开垃圾箱，扫最新几封（新→旧）。返回 (码, UID)。推送失败时的主动退路。"""
    total = open_junk(client)
    if not total or total <= 0:
        return None, None
    lo = max(1, total - SCAN + 1)
    try:
        typ, data = client.fetch("%d:%d" % (lo, total),
                                 "(UID BODY.PEEK[HEADER.FIELDS (SUBJECT TO DELIVERED-TO)])")
    except imaplib.IMAP4.error:
        return None, None
    if typ != "OK" or not data:
        return None, None
    items = [x for x in data if isinstance(x, tuple)]
    for meta, raw in reversed(items):
        uid = None
        try:
            found = re.search(br"UID (\d+)", meta)
            uid = found.group(1).decode("ascii") if found else None
        except (AttributeError, IndexError):
            uid = None
        code = code_from_header(raw, target)
        if code:
            return code, uid
    return None, None


def fetch_uid(client, uid, target):
    """按 UID 读一封。对上当前邮箱就返回码，否则 None（IDLE 推送后的精确路径）。"""
    try:
        typ, data = client.uid("FETCH", uid, "(BODY.PEEK[HEADER.FIELDS (SUBJECT TO DELIVERED-TO)])")
    except imaplib.IMAP4.error:
        return None
    if typ != "OK" or not data:
        return None
    for item in data:
        if isinstance(item, tuple) and len(item) >= 2:
            code = code_from_header(item[1], target)
            if code:
                return code
    return None


def delete_uid(client, uid):
    """按 UID 删信（防重复匹配）。删不了不影响已写入的码。"""
    if not uid:
        return
    try:
        client.uid("STORE", uid, "+FLAGS", "\\Deleted")
        client.expunge()
        print("已删除验证码邮件", flush=True)
    except imaplib.IMAP4.error as exc:
        print("删除失败(不影响取码): %s" % exc, flush=True)


def new_uids(client, seen):
    """垃圾箱里还没看过的 UID（配合 IDLE 的 EXISTS 推送用）。"""
    try:
        typ, data = client.uid("SEARCH", "ALL")
    except imaplib.IMAP4.error:
        return []
    if typ != "OK" or not data or not data[0]:
        return []
    fresh = []
    for uid in data[0].decode("ascii", "replace").split():
        if uid not in seen:
            seen.add(uid)
            fresh.append(uid)
    return fresh


def wait_push(client, seconds):
    """挂住垃圾箱等新信。返回 exists / timeout / noop / denied / error。"""
    if not supports_idle(client):
        time.sleep(seconds)
        try:
            client.noop()
        except imaplib.IMAP4.error:
            return "error"
        return "noop"
    got = "timeout"
    try:
        with client.idle(duration=seconds) as idler:
            for typ, data in idler:
                if typ == "EXISTS":
                    got = "exists"
                    break
                if typ == "RECENT" and data not in (None, b"0", "0"):
                    got = "exists"
                    break
    except (imaplib.IMAP4.abort, OSError, TimeoutError):
        return "error"
    except imaplib.IMAP4.error:
        return "denied"
    return got


# ---------- 握手文件 ----------
def read_want():
    try:
        content = open(WANT, encoding="utf-8").read().strip()
    except OSError:
        return ""
    return content if "|" in content else ""


def target_of(content):
    if not content or "|" not in content:
        return ""
    return content.split("|", 1)[0].strip()


def changed(target):
    """otp_want.txt 换成了别的邮箱 -> 旧目标作废。"""
    return target_of(read_want()) not in ("", target)


def already_written(out):
    try:
        return bool(open(out, encoding="utf-8").read().strip())
    except OSError:
        return False


def write_code(out, code):
    """原子写：先写临时文件再 rename，避免发起端读到半个码。"""
    tmp = out + ".tmp"
    with open(tmp, "w", encoding="utf-8") as f:
        f.write(code)
    os.replace(tmp, out)


# ---------- 取码主循环（单轮） ----------
def take_code(client, target, seen, deadline):
    """先等 1 秒推送；没有就重开垃圾箱主动查。返回 (码, UID)。"""
    tries = 0
    while time.time() < deadline:
        if changed(target):
            print("目标已更换, 放弃: %s" % target, flush=True)
            return None, None
        tries += 1
        t_try = time.time()
        if not ensure_junk(client):
            raise imaplib.IMAP4.abort("junk not open")
        event = wait_push(client, min(PUSH_WAIT, max(0.2, deadline - time.time())))
        if event == "error":
            raise imaplib.IMAP4.abort("idle/noop failed")
        if event == "exists":
            fresh = new_uids(client, seen)
            for one in fresh:
                code = fetch_uid(client, one, target)
                if code:
                    print("  第%d次 %.1fs 推送命中" % (tries, time.time() - t_try), flush=True)
                    return code, one
        code, uid = find_code(client, target)
        if uid:
            seen.add(uid)
        print("  第%d次 %.1fs %s" % (tries, time.time() - t_try, "命中" if code else "无"), flush=True)
        if code:
            return code, uid
    return None, None


def main():
    print("守望启动, 挂住 %s 等验证码..." % MAILBOX, flush=True)
    print("等待接收验证码", flush=True)
    client = connect()
    print("IDLE %s" % ("可用" if supports_idle(client) else "不可用, 改短轮询"), flush=True)
    open_junk(client)
    seen_key = ""
    seen = set()
    try:
        while True:
            content = read_want()
            if not content or content == seen_key:
                # 空闲：挂 5 秒，只为尽快发现 otp_want.txt 换了目标
                try:
                    if ensure_junk(client):
                        event = wait_push(client, IDLE_WAIT)
                        if event == "exists":
                            new_uids(client, seen)
                    else:
                        time.sleep(1)
                except imaplib.IMAP4.abort:
                    client = connect()
                    open_junk(client)
                continue
            seen_key = content
            target, runid = [x.strip() for x in content.split("|", 1)]
            out = os.path.join(OTP_DIR, "grok_otp_" + runid + ".txt")
            if already_written(out):
                print("已写入, 不再提取: %s" % target, flush=True)
                print("等待接收验证码", flush=True)
                continue
            print("提取验证码: %s (runid=%s)" % (target, runid), flush=True)
            t_start = time.time()
            deadline = time.time() + ROUND_TIMEOUT
            code = uid = None
            try:
                code, uid = take_code(client, target, seen, deadline)
            except imaplib.IMAP4.abort:
                client = connect()  # 连接坏了：重连后补查一次
            if changed(target):
                continue
            if not code:
                t_try = time.time()
                try:
                    code, uid = find_code(client, target)
                    print("  断线补查 %.1fs %s" % (time.time() - t_try, "命中" if code else "无"), flush=True)
                except imaplib.IMAP4.abort:
                    client = connect()
            if changed(target):
                continue
            print("  总耗时 %.0fs" % (time.time() - t_start), flush=True)
            if not code:
                print("超时未收到: %s" % target, flush=True)
                print("等待接收验证码", flush=True)
                continue
            print("提取成功: %s" % code, flush=True)
            write_code(out, code)
            print("写入验证码: %s" % code, flush=True)
            print("CODE_WRITTEN %s -> %s" % (code, out), flush=True)
            delete_uid(client, uid)
            if client.state != "SELECTED":
                open_junk(client)
            print("等待接收验证码", flush=True)
    finally:
        try:
            client.logout()
        except (imaplib.IMAP4.error, OSError):
            pass
    return 0


# ---------- 离线自测（不出网）：验证解析与握手判定逻辑 ----------
def selftest():
    failures = []

    def check(name, cond):
        print("  %s %s" % ("✓" if cond else "✗", name))
        if not cond:
            failures.append(name)

    raw_ok = (b"Delivered-To: abc.def@sub.example.com\r\n"
              b"To: abc.def@sub.example.com\r\n"
              b"Subject: =?utf-8?B?5oKo55qE6aqM6K+B56CBIDEyMy00NTY=?=\r\n\r\n")
    raw_other = (b"Delivered-To: someone@else.com\r\n"
                 b"To: someone@else.com\r\n"
                 b"Subject: your code is 999-999\r\n\r\n")
    raw_no_to = b"Subject: your code is 999-999\r\n\r\n"

    check("归属匹配：收件人一致才提码", code_from_header(raw_ok, "abc.def@sub.example.com") == "123-456")
    check("防串轮：收件人不一致返回 None", code_from_header(raw_other, "abc.def@sub.example.com") is None)
    check("无收件人信头不放行", code_from_header(raw_no_to, "abc.def@sub.example.com") is None)
    check("目标解析：邮箱|runid", target_of("a@b.c|1790000000000") == "a@b.c")

    import tempfile
    global WANT, OTP_DIR
    with tempfile.TemporaryDirectory() as td:
        WANT = os.path.join(td, "otp_want.txt")
        OTP_DIR = td
        open(WANT, "w").write("a@b.c|111")
        check("changed：同目标不算换", changed("a@b.c") is False)
        open(WANT, "w").write("x@y.z|222")
        check("changed：换目标即作废", changed("a@b.c") is True)
        out = os.path.join(td, "grok_otp_111.txt")
        check("already_written：文件不存在为 False", already_written(out) is False)
        write_code(out, "123-456")
        check("write_code：原子写入可读回", open(out).read() == "123-456")
        check("already_written：已有码为 True", already_written(out) is True)

    print()
    if failures:
        print("自测失败 %d 项" % len(failures))
        return 1
    print("自测全部通过")
    return 0


if __name__ == "__main__":
    if "--selftest" in sys.argv:
        raise SystemExit(selftest())
    raise SystemExit(main())
