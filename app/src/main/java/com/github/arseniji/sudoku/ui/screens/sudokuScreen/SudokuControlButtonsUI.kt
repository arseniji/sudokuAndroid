package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.github.arseniji.sudoku.enums.ButtonTypes

@Composable
fun SudokuControlButtons(
    modifier: Modifier = Modifier,
    onPencilClick: () -> Unit,
    onUndoClick: () -> Unit,
    onEraserClick: ()->Unit,
    onHintClick: ()->Unit,
    onFastPencilClick: ()->Unit,
    isPencilActive: Boolean = false,
    isFastPencilActive: Boolean = false,
    canUndo: Boolean = true

){
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 2.dp,
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SudokuControlCell(
                type = ButtonTypes.undo,
                onClick = onUndoClick,
                enabled = canUndo
            )
            SudokuControlCell(
                type = ButtonTypes.hint,
                onClick = onHintClick
            )
            SudokuControlCell(
                type = ButtonTypes.eraser,
                onClick = onEraserClick
            )
            SudokuControlCell(
                type = ButtonTypes.pencil,
                onClick = onPencilClick,
                isSelected = isPencilActive
            )
            SudokuControlCell(
                type = ButtonTypes.quickPencil,
                onClick = onFastPencilClick,
                isSelected = isFastPencilActive
            )
        }
    }
}