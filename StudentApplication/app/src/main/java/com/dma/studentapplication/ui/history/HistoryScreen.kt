package com.dma.studentapplication.ui.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.data.history.QuizHistoryEntity
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel,
    onHistorySelected: (Long) -> Unit
) {
    val historyList by viewModel.filteredHistory.collectAsState()
    val selectedTopic by viewModel.selectedTopic.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "QUIZ HISTORY",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        TopicFilterDropdown(
            selected = selectedTopic,
            allHistory = viewModel.historyList.collectAsState().value,
            onSelect = { viewModel.filterByTopic(it) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {
            items(historyList) { item ->
                HistoryListItem(
                    history = item,
                    onClick = { onHistorySelected(item.id.toLong()) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun TopicFilterDropdown(
    selected: String,
    allHistory: List<QuizHistoryEntity>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val topics = listOf("All") + allHistory.map { it.topic }.distinct()

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("Filter: $selected")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            topics.forEach { topic ->
                DropdownMenuItem(
                    text = { Text(topic) },
                    onClick = {
                        expanded = false
                        onSelect(topic)
                    }
                )
            }
        }
    }
}

@Composable
private fun HistoryListItem(
    history: QuizHistoryEntity,
    onClick: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }
    val dateString = dateFormat.format(Date(history.dateTaken))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = history.topic,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = dateString,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "${history.score}/10",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
