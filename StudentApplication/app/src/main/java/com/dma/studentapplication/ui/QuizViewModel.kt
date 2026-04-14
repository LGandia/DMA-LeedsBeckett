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
            val selectedQuestions = questionList.questions.shuffled().take(10)

            _uiState.value = QuizUiState(
                questions = selectedQuestions,
                currentIndex = 0,
                selectedAnswerIndex = null,
                score = 0,
                isFinished = false
            )
        }
    }

    fun selectAnswer(index: Int) {
        val state = _uiState.value

        if (state.userAnswers.size > state.currentIndex){
            state.userAnswers[state.currentIndex] = index
        } else{
            state.userAnswers.add(index)
        }

        if (state.selectedAnswerIndex == index) {
            nextQuestion()
            return
        }

        _uiState.value = state.copy(
            selectedAnswerIndex = index
        )
    }

    fun nextQuestion() {
        val state = _uiState.value

        val updatedScore =
            if (state.selectedAnswerIndex == state.currentQuestion?.correctAnswerIndex) {
                state.score + 1
            } else state.score

        val nextIndex = state.currentIndex + 1

        if (nextIndex >= 10) {
            _uiState.value = state.copy(
                score = updatedScore,
                isFinished = true
            )
        } else {
            _uiState.value = state.copy(
                currentIndex = nextIndex,
                selectedAnswerIndex = null,
                score = updatedScore
            )
        }
    }
    fun resetQuiz() {
        _uiState.value = QuizUiState()
    }
}