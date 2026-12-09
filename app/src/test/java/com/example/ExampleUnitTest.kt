package com.example

import com.example.data.ApiKeyTutorialData
import com.example.data.BookContentRepository
import com.example.data.BookUiStrings
import com.example.model.ChapterCategory
import com.example.model.TutorialPhase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun all_chapters_contain_both_myanmar_and_pao_content() {
        val chapters = BookContentRepository.allChapters
        assertEquals(14, chapters.size)
        chapters.forEach { chapter ->
            assertTrue(chapter.title.myanmar.isNotBlank())
            assertTrue(chapter.title.pao.isNotBlank())
            assertTrue(chapter.summary.myanmar.isNotBlank())
            assertTrue(chapter.summary.pao.isNotBlank())
            assertTrue(chapter.blocks.isNotEmpty())
        }
        assertTrue(chapters.any { it.category == ChapterCategory.CODING })
        assertTrue(chapters.any { it.category == ChapterCategory.APK })
        assertTrue(chapters.any { it.category == ChapterCategory.API_KEY })
        assertTrue(chapters.any { it.category == ChapterCategory.RECIPES })
    }

    @Test
    fun api_key_tutorial_covers_all_three_phases_bilingually() {
        val steps = ApiKeyTutorialData.steps
        assertEquals(7, steps.size)
        steps.forEach { step ->
            assertTrue(step.title.myanmar.isNotBlank())
            assertTrue(step.title.pao.isNotBlank())
            assertTrue(step.description.myanmar.isNotBlank())
            assertTrue(step.description.pao.isNotBlank())
        }
        assertTrue(steps.any { it.phase == TutorialPhase.GET_KEY })
        assertTrue(steps.any { it.phase == TutorialPhase.WRITE_TO_APK })
        assertTrue(steps.any { it.phase == TutorialPhase.MANAGE_SECURELY })
        assertEquals("ခွန်အေးထွန်း", BookUiStrings.developerName)
        assertEquals("htunofficial9@gmail.com", BookUiStrings.contactEmail)
        assertEquals("https://www.facebook.com/share/1CuJjPcLCT/", BookUiStrings.contactFacebookUrl)
    }

    @Test
    fun quiz_questions_and_checklist_are_valid() {
        assertTrue(BookContentRepository.quizQuestions.isNotEmpty())
        BookContentRepository.quizQuestions.forEach { q ->
            assertTrue(q.correctIndex in q.options.indices)
            assertTrue(q.question.myanmar.isNotBlank())
            assertTrue(q.question.pao.isNotBlank())
        }
        assertTrue(BookContentRepository.apkChecklist.isNotEmpty())
        assertTrue(BookContentRepository.quickCommands.isNotEmpty())
    }
}
