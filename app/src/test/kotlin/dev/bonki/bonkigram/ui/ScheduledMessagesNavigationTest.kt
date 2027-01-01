package dev.bonki.bonkigram.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.testing.BindValue
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import dagger.hilt.android.testing.UninstallModules
import dev.bonki.bonkigram.MainActivityUiState
import dev.bonki.bonkigram.core.tdlib.AuthState
import dev.bonki.bonkigram.core.tdlib.ConnectionState
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import dev.bonki.bonkigram.core.tdlib.di.TdlibModule
import dev.bonki.bonkigram.core.testing.FakeTdlibClient
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.feature.chat.R
import dev.bonki.bonkigram.feature.chat.navigation.navigateToScheduledMessages
import dev.bonki.bonkigram.ui.ChatsScript.ADA
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

/**
 * A chat's scheduled messages open through the app's own graph, with the real view models made by Hilt: their emoji
 * panel's view model is assisted, so the page must hand it the chat, or Hilt throws as the page composes.
 */
@HiltAndroidTest
@UninstallModules(TdlibModule::class)
@RunWith(RobolectricTestRunner::class)
@Config(application = HiltTestApplication::class, qualifiers = "w411dp-h891dp-xxhdpi")
class ScheduledMessagesNavigationTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val activityRegistration = ActivityRegistration(HiltTestActivity::class.java)

    @get:Rule(order = 2)
    val composeRule = createAndroidComposeRule<HiltTestActivity>()

    @BindValue
    @JvmField
    val tdlibClient: TdlibClient =
        FakeTdlibClient(authState = AuthState.Ready, connectionState = ConnectionState.Ready)
            .also(ChatsScript::install)

    private lateinit var navController: NavHostController

    @Test
    fun `a chat's scheduled messages open without a crash`() {
        composeRule.setContent {
            BonkiGramTheme(dynamicColor = false) {
                BonkiGramApp(
                    uiState = MainActivityUiState.SignedIn,
                    navController = rememberNavController().also { navController = it },
                )
            }
        }
        composeRule.waitForIdle()

        composeRule.runOnUiThread { navController.navigateToScheduledMessages(ADA) }

        val title = hasText(RuntimeEnvironment.getApplication().getString(R.string.scheduled_title))
        composeRule.waitUntil(TIMEOUT_MILLIS) { composeRule.onAllNodes(title).fetchSemanticsNodes().isNotEmpty() }
        composeRule.onNode(title).assertIsDisplayed()
    }

    private companion object {
        const val TIMEOUT_MILLIS = 5_000L
    }
}
