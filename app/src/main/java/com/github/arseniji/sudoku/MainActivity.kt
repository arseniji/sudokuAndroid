package com.github.arseniji.sudoku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.github.arseniji.sudoku.enums.Difficulty
import com.github.arseniji.sudoku.logic.SudokuGrid
import com.github.arseniji.sudoku.ui.theme.SudokuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SudokuTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    SudokuScreen()
                }
            }
        }
    }
}

@Composable
fun SudokuScreen() {
    var puzzle by remember { mutableStateOf<Array<IntArray>?>(null) }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            val generator = SudokuGrid(Difficulty.MEDIUM)
            puzzle = generator.grid
        }) {
            Text("Новая игра")
        }

        Spacer(modifier = Modifier.height(24.dp))
        puzzle?.let { grid ->
            SudokuGridDisplay(grid)
        }
    }
}

@Composable
fun SudokuGridDisplay(grid: Array<IntArray>) {
    Column(modifier = Modifier.padding(8.dp)) {
        grid.forEachIndexed { rowIndex, row ->
            Row {
                row.forEachIndexed { colIndex, value ->
                    val borderSize = if (rowIndex % 3 == 2) 2.dp else 1.dp
                    val borderColor = if (rowIndex % 3 == 2) Color.Black else Color.LightGray
                    val rightBorder = if (colIndex % 3 == 2) 2.dp else 1.dp
                    val rightColor = if (colIndex % 3 == 2) Color.Black else Color.LightGray

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .border(borderSize, borderColor)
                            .padding(end = rightBorder)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (value == 0) "" else value.toString(),
                            color = if (value != 0) Color.Black else Color.Transparent
                        )
                    }
                }
            }
        }
    }
}