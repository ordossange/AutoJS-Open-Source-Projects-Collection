#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""準備並發佈 PanPick GitHub Release 資產。"""

from __future__ import annotations

import argparse
import base64
import hashlib
import json
import mimetypes
import os
import shutil
import sys
import urllib.error
import urllib.parse
import urllib.request
from pathlib import Path

from cryptography.hazmat.primitives import hashes, serialization
from cryptography.hazmat.primitives.asymmetric import padding


ROOT = Path(__file__).resolve().parents[1]
DEFAULT_REPO = "see963852/Ban-Pick-Draft-Assistant"


def log(message: str) -> None:
    print("[release] " + message)


def fail(message: str) -> None:
    raise SystemExit("[release] 錯誤：" + message)


def read_json(path: Path) -> dict:
    try:
        return json.loads(path.read_text(encoding="utf-8-sig"))
    except Exception as exc:
        fail("讀取 JSON 失敗 {}: {}".format(path, exc))


def project_version() -> tuple[str, int]:
    data = read_json(ROOT / "project.json")
    version = str(data.get("versionName") or "").strip()
    version_code = int(data.get("versionCode") or 0)
    if not version:
        fail("project.json 缺少 versionName")
    return version, version_code


def find_apk(version: str, explicit: str | None) -> Path:
    if explicit:
        path = Path(explicit).expanduser()
        if not path.is_absolute():
            path = ROOT / path
        if not path.exists():
            fail("找不到 APK: " + str(path))
        return path
    candidates = sorted((ROOT / "build").glob("*{}*.apk".format(version)))
    if not candidates:
        candidates = sorted((ROOT / "build").glob("*.apk"), key=lambda p: p.stat().st_mtime, reverse=True)
    if not candidates:
        fail("build/ 內找不到 APK，請先打包或用 --apk 指定")
    apk = candidates[0]
    if version not in apk.name:
        log("警告：找不到檔名包含版本 {} 的 APK，改用最新檔案 {}".format(version, apk.name))
    return apk


def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as fh:
        for chunk in iter(lambda: fh.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def private_key_path() -> Path:
    value = os.environ.get("PRIVATE_KEY_PATH", "private.pem")
    path = Path(value).expanduser()
    if not path.is_absolute():
        path = ROOT / path
    if not path.exists():
        fail("找不到私鑰 {}，可用 PRIVATE_KEY_PATH 覆寫".format(path))
    return path


def sign_payload(payload: str, key_path: Path) -> str:
    try:
        key = serialization.load_pem_private_key(key_path.read_bytes(), password=None)
        signature = key.sign(payload.encode("utf-8"), padding.PKCS1v15(), hashes.SHA256())
        return base64.b64encode(signature).decode("ascii")
    except Exception as exc:
        fail("簽名失敗: " + str(exc))


def release_url(repo: str, tag: str, asset_name: str) -> str:
    return "https://github.com/{}/releases/download/{}/{}".format(repo, tag, urllib.parse.quote(asset_name))


def prepare_assets(args: argparse.Namespace) -> tuple[dict, Path, Path, Path, str]:
    version, version_code = project_version()
    tag = "v" + version
    repo = args.repo
    apk_source = find_apk(version, args.apk)
    out_dir = ROOT / "dist" / "release" / tag
    out_dir.mkdir(parents=True, exist_ok=True)

    apk_name = "app-v{}.apk".format(version)
    sig_name = apk_name + ".sig"
    manifest_name = "manifest.json"
    apk_out = out_dir / apk_name
    sig_out = out_dir / sig_name
    manifest_out = out_dir / manifest_name
    shutil.copy2(apk_source, apk_out)

    digest = sha256_file(apk_out)
    payload = "sha256:" + digest
    signature = sign_payload(payload, private_key_path())
    sig_out.write_text(signature, encoding="utf-8")

    manifest = {
        "version": version,
        "versionCode": version_code,
        "apkUrl": release_url(repo, tag, apk_name),
        "sigUrl": release_url(repo, tag, sig_name),
        "apkHash": payload,
        "apkSize": apk_out.stat().st_size,
        "minVersion": args.min_version,
    }
    manifest_out.write_text(json.dumps(manifest, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    log("已準備 Release 資產：" + str(out_dir))
    log("APK: {} ({} bytes)".format(apk_out.name, manifest["apkSize"]))
    log("SHA256: " + payload)
    return manifest, apk_out, sig_out, manifest_out, tag


def github_request(method: str, url: str, token: str, data: bytes | None = None, content_type: str = "application/json") -> dict:
    headers = {
        "Accept": "application/vnd.github+json",
        "Authorization": "Bearer " + token,
        "User-Agent": "PanPick-Release-Script",
        "X-GitHub-Api-Version": "2022-11-28",
    }
    if data is not None:
        headers["Content-Type"] = content_type
    req = urllib.request.Request(url, data=data, headers=headers, method=method)
    try:
        with urllib.request.urlopen(req, timeout=30) as res:
            body = res.read()
            return json.loads(body.decode("utf-8")) if body else {}
    except urllib.error.HTTPError as exc:
        detail = exc.read().decode("utf-8", "replace")
        raise RuntimeError("GitHub API {} {} 失敗: {}".format(method, url, detail))


def get_release_by_tag(repo: str, tag: str, token: str) -> dict | None:
    url = "https://api.github.com/repos/{}/releases/tags/{}".format(repo, tag)
    try:
        return github_request("GET", url, token)
    except RuntimeError as exc:
        if "Not Found" in str(exc) or '"status":"404"' in str(exc):
            return None
        raise


def create_or_get_release(repo: str, tag: str, token: str, draft: bool, prerelease: bool) -> dict:
    existing = get_release_by_tag(repo, tag, token)
    if existing:
        log("Release 已存在：" + tag)
        return existing
    payload = {
        "tag_name": tag,
        "name": tag,
        "body": "PanPick 自動發佈 " + tag,
        "draft": draft,
        "prerelease": prerelease,
    }
    url = "https://api.github.com/repos/{}/releases".format(repo)
    release = github_request("POST", url, token, json.dumps(payload).encode("utf-8"))
    log("已建立 Release：" + tag)
    return release


def delete_existing_asset(release: dict, asset_name: str, token: str) -> None:
    for asset in release.get("assets", []):
        if asset.get("name") == asset_name:
            github_request("DELETE", asset["url"], token)
            log("已刪除既有資產：" + asset_name)


def upload_asset(release: dict, path: Path, token: str) -> None:
    upload_url = release["upload_url"].split("{", 1)[0]
    url = upload_url + "?name=" + urllib.parse.quote(path.name)
    content_type = mimetypes.guess_type(path.name)[0] or "application/octet-stream"
    delete_existing_asset(release, path.name, token)
    github_request("POST", url, token, path.read_bytes(), content_type)
    log("已上傳資產：" + path.name)


def publish(args: argparse.Namespace, assets: tuple[dict, Path, Path, Path, str]) -> None:
    token = os.environ.get("GITHUB_TOKEN")
    if not token:
        fail("未設定 GITHUB_TOKEN；資產已可用 --prepare-only 先產生，或設定 token 後重跑")
    manifest, apk, sig, manifest_path, tag = assets
    release = create_or_get_release(args.repo, tag, token, args.draft, args.prerelease)
    for path in [manifest_path, apk, sig]:
        upload_asset(release, path, token)
    log("Release 發佈完成：https://github.com/{}/releases/tag/{}".format(args.repo, tag))


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(description="準備並發佈 PanPick GitHub Release")
    parser.add_argument("--repo", default=DEFAULT_REPO, help="GitHub repo，預設 " + DEFAULT_REPO)
    parser.add_argument("--apk", help="指定 APK 路徑；未指定時自動尋找 build/*version*.apk")
    parser.add_argument("--min-version", default="1.0.0", help="manifest minVersion，預設 1.0.0")
    parser.add_argument("--prepare-only", action="store_true", help="只產生 manifest/signature，不上傳 GitHub")
    parser.add_argument("--draft", action="store_true", help="建立 draft release")
    parser.add_argument("--prerelease", action="store_true", help="標記為 prerelease")
    return parser.parse_args()


def main() -> None:
    args = parse_args()
    try:
        assets = prepare_assets(args)
        if args.prepare_only:
            log("已完成 prepare-only；未上傳 GitHub")
        else:
            publish(args, assets)
    except SystemExit:
        raise
    except Exception as exc:
        fail(str(exc))


if __name__ == "__main__":
    main()
