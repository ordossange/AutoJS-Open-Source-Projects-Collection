"""
AutoX API Gateway — Flask REST API.

Exposes the autonomous agent loop, memory, and status via HTTP.
Designed for both the frontend dashboard and external integrations.

Endpoints:
  POST /api/run          — Execute a task autonomously
  POST /api/run/stream   — Execute with SSE streaming
  GET  /api/status       — Agent health + memory stats
  GET  /api/sessions     — List all sessions
  GET  /api/session/<id> — Session history
  GET  /api/memory/recent — Recent task history
  GET  /api/memory/search — Search task memory
  GET  /api/stats        — Full stats (memory + vector)
  POST /api/fix          — Submit code + error for self-healing only
  GET  /api/models       — List available Ollama models
  GET  /api/health       — Ollama connection health check
"""

import sys
import os
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

import json
import logging
import queue as _queue
import threading
import time
import traceback
from typing import Any, Dict

from flask import Flask, Response, jsonify, request, stream_with_context
from flask_cors import CORS

logger = logging.getLogger(__name__)

# ─────────────────────────────────────────────
#  App Factory
# ─────────────────────────────────────────────

def create_app(
        ollama_base: str = "http://localhost:11434",
        model: str = "deepseek-coder",
        workspace_dir: str = "workspace",
        max_fix_attempts: int = 3,
        execution_timeout: int = 30,
        enable_vector_memory: bool = True,
        debug: bool = False,
) -> Flask:
    """
    Create and configure the Flask application.
    Wire up all dependencies here — nothing is global.
    """
    app = Flask(__name__)
    CORS(app)  # Allow frontend on different port

    # Wire dependencies
    from backend.autonomous_loop import build_autonomous_loop
    from backend.llm_client import LLMClient
    from backend.memory_engine import MemoryEngine
    from backend.session_manager import get_session_manager

    llm_client = LLMClient(base_url=ollama_base, model=model)
    memory = MemoryEngine()
    session_mgr = get_session_manager()

    loop = build_autonomous_loop(
        ollama_base=ollama_base,
        model=model,
        workspace_dir=workspace_dir,
        max_fix_attempts=max_fix_attempts,
        execution_timeout=execution_timeout,
        enable_vector_memory=enable_vector_memory,
    )

    # ── Task Execution ────────────────────────

    @app.route("/api/run", methods=["POST"])
    def run_task():
        data = request.get_json(silent=True) or {}
        task = (data.get("task") or "").strip()
        session_id = data.get("session_id")

        if not task:
            return jsonify({"error": "task is required"}), 400

        logger.info(f"[API] /api/run task='{task[:80]}'")

        try:
            result = loop.run(task, session_id=session_id)
            return jsonify({
                "success": result.success,
                "task": result.task,
                "session_id": result.session_id,
                "record_id": result.record_id,
                "output": result.output,
                "error": result.error,
                "code": result.code,
                "fix_attempts": result.fix_attempts,
                "files_written": result.files_written,
                "duration_seconds": result.duration_seconds,
                "strategy": result.strategy,
            })
        except Exception as e:
            logger.error(f"[API] /api/run failed: {e}\n{traceback.format_exc()}")
            return jsonify({"error": str(e), "success": False}), 500

    @app.route("/api/run/stream", methods=["POST"])
    def run_task_stream():
        data = request.get_json(silent=True) or {}
        task = (data.get("task") or "").strip()
        session_id = data.get("session_id")

        if not task:
            return jsonify({"error": "task is required"}), 400

        def generate():
            def send_event(event_type: str, payload: Dict[str, Any]) -> str:
                return f"data: {json.dumps({'type': event_type, **payload})}\n\n"

            yield send_event("start", {"task": task, "timestamp": time.time()})

            try:
                yield send_event("planning", {"message": "Generating plan..."})
                result = loop.run(task, session_id=session_id)

                if result.success:
                    yield send_event("success", {
                        "output": result.output,
                        "code": result.code,
                        "fix_attempts": result.fix_attempts,
                        "duration_seconds": result.duration_seconds,
                        "record_id": result.record_id,
                        "session_id": result.session_id,
                    })
                else:
                    yield send_event("failure", {
                        "error": result.error,
                        "code": result.code,
                        "fix_attempts": result.fix_attempts,
                        "duration_seconds": result.duration_seconds,
                    })

            except Exception as e:
                yield send_event("error", {"message": str(e)})

            yield send_event("done", {"timestamp": time.time()})

        return Response(
            stream_with_context(generate()),
            mimetype="text/event-stream",
            headers={"Cache-Control": "no-cache", "X-Accel-Buffering": "no"},
        )

    @app.route("/api/run/batch", methods=["POST"])
    def run_batch():
        data = request.get_json(silent=True) or {}
        tasks = data.get("tasks", [])
        if not tasks or not isinstance(tasks, list):
            return jsonify({"error": "tasks must be a non-empty list"}), 400

        tasks = [str(t).strip() for t in tasks if t]
        try:
            results = loop.run_continuous(tasks)
            return jsonify({
                "total": len(results),
                "successful": sum(1 for r in results if r.success),
                "results": [
                    {
                        "task": r.task,
                        "success": r.success,
                        "record_id": r.record_id,
                        "fix_attempts": r.fix_attempts,
                        "duration_seconds": r.duration_seconds,
                        "error": r.error if not r.success else None,
                    }
                    for r in results
                ],
            })
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    # ── Self-Heal Only ────────────────────────

    @app.route("/api/fix", methods=["POST"])
    def fix_code():
        data = request.get_json(silent=True) or {}
        code = data.get("code", "")
        error = data.get("error", "")
        task = data.get("task", "Fix the code")

        if not code:
            return jsonify({"error": "code is required"}), 400

        from backend.self_heal_engine import SelfHealEngine
        healer = SelfHealEngine(llm_client=llm_client.generate, memory_engine=memory)
        result = healer.heal(
            code=code, error=error, task=task,
            max_attempts=data.get("max_attempts", 3),
        )
        return jsonify({
            "success": result.success,
            "fixed_code": result.fixed_code,
            "strategy_used": result.strategy_used,
            "error_class": result.error_class.name,
            "attempts": result.attempts,
            "notes": result.notes,
        })

    # ── Memory ────────────────────────────────

    @app.route("/api/memory/recent", methods=["GET"])
    def memory_recent():
        limit = int(request.args.get("limit", 20))
        success_only = request.args.get("success_only", "false").lower() == "true"
        records = memory.get_recent(limit=limit, success_only=success_only)
        return jsonify([_record_to_dict(r) for r in records])

    @app.route("/api/memory/search", methods=["GET"])
    def memory_search():
        keyword = request.args.get("q", "").strip()
        if not keyword:
            return jsonify({"error": "q parameter required"}), 400
        records = memory.search_by_task(keyword, limit=int(request.args.get("limit", 10)))
        return jsonify([_record_to_dict(r) for r in records])

    @app.route("/api/memory/<record_id>", methods=["GET"])
    def memory_record(record_id):
        record = memory.get_record(record_id)
        if not record:
            return jsonify({"error": "Record not found"}), 404
        d = _record_to_dict(record)
        d["artifacts"] = [
            {"filename": a.filename, "content": a.content, "language": a.language}
            for a in memory.get_artifacts(record_id)
        ]
        return jsonify(d)

    # ── Sessions ──────────────────────────────

    @app.route("/api/sessions", methods=["GET"])
    def list_sessions():
        sessions = memory.list_sessions(limit=int(request.args.get("limit", 20)))
        return jsonify(sessions)

    @app.route("/api/session/<session_id>", methods=["GET"])
    def session_history(session_id):
        session = memory.get_session(session_id)
        if not session:
            return jsonify({"error": "Session not found"}), 404
        records = memory.get_session_history(session_id)
        return jsonify({
            "session": session,
            "records": [_record_to_dict(r) for r in records],
            "total": len(records),
            "successful": sum(1 for r in records if r.success),
        })

    # ── Stats & Health ────────────────────────

    @app.route("/api/stats", methods=["GET"])
    def get_stats():
        stats = memory.get_stats()
        vector_stats = loop.vector.get_stats() if loop.vector else {}
        return jsonify({"memory": stats, "llm": llm_client.stats, "vector": vector_stats})

    @app.route("/api/health", methods=["GET"])
    def health_check():
        health = llm_client.health_check()
        mem_stats = memory.get_stats()
        return jsonify({
            "status": "ok" if health.get("ollama_running") else "degraded",
            "ollama": health,
            "memory_records": mem_stats.get("total_tasks", 0),
        })

    @app.route("/api/models", methods=["GET"])
    def list_models():
        return jsonify({"models": llm_client.list_models(), "current": llm_client.model})

    @app.route("/api/models/switch", methods=["POST"])
    def switch_model():
        data = request.get_json(silent=True) or {}
        model_name = data.get("model", "").strip()
        if not model_name:
            return jsonify({"error": "model is required"}), 400
        llm_client.switch_model(model_name)
        return jsonify({"success": True, "model": model_name})

    @app.route("/api/status", methods=["GET"])
    def status():
        return jsonify({
            "autox": "running",
            "version": "0.4.0",
            "model": llm_client.model,
            "memory_ready": True,
            "vector_ready": bool(loop.vector and loop.vector.available),
        })

    @app.route("/api/errors/patterns", methods=["GET"])
    def error_patterns():
        patterns = memory.get_top_error_patterns(limit=20)
        return jsonify([
            {
                "error_signature": p.error_signature,
                "fix_applied": p.fix_applied,
                "success_rate": p.success_rate,
                "occurrences": p.occurrences,
            }
            for p in patterns
        ])


    # ── Project Awareness ─────────────────────────────────────────

    @app.route("/api/scan", methods=["POST"])
    def scan_project():
        """Scan a project directory and return its structure."""
        data = request.get_json(silent=True) or {}
        path = data.get("path", "").strip()
        if not path:
            return jsonify({"error": "path is required"}), 400
        try:
            from backend.repo_scanner import RepoScanner
            scanner = RepoScanner()
            project = scanner.scan(path)
            return jsonify({
                "root": project.root,
                "project_type": project.project_type,
                "total_files": project.total_files,
                "total_lines": project.total_lines,
                "entry_points": project.entry_points,
                "dependencies": project.dependencies,
                "structure": project.structure_summary,
                "files": [
                    {
                        "path": f.path,
                        "extension": f.extension,
                        "size": f.size,
                        "functions": f.functions[:5],
                        "classes": f.classes[:5],
                        "is_entry_point": f.is_entry_point,
                    }
                    for f in project.files[:50]
                ],
            })
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/edit", methods=["POST"])
    def edit_file():
        """Edit an existing file using AutoX with full project context."""
        data = request.get_json(silent=True) or {}
        task = (data.get("task") or "").strip()
        target_file = (data.get("file") or "").strip()
        project_root = (data.get("project_root") or "").strip()
        session_id = data.get("session_id")

        if not task or not target_file or not project_root:
            return jsonify({"error": "task, file, and project_root are required"}), 400

        try:
            from backend.context_builder import ContextBuilder
            from backend.repo_scanner import RepoScanner
            from backend.file_editor import FileEditor

            scanner = RepoScanner()
            editor = FileEditor(project_root=project_root)
            builder = ContextBuilder(
                repo_scanner=scanner,
                memory_engine=memory,
                file_editor=editor,
            )

            prompt = builder.build_for_edit(
                task=task,
                target_file=target_file,
                project_root=project_root,
                session_id=session_id,
            )

            new_content = llm_client.generate(prompt)

            # Clean markdown fences
            import re
            new_content = re.sub(r"```[a-zA-Z]*\n?", "", new_content)
            new_content = re.sub(r"```", "", new_content).strip()

            if not new_content:
                return jsonify({"error": "LLM returned empty content"}), 500

            # Validate Python before writing
            if target_file.endswith(".py"):
                import ast as _ast
                try:
                    _ast.parse(new_content)
                except SyntaxError as e:
                    return jsonify({"error": "Syntax error in LLM output - file NOT saved", "detail": str(e)}), 422

            success = editor.write(target_file, new_content)
            return jsonify({
                "success": success,
                "file": target_file,
                "content": new_content,
                "chars": len(new_content),
            })

        except Exception as e:
            import traceback
            return jsonify({"error": str(e), "trace": traceback.format_exc()}), 500

    @app.route("/api/read", methods=["POST"])
    def read_file():
        """Read a file from a project."""
        data = request.get_json(silent=True) or {}
        file_path = (data.get("file") or "").strip()
        project_root = (data.get("project_root") or ".").strip()
        if not file_path:
            return jsonify({"error": "file is required"}), 400
        from backend.file_editor import FileEditor
        editor = FileEditor(project_root=project_root)
        content = editor.read(file_path)
        if content is None:
            return jsonify({"error": "File not found"}), 404
        return jsonify({"file": file_path, "content": content, "lines": content.count("\n")})



    # ── Multi-file Project Builder ────────────────────────────

    @app.route("/api/build", methods=["POST"])
    def build_project():
        """Build a complete multi-file project from a description."""
        data = request.get_json(silent=True) or {}
        description = (data.get("description") or data.get("task") or "").strip()
        project_name = data.get("project_name", "").strip() or None
        workspace_dir = data.get("workspace_dir", "workspace").strip()
        session_id = data.get("session_id")

        if not description:
            return jsonify({"error": "description is required"}), 400

        try:
            from backend.project_builder import ProjectBuilder
            builder = ProjectBuilder(
                llm_client=llm_client.generate,
                memory_engine=memory,
            )
            result = builder.build(
                description=description,
                project_name=project_name,
                workspace_dir=workspace_dir,
                session_id=session_id,
            )
            return jsonify({
                "success": result.success,
                "project_name": result.project_name,
                "project_dir": result.project_dir,
                "file_count": result.file_count,
                "duration_seconds": result.duration_seconds,
                "files": [
                    {
                        "filename": f.filename,
                        "language": f.language,
                        "description": f.description,
                        "valid": f.valid,
                        "error": f.error,
                        "size": len(f.content),
                        "content": f.content,
                    }
                    for f in result.files
                ],
                "summary": result.summary(),
            })
        except Exception as e:
            import traceback
            return jsonify({"error": str(e), "trace": traceback.format_exc()}), 500



    # ── Sandbox ───────────────────────────────────────────────

    @app.route("/api/sandbox/run", methods=["POST"])
    def sandbox_run():
        """Run arbitrary code in the sandbox directly."""
        data = request.get_json(silent=True) or {}
        code = data.get("code", "").strip()
        timeout = int(data.get("timeout", 30))
        if not code:
            return jsonify({"error": "code is required"}), 400
        try:
            from backend.sandbox_runner import get_sandbox
            sandbox = get_sandbox()
            result = sandbox.run(code=code, timeout=timeout)
            return jsonify({
                "success": result.success,
                "stdout": result.stdout,
                "stderr": result.stderr,
                "exit_code": result.exit_code,
                "timed_out": result.timed_out,
                "duration_seconds": result.duration_seconds,
                "sandbox_id": result.sandbox_id,
            })
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/sandbox/stats", methods=["GET"])
    def sandbox_stats():
        """Sandbox status and stats."""
        try:
            from backend.sandbox_runner import get_sandbox
            sandbox = get_sandbox()
            return jsonify(sandbox.get_stats())
        except Exception as e:
            return jsonify({"error": str(e)}), 500



    # ── Tools ─────────────────────────────────────────────────

    @app.route("/api/tools", methods=["GET"])
    def list_tools():
        """List all available AutoX tools."""
        try:
            import sys
            sys.path.insert(0, "/Users/rahul/Developer/AutoX")
            from tools.tool_registry import get_registry
            registry = get_registry(project_root="/Users/rahul/Developer/AutoX")
            return jsonify({"tools": registry.list_tools(), "count": len(registry.list_tools())})
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/tools/call", methods=["POST"])
    def call_tool():
        """Call any registered tool by name."""
        data = request.get_json(silent=True) or {}
        tool_name = data.get("tool", "").strip()
        params = data.get("params", {})
        if not tool_name:
            return jsonify({"error": "tool name is required"}), 400
        try:
            import sys
            sys.path.insert(0, "/Users/rahul/Developer/AutoX")
            from tools.tool_registry import get_registry
            registry = get_registry(project_root="/Users/rahul/Developer/AutoX")
            result = registry.call(tool_name, **params)
            return jsonify(result)
        except Exception as e:
            import traceback
            return jsonify({"error": str(e), "trace": traceback.format_exc()}), 500

    @app.route("/api/tools/search", methods=["POST"])
    def web_search_tool():
        """Quick web search endpoint."""
        data = request.get_json(silent=True) or {}
        query = data.get("query", "").strip()
        if not query:
            return jsonify({"error": "query is required"}), 400
        try:
            import sys
            sys.path.insert(0, "/Users/rahul/Developer/AutoX")
            from tools.web_search import search
            response = search(query, max_results=data.get("max_results", 5))
            return jsonify(response.to_dict())
        except Exception as e:
            return jsonify({"error": str(e)}), 500



    # ── Learning Engine ───────────────────────────────────────

    @app.route("/api/learn/report", methods=["GET"])
    def learn_report():
        """What AutoX has learned — error patterns and fixes."""
        try:
            from backend.learning_engine import get_learning_engine
            learner = get_learning_engine()
            return jsonify(learner.get_report())
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/learn/lookup", methods=["POST"])
    def learn_lookup():
        """Check if AutoX knows how to fix a specific error."""
        data = request.get_json(silent=True) or {}
        error = data.get("error", "")
        code = data.get("code", "")
        if not error:
            return jsonify({"error": "error text required"}), 400
        try:
            from backend.learning_engine import get_learning_engine
            learner = get_learning_engine()
            result = learner.lookup(error, code)
            return jsonify({
                "found": result.found,
                "apply_directly": result.apply_directly,
                "confidence": result.confidence,
                "hint": result.hint,
                "fix_strategy": result.fix.fix_strategy if result.fix else "",
                "success_rate": result.fix.success_rate if result.fix else 0,
                "occurrences": result.fix.occurrences if result.fix else 0,
            })
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/learn/teach", methods=["POST"])
    def learn_teach():
        """Manually teach AutoX a fix for an error."""
        data = request.get_json(silent=True) or {}
        error = data.get("error", "")
        fixed_code = data.get("fixed_code", "")
        hint = data.get("hint", "")
        if not error:
            return jsonify({"error": "error and fixed_code required"}), 400
        try:
            from backend.learning_engine import get_learning_engine
            learner = get_learning_engine()
            learner.record_success(error, fixed_code, "manual_teach", hint=hint)
            return jsonify({"success": True, "message": "AutoX has learned this fix"})
        except Exception as e:
            return jsonify({"error": str(e)}), 500



    # ── Autonomous Agent ──────────────────────────────────────

    @app.route("/api/agent/run", methods=["POST"])
    def agent_run():
        """
        Run a high-level goal autonomously with full planning.
        AutoX plans, generates, executes, fixes, and commits.
        """
        data = request.get_json(silent=True) or {}
        goal = (data.get("goal") or data.get("task") or "").strip()
        project_root = data.get("project_root", "/Users/rahul/Developer/AutoX").strip()
        auto_commit_flag = data.get("auto_commit", True)

        if not goal:
            return jsonify({"error": "goal is required"}), 400

        try:
            from backend.autonomous_agent import build_autonomous_agent
            agent = build_autonomous_agent(
                project_root=project_root,
                model=llm_client.model,
                auto_commit=auto_commit_flag,
            )
            result = agent.run_goal(goal)
            return jsonify({
                "success": result.success,
                "goal": result.goal,
                "session_id": result.session_id,
                "plan_id": result.plan_id,
                "tasks_completed": result.tasks_completed,
                "tasks_failed": result.tasks_failed,
                "total_tasks": result.total_tasks,
                "duration_seconds": result.duration_seconds,
                "files_created": result.files_created,
                "git_committed": result.git_committed,
                "commit_hash": result.commit_hash,
                "notes": result.notes,
                "summary": result.summary(),
            })
        except Exception as e:
            import traceback
            return jsonify({"error": str(e), "trace": traceback.format_exc()}), 500

    @app.route("/api/agent/plan", methods=["POST"])
    def agent_plan():
        """Plan a goal without executing — preview the subtasks."""
        data = request.get_json(silent=True) or {}
        goal = (data.get("goal") or "").strip()
        if not goal:
            return jsonify({"error": "goal is required"}), 400
        try:
            from backend.planner_engine import PlannerEngine
            planner = PlannerEngine(llm_client=llm_client.generate)
            plan = planner.plan(goal)
            return jsonify(plan.to_dict())
        except Exception as e:
            return jsonify({"error": str(e)}), 500

    @app.route("/api/agent/stream", methods=["POST"])
    def agent_stream():
        """
        Run a high-level goal with live SSE progress streaming.
        Supports multi-user (up to 3 concurrent) and continuous retry mode.

        Events emitted: start, planning, plan, task_start, task_done,
                        task_fail, retry, done, error, ping
        """
        data = request.get_json(silent=True) or {}
        goal = (data.get("goal") or "").strip()
        user_id = (data.get("user_id") or "user").strip()[:30]
        continuous = bool(data.get("continuous", False))
        auto_commit_flag = bool(data.get("auto_commit", True))
        project_root = data.get("project_root", "/Users/rahul/Developer/AutoX").strip()

        if not goal:
            return jsonify({"error": "goal is required"}), 400

        try:
            run_state = session_mgr.create_run(goal, user_id=user_id, continuous=continuous)
        except RuntimeError as e:
            return jsonify({"error": str(e), "active_runs": session_mgr.active_count()}), 429

        def _run_in_thread():
            run_state.status = "planning"
            try:
                from backend.autonomous_agent import build_autonomous_agent
                agent = build_autonomous_agent(
                    project_root=project_root,
                    model=llm_client.model,
                    auto_commit=auto_commit_flag,
                )

                def _progress_cb(task, task_result):
                    run_state.current_task = task.title
                    if task_result.success:
                        run_state.tasks_done += 1
                    else:
                        run_state.tasks_failed += 1

                run_state.status = "running"
                result = agent.run_goal(
                    goal=goal,
                    progress_callback=_progress_cb,
                    event_queue=run_state.events,
                    continuous=continuous,
                )

                # Update totals from plan
                run_state.tasks_total = result.total_tasks
                run_state.tasks_done = result.tasks_completed
                run_state.tasks_failed = result.tasks_failed
                run_state.status = "done" if result.success else "failed"
                run_state.result = result

                run_state.events.put({
                    "type": "done",
                    "success": result.success,
                    "tasks_completed": result.tasks_completed,
                    "tasks_failed": result.tasks_failed,
                    "total_tasks": result.total_tasks,
                    "duration_seconds": round(result.duration_seconds, 1),
                    "files_created": result.files_created,
                    "git_committed": result.git_committed,
                    "commit_hash": result.commit_hash,
                    "notes": result.notes,
                    "summary": result.summary(),
                })
            except Exception as e:
                run_state.status = "failed"
                run_state.error = str(e)
                run_state.events.put({"type": "error", "message": str(e)})
                run_state.events.put({
                    "type": "done",
                    "success": False,
                    "error": str(e),
                    "tasks_completed": 0,
                    "total_tasks": 0,
                    "duration_seconds": 0,
                    "files_created": [],
                    "git_committed": False,
                    "commit_hash": "",
                    "notes": [],
                })

        t = threading.Thread(target=_run_in_thread, daemon=True)
        t.start()

        def generate():
            yield f"data: {json.dumps({'type': 'start', 'run_id': run_state.run_id, 'goal': goal, 'user_id': user_id, 'continuous': continuous})}\n\n"
            while True:
                try:
                    event = run_state.events.get(timeout=30)
                    yield f"data: {json.dumps(event)}\n\n"
                    if event.get("type") == "done":
                        break
                except _queue.Empty:
                    yield f"data: {json.dumps({'type': 'ping'})}\n\n"

        return Response(
            stream_with_context(generate()),
            mimetype="text/event-stream",
            headers={"Cache-Control": "no-cache", "X-Accel-Buffering": "no"},
        )

    @app.route("/api/agent/runs", methods=["GET"])
    def agent_runs():
        """List all active and recent autonomous agent runs (multi-user board)."""
        include_done = request.args.get("include_done", "true").lower() == "true"
        return jsonify(session_mgr.list_runs(include_done=include_done))

    @app.route("/api/agent/runs/<run_id>", methods=["GET"])
    def agent_run_status(run_id):
        """Get current status of a specific run."""
        status = session_mgr.get_run_status(run_id)
        if not status:
            return jsonify({"error": "Run not found"}), 404
        return jsonify(status)

    @app.errorhandler(404)
    def not_found(e):
        return jsonify({"error": "Endpoint not found"}), 404

    @app.errorhandler(500)
    def server_error(e):
        return jsonify({"error": "Internal server error", "detail": str(e)}), 500

    logger.info("[API] Flask app created — all routes registered")
    return app


def _record_to_dict(record) -> Dict:
    return {
        "id": record.id,
        "session_id": record.session_id,
        "task": record.task,
        "success": record.success,
        "error": record.error,
        "fix_attempts": record.fix_attempts,
        "timestamp": record.timestamp,
        "tags": record.tags,
        "has_code": bool(record.code),
        "has_plan": bool(record.plan),
    }


# ─────────────────────────────────────────────
#  Entry Point
# ─────────────────────────────────────────────

if __name__ == "__main__":
    logging.basicConfig(
        level=logging.INFO,
        format="%(asctime)s [%(levelname)s] %(name)s: %(message)s",
    )

    app = create_app(
        ollama_base=os.getenv("OLLAMA_BASE", "http://localhost:11434"),
        model=os.getenv("AUTOX_MODEL", "deepseek-coder"),
        workspace_dir=os.getenv("AUTOX_WORKSPACE", "workspace"),
        max_fix_attempts=int(os.getenv("AUTOX_MAX_FIX", "3")),
        execution_timeout=int(os.getenv("AUTOX_TIMEOUT", "30")),
        enable_vector_memory=os.getenv("AUTOX_VECTOR", "true").lower() == "true",
        debug=os.getenv("FLASK_DEBUG", "false").lower() == "true",
    )

    print("""
    ╔══════════════════════════════════════╗
    ║        AutoX API Gateway v0.4        ║
    ║  Autonomous AI Development System   ║
    ╠══════════════════════════════════════╣
    ║  http://localhost:5001               ║
    ║  POST /api/agent/stream  <- SSE      ║
    ║  GET  /api/agent/runs    <- board    ║
    ║  GET  /api/health        <- status   ║
    ╚══════════════════════════════════════╝
    """)

    app.run(
        host="0.0.0.0",
        port=int(os.getenv("PORT", "5001")),
        debug=False,
        threaded=True,
    )