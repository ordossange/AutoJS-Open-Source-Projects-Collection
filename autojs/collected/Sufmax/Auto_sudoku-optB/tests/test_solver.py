"""Solveur générique et validation de grille."""

from __future__ import annotations

import pytest

from bot.solver.sudoku import SolverError, candidate_counts, find_conflicts, solve

PUZZLE_9 = [
    [5, 3, 0, 0, 7, 0, 0, 0, 0],
    [6, 0, 0, 1, 9, 5, 0, 0, 0],
    [0, 9, 8, 0, 0, 0, 0, 6, 0],
    [8, 0, 0, 0, 6, 0, 0, 0, 3],
    [4, 0, 0, 8, 0, 3, 0, 0, 1],
    [7, 0, 0, 0, 2, 0, 0, 0, 6],
    [0, 6, 0, 0, 0, 0, 2, 8, 0],
    [0, 0, 0, 4, 1, 9, 0, 0, 5],
    [0, 0, 0, 0, 8, 0, 0, 7, 9],
]


def assert_valid_solution(grid: list[list[int]], br: int, bc: int) -> None:
    n = len(grid)
    full = set(range(1, n + 1))
    for i in range(n):
        assert set(grid[i]) == full
        assert {grid[r][i] for r in range(n)} == full
    for r0 in range(0, n, br):
        for c0 in range(0, n, bc):
            assert {grid[r][c] for r in range(r0, r0 + br) for c in range(c0, c0 + bc)} == full


def test_solves_classic_9x9_uniquely() -> None:
    res = solve(PUZZLE_9, 3, 3)
    assert res.unique and res.solution is not None
    assert_valid_solution(res.solution, 3, 3)
    for r in range(9):
        for c in range(9):
            if PUZZLE_9[r][c]:
                assert res.solution[r][c] == PUZZLE_9[r][c]


def test_6x6_blocks_2x3() -> None:
    puzzle = [
        [1, 0, 0, 0, 0, 6],
        [0, 0, 6, 1, 0, 0],
        [0, 1, 0, 0, 6, 0],
        [0, 6, 0, 0, 1, 0],
        [0, 0, 1, 6, 0, 0],
        [6, 0, 0, 0, 0, 1],
    ]
    res = solve(puzzle, 2, 3, limit=1)
    assert res.solution is not None
    assert_valid_solution(res.solution, 2, 3)


def test_4x4_and_12x12_empty_grids_are_solvable() -> None:
    res4 = solve([[0] * 4 for _ in range(4)], 2, 2, limit=1)
    assert res4.solution is not None
    assert_valid_solution(res4.solution, 2, 2)
    res12 = solve([[0] * 12 for _ in range(12)], 3, 4, limit=1, timeout_s=10)
    assert res12.solution is not None
    assert_valid_solution(res12.solution, 3, 4)


def test_detects_multiple_solutions() -> None:
    res = solve([[0] * 4 for _ in range(4)], 2, 2, limit=2)
    assert res.count == 2 and not res.unique


def test_conflicting_grid_is_rejected_before_search() -> None:
    bad = [row[:] for row in PUZZLE_9]
    bad[0][2] = 5  # doublon ligne 0
    assert (0, 0) in find_conflicts(bad, 3, 3)
    res = solve(bad, 3, 3)
    assert res.count == 0 and res.conflicts


def test_unsolvable_but_consistent_grid() -> None:
    # Ligne 0 : 1 2 3 _ → la case (0,3) doit valoir 4 ; or la colonne 3 contient déjà 4.
    grid = [[1, 2, 3, 0], [0, 0, 0, 0], [0, 0, 0, 4], [0, 0, 0, 0]]
    assert not find_conflicts(grid, 2, 2)
    assert solve(grid, 2, 2).count == 0


def test_banned_values_change_solution() -> None:
    res = solve([[0] * 4 for _ in range(4)], 2, 2, limit=1)
    assert res.solution is not None
    first = res.solution[0][0]
    res2 = solve([[0] * 4 for _ in range(4)], 2, 2, limit=1, banned={(0, 0): {first}})
    assert res2.solution is not None and res2.solution[0][0] != first


def test_invalid_shapes() -> None:
    with pytest.raises(SolverError):
        solve([[0] * 9 for _ in range(9)], 2, 3)
    with pytest.raises(SolverError):
        solve([[0, 0], [0]], 1, 2)
    with pytest.raises(SolverError):
        solve([[5, 0, 0, 0]] + [[0] * 4 for _ in range(3)], 2, 2)


def test_candidate_counts() -> None:
    counts = candidate_counts(PUZZLE_9, 3, 3)
    assert counts[(0, 2)] >= 1
    assert all(1 <= v <= 9 for v in counts.values())
    assert (0, 0) not in counts
