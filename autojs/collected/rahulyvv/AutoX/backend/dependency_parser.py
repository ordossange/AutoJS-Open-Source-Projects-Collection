import os
import re

# folders to ignore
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

# dependency storage
dependencies = {}

# regex patterns
REQUIRE_PATTERN = r'require\(["\'](.*?)["\']\)'
IMPORT_PATTERN = r'import .* from ["\'](.*?)["\']'


def parse_dependencies(repo_path):

    for root, dirs, files in os.walk(repo_path):

        # remove junk folders
        dirs[:] = [d for d in dirs if d not in IGNORE_FOLDERS]

        for file in files:

            # scan only JS files
            if not file.endswith(".js"):
                continue

            file_path = os.path.join(root, file)

            try:

                with open(file_path, "r", encoding="utf-8") as f:

                    content = f.read()

                    # extract dependencies
                    requires = re.findall(REQUIRE_PATTERN, content)
                    imports = re.findall(IMPORT_PATTERN, content)

                    # separate internal/external
                    internal_dependencies = []
                    external_dependencies = []

                    for dep in requires + imports:

                        if dep.startswith("."):
                            internal_dependencies.append(dep)
                        else:
                            external_dependencies.append(dep)

                    # store dependency map
                    dependencies[file] = {
                        "internal": internal_dependencies,
                        "external": external_dependencies
                    }

            except Exception as e:

                print(f"❌ Error reading {file}: {e}")

    return dependencies


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    result = parse_dependencies(repo_path)

    print("\n\n📊 Dependency Map")

    for file, deps in result.items():

        print(f"\n📄 {file}")

        print(f"   🔗 Internal: {deps['internal']}")

        print(f"   🌍 External: {deps['external']}")