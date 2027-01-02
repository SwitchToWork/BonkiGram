package dev.bonki.bonkigram.feature.settings.ui

import android.app.Activity
import android.net.VpnService
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import dev.bonki.bonkigram.core.ui.dns.PrivateDnsVpnService
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews
import dev.bonki.bonkigram.feature.settings.R

/**
 * "Private DNS" (entinyGram's Private DNS setting): a text row for the DNS-over-TLS hostname the device resolves
 * through (e.g. "dns.google"); saving it with the keyboard's Done starts the DNS-only tunnel, clearing it stops it.
 * Android asks the user once to allow the VPN, and only where the hostname is set.
 */
internal fun SettingsGroupScope.privateDnsItem(
    host: String?,
    onHostChange: (String) -> Unit,
) = item(key = PRIVATE_DNS) { shapes ->
    var text by remember(host) { mutableStateOf(host.orEmpty()) }
    val context = LocalContext.current
    val consent =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) PrivateDnsVpnService.start(context, text)
        }
    val apply = {
        onHostChange(text)
        if (text.isBlank()) {
            PrivateDnsVpnService.stop(context)
        } else {
            val ask = VpnService.prepare(context)
            if (ask != null) consent.launch(ask) else PrivateDnsVpnService.start(context, text)
        }
    }
    SettingsListItem(
        shapes = shapes,
        supportingContent = { Text(stringResource(R.string.settings_private_dns_summary)) },
    ) {
        TextField(
            value = text,
            onValueChange = { text = it.trim() },
            label = { Text(stringResource(R.string.settings_private_dns)) },
            placeholder = { Text(stringResource(R.string.settings_private_dns_hint)) },
            singleLine = true,
            keyboardOptions =
                KeyboardOptions(keyboardType = KeyboardType.Uri, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { apply() }),
        )
    }
}

private const val PRIVATE_DNS = "private_dns"

@BonkiGramPreviews
@Composable
private fun PrivateDnsItemPreview() {
    BonkiGramPreview {
        SettingsGroup(title = stringResource(R.string.settings_section_bypass)) {
            privateDnsItem(host = "dns.google", onHostChange = {})
        }
    }
}
