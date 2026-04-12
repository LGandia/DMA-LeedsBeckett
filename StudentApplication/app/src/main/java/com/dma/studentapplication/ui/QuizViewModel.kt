package com.dma.studentapplication.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.data.DataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState

    fun loadTopic(context: Context, topic: String) {
        viewModelScope.launch {
            val file = DataSource.mapTopicToFile(topic)
            val questionList = DataSource.loadQuestions(context, file)

            _uiState.value = QuizUiState(
                questions = questionList.questions,
                currentIndex = 0,
                selectedAnswerIndex = null,
                isFinished = false
            )
        }
    }

    fun selectAnswer(index: Int) {
        val current = _uiState.value

        if (current.selectedAnswerIndex == index) {
            nextQuestion()
            return
        }

        _uiState.value = current.copy(
            selectedAnswerIndex = index
        )
    }

    fun nextQuestion() {
        val state = _uiState.value

        if (state.currentIndex + 1 >= state.questions.size) {
            _uiState.value = state.copy(isFinished = true)
        } else {
            _uiState.value = state.copy(
                currentIndex = state.currentIndex + 1,
                selectedAnswerIndex = null
            )
        }
    }
}