"""执行协议测试 — 统一 $p 初始化 + 超时查 device_log executed（隔离DB）"""
import os, sys, json, sqlite3, importlib
import pytest

PROJ = os.path.dirname(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))))


def _fresh(tmp_path):
    db = str(tmp_path / "exec.db")
    os.environ["PHONEFLOW_DB_PATH"] = db
    for sp in ["src/py-work/service", "src/py-work/scripte/device", "src/py-work/scripte/meta"]:
        p = os.path.join(PROJ, sp)
        if p not in sys.path: sys.path.insert(0, p)
    import init_db
    init_db.init_db(db)
    import cmd_action
    cmd_action = importlib.reload(cmd_action)  # 刷新模块级 DB_PATH(跨test隔离)
    return db, cmd_action


class TestExecProtocol:
    def test_inject_vars_p_always(self, tmp_path):
        """无参数也注入 $p 初始化(消除无参数Result丢失)"""
        _, m = _fresh(tmp_path)
        assert m._inject_vars("op();", None).startswith('if(typeof $p==="undefined"){$p={};}')
        assert m._inject_vars("op();", {}).startswith('if(typeof $p==="undefined"){$p={};}')

    def test_inject_vars_with_params(self, tmp_path):
        """有 inject 注入 $p.__params__ + $p.{key}"""
        _, m = _fresh(tmp_path)
        r = m._inject_vars("op();", {"inject": {"probe_type": "point"}})
        assert '$p.__params__={"probe_type": "point"};' in r
        assert '$p.probe_type="point";' in r

    def test_check_device_executed_true_false(self, tmp_path):
        """超时查 device_log: 有'开始运行'→executed=true; 无→false"""
        db, m = _fresh(tmp_path)
        conn = sqlite3.connect(db)
        conn.execute("INSERT INTO device_logs (device_id, log_text, log_ts) VALUES (?,?,datetime('now','localtime'))",
                     ("test0", "xx开始运行xx [action] run script"))
        conn.commit(); conn.close()
        assert m._check_device_executed("test0", 35) is True
        assert m._check_device_executed("other", 35) is False
