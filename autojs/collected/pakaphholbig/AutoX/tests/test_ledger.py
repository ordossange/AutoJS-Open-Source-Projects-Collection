from autox.ledger import Ledger


def test_append_and_read_rows(tmp_path):
    lg = Ledger(tmp_path / "state", run_id="run-1")
    lg.append(sub_id="s1", verdict="reject", score=3.5, is_best=False)
    lg.append(sub_id="s2", verdict="accept", score=3.1,
              commit_sha="abc", is_best=True, note="tuned lr")
    rows = lg.rows()
    assert [r["sub_id"] for r in rows] == ["s1", "s2"]
    assert rows[1]["verdict"] == "accept" and rows[1]["is_best"] is True
    assert all("ts" in r for r in rows)


def test_best_roundtrip_and_run_id_keyed(tmp_path):
    lg = Ledger(tmp_path / "state", run_id="run-xyz")
    assert lg.best() is None
    lg.set_best(commit_sha="deadbeef", score=3.14, sub_id="s7")
    assert lg.best() == {"commit_sha": "deadbeef", "score": 3.14, "sub_id": "s7"}
    # state is namespaced by run id
    assert (tmp_path / "state" / "run-xyz" / "best.json").exists()


def test_runs_are_isolated(tmp_path):
    a = Ledger(tmp_path / "state", run_id="a")
    b = Ledger(tmp_path / "state", run_id="b")
    a.append(sub_id="s1", verdict="accept", score=1.0)
    assert a.rows() and b.rows() == []
