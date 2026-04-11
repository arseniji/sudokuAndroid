package com.github.arseniji.sudoku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.arseniji.sudoku.enums.Difficulty
import com.github.arseniji.sudoku.logic.SudokuGrid
import com.github.arseniji.sudoku.states.SudokuGridUIState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class SudokuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SudokuGridUIState())
    val uiState: StateFlow<SudokuGridUIState> = _uiState.asStateFlow()

    fun startNewGame(difficulty: Difficulty){
        _uiState.update {
            it.copy(isLoading = true, selectedCell = null, canUndo = false)
        }

        viewModelScope.launch(Dispatchers.Default) {
            val generator = SudokuGrid(difficulty)
            val puzzle = generator.grid.toListOfLists()
            val solution = generator.solution.toListOfLists()

            withContext(Dispatchers.Main){
                _uiState.update {
                    it.copy(
                        grid = puzzle,
                        gridInit = puzzle,
                        solution = solution,
                        isLoading = false,
                        isSolved = false
                    )
                }
            }
        }
    }



    fun onCellClick(row: Int,col: Int){
        _uiState.update { it.copy(selectedCell = row to col) }
    }

    fun onNumberClick(number: Int){
        val current = _uiState.value
        val (row,col) = current.selectedCell ?: return

        if (current.gridInit[row][col]!=0) return

        val newGrid = current.grid.map {row -> row.toMutableList()}
        newGrid[row][col] = number

        _uiState.update {
            it.copy(
                grid = newGrid.map { it.toList() },
                canUndo = true
            )
        }
        checkWin()
    }

    fun onEraserClick(){
        val current = _uiState.value
        val (row,col) = current.selectedCell ?: return

        if (current.gridInit[row][col]!=0) return

        val newGrid = current.grid.map {row -> row.toMutableList()}
        newGrid[row][col] = 0

        _uiState.update {
            it.copy(
                grid = newGrid.map { it.toList() },
                canUndo = true
            )
        }
        checkWin()
    }

    fun onPencilModeToggle() { // не работает
        _uiState.update { it.copy(isPencilModeActive = !it.isPencilModeActive) }
    }

    fun onQuickPencilModeToggle() { // не работает
        _uiState.update { it.copy(isQuickPencilModeActive = !it.isQuickPencilModeActive) }
    }

    fun onUndoClick() { // не работает
        _uiState.update { it.copy(canUndo = false) }
    }

    fun onHintClick() { // не работает
    }

    private fun Array<IntArray>.toListOfLists(): List<List<Int>> =
        this.map { it.toList() }

    private fun checkWin(){
        val state = _uiState.value
        if (state.grid.any{row -> row.any{it == 0}}) return
        if (state.grid == state.solution) _uiState.update { it.copy(isSolved = true) }
    }
    fun dismissVictoryDialog() {
        _uiState.update { it.copy(isSolved = false) }
    }
}