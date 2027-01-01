package dev.bonki.bonkigram.feature.chat.ui.scheduled

import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import com.github.takahirom.roborazzi.ExperimentalRoborazziApi
import com.github.takahirom.roborazzi.captureScreenRoboImage
import dev.bonki.bonkigram.core.domain.model.ChatWallpaperOverride
import dev.bonki.bonkigram.core.domain.model.Wallpaper
import dev.bonki.bonkigram.core.testing.FakeWallpaperRepository
import dev.bonki.bonkigram.core.testing.FakeWallpaperSeedRepository
import dev.bonki.bonkigram.core.ui.wallpaper.ChatColorsTheme
import dev.bonki.bonkigram.core.ui.wallpaper.ChatWallpapers
import dev.bonki.bonkigram.core.ui.wallpaper.LocalChatWallpapers
import dev.bonki.bonkigram.feature.chat.ui.COMPACT
import dev.bonki.bonkigram.feature.chat.ui.ComponentActivityRegistration
import dev.bonki.bonkigram.feature.chat.ui.ScreenshotTheme
import dev.bonki.bonkigram.feature.chat.ui.ScreenshotVariant
import dev.bonki.bonkigram.feature.chat.ui.goldenPath
import dev.bonki.bonkigram.feature.chat.ui.preview.ScheduledPreviewData
import kotlinx.collections.immutable.persistentListOf
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.ParameterizedRobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * Goldens of the scheduled messages of a chat with a warm wallpaper of its own, in its colors
 * (`docs/adr/0041-chat-colors-from-the-wallpaper.md`): the list, and the actions sheet over it, in light, dark, AMOLED
 * black and high contrast. The page keeps its own background: the wallpaper itself does not show.
 */
@RunWith(ParameterizedRobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class ScheduledWallpaperColorsScreenshotTest(
    private val stateName: String,
) {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun light() = capture(ScreenshotVariant.Light)

    @Test
    fun dark() = capture(ScreenshotVariant.Dark)

    @Test
    fun amoled() = capture(ScreenshotVariant.Amoled)

    @Test
    fun highContrast() = capture(ScreenshotVariant.HighContrast)

    @OptIn(ExperimentalRoborazziApi::class)
    private fun capture(variant: ScreenshotVariant) {
        val repository = FakeWallpaperRepository()
        repository.setChat(CHAT, ChatWallpaperOverride(WARM_FILL, darkThemeDimming = 0))
        val state = if (stateName == "actions") ScheduledPreviewData.withActions else ScheduledPreviewData.content
        var app: Color? = null
        var page: Color? = null
        composeRule.setContent {
            ScreenshotTheme(variant) {
                app = MaterialTheme.colorScheme.primary
                CompositionLocalProvider(
                    LocalChatWallpapers provides
                        ChatWallpapers({ repository }, FakeWallpaperSeedRepository()) { MutableStateFlow(null) },
                ) {
                    ChatColorsTheme(CHAT) {
                        page = MaterialTheme.colorScheme.primary
                        ScheduledMessagesScreen(state = state, onEvent = {}, onBack = {})
                        state.actions?.let { ScheduledActionsBottomSheet(it, onEvent = {}) }
                    }
                }
            }
        }
        // The scheme is made off the main thread, then shows.
        composeRule.waitUntil { page != app }
        composeRule.mainClock.advanceTimeBy(SETTLED_MILLIS)
        composeRule.waitForIdle()
        captureScreenRoboImage(goldenPath(javaClass, "$stateName.${variant.goldenName}"))
    }

    companion object {
        private const val CHAT = 7L
        private const val SETTLED_MILLIS = 2_000L
        private val WARM_FILL = Wallpaper.Fill(1, persistentListOf(0xB4744B, 0xE8C9A0), rotationDegrees = 45)

        @JvmStatic
        @ParameterizedRobolectricTestRunner.Parameters(name = "{0}")
        fun states(): List<Array<Any>> = listOf(arrayOf("content"), arrayOf("actions"))
    }
}
