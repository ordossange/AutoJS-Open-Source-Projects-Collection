from repo_scanner import scan_repo
from dependency_parser import parse_dependencies


def main():

    repo_path = input("Enter repo path: ")

    print("\n🚀 Running Repo Scanner...\n")

    scan_repo(repo_path)

    print("\n🚀 Running Dependency Parser...\n")

    dependencies = parse_dependencies(repo_path)

    print("\n📊 Final Dependency Map")

    for file, deps in dependencies.items():

        print(f"\n📄 {file}")

        print(f"   🔗 Internal: {deps['internal']}")

        print(f"   🌍 External: {deps['external']}")


if __name__ == "__main__":

    main()