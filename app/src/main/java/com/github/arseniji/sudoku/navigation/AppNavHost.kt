package com.github.arseniji.sudoku.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.arseniji.sudoku.ui.screens.MainMenuScreen
import com.github.arseniji.sudoku.ui.screens.SudokuScreen
import com.github.arseniji.sudoku.viewmodel.SudokuViewModel


enum class AppScreen { MENU, GAME }

@Composable
fun SudokuApp() {
    var currentScreen by remember { mutableStateOf(AppScreen.MENU) }
    val viewModel: SudokuViewModel = viewModel()

    when (currentScreen) {
        AppScreen.MENU -> MainMenuScreen(
            onStartGame = { difficulty ->
                viewModel.startNewGame(difficulty)
                currentScreen = AppScreen.GAME
            },
            onDailyChallenge = { },
            onStatistics = { }
        )
        AppScreen.GAME -> SudokuScreen(
            viewModel = viewModel,
            onBackToMenu = { currentScreen = AppScreen.MENU }
        )
    }
}