package com.dma.studentapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dma.studentapplication.data.history.QuizHistoryDao
import com.dma.studentapplication.ui.QuizViewModel

class QuizViewModelFactory(
    private val historyDao: QuizHistoryDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            return QuizViewModel(historyDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
