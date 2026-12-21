import json
import os
import re

# 路徑設定
base_dir = r"C:\ProgramData\BlueStacks_nxt\Engine\UserData\SharedFolder\DebugImg\FeatureExtraction"
json_path = os.path.join(base_dir, "Auto_Generated_Features.json")

def clean_features():
    if not os.path.exists(json_path):
        print(f"找不到檔案: {json_path}")
        return

    with open(json_path, 'r', encoding='utf-8') as f:
        data = json.load(f)

    seen_names = set()
    cleaned_data = []

    # 1. 刪除重複紀錄 (以 name 作為唯一值，保留最先出現的)
    for item in data:
        name = item.get("name")
        if name not in seen_names:
            seen_names.add(name)
            cleaned_data.append(item)

    # 2. 重新編排序號 (id)
    # 因為我們要保證 id 在物件的最前面，可以用重建 dict 的方式確保順序
    final_data = []
    for i, item in enumerate(cleaned_data):
        new_item = {"id": i + 1}
        for k, v in item.items():
            if k != "id":
                new_item[k] = v
        final_data.append(new_item)

    # 3. 轉成 JSON 字串並壓縮陣列格式
    json_str = json.dumps(final_data, ensure_ascii=False, indent=2)
    # 透過正則表達式把 [ dx, dy, "#Color" ] 壓縮成單行
    json_str = re.sub(r'\[\s*(-?\d+),\s*(-?\d+),\s*("[^"]+")\s*\]', r'[\1, \2, \3]', json_str)

    # 覆寫原檔案
    with open(json_path, 'w', encoding='utf-8') as f:
        f.write(json_str)

    print(f"清洗完成！")
    print(f"原始筆數: {len(data)}")
    print(f"清洗後筆數: {len(final_data)}")
    print(f"已剃除重複筆數: {len(data) - len(final_data)}")

if __name__ == "__main__":
    clean_features()
