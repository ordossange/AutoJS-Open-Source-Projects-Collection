from autox.control import Budgets


class FakeClock:
    def __init__(self):
        self.t = 0.0

    def __call__(self):
        return self.t


def test_max_loops_trips(make_cfg):
    b = Budgets(make_cfg(max_loops=3), clock=FakeClock())
    for _ in range(3):
        assert b.tripped() is None
        b.tick()
    assert b.tripped() == "max_loops"


def test_max_cost_trips_between_calls(make_cfg):
    b = Budgets(make_cfg(max_cost_usd=1.0), clock=FakeClock())
    b.charge(0.5)
    b.charge(0.5)
    assert b.tripped() is None            # exactly at cap is still allowed
    b.charge(0.01)
    assert b.tripped() == "max_cost_usd"


def test_session_wall_trips(make_cfg):
    clk = FakeClock()
    b = Budgets(make_cfg(session_wall="10s"), clock=clk)
    clk.t = 9.9
    assert b.tripped() is None
    clk.t = 10.0
    assert b.tripped() == "session_wall"


def test_loops_checked_before_cost_and_wall(make_cfg):
    # when several limits are exceeded at once, precedence is deterministic: loops
    b = Budgets(make_cfg(max_loops=1, max_cost_usd=0.5), clock=FakeClock())
    b.tick()
    b.charge(10.0)          # cost is also over cap now
    assert b.tripped() == "max_loops"
