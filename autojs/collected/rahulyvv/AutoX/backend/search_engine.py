import os


IGNORE_FOLDERS = {
    "node_modules",
    ".git",
    "venv",
    "__pycache__"
}


def search_codebase(query, repo_path="."):

    print(f"\n🔎 Searching For: {query}\n")

    matches = []

    for root, dirs, files in os.walk(repo_path):

        dirs[:] = [d for d in dirs if d not in IGNORE_FOLDERS]

        for file in files:

            if not file.endswith((
                    ".js",
                    ".py",
                    ".ts",
                    ".jsx",
                    ".tsx"
            )):
                continue

            file_path = os.path.join(root, file)

            try:

                with open(file_path, "r", encoding="utf-8") as f:

                    content = f.read()

                if query.lower() in content.lower():

                    matches.append({
                        "file": file,
                        "path": file_path
                    })

            except Exception:
                pass

    if not matches:

        print("❌ No Matches Found")
        return []

    print(f"✅ Found {len(matches)} Matches\n")

    for result in matches:

        print("=" * 60)

        print(f"📄 FILE: {result['file']}")
        print(f"📂 PATH: {result['path']}")

    return matches


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    while True:

        query = input("\nSearch Codebase > ")

        if query.lower() == "exit":
            break

        search_codebase(query, repo_path)