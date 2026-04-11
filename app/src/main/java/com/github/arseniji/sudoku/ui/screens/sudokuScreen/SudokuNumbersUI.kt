package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp

@Composable
fun SudokuNumbers(
    onNumberClick: (Int) -> Unit
){
    Row() {
        for (n in 1..9){
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .border(1.dp,Color.Black)
                    .clickable {onNumberClick(n)},
                contentAlignment = Alignment.Center

            )
            {
                Text(n.toString())
            }
        }
    }
}