package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ApplicationProvider
import com.example.data.BookContentRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h915dp-xxhdpi")
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `read app_name string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("ဆော့ဝဲစာအုပ်", appName)
    }

    @Test
    fun `all chapters contain both myanmar and pao text`() {
        val chapters = BookContentRepository.allChapters
        assertEquals(14, chapters.size)
        chapters.forEach { chapter ->
            assertTrue(chapter.title.myanmar.isNotBlank())
            assertTrue(chapter.title.pao.isNotBlank())
            assertTrue(chapter.blocks.isNotEmpty())
        }
    }

    @Test
    fun `quiz questions have valid correct indices`() {
        BookContentRepository.quizQuestions.forEach { q ->
            assertTrue(q.correctIndex in q.options.indices)
            assertTrue(q.question.myanmar.isNotBlank())
            assertTrue(q.question.pao.isNotBlank())
        }
    }

    @Test
    fun `main activity launches and navigates across all screens and dialogs`() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_menu_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("continue_reading_button").assertIsDisplayed()

        // Open drawer & About dialog
        composeTestRule.onNodeWithTag("home_menu_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("app_menu_drawer").assertIsDisplayed()
        composeTestRule.onNodeWithTag("drawer_about_button").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("developer_about_card").assertIsDisplayed()
        composeTestRule.onNodeWithTag("about_dialog_close_button").performClick()
        composeTestRule.waitForIdle()

        // Switch languages on Home
        composeTestRule.onAllNodesWithTag("lang_toggle_myanmar").onFirst().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onAllNodesWithTag("lang_toggle_pao").onFirst().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onAllNodesWithTag("lang_toggle_bilingual").onFirst().performClick()
        composeTestRule.waitForIdle()

        // Navigate to Bookmarks
        composeTestRule.onNodeWithTag("nav_bookmarks").performClick()
        composeTestRule.waitForIdle()

        // Navigate to Labs and switch all 4 tabs
        composeTestRule.onNodeWithTag("nav_labs").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("lab_tab_1").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("lab_tab_2").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("lab_tab_3").performClick()
        composeTestRule.waitForIdle()

        // Navigate to Quiz & Settings and open Update dialog
        composeTestRule.onNodeWithTag("nav_quiz").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("theme_chip_dark").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("theme_chip_light").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("quiz_settings_list")
            .performScrollToNode(hasTestTag("settings_update_button"))
        composeTestRule.onNodeWithTag("settings_update_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("update_open_playstore_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("update_dialog_close_button").performClick()
        composeTestRule.waitForIdle()

        // Navigate back Home and open Chapter Reader
        composeTestRule.onNodeWithTag("nav_home").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("continue_reading_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("reader_font_size_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("reader_bookmark_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("reader_back_button").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_menu_button").assertIsDisplayed()
    }

    @Test
    fun `all drawable bitmaps decode cleanly`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val hero = android.graphics.BitmapFactory.decodeResource(context.resources, R.drawable.img_hero_banner)
        val empty = android.graphics.BitmapFactory.decodeResource(context.resources, R.drawable.img_empty_bookmarks)
        val fg = android.graphics.BitmapFactory.decodeResource(context.resources, R.drawable.icon_foreground_img)
        assertTrue(hero != null && hero.width > 0 && hero.height > 0)
        assertTrue(empty != null && empty.width > 0 && empty.height > 0)
        assertTrue(fg != null && fg.width > 0 && fg.height > 0)
    }

    @Test
    fun `drawer theme toggle and quiz answer selection work cleanly`() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_menu_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("drawer_theme_dark").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("drawer_theme_system").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("drawer_update_button").performScrollTo().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("update_dialog_close_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_quiz").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("quiz_settings_list")
            .performScrollToNode(hasTestTag("quiz_q1_opt_1"))
        composeTestRule.onNodeWithTag("quiz_q1_opt_1").performClick()
        composeTestRule.waitForIdle()
    }

    @Test
    @Config(sdk = [36], qualifiers = "w840dp-h1000dp-xxhdpi")
    fun `tablet navigation rail layout launches cleanly`() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("rail_home").assertIsDisplayed()
        composeTestRule.onNodeWithTag("rail_labs").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("rail_quiz").performClick()
        composeTestRule.waitForIdle()
    }
}
