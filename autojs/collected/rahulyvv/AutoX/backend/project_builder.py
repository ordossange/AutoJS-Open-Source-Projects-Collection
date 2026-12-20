"""
AutoX Project Builder — Multi-file project generation.

Takes a high-level description and generates a complete,
runnable project with multiple files that work together.

Pipeline:
  1. Plan — decompose into files needed
  2. Generate — create each file with full context
  3. Validate — syntax check all Python files
  4. Write — save to workspace/project_name/
  5. Report — return manifest of what was created
"""

import ast
import logging
import os
import re
import time
from dataclasses import dataclass, field
from pathlib import Path
from typing import Callable, Dict, List, Optional, Tuple

logger = logging.getLogger(__name__)


@dataclass
class ProjectFile:
    filename: str
    content: str
    language: str = "python"
    description: str = ""
    valid: bool = True
    error: str = ""


@dataclass
class BuildResult:
    success: bool
    project_name: str
    project_dir: str
    files: List[ProjectFile] = field(default_factory=list)
    error: str = ""
    duration_seconds: float = 0.0

    @property
    def file_count(self):
        return len(self.files)

    @property
    def valid_files(self):
        return [f for f in self.files if f.valid]

    def summary(self):
        lines = [
            "BUILD " + ("SUCCESS" if self.success else "FAILED"),
            "Project: " + self.project_name,
            "Directory: " + self.project_dir,
            "Files: " + str(len(self.files)),
            "Duration: " + str(round(self.duration_seconds, 1)) + "s",
        ]
        for f in self.files:
            status = "OK" if f.valid else "ERR"
            lines.append("  [" + status + "] " + f.filename)
        return "\n".join(lines)


class ProjectBuilder:
    """
    Builds complete multi-file projects from a single description.

    Usage:
        builder = ProjectBuilder(llm_client=llm.generate)
        result = builder.build(
            description="Flask REST API with SQLite and /users endpoint",
            project_name="my_api",
            workspace_dir="workspace"
        )
    """

    def __init__(
        self,
        llm_client: Callable[[str], str],
        memory_engine=None,
        vector_memory=None,
    ):
        self.llm = llm_client
        self.memory = memory_engine
        self.vector = vector_memory

    def build(
        self,
        description: str,
        project_name: Optional[str] = None,
        workspace_dir: str = "workspace",
        session_id: Optional[str] = None,
    ) -> BuildResult:
        start = time.time()
        project_name = project_name or self._slugify(description)
        project_dir = str(Path(workspace_dir) / project_name)

        logger.info("[ProjectBuilder] Building: " + project_name)
        logger.info("[ProjectBuilder] Description: " + description[:80])

        # Step 1: Plan
        file_plan = self._plan_files(description)
        logger.info("[ProjectBuilder] Planned " + str(len(file_plan)) + " files: " + str([f["filename"] for f in file_plan]))

        # Step 2: Generate each file
        generated_files = []
        for i, file_spec in enumerate(file_plan):
            logger.info("[ProjectBuilder] Generating " + str(i+1) + "/" + str(len(file_plan)) + ": " + file_spec["filename"])
            pf = self._generate_file(
                description=description,
                file_spec=file_spec,
                all_files=file_plan,
                already_generated=generated_files,
            )
            generated_files.append(pf)
            logger.info("[ProjectBuilder] " + file_spec["filename"] + " — " + ("OK" if pf.valid else "ERR:" + pf.error[:60]))

        # Step 3: Write to disk
        Path(project_dir).mkdir(parents=True, exist_ok=True)
        for pf in generated_files:
            file_path = Path(project_dir) / pf.filename
            file_path.parent.mkdir(parents=True, exist_ok=True)
            file_path.write_text(pf.content, encoding="utf-8")

        # Step 4: Generate README
        readme = self._generate_readme(description, project_name, generated_files)
        readme_path = Path(project_dir) / "README.md"
        readme_path.write_text(readme, encoding="utf-8")
        generated_files.append(ProjectFile(filename="README.md", content=readme, language="markdown"))

        duration = time.time() - start
        valid_count = sum(1 for f in generated_files if f.valid)
        success = valid_count >= len(generated_files) * 0.7  # 70% valid = success

        result = BuildResult(
            success=success,
            project_name=project_name,
            project_dir=project_dir,
            files=generated_files,
            duration_seconds=duration,
        )

        # Store in memory
        if self.memory and session_id:
            try:
                from backend.memory_engine import MemoryRecord
                record = MemoryRecord(
                    task="build project: " + description[:80],
                    session_id=session_id,
                    code="\n\n".join(f.filename + ":\n" + f.content[:200] for f in generated_files[:3]),
                    result=result.summary(),
                    success=success,
                )
                self.memory.store(record)
            except Exception as e:
                logger.warning("[ProjectBuilder] Memory store failed: " + str(e))

        logger.info("[ProjectBuilder] Done: " + result.summary())
        return result

    # ── Planning ──────────────────────────────

    def _plan_files(self, description: str) -> List[Dict]:
        """Ask LLM to decompose the project into a file list."""
        prompt = (
            "You are AutoX, an expert software architect.\n\n"
            "PROJECT: " + description + "\n\n"
            "List the files needed to build this project.\n"
            "For each file, provide:\n"
            "- filename (e.g. app.py)\n"
            "- purpose (one line)\n"
            "- language\n\n"
            "RULES:\n"
            "- Maximum 6 files\n"
            "- Python projects only unless specified\n"
            "- Always include a main entry point\n"
            "- Always include requirements.txt for external packages\n"
            "- Keep it minimal and runnable\n\n"
            "Respond in this EXACT format (one file per block):\n"
            "FILE: filename.py\n"
            "PURPOSE: what this file does\n"
            "LANGUAGE: python\n"
            "---\n"
            "FILE: another.py\n"
            "PURPOSE: what this file does\n"
            "LANGUAGE: python\n"
            "---\n\n"
            "FILE LIST:"
        )

        try:
            response = self.llm(prompt)
            return self._parse_file_plan(response, description)
        except Exception as e:
            logger.error("[ProjectBuilder] Planning failed: " + str(e))
            return self._default_plan(description)

    def _parse_file_plan(self, response: str, description: str) -> List[Dict]:
        """Parse the LLM file plan response."""
        files = []
        blocks = response.split("---")
        for block in blocks:
            block = block.strip()
            if not block:
                continue
            filename = None
            purpose = ""
            language = "python"
            for line in block.splitlines():
                line = line.strip()
                if line.startswith("FILE:"):
                    filename = line.replace("FILE:", "").strip()
                elif line.startswith("PURPOSE:"):
                    purpose = line.replace("PURPOSE:", "").strip()
                elif line.startswith("LANGUAGE:"):
                    language = line.replace("LANGUAGE:", "").strip().lower()
            if filename and re.match(r"[\w\-./]+\.\w+", filename):
                files.append({"filename": filename, "purpose": purpose, "language": language})

        if not files:
            return self._default_plan(description)
        return files[:6]

    def _default_plan(self, description: str) -> List[Dict]:
        """Fallback plan if LLM planning fails."""
        return [
            {"filename": "main.py", "purpose": "Main entry point", "language": "python"},
            {"filename": "requirements.txt", "purpose": "Dependencies", "language": "text"},
        ]

    # ── File Generation ───────────────────────

    def _generate_file(
        self,
        description: str,
        file_spec: Dict,
        all_files: List[Dict],
        already_generated: List[ProjectFile],
    ) -> ProjectFile:
        filename = file_spec["filename"]
        purpose = file_spec.get("purpose", "")
        language = file_spec.get("language", "python")

        # Build context from already generated files
        context = ""
        if already_generated:
            context = "ALREADY GENERATED FILES IN THIS PROJECT:\n"
            for gf in already_generated:
                context += "\n--- " + gf.filename + " ---\n"
                context += gf.content[:600] + "\n"

        other_files = [f["filename"] for f in all_files if f["filename"] != filename]

        if language == "text" or filename == "requirements.txt":
            return self._generate_requirements(description, already_generated)

        prompt = (
            "You are AutoX building a multi-file project.\n\n"
            "PROJECT: " + description + "\n\n"
            "Generate file: " + filename + "\n"
            "Purpose: " + purpose + "\n"
            "Other files in this project: " + ", ".join(other_files) + "\n\n"
            + (context + "\n" if context else "") +
            "RULES:\n"
            "- Write ONLY the content for " + filename + "\n"
            "- Must integrate correctly with the other project files\n"
            "- No markdown fences\n"
            "- No explanations — only the file content\n"
            "- All imports at the top\n"
            "- Code must be immediately runnable\n\n"
            "FILE CONTENT:"
        )

        try:
            raw = self.llm(prompt)
            content = self._clean(raw)
            valid, error = self._validate(content, language)
            return ProjectFile(
                filename=filename,
                content=content,
                language=language,
                description=purpose,
                valid=valid,
                error=error,
            )
        except Exception as e:
            return ProjectFile(
                filename=filename,
                content="# Generation failed: " + str(e),
                language=language,
                description=purpose,
                valid=False,
                error=str(e),
            )

    def _generate_requirements(self, description: str, generated: List[ProjectFile]) -> ProjectFile:
        """Generate requirements.txt based on imports found in generated files."""
        imports = set()
        stdlib = {
            "os", "sys", "json", "re", "time", "math", "random", "datetime",
            "pathlib", "subprocess", "threading", "logging", "typing",
            "collections", "itertools", "functools", "io", "abc", "copy",
            "hashlib", "hmac", "base64", "urllib", "http", "email",
            "csv", "sqlite3", "ast", "inspect", "traceback", "signal",
        }
        pkg_map = {
            "flask": "flask", "fastapi": "fastapi", "django": "django",
            "requests": "requests", "sqlalchemy": "sqlalchemy",
            "pydantic": "pydantic", "uvicorn": "uvicorn",
            "pytest": "pytest", "click": "click", "rich": "rich",
            "pandas": "pandas", "numpy": "numpy", "PIL": "Pillow",
            "cv2": "opencv-python", "sklearn": "scikit-learn",
        }
        for pf in generated:
            if pf.language != "python":
                continue
            for line in pf.content.splitlines():
                line = line.strip()
                if line.startswith("import "):
                    pkg = line.split()[1].split(".")[0]
                    if pkg not in stdlib:
                        imports.add(pkg)
                elif line.startswith("from "):
                    pkg = line.split()[1].split(".")[0]
                    if pkg not in stdlib:
                        imports.add(pkg)

        reqs = []
        for imp in sorted(imports):
            mapped = pkg_map.get(imp, imp)
            if mapped and not mapped.startswith("_"):
                reqs.append(mapped)

        content = "\n".join(reqs) if reqs else "# No external dependencies"
        return ProjectFile(
            filename="requirements.txt",
            content=content,
            language="text",
            description="Project dependencies",
            valid=True,
        )

    def _generate_readme(self, description: str, project_name: str, files: List[ProjectFile]) -> str:
        file_list = "\n".join("- `" + f.filename + "` — " + (f.description or f.language) for f in files if f.filename != "README.md")
        entry = next((f.filename for f in files if f.filename in ["main.py", "app.py", "run.py"]), files[0].filename if files else "main.py")
        return (
            "# " + project_name + "\n\n"
            + description + "\n\n"
            "## Files\n\n" + file_list + "\n\n"
            "## Setup\n\n"
            "```bash\n"
            "pip install -r requirements.txt\n"
            "python3 " + entry + "\n"
            "```\n\n"
            "_Generated by AutoX_\n"
        )

    # ── Utilities ─────────────────────────────

    def _clean(self, raw: str) -> str:
        code = raw.strip()
        code = re.sub(r"```[a-zA-Z0-9_+-]*\s*\n?", "", code)
        code = re.sub(r"```\s*", "", code)
        lines = code.splitlines()
        starters = ("import ", "from ", "def ", "class ", "if ", "for ",
                    "while ", "try:", "with ", "#", "@", "    ", "\t",
                    "app", "db", "router", "[", "{", "flask", "fastapi",
                    "Flask", "FastAPI", "django")
        start = 0
        for i, line in enumerate(lines):
            s = line.strip()
            if s and (any(s.startswith(st) for st in starters) or "=" in s or s.startswith('"') or s.startswith("'")):
                start = i
                break
        return "\n".join(lines[start:]).strip()

    def _validate(self, code: str, language: str) -> Tuple[bool, str]:
        if not code or not code.strip():
            return False, "Empty content"
        if language == "python":
            try:
                ast.parse(code)
                return True, ""
            except SyntaxError as e:
                return False, "SyntaxError at line " + str(e.lineno) + ": " + str(e.msg)
        return True, ""

    @staticmethod
    def _slugify(text: str) -> str:
        text = text.lower()[:40]
        text = re.sub(r"[^a-z0-9\s]", "", text)
        text = re.sub(r"\s+", "_", text.strip())
        return text or "project"
