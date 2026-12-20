"""
AutoX Self-Heal Engine - Python 3.9 compatible.
"""
import ast
import logging
import re
import time
from dataclasses import dataclass, field
from enum import Enum, auto
from typing import Callable, Dict, List, Optional, Tuple

logger = logging.getLogger(__name__)


class ErrorClass(Enum):
    SYNTAX_ERROR      = auto()
    IMPORT_ERROR      = auto()
    NAME_ERROR        = auto()
    TYPE_ERROR        = auto()
    ATTRIBUTE_ERROR   = auto()
    INDENTATION_ERROR = auto()
    RUNTIME_EXCEPTION = auto()
    TIMEOUT           = auto()
    MARKDOWN_FENCE    = auto()
    EMPTY_CODE        = auto()
    UNKNOWN           = auto()


ERROR_SIGNATURES = {
    ErrorClass.SYNTAX_ERROR:      ["SyntaxError", "invalid syntax", "unexpected EOF"],
    ErrorClass.IMPORT_ERROR:      ["ImportError", "ModuleNotFoundError", "No module named"],
    ErrorClass.NAME_ERROR:        ["NameError", "is not defined"],
    ErrorClass.TYPE_ERROR:        ["TypeError", "unsupported operand", "argument"],
    ErrorClass.ATTRIBUTE_ERROR:   ["AttributeError", "has no attribute"],
    ErrorClass.INDENTATION_ERROR: ["IndentationError", "unexpected indent"],
    ErrorClass.TIMEOUT:           ["TimeoutExpired", "timed out"],
}


def classify_error(error_text, code=""):
    if not error_text and not code:
        return ErrorClass.EMPTY_CODE
    if code and "```" in code:
        return ErrorClass.MARKDOWN_FENCE
    for cls, sigs in ERROR_SIGNATURES.items():
        for sig in sigs:
            if sig and sig in error_text:
                return cls
    return ErrorClass.UNKNOWN


def extract_signature(error_text, max_len=120):
    lines = error_text.strip().splitlines()
    meaningful = [l.strip() for l in lines if l.strip() and not l.strip().startswith("File ")]
    sig = " | ".join(meaningful[-2:]) if meaningful else error_text
    sig = re.sub(r"0x[0-9a-fA-F]+", "0xADDR", sig)
    sig = re.sub(r"line \d+", "line N", sig)
    return sig[:max_len]


@dataclass
class HealResult:
    success: bool
    fixed_code: str
    strategy_used: str
    error_class: ErrorClass
    attempts: int
    notes: str = ""
    gave_up: bool = False


class SelfHealEngine:
    MAX_ATTEMPTS = 5
    BASE_BACKOFF = 1.0

    def __init__(self, llm_client=None, memory_engine=None, vector_memory=None):
        self.llm = llm_client
        self.memory = memory_engine
        self.vector = vector_memory

    def heal(self, code, error, task, max_attempts=3, record_id=None):
        error_class = classify_error(error, code)
        error_sig = extract_signature(error)
        logger.info("[SelfHealEngine] Healing class=" + error_class.name + " sig=" + error_sig[:60])

        # Stage 0: Check learned fixes first (fastest path)
        try:
            from backend.learning_engine import get_learning_engine
            learner = get_learning_engine()
            learn_result = learner.lookup(error, code)
            if learn_result.apply_directly and learn_result.fix and learn_result.fix.fix_code:
                logger.info("[SelfHealEngine] Using learned fix directly (confidence=" + str(round(learn_result.confidence*100)) + "%)")
                valid, val_err = self._validate(learn_result.fix.fix_code)
                if valid:
                    learner.record_success(error, learn_result.fix.fix_code, "learned_direct")
                    return HealResult(success=True, fixed_code=learn_result.fix.fix_code,
                                      strategy_used="learned_direct", error_class=error_class,
                                      attempts=0, notes="Applied learned fix directly")
        except Exception as le:
            logger.debug("[SelfHealEngine] Learning lookup failed: " + str(le))

        current_code = code
        current_error = error

        for attempt in range(1, max_attempts + 1):
            logger.info("[SelfHealEngine] Attempt " + str(attempt) + "/" + str(max_attempts))
            fixed_code, strategy = self._pipeline(current_code, current_error, task, error_class, attempt)

            if not fixed_code:
                time.sleep(self.BASE_BACKOFF * attempt)
                continue

            valid, val_err = self._validate(fixed_code)
            if valid:
                logger.info("[SelfHealEngine] Fixed via " + strategy + " on attempt " + str(attempt))
                self._record(error_sig, strategy, True, record_id)
                return HealResult(success=True, fixed_code=fixed_code, strategy_used=strategy,
                                  error_class=error_class, attempts=attempt,
                                  notes="Fixed on attempt " + str(attempt) + " via " + strategy)
            logger.warning("[SelfHealEngine] Fix validation failed: " + val_err)
            current_code = fixed_code
            current_error = val_err or current_error
            time.sleep(self.BASE_BACKOFF * attempt)

        self._record(error_sig, "all_failed", False, record_id)
        return HealResult(success=False, fixed_code=current_code, strategy_used="all_failed",
                          error_class=error_class, attempts=max_attempts, gave_up=True,
                          notes="Failed after " + str(max_attempts) + " attempts")

    def _pipeline(self, code, error, task, error_class, attempt):
        result = self._deterministic(code, error_class)
        if result:
            return result, "deterministic"

        result = self._memory_lookup(error)
        if result:
            return result, "memory_pattern"

        if self.llm and attempt <= 2:
            result = self._llm_fix(code, error, task, error_class)
            if result:
                return result, "llm_fix_" + error_class.name

        if self.llm:
            result = self._llm_regenerate(task, error, code)
            if result:
                return result, "llm_regenerate"

        return "", "no_strategy"

    def _deterministic(self, code, error_class):
        if error_class == ErrorClass.MARKDOWN_FENCE:
            return self.quick_clean(code)
        if error_class == ErrorClass.INDENTATION_ERROR:
            return "\n".join(l.replace("\t", "    ") for l in code.splitlines())
        if error_class == ErrorClass.IMPORT_ERROR:
            return self._add_imports(code)
        cleaned = self.quick_clean(code)
        return cleaned if cleaned != code else ""

    def _add_imports(self, code):
        needed = {
            "os": "import os", "sys": "import sys", "json": "import json",
            "re": "import re", "time": "import time", "math": "import math",
            "random": "import random", "datetime": "from datetime import datetime",
            "pathlib": "from pathlib import Path", "subprocess": "import subprocess",
            "threading": "import threading", "logging": "import logging",
        }
        existing = set()
        for line in code.splitlines():
            if line.startswith("import ") or line.startswith("from "):
                existing.add(line.strip())
        additions = [stmt for mod, stmt in needed.items() if mod in code and stmt not in existing]
        return ("\n".join(additions) + "\n\n" + code) if additions else code

    def _memory_lookup(self, error):
        if not self.memory:
            return ""
        try:
            sig = extract_signature(error)
            pattern = self.memory.lookup_error_pattern(sig)
            return "" if not pattern else ""
        except Exception:
            return ""

    def _llm_fix(self, code, error, task, error_class):
        if not self.llm:
            return ""
        guidance = {
            ErrorClass.SYNTAX_ERROR: "Fix the syntax error. Check colons, brackets, quotes.",
            ErrorClass.IMPORT_ERROR: "Add missing imports at the top. Use stdlib only.",
            ErrorClass.NAME_ERROR: "Ensure all variables are defined before use.",
            ErrorClass.TYPE_ERROR: "Fix type mismatches and argument counts.",
            ErrorClass.ATTRIBUTE_ERROR: "Fix attribute access errors.",
            ErrorClass.INDENTATION_ERROR: "Fix all indentation to use 4 spaces consistently.",
            ErrorClass.MARKDOWN_FENCE: "Remove all ``` markers. Return only raw Python code.",
        }.get(error_class, "Fix the error shown.")

        error_context = ""
        if self.vector:
            try:
                error_context = self.vector.build_error_context(error)
            except Exception:
                pass

        error_block = ("SIMILAR PAST FIXES:\n" + error_context + "\n") if error_context else ""

        prompt = ("You are an expert Python debugger.\n\n"
                  "TASK: " + task + "\n"
                  "ERROR CLASS: " + error_class.name + "\n"
                  "GUIDANCE: " + guidance + "\n\n"
                  "ERROR:\n" + error[:600] + "\n\n"
                  "BROKEN CODE:\n" + code[:1500] + "\n\n"
                  + error_block +
                  "Return ONLY the fixed Python code. No markdown fences. No explanations.\n\n"
                  "FIXED CODE:")
        try:
            response = self.llm(prompt)
            return self.quick_clean(response.strip())
        except Exception as e:
            logger.error("[SelfHealEngine] LLM fix failed: " + str(e))
            return ""

    def _llm_regenerate(self, task, error, broken_code):
        if not self.llm:
            return ""
        rag_context = ""
        if self.vector:
            try:
                rag_context = self.vector.build_rag_context(task)
            except Exception:
                pass

        rag_block = ("RELEVANT PRIOR SUCCESSFUL EXAMPLES:\n" + rag_context + "\n") if rag_context else ""

        prompt = ("You are AutoX, an autonomous AI software engineer.\n\n"
                  "TASK: " + task + "\n\n"
                  "PREVIOUS ATTEMPT FAILED WITH:\n" + error[:500] + "\n\n"
                  + rag_block +
                  "Write a completely new, correct Python implementation.\n"
                  "RULES: No markdown fences. No explanations. Only raw Python code.\n\n"
                  "PYTHON CODE:")
        try:
            response = self.llm(prompt)
            return self.quick_clean(response.strip())
        except Exception as e:
            logger.error("[SelfHealEngine] LLM regenerate failed: " + str(e))
            return ""

    def _validate(self, code):
        if not code or not code.strip():
            return False, "Code is empty"
        if "```" in code:
            return False, "Code contains markdown fences"
        try:
            ast.parse(code)
            return True, ""
        except SyntaxError as e:
            return False, "SyntaxError: " + str(e.msg) + " at line " + str(e.lineno)
        except Exception as e:
            return False, str(e)

    def _record(self, error_sig, strategy, succeeded, record_id):
        if not self.memory:
            return
        try:
            self.memory.record_error_pattern(error_sig, strategy, succeeded)
        except Exception as e:
            logger.warning("[SelfHealEngine] Could not record outcome: " + str(e))

    @staticmethod
    def quick_clean(code):
        code = re.sub(r"```[a-zA-Z]*\n?", "", code)
        code = re.sub(r"```", "", code)
        return code.strip()

    @staticmethod
    def has_markdown(code):
        return "```" in code
