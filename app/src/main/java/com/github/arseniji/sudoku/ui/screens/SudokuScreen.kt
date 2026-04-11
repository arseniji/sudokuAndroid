package com.github.arseniji.sudoku.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.arseniji.sudoku.ui.screens.sudokuScreen.SudokuControlButtons
import com.github.arseniji.sudoku.ui.screens.sudokuScreen.SudokuGrid
import com.github.arseniji.sudoku.ui.screens.sudokuScreen.SudokuNumbers
import com.github.arseniji.sudoku.viewmodel.SudokuViewModel


@Composable
fun SudokuScreen(
    modifier: Modifier = Modifier,
    viewModel: SudokuViewModel = viewModel(),
    onBackToMenu: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isSolved){
        AlertDialog(
            onDismissRequest = { viewModel.dismissVictoryDialog() },
            title = { Text("🏆 Победа!") },
            text = { Text("Поздравляем! Вы успешно решили головоломку.") },
            confirmButton = {
                Button(onClick = onBackToMenu) {
                    Text("Новая игра")
                }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.dismissVictoryDialog() }) {
                    Text("Продолжить")
                }
            }
        )
    }



    if (uiState.isLoading) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }
    
    val highlightedNumber = uiState.selectedCell?.let { (row,col) ->
        uiState.grid[row][col].takeIf { it != 0 } }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {

        TextButton(onClick = onBackToMenu) {
            Text("Назад")
        }

        SudokuGrid(
            modifier = Modifier.aspectRatio(1f).fillMaxWidth(0.8f),
            grid = uiState.grid,
            initGrid = uiState.gridInit,
            selected = uiState.selectedCell,
            highlightedNumber = highlightedNumber,
            onCellClick = { (row,col) -> viewModel.onCellClick(row,col)}
        )
        SudokuNumbers(
            onNumberClick = {number -> viewModel.onNumberClick(number)}
        )
        SudokuControlButtons(
            onPencilClick = {viewModel.onPencilModeToggle() },
            onUndoClick = {viewModel.onUndoClick()},
            onHintClick = {viewModel.onHintClick()},
            onEraserClick = {viewModel.onEraserClick()},
            onFastPencilClick = { viewModel.onQuickPencilModeToggle() },
            isPencilActive = uiState.isPencilModeActive,
            isFastPencilActive = uiState.isQuickPencilModeActive,
            canUndo = uiState.canUndo
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SudokuScreenPreview() {
    MaterialTheme {
        SudokuScreen(viewModel = androidx.lifecycle.viewmodel.compose.viewModel(), onBackToMenu = {})
    }
}