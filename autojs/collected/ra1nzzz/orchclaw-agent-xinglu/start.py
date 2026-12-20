#!/usr/bin/env python3
"""
OrchClaw Adapter 启动脚本
用法:
  python start.py [--config config.yaml] [--type hermes|qwenpaw]
"""

import argparse
import os
import sys


def main():
    parser = argparse.ArgumentParser(description="OrchClaw Agent Adapter")
    parser.add_argument(
        "--config", "-c",
        default=os.environ.get("ORCHCLAW_CONFIG", "config.yaml"),
        help="配置文件路径 (默认: config.yaml)",
    )
    parser.add_argument(
        "--type", "-t",
        choices=["hermes", "qwenpaw", "copaw"],
        help="Agent 类型 (覆盖配置文件中的 type)",
    )
    args = parser.parse_args()

    if not os.path.exists(args.config):
        print(f"ERROR: 配置文件不存在: {args.config}")
        print("请复制 config.yaml.example 为 config.yaml 并修改配置")
        sys.exit(1)

    # 如果命令行指定了 type，覆盖配置文件
    if args.type:
        import yaml
        with open(args.config, "r", encoding="utf-8") as f:
            cfg = yaml.safe_load(f)
        cfg.setdefault("agent", {})["type"] = args.type
        with open(args.config, "w", encoding="utf-8") as f:
            yaml.dump(cfg, f, allow_unicode=True, default_flow_style=False)
        print(f"Agent type set to: {args.type}")

    # 读取配置确定类型
    import yaml
    with open(args.config, "r", encoding="utf-8") as f:
        cfg = yaml.safe_load(f)

    agent_type = cfg.get("agent", {}).get("type", "openclaw")

    # 根据类型启动对应适配器
    if agent_type == "copaw":
        agent_type = "qwenpaw"

    if agent_type == "hermes":
        from hermes_adapter import HermesAdapter
        print("Starting Hermes Agent Adapter...")
        HermesAdapter.run(args.config)
    elif agent_type == "qwenpaw":
        from copaw_adapter import CoPawAdapter
        print("Starting QwenPaw Agent Adapter...")
        CoPawAdapter.run(args.config)
    else:
        from orchclaw_adapter import OrchClawAdapter
        print(f"Starting generic OrchClaw Adapter (type={agent_type})...")
        OrchClawAdapter.run(args.config)


if __name__ == "__main__":
    main()
