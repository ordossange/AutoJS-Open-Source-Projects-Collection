"""router — 六分支路由决策（纯函数可单测）

职责: 按 State 当前里程碑 type 决策下一节点。
exec_result 的消费（reached/replan_needed/unreachable）与状态推进由 router 节点（graph.py）完成，
decide 只做"看当前里程碑该去哪"的纯决策，无副作用。
"""


def decide(state: dict) -> str:
    """决策下一节点。返回: executor | planner | finalize | unplanable。

    - 无里程碑/越界 → finalize（收尾）
    - final   → finalize
    - unplanable → unplanable
    - replan（预测型重规划锚点）→ planner（超限判定在节点，见 graph.router_node）
    - 其余（fun_execute/sub_explore/explore）→ executor
    """
    milestones = state.get("milestones") or []
    idx = state.get("current_index", 0)
    if idx >= len(milestones):
        return "finalize"
    t = milestones[idx].get("type")
    if t == "final":
        return "finalize"
    if t == "unplanable":
        return "unplanable"
    if t == "replan":
        return "planner"
    return "executor"
