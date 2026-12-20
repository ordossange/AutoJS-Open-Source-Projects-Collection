from search_engine import search_codebase
from code_generator import generate_code
from file_editor import write_file
from command_runner import run_command


def execute_task(task):

    print(f"\n🧠 AutoX received task: {task}")

    # STEP 1 → Search memory/codebase
    print("\n🔍 Searching knowledge base...")
    search_results = search_codebase(task)

    # STEP 2 → Generate code
    print("\n⚡ Generating solution...")
    generated_code = generate_code(task)

    # STEP 3 → Save generated code
    filename = "autox_output.py"

    print(f"\n💾 Writing code to {filename}")
    write_file(filename, generated_code)

    # STEP 4 → Execute generated file
    print("\n🚀 Running generated code...")
    result = run_command(f"python3 {filename}")

    print("\n📦 Execution Result:")
    print(result)

    return {
        "task": task,
        "generated_file": filename,
        "execution_result": result
    }


if __name__ == "__main__":

    while True:

        task = input("\nAsk AutoX > ")

        if task.lower() == "exit":
            break

        execute_task(task)