package dev.bonki.bonkigram.feature.settings.navigation

import androidx.navigation.NavGraphBuilder
import dev.bonki.bonkigram.core.domain.model.PrivacySetting
import dev.bonki.bonkigram.core.navigation.AutoDeleteRoute
import dev.bonki.bonkigram.core.navigation.ChangePhoneNumberRoute
import dev.bonki.bonkigram.core.navigation.DeleteAccountRoute
import dev.bonki.bonkigram.core.navigation.EditProfileRoute
import dev.bonki.bonkigram.core.navigation.LoginEmailRoute
import dev.bonki.bonkigram.core.navigation.PersonalChannelRoute
import dev.bonki.bonkigram.core.navigation.PrivacySettingRoute
import dev.bonki.bonkigram.core.navigation.ProfileColorRoute
import dev.bonki.bonkigram.feature.settings.ui.EditProfileRoute as EditProfileScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.account.DeleteAccountRoute as DeleteAccountScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.account.autodelete.AutoDeleteRoute as AutoDeleteScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.account.email.LoginEmailRoute as LoginEmailScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.account.phone.ChangePhoneNumberRoute as ChangePhoneNumberScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.personal.PersonalChannelRoute as PersonalChannelScreenRoute
import dev.bonki.bonkigram.feature.settings.ui.profilecolor.ProfileColorRoute as ProfileColorScreenRoute

/**
 * Edit profile, which leaves with [onProfileSaved] once it saved, and Change number, Personal channel and Your color
 * above it; the account's pages above Privacy and security: Login email, Auto-delete messages and Delete account.
 */
internal fun NavGraphBuilder.accountPages(
    onOpen: (route: Any) -> Unit,
    onBack: () -> Unit,
    onProfileSaved: () -> Unit,
) {
    settingsPage<EditProfileRoute> {
        EditProfileScreenRoute(
            onBack = onBack,
            onSaved = onProfileSaved,
            onChangeNumber = { onOpen(ChangePhoneNumberRoute) },
            onOpenBirthdatePrivacy = { onOpen(PrivacySettingRoute(PrivacySetting.Birthdate.name)) },
            onOpenPersonalChannel = { onOpen(PersonalChannelRoute) },
            onOpenProfileColor = { onOpen(ProfileColorRoute) },
        )
    }
    settingsPage<ProfileColorRoute> { ProfileColorScreenRoute(onBack = onBack) }
    settingsPage<PersonalChannelRoute> { PersonalChannelScreenRoute(onBack = onBack) }
    settingsPage<ChangePhoneNumberRoute> { ChangePhoneNumberScreenRoute(onBack = onBack) }
    settingsPage<LoginEmailRoute> { LoginEmailScreenRoute(onBack = onBack) }
    settingsPage<AutoDeleteRoute> { AutoDeleteScreenRoute(onBack = onBack) }
    settingsPage<DeleteAccountRoute> { DeleteAccountScreenRoute(onBack = onBack) }
}
