"""
AutoX Autonomous Agent — Continuous goal-driven execution.

The highest-level orchestrator in AutoX. Accepts a high-level goal
and autonomously:
  1. Plans subtasks (PlannerEngine)
  2. Executes each subtask (AutonomousLoop)
  3. Validates results
  4. Self-heals on failure
  5. Auto-commits successful work (GitTools)
  6. Stores everything to memory
  7. Reports progress in real-time

This is the component that makes AutoX act like Devin —
you give it a goal, it works until it's done.

Usage:
    agent = AutonomousAgent(project_root="/path/to/project")
    result = agent.run_goal("build a Flask REST API with auth and SQLite")
    # Agent plans, generates, runs, fixes, commits — all autonomously
"""

import logging
import queue
import time
import uuid
from dataclasses import dataclass, field
from pathlib import Path
from typing import Callable, Dict, List, Optional

logger = logging.getLogger(__name__)


@dataclass
class AgentResult:
    goal: str
    session_id: str
    plan_id: str
    success: bool
    tasks_completed: int
    tasks_failed: int
    total_tasks: int
    duration_seconds: float
    files_created: List[str] = field(default_factory=list)
    git_committed: bool = False
    commit_hash: str = ""
    error: str = ""
    notes: List[str] = field(default_factory=list)

    def summary(self) -> str:
        status = "SUCCESS" if self.success else "PARTIAL" if self.tasks_completed > 0 else "FAILED"
        return (
            status + " | " + self.goal[:50] + "\n"
            "  Tasks: " + str(self.tasks_completed) + "/" + str(self.total_tasks) + " done\n"
            "  Duration: " + str(round(self.duration_seconds, 1)) + "s\n"
            "  Files: " + str(len(self.files_created)) + "\n"
            + ("  Committed: " + self.commit_hash[:8] if self.git_committed else "")
        )


class AutonomousAgent:
    """
    AutoX top-level autonomous agent.

    Wires together: PlannerEngine + AutonomousLoop + GitTools + MemoryEngine
    to execute complex goals without human intervention.

    Usage:
        agent = build_autonomous_agent(project_root="/path/to/project")
        result = agent.run_goal("build a complete todo app with Flask")
        print(result.summary())
    """

    def __init__(
        self,
        llm_client: Callable[[str], str],
        memory_engine=None,
        vector_memory=None,
        project_root: str = ".",
        workspace_dir: str = "workspace",
        auto_commit: bool = True,
        verbose: bool = True,
    ):
        self.llm = llm_client
        self.memory = memory_engine
        self.vector = vector_memory
        self.project_root = project_root
        self.workspace_dir = workspace_dir
        self.auto_commit = auto_commit
        self.verbose = verbose

        # Wire sub-components
        from backend.planner_engine import PlannerEngine
        from backend.autonomous_loop import AutonomousLoop, LoopConfig
        from tools.git_tools import GitTools

        self.planner = PlannerEngine(llm_client=llm_client)

        config = LoopConfig(
            workspace_dir=workspace_dir,
            max_fix_attempts=3,
            execution_timeout=30,
            verbose=verbose,
        )
        self.loop = AutonomousLoop(
            llm_client=llm_client,
            memory_engine=memory_engine,
            vector_memory=vector_memory,
            config=config,
        )

        self.git = GitTools(repo_path=project_root)
        self._active_plan = None

        logger.info("[AutonomousAgent] Initialized | root=" + project_root)

    # ── Public API ────────────────────────────

    def run_goal(
        self,
        goal: str,
        session_id: Optional[str] = None,
        progress_callback: Optional[Callable] = None,
        event_queue=None,
        continuous: bool = False,
        max_retries: int = 3,
    ) -> AgentResult:
        """
        Execute a high-level goal autonomously.

        The agent will:
          1. Create a session
          2. Plan subtasks
          3. Execute each subtask in dependency order
          4. Auto-commit on success
          5. Return full result

        Args:
            goal:              High-level description
            session_id:        Reuse existing session (optional)
            progress_callback: Called after each subtask with (task, result)
            event_queue:       queue.Queue for SSE streaming — push dicts with "type" key
            continuous:        Retry the full goal until success or max_retries exhausted
            max_retries:       Max retry attempts when continuous=True
        """
        retries_left = max_retries if continuous else 0
        attempt = 0

        while True:
            attempt += 1
            result = self._run_goal_once(
                goal=goal,
                session_id=session_id,
                progress_callback=progress_callback,
                event_queue=event_queue,
            )
            if result.success or retries_left <= 0:
                return result
            retries_left -= 1
            self._push_event(event_queue, "retry", {
                "attempt": attempt,
                "max": max_retries,
                "message": f"Goal not fully complete — retrying ({attempt}/{max_retries})",
            })
            self._log(f"Continuous retry {attempt}/{max_retries}...", "warning")
            # Re-use same session for context continuity
            session_id = result.session_id

    def _run_goal_once(
        self,
        goal: str,
        session_id: Optional[str] = None,
        progress_callback: Optional[Callable] = None,
        event_queue=None,
    ) -> "AgentResult":
        """Single execution pass of the goal — plan → execute → commit → store."""
        start = time.time()
        self._log("\n" + "="*60)
        self._log("GOAL: " + goal)
        self._log("="*60)

        # Session
        if not session_id and self.memory:
            session_id = self.memory.create_session("agent: " + goal[:60])
        session_id = session_id or str(uuid.uuid4())

        # Plan
        self._log("\n[1/4] PLANNING...")
        self._push_event(event_queue, "planning", {"message": "Generating plan..."})
        plan = self.planner.plan(goal, project_root=self.project_root)
        self._active_plan = plan
        self._log("Plan: " + str(plan.total_tasks) + " tasks")
        for i, t in enumerate(plan.tasks):
            self._log("  " + str(i+1) + ". " + t.title + " [" + t.task_type.name + "]")

        # Push plan to SSE consumers
        self._push_event(event_queue, "plan", {
            "total": plan.total_tasks,
            "tasks": [
                {"order": t.order, "title": t.title, "type": t.task_type.name}
                for t in plan.tasks
            ],
        })

        files_created = []
        notes = []

        # Execute tasks in dependency order
        self._log("\n[2/4] EXECUTING...")
        max_rounds = plan.total_tasks * 3  # prevent infinite loops
        round_count = 0

        while not plan.is_complete and round_count < max_rounds:
            round_count += 1
            ready = plan.get_ready_tasks()

            if not ready:
                pending = [t for t in plan.tasks if t.status == "pending"]
                if pending:
                    self._log("STUCK: pending tasks have unmet dependencies — skipping", "warning")
                    for t in pending:
                        t.status = "skipped"
                break

            for task in ready:
                task.status = "running"
                self._log("\n  → [" + str(task.order+1) + "/" + str(plan.total_tasks) + "] " + task.title)
                self._push_event(event_queue, "task_start", {
                    "order": task.order,
                    "title": task.title,
                })

                task_start = time.time()
                task_context = plan.build_context_for_task(task)
                task.context_from_previous = task_context

                full_task_desc = task.to_prompt_context()
                task_result = self.loop.run(
                    task=full_task_desc,
                    session_id=session_id,
                )

                task.duration_seconds = time.time() - task_start

                if task_result.success:
                    task.status = "done"
                    task.result = task_result.output or task_result.code[:200]
                    files_created.extend(task_result.files_written)
                    self._log("    ✓ " + task.title + " (" + str(round(task.duration_seconds, 1)) + "s)")
                    self._push_event(event_queue, "task_done", {
                        "order": task.order,
                        "title": task.title,
                        "duration": round(task.duration_seconds, 1),
                    })
                else:
                    task.status = "failed"
                    task.error = task_result.error
                    self._log("    ✗ " + task.title + " — " + (task_result.error or "unknown")[:80], "warning")
                    notes.append("FAILED: " + task.title + " — " + (task_result.error or "")[:100])
                    self._push_event(event_queue, "task_fail", {
                        "order": task.order,
                        "title": task.title,
                        "duration": round(task.duration_seconds, 1),
                        "error": (task_result.error or "")[:200],
                    })

                if progress_callback:
                    try:
                        progress_callback(task, task_result)
                    except Exception:
                        pass

        # Auto-commit
        committed = False
        commit_hash = ""
        if self.auto_commit and plan.completed_tasks > 0:
            self._log("\n[3/4] AUTO-COMMITTING...")
            try:
                git_result = self.git.auto_commit(goal)
                if git_result.success:
                    committed = True
                    # Get latest commit hash
                    log_result = self.git.log(n=1)
                    if log_result.success and log_result.output:
                        commit_hash = log_result.output.split()[0] if log_result.output else ""
                    self._log("  ✓ Committed: " + commit_hash[:8])
                else:
                    self._log("  Nothing to commit or git error", "debug")
            except Exception as e:
                logger.warning("[AutonomousAgent] Auto-commit failed: " + str(e))

        # Store to memory
        self._log("\n[4/4] STORING RESULTS...")
        duration = time.time() - start
        success = plan.completed_tasks >= (plan.total_tasks * 0.7)  # 70%+ tasks done = success

        if self.memory:
            try:
                from backend.memory_engine import MemoryRecord
                record = MemoryRecord(
                    task="agent goal: " + goal[:80],
                    session_id=session_id,
                    plan=plan.summary(),
                    result=plan.summary(),
                    success=success,
                    fix_attempts=0,
                )
                self.memory.store(record)
                if self.memory and session_id:
                    self.memory.close_session(
                        session_id,
                        status="completed" if success else "partial"
                    )
            except Exception as e:
                logger.warning("[AutonomousAgent] Memory store failed: " + str(e))

        result = AgentResult(
            goal=goal,
            session_id=session_id,
            plan_id=plan.id,
            success=success,
            tasks_completed=plan.completed_tasks,
            tasks_failed=plan.failed_tasks,
            total_tasks=plan.total_tasks,
            duration_seconds=duration,
            files_created=list(set(files_created)),
            git_committed=committed,
            commit_hash=commit_hash,
            notes=notes,
        )

        self._log("\n" + "="*60)
        self._log(result.summary())
        self._log("="*60 + "\n")
        return result

    def get_active_plan(self):
        """Return the currently executing plan (for streaming progress)."""
        return self._active_plan

    # ── Utilities ─────────────────────────────

    def _push_event(self, event_queue, event_type: str, data: dict):
        """Push an SSE event dict to the queue if one is connected."""
        if event_queue is not None:
            try:
                event_queue.put({"type": event_type, **data})
            except Exception:
                pass

    def _log(self, msg: str, level: str = "info"):
        if not self.verbose:
            return
        getattr(logger, level, logger.info)("[AutonomousAgent] " + msg)
        print("[AutoX-Agent] " + msg)


# ─────────────────────────────────────────────
#  Factory
# ─────────────────────────────────────────────

def build_autonomous_agent(
    project_root: str = ".",
    ollama_base: str = "http://localhost:11434",
    model: str = "deepseek-coder",
    workspace_dir: str = "workspace",
    auto_commit: bool = True,
) -> AutonomousAgent:
    """
    Factory: wire up a complete AutonomousAgent.

    Called from api_gateway.py for /api/agent/run endpoint.
    """
    from backend.llm_client import LLMClient
    from backend.memory_engine import MemoryEngine
    from backend.vector_memory import VectorMemory

    llm = LLMClient(base_url=ollama_base, model=model)
    memory = MemoryEngine()

    vector = None
    try:
        v = VectorMemory()
        vector = v if v.available else None
    except Exception:
        pass

    return AutonomousAgent(
        llm_client=llm.generate,
        memory_engine=memory,
        vector_memory=vector,
        project_root=project_root,
        workspace_dir=workspace_dir,
        auto_commit=auto_commit,
    )
