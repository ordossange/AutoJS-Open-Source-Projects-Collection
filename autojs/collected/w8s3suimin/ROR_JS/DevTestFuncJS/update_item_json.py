import json
import os
import re

# 路徑設定
base_dir = r"C:\ProgramData\BlueStacks_nxt\Engine\UserData\SharedFolder\DebugImg"
feature_dir = os.path.join(base_dir, "FeatureExtraction")

item_json_path = os.path.join(base_dir, "item.json")
auto_features_path = os.path.join(feature_dir, "Auto_Generated_Features.json")

def update_item_json():
    print("開始同步特徵至 item.json ...\n")
    
    if not os.path.exists(auto_features_path):
        print(f"找不到 Auto_Generated_Features.json: {auto_features_path}")
        return
        
    if not os.path.exists(item_json_path):
        print(f"找不到 item.json: {item_json_path}")
        return

    with open(auto_features_path, 'r', encoding='utf-8') as f:
        af_data = json.load(f)
        
    with open(item_json_path, 'r', encoding='utf-8') as f:
        db_data = json.load(f)
        
    if "items" not in db_data:
        db_data["items"] = {}
        
    db_items = db_data["items"]
    
    # 建立 name_zh -> key 的反查字典
    name_to_key = {}
    for k, v in db_items.items():
        if "name_zh" in v:
            # 去除日/月綴飾，方便以基礎名稱查找
            base_name = re.sub(r'・[日月]$', '', v["name_zh"])
            name_to_key[base_name] = k
            name_to_key[v["name_zh"]] = k

    new_cards_count = 0
    updated_cards_count = 0
    missing_fields_log = []

    for af_card in af_data:
        af_name = af_card.get("name", "")
        if af_name.startswith("待命新卡片") or af_name.startswith("待命名卡片"):
            continue # 跳過未命名的卡片
            
        base_name = re.sub(r'・[日月]$', '', af_name)
        
        # 換算 item_icon 格式
        # AF 格式: [ [baseX, baseY, baseColor], [dx, dy, color], ... ]
        af_icon = af_card.get("item_icon", [])
        calculated_icon = []
        if af_icon and len(af_icon) > 0:
            base_pt = af_icon[0]
            base_x, base_y, base_color = base_pt[0], base_pt[1], base_pt[2]
            calculated_icon.append({"x": base_x, "y": base_y, "color": base_color})
            
            for pt in af_icon[1:]:
                dx, dy, color = pt[0], pt[1], pt[2]
                calculated_icon.append({"x": base_x + dx, "y": base_y + dy, "color": color})

        # 查找或新建
        db_key = name_to_key.get(base_name)
        
        if db_key:
            # 更新現有卡片
            db_item = db_items[db_key]
            
            # 覆蓋資料
            if "rarity" in af_card:
                db_item["rarity"] = af_card["rarity"]
            if "exact_hash" in af_card:
                db_item["exact_hash"] = af_card["exact_hash"]
            if "d_hash" in af_card:
                db_item["d_hash"] = af_card["d_hash"]
            if "base64_str" in af_card:
                db_item["base64_str"] = af_card["base64_str"]
                
            if "features" not in db_item:
                db_item["features"] = {}
            if calculated_icon:
                db_item["features"]["item_icon"] = calculated_icon
                
            # 檢查缺漏欄位
            missing = []
            if not db_item.get("main_category"): missing.append("main_category")
            if not db_item.get("sub_category"): missing.append("sub_category")
            if not db_item.get("ranks"): missing.append("ranks")
            
            if missing:
                missing_fields_log.append(f"[{af_name}] 缺少欄位: {', '.join(missing)}")
                
            updated_cards_count += 1
        else:
            # 新增卡片
            new_key = "card_NEW_" + base_name
            new_item = {
                "name_zh": base_name,
                "main_category": "",
                "sub_category": "",
                "rarity": af_card.get("rarity", ""),
                "ranks": [],
                "features": {
                    "item_icon": calculated_icon
                },
                "exact_hash": af_card.get("exact_hash", ""),
                "d_hash": af_card.get("d_hash", ""),
                "base64_str": af_card.get("base64_str", "")
            }
            db_items[new_key] = new_item
            name_to_key[base_name] = new_key # 記錄進字典以防重複新增
            
            missing_fields_log.append(f"[新增卡片] {base_name} (ID未知，暫定為 {new_key}) - 請後續補齊 category 與 ranks")
            new_cards_count += 1

    # 轉為 JSON
    json_str = json.dumps(db_data, ensure_ascii=False, indent=2)
    
    # 使用正則壓縮 item_icon 的多行物件，變成單行： {"x": 31, "y": 37, "color": "#E1CCA2"}
    # JSON.dumps 會把這種物件排版為:
    # {
    #   "x": 31,
    #   "y": 37,
    #   "color": "#E1CCA2"
    # }
    pattern = r'\{\s*"x":\s*(-?\d+),\s*"y":\s*(-?\d+),\s*"color":\s*("[^"]+")\s*\}'
    json_str = re.sub(pattern, r'{"x": \1, "y": \2, "color": \3}', json_str)

    # 存回 item.json
    with open(item_json_path, 'w', encoding='utf-8') as f:
        f.write(json_str)
        
    print(f"同步完成！")
    print(f"- 已更新現有卡片: {updated_cards_count} 張")
    print(f"- 已新增未知卡片: {new_cards_count} 張")
    
    if missing_fields_log:
        print("\n======== 缺漏欄位警告 ========")
        for log in missing_fields_log:
            print(log)
        print("==============================\n")

if __name__ == "__main__":
    update_item_json()
