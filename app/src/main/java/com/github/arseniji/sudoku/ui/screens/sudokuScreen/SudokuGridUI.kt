package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import android.R
import androidx.annotation.Px
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.github.arseniji.sudoku.logic.SudokuGrid
import kotlinx.coroutines.selects.select

@Composable
fun SudokuGrid(
    modifier: Modifier = Modifier,
    thinBorder: Dp = 1.dp,
    thickBorder: Dp = 3.dp,
    borderColor: Color = Color.Black,
    grid: List<List<Int>>,
    initGrid: List<List<Int>>,
    selected: Pair<Int,Int>?,
    highlightedNumber: Int?,
    onCellClick: (Pair<Int,Int>) -> Unit
){
    Box(modifier = modifier){
        Column(modifier = Modifier.matchParentSize()) {
            for(row in 0..8){
                Row(modifier = Modifier.weight(1f)){
                    for(col in 0..8){
                        val value = grid[row][col]
                        val init = initGrid[row][col]
                        SudokuCell(
                            modifier = Modifier.weight(1f),
                            value = value,
                            initValue = init,
                            selected = selected == (row to col),
                            isHighlighted = highlightedNumber != null && value == highlightedNumber,
                            onClick = { onCellClick(row to col) }
                        )
                    }
                }
            }
        }
        Canvas(modifier = modifier.matchParentSize()){
            val thinBorderPx = thinBorder.toPx()
            val thickBorderPx = thickBorder.toPx()
            val cellWidth = size.width / 9f
            val cellHeight = size.height / 9f

            for (i in 1..8){
                val x = i * cellWidth
                val width = if (i%3 == 0) thickBorderPx else thinBorderPx
                drawLine(
                    color = borderColor,
                    start = Offset(x - width / 2, 0f),
                    end = Offset(x - width/2, size.height),
                    strokeWidth = width
                )
            }

            for (i in 1..8){
                val y = i * cellHeight
                val width = if (i%3==0) thickBorderPx else thinBorderPx
                drawLine(
                    color = borderColor,
                    start = Offset(0f,y-width/2),
                    end = Offset(size.width, y-width/2),
                    strokeWidth = width
                )
            }

            drawRect(
                color = borderColor,
                topLeft = Offset(thickBorderPx/2,thickBorderPx/2),
                size = Size(size.width - thickBorderPx, size.height - thickBorderPx),
                style = Stroke(width = thickBorderPx)
            )
        }
    }

}
