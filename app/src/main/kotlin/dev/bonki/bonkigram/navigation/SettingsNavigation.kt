package dev.bonki.bonkigram.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import dev.bonki.bonkigram.feature.calls.navigation.recentCallsScreen
import dev.bonki.bonkigram.feature.scanner.ScanPurpose
import dev.bonki.bonkigram.feature.scanner.navigation.navigateToQrScanner
import dev.bonki.bonkigram.feature.settings.navigation.popBackStackAfterProfileSaved
import dev.bonki.bonkigram.feature.settings.navigation.popBackStackAfterTwoStepVerification
import dev.bonki.bonkigram.feature.settings.navigation.settingsPages
import dev.bonki.bonkigram.feature.settings.navigation.settingsScreen

/**
 * The Settings tab and its pages, pushed above the tab on every window, as the archive is, and Recent calls, which
 * Settings home opens too.
 */
internal fun NavGraphBuilder.settings(navController: NavHostController) {
    val open = { route: Any -> navController.navigate(route) { launchSingleTop = true } }
    val scanQrCode = { forDeviceLogin: Boolean ->
        navController.navigateToQrScanner(if (forDeviceLogin) ScanPurpose.DeviceLogin else ScanPurpose.Any)
    }
    settingsScreen(onOpen = open, onScanQrCode = scanQrCode)
    settingsPages(
        onOpen = open,
        onBack = { navController.popBackStack() },
        onProfileSaved = { navController.popBackStackAfterProfileSaved() },
        onTwoStepVerificationDone = { navController.popBackStackAfterTwoStepVerification(it) },
        onScanQrCode = scanQrCode,
    )
    // Recent calls, from the Contacts tab (LocalRecentCallsLauncher, provided by BonkiGramApp).
    recentCallsScreen(onBack = { navController.popBackStack() })
}
