"""router — 六分支路由决策单测（纯函数）"""

import os
import sys

_PYW = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))
if _PYW not in sys.path:
    sys.path.insert(0, _PYW)

from domain.application.router import decide  # noqa: E402


def _st(milestones, idx=0):
    return {"milestones": milestones, "current_index": idx}


def test_no_milestones_finalize():
    assert decide(_st([])) == "finalize"


def test_index_out_of_range_finalize():
    assert decide(_st([{"type": "fun_execute"}], idx=5)) == "finalize"


def test_final_finalize():
    assert decide(_st([{"type": "final"}])) == "finalize"


def test_unplanable():
    assert decide(_st([{"type": "unplanable"}])) == "unplanable"


def test_replan_anchor_planner():
    assert decide(_st([{"type": "replan"}])) == "planner"


def test_executable_goes_executor():
    assert decide(_st([{"type": "fun_execute"}])) == "executor"
    assert decide(_st([{"type": "sub_explore"}])) == "executor"
    assert decide(_st([{"type": "explore"}])) == "executor"


def test_middle_index_dispatches_current():
    """当前游标指向哪个 type，就按哪个决策"""
    assert decide(_st([{"type": "fun_execute"}, {"type": "final"}], idx=1)) == "finalize"
    assert decide(_st([{"type": "fun_execute"}, {"type": "replan"}], idx=1)) == "planner"
