from repo_scanner import architecture
from dependency_parser import parse_dependencies


def analyze_project(repo_path):

    print("\n🤖 AutoX Agent Analysis\n")

    # architecture understanding
    print("📊 Architecture Overview")

    for layer, files in architecture.items():

        print(f"\n{layer.upper()}")

        for file in files:
            print(f"   • {file}")

    # dependency understanding
    print("\n\n🔗 Dependency Analysis")

    dependencies = parse_dependencies(repo_path)

    for file, deps in dependencies.items():

        internal_count = len(deps["internal"])
        external_count = len(deps["external"])

        print(f"\n📄 {file}")

        print(f"   Internal Dependencies: {internal_count}")

        print(f"   External Dependencies: {external_count}")

        # basic reasoning
        if external_count > 5:
            print("   ⚠️ High external dependency usage")

        if internal_count > 3:
            print("   ⚠️ Complex internal coupling detected")


if __name__ == "__main__":

    repo_path = input("Enter repo path: ")

    analyze_project(repo_path)