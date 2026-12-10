package com.example.data

import com.example.model.Chapter
import com.example.model.ChecklistItem
import com.example.model.CommandReference
import com.example.model.QuizQuestion

object BookContentRepository {
    val allChapters: List<Chapter> by lazy {
        CodingChaptersData.chapters +
            ApkChaptersData.chapters +
            ApiKeyChaptersData.chapters +
            RecipeChaptersData.chapters
    }

    val apkChecklist: List<ChecklistItem>
        get() = QuizAndLabData.apkChecklist

    val quickCommands: List<CommandReference>
        get() = QuizAndLabData.quickCommands

    val quizQuestions: List<QuizQuestion>
        get() = QuizAndLabData.quizQuestions

    fun getChapterById(id: String): Chapter? = allChapters.find { it.id == id }
}
