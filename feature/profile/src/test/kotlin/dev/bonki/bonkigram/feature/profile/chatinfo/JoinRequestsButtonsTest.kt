package dev.bonki.bonkigram.feature.profile.chatinfo

import androidx.activity.ComponentActivity
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import dev.bonki.bonkigram.core.testing.assertStacked
import dev.bonki.bonkigram.core.testing.withTexts
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.profile.R
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsPreviewData
import dev.bonki.bonkigram.feature.profile.chatinfo.requests.JoinRequestsScreen
import dev.bonki.bonkigram.feature.profile.ui.COMPACT
import dev.bonki.bonkigram.feature.profile.ui.ComponentActivityRegistration
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** "Add all" stands above "Dismiss all" where the two don't fit side by side, at the normal font size. */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = COMPACT)
class JoinRequestsButtonsTest {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun `Add all stands above Dismiss all where they don't fit side by side`() {
        val texts =
            mapOf(R.string.join_requests_add_all to LONG_ADD, R.string.join_requests_dismiss_all to LONG_DISMISS)
        composeRule.setContent {
            CompositionLocalProvider(LocalResources provides composeRule.activity.resources.withTexts(texts)) {
                BonkiGramTheme(dynamicColor = false) { JoinRequestsScreen(JoinRequestsPreviewData.content, {}, {}) }
            }
        }

        composeRule.assertStacked(primary = LONG_ADD, secondary = LONG_DISMISS)
    }

    private companion object {
        const val LONG_ADD = "Add everybody who is waiting here to the group with one single tap"
        const val LONG_DISMISS = "Dismiss everybody who is waiting here, without letting them know it"
    }
}
