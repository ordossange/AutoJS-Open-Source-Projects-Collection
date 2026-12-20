import os
import re

# function patterns
FUNCTION_PATTERN = r'function\s+(\w+)\s*\('
ASYNC_FUNCTION_PATTERN = r'async function\s+(\w+)\s*\('
ARROW_FUNCTION_PATTERN = r'const\s+(\w+)\s*=\s*\(.*?\)\s*=>'

# parsed structure
parsed_code = {}


def parse_codebase(repo_path):

    for root, dirs, files in os.walk(repo_path):

        # ignore junk folders
        dirs[:] = [
            d for d in dirs
            if d not in {
                "node_modules",
                ".git",
                "dist",
                "build",
                "out",
                "venv",
                "__pycache__",
                ".idea"
            }
        ]

        for file in files:

            if not file.endswith(".js"):
                continue

            file_path = os.path.join(root, file)

            try:

                with open(file_path, "r", encoding="utf-8") as f:

                    content = f.read()

                    functions = re.findall(FUNCTION_PATTERN, content)

                    async_functions = re.findall(
                        ASYNC_FUNCTION_PATTERN,
                        content
                    )

                    arrow_functions = re.findall(
                        ARROW_FUNCTION_PATTERN,
                        content
                    )

                    parsed_code[file] = {
                        "functions": functions,
                        "async_functions": async_functions,
                        "arrow_functions": arrow_functions
                    }

            except Exception as e:

                print(f"❌ Error parsing {file}: {e}")

    return parsed_code


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    result = parse_codebase(repo_path)

    print("\n\n🧠 Parsed Code Structure")

    for file, data in result.items():

        print(f"\n📄 {file}")

        print(f"   Functions: {data['functions']}")

        print(f"   Async Functions: {data['async_functions']}")

        print(f"   Arrow Functions: {data['arrow_functions']}")