package com.dma.studentapplication.ui

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.dma.studentapplication.StudentAppScreen

@Composable
fun QuizRoute(
    selectedTopic: String,
    navController: NavController,
    viewModel: QuizViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(selectedTopic) {
        viewModel.loadTopic(context, selectedTopic)
    }

    if (uiState.isFinished) {
        LaunchedEffect(Unit) {
            viewModel.saveQuizResult(selectedTopic)
            navController.navigate(StudentAppScreen.Summary.name)
        }
        return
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
