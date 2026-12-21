import os

base_dir = r"C:\ProgramData\BlueStacks_nxt\Engine\UserData\SharedFolder\DebugImg\FeatureExtraction"
icons_dir = os.path.join(base_dir, "Icons")

def delete_duplicates():
    seen_names = set()
    deleted_count = 0
    
    # 讀取並整理所有 PNG 檔案
    files = []
    for filename in os.listdir(icons_dir):
        if filename.endswith(".png"):
            parts = filename.split("_", 1)
            # 確保檔名符合 "數字_剩餘名稱.png" 的格式
            if len(parts) == 2 and parts[0].isdigit():
                files.append((int(parts[0]), parts[1], filename))
                
    # 根據 ID (檔名前面的數字) 進行排序，確保我們總是保留 ID 最小(最早截圖)的那一張
    files.sort(key=lambda x: x[0])
    
    for file_id, name_part, filename in files:
        # name_part 就是去掉 ID 之後的部分，例如 "阿芙羅黛卡片_Ⅱ.png"
        if name_part in seen_names:
            # 已經有保留過這張卡了，刪除重複的
            file_path = os.path.join(icons_dir, filename)
            print(f"刪除重複圖檔: {filename}")
            try:
                os.remove(file_path)
                deleted_count += 1
            except Exception as e:
                print(f"  [錯誤] 無法刪除 {filename}: {e}")
        else:
            # 第一次看到這個名稱，加入集合以保留
            seen_names.add(name_part)
            
    print(f"\n清理完成！總共刪除了 {deleted_count} 張重複圖檔。")

if __name__ == "__main__":
    delete_duplicates()
