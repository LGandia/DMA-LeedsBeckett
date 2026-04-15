package com.dma.studentapplication.ui.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.data.history.QuizAnswerEntity

@Composable
fun HistoryDetailScreen(
    viewModel: HistoryViewModel,
    historyId: Long
) {
    val answers by viewModel.historyDetail.collectAsState()

    LaunchedEffect(historyId) {
        viewModel.loadHistoryDetail(historyId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "TEST DETAILS",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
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
                text = "Your Answer: ${answer.userAnswerIndex}",
                style = MaterialTheme.typography.bodyMedium,
                color = textColor
            )

            if (!isCorrect) {
                Text(
                    text = "Correct Answer: ${answer.correctAnswerIndex}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor
                )
            }
        }
    }
}
