package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SudokuCell(
    modifier: Modifier = Modifier,
    value: Int,
    initValue: Int,
    selected: Boolean,
    onClick: () -> Unit,
    isHighlighted: Boolean
){
    val bgColor = when{
        selected -> MaterialTheme.colorScheme.primaryContainer
        isHighlighted -> MaterialTheme.colorScheme.secondaryContainer
        else -> Color.White
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .size(35.dp)
            .background(bgColor)
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        if (initValue != 0){
            Text(
                text = value.toString(),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 28.sp
            )
        }
        else if (value!=0){
            Text(
                text = value.toString(),
                color = Color.Blue,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 28.sp
            )
        }
    }
}