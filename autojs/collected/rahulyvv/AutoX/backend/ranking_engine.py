import os

IGNORE_FOLDERS = {
    "node_modules",
    ".git",
    "dist",
    "build",
    "out",
    ".wwebjs_auth",
    ".wwebjs_cache",
    "venv",
    ".idea",
    "__pycache__"
}


def score_file(content, path):

    score = 0

    # architecture importance
    if "controller" in path.lower():
        score += 5

    if "service" in path.lower():
        score += 4

    if "model" in path.lower():
        score += 3

    if "route" in path.lower():
        score += 2

    # logic complexity
    score += content.count("async") * 2
    score += content.count("await") * 2
    score += content.count("require(")
    score += content.count("module.exports") * 2

    return score


def rank_repo(repo_path):

    ranked_files = []

    for root, dirs, files in os.walk(repo_path):

        dirs[:] = [d for d in dirs if d not in IGNORE_FOLDERS]

        for file in files:

            if not file.endswith(".js"):
                continue

            file_path = os.path.join(root, file)

            try:

                with open(file_path, "r", encoding="utf-8") as f:
                    content = f.read()

                score = score_file(content, file_path)

                ranked_files.append({
                    "file": file,
                    "path": file_path,
                    "score": score
                })

            except:
                pass

    ranked_files.sort(key=lambda x: x["score"], reverse=True)

    print("\n🔥 Most Important Files:\n")

    for item in ranked_files[:10]:

        print("=" * 60)
        print(f"📄 {item['file']}")
        print(f"📁 {item['path']}")
        print(f"⭐ Score: {item['score']}")


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    rank_repo(repo_path)