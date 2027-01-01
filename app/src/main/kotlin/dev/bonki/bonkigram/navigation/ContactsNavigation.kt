package dev.bonki.bonkigram.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import dev.bonki.bonkigram.core.navigation.BirthdaysRoute
import dev.bonki.bonkigram.core.navigation.MyQrCodeRoute
import dev.bonki.bonkigram.feature.contacts.navigation.contactScreens
import dev.bonki.bonkigram.feature.contacts.navigation.contactsScreen
import dev.bonki.bonkigram.feature.contacts.navigation.navigateToEditContact
import dev.bonki.bonkigram.feature.contacts.navigation.navigateToNewContact
import dev.bonki.bonkigram.feature.scanner.navigation.navigateToQrScanner

/**
 * The Contacts tab, with a contact's chat, Add contact, Edit contact and Birthdays pushed above it, and from its top
 * bar the user's own QR code and the QR code scanner. Add and Edit contact go back
 * to where they were opened from once done: the contacts list, New chat, or a profile.
 */
internal fun NavGraphBuilder.contacts(
    navController: NavHostController,
    openChat: (chatId: Long) -> Unit,
) {
    contactsScreen(
        onOpenChat = openChat,
        onAddContact = { navController.navigateToNewContact() },
        onEditContact = { userId -> navController.navigateToEditContact(userId) },
        onOpenMyQrCode = { navController.navigate(MyQrCodeRoute) { launchSingleTop = true } },
        onScanQrCode = { navController.navigateToQrScanner() },
        onOpenBirthdays = { navController.navigate(BirthdaysRoute) { launchSingleTop = true } },
    )
    contactScreens(onBack = { navController.popBackStack() }, onOpenChat = openChat)
}
