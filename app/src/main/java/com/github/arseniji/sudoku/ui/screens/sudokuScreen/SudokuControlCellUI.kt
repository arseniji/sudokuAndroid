package com.github.arseniji.sudoku.ui.screens.sudokuScreen

import android.media.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import com.github.arseniji.sudoku.enums.ButtonTypes
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SudokuControlCell(
    type: ButtonTypes,
    onClick: ()->Unit,
    enabled: Boolean = true,
    isSelected: Boolean = false
){
    val icon = when(type){
        ButtonTypes.undo -> Icons.AutoMirrored.Filled.Undo
        ButtonTypes.hint -> Icons.Default.Lightbulb
        ButtonTypes.eraser -> Icons.Default.Cancel
        ButtonTypes.pencil -> Icons.Default.Edit
        ButtonTypes.quickPencil -> Icons.Default.AutoFixHigh
    }
    IconButton(onClick = onClick, enabled = enabled, modifier = Modifier) {
        Icon(
            imageVector = icon,
            contentDescription = type.toString(),
            tint = when{
                !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.40f)
                isSelected -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }
        )
    }

}