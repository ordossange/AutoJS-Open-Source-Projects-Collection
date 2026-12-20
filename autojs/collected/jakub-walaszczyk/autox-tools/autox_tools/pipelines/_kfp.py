"""KFP client factory and run introspection helpers.

Accepts an optional ``RhoaiConfig`` for profile-based configuration.
Falls back to environment variables when no config is provided.

Required env vars (or .env file) for the fallback path::

    RHOAI_KFP_URL          KFP API endpoint URL (must end with ``/``)
    RHOAI_TOKEN            Bearer token for authentication
    RHOAI_PROJECT_NAME     OpenShift namespace where pipelines run

Optional::

    KFP_VERIFY_SSL         Set to ``false`` to skip TLS verification (default: ``true``)
"""

from __future__ import annotations

import os
import re
import sys
from typing import TYPE_CHECKING, Any

from dotenv import find_dotenv, load_dotenv

from autox_tools.pipelines._filters import is_user_task

if TYPE_CHECKING:
    from autox_tools.config._models import RhoaiConfig

_REQUIRED_VARS = ("RHOAI_KFP_URL", "RHOAI_TOKEN", "RHOAI_PROJECT_NAME")

_TERMINAL_STATES = {"succeeded", "failed", "skipped", "error"}
_BRANCH_WRAPPER = re.compile(r"condition-branches-[0-9]+")


def connect(cfg: RhoaiConfig | None = None):
    """Build a ``kfp.Client`` from *cfg* or environment variables."""
    import kfp

    if cfg is not None:
        host = cfg.kfp_url
        if not host.endswith("/"):
            host += "/"
        return kfp.Client(
            host=host,
            namespace=cfg.project_name,
            existing_token=cfg.token,
            verify_ssl=cfg.verify_ssl,
        )

    load_dotenv(find_dotenv(usecwd=True))

    missing = [v for v in _REQUIRED_VARS if not os.getenv(v)]
    if missing:
        sys.exit(f"Missing required environment variables: {', '.join(missing)}")

    host = os.environ["RHOAI_KFP_URL"]
    if not host.endswith("/"):
        host += "/"

    verify_ssl = os.getenv("KFP_VERIFY_SSL", "true").lower() != "false"

    return kfp.Client(
        host=host,
        namespace=os.environ["RHOAI_PROJECT_NAME"],
        existing_token=os.environ["RHOAI_TOKEN"],
        verify_ssl=verify_ssl,
    )


# ---------------------------------------------------------------------------
# Run introspection helpers
# ---------------------------------------------------------------------------


def get_run_state(run: Any) -> str:
    """Extract the run state string from a KFP run object."""
    state: Any = getattr(run, "state", None) or getattr(run, "status", None)
    if state is None:
        status = getattr(run, "status", None)
        if status is not None and hasattr(status, "state"):
            state = status.state
    if state is not None and hasattr(state, "value"):
        state = state.value
    return str(state) if state else "Unknown"


def get_pipeline_name(run: Any) -> str | None:
    """Extract the pipeline name from a run object.

    Supports both KFP v1 (``pipeline_spec.pipeline_name``) and KFP v2 IR
    (``pipeline_spec.pipeline_spec.pipelineInfo.name``).
    """
    spec = getattr(run, "pipeline_spec", None)
    if spec is None:
        return None

    if isinstance(spec, dict):
        v1 = spec.get("pipeline_name")
        if v1:
            return str(v1)
        inner = spec.get("pipeline_spec", {})
        if isinstance(inner, dict):
            info = inner.get("pipelineInfo") or inner.get("pipeline_info") or {}
            if isinstance(info, dict) and info.get("name"):
                return str(info["name"])
        return None

    v1 = getattr(spec, "pipeline_name", None)
    if v1:
        return str(v1)
    inner = getattr(spec, "pipeline_spec", None)
    if inner is not None:
        info = getattr(inner, "pipelineInfo", None) or getattr(inner, "pipeline_info", None)
        if info is not None:
            return getattr(info, "name", None)
    return None


def _field(obj: Any, name: str) -> Any:
    return obj.get(name) if isinstance(obj, dict) else getattr(obj, name, None)


def _pipeline_ir(spec: Any) -> Any:
    return _field(spec, "pipeline_spec") or _field(spec, "pipelineSpec") or spec


def _is_branch_wrapper(task_key: str, task: Any, components: dict[str, Any]) -> bool:
    if not _BRANCH_WRAPPER.fullmatch(task_key):
        return False

    ref = _field(task, "componentRef") or _field(task, "component_ref")
    component = components.get(_field(ref, "name"))
    branches = _field(_field(component, "dag"), "tasks") or {}
    return bool(branches) and all(
        _field(_field(branch, "triggerPolicy") or _field(branch, "trigger_policy"), "condition")
        for branch in branches.values()
    )


def get_pipeline_task_display(client: Any, run: Any) -> dict[str, tuple[str, bool]]:
    """Map DAG task keys to their labels and whether they wrap conditional branches."""
    spec = _pipeline_ir(_field(run, "pipeline_spec"))
    if not _field(spec, "root"):
        ref = _field(run, "pipeline_version_reference")
        pipeline_id = _field(ref, "pipeline_id")
        version_id = _field(ref, "pipeline_version_id")
        if not pipeline_id or not version_id:
            return {}

        from kfp_server_api.exceptions import ApiException  # type: ignore[import-untyped]
        from urllib3.exceptions import HTTPError

        try:
            version = client.get_pipeline_version(pipeline_id, version_id)
        except (ApiException, HTTPError):
            return {}
        spec = _pipeline_ir(_field(version, "pipeline_spec"))

    components = _field(spec, "components") or {}
    display_by_key: dict[str, tuple[str, bool]] = {}
    ambiguous: set[str] = set()
    for component in (_field(spec, "root"), *components.values()):
        tasks = _field(_field(component, "dag"), "tasks") or {}
        for task_key, task in tasks.items():
            task_info = _field(task, "taskInfo") or _field(task, "task_info")
            label = _field(task_info, "name") or task_key
            is_wrapper = label == task_key and _is_branch_wrapper(task_key, task, components)
            display = (label, is_wrapper)
            if display_by_key.setdefault(task_key, display) != display:
                ambiguous.add(task_key)

    return {key: display for key, display in display_by_key.items() if key not in ambiguous}


def is_terminal(state: str) -> bool:
    """Return ``True`` if *state* represents a finished run."""
    return state.lower() in _TERMINAL_STATES


def extract_tasks(run_details: Any, pipeline_name: str | None = None) -> list[dict[str, Any]]:
    """Extract user-visible tasks from KFP run details."""
    tasks: list[dict[str, Any]] = []

    task_details = getattr(run_details, "task_details", None)
    if not task_details:
        return tasks

    for task in task_details:
        display_name = getattr(task, "display_name", "") or getattr(task, "task_name", "") or ""
        if not display_name or not is_user_task(display_name, pipeline_name):
            continue

        state: Any = getattr(task, "state", None) or getattr(task, "status", "Unknown")
        if hasattr(state, "value"):
            state = state.value
        state_str = str(state)

        error_msg = getattr(task, "error", None) or ""
        child_tasks = getattr(task, "child_tasks", None) or []
        pod_name = getattr(task, "pod_name", None) or ""

        tasks.append({
            "name": display_name,
            "state": state_str,
            "error": str(error_msg) if error_msg else "",
            "child_task_ids": [str(ct) for ct in child_tasks] if child_tasks else [],
            "pod_name": pod_name,
        })

    return tasks
