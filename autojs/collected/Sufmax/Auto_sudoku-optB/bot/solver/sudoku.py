"""Validation et résolution de Sudoku génériques (N = R × C), par bitmasks + MRV."""

from __future__ import annotations

import time
from dataclasses import dataclass, field

Grid = list[list[int]]


class SolverError(Exception):
    """Paramètres de grille invalides."""


@dataclass
class SolveResult:
    """Résultat : nombre de solutions trouvées (borné par `limit`) et la première."""

    count: int
    solution: Grid | None
    timed_out: bool = False
    nodes: int = 0
    conflicts: set[tuple[int, int]] = field(default_factory=set)

    @property
    def unique(self) -> bool:
        return self.count == 1 and not self.timed_out


def _check_shape(grid: Grid, box_rows: int, box_cols: int) -> int:
    n = len(grid)
    if n == 0 or any(len(row) != n for row in grid):
        raise SolverError("la grille doit être carrée et non vide")
    if box_rows * box_cols != n:
        raise SolverError(f"blocs {box_rows}×{box_cols} incompatibles avec N={n}")
    for row in grid:
        for v in row:
            if not isinstance(v, int) or v < 0 or v > n:
                raise SolverError(f"valeur hors limites : {v!r}")
    return n


def box_index(r: int, c: int, n: int, box_rows: int, box_cols: int) -> int:
    """Indice de bloc : blocs de `box_rows` lignes × `box_cols` colonnes."""
    return (r // box_rows) * (n // box_cols) + (c // box_cols)


def find_conflicts(grid: Grid, box_rows: int, box_cols: int) -> set[tuple[int, int]]:
    """Cases impliquées dans un doublon (ligne, colonne ou bloc)."""
    n = _check_shape(grid, box_rows, box_cols)
    bad: set[tuple[int, int]] = set()
    groups: list[list[tuple[int, int]]] = []
    for i in range(n):
        groups.append([(i, c) for c in range(n)])
        groups.append([(r, i) for r in range(n)])
    for br in range(0, n, box_rows):
        for bc in range(0, n, box_cols):
            groups.append([(r, c) for r in range(br, br + box_rows) for c in range(bc, bc + box_cols)])
    for group in groups:
        seen: dict[int, list[tuple[int, int]]] = {}
        for r, c in group:
            v = grid[r][c]
            if v:
                seen.setdefault(v, []).append((r, c))
        for cells in seen.values():
            if len(cells) > 1:
                bad.update(cells)
    return bad


def candidate_counts(grid: Grid, box_rows: int, box_cols: int) -> dict[tuple[int, int], int]:
    """Nombre de candidats de chaque case vide (ordre de jeu « humain »)."""
    n = _check_shape(grid, box_rows, box_cols)
    rows, cols, boxes = [0] * n, [0] * n, [0] * n
    for r in range(n):
        for c in range(n):
            v = grid[r][c]
            if v:
                bit = 1 << (v - 1)
                rows[r] |= bit
                cols[c] |= bit
                boxes[box_index(r, c, n, box_rows, box_cols)] |= bit
    full = (1 << n) - 1
    out: dict[tuple[int, int], int] = {}
    for r in range(n):
        for c in range(n):
            if not grid[r][c]:
                mask = full & ~(rows[r] | cols[c] | boxes[box_index(r, c, n, box_rows, box_cols)])
                out[(r, c)] = bin(mask).count("1")
    return out


def solve(grid: Grid, box_rows: int, box_cols: int, limit: int = 2, timeout_s: float = 5.0,
          banned: dict[tuple[int, int], set[int]] | None = None) -> SolveResult:
    """Résout par backtracking itératif MRV ; compte jusqu'à `limit` solutions.

    `banned` : valeurs interdites par case (ex. chiffre signalé en rouge par le jeu).
    """
    n = _check_shape(grid, box_rows, box_cols)
    conflicts = find_conflicts(grid, box_rows, box_cols)
    if conflicts:
        return SolveResult(count=0, solution=None, conflicts=conflicts)
    g = [row[:] for row in grid]
    full = (1 << n) - 1
    rows, cols, boxes = [0] * n, [0] * n, [0] * n
    ban = [[0] * n for _ in range(n)]
    for (r, c), values in (banned or {}).items():
        for v in values:
            if 1 <= v <= n and 0 <= r < n and 0 <= c < n:
                ban[r][c] |= 1 << (v - 1)
    for r in range(n):
        for c in range(n):
            v = g[r][c]
            if v:
                bit = 1 << (v - 1)
                rows[r] |= bit
                cols[c] |= bit
                boxes[box_index(r, c, n, box_rows, box_cols)] |= bit
    empties = [(r, c) for r in range(n) for c in range(n) if not g[r][c]]
    box_of = {(r, c): box_index(r, c, n, box_rows, box_cols) for r, c in empties}
    solutions: list[Grid] = []
    deadline = time.monotonic() + timeout_s
    nodes = 0
    timed_out = False
    # Pile explicite : (profondeur k, masque restant de la case choisie)
    stack: list[tuple[int, int]] = []
    k = 0

    def pick(k0: int) -> tuple[int, int]:
        """Place en position k0 la case de moindre candidats ; renvoie (masque, nombre)."""
        best_i, best_mask, best_cnt = k0, 0, n + 1
        for i in range(k0, len(empties)):
            r, c = empties[i]
            mask = full & ~(rows[r] | cols[c] | boxes[box_of[(r, c)]]) & ~ban[r][c]
            cnt = bin(mask).count("1")
            if cnt < best_cnt:
                best_i, best_mask, best_cnt = i, mask, cnt
                if cnt <= 1:
                    break
        empties[k0], empties[best_i] = empties[best_i], empties[k0]
        return best_mask, best_cnt

    if not empties:
        return SolveResult(count=1, solution=g, nodes=0)
    mask, _cnt = pick(0)
    stack.append((0, mask))
    while stack:
        nodes += 1
        if (nodes & 1023) == 0 and time.monotonic() > deadline:
            timed_out = True
            break
        k, mask = stack[-1]
        r, c = empties[k]
        b = box_of[(r, c)]
        # Retirer la valeur précédemment posée dans cette case
        if g[r][c]:
            bit = 1 << (g[r][c] - 1)
            rows[r] ^= bit
            cols[c] ^= bit
            boxes[b] ^= bit
            g[r][c] = 0
        if not mask:
            stack.pop()
            continue
        bit = mask & -mask
        stack[-1] = (k, mask ^ bit)
        g[r][c] = bit.bit_length()
        rows[r] |= bit
        cols[c] |= bit
        boxes[b] |= bit
        if k + 1 == len(empties):
            solutions.append([row[:] for row in g])
            if len(solutions) >= limit:
                break
            continue
        next_mask, cnt = pick(k + 1)
        if cnt == 0:
            continue
        stack.append((k + 1, next_mask))
    return SolveResult(count=len(solutions), solution=solutions[0] if solutions else None,
                       timed_out=timed_out, nodes=nodes)
