import re


def analyze_error(error_text):

    print("\n🧠 AutoX Bug Analysis\n")

    error_text = error_text.lower()

    if "command not found" in error_text:

        print("❌ Problem Type: Missing Command")
        print("💡 Suggestion: Install package or check PATH")

    elif "cannot find module" in error_text:

        print("❌ Problem Type: Missing Dependency")
        print("💡 Suggestion: Run npm install")

    elif "syntaxerror" in error_text:

        print("❌ Problem Type: Syntax Error")
        print("💡 Suggestion: Check brackets and commas")

    elif "referenceerror" in error_text:

        print("❌ Problem Type: Undefined Variable")
        print("💡 Suggestion: Variable may not exist")

    elif "typeerror" in error_text:

        print("❌ Problem Type: Invalid Type")
        print("💡 Suggestion: Check object/function usage")

    else:

        print("⚠ Unknown Error")
        print(error_text)


if __name__ == "__main__":

    print("🛠 AutoX Bug Analyzer")

    while True:

        error = input("\nPaste Error > ")

        if error.lower() == "exit":
            break

        analyze_error(error)