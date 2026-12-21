# -*- coding: utf-8 -*-
import json
import re
import shutil
import sys
from pathlib import Path


BASE_DIR = Path(__file__).resolve().parent
HEROES_PATH = BASE_DIR / "heroes.json"
TIER_PATH = BASE_DIR / "tier.json"
BACKUP_PATH = BASE_DIR / "heroes.json.bak"


TRAD_TO_SIMP = str.maketrans({
    "馬": "马", "隱": "隐", "緣": "缘", "喬": "乔", "劉": "刘",
    "張": "张", "蘇": "苏", "關": "关", "楊": "杨", "孫": "孙",
    "諸": "诸", "趙": "赵", "韓": "韩", "鎧": "铠", "蒼": "苍",
    "蘭": "兰", "鍾": "钟", "項": "项", "豬": "猪", "黃": "黄",
    "莊": "庄", "鏡": "镜", "夢": "梦", "媧": "娲", "輔": "辅",
    "師": "师", "東": "东", "雲": "云", "軻": "轲", "後": "后",
    "將": "将", "魯": "鲁", "約": "约", "無": "无", "艷": "艳",
    "傑": "杰", "則": "则", "羋": "芈", "禪": "禅", "盤": "盘",
    "萊": "莱", "奧": "奥", "亞": "亚", "滿": "满", "兒": "儿",
    "諾": "诺", "連": "连", "漸": "渐", "離": "离",
    "（": "(", "）": ")",
})


def setup_stdout():
    if hasattr(sys.stdout, "reconfigure"):
        sys.stdout.reconfigure(encoding="utf-8", errors="replace")


def normalize_name(name):
    text = str(name).strip().translate(TRAD_TO_SIMP)
    return re.sub(r"\s+", "", text)


def load_json(path):
    with path.open("r", encoding="utf-8") as f:
        return json.load(f)


def save_json(path, data):
    with path.open("w", encoding="utf-8", newline="\n") as f:
        json.dump(data, f, ensure_ascii=False, indent=2)
        f.write("\n")


def tier_rows(tier_data):
    if isinstance(tier_data, dict) and isinstance(tier_data.get("heroes"), list):
        return tier_data["heroes"]
    if isinstance(tier_data, list):
        return tier_data
    raise ValueError("tier.json must be a list or contain a heroes list")


def main():
    setup_stdout()

    heroes_data = load_json(HEROES_PATH)
    tier_data = load_json(TIER_PATH)

    heroes = heroes_data.get("heroes")
    if not isinstance(heroes, list):
        raise ValueError("heroes.json must contain a heroes list")

    tier_by_name = {}
    for row in tier_rows(tier_data):
        name = row.get("name")
        key = normalize_name(name)
        if not key:
            raise ValueError("tier.json contains an empty hero name")
        if key in tier_by_name:
            raise ValueError(f"tier.json contains duplicate hero name after normalization: {name}")
        tier_by_name[key] = row

    matched = 0
    unmatched = []
    overwritten_fields = 0

    for hero in heroes:
        key = normalize_name(hero.get("name", ""))
        tier = tier_by_name.get(key)
        if not tier:
            unmatched.append(hero.get("name", ""))
            continue

        for field in ("tierScore", "tierLabel", "tier"):
            if field in hero:
                overwritten_fields += 1

        hero["tierScore"] = tier["tierScore"]
        hero["tierLabel"] = tier["tierLabel"]

        if isinstance(hero.get("tier"), dict):
            hero["tier"]["score"] = tier["tierScore"]
            hero["tier"]["label"] = tier["tierLabel"]

        matched += 1

    shutil.copy2(HEROES_PATH, BACKUP_PATH)
    save_json(HEROES_PATH, heroes_data)

    print(f"成功匹配數: {matched}")
    print(f"未匹配數: {len(unmatched)}")
    print(f"已覆蓋 tier 欄位數: {overwritten_fields}")
    if unmatched:
        print("未匹配英雄: " + ", ".join(str(name) for name in unmatched))


if __name__ == "__main__":
    main()
