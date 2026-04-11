package com.github.arseniji.sudoku.states

data class SudokuGridUIState(
    val grid: List<List<Int>> = List(9){List(9){0} },
    val gridInit: List<List<Int>> = List(9){List(9){0} },
    val solution: List<List<Int>> = List(9){List(9){0} },
    val selectedCell: Pair<Int,Int>? = null,
    val isPencilModeActive: Boolean = false,
    val isQuickPencilModeActive: Boolean = false,
    val canUndo: Boolean = false,
    val isLoading: Boolean = false,
    val isSolved: Boolean = false
)
