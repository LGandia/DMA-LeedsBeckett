package com.dma.studentapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.model.Question

@Composable
fun SummaryScreen(
    score: Int,
    onRestart: () -> Unit,
    questions: List<Question>,
    userAnswers: List<Int?>,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "QUIZ FINISHED!",
            style = MaterialTheme.typography.displayMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "YOU SCORED $score OUT OF 10",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Top
        ) {
            itemsIndexed(questions) { index, question ->

                val userAnswer = userAnswers.getOrNull(index)
                val correctAnswer = question.correctAnswerIndex
                val isCorrect = userAnswer == correctAnswer

                val bgColor =
                    if (isCorrect) MaterialTheme.colorScheme.tertiaryContainer
                    else MaterialTheme.colorScheme.errorContainer

                val textColor =
                    if (isCorrect) MaterialTheme.colorScheme.onTertiaryContainer
                    else MaterialTheme.colorScheme.onErrorContainer

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            text = question.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            color = textColor
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Your Answer: ${question.options[userAnswer ?: 0]}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = textColor
                        )

                        if (!isCorrect) {
                            Text(
                                text = "Correct Answer: ${question.options[correctAnswer]}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = textColor
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onRestart) {
            Text(text = "Restart Quiz")
        }
    }
}
