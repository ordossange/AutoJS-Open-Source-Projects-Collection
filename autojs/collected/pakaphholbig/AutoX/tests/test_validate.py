import subprocess

from autox import gitutil, validate

EDITABLE = ["train.py"]


def _setup(tmp_path):
    canon = tmp_path / "canonical"
    canon.mkdir()
    (canon / "train.py").write_text("VERSION = 0\n")
    (canon / "model.py").write_text("ARCH = 'gpt'\n")
    (canon / ".gitignore").write_text("out/\n__pycache__/\n*.safetensors\n")
    gitutil.init_canonical(canon)
    head = gitutil.commit_all(canon, "seed")
    wt = tmp_path / "worktree"
    gitutil.export_worktree(canon, wt)
    return canon, wt, head


def _gd(canon):
    return gitutil.git_dir(canon)


def _validate(canon, wt, base, incumbent, envelope=None):
    return validate.validate(
        {"note": "x"} if envelope is None else envelope,
        gitdir=_gd(canon), work_tree=str(wt),
        base=base, incumbent=incumbent, editable=EDITABLE,
    )


def test_ok_passes(tmp_path):
    canon, wt, head = _setup(tmp_path)
    (wt / "train.py").write_text("VERSION = 1\n")
    v = _validate(canon, wt, head, head)
    assert v.ok and v.code == "OK" and v.changed == ("train.py",)
    assert "VERSION = 1" in v.patch


def test_malformed_missing_note(tmp_path):
    canon, wt, head = _setup(tmp_path)
    (wt / "train.py").write_text("VERSION = 1\n")
    v = _validate(canon, wt, head, head, envelope={})
    assert not v.ok and v.code == "MALFORMED"


def test_malformed_empty_diff(tmp_path):
    canon, wt, head = _setup(tmp_path)
    v = _validate(canon, wt, head, head)      # no edits made
    assert not v.ok and v.code == "MALFORMED"


def test_scope_violation_on_protected_edit(tmp_path):
    canon, wt, head = _setup(tmp_path)
    (wt / "model.py").write_text("ARCH = 'tampered'\n")
    v = _validate(canon, wt, head, head)
    assert not v.ok and v.code == "SCOPE_VIOLATION"


def test_stale_when_incumbent_moved(tmp_path):
    canon, wt, head0 = _setup(tmp_path)
    (wt / "train.py").write_text("VERSION = 1\nEXTRA = 1\n")  # based on head0
    # a different candidate advances the incumbent with a conflicting train.py
    other = tmp_path / "other"
    gitutil.export_worktree(canon, other, head0)
    (other / "train.py").write_text("VERSION = 99\n")
    head1 = gitutil.commit_editable(_gd(canon), str(other), EDITABLE, head0, "advance")
    v = _validate(canon, wt, head0, head1)
    assert not v.ok and v.code == "STALE"


def test_commit_editable_ignores_protected_worktree_changes(tmp_path):
    canon, wt, head = _setup(tmp_path)
    (wt / "train.py").write_text("VERSION = 2\n")
    (wt / "model.py").write_text("ARCH = 'sneaky'\n")   # protected change present
    new = gitutil.commit_editable(_gd(canon), str(wt), EDITABLE, head, "accept")
    train = subprocess.run(["git", "show", f"{new}:train.py"],
                           cwd=canon, capture_output=True, text=True).stdout
    model = subprocess.run(["git", "show", f"{new}:model.py"],
                           cwd=canon, capture_output=True, text=True).stdout
    assert "VERSION = 2" in train
    assert "sneaky" not in model            # protected change never committed
