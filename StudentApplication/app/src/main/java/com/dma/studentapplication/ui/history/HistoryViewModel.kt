package com.dma.studentapplication.ui.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dma.studentapplication.data.history.QuizHistoryDao
import com.dma.studentapplication.data.history.QuizHistoryEntity
import com.dma.studentapplication.data.history.QuizAnswerEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val dao: QuizHistoryDao
) : ViewModel() {

    private val _historyList = MutableStateFlow<List<QuizHistoryEntity>>(emptyList())
    val historyList: StateFlow<List<QuizHistoryEntity>> = _historyList.asStateFlow()

    private val _selectedTopic = MutableStateFlow("All")
    val selectedTopic: StateFlow<String> = _selectedTopic.asStateFlow()

    private val _filteredHistory = MutableStateFlow<List<QuizHistoryEntity>>(emptyList())
    val filteredHistory: StateFlow<List<QuizHistoryEntity>> = _filteredHistory.asStateFlow()

    private val _historyDetail = MutableStateFlow<List<QuizAnswerEntity>>(emptyList())
    val historyDetail: StateFlow<List<QuizAnswerEntity>> = _historyDetail.asStateFlow()


    init {
        loadAllHistory()
    }

    fun loadAllHistory() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.getAllHistory().collect { list ->
                _historyList.value = list
                applyFilter()
            }
        }
    }

    fun filterByTopic(topic: String) {
        _selectedTopic.value = topic
        applyFilter()
    }

    private fun applyFilter() {
        val topic = _selectedTopic.value
        val list = _historyList.value

        _filteredHistory.value =
            if (topic == "All") list
            else list.filter { it.topic == topic }
    }

    fun loadHistoryDetail(historyId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            val answers = dao.getAnswersForHistory(historyId)
            _historyDetail.value = answers
        }
    }
}
