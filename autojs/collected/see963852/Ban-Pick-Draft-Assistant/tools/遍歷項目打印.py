import os

def print_project_structure(start_path="."):
    start_path = os.path.abspath(start_path)
    root_name = os.path.basename(start_path)

    print(f"{root_name}/")

    for root, dirs, files in os.walk(start_path):
        # 計算目前層級
        rel_path = os.path.relpath(root, start_path)
        level = 0 if rel_path == "." else rel_path.count(os.sep) + 1

        indent = "    " * level
        sub_indent = "    " * (level + 1)

        # 先打印子資料夾名
        for d in dirs:
            print(f"{indent}{d}/")

        # 再打印文件名 + 完整路徑
        for f in files:
            full_path = os.path.join(root, f)
            print(f"{sub_indent}{f}")
            print(f"{sub_indent}--> {full_path}")

if __name__ == "__main__":
    # "." 代表當前目錄，你也可以改成你的項目路徑
    print_project_structure(".")