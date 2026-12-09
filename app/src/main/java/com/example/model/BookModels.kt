package com.example.model

enum class LanguageMode {
    MYANMAR,
    PAO,
    BILINGUAL
}

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

enum class ChapterCategory {
    CODING,
    APK,
    API_KEY,
    RECIPES
}

enum class Difficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

enum class TutorialPhase {
    GET_KEY,
    WRITE_TO_APK,
    MANAGE_SECURELY
}

data class BilingualText(
    val myanmar: String,
    val pao: String
) {
    fun forMode(mode: LanguageMode): String = when (mode) {
        LanguageMode.MYANMAR -> myanmar
        LanguageMode.PAO -> pao
        LanguageMode.BILINGUAL -> "$myanmar\n\n$pao"
    }
}

sealed class LessonBlock {
    data class Paragraph(
        val heading: BilingualText? = null,
        val body: BilingualText
    ) : LessonBlock()

    data class CodeSnippet(
        val fileName: String,
        val language: String,
        val caption: BilingualText,
        val code: String
    ) : LessonBlock()

    data class Callout(
        val isWarning: Boolean,
        val title: BilingualText,
        val message: BilingualText
    ) : LessonBlock()

    data class BulletList(
        val title: BilingualText,
        val items: List<BilingualText>
    ) : LessonBlock()
}

data class Chapter(
    val id: String,
    val number: Int,
    val category: ChapterCategory,
    val difficulty: Difficulty,
    val readMinutes: Int,
    val title: BilingualText,
    val summary: BilingualText,
    val blocks: List<LessonBlock>
)

data class QuizQuestion(
    val id: String,
    val category: ChapterCategory,
    val question: BilingualText,
    val options: List<BilingualText>,
    val correctIndex: Int,
    val explanation: BilingualText
)

data class ChecklistItem(
    val id: String,
    val title: BilingualText,
    val detail: BilingualText,
    val command: String? = null
)

data class CommandReference(
    val id: String,
    val title: BilingualText,
    val command: String,
    val description: BilingualText
)

data class ApiTutorialStep(
    val id: String,
    val stepNumber: Int,
    val phase: TutorialPhase,
    val title: BilingualText,
    val description: BilingualText,
    val tip: BilingualText? = null,
    val codeFileName: String? = null,
    val codeLanguage: String? = null,
    val code: String? = null
)
