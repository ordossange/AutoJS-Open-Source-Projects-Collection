#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""模擬 App 端熱更新驗證流程。"""

from __future__ import annotations

import argparse
import base64
import hashlib
import json
import tempfile
import urllib.request
from pathlib import Path

from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import padding


ROOT = Path(__file__).resolve().parents[1]


def log(message: str) -> None:
    print("[verify] " + message)


def fail(message: str) -> None:
    raise SystemExit("[verify] 錯誤：" + message)


def read_bytes(source: str) -> bytes:
    if source.startswith("http://") or source.startswith("https://"):
        with urllib.request.urlopen(source, timeout=30) as res:
            return res.read()
    path = Path(source)
    if not path.is_absolute():
        path = ROOT / path
    if not path.exists():
        fail("找不到檔案：" + str(path))
    return path.read_bytes()


def read_text(source: str) -> str:
    return read_bytes(source).decode("utf-8-sig")


def sha256_bytes(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def normalize_hash(value: str) -> str:
    return str(value or "").replace("sha256:", "").lower()


def load_public_key(path: str) -> object:
    key_path = Path(path)
    if not key_path.is_absolute():
        key_path = ROOT / key_path
    if not key_path.exists():
        fail("找不到公鑰：" + str(key_path))
    return serialization.load_pem_public_key(key_path.read_bytes())


def verify_signature(public_key: object, payload: str, signature_text: str) -> bool:
    try:
        public_key.verify(
            base64.b64decode(signature_text.strip()),
            payload.encode("utf-8"),
            padding.PKCS1v15(),
            hashes.SHA256(),
        )
        return True
    except Exception:
        return False


def resolve_relative(base_manifest: str, maybe_url: str) -> str:
    base = Path(base_manifest)
    if not base_manifest.startswith("http://") and not base_manifest.startswith("https://"):
        if not base.is_absolute():
            base = ROOT / base
        parsed_name = urllib.request.urlparse(maybe_url).path.rsplit("/", 1)[-1]
        if parsed_name:
            sibling = base.parent / parsed_name
            if sibling.exists():
                return str(sibling.resolve())
    if maybe_url.startswith("http://") or maybe_url.startswith("https://"):
        return maybe_url
    if base_manifest.startswith("http://") or base_manifest.startswith("https://"):
        return urllib.request.urljoin(base_manifest, maybe_url)
    return str((base.parent / maybe_url).resolve())


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(description="驗證 PanPick 熱更新資產")
    parser.add_argument("--manifest", required=True, help="manifest.json 路徑或 URL")
    parser.add_argument("--public-key", default="public.pem", help="公鑰路徑，預設 public.pem")
    parser.add_argument("--apk", help="覆寫 APK 路徑或 URL")
    parser.add_argument("--sig", help="覆寫簽名檔路徑或 URL")
    return parser.parse_args()


def main() -> None:
    args = parse_args()
    manifest = json.loads(read_text(args.manifest))
    apk_source = args.apk or manifest.get("apkUrl")
    sig_source = args.sig or manifest.get("sigUrl") or (str(apk_source) + ".sig")
    if not apk_source:
        fail("manifest 缺少 apkUrl")
    if not manifest.get("apkHash"):
        fail("manifest 缺少 apkHash")

    apk_source = resolve_relative(args.manifest, str(apk_source))
    sig_source = resolve_relative(args.manifest, str(sig_source))
    apk_bytes = read_bytes(apk_source)
    actual = sha256_bytes(apk_bytes)
    expected = normalize_hash(manifest["apkHash"])
    if actual != expected:
        fail("APK Hash 不一致，expected={} actual={}".format(expected, actual))
    log("Hash 驗證通過：sha256:" + actual)

    signature_text = read_text(sig_source).strip()
    public_key = load_public_key(args.public_key)
    payload = "sha256:" + actual
    if not verify_signature(public_key, payload, signature_text):
        fail("簽名驗證失敗：" + payload)
    log("簽名驗證通過：" + payload)
    log("版本：{} / versionCode {}".format(manifest.get("version"), manifest.get("versionCode")))
    log("APK 大小：{} bytes".format(len(apk_bytes)))


if __name__ == "__main__":
    main()
