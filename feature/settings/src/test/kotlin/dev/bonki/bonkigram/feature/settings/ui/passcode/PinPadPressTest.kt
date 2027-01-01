package dev.bonki.bonkigram.feature.settings.ui.passcode

import androidx.activity.ComponentActivity
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import dev.bonki.bonkigram.core.testing.assertPressKeepsContents
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.settings.ui.ComponentActivityRegistration
import dev.bonki.bonkigram.feature.settings.ui.FONT_SCALE_200
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * A pressed key of the PIN pad squeezes its neighbours but not their digits: the keys share the pad's width, far more
 * than a digit needs, on the narrowest phone too.
 */
@RunWith(RobolectricTestRunner::class)
@Config(qualifiers = "w320dp-h700dp-mdpi")
class PinPadPressTest {
    @get:Rule(order = 0)
    val componentActivity = ComponentActivityRegistration()

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun `the other keys keep their digits whole`() = pressKeys()

    @Test
    @Config(fontScale = FONT_SCALE_200)
    fun `the other keys keep them at twice the font size`() = pressKeys()

    /** 1, 2 and 3, then delete, beside 0. */
    private fun pressKeys() {
        composeRule.setContent {
            BonkiGramTheme(dynamicColor = false) {
                CompositionLocalProvider(LocalRippleConfiguration provides null) {
                    PinPad(PasscodeInput(), onSubmit = {}, submitLabel = "Unlock", enabled = true, isChecking = false)
                }
            }
        }

        listOf(0, 1, 2, 9).forEach { composeRule.assertPressKeepsContents(hasClickAction(), it) }
    }
}
