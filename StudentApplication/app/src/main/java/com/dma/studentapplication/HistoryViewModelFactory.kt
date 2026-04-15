package com.dma.studentapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.dma.studentapplication.data.history.QuizHistoryDao
import com.dma.studentapplication.ui.history.HistoryViewModel

class HistoryViewModelFactory(
    private val historyDao: QuizHistoryDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {
            return HistoryViewModel(historyDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
