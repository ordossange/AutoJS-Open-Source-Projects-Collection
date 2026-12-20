"""Thin subprocess git helpers.

The control plane is the sole writer of the canonical repo. It pulls the
candidate diff from the agent worktree against the incumbent, checks it applies,
and — only on acceptance — commits the *editable* paths onto the canonical
branch. All diff/commit work uses a throwaway temp index so the canonical repo's
own index is never touched.
"""
import os
import subprocess
import tempfile
from pathlib import Path

BRANCH = "main"


class GitError(Exception):
    pass


def _git(args, cwd=None, env_extra=None, input=None):
    env = os.environ.copy()
    if env_extra:
        env.update({k: str(v) for k, v in env_extra.items()})
    return subprocess.run(
        ["git", *args], cwd=cwd, env=env, input=input,
        capture_output=True, text=True,
    )


def _ok(args, **kw) -> str:
    p = _git(args, **kw)
    if p.returncode:
        raise GitError(f"git {' '.join(args)}: {(p.stderr or p.stdout).strip()}")
    return p.stdout


def _author_env(author: str) -> dict:
    name, _, rest = author.partition("<")
    email = rest.rstrip(">").strip() or "autox@localhost"
    name = name.strip() or "autox"
    return {
        "GIT_AUTHOR_NAME": name, "GIT_AUTHOR_EMAIL": email,
        "GIT_COMMITTER_NAME": name, "GIT_COMMITTER_EMAIL": email,
    }


# --- repo setup ---------------------------------------------------------------

def init_canonical(path) -> Path:
    path = Path(path)
    path.mkdir(parents=True, exist_ok=True)
    _ok(["init", "-q", "-b", BRANCH], cwd=path)
    return path


def commit_all(path, message, author="autox <autox@localhost>") -> str:
    _ok(["add", "-A"], cwd=path)
    _ok(["commit", "-q", "-m", message], cwd=path, env_extra=_author_env(author))
    return rev_parse(path)


def rev_parse(path, ref="HEAD") -> str:
    return _ok(["rev-parse", ref], cwd=path).strip()


def git_dir(path) -> str:
    return str(Path(path) / ".git")


def export_worktree(canonical, dest, ref="HEAD") -> Path:
    """Materialize a plain (non-git) copy of `ref`'s tracked files into dest."""
    dest = Path(dest)
    dest.mkdir(parents=True, exist_ok=True)
    with tempfile.NamedTemporaryFile(suffix=".tar", delete=False) as tf:
        tar_path = tf.name
    try:
        _ok(["archive", "--format=tar", "-o", tar_path, ref], cwd=canonical)
        subprocess.run(["tar", "-xf", tar_path, "-C", str(dest)], check=True)
    finally:
        Path(tar_path).unlink(missing_ok=True)
    return dest


# --- diff / apply / commit (temp-index plumbing) ------------------------------

def _tmp_index():
    fd, path = tempfile.mkstemp(prefix="autox-idx-")
    os.close(fd)
    os.unlink(path)          # git wants to create it fresh
    return path


def snapshot(gitdir, work_tree, base_ref):
    """(changed_paths, patch) for work_tree's full state vs base_ref."""
    idx = _tmp_index()
    env = {"GIT_DIR": gitdir, "GIT_WORK_TREE": work_tree, "GIT_INDEX_FILE": idx}
    try:
        _ok(["read-tree", base_ref], env_extra=env)
        _ok(["add", "-A"], env_extra=env)
        names = _ok(["diff", "--cached", "--name-only", base_ref],
                    env_extra=env).split()
        patch = _ok(["diff", "--cached", base_ref], env_extra=env)
        return names, patch
    finally:
        Path(idx).unlink(missing_ok=True)


def applies_to(gitdir, patch, target_ref) -> bool:
    """Does `patch` apply cleanly to target_ref's tree? (STALE check)"""
    if not patch.strip():
        return True
    idx = _tmp_index()
    env = {"GIT_DIR": gitdir, "GIT_INDEX_FILE": idx}
    try:
        _ok(["read-tree", target_ref], env_extra=env)
        return _git(["apply", "--cached", "--check"],
                    env_extra=env, input=patch).returncode == 0
    finally:
        Path(idx).unlink(missing_ok=True)


def tree_from_patch(gitdir, base_ref, patch) -> str:
    """Apply `patch` onto base_ref's tree in a throwaway index; return the tree sha.

    This is the single frozen candidate tree: the run phase materializes exactly
    this tree and, on acceptance, this same tree is committed — so the scored
    bytes and the committed bytes are provably identical, with no re-read of the
    live (agent-controlled) worktree in between.
    """
    idx = _tmp_index()
    env = {"GIT_DIR": gitdir, "GIT_INDEX_FILE": idx}
    try:
        _ok(["read-tree", base_ref], env_extra=env)
        if patch.strip():
            p = _git(["apply", "--cached"], env_extra=env, input=patch)
            if p.returncode:
                raise GitError(f"git apply --cached: {(p.stderr or p.stdout).strip()}")
        return _ok(["write-tree"], env_extra=env).strip()
    finally:
        Path(idx).unlink(missing_ok=True)


def commit_tree(gitdir, tree, base_ref, message,
                author="autox <autox@localhost>") -> str:
    """Commit an existing tree onto BRANCH with base_ref as parent; return sha."""
    env = {"GIT_DIR": gitdir}
    parent = _ok(["rev-parse", base_ref], env_extra=env).strip()
    commit = _ok(["commit-tree", tree, "-p", parent, "-m", message],
                 env_extra={**env, **_author_env(author)}).strip()
    _ok(["update-ref", f"refs/heads/{BRANCH}", commit], env_extra=env)
    return commit


def commit_editable(gitdir, work_tree, editable, base_ref, message,
                    author="autox <autox@localhost>") -> str:
    """Commit ONLY the editable paths from work_tree onto BRANCH; return new sha.

    Protected changes in work_tree are never staged — defense in depth on top of
    the scope gate.
    """
    idx = _tmp_index()
    env = {"GIT_DIR": gitdir, "GIT_WORK_TREE": work_tree, "GIT_INDEX_FILE": idx}
    try:
        _ok(["read-tree", base_ref], env_extra=env)
        _ok(["add", "-A", "--", *editable], env_extra=env)
        tree = _ok(["write-tree"], env_extra=env).strip()
        parent = _ok(["rev-parse", base_ref], env_extra=env).strip()
        commit = _ok(["commit-tree", tree, "-p", parent, "-m", message],
                     env_extra={**env, **_author_env(author)}).strip()
        _ok(["update-ref", f"refs/heads/{BRANCH}", commit], env_extra=env)
        return commit
    finally:
        Path(idx).unlink(missing_ok=True)
