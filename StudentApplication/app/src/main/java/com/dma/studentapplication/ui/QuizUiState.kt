package com.dma.studentapplication.ui

import com.dma.studentapplication.model.Question

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val score: Int = 0,
    val isFinished: Boolean = false,
    val userAnswers: MutableList<Int?> = mutableListOf()
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentIndex)
}