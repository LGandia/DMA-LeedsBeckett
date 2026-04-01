package com.dma.studentapplication.data

import android.content.Context
import com.dma.studentapplication.model.QuestionList
import kotlinx.serialization.json.Json

object DataSource {

    // 1. Topics shown on the HomeScreen
    val topics = listOf(
        "Activity & Intent",
        "Jetpack Compose",
        "Kotlin",
        "Viewmodel & Room"
    )

    // 2. Map topic → JSON filename in assets/
    fun mapTopicToFile(topic: String): String {
        return when (topic) {
            "Activity & Intent" -> "activity_&_intent.json"
            "Jetpack Compose" -> "jetpack_compose.json"
            "Kotlin" -> "kotlin.json"
            "Viewmodel & Room" -> "viewmodel_&_room.json"
            else -> error("Unknown topic: $topic")
        }
    }

    // 3. Load and parse JSON using Kotlin Serialization
    fun loadQuestions(context: Context, fileName: String): QuestionList {
        val jsonString = context.assets.open(fileName)
            .bufferedReader()
            .use { it.readText() }

        return Json.decodeFromString<QuestionList>(jsonString)
    }
}
