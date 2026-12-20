import logging
import os
import subprocess
import sys
import time
import traceback
import uuid
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any, Callable, Dict, List, Optional

logger = logging.getLogger(__name__)


@dataclass
class TaskResult:
    task: str
    session_id: str
    record_id: str
    success: bool
    output: str = ""
    error: str = ""
    code: str = ""
    fix_attempts: int = 0
    files_written: List[str] = field(default_factory=list)
    duration_seconds: float = 0.0
    strategy: str = ""

    def summary(self) -> str:
        status = "SUCCESS" if self.success else "FAILED"
        return status + " | task=" + self.task[:60] + " | attempts=" + str(self.fix_attempts) + " | duration=" + str(round(self.duration_seconds, 1)) + "s"


@dataclass
class LoopConfig:
    workspace_dir: str = "workspace"
    max_fix_attempts: int = 3
    execution_timeout: int = 30
    enable_vector_memory: bool = True
    verbose: bool = True
    save_artifacts: bool = True
    auto_commit: bool = False
    python_executable: str = sys.executable


class AutonomousLoop:
    def __init__(self, llm_client, memory_engine=None, vector_memory=None, planner=None, config=None):
        self.llm = llm_client
        self.memory = memory_engine
        self.vector = vector_memory
        self.planner = planner
        self.config = config or LoopConfig()
        from backend.code_generator import CodeGenerator
        from backend.self_heal_engine import SelfHealEngine
        self.generator = CodeGenerator(llm_client=llm_client, vector_memory=vector_memory, memory_engine=memory_engine)
        self.healer = SelfHealEngine(llm_client=llm_client, memory_engine=memory_engine, vector_memory=vector_memory)
        Path(self.config.workspace_dir).mkdir(parents=True, exist_ok=True)
        logger.info("[AutonomousLoop] Initialized")

    def run(self, task: str, session_id=None) -> TaskResult:
        start = time.time()
        if not session_id and self.memory:
            session_id = self.memory.create_session(task)
        session_id = session_id or str(uuid.uuid4())
        self._log("=" * 60)
        self._log("TASK: " + task)
        self._log("Session: " + session_id[:8] + "...")
        self._log("=" * 60)
        plan = self._plan(task, session_id)
        self._log("PLAN:\n" + plan)
        from backend.memory_engine import MemoryRecord
        record = MemoryRecord(task=task, session_id=session_id, plan=plan)
        if self.memory:
            self.memory.store(record)
        self._log("GENERATING CODE...")
        gen_result = self.generator.generate(task=task, context=plan, session_context=self._get_session_context(session_id))
        if not gen_result.success or not gen_result.primary_code:
            error_msg = gen_result.error or "Code generation returned empty result"
            self._log("CODE GENERATION FAILED: " + error_msg, level="error")
            if self.memory:
                self.memory.update_result(record.id, "", False, error_msg)
            return TaskResult(task=task, session_id=session_id, record_id=record.id, success=False, error=error_msg, duration_seconds=time.time() - start)
        code = gen_result.primary_code
        self._log("CODE GENERATED (" + str(len(code)) + " chars)")
        if self.memory:
            self.memory.update_code(record.id, code)
        current_code = code
        fix_attempts = 0
        final_output = ""
        final_error = ""
        success = False
        workspace_file = ""
        for fix_round in range(self.config.max_fix_attempts + 1):
            if fix_round > 0:
                self._log("--- SELF-HEALING (attempt " + str(fix_round) + "/" + str(self.config.max_fix_attempts) + ") ---")
            workspace_file = self._write_to_workspace(current_code, task, session_id)
            self._log("EXECUTING: " + workspace_file)
            output, exec_error, timed_out = self._execute(workspace_file)
            if exec_error or timed_out:
                error_detail = "[TIMEOUT]" if timed_out else exec_error
                self._log("EXECUTION ERROR:\n" + error_detail[:400], level="warning")
                if fix_round >= self.config.max_fix_attempts:
                    self._log("MAX FIX ATTEMPTS REACHED", level="error")
                    final_error = error_detail
                    break
                heal_result = self.healer.heal(code=current_code, error=error_detail, task=task, max_attempts=1, record_id=record.id)
                if heal_result.success and heal_result.fixed_code:
                    self._log("HEALED via " + heal_result.strategy_used)
                    current_code = heal_result.fixed_code
                    fix_attempts = fix_round
                    if self.memory:
                        self.memory.update_code(record.id, current_code)
                else:
                    self._log("HEAL FAILED - retrying generation", level="warning")
                    regen = self.generator.generate(task=task, context=plan + "\n\nPrevious attempt failed with: " + error_detail[:300])
                    if regen.success and regen.primary_code:
                        current_code = regen.primary_code
                        fix_attempts = fix_round
            else:
                final_output = output
                success = True
                fix_attempts = fix_round
                self._log("TASK COMPLETED SUCCESSFULLY")

                self._log("Fix attempts: " + str(fix_attempts))
                self._log("Output: " + output[:200])
                break
        duration = time.time() - start
        files_written = [workspace_file] if workspace_file else []
        if self.memory:
            self.memory.update_result(record_id=record.id, result=final_output or final_error, success=success, error=final_error if not success else None, fix_attempts=fix_attempts)
            if self.config.save_artifacts:
                self.memory.store_artifact(record.id, self._task_to_filename(task), current_code)
        if self.vector and success:
            self.vector.store_task(task=task, record_id=record.id, session_id=session_id, success=True, code=current_code)
            self.vector.store_code(filename=self._task_to_filename(task), code=current_code, record_id=record.id)
        result = TaskResult(task=task, session_id=session_id, record_id=record.id, success=success, output=final_output, error=final_error, code=current_code, fix_attempts=fix_attempts, files_written=files_written, duration_seconds=duration, strategy=gen_result.strategy)
        self._log("RESULT: " + result.summary())
        return result

    def run_continuous(self, tasks, session_id=None):
        if not session_id and self.memory:
            session_id = self.memory.create_session("Multi-task: " + tasks[0][:40])
        results = []
        for i, task in enumerate(tasks, 1):
            self._log("[" + str(i) + "/" + str(len(tasks)) + "] " + task)
            result = self.run(task, session_id=session_id)
            results.append(result)
        if self.memory and session_id:
            self.memory.close_session(session_id, status="completed" if all(r.success for r in results) else "partial")
        return results

    def _plan(self, task, session_id):
        if self.planner:
            try:
                return self.planner(task, self._get_session_context(session_id))
            except Exception as e:
                logger.warning("[AutonomousLoop] Planner failed: " + str(e))
        session_context = self._get_session_context(session_id)
        history_block = ("SESSION HISTORY:\n" + session_context + "\n") if session_context else ""
        prompt = ("You are AutoX planning module.\n\nTASK: " + task + "\n\n" + history_block + "Create a brief 5-10 line technical plan.\nPLAN:")
        try:
            return self.llm(prompt).strip()
        except Exception as e:
            logger.error("[AutonomousLoop] Planning failed: " + str(e))
            return "Implement: " + task

    def _execute(self, filepath):
        try:
            proc = subprocess.run([self.config.python_executable, filepath], capture_output=True, text=True, timeout=self.config.execution_timeout)
            if proc.returncode == 0:
                return proc.stdout, "", False
            return proc.stdout, proc.stderr or proc.stdout or "Exit code " + str(proc.returncode), False
        except subprocess.TimeoutExpired:
            return "", "Execution timed out after " + str(self.config.execution_timeout) + "s", True
        except Exception as e:
            return "", "Execution error: " + str(e), False

    def _write_to_workspace(self, code, task, session_id):
        filename = self._task_to_filename(task)
        workspace_path = Path(self.config.workspace_dir)
        workspace_path.mkdir(parents=True, exist_ok=True)
        filepath = workspace_path.resolve() / filename
        filepath.write_text(code, encoding="utf-8")
        return str(filepath)

    @staticmethod
    def _task_to_filename(task):
        import re
        words = task.lower().split()[:6]
        slug = "_".join(re.sub(r"[^a-z0-9]", "", w) for w in words if w)
        slug = re.sub(r"_+", "_", slug).strip("_") or "task"
        return slug + ".py"

    def _get_session_context(self, session_id):
        if not self.memory or not session_id:
            return ""
        try:
            return self.memory.build_context_summary(session_id)
        except Exception:
            return ""

    def _log(self, message, level="info"):
        if not self.config.verbose:
            return
        getattr(logger, level, logger.info)("[AutonomousLoop] " + message)
        print("[AutoX] " + message)


def build_autonomous_loop(ollama_base="http://localhost:11434", model="llama3", workspace_dir="workspace", max_fix_attempts=3, execution_timeout=30, enable_vector_memory=True):
    from backend.llm_client import LLMClient
    from backend.memory_engine import MemoryEngine
    from backend.vector_memory import VectorMemory
    llm = LLMClient(base_url=ollama_base, model=model)
    memory = MemoryEngine()
    vector = None
    if enable_vector_memory:
        vector = VectorMemory()
        if not vector.available:
            logger.warning("[build_loop] VectorMemory unavailable - pip install chromadb")
            vector = None
    config = LoopConfig(workspace_dir=workspace_dir, max_fix_attempts=max_fix_attempts, execution_timeout=execution_timeout, enable_vector_memory=enable_vector_memory)
    return AutonomousLoop(llm_client=llm.generate, memory_engine=memory, vector_memory=vector, config=config)
