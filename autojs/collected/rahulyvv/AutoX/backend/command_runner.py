import subprocess
import tempfile
import os


class CommandRunner:
    def run_code(self, code: str, language: str = "python", timeout: int = 30) -> dict:
        try:
            # Write code to a temp file and execute it
            suffix = ".py" if language == "python" else ".sh"
            with tempfile.NamedTemporaryFile(
                    mode="w", suffix=suffix, delete=False
            ) as f:
                f.write(code)
                tmp_path = f.name

            result = subprocess.run(
                ["python3", tmp_path],
                capture_output=True,
                text=True,
                timeout=timeout,
            )
            return {
                "stdout": result.stdout,
                "stderr": result.stderr,
                "exit_code": result.returncode,
                "timed_out": False,
            }
        except subprocess.TimeoutExpired:
            return {
                "stdout": "",
                "stderr": "__TIMEOUT__",
                "exit_code": -1,
                "timed_out": True,
            }
        except Exception as e:
            return {
                "stdout": "",
                "stderr": str(e),
                "exit_code": -1,
                "timed_out": False,
            }
        finally:
            try:
                os.unlink(tmp_path)
            except Exception:
                pass

    def run_command(self, command: str, timeout: int = 30) -> dict:
        """Keep backward compatibility with old run_command() usage."""
        try:
            result = subprocess.run(
                command,
                shell=True,
                capture_output=True,
                text=True,
                timeout=timeout,
            )
            return {
                "stdout": result.stdout,
                "stderr": result.stderr,
                "exit_code": result.returncode,
                "timed_out": False,
            }
        except subprocess.TimeoutExpired:
            return {"stdout": "", "stderr": "__TIMEOUT__", "exit_code": -1, "timed_out": True}
        except Exception as e:
            return {"stdout": "", "stderr": str(e), "exit_code": -1, "timed_out": False}


# Backward compatibility — old code that calls run_command() directly
def run_command(command: str):
    print(f"\n⚡ Running Command:\n{command}\n")
    result = CommandRunner().run_command(command)
    print("=" * 60)
    print(f"STDOUT:\n{result['stdout']}")
    print("=" * 60)
    print(f"STDERR:\n{result['stderr']}")
    print("=" * 60)
    print(f"Exit Code: {result['exit_code']}")
    if result["exit_code"] == 0:
        print("\n✅ Command Executed Successfully")
    else:
        print("\n❌ Command Failed")