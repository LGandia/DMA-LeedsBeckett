package com.dma.studentapplication.data.history

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizHistoryDao {

    @Insert
    suspend fun insertHistory(history: QuizHistoryEntity): Long

    @Insert
    suspend fun insertAnswers(answers: List<QuizAnswerEntity>)

    @Query("SELECT * FROM quiz_history ORDER BY dateTaken DESC")
    fun getAllHistory(): Flow<List<QuizHistoryEntity>>

    @Query("SELECT * FROM quiz_history WHERE topic = :topic ORDER BY dateTaken DESC")
    fun getHistoryByTopic(topic: String): Flow<List<QuizHistoryEntity>>

    @Query("SELECT * FROM quiz_answers WHERE quizId = :quizId")
    suspend fun getAnswersForHistory(quizId: Long): List<QuizAnswerEntity>
}
