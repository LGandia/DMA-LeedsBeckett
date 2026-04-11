package com.dma.studentapplication.ui

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun QuizRoute(
    selectedTopic: String,
    viewModel: QuizViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(selectedTopic) {
        viewModel.loadTopic(context, selectedTopic)
    }

    uiState.currentQuestion?.let { question ->
        QuestionScreen(
            questionNumber = uiState.currentIndex + 1,
            question = question,
            selectedIndex = uiState.selectedAnswerIndex,
            onOptionSelected = { viewModel.selectAnswer(it) }
        )
    }
}
