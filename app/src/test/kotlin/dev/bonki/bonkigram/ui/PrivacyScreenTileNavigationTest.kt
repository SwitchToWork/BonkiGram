package dev.bonki.bonkigram.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.testing.BindValue
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import dagger.hilt.android.testing.UninstallModules
import dev.bonki.bonkigram.MainActivityUiState
import dev.bonki.bonkigram.PageToOpen
import dev.bonki.bonkigram.core.navigation.AppearanceRoute
import dev.bonki.bonkigram.core.navigation.ChatsRoute
import dev.bonki.bonkigram.core.navigation.PrivacyScreenRoute
import dev.bonki.bonkigram.core.navigation.PrivacySecurityRoute
import dev.bonki.bonkigram.core.navigation.SettingsRoute
import dev.bonki.bonkigram.core.tdlib.AuthState
import dev.bonki.bonkigram.core.tdlib.ConnectionState
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import dev.bonki.bonkigram.core.tdlib.di.TdlibModule
import dev.bonki.bonkigram.core.testing.FakeTdlibClient
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.navigation.TopLevelDestination
import dev.bonki.bonkigram.navigation.navigateToTopLevelDestination
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import kotlin.reflect.KClass
import dev.bonki.bonkigram.feature.settings.R as SettingsR

/** Where the Privacy screen tile's long press leads in the app (`REQUIREMENTS.md` FR-X25), and Back from there. */
@HiltAndroidTest
@UninstallModules(TdlibModule::class)
@RunWith(RobolectricTestRunner::class)
@Config(application = HiltTestApplication::class, qualifiers = "w411dp-h891dp-xxhdpi")
class PrivacyScreenTileNavigationTest {
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val activityRegistration = ActivityRegistration(HiltTestActivity::class.java)

    @get:Rule(order = 2)
    val composeRule = createAndroidComposeRule<HiltTestActivity>()

    @BindValue
    @JvmField
    val tdlibClient: TdlibClient =
        FakeTdlibClient(authState = AuthState.Ready, connectionState = ConnectionState.Ready).also(ChatsScript::install)

    private lateinit var navController: NavHostController
    private var page by mutableStateOf<PageToOpen?>(null)

    @Test
    fun `it opens Privacy screen, and Back returns through Privacy and security and Settings to the chats`() {
        setApp()

        holdTile()

        assertOpen(ChatsRoute::class, SettingsRoute::class, PrivacySecurityRoute::class, PrivacyScreenRoute::class)
        val text = RuntimeEnvironment.getApplication().getString(SettingsR.string.settings_privacy_screen_use)
        composeRule.onNodeWithText(text).assertIsDisplayed()

        goBack()
        assertOpen(ChatsRoute::class, SettingsRoute::class, PrivacySecurityRoute::class)
        goBack()
        assertOpen(ChatsRoute::class, SettingsRoute::class)
        goBack()
        assertOpen(ChatsRoute::class)
    }

    @Test
    fun `it opens in place of the page open in Settings, once however often it is held`() {
        setApp()
        navigate {
            navigateToTopLevelDestination(TopLevelDestination.Settings)
            navigate(AppearanceRoute)
        }

        repeat(2) {
            holdTile()
            assertOpen(ChatsRoute::class, SettingsRoute::class, PrivacySecurityRoute::class, PrivacyScreenRoute::class)
        }

        // Settings keeps its open page while another tab shows.
        navigate { navigateToTopLevelDestination(TopLevelDestination.Contacts) }
        holdTile()
        assertOpen(ChatsRoute::class, SettingsRoute::class, PrivacySecurityRoute::class, PrivacyScreenRoute::class)
    }

    private fun setApp() =
        composeRule.setContent {
            BonkiGramTheme(dynamicColor = false) {
                BonkiGramApp(
                    uiState = MainActivityUiState.SignedIn,
                    navController = rememberNavController().also { navController = it },
                    pageToOpen = page,
                    onPageOpened = { page = null },
                )
            }
        }

    private fun holdTile() {
        page = PageToOpen.PrivacyScreen
        composeRule.waitForIdle()
        assertNull("the page was not handled", page)
    }

    private fun navigate(to: NavHostController.() -> Unit) {
        composeRule.runOnUiThread { navController.to() }
        composeRule.waitForIdle()
    }

    private fun goBack() {
        composeRule.runOnUiThread { composeRule.activity.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
    }

    /** That the back stack holds [routes], the first one at the bottom. */
    private fun assertOpen(vararg routes: KClass<*>) {
        val open =
            navController.currentBackStack.value
                .map { it.destination }
                .filterNot { it is NavGraph }
        val names = open.map { destination -> routes.firstOrNull { destination.hasRoute(it) } ?: destination.route }
        assertEquals(routes.toList(), names)
    }
}
