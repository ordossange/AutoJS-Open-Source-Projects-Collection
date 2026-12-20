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
        model: str = "llama3",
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

    llm_client = LLMClient(base_url=ollama_base, model=model)
    memory = MemoryEngine()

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
            "version": "0.3.0",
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
        model=os.getenv("AUTOX_MODEL", "codellama"),
        workspace_dir=os.getenv("AUTOX_WORKSPACE", "workspace"),
        max_fix_attempts=int(os.getenv("AUTOX_MAX_FIX", "3")),
        execution_timeout=int(os.getenv("AUTOX_TIMEOUT", "30")),
        enable_vector_memory=os.getenv("AUTOX_VECTOR", "true").lower() == "true",
        debug=os.getenv("FLASK_DEBUG", "false").lower() == "true",
    )

    print("""
    ╔══════════════════════════════════════╗
    ║        AutoX API Gateway v0.3        ║
    ║  Autonomous AI Development System   ║
    ╠══════════════════════════════════════╣
    ║  http://localhost:5001               ║
    ║  POST /api/run   <- execute tasks    ║
    ║  GET  /api/health <- check status   ║
    ╚══════════════════════════════════════╝
    """)

    app.run(
        host="0.0.0.0",
        port=int(os.getenv("PORT", "5001")),
        debug=False,
        threaded=True,
    )