import os

memory = []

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


def build_memory(repo_path):

    for root, dirs, files in os.walk(repo_path):

        dirs[:] = [d for d in dirs if d not in IGNORE_FOLDERS]

        for file in files:

            if not file.endswith(".js"):
                continue

            file_path = os.path.join(root, file)

            try:

                with open(file_path, "r", encoding="utf-8") as f:
                    content = f.read()

                memory.append({
                    "file": file,
                    "path": file_path,
                    "content": content
                })

            except:
                pass


def ask_agent(question):

    print(f"\n🤖 AutoX thinking about: {question}\n")

    keywords = question.lower().split()

    found = False

    for item in memory:

        content_lower = item["content"].lower()

        if any(keyword in content_lower for keyword in keywords):

            found = True

            print("=" * 60)

            print(f"\n📄 FILE: {item['file']}")
            print(f"📁 PATH: {item['path']}")

            lines = item["content"].split("\n")

            matched_lines = []

            for line in lines:

                if any(keyword in line.lower() for keyword in keywords):
                    matched_lines.append(line.strip())

            print("\n🧠 Relevant Logic:\n")

            for line in matched_lines[:10]:
                print(f"👉 {line}")

    if not found:
        print("❌ AutoX could not find relevant context.")


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    build_memory(repo_path)

    while True:

        question = input("\nAsk AutoX > ")

        if question.lower() == "exit":
            break

        ask_agent(question)