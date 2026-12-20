"""
AutoX Context Builder — Assembles LLM prompt context from project state.

Combines:
  - Project structure (from RepoScanner)
  - Session memory (from MemoryEngine)
  - Relevant past work (from VectorMemory)
  - Current file content (from FileEditor)
  - Task-specific context

Produces a single context string ready for LLM injection.
This is what makes AutoX project-aware.
"""

import logging
from dataclasses import dataclass, field
from typing import Any, Dict, List, Optional

logger = logging.getLogger(__name__)

MAX_CONTEXT_CHARS = 12000


@dataclass
class ContextPackage:
    """
    Everything the LLM needs to understand the current state.
    Each section is optional — missing sections degrade gracefully.
    """
    task: str
    project_context: str = ""
    session_history: str = ""
    relevant_past: str = ""
    target_file_content: str = ""
    target_file_path: str = ""
    extra: Dict[str, str] = field(default_factory=dict)

    def build_prompt_block(self) -> str:
        """
        Assemble all context into a single structured block
        for injection at the top of any LLM prompt.
        """
        sections = []

        if self.project_context:
            sections.append(self.project_context)

        if self.session_history:
            sections.append("=== SESSION HISTORY ===")
            sections.append(self.session_history)
            sections.append("=== END HISTORY ===")

        if self.relevant_past:
            sections.append("=== RELEVANT PAST WORK ===")
            sections.append(self.relevant_past)
            sections.append("=== END PAST WORK ===")

        if self.target_file_content:
            sections.append("=== TARGET FILE: " + self.target_file_path + " ===")
            sections.append(self.target_file_content[:4000])
            sections.append("=== END TARGET FILE ===")

        for key, val in self.extra.items():
            sections.append("=== " + key.upper() + " ===")
            sections.append(val)

        if not sections:
            return ""

        return "\n\n".join(sections)

    def total_chars(self) -> int:
        return len(self.build_prompt_block())


class ContextBuilder:
    """
    Assembles rich context packages for AutoX LLM calls.

    Inject dependencies at construction — all are optional
    and degrade gracefully when not available.

    Usage:
        builder = ContextBuilder(
            repo_scanner=scanner,
            memory_engine=memory,
            vector_memory=vector,
            file_editor=editor,
        )

        # For a task that modifies an existing file:
        ctx = builder.build(
            task="add a /users endpoint to app.py",
            project_root="/path/to/project",
            target_file="backend/app.py",
        )
        prompt = ctx.build_prompt_block()
    """

    def __init__(
        self,
        repo_scanner=None,
        memory_engine=None,
        vector_memory=None,
        file_editor=None,
    ):
        self.scanner = repo_scanner
        self.memory = memory_engine
        self.vector = vector_memory
        self.editor = file_editor

    def build(
        self,
        task: str,
        project_root: Optional[str] = None,
        target_file: Optional[str] = None,
        session_id: Optional[str] = None,
        max_chars: int = MAX_CONTEXT_CHARS,
    ) -> ContextPackage:
        """
        Build a complete context package for a task.

        Args:
            task: The task description
            project_root: Path to scan for project context
            target_file: Specific file being modified
            session_id: For session history lookup
            max_chars: Total context character budget
        """
        pkg = ContextPackage(task=task)
        budget = max_chars

        # 1. Project structure
        if self.scanner and project_root:
            try:
                project = self.scanner.scan(project_root)
                allowed = min(budget // 2, 6000)
                pkg.project_context = project.get_context_for_llm(max_chars=allowed)
                budget -= len(pkg.project_context)
                logger.debug("[ContextBuilder] Project context: " + str(len(pkg.project_context)) + " chars")
            except Exception as e:
                logger.warning("[ContextBuilder] Project scan failed: " + str(e))

        # 2. Target file content
        if self.editor and target_file:
            try:
                content = self.editor.read(target_file)
                if content:
                    allowed = min(budget // 2, 4000)
                    pkg.target_file_content = content[:allowed]
                    pkg.target_file_path = target_file
                    budget -= len(pkg.target_file_content)
                    logger.debug("[ContextBuilder] Target file: " + str(len(pkg.target_file_content)) + " chars")
            except Exception as e:
                logger.warning("[ContextBuilder] Target file read failed: " + str(e))

        # 3. Session history
        if self.memory and session_id:
            try:
                history = self.memory.build_context_summary(session_id)
                pkg.session_history = history[:min(budget // 3, 1500)]
                budget -= len(pkg.session_history)
            except Exception as e:
                logger.warning("[ContextBuilder] Session history failed: " + str(e))

        # 4. Semantic past work
        if self.vector and self.vector.available:
            try:
                past = self.vector.build_rag_context(task, max_chars=min(budget // 2, 2000))
                pkg.relevant_past = past
                budget -= len(past)
            except Exception as e:
                logger.warning("[ContextBuilder] Vector context failed: " + str(e))

        logger.info(
            "[ContextBuilder] Package built: " + str(pkg.total_chars()) + " chars | " +
            "project=" + str(bool(pkg.project_context)) + " | " +
            "file=" + str(bool(pkg.target_file_content)) + " | " +
            "history=" + str(bool(pkg.session_history))
        )
        return pkg

    def build_for_edit(
        self,
        task: str,
        target_file: str,
        project_root: str,
        session_id: Optional[str] = None,
    ) -> str:
        """
        Build a complete LLM prompt for editing an existing file.
        Returns the full prompt string ready to send to the LLM.
        """
        ctx = self.build(
            task=task,
            project_root=project_root,
            target_file=target_file,
            session_id=session_id,
        )

        context_block = ctx.build_prompt_block()

        prompt = (
            "You are AutoX, an autonomous AI software engineer working on an existing project.\n\n"
            + (context_block + "\n\n" if context_block else "") +
            "TASK: " + task + "\n\n"
            "You are modifying the file: " + target_file + "\n\n"
            "Return the COMPLETE updated file content.\n"
            "RULES:\n"
            "- Preserve all existing functionality\n"
            "- Only add/change what the task requires\n"
            "- No markdown fences\n"
            "- No explanations — only the complete file content\n\n"
            "COMPLETE UPDATED FILE:"
        )
        return prompt

    def build_for_new_file(
        self,
        task: str,
        filename: str,
        project_root: str,
        session_id: Optional[str] = None,
    ) -> str:
        """
        Build a complete LLM prompt for creating a new file in an existing project.
        """
        ctx = self.build(
            task=task,
            project_root=project_root,
            session_id=session_id,
        )

        context_block = ctx.build_prompt_block()

        prompt = (
            "You are AutoX, an autonomous AI software engineer working on an existing project.\n\n"
            + (context_block + "\n\n" if context_block else "") +
            "TASK: " + task + "\n\n"
            "Create new file: " + filename + "\n\n"
            "This file must integrate correctly with the existing project shown above.\n"
            "RULES:\n"
            "- No markdown fences\n"
            "- No explanations\n"
            "- Only complete file content\n\n"
            "FILE CONTENT:"
        )
        return prompt

    def build_for_multi_file(
        self,
        task: str,
        project_root: str,
        files_to_create: Optional[List[str]] = None,
        session_id: Optional[str] = None,
    ) -> str:
        """
        Build a prompt for generating multiple files.
        """
        ctx = self.build(
            task=task,
            project_root=project_root,
            session_id=session_id,
        )

        context_block = ctx.build_prompt_block()

        file_list = ""
        if files_to_create:
            file_list = "CREATE THESE FILES:\n" + "\n".join("  - " + f for f in files_to_create) + "\n\n"

        prompt = (
            "You are AutoX, an autonomous AI software engineer.\n\n"
            + (context_block + "\n\n" if context_block else "") +
            "TASK: " + task + "\n\n"
            + file_list +
            "Use ### filename.py before each file. No markdown fences. No explanations.\n\n"
            "BEGIN OUTPUT:"
        )
        return prompt


def build_context_builder(
    project_root: Optional[str] = None,
    memory_engine=None,
    vector_memory=None,
) -> ContextBuilder:
    """
    Factory: wire up a ContextBuilder with available components.
    """
    from backend.repo_scanner import RepoScanner
    from backend.file_editor import FileEditor

    scanner = RepoScanner()
    editor = FileEditor(project_root=project_root or ".")

    return ContextBuilder(
        repo_scanner=scanner,
        memory_engine=memory_engine,
        vector_memory=vector_memory,
        file_editor=editor,
    )
