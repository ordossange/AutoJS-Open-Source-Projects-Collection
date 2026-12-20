"""
AutoX Code Generator - Fixed Session 4
Fixes:
  1. max_tokens 4096 forced on every LLM call
  2. Completeness validation (not just syntax)
  3. Filename sanitizer (removes Hindi words like 'banao')
  4. Better prompts → complete working code every time
"""
import ast
import logging
import re
import time
from dataclasses import dataclass, field
from typing import List, Optional

logger = logging.getLogger(__name__)

# ── Hindi/Hinglish words that should NOT appear in filenames ──────────
HINDI_STOP_WORDS = {
    "banao", "bana", "karo", "kar", "do", "de", "mujhe", "mera", "meri",
    "mere", "yeh", "woh", "ek", "iska", "uska", "aur", "ya", "nahi",
    "chahiye", "chaiye", "likho", "dikhao", "chalao", "theek", "abhi",
}


# ─────────────────────────────────────────────────────────────────────
@dataclass
class GeneratedFile:
    filename: str
    content: str
    language: str = "python"
    description: str = ""


@dataclass
class GenerationResult:
    success: bool
    files: List[GeneratedFile] = field(default_factory=list)
    raw_output: str = ""
    error: str = ""
    attempts: int = 1
    strategy: str = "single_file"

    @property
    def primary_file(self):
        return self.files[0] if self.files else None

    @property
    def primary_code(self):
        return self.primary_file.content if self.primary_file else ""


# ─────────────────────────────────────────────────────────────────────
class FilenameSanitizer:
    """
    Turns any task string into a clean, ASCII Python filename.
    'ek simple calculator banao' → 'simple_calculator.py'
    'build a REST API with SQLite' → 'rest_api_sqlite.py'
    """
    # Words that add no meaning to a filename
    NOISE = {
        "a", "an", "the", "with", "and", "or", "for", "to", "in", "of",
        "that", "this", "is", "are", "was", "be", "build", "write",
        "create", "make", "generate", "write", "develop", "implement",
        "using", "use", "simple", "basic",
    } | HINDI_STOP_WORDS

    @classmethod
    def from_task(cls, task: str, language: str = "python") -> str:
        ext_map = {"python": ".py", "javascript": ".js", "typescript": ".ts",
                   "html": ".html", "bash": ".sh", "sql": ".sql"}
        ext = ext_map.get(language, ".py")

        # Lowercase, remove punctuation, split
        words = re.sub(r"[^a-zA-Z0-9\s]", " ", task.lower()).split()
        # Remove noise words
        meaningful = [w for w in words if w not in cls.NOISE and len(w) > 2]
        # Take first 4 meaningful words
        slug = "_".join(meaningful[:4]) if meaningful else "generated_code"
        # Ensure valid Python identifier start
        if slug and slug[0].isdigit():
            slug = "app_" + slug
        return slug + ext


# ─────────────────────────────────────────────────────────────────────
class CodeCleaner:
    PREAMBLE_PATTERNS = [
        r"^here('s| is) (the|your|a)\b",
        r"^this (code|script|program|solution|implementation)",
        r"^certainly[!,.]", r"^sure[!,.]", r"^of course[!,.]",
        r"^i('ll| will) (create|write|generate|build)",
        r"^below (is|are)", r"^the following", r"^as requested",
    ]
    POSTAMBLE_PATTERNS = [
        r"^this (code|program|script) will",
        r"^to (run|use|execute) (this|the)",
        r"^you can (run|use|execute|test)",
        r"^let me (know|explain)", r"^hope (this|that)",
        r"^feel free", r"^note:", r"^explanation:",
    ]

    @classmethod
    def clean(cls, raw: str) -> str:
        code = raw.strip()
        # Strip markdown fences
        code = re.sub(r"```[a-zA-Z0-9_+\-]*\s*\n?", "", code)
        code = re.sub(r"```\s*", "", code)
        lines = code.splitlines()

        # Strip preamble lines
        start_idx = 0
        for i, line in enumerate(lines):
            s = line.strip()
            if not s:
                continue
            if cls._is_code(s):
                start_idx = i
                break
            if any(re.match(p, s, re.IGNORECASE) for p in cls.PREAMBLE_PATTERNS):
                start_idx = i + 1

        lines = lines[start_idx:]

        # Strip postamble lines
        end_idx = len(lines)
        for i in range(len(lines) - 1, -1, -1):
            s = lines[i].strip()
            if not s:
                continue
            if cls._is_code(s):
                end_idx = i + 1
                break
            if any(re.match(p, s, re.IGNORECASE) for p in cls.POSTAMBLE_PATTERNS):
                end_idx = i

        lines = lines[:end_idx]
        lines = [l.replace("\t", "    ").rstrip() for l in lines]
        code = "\n".join(lines).strip()
        code = cls._fix_empty_bodies(code)
        return code

    @classmethod
    def _fix_empty_bodies(cls, code: str) -> str:
        lines = code.splitlines()
        result = []
        for i, line in enumerate(lines):
            result.append(line)
            if not line.rstrip().endswith(":"):
                continue
            next_code_line = None
            for j in range(i + 1, min(i + 4, len(lines))):
                if lines[j].strip():
                    next_code_line = lines[j]
                    break
            cur_indent = len(line) - len(line.lstrip())
            if next_code_line is None:
                result.append(" " * (cur_indent + 4) + "pass")
            else:
                next_indent = len(next_code_line) - len(next_code_line.lstrip())
                if next_indent <= cur_indent:
                    result.append(" " * (cur_indent + 4) + "pass")
        return "\n".join(result)

    @classmethod
    def _is_code(cls, line: str) -> bool:
        starters = ("import ", "from ", "def ", "class ", "if ", "for ",
                    "while ", "try:", "with ", "return ", "raise ",
                    "assert ", "#", "@", "    ", "\t")
        return any(line.startswith(s) for s in starters) or "=" in line


# ─────────────────────────────────────────────────────────────────────
class CompletenessChecker:
    """
    Makes sure the LLM actually generated a full program,
    not just a comment or import line.
    """
    MIN_LINES = 8
    MIN_CHARS = 200

    @classmethod
    def check(cls, code: str, task: str) -> tuple:
        """Returns (is_complete: bool, reason: str)"""
        if not code or not code.strip():
            return False, "Empty output"

        lines = [l for l in code.splitlines() if l.strip()]
        if len(lines) < cls.MIN_LINES:
            return False, f"Too short: only {len(lines)} lines (need {cls.MIN_LINES}+)"

        if len(code) < cls.MIN_CHARS:
            return False, f"Too few characters: {len(code)} (need {cls.MIN_CHARS}+)"

        # Check code ends properly (not cut off mid-statement)
        last_real = code.rstrip().splitlines()[-1].strip()
        bad_endings = (",", "and", "or", "not", "in", "is", ":", "(", "[", "{")
        for bad in bad_endings:
            if last_real.endswith(bad):
                return False, f"Code appears truncated (ends with '{bad}')"

        # Must have at least one function/class/main block
        has_structure = any(
            kw in code for kw in
            ["def ", "class ", "if __name__", "print(", "return ", "app.run", "main()"]
        )
        if not has_structure:
            return False, "No functions, classes, or main block found"

        return True, "ok"


# ─────────────────────────────────────────────────────────────────────
class MultiFileParser:
    DELIMITERS = [
        r"^###\s+([^\n]+\.\w+)",
        r"^#\s*FILE:\s*([^\n]+\.\w+)",
        r"^={3,}\s*([^\n]+\.\w+)\s*={3,}",
        r"^\[([^\]]+\.\w+)\]",
    ]

    @classmethod
    def parse(cls, raw: str) -> List[GeneratedFile]:
        files = cls._parse_multi(raw)
        if files:
            return files
        cleaned = CodeCleaner.clean(raw)
        return [GeneratedFile(filename="main.py", content=cleaned)] if cleaned else []

    @classmethod
    def _parse_multi(cls, text: str) -> List[GeneratedFile]:
        lines = text.splitlines()
        files, cur_name, cur_lines = [], None, []
        for line in lines:
            name = cls._match(line)
            if name:
                if cur_name and cur_lines:
                    content = CodeCleaner.clean("\n".join(cur_lines))
                    if content:
                        files.append(GeneratedFile(
                            filename=cur_name, content=content,
                            language=cls._lang(cur_name)))
                cur_name, cur_lines = name.strip(), []
            else:
                cur_lines.append(line)
        if cur_name and cur_lines:
            content = CodeCleaner.clean("\n".join(cur_lines))
            if content:
                files.append(GeneratedFile(
                    filename=cur_name, content=content,
                    language=cls._lang(cur_name)))
        return files

    @classmethod
    def _match(cls, line: str) -> Optional[str]:
        for p in cls.DELIMITERS:
            m = re.match(p, line.strip())
            if m:
                return m.group(1).strip()
        return None

    @classmethod
    def _lang(cls, filename: str) -> str:
        ext_map = {".py": "python", ".js": "javascript", ".ts": "typescript",
                   ".html": "html", ".css": "css", ".json": "json",
                   ".yaml": "yaml", ".yml": "yaml", ".md": "markdown",
                   ".sh": "bash", ".sql": "sql"}
        for ext, lang in ext_map.items():
            if filename.endswith(ext):
                return lang
        return "text"


# ─────────────────────────────────────────────────────────────────────
class CodeGenerator:
    MAX_RETRIES = 3
    RETRY_DELAY = 1.5
    # ▼ THIS was the root cause — was never being passed to LLM
    MAX_TOKENS = 4096

    def __init__(self, llm_client, vector_memory=None, memory_engine=None):
        self.llm = llm_client
        self.vector = vector_memory
        self.memory = memory_engine

    # ── Public API ────────────────────────────────────────────────────

    def generate(self, task: str, context: str = "", session_context: str = "",
                 language: str = "python", filename: str = "") -> GenerationResult:

        # Auto-generate a clean filename if not provided or if it contains Hindi
        if not filename or self._has_hindi(filename):
            filename = FilenameSanitizer.from_task(task, language)
            logger.info(f"[CodeGenerator] Clean filename: {filename}")

        for attempt in range(1, self.MAX_RETRIES + 1):
            logger.info(f"[CodeGenerator] Attempt {attempt}/{self.MAX_RETRIES} | {task[:60]}")
            rag_context = self._rag(task)
            prompt = self._single_prompt(
                task, context, session_context, rag_context, language, filename, attempt
            )

            try:
                # ▼ KEY FIX: pass max_tokens every time
                raw = self._llm_call(prompt, max_tokens=self.MAX_TOKENS)
            except Exception as e:
                logger.error(f"[CodeGenerator] LLM failed: {e}")
                time.sleep(self.RETRY_DELAY * attempt)
                continue

            cleaned = CodeCleaner.clean(raw)
            if not cleaned:
                logger.warning("[CodeGenerator] Empty after cleaning")
                time.sleep(self.RETRY_DELAY)
                continue

            # Syntax check
            syntax_ok, syntax_err = self._validate_syntax(cleaned, language)
            if not syntax_ok:
                logger.warning(f"[CodeGenerator] Syntax error: {syntax_err}")
                time.sleep(self.RETRY_DELAY * attempt)
                continue

            # ▼ NEW: Completeness check
            complete, reason = CompletenessChecker.check(cleaned, task)
            if not complete:
                logger.warning(f"[CodeGenerator] Incomplete: {reason} — retrying")
                time.sleep(self.RETRY_DELAY * attempt)
                continue

            logger.info(f"[CodeGenerator] ✅ Success on attempt {attempt} | {len(cleaned)} chars")
            return GenerationResult(
                success=True, attempts=attempt, strategy="single_file",
                files=[GeneratedFile(filename=filename, content=cleaned, language=language)],
                raw_output=raw,
            )

        return GenerationResult(
            success=False,
            error=f"Failed after {self.MAX_RETRIES} attempts",
            attempts=self.MAX_RETRIES,
        )

    def generate_multi_file(self, task: str, context: str = "",
                            project_structure=None) -> GenerationResult:
        rag_context = self._rag(task)
        prompt = self._multi_prompt(task, context, rag_context, project_structure)

        for attempt in range(1, self.MAX_RETRIES + 1):
            try:
                raw = self._llm_call(prompt, max_tokens=self.MAX_TOKENS)
            except Exception as e:
                time.sleep(self.RETRY_DELAY * attempt)
                continue
            files = MultiFileParser.parse(raw)
            if files:
                return GenerationResult(
                    success=True, files=files, raw_output=raw,
                    attempts=attempt, strategy="multi_file",
                )
            time.sleep(self.RETRY_DELAY * attempt)

        return GenerationResult(
            success=False,
            error=f"Multi-file failed after {self.MAX_RETRIES} attempts",
            attempts=self.MAX_RETRIES,
        )

    def refine(self, original_code: str, refinement_instruction: str,
               task: str = "") -> GenerationResult:
        task_block = f"ORIGINAL TASK: {task}\n" if task else ""
        prompt = (
            "You are an expert Python software engineer.\n\n"
            "ORIGINAL CODE:\n" + original_code + "\n\n"
            "REFINEMENT INSTRUCTION:\n" + refinement_instruction + "\n\n"
            + task_block +
            "Return ONLY raw Python code. No markdown. No explanations.\n\n"
            "REFINED CODE:"
        )
        try:
            raw = self._llm_call(prompt, max_tokens=self.MAX_TOKENS)
            cleaned = CodeCleaner.clean(raw)
            valid, err = self._validate_syntax(cleaned, "python")
            return GenerationResult(
                success=valid,
                files=[GeneratedFile(filename="refined.py", content=cleaned)],
                raw_output=raw, error=err if not valid else "", strategy="refinement",
            )
        except Exception as e:
            return GenerationResult(success=False, error=str(e))

    # ── Private helpers ───────────────────────────────────────────────

    def _llm_call(self, prompt: str, max_tokens: int = 4096) -> str:
        """
        Calls self.llm whether it's a bare callable or the llm_client module.
        Always passes max_tokens.
        """
        import inspect
        # If llm is the llm_client module / object with generate()
        if hasattr(self.llm, "generate"):
            return self.llm.generate(
                prompt=prompt,
                max_tokens=max_tokens,
                temperature=0.1,
            )
        # If llm is a callable (lambda/function) — try to pass max_tokens
        try:
            sig = inspect.signature(self.llm)
            if "max_tokens" in sig.parameters:
                return self.llm(prompt, max_tokens=max_tokens)
            return self.llm(prompt)
        except Exception:
            return self.llm(prompt)

    def _single_prompt(self, task, context, session_context,
                       rag_context, language, filename, attempt) -> str:
        retry_warn = ""
        if attempt == 2:
            retry_warn = "\n⚠️  RETRY: Previous output was INCOMPLETE. Write the FULL program this time.\n"
        elif attempt == 3:
            retry_warn = "\n🚨 FINAL ATTEMPT: Output was still incomplete. Write EVERY line. Do NOT stop early.\n"

        parts = [
            "You are AutoX — an autonomous AI software engineer.",
            "You write complete, working, production-quality code.",
            retry_warn,
            f"TASK: {task}",
            f"OUTPUT FILE: {filename}",
        ]

        if session_context:
            parts += ["", "SESSION CONTEXT:", session_context]
        if rag_context:
            parts += ["", "RELEVANT PRIOR WORK:", rag_context]
        if context:
            parts += ["", "ADDITIONAL CONTEXT:", context]

        parts += [
            "",
            "STRICT RULES — violating any rule = failure:",
            "1. Write the COMPLETE implementation — every function, every class, all logic",
            "2. DO NOT stop partway. Write until the program is 100% finished",
            "3. NO markdown fences (no ``` anywhere)",
            "4. NO intro text, NO explanations — start with the first line of code",
            "5. Every def/class MUST have a complete body (no empty stubs)",
            "6. All imports at the top",
            f"7. Program must run with: python3 {filename}",
            "8. Use print() to show output",
            "9. Include a main() function or if __name__ == '__main__' block",
            "",
            "BEGIN COMPLETE CODE NOW:",
        ]
        return "\n".join(p for p in parts if p is not None)

    def _multi_prompt(self, task, context, rag_context, project_structure) -> str:
        structure_note = ""
        if project_structure:
            structure_note = "\nGENERATE EXACTLY THESE FILES:\n"
            structure_note += "\n".join(f"  - {f}" for f in project_structure) + "\n"
        rag_section = f"RELEVANT PRIOR WORK:\n{rag_context}\n" if rag_context else ""
        ctx_section = f"CONTEXT:\n{context}\n" if context else ""
        return (
            "You are AutoX generating a complete multi-file project.\n\n"
            f"TASK: {task}\n"
            + structure_note + "\n" + rag_section + ctx_section
            + "Use ### filename.py delimiter before each file.\n"
            "Write COMPLETE code for every file. No markdown fences.\n\n"
            "BEGIN OUTPUT:"
        )

    def _rag(self, task: str) -> str:
        if not self.vector:
            return ""
        try:
            if hasattr(self.vector, "available") and not self.vector.available:
                return ""
            return self.vector.build_rag_context(task, max_chars=1500)
        except Exception:
            return ""

    def _validate_syntax(self, code: str, language: str) -> tuple:
        if not code or not code.strip():
            return False, "Empty code"
        if "```" in code:
            return False, "Contains markdown fences"
        if language == "python":
            try:
                ast.parse(code)
                return True, ""
            except SyntaxError as e:
                return False, f"SyntaxError: {e.msg} at line {e.lineno}"
            except Exception as e:
                return False, str(e)
        return True, ""

    @staticmethod
    def _has_hindi(text: str) -> bool:
        words = set(re.sub(r"[^a-zA-Z_]", " ", text.lower()).split())
        return bool(words & HINDI_STOP_WORDS)

    # Keep old static methods for backward compatibility
    @staticmethod
    def clean_code(raw: str) -> str:
        return CodeCleaner.clean(raw)

    @staticmethod
    def parse_multi_file(raw: str) -> List[GeneratedFile]:
        return MultiFileParser.parse(raw)
