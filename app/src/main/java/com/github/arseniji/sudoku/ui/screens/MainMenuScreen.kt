package com.github.arseniji.sudoku.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.github.arseniji.sudoku.enums.Difficulty
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement

@Composable
fun MainMenuScreen(
    modifier: Modifier = Modifier,
    onStartGame: (Difficulty) -> Unit = {},
    onDailyChallenge: () -> Unit = {},
    onStatistics: () -> Unit = {}
) {
    val context = LocalContext.current
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Extension,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Text("Судоку", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Тренируй логику каждый день",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Difficulty.values().forEach { dif ->
            Button(
                onClick = {onStartGame(dif)},
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = when (dif) {
                        Difficulty.EASY -> Icons.Default.SentimentVerySatisfied
                        Difficulty.MEDIUM -> Icons.Default.SentimentNeutral
                        Difficulty.HARD -> Icons.Default.SentimentVeryDissatisfied
                    },
                    contentDescription = null,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    when (dif) {
                        Difficulty.EASY -> "Легкий уровень"
                        Difficulty.MEDIUM -> "Средний уровень"
                        Difficulty.HARD -> "Тяжелый уровень"
                    }
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            onClick = onDailyChallenge,
            enabled = false
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.CalendarToday, contentDescription = null)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Ежедневный челлендж", style = MaterialTheme.typography.titleMedium)
                    Text("Новая головоломка каждый день", style = MaterialTheme.typography.bodySmall)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Lock, contentDescription = "Скоро", tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        OutlinedButton(
            onClick = onStatistics,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.BarChart, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
            Text("Статистика")
        }
    }
}
}

@Preview(showBackground = true)
@Composable
fun MainMenuScreenPreview() {
    MaterialTheme {
        MainMenuScreen()
    }
}