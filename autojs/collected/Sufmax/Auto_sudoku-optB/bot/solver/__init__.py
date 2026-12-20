"""Solveur générique N×N à blocs R×C."""

from bot.solver.sudoku import SolveResult, SolverError, candidate_counts, find_conflicts, solve

__all__ = ["SolveResult", "SolverError", "candidate_counts", "find_conflicts", "solve"]
