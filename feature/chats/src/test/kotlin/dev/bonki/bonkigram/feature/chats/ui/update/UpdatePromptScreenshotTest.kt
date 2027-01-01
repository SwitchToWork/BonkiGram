package dev.bonki.bonkigram.feature.chats.ui.update

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureScreenRoboImage
import dev.bonki.bonkigram.core.domain.model.ThemeMode
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.chats.ui.COMPACT
import dev.bonki.bonkigram.feature.chats.ui.ChatListScreen
import dev.bonki.bonkigram.feature.chats.ui.ComponentActivityRegistration
import dev.bonki.bonkigram.feature.chats.ui.goldenPath
import dev.bonki.bonkigram.feature.chats.ui.preview.ChatListPreviewData
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Goldens of the card that tells of a newer BonkiGram, above the chat list, light and dark. Brand colors. */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class UpdatePromptScreenshotTest {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun light() = capture("light", ThemeMode.Light)

    @Test
    fun dark() = capture("dark", ThemeMode.Dark)

    @OptIn(ExperimentalRoborazziApi::class)
    private fun capture(
        name: String,
        themeMode: ThemeMode,
    ) {
        composeRule.setContent {
            BonkiGramTheme(themeMode = themeMode, dynamicColor = false) {
                ChatListScreen(
                    state = ChatListPreviewData.content,
                    onEvent = {},
                    header = { UpdatePromptCard("2.10.0", onNotNow = {}, onOpen = {}) },
                )
            }
        }
        composeRule.waitForIdle()
        captureScreenRoboImage(goldenPath(javaClass, name))
    }
}
