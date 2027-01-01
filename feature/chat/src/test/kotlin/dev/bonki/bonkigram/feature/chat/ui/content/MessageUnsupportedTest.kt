package dev.bonki.bonkigram.feature.chat.ui.content

import androidx.activity.ComponentActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.bonki.bonkigram.core.ui.component.LocalUpdateLauncher
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.core.ui.theme.bonkigramColors
import dev.bonki.bonkigram.feature.chat.ui.ComponentActivityRegistration
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

/** "Update BonkiGram" opens the Update page where BonkiGram updates itself, else what its caller says. */
@RunWith(RobolectricTestRunner::class)
class MessageUnsupportedTest {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    private val opened = mutableListOf<String>()

    @Test
    fun `it opens the Update page where BonkiGram updates itself`() {
        update(updatesItself = true)

        assertEquals(listOf("Update page"), opened)
    }

    @Test
    fun `it opens the newest release elsewhere`() {
        update(updatesItself = false)

        assertEquals(listOf("GitHub"), opened)
    }

    private fun update(updatesItself: Boolean) {
        val openPage: () -> Unit = { opened += "Update page" }
        composeRule.setContent {
            BonkiGramTheme(dynamicColor = false) {
                CompositionLocalProvider(LocalUpdateLauncher provides openPage.takeIf { updatesItself }) {
                    MessageUnsupported(
                        showsUpdateLink = true,
                        colors = MaterialTheme.bonkigramColors.incomingBubble,
                        onUpdate = { opened += "GitHub" },
                    )
                }
            }
        }
        composeRule.onNodeWithText("Update BonkiGram").performClick()
    }
}
