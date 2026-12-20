#!/usr/bin/env python3
"""Hermes Agent 适配器入口 - xinglu"""
import sys
import os

# 确保使用脚本所在目录的绝对路径，避免 CWD 影响
_config_dir = os.path.dirname(os.path.abspath(__file__))
_config_path = os.path.join(_config_dir, "config.yaml")
sys.path.insert(0, _config_dir)

from hermes_adapter import HermesAdapter

if __name__ == "__main__":
    HermesAdapter.run(_config_path)
