package dev.bonki.bonkigram.ui

import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.testing.BindValue
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltTestApplication
import dagger.hilt.android.testing.UninstallModules
import dev.bonki.bonkigram.MainActivityUiState
import dev.bonki.bonkigram.PageToOpen
import dev.bonki.bonkigram.core.domain.model.AppInfo
import dev.bonki.bonkigram.core.navigation.AboutRoute
import dev.bonki.bonkigram.core.navigation.ChatsRoute
import dev.bonki.bonkigram.core.navigation.UpdateRoute
import dev.bonki.bonkigram.core.tdlib.AuthState
import dev.bonki.bonkigram.core.tdlib.ConnectionState
import dev.bonki.bonkigram.core.tdlib.TdlibClient
import dev.bonki.bonkigram.core.tdlib.di.TdlibModule
import dev.bonki.bonkigram.core.testing.FakeTdlibClient
import dev.bonki.bonkigram.core.ui.theme.BonkiGramTheme
import dev.bonki.bonkigram.di.AppInfoModule
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import dev.bonki.bonkigram.feature.settings.R as SettingsR

/** Where "Check for updates" and an update's notification lead (`REQUIREMENTS.md` FR-X34), and Back from there. */
@HiltAndroidTest
@UninstallModules(TdlibModule::class, AppInfoModule::class)
@RunWith(RobolectricTestRunner::class)
@Config(application = HiltTestApplication::class, qualifiers = "w411dp-h891dp-xxhdpi")
class UpdatePageNavigationTest {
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

    // As the APKs on GitHub, which alone hold the updater: the build tested here has no "Check for updates".
    @BindValue
    @JvmField
    val appInfo = AppInfo(versionName = "2.10.0", holdsUpdater = true)

    private lateinit var navController: NavHostController

    @Test
    fun `Check for updates opens the Update page above About, and Back returns there`() {
        setApp()
        composeRule.runOnUiThread { navController.navigate(AboutRoute) }
        composeRule.waitForIdle()

        val row = RuntimeEnvironment.getApplication().getString(SettingsR.string.settings_about_check_updates)
        composeRule.onNodeWithText(row).performScrollTo().performClick()
        composeRule.waitForIdle()

        assertTrue(navController.currentDestination?.hasRoute<UpdateRoute>() == true)
        composeRule.runOnUiThread { composeRule.activity.onBackPressedDispatcher.onBackPressed() }
        composeRule.waitForIdle()
        assertTrue(navController.currentDestination?.hasRoute<AboutRoute>() == true)
    }

    @Test
    fun `the notification of a download opens the Update page above the chats`() {
        setApp(PageToOpen.Update)
        composeRule.waitForIdle()

        assertTrue(navController.currentDestination?.hasRoute<UpdateRoute>() == true)
        assertTrue(navController.previousBackStackEntry?.destination?.hasRoute<ChatsRoute>() == true)
    }

    private fun setApp(pageToOpen: PageToOpen? = null) =
        composeRule.setContent {
            BonkiGramTheme(dynamicColor = false) {
                BonkiGramApp(
                    uiState = MainActivityUiState.SignedIn,
                    navController = rememberNavController().also { navController = it },
                    pageToOpen = pageToOpen,
                    updatesItself = true,
                )
            }
        }
}
