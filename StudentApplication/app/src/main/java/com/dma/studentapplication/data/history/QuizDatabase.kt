package com.dma.studentapplication.data.history

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [QuizHistoryEntity::class, QuizAnswerEntity::class],
    version = 1
)
abstract class QuizDatabase : RoomDatabase() {

    abstract fun quizHistoryDao(): QuizHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun getDatabase(context: Context): QuizDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    QuizDatabase::class.java,
                    "quiz_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
