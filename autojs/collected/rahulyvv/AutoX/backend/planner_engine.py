"""
AutoX Planner Engine — Real task decomposition.

Breaks high-level goals into executable subtasks with:
  - Dependency ordering (task A must complete before task B)
  - File mapping (which files each subtask touches)
  - Validation criteria (how to know the subtask succeeded)
  - Context passing (output of task N → input of task N+1)
  - Retry budget per subtask

Replaces the primitive single-prompt planning.
This is the brain that makes AutoX act like a real engineer
who plans before coding.

Architecture:
  PlannerEngine.plan(goal) → ExecutionPlan
  ExecutionPlan.tasks       → List[SubTask]
  SubTask.context           → what previous tasks produced
  SubTask.validation        → how to verify success
"""

import json
import logging
import re
import time
import uuid
from dataclasses import dataclass, field
from enum import Enum, auto
from typing import Callable, Dict, List, Optional

logger = logging.getLogger(__name__)


# ─────────────────────────────────────────────
#  Data Models
# ─────────────────────────────────────────────

class TaskType(Enum):
    CODE_GENERATION  = auto()   # generate a new file
    CODE_MODIFICATION = auto()  # modify existing file
    EXECUTION        = auto()   # run a file or command
    TESTING          = auto()   # test something
    RESEARCH         = auto()   # search / gather info
    FILE_OPERATION   = auto()   # copy, move, create dir
    GIT_OPERATION    = auto()   # commit, branch, etc.
    VALIDATION       = auto()   # verify a condition


@dataclass
class SubTask:
    id: str
    title: str
    description: str
    task_type: TaskType
    order: int
    depends_on: List[str] = field(default_factory=list)  # task IDs
    target_files: List[str] = field(default_factory=list)
    validation_criteria: str = ""
    context_from_previous: str = ""
    estimated_complexity: str = "low"  # low / medium / high
    retry_budget: int = 2
    metadata: Dict = field(default_factory=dict)

    # Runtime state
    status: str = "pending"   # pending / running / done / failed / skipped
    result: str = ""
    error: str = ""
    duration_seconds: float = 0.0

    def to_prompt_context(self) -> str:
        lines = [
            "SUBTASK: " + self.title,
            "DESCRIPTION: " + self.description,
        ]
        if self.target_files:
            lines.append("TARGET FILES: " + ", ".join(self.target_files))
        if self.validation_criteria:
            lines.append("SUCCESS WHEN: " + self.validation_criteria)
        if self.context_from_previous:
            lines.append("CONTEXT FROM PREVIOUS STEPS:\n" + self.context_from_previous)
        return "\n".join(lines)


@dataclass
class ExecutionPlan:
    id: str
    goal: str
    tasks: List[SubTask]
    project_type: str = "python"
    estimated_files: List[str] = field(default_factory=list)
    notes: str = ""
    created_at: float = field(default_factory=time.time)

    @property
    def total_tasks(self) -> int:
        return len(self.tasks)

    @property
    def completed_tasks(self) -> int:
        return sum(1 for t in self.tasks if t.status == "done")

    @property
    def failed_tasks(self) -> int:
        return sum(1 for t in self.tasks if t.status == "failed")

    @property
    def is_complete(self) -> bool:
        return all(t.status in ("done", "skipped") for t in self.tasks)

    @property
    def progress_pct(self) -> int:
        if not self.tasks:
            return 0
        return int((self.completed_tasks / self.total_tasks) * 100)

    def get_ready_tasks(self) -> List[SubTask]:
        """Return tasks whose dependencies are all done."""
        done_ids = {t.id for t in self.tasks if t.status == "done"}
        return [
            t for t in self.tasks
            if t.status == "pending"
            and all(dep in done_ids for dep in t.depends_on)
        ]

    def get_task(self, task_id: str) -> Optional[SubTask]:
        return next((t for t in self.tasks if t.id == task_id), None)

    def build_context_for_task(self, task: SubTask) -> str:
        """Build context string from results of dependency tasks."""
        parts = []
        for dep_id in task.depends_on:
            dep = self.get_task(dep_id)
            if dep and dep.result:
                parts.append("[" + dep.title + " output]:")
                parts.append(dep.result[:500])
        return "\n".join(parts)

    def summary(self) -> str:
        lines = [
            "Plan: " + self.goal[:60],
            "Tasks: " + str(self.total_tasks) + " | Done: " + str(self.completed_tasks) +
            " | Failed: " + str(self.failed_tasks),
            "Progress: " + str(self.progress_pct) + "%",
        ]
        for t in self.tasks:
            icon = {"done": "✓", "failed": "✗", "running": "→", "pending": "○", "skipped": "~"}.get(t.status, "?")
            lines.append("  " + icon + " [" + str(t.order) + "] " + t.title)
        return "\n".join(lines)

    def to_dict(self) -> Dict:
        return {
            "id": self.id,
            "goal": self.goal,
            "project_type": self.project_type,
            "total_tasks": self.total_tasks,
            "completed": self.completed_tasks,
            "failed": self.failed_tasks,
            "progress_pct": self.progress_pct,
            "is_complete": self.is_complete,
            "estimated_files": self.estimated_files,
            "tasks": [
                {
                    "id": t.id,
                    "title": t.title,
                    "description": t.description,
                    "type": t.task_type.name,
                    "order": t.order,
                    "status": t.status,
                    "depends_on": t.depends_on,
                    "target_files": t.target_files,
                    "validation": t.validation_criteria,
                    "result": t.result[:200] if t.result else "",
                    "error": t.error[:200] if t.error else "",
                }
                for t in self.tasks
            ],
        }


# ─────────────────────────────────────────────
#  Planner Engine
# ─────────────────────────────────────────────

class PlannerEngine:
    """
    Decomposes high-level goals into ordered, validated subtasks.

    Two planning modes:
      1. LLM-driven: ask codellama to decompose the goal (best quality)
      2. Rule-based: use heuristics for common project types (fast fallback)

    Usage:
        planner = PlannerEngine(llm_client=llm.generate)
        plan = planner.plan("build a Flask REST API with SQLite and auth")
        for task in plan.get_ready_tasks():
            execute(task)
            plan.get_task(task.id).status = "done"
    """

    def __init__(self, llm_client: Optional[Callable] = None):
        self.llm = llm_client

    def plan(self, goal: str, project_root: str = ".") -> ExecutionPlan:
        """Decompose a goal into an execution plan."""
        logger.info("[PlannerEngine] Planning: " + goal[:80])

        # Try LLM planning first
        if self.llm:
            plan = self._llm_plan(goal)
            if plan and len(plan.tasks) > 0:
                logger.info("[PlannerEngine] LLM plan: " + str(len(plan.tasks)) + " tasks")
                return plan

        # Fallback to rule-based
        plan = self._rule_based_plan(goal)
        logger.info("[PlannerEngine] Rule-based plan: " + str(len(plan.tasks)) + " tasks")
        return plan

    # ── LLM Planning ──────────────────────────

    def _llm_plan(self, goal: str) -> Optional[ExecutionPlan]:
        """Ask LLM to decompose goal into subtasks."""
        prompt = (
            "You are AutoX, an autonomous AI software engineer.\n\n"
            "GOAL: " + goal + "\n\n"
            "Decompose this goal into 3-6 sequential subtasks.\n"
            "For each task, provide:\n\n"
            "TASK: <number>. <title>\n"
            "TYPE: code_generation | code_modification | execution | testing | file_operation\n"
            "FILES: <comma-separated filenames>\n"
            "DEPENDS: <comma-separated task numbers, or 'none'>\n"
            "VALIDATE: <one line — how to know this task succeeded>\n"
            "DESC: <one line description>\n"
            "---\n\n"
            "RULES:\n"
            "- Order tasks so dependencies come first\n"
            "- Keep each task small and focused\n"
            "- Always end with a validation/test task\n"
            "- Use realistic Python filenames\n\n"
            "BEGIN PLAN:"
        )

        try:
            response = self.llm(prompt)
            return self._parse_llm_plan(goal, response)
        except Exception as e:
            logger.error("[PlannerEngine] LLM planning failed: " + str(e))
            return None

    def _parse_llm_plan(self, goal: str, response: str) -> Optional[ExecutionPlan]:
        """Parse LLM plan response into ExecutionPlan."""
        tasks = []
        blocks = response.split("---")
        order = 0

        for block in blocks:
            block = block.strip()
            if not block:
                continue

            title = ""
            task_type = TaskType.CODE_GENERATION
            files = []
            depends = []
            validate = ""
            desc = ""
            task_num = str(order + 1)

            for line in block.splitlines():
                line = line.strip()
                if line.startswith("TASK:"):
                    raw = line.replace("TASK:", "").strip()
                    # Extract number prefix like "1. title"
                    m = re.match(r"^(\d+)\.\s+(.+)", raw)
                    if m:
                        task_num = m.group(1)
                        title = m.group(2)
                    else:
                        title = raw
                elif line.startswith("TYPE:"):
                    type_str = line.replace("TYPE:", "").strip().lower()
                    type_map = {
                        "code_generation": TaskType.CODE_GENERATION,
                        "code_modification": TaskType.CODE_MODIFICATION,
                        "execution": TaskType.EXECUTION,
                        "testing": TaskType.TESTING,
                        "file_operation": TaskType.FILE_OPERATION,
                        "git_operation": TaskType.GIT_OPERATION,
                        "validation": TaskType.VALIDATION,
                    }
                    task_type = type_map.get(type_str, TaskType.CODE_GENERATION)
                elif line.startswith("FILES:"):
                    raw_files = line.replace("FILES:", "").strip()
                    files = [f.strip() for f in raw_files.split(",") if f.strip() and f.strip() != "none"]
                elif line.startswith("DEPENDS:"):
                    raw_deps = line.replace("DEPENDS:", "").strip()
                    if raw_deps.lower() != "none":
                        depends = [d.strip() for d in raw_deps.split(",") if d.strip()]
                elif line.startswith("VALIDATE:"):
                    validate = line.replace("VALIDATE:", "").strip()
                elif line.startswith("DESC:"):
                    desc = line.replace("DESC:", "").strip()

            if title:
                task_id = "task_" + task_num
                resolved_deps = ["task_" + d for d in depends if d.isdigit()]
                tasks.append(SubTask(
                    id=task_id,
                    title=title,
                    description=desc or title,
                    task_type=task_type,
                    order=order,
                    depends_on=resolved_deps,
                    target_files=files,
                    validation_criteria=validate,
                ))
                order += 1

        if not tasks:
            return None

        all_files = []
        for t in tasks:
            all_files.extend(t.target_files)

        return ExecutionPlan(
            id=str(uuid.uuid4())[:8],
            goal=goal,
            tasks=tasks,
            estimated_files=list(set(all_files)),
        )

    # ── Rule-based Planning ───────────────────

    def _rule_based_plan(self, goal: str) -> ExecutionPlan:
        """Fast heuristic planner for common project types."""
        goal_lower = goal.lower()

        if "flask" in goal_lower or "api" in goal_lower or "rest" in goal_lower:
            return self._flask_api_plan(goal)
        elif "cli" in goal_lower or "command line" in goal_lower:
            return self._cli_plan(goal)
        elif "scraper" in goal_lower or "crawl" in goal_lower:
            return self._scraper_plan(goal)
        elif "game" in goal_lower or "pygame" in goal_lower:
            return self._game_plan(goal)
        else:
            return self._generic_plan(goal)

    def _flask_api_plan(self, goal: str) -> ExecutionPlan:
        t1 = SubTask(id="task_1", title="Create main Flask app", order=0,
            task_type=TaskType.CODE_GENERATION,
            description="Create app.py with Flask setup, routes, and SQLite database",
            target_files=["app.py"], depends_on=[],
            validation_criteria="app.py exists and has Flask routes defined")
        t2 = SubTask(id="task_2", title="Create requirements.txt", order=1,
            task_type=TaskType.FILE_OPERATION,
            description="Create requirements.txt with flask, flask-sqlalchemy",
            target_files=["requirements.txt"], depends_on=["task_1"],
            validation_criteria="requirements.txt lists all dependencies")
        t3 = SubTask(id="task_3", title="Validate API runs", order=2,
            task_type=TaskType.VALIDATION,
            description="Verify the Flask app starts without errors",
            target_files=["app.py"], depends_on=["task_1", "task_2"],
            validation_criteria="python app.py runs without import errors")
        return ExecutionPlan(id=str(uuid.uuid4())[:8], goal=goal,
            tasks=[t1, t2, t3], project_type="flask",
            estimated_files=["app.py", "requirements.txt"])

    def _cli_plan(self, goal: str) -> ExecutionPlan:
        t1 = SubTask(id="task_1", title="Create CLI script", order=0,
            task_type=TaskType.CODE_GENERATION,
            description="Create main CLI script with argument parsing",
            target_files=["main.py"], depends_on=[],
            validation_criteria="main.py runs without errors")
        t2 = SubTask(id="task_2", title="Add help documentation", order=1,
            task_type=TaskType.CODE_MODIFICATION,
            description="Add docstrings and --help support",
            target_files=["main.py"], depends_on=["task_1"],
            validation_criteria="python main.py --help shows usage")
        return ExecutionPlan(id=str(uuid.uuid4())[:8], goal=goal,
            tasks=[t1, t2], project_type="cli",
            estimated_files=["main.py"])

    def _scraper_plan(self, goal: str) -> ExecutionPlan:
        t1 = SubTask(id="task_1", title="Create scraper script", order=0,
            task_type=TaskType.CODE_GENERATION,
            description="Create web scraper using requests and beautifulsoup4",
            target_files=["scraper.py"], depends_on=[],
            validation_criteria="scraper.py imports succeed and scrape function defined")
        t2 = SubTask(id="task_2", title="Add data export", order=1,
            task_type=TaskType.CODE_MODIFICATION,
            description="Add CSV/JSON export of scraped data",
            target_files=["scraper.py"], depends_on=["task_1"],
            validation_criteria="scraper.py exports data to file")
        return ExecutionPlan(id=str(uuid.uuid4())[:8], goal=goal,
            tasks=[t1, t2], project_type="scraper")

    def _game_plan(self, goal: str) -> ExecutionPlan:
        t1 = SubTask(id="task_1", title="Create game script", order=0,
            task_type=TaskType.CODE_GENERATION,
            description="Create pygame game with main loop, display, and game logic",
            target_files=["game.py"], depends_on=[],
            validation_criteria="game.py imports pygame and has main game loop")
        return ExecutionPlan(id=str(uuid.uuid4())[:8], goal=goal,
            tasks=[t1], project_type="pygame")

    def _generic_plan(self, goal: str) -> ExecutionPlan:
        t1 = SubTask(id="task_1", title="Generate solution", order=0,
            task_type=TaskType.CODE_GENERATION,
            description=goal, target_files=["main.py"], depends_on=[],
            validation_criteria="main.py runs without errors")
        t2 = SubTask(id="task_2", title="Validate and test", order=1,
            task_type=TaskType.VALIDATION,
            description="Run and verify the generated code works",
            target_files=["main.py"], depends_on=["task_1"],
            validation_criteria="code executes successfully and produces expected output")
        return ExecutionPlan(id=str(uuid.uuid4())[:8], goal=goal,
            tasks=[t1, t2], project_type="python")

    # ── Utilities ─────────────────────────────

    def refine_plan(self, plan: ExecutionPlan, feedback: str) -> ExecutionPlan:
        """Refine a plan based on execution feedback (e.g. a task failed)."""
        if not self.llm:
            return plan
        prompt = (
            "You are AutoX. This plan had issues:\n\n"
            + plan.summary() + "\n\n"
            "FEEDBACK: " + feedback + "\n\n"
            "Suggest what to fix. Return adjusted tasks in the same format.\n"
            "BEGIN ADJUSTED PLAN:"
        )
        try:
            response = self.llm(prompt)
            refined = self._parse_llm_plan(plan.goal, response)
            if refined and len(refined.tasks) > 0:
                return refined
        except Exception as e:
            logger.error("[PlannerEngine] Refinement failed: " + str(e))
        return plan
