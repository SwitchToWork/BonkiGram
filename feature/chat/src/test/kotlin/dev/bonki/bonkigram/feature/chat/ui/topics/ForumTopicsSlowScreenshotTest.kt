package dev.bonki.bonkigram.feature.chat.ui.topics

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureScreenRoboImage
import dev.bonki.bonkigram.core.domain.model.ThemeMode
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.chat.ui.COMPACT
import dev.bonki.bonkigram.feature.chat.ui.ComponentActivityRegistration
import dev.bonki.bonkigram.feature.chat.ui.FONT_SCALE_200
import dev.bonki.bonkigram.feature.chat.ui.SlowAfter
import dev.bonki.bonkigram.feature.chat.ui.goldenPath
import dev.bonki.bonkigram.feature.chat.ui.preview.TopicsPreviewData
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.time.Duration.Companion.seconds

/**
 * Goldens of a forum's topic list once a page takes long (`docs/DESIGN_SYSTEM.md`, "Loading"): the first page, light,
 * dark and at 200% font scale, and the next page below the topics. Brand colors.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class ForumTopicsSlowScreenshotTest {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun light() = capture("light", ThemeMode.Light)

    @Test
    fun dark() = capture("dark", ThemeMode.Dark)

    @Test
    @Config(fontScale = FONT_SCALE_200)
    fun fontScale200() = capture("fontScale200", ThemeMode.Light)

    @Test
    fun nextPage() = capture("nextPage", ThemeMode.Light, TopicsPreviewData.loadingMore)

    @OptIn(ExperimentalRoborazziApi::class)
    private fun capture(
        name: String,
        themeMode: ThemeMode,
        state: ForumTopicsUiState = TopicsPreviewData.loading,
    ) {
        composeRule.setContent {
            BonkiGramTheme(themeMode = themeMode, dynamicColor = false) {
                ForumTopicsScreen(state = state, onEvent = {}, onOpenTopic = {}, onBack = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.mainClock.advanceTimeBy((SlowAfter + 2.seconds).inWholeMilliseconds)
        composeRule.waitForIdle()
        captureScreenRoboImage(goldenPath(javaClass, name))
    }
}
