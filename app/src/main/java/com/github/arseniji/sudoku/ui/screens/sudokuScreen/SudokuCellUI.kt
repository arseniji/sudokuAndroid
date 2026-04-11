package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SudokuCell(
    modifier: Modifier = Modifier,
    value: Int,
    selected: Boolean,
    onClick: () -> Unit
){
    Box(
        modifier = modifier
            .fillMaxSize()
            .size(35.dp)
            .background(
                if (selected) Color.LightGray else Color.White
            )
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        if (value!=0){
            Text(value.toString())
        }
    }
}