import subprocess


def auto_fix(error_text):

    error_text = error_text.lower()

    if "cannot find module" in error_text:

        print("\n⚡ Suggested Fix:")
        print("npm install")

    elif "command not found" in error_text:

        print("\n⚡ Suggested Fix:")
        print("Check installation or PATH")

    elif "syntaxerror" in error_text:

        print("\n⚡ Suggested Fix:")
        print("Check brackets, commas, or indentation")

    else:

        print("\n⚠ No automatic fix found")


if __name__ == "__main__":

    print("🤖 AutoX Auto Fix Engine")

    while True:

        error = input("\nPaste Error > ")

        if error.lower() == "exit":
            break

        auto_fix(error)