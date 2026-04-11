package com.github.arseniji.sudoku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.github.arseniji.sudoku.ui.SudokuApp
import com.github.arseniji.sudoku.ui.screens.SudokuScreen
import com.github.arseniji.sudoku.ui.theme.SudokuTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SudokuTheme {
                SudokuApp()
            }
        }
    }
}