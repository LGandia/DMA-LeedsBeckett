package com.dma.studentapplication.ui.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.data.history.QuizAnswerEntity
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryDetailScreen(
    viewModel: HistoryViewModel,
    historyId: Long,
    onBack: () -> Unit
) {
    val answers by viewModel.historyDetail.collectAsState()
    val historyList by viewModel.historyList.collectAsState()
    val historyEntry = historyList.find { it.id.toLong() == historyId }

    val dateFormat = remember { SimpleDateFormat("dd MMM yyyy", Locale.getDefault()) }

    LaunchedEffect(historyId) {
        viewModel.loadHistoryDetail(historyId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if (historyEntry != null) {
                        val dateString = dateFormat.format(Date(historyEntry.dateTaken)).uppercase()
                        Text(
                            text = "${historyEntry.topic.uppercase()} - ${historyEntry.score}/10 - $dateString",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.Top
        ) {
            items(answers) { answer ->
                AnswerCard(answer)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun AnswerCard(answer: QuizAnswerEntity) {

    val isCorrect = answer.userAnswerIndex == answer.correctAnswerIndex

    val bgColor =
        if (isCorrect) MaterialTheme.colorScheme.tertiaryContainer
        else MaterialTheme.colorScheme.errorContainer

    val textColor =
        if (isCorrect) MaterialTheme.colorScheme.onTertiaryContainer
        else MaterialTheme.colorScheme.onErrorContainer

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = answer.questionText,
                style = MaterialTheme.typography.titleMedium,
                color = textColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Correct: ${answer.correctAnswerIndex}",
                style = MaterialTheme.typography.bodyMedium,
                color = textColor
            )

            if (!isCorrect) {
                Text(
                    text = "Your Answer: ${answer.userAnswerIndex}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}
