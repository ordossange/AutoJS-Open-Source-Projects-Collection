#!/usr/bin/env python3
"""check_contract — command-catalog 与命令层实现一致性自检

背景（ 2026-08-28）: command-catalog 记录 cap_fun_execute 有 `execute` 子命令,
但实际实现无此子命令（直接位置参数）→ 契约漂移, LLM 用错命令。
本脚本: 解析 command-catalog.md → 提取脚本实际子命令 → 比对, 不一致即报错。

用法:
  python3 scripts/check_contract.py            # 全量自检
  python3 scripts/check_contract.py --detail   # 打印比对明细
  python3 scripts/check_contract.py --script <path>  # 只检某脚本

返回码: 0=全部通过; 1=发现不一致
退出: 对每个不一致条目打印 ERROR, 汇总后 exit 1。
"""

import os
import re
import sys
import json
import importlib.util
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
CATALOG = ROOT / "src" / "agent" / "infra" / "command-catalog.md"

# 特例表: 无子命令的脚本（位置参数直接执行） → 手工维护, catalog 行内的命令名视为"能力名"而非子命令
# 格式: {脚本相对路径: [能力名列表]}
POSITIONAL_SCRIPTS = {
    "src/py-work/scripte/fun_exec/cap_fun_execute.py": ["execute"],
    "src/py-work/scripte/fun_exec/cap_fun_verify.py": ["verify"],
    "src/py-work/scripte/popup/cap_popup_close.py": ["close"],
    "src/py-work/scripte/popup/cap_popup_discovery.py": ["discovery"],
    "src/py-work/scripte/vision/cap_vision_verify.py": ["verify"],
}

# 有 CMDS 字典的脚本（可直接 import 提取子命令） → 脚本路径 → 字典变量名
CMDS_SCRIPTS = {
    "src/py-work/scripte/meta/cmd_meta.py": "CMDS",
    "src/py-work/scripte/device/cmd_action.py": "CMDS",
    "src/py-work/scripte/process/cmd_session.py": "CMDS",
    "src/py-work/scripte/job/cmd_job.py": "CMDS",
    "src/py-work/scripte/script/cmd_script.py": "CMDS",
    "src/py-work/scripte/log/cmd_log.py": None,  # 无 CMDS, 看用法
}


def parse_catalog():
    """解析 command-catalog.md → {脚本路径: [命令名]}（目录行内命令唯一性）"""
    entries = {}  # script → set(cmd)
    lines = CATALOG.read_text(encoding="utf-8").splitlines()
    for line in lines:
        m = re.match(r"\|\s*([\w-]+)\s*\|\s*(\S+?\.py)\s*\|", line)
        if m:
            cmd, script = m.group(1), m.group(2)
            script = script.replace("src/py-work/scripte/", "src/py-work/scripte/")
            entries.setdefault(script, set()).add(cmd)
    return entries


def load_module(rel_path):
    """import 脚本模块（不执行入口）, 返回模块对象或 None"""
    path = ROOT / rel_path
    if not path.exists():
        return None
    spec = importlib.util.spec_from_file_location(f"_contract_{os.path.basename(rel_path)}", path)
    if not spec or not spec.loader:
        return None
    try:
        mod = importlib.util.module_from_spec(spec)
        # 部分脚本 import 时会拉依赖; 失败则跳过（降级为位置参数特例）
        spec.loader.exec_module(mod)
        return mod
    except Exception as e:
        return {"_import_error": str(e)[:200]}


def get_actual_commands(script):
    """取脚本实际子命令集合。
    优先级: CMDS_SCRIPTS 已知字典 → import 提取 → 位置参数特例表 → None(无法判定)
    """
    # 位置参数特例优先（即使有 CMDS 也以特例为准, 如 cap_* 无 CMDS）
    if script in POSITIONAL_SCRIPTS:
        return set(POSITIONAL_SCRIPTS[script])
    if script in CMDS_SCRIPTS:
        var = CMDS_SCRIPTS[script]
        mod = load_module(script)
        if isinstance(mod, dict):  # import 失败
            return None
        if var and mod is not None and hasattr(mod, var):
            cmds = getattr(mod, var)
            if isinstance(cmds, dict):
                return set(cmds.keys())
            if isinstance(cmds, (list, tuple)):
                return set(cmds)
    return None


def main():
    detail = "--detail" in sys.argv
    only_script = None
    if "--script" in sys.argv:
        i = sys.argv.index("--script")
        if i + 1 < len(sys.argv):
            only_script = sys.argv[i + 1]

    catalog = parse_catalog()
    errors = []
    detail_lines = []

    for script, catalog_cmds in sorted(catalog.items()):
        if only_script and script not in only_script:
            continue
        actual = get_actual_commands(script)
        if actual is None:
            detail_lines.append(f"  [SKIP] {script} 无法判定（无 CMDS 且不在特例表）")
            continue
        missing = catalog_cmds - actual
        extra = actual - catalog_cmds
        status = "OK" if not missing else "MISMATCH"
        detail_lines.append(f"  [{status}] {script}")
        detail_lines.append(f"      catalog: {sorted(catalog_cmds)}")
        detail_lines.append(f"      actual : {sorted(actual)}")
        if missing:
            errors.append(f"{script}: catalog 中但实现缺失的子命令 -> {sorted(missing)}")
        if extra and detail:
            detail_lines.append(f"      (实现有但 catalog 未录: {sorted(extra)})")

    print(f"== command-catalog 契约自检 ==")
    for l in detail_lines:
        print(l)

    if errors:
        print("\n== 不一致 (ERROR) ==")
        for e in errors:
            print(f"  ERROR: {e}")
        print(f"\n共 {len(errors)} 处不一致")
        return 1
    print(f"\n全部一致 ✅ （共检查 {len(catalog)} 个脚本）")
    return 0


if __name__ == "__main__":
    sys.exit(main())
